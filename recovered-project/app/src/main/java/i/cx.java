package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class cx extends mg {
    private final kx _context;
    private transient bx intercepted;

    public cx(bx bxVar) {
        this(bxVar, bxVar != null ? bxVar.getContext() : null);
    }

    public cx(bx bxVar, kx kxVar) {
        super(bxVar);
        this._context = kxVar;
    }

    @Override // i.bx
    public kx getContext() {
        kx kxVar = this._context;
        kxVar.getClass();
        return kxVar;
    }

    public final bx intercepted() {
        bx bxVar = this.intercepted;
        if (bxVar == null) {
            nx nxVar = (nx) getContext().mo5993(p12.f11452);
            bxVar = nxVar != null ? new p70(nxVar, this) : this;
            this.intercepted = bxVar;
        }
        return bxVar;
    }

    @Override // i.mg
    public void releaseIntercepted() {
        bx bxVar = this.intercepted;
        if (bxVar != null && bxVar != this) {
            ix mo5993 = getContext().mo5993(p12.f11452);
            mo5993.getClass();
            p70 p70Var = (p70) bxVar;
            p70Var.m8125();
            qn m8123 = p70Var.m8123();
            if (m8123 != null) {
                m8123.m8670();
            }
        }
        this.intercepted = zs.f17461;
    }
}
