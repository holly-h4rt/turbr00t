package i;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v20 implements cd2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f14959;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f14960 = 2;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final nq0 f14961;

    public v20(cd2 cd2Var, mq0 mq0Var) {
        mq0Var.getClass();
        this.f14959 = cd2Var;
        this.f14961 = mq0Var;
    }

    public v20(el0 el0Var, oq0 oq0Var) {
        this.f14959 = el0Var;
        this.f14961 = oq0Var;
    }

    public v20(lq0 lq0Var, mq0 mq0Var) {
        mq0Var.getClass();
        this.f14959 = lq0Var;
        this.f14961 = mq0Var;
    }

    public v20(CharSequence charSequence, oq0 oq0Var) {
        charSequence.getClass();
        this.f14959 = charSequence;
        this.f14961 = oq0Var;
    }

    @Override // i.cd2
    public final Iterator iterator() {
        int i2 = this.f14960;
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? new hr0(this) : new ck0(this) : new hr0(this, (byte) 0) : new u20(this);
    }
}
