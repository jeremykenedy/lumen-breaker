package com.jeremykenedy.lumenbreaker;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.preference.PreferenceManager;
import android.view.Choreographer;
import android.view.View;
import java.util.Random;

/** Crisp native-resolution ceramic forms; no gameplay text or overlays. */
public final class BreakerSceneView extends View implements Choreographer.FrameCallback {
  private static final int[][] PALETTES = {
    {0xff82bdc7, 0xffa1b69a, 0xffd2b382, 0xffc98d82, 0xffa79bc5},
    {0xff73bec7, 0xff6b9fba, 0xff8bacc4, 0xff9ccac0, 0xffc6c8a3},
    {0xffd6ae71, 0xffd08d70, 0xffb97071, 0xffc0a17f, 0xff94ac91},
    {0xffa99bd0, 0xffbf91bc, 0xff8fadd0, 0xffd0aaa8, 0xff8ebbb0}
  };
  private final BreakerOptions options;
  private final BreakerGame game;
  private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
  private final RectF rect = new RectF();
  private final int[] colors = new int[5];
  private final Bitmap[] ceramic = new Bitmap[5];
  private final Bitmap paddleMaterial, ballMaterial, boardMaterial;
  private final Paint raster = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
  private boolean running;
  private long previousFrame;
  private float scale, left, top;

  public BreakerSceneView(Context context) {
    super(context);
    SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
    String[] selected = new String[BreakerOptions.SCHEMA.length];
    for (int i = 0; i < selected.length; i++) {
      String[] row = BreakerOptions.SCHEMA[i];
      selected[i] = preferences.getString(row[0], row[2]);
    }
    Random random = new Random();
    options = new BreakerOptions(selected, random, preferences.getBoolean("randomize_all", false));
    game = new BreakerGame(options, random);
    for (int i = 0; i < colors.length; i++) {
      colors[i] = light(PALETTES[options.palette][i], options.brightness);
      ceramic[i] = MaterialAtlas.block(colors[i], options.material, 192, 72, false);
    }
    paddleMaterial = MaterialAtlas.block(light(0xffbbd7e7, options.brightness), 1, 384, 72, true);
    ballMaterial = MaterialAtlas.sphere(light(0xffd9efff, options.brightness));
    boardMaterial = MaterialAtlas.background(options.backdrop);
    paint.setDither(true);
    setFocusable(false);
    setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
  }

  public void dumpScene(java.io.PrintWriter out) {
    out.println("Lumen Breaker View=" + getWidth() + "x" + getHeight() + " running=" + running);
    out.println(
        "Fixed ticks="
            + game.ticks
            + " ballCount="
            + game.activeBalls()
            + " speed="
            + options.speed
            + " remaining="
            + game.remaining);
    out.println(
        "Brick hits="
            + game.hits
            + " paddle hits="
            + game.paddleHits
            + " misses="
            + game.misses
            + " clears="
            + game.clears
            + " level="
            + (game.level() + 1)
            + " campaigns="
            + game.campaigns
            + " powerups="
            + game.collected
            + " timed="
            + game.timedLevels);
  }

  public void start() {
    if (running) return;
    running = true;
    previousFrame = 0;
    Choreographer.getInstance().postFrameCallback(this);
  }

  public void stop() {
    running = false;
    previousFrame = 0;
    Choreographer.getInstance().removeFrameCallback(this);
  }

  public void release() {
    stop();
  }

  @Override
  protected void onDetachedFromWindow() {
    stop();
    super.onDetachedFromWindow();
  }

  @Override
  public void doFrame(long nanos) {
    if (!running) return;
    if (previousFrame != 0) game.advance(Math.max(0, (nanos - previousFrame) * .000000001));
    previousFrame = nanos;
    invalidate();
    Choreographer.getInstance().postFrameCallback(this);
  }

  @Override
  protected void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
    scale = Math.min(width / 1.08f, height / .62f);
    left = (width - scale) / 2;
    top = (height - scale * .56f) / 2;
  }

  @Override
  protected void onDraw(Canvas canvas) {
    super.onDraw(canvas);
    rect.set(0, 0, getWidth(), getHeight());
    canvas.drawBitmap(boardMaterial, null, rect, raster);
    if (scale <= 0) return;
    float time = game.ticks * (float) BreakerGame.STEP;
    float alpha = game.interpolation();
    canvas.save();
    canvas.translate(
        left + options.drift * scale * (float) Math.sin(time * .045),
        top + options.drift * scale * .45f * (float) Math.sin(time * .031));
    canvas.scale(scale, scale);
    paint.setStyle(Paint.Style.STROKE);
    paint.setStrokeWidth(.0007f);
    paint.setColor(0xff253544);
    rect.set(
        BreakerGame.LEFT - .013f,
        BreakerGame.TOP - .016f,
        BreakerGame.RIGHT + .013f,
        BreakerGame.BOTTOM + .006f);
    canvas.drawRoundRect(rect, .015f, .015f, paint);
    paint.setStyle(Paint.Style.FILL);
    paint.setColor(0x18000000);
    rect.inset(-.004f, -.004f);
    canvas.drawRoundRect(rect, .018f, .018f, paint);
    for (BreakerGame.Brick brick : game.bricks) {
      if (brick.health == 0) continue;
      paint.setColor(0x42000000);
      rect.set(brick.x, brick.y + .002f, brick.x + brick.width, brick.y + brick.height + .002f);
      canvas.drawRoundRect(rect, .002f, .002f, paint);
      rect.offset(0, -.002f);
      float reveal = Math.min(1, game.levelTime * 3.5f);
      float inset = (1 - reveal) * brick.height * .5f;
      rect.inset(inset, inset);
      raster.setAlpha(255);
      canvas.drawBitmap(ceramic[brick.color], null, rect, raster);
      paint.setStrokeWidth(.00065f);
      paint.setColor(0x68ffffff);
      canvas.drawLine(
          brick.x + .002f, brick.y + .001f, brick.x + brick.width - .002f, brick.y + .001f, paint);
      if (brick.health > 1) {
        paint.setColor(0x360c1924);
        canvas.drawLine(
            brick.x + .004f,
            brick.y + brick.height - .004f,
            brick.x + brick.width - .004f,
            brick.y + brick.height - .004f,
            paint);
      }
      if (brick.flash > 0) {
        paint.setColor(Color.argb((int) (brick.flash * 550), 255, 255, 255));
        canvas.drawRoundRect(rect, .002f, .002f, paint);
      }
    }
    for (BreakerGame.Fragment fragment : game.fragments) {
      if (fragment.life <= 0) continue;
      paint.setColor(colors[fragment.color]);
      paint.setAlpha((int) (Math.min(1, fragment.life / .2f) * 190));
      rect.set(
          fragment.x - fragment.size,
          fragment.y - fragment.size,
          fragment.x + fragment.size,
          fragment.y + fragment.size);
      canvas.drawRect(rect, paint);
    }
    paint.setAlpha(255);
    float paddle = game.previousPaddle + (game.paddle - game.previousPaddle) * alpha;
    paint.setColor(0x65000000);
    rect.set(
        paddle - game.paddleWidth / 2,
        BreakerGame.PADDLE_Y + .002f,
        paddle + game.paddleWidth / 2,
        BreakerGame.PADDLE_Y + .015f);
    canvas.drawRoundRect(rect, .005f, .005f, paint);
    rect.offset(0, -.003f);
    canvas.drawBitmap(paddleMaterial, null, rect, raster);
    paint.setColor(game.paddlePulse > 0 ? 0xfff4ffff : 0xff8fb7c4);
    rect.bottom = rect.top + .0017f;
    canvas.drawRoundRect(rect, .001f, .001f, paint);
    for (BreakerGame.Powerup power : game.powerups) {
      if (!power.active) continue;
      float y = power.previousY + (power.y - power.previousY) * alpha;
      rect.set(power.x - .011f, y - .007f, power.x + .011f, y + .007f);
      canvas.drawBitmap(ceramic[power.kind], null, rect, raster);
      paint.setColor(0xddf0ffff);
      int dots = power.kind + 1;
      for (int i = 0; i < dots; i++)
        canvas.drawCircle(power.x + (i - (dots - 1) * .5f) * .005f, y, .0013f, paint);
    }
    for (BreakerGame.Ball ball : game.balls) {
      if (!ball.active) continue;
      float x = ball.previousX + (ball.x - ball.previousX) * alpha;
      float y = ball.previousY + (ball.y - ball.previousY) * alpha;
      int length = options.trails;
      paint.setStrokeCap(Paint.Cap.ROUND);
      for (int i = length; i > 0; i--) {
        int a = (ball.head - i + ball.trailX.length) % ball.trailX.length;
        int b = (a + 1) % ball.trailX.length;
        paint.setColor(0xff9ad6df);
        paint.setAlpha((int) ((1 - i / (float) (length + 1)) * 100 * options.brightness));
        paint.setStrokeWidth(BreakerGame.RADIUS * 1.3f * (1 - i / (float) (length + 1)));
        canvas.drawLine(
            ball.trailX[a],
            ball.trailY[a],
            b == ball.head ? x : ball.trailX[b],
            b == ball.head ? y : ball.trailY[b],
            paint);
      }
      paint.setColor(0x149ad6df);
      if (options.effects > 0) canvas.drawCircle(x, y, BreakerGame.RADIUS * 1.65f, paint);
      float r = BreakerGame.RADIUS * 1.08f;
      rect.set(x - r, y - r, x + r, y + r);
      canvas.drawBitmap(ballMaterial, null, rect, raster);
    }
    paint.setAlpha(255);
    canvas.restore();
  }

  private static int light(int color, float value) {
    return Color.rgb(
        Math.min(255, Math.round(Color.red(color) * value)),
        Math.min(255, Math.round(Color.green(color) * value)),
        Math.min(255, Math.round(Color.blue(color) * value)));
  }
}
