package com.aspsine.multithreaddownload.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class TileInfo {
    private int actionId;
    private String actionName;
    private Bitmap iconBitmap;
    private int iconResDark;
    private int iconResLight;

    @md2("b")
    @xh0
    private String label;

    @md2("c")
    @xh0
    private String subtitle;

    @md2("a")
    @xh0
    private int tileId;

    public TileInfo() {
    }

    public TileInfo(int i2, int i3) {
        this.tileId = i2;
        this.actionId = i3;
    }

    public Icon createIcon(Context context) {
        try {
            Bitmap bitmap = this.iconBitmap;
            if (bitmap != null) {
                return Icon.createWithBitmap(bitmap);
            }
        } catch (Throwable unused) {
        }
        return Icon.createWithResource(context, this.iconResDark);
    }

    public int getActionId() {
        return this.actionId;
    }

    public String getActionName() {
        return this.actionName;
    }

    public Bitmap getIconBitmap() {
        return this.iconBitmap;
    }

    public String getIconKey() {
        return "tile_" + this.tileId;
    }

    public int getIconResDark() {
        return this.iconResDark;
    }

    public int getIconResLight() {
        return this.iconResLight;
    }

    public String getLabel() {
        return this.label;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public int getTileId() {
        return this.tileId;
    }

    public void setActionId(int i2) {
        this.actionId = i2;
    }

    public void setActionName(String str) {
        this.actionName = str;
    }

    public void setIconBitmap(Bitmap bitmap) {
        this.iconBitmap = bitmap;
    }

    public void setIconResDark(int i2) {
        this.iconResDark = i2;
    }

    public void setIconResLight(int i2) {
        this.iconResLight = i2;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public void setTileId(int i2) {
        this.tileId = i2;
    }
}
