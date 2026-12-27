package com.jeremykenedy.lumenbreaker;

import android.graphics.Bitmap;
import android.graphics.Color;

/** Rasterize lit beveled materials once, then reuse them for every frame. */
final class MaterialAtlas {
  private MaterialAtlas() {}

  static Bitmap block(int color, int material, int width, int height, boolean round) {
    int[] pixels = new int[width * height];
    float radius = round ? height * .48f : height * .13f;
    float bevel = Math.max(2, height * .15f);
    for (int y = 0; y < height; y++) {
      for (int x = 0; x < width; x++) {
        float ax = Math.abs(x - (width - 1) * .5f) - (width * .5f - radius - 2);
        float ay = Math.abs(y - (height - 1) * .5f) - (height * .5f - radius - 2);
        float outside =
            (float) Math.hypot(Math.max(ax, 0), Math.max(ay, 0))
                + Math.min(Math.max(ax, ay), 0)
                - radius;
        if (outside >= 0) continue;
        float edge = Math.max(0, 1 + outside / bevel);
        float nx = ax > ay ? Math.signum(x - width * .5f) * edge : 0;
        float ny = ay >= ax ? Math.signum(y - height * .5f) * edge : 0;
        float nz = (float) Math.sqrt(Math.max(0, 1 - edge * edge));
        float diffuse = Math.max(0, -.32f * nx - .54f * ny + .78f * nz);
        float grain = ((x * 73856093 ^ y * 19349663) & 255) / 255f;
        float highlight =
            (float)
                Math.pow(Math.max(0, -.26f * nx - .36f * ny + .88f * nz), material == 1 ? 42 : 18);
        float reflection = (float) Math.exp(-Math.pow((y / (float) height - .22f) * 18, 2));
        float shade = .32f + diffuse * .57f + grain * (material == 1 ? .12f : .022f);
        if (material == 2) shade = .22f + diffuse * .35f + edge * .3f;
        float shine = highlight * (material == 1 ? .52f : .23f) + reflection * .18f;
        int alpha = Math.min(255, Math.round(-outside * 255));
        pixels[y * width + x] =
            Color.argb(
                alpha,
                channel(Color.red(color), shade, shine),
                channel(Color.green(color), shade, shine),
                channel(Color.blue(color), shade, shine));
      }
    }
    return Bitmap.createBitmap(pixels, width, height, Bitmap.Config.ARGB_8888);
  }

  static Bitmap sphere(int color) {
    int size = 96;
    int[] pixels = new int[size * size];
    for (int y = 0; y < size; y++) {
      for (int x = 0; x < size; x++) {
        float nx = (x - 47.5f) / 45, ny = (y - 47.5f) / 45;
        float r = nx * nx + ny * ny;
        if (r >= 1) continue;
        float z = (float) Math.sqrt(1 - r);
        float light = Math.max(0, -.35f * nx - .48f * ny + .8f * z);
        float spec = (float) Math.pow(Math.max(0, -.30f * nx - .40f * ny + .86f * z), 40);
        pixels[y * size + x] =
            Color.argb(
                Math.min(255, (int) ((1 - r) * 1800)),
                channel(Color.red(color), .22f + light * .72f, spec),
                channel(Color.green(color), .22f + light * .72f, spec),
                channel(Color.blue(color), .22f + light * .72f, spec));
      }
    }
    return Bitmap.createBitmap(pixels, size, size, Bitmap.Config.ARGB_8888);
  }

  static Bitmap background(int kind) {
    int[][] palette = {{10, 18, 31}, {7, 8, 12}, {30, 18, 15}, {6, 27, 35}};
    int[] c = palette[kind], pixels = new int[512 * 288];
    for (int y = 0; y < 288; y++) {
      for (int x = 0; x < 512; x++) {
        float light =
            (float) Math.exp(-((x - 215f) * (x - 215f) / 62000 + (y - 35f) * (y - 35f) / 28000));
        int seed = x * 73856093 ^ y * 19349663;
        seed = (seed ^ (seed >>> 13)) * 1274126177;
        int grain = (seed >>> 30) & 1;
        pixels[y * 512 + x] =
            Color.rgb(
                c[0] + (int) (light * 10) + grain,
                c[1] + (int) (light * 14) + grain,
                c[2] + (int) (light * 19) + grain);
      }
    }
    return Bitmap.createBitmap(pixels, 512, 288, Bitmap.Config.ARGB_8888);
  }

  private static int channel(int color, float shade, float shine) {
    return Math.min(255, Math.max(0, Math.round(color * shade + 255 * shine)));
  }
}
