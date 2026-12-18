package com.dropbox.core.stone;

import i.cu1;
import i.f61;
import i.o61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class CompositeSerializer<T> extends StoneSerializer<T> {
    protected static final String TAG_FIELD = ".tag";

    public static boolean hasTag(f61 f61Var) {
        return ((cu1) f61Var).f3865 == o61.f10578 && TAG_FIELD.equals(f61Var.mo4081());
    }

    public static String readTag(f61 f61Var) {
        if (!hasTag(f61Var)) {
            return null;
        }
        f61Var.mo5318();
        String stringValue = StoneSerializer.getStringValue(f61Var);
        f61Var.mo5318();
        return stringValue;
    }

    public void writeTag(String str, w51 w51Var) {
        if (str != null) {
            w51Var.m9772(TAG_FIELD, str);
        }
    }
}
