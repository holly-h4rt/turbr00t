package i;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dl implements s93 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Object f4512 = il.f7315;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public qn f4513;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ gl f4514;

    public dl(gl glVar) {
        this.f4514 = glVar;
    }

    @Override // i.s93
    /* renamed from: ۦۖۨ */
    public final void mo3809(qc2 qc2Var, int i2) {
        qn qnVar = this.f4513;
        if (qnVar != null) {
            qnVar.mo3809(qc2Var, i2);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object m4851(zl0 zl0Var) {
        boolean z;
        lp lpVar;
        lp lpVar2;
        Object obj = this.f4512;
        if (obj == il.f7315 || obj == il.f7314) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = gl.f6221;
            gl glVar = this.f4514;
            lp lpVar3 = (lp) atomicReferenceFieldUpdater.get(glVar);
            while (!glVar.m5668()) {
                long andIncrement = gl.f6224.getAndIncrement(glVar);
                long j = il.f7324;
                long j2 = andIncrement / j;
                int i2 = (int) (andIncrement % j);
                if (lpVar3.f12230 != j2) {
                    lpVar = glVar.m5653(j2, lpVar3);
                    if (lpVar == null) {
                        continue;
                    }
                } else {
                    lpVar = lpVar3;
                }
                Object m5675 = glVar.m5675(lpVar, i2, andIncrement, null);
                ne0 ne0Var = il.f7311;
                if (m5675 == ne0Var) {
                    jk.m6318("unreachable");
                    return null;
                }
                ne0 ne0Var2 = il.f7316;
                if (m5675 == ne0Var2) {
                    if (andIncrement < glVar.m5673()) {
                        lpVar.m4922();
                    }
                    lpVar3 = lpVar;
                } else {
                    if (m5675 == il.f7312) {
                        qn m3765 = bd3.m3765(y21.m9996(zl0Var));
                        try {
                            this.f4513 = m3765;
                            Object m56752 = glVar.m5675(lpVar, i2, andIncrement, this);
                            if (m56752 == ne0Var) {
                                mo3809(lpVar, i2);
                            } else {
                                if (m56752 == ne0Var2) {
                                    if (andIncrement < glVar.m5673()) {
                                        lpVar.m4922();
                                    }
                                    lp lpVar4 = (lp) gl.f6221.get(glVar);
                                    while (true) {
                                        if (glVar.m5668()) {
                                            qn qnVar = this.f4513;
                                            qnVar.getClass();
                                            this.f4513 = null;
                                            this.f4512 = il.f7314;
                                            Throwable m5647 = glVar.m5647();
                                            if (m5647 == null) {
                                                qnVar.resumeWith(Boolean.FALSE);
                                            } else {
                                                qnVar.resumeWith(new a62(m5647));
                                            }
                                        } else {
                                            long andIncrement2 = gl.f6224.getAndIncrement(glVar);
                                            long j3 = il.f7324;
                                            long j4 = andIncrement2 / j3;
                                            int i3 = (int) (andIncrement2 % j3);
                                            if (lpVar4.f12230 != j4) {
                                                lp m5653 = glVar.m5653(j4, lpVar4);
                                                if (m5653 != null) {
                                                    lpVar2 = m5653;
                                                } else {
                                                    continue;
                                                }
                                            } else {
                                                lpVar2 = lpVar4;
                                            }
                                            m56752 = glVar.m5675(lpVar2, i3, andIncrement2, this);
                                            lp lpVar5 = lpVar2;
                                            if (m56752 == il.f7311) {
                                                mo3809(lpVar5, i3);
                                                break;
                                            }
                                            if (m56752 == il.f7316) {
                                                if (andIncrement2 < glVar.m5673()) {
                                                    lpVar5.m4922();
                                                }
                                                lpVar4 = lpVar5;
                                            } else {
                                                if (m56752 == il.f7312) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                lpVar5.m4922();
                                            }
                                        }
                                    }
                                } else {
                                    lpVar.m4922();
                                }
                                this.f4512 = m56752;
                                this.f4513 = null;
                                m3765.mo3808(Boolean.TRUE, null);
                            }
                            return m3765.m8664();
                        } catch (Throwable th) {
                            m3765.O();
                            throw th;
                        }
                    }
                    lpVar.m4922();
                    this.f4512 = m5675;
                }
            }
            this.f4512 = il.f7314;
            Throwable m56472 = glVar.m5647();
            if (m56472 == null) {
                z = false;
                return Boolean.valueOf(z);
            }
            int i4 = gh2.f6190;
            throw m56472;
        }
        z = true;
        return Boolean.valueOf(z);
    }
}
