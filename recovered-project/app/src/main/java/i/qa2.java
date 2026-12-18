package i;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qa2 implements Iterable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public na2 f12149;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public na2 f12150;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final WeakHashMap f12152 = new WeakHashMap();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f12151 = 0;

    public final boolean equals(Object obj) {
        ma2 ma2Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof qa2) {
            qa2 qa2Var = (qa2) obj;
            if (this.f12151 == qa2Var.f12151) {
                Iterator it = iterator();
                Iterator it2 = qa2Var.iterator();
                while (true) {
                    ma2Var = (ma2) it;
                    if (!ma2Var.hasNext()) {
                        break;
                    }
                    ma2 ma2Var2 = (ma2) it2;
                    if (!ma2Var2.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) ma2Var.next();
                    Object next = ma2Var2.next();
                    if (entry != null) {
                        if (!entry.equals(next)) {
                            break;
                        }
                    } else if (next != null) {
                        break;
                    }
                }
                if (!ma2Var.hasNext() && !((ma2) it2).hasNext()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i2 = 0;
        while (true) {
            ma2 ma2Var = (ma2) it;
            if (!ma2Var.hasNext()) {
                return i2;
            }
            i2 += ((Map.Entry) ma2Var.next()).hashCode();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Iterator, i.ma2, java.lang.Object] */
    @Override // java.lang.Iterable
    public final Iterator iterator() {
        na2 na2Var = this.f12149;
        na2 na2Var2 = this.f12150;
        ?? obj = new Object();
        obj.f9513 = na2Var2;
        obj.f9514 = na2Var;
        this.f12152.put(obj, Boolean.FALSE);
        return obj;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ma2 ma2Var = (ma2) it;
            if (!ma2Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) ma2Var.next()).toString());
            if (ma2Var.hasNext()) {
                sb.append(", ");
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object m8388(Object obj, va1 va1Var) {
        for (na2 na2Var = this.f12149; na2Var != null; na2Var = na2Var.f10164) {
            if (na2Var.f10161.equals(obj)) {
                return na2Var.f10162;
            }
        }
        na2 na2Var2 = new na2(obj, va1Var);
        this.f12151++;
        na2 na2Var3 = this.f12150;
        if (na2Var3 == null) {
            this.f12149 = na2Var2;
        } else {
            na2Var3.f10164 = na2Var2;
            na2Var2.f10163 = na2Var3;
        }
        this.f12150 = na2Var2;
        return null;
    }
}
