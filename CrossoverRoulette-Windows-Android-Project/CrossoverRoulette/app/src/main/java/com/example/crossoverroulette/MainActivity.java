package com.example.crossoverroulette;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.Random;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(0);
        setContentView(new RouletteView());
    }

    class RouletteView extends View {
        Paint p = new Paint(3);
        Random random = new Random();
        String[] names = {"THE STAR PILOT", "NEON SHADOW", "ARCADE CHAMP", "GALAXY WARDEN", "THE LOST HERO", "RIFT RUNNER", "MIDNIGHT DJ", "COSMIC OUTLAW"};
        String[] tags = {"SCI-FI / LEGENDARY", "MYSTERY / EPIC", "GAMING / RARE", "SPACE / LEGENDARY", "HERO / EPIC", "RIFT / RARE", "MUSIC / EPIC", "ADVENTURE / LEGENDARY"};
        int[] rarity = {0xfff2b544,0xffb66cff,0xff45d7ff,0xfff2b544,0xffb66cff,0xff45d7ff,0xffb66cff,0xfff2b544};
        int selected = 0;
        float density;
        float buttonTop, buttonBottom;
        RouletteView() { super(MainActivity.this); density=getResources().getDisplayMetrics().density; setLayerType(View.LAYER_TYPE_SOFTWARE,null); }
        float d(float v){return v*density;}
        void text(Canvas c,String s,float x,float y,float size,int color,boolean bold){p.setShader(null);p.setColor(color);p.setTextSize(d(size));p.setTypeface(bold?Typeface.create("sans-serif-black",Typeface.BOLD):Typeface.create("sans-serif",Typeface.NORMAL));p.setTextAlign(Paint.Align.LEFT);c.drawText(s,x,y,p);}
        void round(Canvas c,float l,float t,float r,float b,float rad,int color){p.setShader(null);p.setColor(color);c.drawRoundRect(l,t,r,b,rad,rad,p);}
        @Override protected void onDraw(Canvas c){
            super.onDraw(c); float w=getWidth(),h=getHeight();
            p.setShader(new LinearGradient(0,0,w,h,new int[]{0xff11143b,0xff27205c,0xff10152f},null,Shader.TileMode.CLAMP));c.drawRect(0,0,w,h,p);
            p.setShader(new RadialGradient(w*.76f,h*.22f,d(w*.62f),new int[]{0x995d36e8,0x002a2a70},null,Shader.TileMode.CLAMP));c.drawRect(0,0,w,h,p);p.setShader(null);
            // storm streaks and stars
            for(int i=0;i<34;i++){float x=(i*97%d((int)(w/density))),y=(i*151%d((int)(h/density)));p.setColor(i%3==0?0x66ffcf70:0x5597aaff);c.drawCircle(x,y,d(i%3==0?2.2f:1.2f),p);}
            // distant island ridge
            p.setColor(0xff171b3c); android.graphics.Path ridge=new android.graphics.Path();ridge.moveTo(0,h*.42f);ridge.lineTo(w*.18f,h*.34f);ridge.lineTo(w*.34f,h*.41f);ridge.lineTo(w*.57f,h*.31f);ridge.lineTo(w*.78f,h*.4f);ridge.lineTo(w,h*.33f);ridge.lineTo(w,h*.58f);ridge.lineTo(0,h*.58f);ridge.close();c.drawPath(ridge,p);
            text(c,"RIFT CITY  •  FAN CONCEPT",d(22),d(43),11,0xff8deaff,true);
            text(c,"CROSSOVER",d(22),d(91),34,Color.WHITE,true);text(c,"ROULETTE",d(22),d(128),34,0xffffd36a,true);
            round(c,d(22),d(148),w-d(22),d(151),d(2),0xff6755bd);
            text(c,"WHO COULD DROP INTO THE ISLAND?",d(22),d(177),11,0xffc9c9ef,true);
            float cardTop=d(198),cardBottom=Math.min(h-d(116),d(480));
            round(c,d(22),cardTop,w-d(22),cardBottom,d(22),0xff20234c);
            p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(d(2));p.setColor(rarity[selected]);c.drawRoundRect(d(22),cardTop,w-d(22),cardBottom,d(22),d(22),p);p.setStyle(Paint.Style.FILL);
            // glow ring and mystery silhouette
            float cx=w*.5f, cy=cardTop+(cardBottom-cardTop)*.43f;
            p.setShader(new RadialGradient(cx,cy,d(112),new int[]{0x664b82ff,0x003c4cff},null,Shader.TileMode.CLAMP));c.drawCircle(cx,cy,d(112),p);p.setShader(null);
            p.setColor(0xff080d25);c.drawCircle(cx,cy-d(38),d(39),p);RectF body=new RectF(cx-d(66),cy+d(3),cx+d(66),cy+d(139));c.drawRoundRect(body,d(42),d(42),p);
            p.setColor(0xff101833);c.drawRoundRect(cx-d(95),cy+d(68),cx-d(49),cy+d(160),d(22),d(22),p);c.drawRoundRect(cx+d(49),cy+d(68),cx+d(95),cy+d(160),d(22),d(22),p);
            // bright eye visor
            round(c,cx-d(30),cy-d(44),cx+d(30),cy-d(31),d(7),rarity[selected]);
            round(c,d(39),cardBottom-d(91),w-d(39),cardBottom-d(88),d(2),0xff41466f);
            text(c,names[selected],d(43),cardBottom-d(58),20,Color.WHITE,true);
            text(c,tags[selected],d(43),cardBottom-d(35),10,rarity[selected],true);
            // rarity badge
            round(c,w-d(120),cardTop+d(18),w-d(40),cardTop+d(46),d(14),rarity[selected]);text(c,"MYSTERY",w-d(110),cardTop+d(37),10,0xff17152e,true);
            buttonTop=h-d(91);buttonBottom=h-d(29);
            p.setShader(new LinearGradient(d(22),buttonTop,w-d(22),buttonBottom,new int[]{0xff23baff,0xff7655ff,0xffe14edb},null,Shader.TileMode.CLAMP));c.drawRoundRect(d(22),buttonTop,w-d(22),buttonBottom,d(18),d(18),p);p.setShader(null);
            text(c,"✦  ROLL THE RIFT  ✦",d(47),buttonTop+d(39),18,Color.WHITE,true);
            text(c,"Fan-made concept • Not affiliated with Epic Games",d(22),h-d(9),8,0xffa9add0,false);
        }
        @Override public boolean onTouchEvent(MotionEvent e){if(e.getAction()==MotionEvent.ACTION_UP){if(e.getY()>=buttonTop){int next=selected;while(next==selected)next=random.nextInt(names.length);selected=next;invalidate();return true;}}return true;}
    }
}
