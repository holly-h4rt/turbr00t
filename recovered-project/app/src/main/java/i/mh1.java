package i;

import java.util.regex.Matcher;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mh1 extends d0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ t80 f9631;

    public mh1(t80 t80Var) {
        this.f9631 = t80Var;
    }

    @Override // i.t, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        String group = ((Matcher) this.f9631.f13863).group(i2);
        return group == null ? "" : group;
    }

    @Override // i.d0, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // i.d0, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }

    @Override // i.t
    /* renamed from: ۦۖ۫ */
    public final int mo3796() {
        return ((Matcher) this.f9631.f13863).groupCount() + 1;
    }
}
