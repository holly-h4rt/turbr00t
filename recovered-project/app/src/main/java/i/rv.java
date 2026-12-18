package i;

import androidx.work.impl.workers.ConstraintTrackingWorker;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rv extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13084;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f13085;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f13086;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rv(Object obj, bx bxVar, int i2) {
        super(2, bxVar);
        this.f13084 = i2;
        this.f13086 = obj;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        int i2 = this.f13084;
        Object obj2 = this.f13086;
        if (i2 == 0) {
            return new rv((ConstraintTrackingWorker) obj2, bxVar, 0);
        }
        int i3 = 1;
        if (i2 == 1) {
            return new rv((em0) obj2, bxVar, i3);
        }
        int i4 = 2;
        if (i2 != 2) {
            return i2 != 3 ? new rv((bu2) obj2, bxVar, 4) : new rv((xs) obj2, bxVar, 3);
        }
        return new rv((e31) obj2, bxVar, i4);
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((rv) create((tx) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r5 == 1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0075, code lost:
    
        i.jk.m6318("call to 'resume' before 'invoke' with coroutine");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
    
        i.qk0.m8597(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0025, code lost:
    
        if (((i.bu2) r2).m3854(r7) == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002b, code lost:
    
        if (r5 == 1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        i.qk0.m8597(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x003e, code lost:
    
        if (r5 == 1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
    
        if (((i.e31) r2).m5070(r7) == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0051, code lost:
    
        if (r5 == 1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0067, code lost:
    
        if (r7 != r3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006f, code lost:
    
        if (r0 == 1) goto L39;
     */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2 = this.f13084;
        zw2 zw2Var = zw2.f17509;
        Object obj2 = this.f13086;
        ux uxVar = ux.f14912;
        if (i2 != 0) {
            int i3 = this.f13085;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i3 == 0) {
                            qk0.m8597(obj);
                            this.f13085 = 1;
                        }
                    } else if (i3 == 0) {
                        qk0.m8597(obj);
                        this.f13085 = 1;
                        Object m9942 = ((xs) obj2).m9942(this);
                        if (m9942 != uxVar) {
                            return m9942;
                        }
                        return uxVar;
                    }
                } else if (i3 == 0) {
                    qk0.m8597(obj);
                    this.f13085 = 1;
                }
            } else if (i3 == 0) {
                qk0.m8597(obj);
                this.f13085 = 1;
                Object mo3458 = ((em0) obj2).mo3458(bq1.f3379, this);
                if (mo3458 != uxVar) {
                    mo3458 = zw2Var;
                }
            }
        } else {
            int i4 = this.f13085;
            if (i4 == 0) {
                qk0.m8597(obj);
                this.f13085 = 1;
                Object m2620 = ConstraintTrackingWorker.m2620((ConstraintTrackingWorker) obj2, this);
                if (m2620 != uxVar) {
                    return m2620;
                }
                return uxVar;
            }
        }
    }
}
