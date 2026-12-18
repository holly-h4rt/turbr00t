package org.jsoup.internal;

import i.wz1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class QuietAppendable {
    public static QuietAppendable wrap(Appendable appendable) {
        return appendable instanceof StringBuilder ? new wz1((StringBuilder) appendable, 1) : new wz1(appendable, 0);
    }

    public abstract QuietAppendable append(char c);

    public abstract QuietAppendable append(CharSequence charSequence);

    public abstract QuietAppendable append(char[] cArr, int i2, int i3);
}
