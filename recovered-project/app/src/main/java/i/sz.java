package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sz {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ l00 f13676;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ w32 f13677;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ zn1 f13678;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ z32 f13679;

    public sz(zn1 zn1Var, w32 w32Var, z32 z32Var, l00 l00Var) {
        this.f13678 = zn1Var;
        this.f13677 = w32Var;
        this.f13679 = z32Var;
        this.f13676 = l00Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6 A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #1 {all -> 0x00c4, blocks: (B:28:0x004c, B:29:0x009e, B:31:0x00a6), top: B:27:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089 A[Catch: all -> 0x00cf, TRY_LEAVE, TryCatch #2 {all -> 0x00cf, blocks: (B:40:0x0085, B:42:0x0089, B:45:0x00c7, B:46:0x00ce), top: B:39:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7 A[Catch: all -> 0x00cf, TRY_ENTER, TryCatch #2 {all -> 0x00cf, blocks: (B:40:0x0085, B:42:0x0089, B:45:0x00c7, B:46:0x00ce), top: B:39:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m9208(uv uvVar, cx cxVar) {
        rz rzVar;
        int i2;
        w32 w32Var;
        l00 l00Var;
        oq0 oq0Var;
        z32 z32Var;
        zn1 zn1Var;
        zn1 zn1Var2;
        zn1 zn1Var3;
        Object obj;
        try {
            if (cxVar instanceof rz) {
                rzVar = (rz) cxVar;
                int i3 = rzVar.f13194;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    rzVar.f13194 = i3 - Integer.MIN_VALUE;
                    Object obj2 = rzVar.f13188;
                    i2 = rzVar.f13194;
                    Object obj3 = ux.f14912;
                    if (i2 != 0) {
                        qk0.m8597(obj2);
                        rzVar.f13190 = uvVar;
                        zn1 zn1Var4 = this.f13678;
                        rzVar.f13191 = zn1Var4;
                        w32Var = this.f13677;
                        rzVar.f13193 = w32Var;
                        z32 z32Var2 = this.f13679;
                        rzVar.f13192 = z32Var2;
                        l00Var = this.f13676;
                        rzVar.f13187 = l00Var;
                        rzVar.f13194 = 1;
                        if (zn1Var4.mo4019(rzVar) != obj3) {
                            oq0Var = uvVar;
                            z32Var = z32Var2;
                            zn1Var = zn1Var4;
                        }
                        return obj3;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            obj = rzVar.f13193;
                            z32Var = (z32) rzVar.f13191;
                            zn1Var3 = (zn1) rzVar.f13190;
                            try {
                                qk0.m8597(obj2);
                                z32Var.f17119 = obj;
                                obj3 = z32Var.f17119;
                                zn1Var3.mo4021(null);
                                return obj3;
                            } catch (Throwable th) {
                                th = th;
                                zn1Var = zn1Var3;
                                zn1Var.mo4021(null);
                                throw th;
                            }
                        }
                        l00Var = (l00) rzVar.f13193;
                        z32Var = (z32) rzVar.f13191;
                        zn1Var2 = (zn1) rzVar.f13190;
                        try {
                            qk0.m8597(obj2);
                            if (!y21.m9980(obj2, z32Var.f17119)) {
                                zn1Var3 = zn1Var2;
                                obj3 = z32Var.f17119;
                                zn1Var3.mo4021(null);
                                return obj3;
                            }
                            rzVar.f13190 = zn1Var2;
                            rzVar.f13191 = z32Var;
                            rzVar.f13193 = obj2;
                            rzVar.f13194 = 3;
                            if (l00Var.m6655(obj2, false, rzVar) != obj3) {
                                obj = obj2;
                                zn1Var3 = zn1Var2;
                                z32Var.f17119 = obj;
                                obj3 = z32Var.f17119;
                                zn1Var3.mo4021(null);
                            }
                            return obj3;
                        } catch (Throwable th2) {
                            th = th2;
                            zn1Var = zn1Var2;
                            zn1Var.mo4021(null);
                            throw th;
                        }
                    }
                    l00Var = rzVar.f13187;
                    z32Var = rzVar.f13192;
                    w32Var = (w32) rzVar.f13193;
                    zn1Var = (zn1) rzVar.f13191;
                    oq0Var = (oq0) rzVar.f13190;
                    qk0.m8597(obj2);
                    if (!w32Var.f15545) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = z32Var.f17119;
                    rzVar.f13190 = zn1Var;
                    rzVar.f13191 = z32Var;
                    rzVar.f13193 = l00Var;
                    rzVar.f13192 = null;
                    rzVar.f13187 = null;
                    rzVar.f13194 = 2;
                    obj2 = oq0Var.invoke(obj4, rzVar);
                    if (obj2 != obj3) {
                        zn1Var2 = zn1Var;
                        if (!y21.m9980(obj2, z32Var.f17119)) {
                        }
                    }
                    return obj3;
                }
            }
            if (!w32Var.f15545) {
            }
        } catch (Throwable th3) {
            th = th3;
            zn1Var.mo4021(null);
            throw th;
        }
        rzVar = new rz(this, cxVar);
        Object obj22 = rzVar.f13188;
        i2 = rzVar.f13194;
        Object obj32 = ux.f14912;
        if (i2 != 0) {
        }
    }
}
