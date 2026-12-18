package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ia2 extends cx implements wl0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public bx f7122;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final wl0 f7123;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final kx f7124;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public kx f7125;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f7126;

    public ia2(wl0 wl0Var, kx kxVar) {
        super(zs.f17462, vf0.f15229);
        this.f7123 = wl0Var;
        this.f7124 = kxVar;
        this.f7126 = ((Number) kxVar.mo6005(0, new us(5))).intValue();
    }

    @Override // i.mg, i.vx
    public final vx getCallerFrame() {
        bx bxVar = this.f7122;
        if (bxVar instanceof vx) {
            return (vx) bxVar;
        }
        return null;
    }

    @Override // i.cx, i.bx
    public final kx getContext() {
        kx kxVar = this.f7125;
        return kxVar == null ? vf0.f15229 : kxVar;
    }

    @Override // i.mg
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        Throwable m3675 = b62.m3675(obj);
        if (m3675 != null) {
            this.f7125 = new rc0(getContext(), m3675);
        }
        bx bxVar = this.f7122;
        if (bxVar != null) {
            bxVar.resumeWith(obj);
        }
        return ux.f14912;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object m6084(bx bxVar, Object obj) {
        kx context = bxVar.getContext();
        bd3.m3763(context);
        kx kxVar = this.f7125;
        if (kxVar != context) {
            if (kxVar instanceof rc0) {
                throw new IllegalStateException(dj2.m4849("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((rc0) kxVar).f12864 + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.mo6005(0, new la2(this, 0))).intValue() != this.f7126) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f7124 + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f7125 = context;
        }
        this.f7122 = bxVar;
        pq0 pq0Var = ka2.f8316;
        wl0 wl0Var = this.f7123;
        wl0Var.getClass();
        Object invoke = pq0Var.invoke(wl0Var, obj, this);
        if (!y21.m9980(invoke, ux.f14912)) {
            this.f7122 = null;
        }
        return invoke;
    }

    @Override // i.wl0
    /* renamed from: ۦۖ۬ */
    public final Object mo3371(Object obj, bx bxVar) {
        try {
            Object m6084 = m6084(bxVar, obj);
            return m6084 != ux.f14912 ? zw2.f17509 : m6084;
        } catch (Throwable th) {
            this.f7125 = new rc0(bxVar.getContext(), th);
            throw th;
        }
    }
}
