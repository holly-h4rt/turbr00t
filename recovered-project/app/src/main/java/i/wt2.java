package i;

import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wt2 extends uk2 implements oq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15903;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f15904;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ bu2 f15905;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ Object f15906;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wt2(bu2 bu2Var, bx bxVar, int i2) {
        super(2, bxVar);
        this.f15903 = i2;
        this.f15905 = bu2Var;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        wt2 wt2Var;
        int i2 = this.f15903;
        bu2 bu2Var = this.f15905;
        if (i2 != 0) {
            wt2Var = i2 != 1 ? new wt2(bu2Var, bxVar, 2) : new wt2(bu2Var, bxVar, 1);
        } else {
            wt2Var = new wt2(bu2Var, bxVar, 0);
        }
        wt2Var.f15906 = obj;
        return wt2Var;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((wt2) create(this.f15903 != 0 ? (ms2) obj : (kw1) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        Object m3851;
        ms2 ms2Var;
        Object mo7321;
        Object mo7322;
        ms2 ms2Var2;
        Object mo73212;
        lr1[] lr1VarArr;
        lr1 lr1Var;
        int i2 = this.f15903;
        ls2 ls2Var = ls2.f9139;
        ux uxVar = ux.f14912;
        bu2 bu2Var = this.f15905;
        int i3 = this.f15904;
        boolean z = true;
        bx bxVar = null;
        if (i2 == 0) {
            if (i3 != 0) {
                if (i3 == 1) {
                    qk0.m8597(obj);
                    return obj;
                }
                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qk0.m8597(obj);
            kw1 kw1Var = (kw1) this.f15906;
            this.f15904 = 1;
            m3851 = bu2.m3851(bu2Var, kw1Var, this);
            if (m3851 == uxVar) {
                return uxVar;
            }
            return m3851;
        }
        boolean z2 = false;
        if (i2 == 1) {
            if (i3 == 0) {
                qk0.m8597(obj);
                ms2Var = (ms2) this.f15906;
                this.f15906 = ms2Var;
                this.f15904 = 1;
                mo7321 = ms2Var.mo7321(this);
                if (mo7321 == uxVar) {
                    return uxVar;
                }
            } else if (i3 == 1) {
                ms2Var = (ms2) this.f15906;
                qk0.m8597(obj);
                mo7321 = obj;
            } else if (i3 == 2) {
                qk0.m8597(obj);
                mo7322 = obj;
                m3851 = (Set) mo7322;
                return m3851;
            }
            if (!((Boolean) mo7321).booleanValue()) {
                wt2 wt2Var = new wt2(bu2Var, bxVar, 0);
                this.f15906 = null;
                this.f15904 = 2;
                mo7322 = ms2Var.mo7322(ls2Var, wt2Var, this);
                if (mo7322 == uxVar) {
                    return uxVar;
                }
                m3851 = (Set) mo7322;
                return m3851;
            }
            m3851 = ag0.f2710;
            return m3851;
        }
        zw2 zw2Var = zw2.f17509;
        if (i3 == 0) {
            qk0.m8597(obj);
            ms2Var2 = (ms2) this.f15906;
            this.f15906 = ms2Var2;
            this.f15904 = 1;
            mo73212 = ms2Var2.mo7321(this);
            if (mo73212 == uxVar) {
                return uxVar;
            }
        } else if (i3 == 1) {
            ms2Var2 = (ms2) this.f15906;
            qk0.m8597(obj);
            mo73212 = obj;
        } else if (i3 == 2) {
            qk0.m8597(obj);
            return zw2Var;
        }
        if (!((Boolean) mo73212).booleanValue()) {
            qm qmVar = bu2Var.f3433;
            long[] jArr = (long[]) qmVar.f12393;
            ReentrantLock reentrantLock = (ReentrantLock) qmVar.f12394;
            reentrantLock.lock();
            try {
                if (qmVar.f12392) {
                    qmVar.f12392 = false;
                    int length = jArr.length;
                    lr1VarArr = new lr1[length];
                    int i4 = 0;
                    boolean z3 = false;
                    while (i4 < length) {
                        if (jArr[i4] > 0) {
                            z2 = z;
                        }
                        boolean[] zArr = (boolean[]) qmVar.f12391;
                        if (z2 != zArr[i4]) {
                            zArr[i4] = z2;
                            lr1Var = z2 ? lr1.f9096 : lr1.f9098;
                            z3 = true;
                        } else {
                            lr1Var = lr1.f9095;
                        }
                        lr1VarArr[i4] = lr1Var;
                        i4++;
                        z = true;
                        z2 = false;
                    }
                    if (!z3) {
                        lr1VarArr = null;
                    }
                } else {
                    reentrantLock.unlock();
                    lr1VarArr = null;
                }
                if (lr1VarArr != null) {
                    au2 au2Var = new au2(lr1VarArr, bu2Var, ms2Var2, null);
                    this.f15906 = null;
                    this.f15904 = 2;
                    if (ms2Var2.mo7322(ls2Var, au2Var, this) == uxVar) {
                        return uxVar;
                    }
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        return zw2Var;
        jk.m6318("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
