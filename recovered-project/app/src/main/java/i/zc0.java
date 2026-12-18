package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zc0 implements cd2, ad0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f17235;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final cd2 f17236;

    public zc0(cd2 cd2Var, int i2) {
        cd2Var.getClass();
        this.f17236 = cd2Var;
        this.f17235 = i2;
        if (i2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i2 + '.').toString());
    }

    @Override // i.cd2
    public final Iterator iterator() {
        return new yc0(this);
    }

    @Override // i.ad0
    /* renamed from: ۦۖ۫ */
    public final cd2 mo3449(int i2) {
        int i3 = this.f17235 + i2;
        return i3 < 0 ? new zc0(this, i2) : new zc0(this.f17236, i3);
    }
}
