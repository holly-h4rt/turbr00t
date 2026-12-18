package com.dropbox.core.util;

import com.dropbox.core.util.DumpWriter;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class Dumpable {
    public abstract void dumpFields(DumpWriter dumpWriter);

    public String getTypeName() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        toString(sb);
        return sb.toString();
    }

    public final void toString(StringBuilder sb) {
        new DumpWriter.Plain(sb).v(this);
    }

    public final String toStringMultiline() {
        StringBuilder sb = new StringBuilder();
        toStringMultiline(sb, 0, true);
        return sb.toString();
    }

    public final void toStringMultiline(StringBuilder sb, int i2, boolean z) {
        new DumpWriter.Multiline(sb, 2, i2, z).v(this);
    }
}
