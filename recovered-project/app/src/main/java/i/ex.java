package i;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ex implements n01 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f5249;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f5250;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f5251;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f5252;

    public ex(String str, String str2) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (lowerCase.startsWith("http://") || lowerCase.startsWith("https://")) {
            this.f5249 = str;
            str = d43.m4508(str);
        } else {
            this.f5249 = str.startsWith(".") ? "https://".concat(str.substring(1)) : "https://".concat(str);
        }
        this.f5250 = str;
        this.f5252 = str2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ex m5222(String str, String str2) {
        ex exVar = new ex(str, str2);
        String str3 = exVar.f5250;
        if (!TextUtils.isEmpty(str3)) {
            HashMap hashMap = d43.O;
            if (str3.matches("[\u0000-\u0080]+")) {
                return exVar;
            }
        }
        return null;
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
        return this.f5250;
    }

    @Override // i.n01
    public final CharSequence getSubName() {
        return this.f5252;
    }

    @Override // i.n01
    public final boolean isMatch(Pattern pattern) {
        if (pattern == null) {
            return true;
        }
        String str = this.f5250;
        return !TextUtils.isEmpty(str) && pattern.matcher(str).find();
    }

    @Override // i.n01
    public final boolean isSelected() {
        return this.f5251;
    }

    @Override // i.n01
    public final void setSelected(boolean z) {
        this.f5251 = z;
    }
}
