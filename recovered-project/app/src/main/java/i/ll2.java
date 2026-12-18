package i;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ll2 implements n01 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f9032;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f9033;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f9034;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f9035;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean f9036;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f9037;

    public ll2(int i2, String str, String str2, boolean z, int i3) {
        this.f9034 = i2;
        this.f9035 = str;
        this.f9037 = str2;
        this.f9036 = z;
        this.f9032 = i3;
    }

    @Override // i.n01
    public final Bitmap getIconBitmap() {
        return null;
    }

    @Override // i.n01
    public final Drawable getIconDrawable() {
        return null;
    }

    @Override // i.n01
    public final CharSequence getName() {
        return this.f9037;
    }

    @Override // i.n01
    public final CharSequence getSubName() {
        return this.f9035;
    }

    @Override // i.n01
    public final boolean isMatch(Pattern pattern) {
        if (pattern == null) {
            return true;
        }
        String str = this.f9037;
        if (!TextUtils.isEmpty(str) && pattern.matcher(str).find()) {
            return true;
        }
        String str2 = this.f9035;
        return !TextUtils.isEmpty(str2) && pattern.matcher(str2).find();
    }

    @Override // i.n01
    public final boolean isSelected() {
        return this.f9033;
    }

    @Override // i.n01
    public final void setSelected(boolean z) {
        this.f9033 = z;
    }
}
