package i;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fm {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ArrayList f5668 = null;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f5667 = 0;

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f5668.iterator();
        while (it.hasNext()) {
            sb.append((gm) it.next());
            sb.append(' ');
        }
        sb.append('(');
        return f30.m5297(sb, this.f5667, ')');
    }
}
