package org.jsoup.helper;

import java.util.regex.Pattern;
import org.jsoup.helper.Regex;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e extends Regex {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final Pattern f18451 = Pattern.compile("");

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final com.google.re2j.Pattern f18452;

    public e(com.google.re2j.Pattern pattern) {
        super(f18451);
        this.f18452 = pattern;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static e m11043(String str) {
        try {
            return new e(com.google.re2j.Pattern.compile(str));
        } catch (OutOfMemoryError | StackOverflowError unused) {
            throw new ValidationException("Pattern complexity error");
        } catch (RuntimeException e) {
            throw new ValidationException("Pattern syntax error: " + e.getMessage());
        }
    }

    @Override // org.jsoup.helper.Regex
    public final Regex.Matcher matcher(CharSequence charSequence) {
        return new d(this.f18452.matcher(charSequence));
    }

    @Override // org.jsoup.helper.Regex
    public final String toString() {
        return this.f18452.toString();
    }
}
