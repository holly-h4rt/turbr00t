package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dk0 implements cd2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f4508;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final cd2 f4509;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final mq0 f4510;

    public dk0(cd2 cd2Var, boolean z, mq0 mq0Var) {
        mq0Var.getClass();
        this.f4509 = cd2Var;
        this.f4508 = z;
        this.f4510 = mq0Var;
    }

    @Override // i.cd2
    public final Iterator iterator() {
        return new ck0(this);
    }
}
