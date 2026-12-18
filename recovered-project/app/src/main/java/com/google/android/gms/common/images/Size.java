package com.google.android.gms.common.images;

import i.jk;
import i.zw1;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Size {
    private final int zaa;
    private final int zab;

    public Size(int i2, int i3) {
        this.zaa = i2;
        this.zab = i3;
    }

    public static Size parseSize(String str) {
        if (str == null) {
            jk.m6316("string must not be null");
            return null;
        }
        int indexOf = str.indexOf(42);
        if (indexOf < 0) {
            indexOf = str.indexOf(R.styleable.AppCompatTheme_windowFixedHeightMajor);
        }
        if (indexOf >= 0) {
            try {
                return new Size(Integer.parseInt(str.substring(0, indexOf)), Integer.parseInt(str.substring(indexOf + 1)));
            } catch (NumberFormatException unused) {
            }
        }
        throw zaa(str);
    }

    private static NumberFormatException zaa(String str) {
        throw new NumberFormatException(zw1.m10438(new StringBuilder(str.length() + 16), "Invalid Size: \"", str, "\""));
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this != obj) {
            if (!(obj instanceof Size)) {
                return false;
            }
            Size size = (Size) obj;
            if (this.zaa != size.zaa || this.zab != size.zab) {
                return false;
            }
        }
        return true;
    }

    public int getHeight() {
        return this.zab;
    }

    public int getWidth() {
        return this.zaa;
    }

    public int hashCode() {
        int i2 = this.zaa;
        return this.zab ^ ((i2 >>> 16) | (i2 << 16));
    }

    public String toString() {
        int i2 = this.zaa;
        int length = String.valueOf(i2).length();
        int i3 = this.zab;
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(i3).length());
        sb.append(i2);
        sb.append("x");
        sb.append(i3);
        return sb.toString();
    }
}
