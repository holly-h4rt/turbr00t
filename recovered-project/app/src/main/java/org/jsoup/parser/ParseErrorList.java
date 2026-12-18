package org.jsoup.parser;

import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ParseErrorList extends ArrayList<ParseError> {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f18603;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f18604;

    public ParseErrorList(int i2, int i3) {
        super(i2);
        this.f18603 = i2;
        this.f18604 = i3;
    }

    public static ParseErrorList noTracking() {
        return new ParseErrorList(0, 0);
    }

    public static ParseErrorList tracking(int i2) {
        return new ParseErrorList(16, i2);
    }

    @Override // java.util.ArrayList
    public Object clone() {
        return super.clone();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m11164() {
        return size() < this.f18604;
    }
}
