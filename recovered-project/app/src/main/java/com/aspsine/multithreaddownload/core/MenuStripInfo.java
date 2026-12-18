package com.aspsine.multithreaddownload.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import i.d43;
import i.k01;
import i.md2;
import i.xh0;
import java.io.File;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MenuStripInfo implements k01 {
    private static final int WEBPAGE_SHORTCUT = 73;

    @md2("a")
    @xh0
    protected int actionId;

    @md2("d")
    @xh0
    protected boolean applyIconColor;

    @md2("b")
    @xh0
    protected String data;

    @md2("e")
    @xh0
    protected boolean data2;
    protected boolean disabled;
    protected Bitmap iconBitmap;
    protected int iconResDark;
    protected int iconResLight;
    protected String label;
    protected String labelAdditional;
    protected int labelRes;

    @md2("c")
    @xh0
    protected int orderId;
    protected boolean selected;

    public MenuStripInfo() {
        this.labelRes = 0;
        this.disabled = false;
        this.selected = false;
    }

    public MenuStripInfo(int i2, String str, String str2, boolean z, int i3, int i4, int i5, String str3, Bitmap bitmap, boolean z2) {
        this.disabled = false;
        this.selected = false;
        this.actionId = i2;
        this.label = str;
        this.data = str2;
        this.data2 = z;
        this.iconResDark = i4;
        this.iconResLight = i3;
        this.labelRes = i5;
        this.labelAdditional = str3;
        this.iconBitmap = bitmap;
        this.applyIconColor = z2;
    }

    public MenuStripInfo copySettingsOnly() {
        return new MenuStripInfo(this.actionId, this.label, this.data, this.data2, this.iconResLight, this.iconResDark, this.labelRes, this.labelAdditional, this.iconBitmap, this.applyIconColor);
    }

    public int getActionId() {
        return this.actionId;
    }

    public String getData() {
        return this.data;
    }

    public boolean getData2() {
        return this.data2;
    }

    @Override // i.k01, i.n01
    public Bitmap getIconBitmap() {
        return this.iconBitmap;
    }

    public File getIconFile(File file) {
        File file2 = new File(file, getIconKey() + ".png");
        if (file2.exists()) {
            return file2;
        }
        return new File(file, getLegacyIconKey() + ".png");
    }

    @Override // i.k01
    public String getIconKey() {
        StringBuilder sb;
        String m4429;
        if (this.data == null || this.actionId != 73) {
            sb = new StringBuilder();
            sb.append(this.actionId);
            sb.append("_");
            m4429 = d43.m4429(this.data);
        } else {
            sb = new StringBuilder();
            sb.append(this.actionId);
            sb.append("_v2_");
            m4429 = d43.m4275(this.data);
        }
        sb.append(m4429.hashCode());
        return sb.toString();
    }

    @Override // i.k01
    public int getIconResDark() {
        return this.iconResDark;
    }

    @Override // i.k01
    public int getIconResLight() {
        return this.iconResLight;
    }

    public String getLabel() {
        return this.label;
    }

    public String getLegacyIconKey() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.actionId);
        sb.append("_");
        String str = this.data;
        sb.append(((str == null || this.actionId != 73) ? d43.m4429(str) : str.toLowerCase(Locale.ROOT)).hashCode());
        return sb.toString();
    }

    @Override // i.k01
    public CharSequence getName(Context context) {
        int i2 = this.labelRes;
        String str = this.labelAdditional;
        if (i2 == 0) {
            return d43.m4429(str);
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i3 = this.labelRes;
        return isEmpty ? context.getString(i3) : TextUtils.concat(context.getString(i3), " - ", this.labelAdditional).toString();
    }

    public int getOrderId() {
        return this.orderId;
    }

    public boolean isApplyIconColor() {
        return this.applyIconColor;
    }

    @Override // i.k01
    public boolean isDisabled() {
        return this.disabled;
    }

    @Override // i.k01, i.n01
    public boolean isSelected() {
        return this.selected;
    }

    public MenuStripInfo setActionId(int i2) {
        this.actionId = i2;
        return this;
    }

    public void setApplyIconColor(boolean z) {
        this.applyIconColor = z;
    }

    public MenuStripInfo setData(String str) {
        this.data = str;
        return this;
    }

    public MenuStripInfo setData2(boolean z) {
        this.data2 = z;
        return this;
    }

    public MenuStripInfo setDisabled(boolean z) {
        this.disabled = z;
        return this;
    }

    @Override // i.k01
    public MenuStripInfo setIconBitmap(Bitmap bitmap) {
        this.iconBitmap = bitmap;
        return this;
    }

    public MenuStripInfo setIconResDark(int i2) {
        this.iconResDark = i2;
        return this;
    }

    public MenuStripInfo setIconResLight(int i2) {
        this.iconResLight = i2;
        return this;
    }

    public MenuStripInfo setLabel(String str) {
        this.label = str;
        return this;
    }

    public MenuStripInfo setLabelAdditional(String str) {
        this.labelAdditional = str;
        return this;
    }

    public MenuStripInfo setLabelRes(int i2) {
        this.labelRes = i2;
        return this;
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
