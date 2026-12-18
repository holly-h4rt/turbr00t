package i;

import android.content.Context;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tv extends uk2 implements oq0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f14264;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f14265;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14266;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f14267;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f14268;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ Object f14269;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv(ConstraintTrackingWorker constraintTrackingWorker, sa1 sa1Var, em emVar, jd3 jd3Var, bx bxVar) {
        super(2, bxVar);
        this.f14266 = 1;
        this.f14264 = constraintTrackingWorker;
        this.f14265 = sa1Var;
        this.f14269 = emVar;
        this.f14268 = jd3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv(bu2 bu2Var, int[] iArr, String[] strArr, bx bxVar) {
        super(2, bxVar);
        this.f14266 = 2;
        this.f14268 = bu2Var;
        this.f14264 = iArr;
        this.f14265 = strArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tv(Object obj, jd3 jd3Var, Object obj2, Object obj3, bx bxVar, int i2) {
        super(2, bxVar);
        this.f14266 = i2;
        this.f14269 = obj;
        this.f14268 = jd3Var;
        this.f14264 = obj2;
        this.f14265 = obj3;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        int i2 = this.f14266;
        Object obj2 = this.f14265;
        Object obj3 = this.f14264;
        Object obj4 = this.f14268;
        if (i2 == 0) {
            return new tv((em) this.f14269, (jd3) obj4, (AtomicInteger) obj3, (la1) obj2, bxVar, 0);
        }
        if (i2 == 1) {
            return new tv((ConstraintTrackingWorker) obj3, (sa1) obj2, (em) this.f14269, (jd3) obj4, bxVar);
        }
        if (i2 != 2) {
            return new tv((sa1) this.f14269, (jd3) obj4, (wc3) obj3, (Context) obj2, bxVar, 3);
        }
        tv tvVar = new tv((bu2) obj4, (int[]) obj3, (String[]) obj2, bxVar);
        tvVar.f14269 = obj;
        return tvVar;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f14266;
        zw2 zw2Var = zw2.f17509;
        if (i2 == 0 || i2 == 1 || i2 != 2) {
            return ((tv) create((tx) obj, (bx) obj2)).invokeSuspend(zw2Var);
        }
        ((tv) create((wl0) obj, (bx) obj2)).invokeSuspend(zw2Var);
        return ux.f14912;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0157, code lost:
    
        i.qk0.m8597(r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0155, code lost:
    
        if (r1 == 1) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        if (r9 == 2) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0132 A[Catch: all -> 0x0147, TryCatch #1 {all -> 0x0147, blocks: (B:41:0x012e, B:43:0x0132, B:45:0x0142), top: B:40:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, i.z32] */
    @Override // i.mg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m3855;
        Object obj2;
        String str;
        wl0 wl0Var;
        long j;
        Object m6893;
        rv rvVar;
        Object m5372;
        int i2 = this.f14266;
        Object obj3 = this.f14265;
        Object obj4 = this.f14264;
        ux uxVar = ux.f14912;
        Object obj5 = this.f14268;
        bx bxVar = null;
        if (i2 == 0) {
            int i3 = this.f14267;
            if (i3 != 0) {
                if (i3 == 1) {
                    qk0.m8597(obj);
                    m3855 = obj;
                }
                str = "call to 'resume' before 'invoke' with coroutine";
            } else {
                qk0.m8597(obj);
                this.f14267 = 1;
                m3855 = bw.m3855((em) this.f14269, (jd3) obj5, this);
                if (m3855 == uxVar) {
                    return uxVar;
                }
            }
            ((AtomicInteger) obj4).set(((Number) m3855).intValue());
            ((la1) obj3).cancel(true);
            obj2 = zw2.f17509;
            return obj2;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                int[] iArr = (int[]) obj4;
                bu2 bu2Var = (bu2) obj5;
                int i4 = this.f14267;
                if (i4 == 0) {
                    qk0.m8597(obj);
                    wl0Var = (wl0) this.f14269;
                    qm qmVar = bu2Var.f3433;
                    qmVar.getClass();
                    iArr.getClass();
                    ReentrantLock reentrantLock = (ReentrantLock) qmVar.f12394;
                    reentrantLock.lock();
                    try {
                        boolean z = false;
                        j = 1;
                        for (int i5 : iArr) {
                            long[] jArr = (long[]) qmVar.f12393;
                            long j2 = jArr[i5];
                            jArr[i5] = j2 + 1;
                            if (j2 == 0) {
                                qmVar.f12392 = true;
                                z = true;
                            }
                        }
                        if (z) {
                            WorkDatabase_Impl workDatabase_Impl = bu2Var.f3435;
                            this.f14269 = wl0Var;
                            this.f14267 = 1;
                            m6893 = lt2.m6893(workDatabase_Impl, this);
                            if (m6893 == uxVar) {
                                return uxVar;
                            }
                            rvVar = new rv(bu2Var, bxVar, 4);
                            this.f14269 = wl0Var;
                            this.f14267 = 2;
                            if (qe3.m8536((kx) m6893, rvVar, this) == uxVar) {
                            }
                        }
                    } finally {
                        reentrantLock.unlock();
                    }
                } else if (i4 == 1) {
                    wl0Var = (wl0) this.f14269;
                    qk0.m8597(obj);
                    m6893 = obj;
                    j = 1;
                    rvVar = new rv(bu2Var, bxVar, 4);
                    this.f14269 = wl0Var;
                    this.f14267 = 2;
                    if (qe3.m8536((kx) m6893, rvVar, this) == uxVar) {
                        return uxVar;
                    }
                } else if (i4 == 2) {
                    wl0Var = (wl0) this.f14269;
                    qk0.m8597(obj);
                    j = 1;
                } else if (i4 == 3) {
                    try {
                        qk0.m8597(obj);
                        throw new RuntimeException();
                    } catch (Throwable th) {
                        th = th;
                        j = 1;
                        qm qmVar2 = bu2Var.f3433;
                        qmVar2.getClass();
                        iArr.getClass();
                        ((ReentrantLock) qmVar2.f12394).lock();
                        try {
                            for (int i6 : iArr) {
                                long[] jArr2 = (long[]) qmVar2.f12393;
                                long j3 = jArr2[i6];
                                jArr2[i6] = j3 - j;
                                if (j3 == j) {
                                    qmVar2.f12392 = true;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        throw th;
                    }
                }
                try {
                    ?? obj6 = new Object();
                    m00 m00Var = bu2Var.f3430;
                    ut2 ut2Var = new ut2(obj6, wl0Var, (String[]) obj3, iArr);
                    this.f14269 = null;
                    this.f14267 = 3;
                    m00Var.m7146(ut2Var, this);
                    return uxVar;
                } catch (Throwable th3) {
                    th = th3;
                    qm qmVar22 = bu2Var.f3433;
                    qmVar22.getClass();
                    iArr.getClass();
                    ((ReentrantLock) qmVar22.f12394).lock();
                    while (r11 < r4) {
                    }
                    throw th;
                }
            }
            jd3 jd3Var = (jd3) obj5;
            sa1 sa1Var = (sa1) this.f14269;
            int i7 = this.f14267;
            if (i7 == 0) {
                qk0.m8597(obj);
                in mo2598 = sa1Var.mo2598();
                this.f14267 = 1;
                m5372 = fe3.m5372(mo2598, sa1Var, this);
                if (m5372 == uxVar) {
                    return uxVar;
                }
            } else if (i7 == 1) {
                qk0.m8597(obj);
                m5372 = obj;
            }
            zn0 zn0Var = (zn0) m5372;
            if (zn0Var != null) {
                int i8 = uc3.f14582;
                qb1.m8390().getClass();
                wc3 wc3Var = (wc3) obj4;
                UUID uuid = sa1Var.f13413.f1716;
                id2 id2Var = (id2) wc3Var.f15708.f13004;
                vc3 vc3Var = new vc3(wc3Var, uuid, zn0Var, (Context) obj3);
                id2Var.getClass();
                in O = lt2.O(new hu0(9, id2Var, vc3Var));
                this.f14267 = 2;
                obj2 = gi.m5581(O, this);
                if (obj2 == uxVar) {
                    return uxVar;
                }
                return obj2;
            }
            str = f30.m5288("Worker was marked important (", jd3Var.f7717, ") but did not provide ForegroundInfo");
            str = "call to 'resume' before 'invoke' with coroutine";
        } else {
            int i9 = this.f14267;
            if (i9 == 0) {
                qk0.m8597(obj);
                this.f14267 = 1;
                obj2 = ConstraintTrackingWorker.m2619((ConstraintTrackingWorker) obj4, (sa1) obj3, (em) this.f14269, (jd3) obj5, this);
                if (obj2 == uxVar) {
                    return uxVar;
                }
                return obj2;
            }
        }
        jk.m6318(str);
        return null;
    }
}
