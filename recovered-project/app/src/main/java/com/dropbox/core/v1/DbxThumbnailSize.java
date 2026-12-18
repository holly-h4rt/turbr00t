package com.dropbox.core.v1;

import acr.browser.lightning.view.Barcode;
import com.google.android.material.internal.ViewUtils;
import i.vs1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxThumbnailSize {
    public final int height;
    public final String ident;
    public final int width;
    public static final DbxThumbnailSize w32h32 = new DbxThumbnailSize("xs", 32, 32);
    public static final DbxThumbnailSize w64h64 = new DbxThumbnailSize("s", 64, 64);
    public static final DbxThumbnailSize w128h128 = new DbxThumbnailSize("m", 128, 128);
    public static final DbxThumbnailSize w640h480 = new DbxThumbnailSize("l", 640, 480);
    public static final DbxThumbnailSize w1024h768 = new DbxThumbnailSize("xl", Barcode.UPC_E, ViewUtils.EDGE_TO_EDGE_FLAGS);

    public DbxThumbnailSize(String str, int i2, int i3) {
        this.ident = str;
        this.width = i2;
        this.height = i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.ident);
        sb.append(" ");
        sb.append(this.width);
        sb.append("x");
        return vs1.m9731(sb, this.height, ")");
    }
}
