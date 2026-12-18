package com.aspsine.multithreaddownload.util;

import android.content.Context;
import android.graphics.Bitmap;
import i.k01;
import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class BrowserElementLongPressMenuOptionInfo implements k01 {

    @md2("a")
    @xh0
    private String id;
    private CharSequence name;

    @md2("c")
    @xh0
    private int orderId;

    @md2("b")
    @xh0
    private boolean selected;

    public BrowserElementLongPressMenuOptionInfo() {
    }

    public BrowserElementLongPressMenuOptionInfo(String str, int i2) {
        this.id = str;
        this.selected = true;
        this.orderId = i2;
    }

    public BrowserElementLongPressMenuOptionInfo(String str, CharSequence charSequence, boolean z, int i2) {
        this.id = str;
        this.name = charSequence;
        this.selected = z;
        this.orderId = i2;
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

    public String getId() {
        return this.id;
    }

    public CharSequence getName() {
        return this.name;
    }

    @Override // i.k01
    public CharSequence getName(Context context) {
        return this.name;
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

    public void setId(String str) {
        this.id = str;
    }

    public void setName(CharSequence charSequence) {
        this.name = charSequence;
    }

    @Override // i.k01
    public void setOrderId(int i2) {
        this.orderId = i2;
    }

    @Override // i.k01, i.n01
    public void setSelected(boolean z) {
        this.selected = z;
    }
}
