package i;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kt2 implements n01 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f8574;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f8575;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f8576;

    public kt2(String str, String str2, boolean z) {
        this.f8574 = str;
        this.f8575 = str2;
        this.f8576 = z;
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
        return this.f8575;
    }

    @Override // i.n01
    public final CharSequence getSubName() {
        return this.f8574;
    }

    @Override // i.n01
    public final boolean isMatch(Pattern pattern) {
        return pattern == null || pattern.matcher(this.f8575).find() || pattern.matcher(this.f8574).find();
    }

    @Override // i.n01
    public final boolean isSelected() {
        return this.f8576;
    }

    @Override // i.n01
    public final void setSelected(boolean z) {
        this.f8576 = z;
    }
}
