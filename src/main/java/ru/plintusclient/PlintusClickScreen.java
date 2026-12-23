package ru.plintusclient;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

public class PlintusClickScreen extends Screen {
    private static final String[] CATEGORIES = {"Combat", "Visuals", "Misc", "Movement", "Player", "Settings"};
    private static final String[][] ITEMS = {
        {"No combat automation enabled in this build"},
        {"ESP (not implemented)", "Nametags (vanilla)", "SkeletonESP (not implemented)"},
        {"Victory message (not implemented)"},
        {"No movement modules"},
        {"HUD"},
        {"Watermark", "FPS", "Coordinates"}
    };
    private int category = 5;

    public PlintusClickScreen() { super(new LiteralText("PlintusClient")); }

    private boolean value(int cat, int item) {
        if (cat == 4 && item == 0) return ClientConfig.hud;
        if (cat == 5 && item == 0) return ClientConfig.showWatermark;
        if (cat == 5 && item == 1) return ClientConfig.showFps;
        if (cat == 5 && item == 2) return ClientConfig.showCoords;
        return false;
    }

    private void toggle(int cat, int item) {
        if (cat == 4 && item == 0) ClientConfig.hud = !ClientConfig.hud;
        if (cat == 5 && item == 0) ClientConfig.showWatermark = !ClientConfig.showWatermark;
        if (cat == 5 && item == 1) ClientConfig.showFps = !ClientConfig.showFps;
        if (cat == 5 && item == 2) ClientConfig.showCoords = !ClientConfig.showCoords;
        ClientConfig.save();
    }

    @Override
    public void render(MatrixStack m, int mx, int my, float delta) {
        renderBackground(m);
        int w=390,h=250,l=(width-w)/2,t=(height-h)/2;
        fill(m,l,t,l+w,t+h,0xE51A2030);
        fill(m,l,t,l+w,t+3,0xFFD8B4FE);
        drawTextWithShadow(m,textRenderer,"P  PlintusClient",l+18,t+17,0xFFF3F4F6);
        drawTextWithShadow(m,textRenderer,"FABRIC 1.16.5",l+18,t+31,0xFFB8A7D9);
        for(int i=0;i<CATEGORIES.length;i++){
            int yy=t+55+i*28;
            fill(m,l+14,yy,l+126,yy+22,i==category?0xFF59436F:0x553A4052);
            drawTextWithShadow(m,textRenderer,CATEGORIES[i],l+23,yy+7,0xFFF3F4F6);
        }
        drawTextWithShadow(m,textRenderer,CATEGORIES[category],l+148,t+58,0xFFD8B4FE);
        for(int i=0;i<ITEMS[category].length;i++){
            int yy=t+91+i*34;
            fill(m,l+140,yy-5,l+w-14,yy+23,0x663B4052);
            drawTextWithShadow(m,textRenderer,ITEMS[category][i],l+149,yy+4,0xFFF3F4F6);
            String state=value(category,i)?"ON":"—";
            drawTextWithShadow(m,textRenderer,state,l+w-48,yy+4,value(category,i)?0xFFD8B4FE:0xFF9CA3AF);
        }
        drawTextWithShadow(m,textRenderer,"Right Shift: menu  •  ESC: close",l+148,t+h-24,0xFF9CA3AF);
        super.render(m,mx,my,delta);
    }

    @Override
    public boolean mouseClicked(double mx,double my,int button){
        if(button!=0)return super.mouseClicked(mx,my,button);
        int w=390,h=250,l=(width-w)/2,t=(height-h)/2;
        for(int i=0;i<CATEGORIES.length;i++){
            int yy=t+55+i*28;
            if(mx>=l+14&&mx<=l+126&&my>=yy&&my<=yy+22){category=i;return true;}
        }
        for(int i=0;i<ITEMS[category].length;i++){
            int yy=t+91+i*34;
            if(mx>=l+140&&mx<=l+w-14&&my>=yy-5&&my<=yy+23){toggle(category,i);return true;}
        }
        return super.mouseClicked(mx,my,button);
    }
    @Override public boolean shouldPause(){return false;}
}
