package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class u extends i51 implements bx, tx {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final kx f14319;

    public u(kx kxVar, boolean z) {
        super(z);
        m6001((a51) kxVar.mo5993(p12.f11460));
        this.f14319 = kxVar.mo5989(this);
    }

    @Override // i.bx
    public final kx getContext() {
        return this.f14319;
    }

    @Override // i.bx
    public final void resumeWith(Object obj) {
        Throwable m3675 = b62.m3675(obj);
        if (m3675 != null) {
            obj = new at(false, m3675);
        }
        Object m5995 = m5995(obj);
        if (m5995 != b23.f2962) {
            mo3437(m5995);
        }
    }

    @Override // i.i51
    /* renamed from: ۥۡ۬ۗ */
    public final String mo5988() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // i.i51
    /* renamed from: ۦۗۚ */
    public final void mo5998(bt btVar) {
        bd3.m3758(this.f14319, btVar);
    }

    @Override // i.tx
    /* renamed from: ۦۗۢ */
    public final kx mo5326() {
        return this.f14319;
    }

    /* renamed from: ۦۘۗ */
    public void mo8743(boolean z, Throwable th) {
    }

    @Override // i.i51
    /* renamed from: ۦۘۢ */
    public final void mo6016(Object obj) {
        if (!(obj instanceof at)) {
            mo8744(obj);
            return;
        }
        at atVar = (at) obj;
        mo8743(at.f2841.get(atVar) == 1, atVar.f2842);
    }

    /* renamed from: ۦۙ۫ */
    public void mo8744(Object obj) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final void m9411(wx wxVar, u uVar, oq0 oq0Var) {
        int ordinal = wxVar.ordinal();
        zw2 zw2Var = zw2.f17509;
        if (ordinal == 0) {
            try {
                ji.m6285(y21.m9996(((mg) oq0Var).create(uVar, this)), zw2Var);
                return;
            } finally {
                th = th;
                if (th instanceof o70) {
                    th = ((o70) th).f10596;
                }
                resumeWith(qk0.m8561(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                y21.m9996(((mg) oq0Var).create(uVar, this)).resumeWith(zw2Var);
                return;
            }
            if (ordinal != 3) {
                jw0.m6365();
                return;
            }
            try {
                kx kxVar = this.f14319;
                Object m8543 = qe3.m8543(kxVar, null);
                try {
                    uv2.m9564(2, oq0Var);
                    Object invoke = oq0Var.invoke(uVar, this);
                    if (invoke != ux.f14912) {
                        resumeWith(invoke);
                    }
                } finally {
                    qe3.m8522(kxVar, m8543);
                }
            } catch (Throwable th) {
                th = th;
            }
        }
    }
}
