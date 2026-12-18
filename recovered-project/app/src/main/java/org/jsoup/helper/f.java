package org.jsoup.helper;

import java.util.regex.Matcher;
import org.jsoup.helper.Regex;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f implements Regex.Matcher {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Matcher f18453;

    public f(Matcher matcher) {
        this.f18453 = matcher;
    }

    @Override // org.jsoup.helper.Regex.Matcher
    public final boolean find() {
        return this.f18453.find();
    }
}
