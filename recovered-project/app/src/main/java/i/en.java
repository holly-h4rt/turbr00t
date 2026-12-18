package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class en extends gp {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final oq0 f5147;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final oq0 f5148;

    public en(oq0 oq0Var, kx kxVar, int i2, al alVar) {
        super(kxVar, i2, alVar);
        this.f5148 = oq0Var;
        this.f5147 = oq0Var;
    }

    @Override // i.gp
    public final String toString() {
        return "block[" + this.f5148 + "] -> " + super.toString();
    }

    @Override // i.gp
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final gp mo5180(kx kxVar, int i2, al alVar) {
        return new en(this.f5147, kxVar, i2, alVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // i.gp
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5181(qy1 qy1Var, bx bxVar) {
        dn dnVar;
        int i2;
        String str;
        if (bxVar instanceof dn) {
            dnVar = (dn) bxVar;
            int i3 = dnVar.f4539;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dnVar.f4539 = i3 - Integer.MIN_VALUE;
                Object obj = dnVar.f4538;
                i2 = dnVar.f4539;
                zw2 zw2Var = zw2.f17509;
                if (i2 != 0) {
                    qk0.m8597(obj);
                    dnVar.f4537 = qy1Var;
                    dnVar.f4539 = 1;
                    Object invoke = this.f5148.invoke(qy1Var, dnVar);
                    ux uxVar = ux.f14912;
                    if (invoke != uxVar) {
                        invoke = zw2Var;
                    }
                    if (invoke == uxVar) {
                        return uxVar;
                    }
                } else {
                    if (i2 != 1) {
                        str = "call to 'resume' before 'invoke' with coroutine";
                        jk.m6318(str);
                        return null;
                    }
                    qy1Var = dnVar.f4537;
                    qk0.m8597(obj);
                }
                if (!qy1Var.f12598.O()) {
                    return zw2Var;
                }
                str = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.";
                jk.m6318(str);
                return null;
            }
        }
        dnVar = new dn(this, (cx) bxVar);
        Object obj2 = dnVar.f4538;
        i2 = dnVar.f4539;
        zw2 zw2Var2 = zw2.f17509;
        if (i2 != 0) {
        }
        if (!qy1Var.f12598.O()) {
        }
    }
}
