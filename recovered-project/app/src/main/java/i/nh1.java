package i;

import java.util.Iterator;
import java.util.regex.Matcher;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nh1 extends t {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ t80 f10250;

    public nh1(t80 t80Var) {
        this.f10250 = t80Var;
    }

    @Override // i.t, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof lh1) {
            return super.contains((lh1) obj);
        }
        return false;
    }

    @Override // i.t, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ns2(new os2(new ia(new p21(0, size() - 1, 1), 1), new s(this, 2)));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final lh1 m7544(int i2) {
        Matcher matcher = (Matcher) this.f10250.f13863;
        r21 m3648 = b23.m3648(matcher.start(i2), matcher.end(i2));
        if (m3648.f11475 < 0) {
            return null;
        }
        String group = matcher.group(i2);
        group.getClass();
        return new lh1(group, m3648);
    }

    @Override // i.t
    /* renamed from: ۦۖ۫ */
    public final int mo3796() {
        return ((Matcher) this.f10250.f13863).groupCount() + 1;
    }
}
