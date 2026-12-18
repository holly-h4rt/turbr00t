package com.aspsine.multithreaddownload.util;

import android.content.Context;
import android.graphics.Bitmap;
import i.k01;
import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class HomeTabInfo implements k01 {
    public static final String ACTIVE_FRAG_POS = "3";
    public static final String ALL_FRAG_POS = "1";
    public static final String DOWNLOADING_FRAG_POS = "2";
    public static final String ERROR_FRAG_POS = "7";
    public static final String FINISHED_FRAG_POS = "6";
    public static final String INACTIVE_FRAG_POS = "4";
    public static final String MISSING_FILES_FRAG_POS = "8";
    public static final String SCHEDULED_FILES_FRAG_POS = "9";
    public static final String SCHEDULER_FRAG_POS = "10";
    public static final String STARTED_FRAG_POS = "11";
    public static final String UNFINISHED_FRAG_POS = "5";

    @md2("k")
    @xh0
    private String key;

    @md2("o")
    @xh0
    private int orderId;

    @md2("s")
    @xh0
    private boolean selected;
    private CharSequence title;

    public HomeTabInfo() {
        this.orderId = -1;
    }

    public HomeTabInfo(String str, int i2, boolean z, CharSequence charSequence) {
        this.key = str;
        this.orderId = i2;
        this.selected = z;
        this.title = charSequence;
    }

    public HomeTabInfo copy() {
        return new HomeTabInfo(this.key, this.orderId, this.selected, this.title);
    }

    @Override // i.k01, i.n01
    public /* bridge */ /* synthetic */ Bitmap getIconBitmap() {
        return null;
    }

    @Override // i.k01
    public /* bridge */ /* synthetic */ String getIconKey() {
        return null;
    }

    @Override // i.k01
    public /* bridge */ /* synthetic */ int getIconResDark() {
        return 0;
    }

    @Override // i.k01
    public /* bridge */ /* synthetic */ int getIconResLight() {
        return 0;
    }

    public String getKey() {
        return this.key;
    }

    @Override // i.k01
    public CharSequence getName(Context context) {
        return this.title;
    }

    public int getOrderId() {
        return this.orderId;
    }

    @Override // i.k01
    public boolean isDisabled() {
        return false;
    }

    @Override // i.k01, i.n01
    public boolean isSelected() {
        return this.selected;
    }

    @Override // i.k01
    public k01 setIconBitmap(Bitmap bitmap) {
        return this;
    }

    public void setKey(String str) {
        this.key = str;
    }

    @Override // i.k01
    public void setOrderId(int i2) {
        this.orderId = i2;
    }

    @Override // i.k01, i.n01
    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setTitle(CharSequence charSequence) {
        this.title = charSequence;
    }

    public String toString() {
        CharSequence charSequence = this.title;
        return charSequence == null ? "" : charSequence.toString();
    }
}
