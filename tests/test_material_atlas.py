from pathlib import Path
import subprocess
import tempfile
import unittest

ROOT = Path(__file__).resolve().parents[1]


class MaterialRasterChecks(unittest.TestCase):
    def test_materials_have_lighting_texture_transparent_edges_and_bounded_size(self):
        with tempfile.TemporaryDirectory() as folder:
            root = Path(folder)
            sources = {
                'android/graphics/Color.java': '''package android.graphics; public class Color {
 public static int red(int c){return c>>>16&255;} public static int green(int c){return c>>>8&255;}
 public static int blue(int c){return c&255;}
 public static int argb(int a,int r,int g,int b){return a<<24|r<<16|g<<8|b;}
 public static int rgb(int r,int g,int b){return argb(255,r,g,b);}}''',
                'android/graphics/Bitmap.java': '''package android.graphics; public class Bitmap {
 public static class Config {public static final Config ARGB_8888=new Config();}
 public int[] pixels; public int width,height;
 public static Bitmap createBitmap(int[] p,int w,int h,Config c){Bitmap b=new Bitmap();b.pixels=p;b.width=w;b.height=h;return b;}}''',
                'com/jeremykenedy/lumenbreaker/AtlasTest.java': '''package com.jeremykenedy.lumenbreaker;
 import android.graphics.Bitmap; import java.util.*;
 public class AtlasTest {public static void main(String[] args){
 Set<Integer> variants=new HashSet<>();
 for(int m=0;m<3;m++){
 Bitmap b=MaterialAtlas.block(0xff73bec7,m,192,72,false);
 assert b.pixels.length==192*72 && b.pixels[0]==0;
 Set<Integer> colors=new HashSet<>();for(int pixel:b.pixels)colors.add(pixel);
 assert colors.size()>100;
 assert (b.pixels[36*192+96]>>>24)==255;
 variants.add(Arrays.hashCode(b.pixels));
 }
 assert variants.size()==3;
 Bitmap paddle=MaterialAtlas.block(0xffbbd7e7,1,384,72,true);
 assert paddle.pixels[0]==0 && paddle.pixels[36*384+192]!=0;
 Bitmap ball=MaterialAtlas.sphere(0xffd9efff);
 assert ball.width==96 && ball.pixels[0]==0;
 assert (ball.pixels[48*96+48]>>>24)==255;
 variants.clear();
 for(int i=0;i<4;i++){
 Bitmap b=MaterialAtlas.background(i);assert b.width==512 && b.height==288;
 for(int pixel:b.pixels)assert (pixel>>>24)==255;
 variants.add(Arrays.hashCode(b.pixels));
 }
 assert variants.size()==4;
 }}''',
            }
            files = []
            for name, value in sources.items():
                path = root / name
                path.parent.mkdir(parents=True, exist_ok=True)
                path.write_text(value)
                files.append(str(path))
            subprocess.run(['javac', '-d', folder, *files,
                            str(ROOT / 'src/com/jeremykenedy/lumenbreaker/MaterialAtlas.java')], check=True)
            subprocess.run(['java', '-ea', '-cp', folder, 'com.jeremykenedy.lumenbreaker.AtlasTest'], check=True)
