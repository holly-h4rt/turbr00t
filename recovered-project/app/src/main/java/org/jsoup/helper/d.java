package org.jsoup.helper;

import com.google.re2j.Matcher;
import org.jsoup.helper.Regex;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d implements Regex.Matcher {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Matcher f18450;

    public d(Matcher matcher) {
        this.f18450 = matcher;
    }

    @Override // org.jsoup.helper.Regex.Matcher
    public final boolean find() {
        try {
            return this.f18450.find();
        } catch (OutOfMemoryError | StackOverflowError unused) {
            throw new ValidationException("Pattern complexity error");
        }
    }
}
