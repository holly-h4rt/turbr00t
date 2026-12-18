package org.jsoup.parser;

import org.jsoup.internal.Normalizer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ParseSettings {
    public static final ParseSettings htmlDefault = new ParseSettings(false, false);
    public static final ParseSettings preserveCase = new ParseSettings(true, true);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f18605;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean f18606;

    public ParseSettings(boolean z, boolean z2) {
        this.f18606 = z;
        this.f18605 = z2;
    }

    public String normalizeAttribute(String str) {
        String trim = str.trim();
        return !this.f18605 ? Normalizer.lowerCase(trim) : trim;
    }

    public String normalizeTag(String str) {
        String trim = str.trim();
        return !this.f18606 ? Normalizer.lowerCase(trim) : trim;
    }

    public boolean preserveAttributeCase() {
        return this.f18605;
    }

    public boolean preserveTagCase() {
        return this.f18606;
    }
}
