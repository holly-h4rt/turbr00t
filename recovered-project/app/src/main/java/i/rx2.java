package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rx2 implements ix {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final rx2 f13134;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final l00 f13135;

    public rx2(rx2 rx2Var, l00 l00Var) {
        this.f13134 = rx2Var;
        this.f13135 = l00Var;
    }

    @Override // i.ix
    public final jx getKey() {
        return p12.O;
    }

    @Override // i.kx
    /* renamed from: ۦۖۖ */
    public final kx mo5989(kx kxVar) {
        return y21.m10019(this, kxVar);
    }

    @Override // i.kx
    /* renamed from: ۦۖ۟ */
    public final ix mo5993(jx jxVar) {
        return y21.m9992(this, jxVar);
    }

    @Override // i.kx
    /* renamed from: ۦۖ۠ */
    public final kx mo5994(jx jxVar) {
        return y21.m10017(this, jxVar);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8929(l00 l00Var) {
        if (this.f13135 == l00Var) {
            jk.m6318("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        rx2 rx2Var = this.f13134;
        if (rx2Var != null) {
            rx2Var.m8929(l00Var);
        }
    }

    @Override // i.kx
    /* renamed from: ۦۗۦ */
    public final Object mo6005(Object obj, oq0 oq0Var) {
        return oq0Var.invoke(obj, this);
    }
}
