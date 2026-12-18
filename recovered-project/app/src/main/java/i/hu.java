package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hu extends gl {
    public final al O;

    public hu(int i2, al alVar) {
        super(i2);
        this.O = alVar;
        if (alVar == al.f2770) {
            c53.m3923(a42.f2510.getOrCreateKotlinClass(gl.class).getSimpleName(), "This implementation does not support suspension for senders, use ", " instead");
            throw null;
        }
        if (i2 >= 1) {
            return;
        }
        jk.m6317(f30.m5269(i2, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    @Override // i.gl, i.zc2
    /* renamed from: ۦۖۨ */
    public final Object mo5658(bx bxVar, Object obj) {
        if (m5930(obj, true) instanceof ip) {
            throw m5672();
        }
        return zw2.f17509;
    }

    @Override // i.gl, i.zc2
    /* renamed from: ۦۖ۬ */
    public final Object mo5659(Object obj) {
        return m5930(obj, false);
    }

    @Override // i.gl
    /* renamed from: ۦۗۦ */
    public final boolean mo5669() {
        return this.O == al.f2771;
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final Object m5930(Object obj, boolean z) {
        if (this.O != al.f2773) {
            return m5677(obj);
        }
        Object mo5659 = super.mo5659(obj);
        return (!(mo5659 instanceof jp) || (mo5659 instanceof ip)) ? mo5659 : zw2.f17509;
    }
}
