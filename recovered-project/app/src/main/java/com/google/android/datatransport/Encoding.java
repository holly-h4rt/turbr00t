package com.google.android.datatransport;

import i.jk;
import i.vs1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Encoding {
    private final String name;

    private Encoding(String str) {
        if (str != null) {
            this.name = str;
        } else {
            jk.m6313("name is null");
            throw null;
        }
    }

    public static Encoding of(String str) {
        return new Encoding(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Encoding) {
            return this.name.equals(((Encoding) obj).name);
        }
        return false;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() ^ 1000003;
    }

    public String toString() {
        return vs1.m9757(new StringBuilder("Encoding{name=\""), this.name, "\"}");
    }
}
