package i;

import java.util.HashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c20 implements i81 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3529 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f3530;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f3531;

    public c20(a20 a20Var, i81 i81Var) {
        a20Var.getClass();
        this.f3530 = a20Var;
        this.f3531 = i81Var;
    }

    public c20(e81 e81Var, lb2 lb2Var) {
        this.f3530 = e81Var;
        this.f3531 = lb2Var;
    }

    public c20(j81 j81Var) {
        this.f3530 = j81Var;
        vq vqVar = vq.f15394;
        Class<?> cls = j81Var.getClass();
        tq tqVar = (tq) vqVar.f15396.get(cls);
        this.f3531 = tqVar == null ? vqVar.m9729(cls, null) : tqVar;
    }

    @Override // i.i81
    public final void onStateChanged(k81 k81Var, c81 c81Var) {
        int i2 = this.f3529;
        Object obj = this.f3530;
        Object obj2 = this.f3531;
        if (i2 != 0) {
            if (i2 != 1) {
                HashMap hashMap = ((tq) obj2).f14223;
                tq.m9376((List) hashMap.get(c81Var), k81Var, c81Var, obj);
                tq.m9376((List) hashMap.get(c81.ON_ANY), k81Var, c81Var, obj);
                return;
            } else {
                if (c81Var == c81.ON_START) {
                    ((e81) obj).mo5098(this);
                    ((lb2) obj2).m6740();
                    return;
                }
                return;
            }
        }
        a20 a20Var = (a20) obj;
        switch (b20.f2953[c81Var.ordinal()]) {
            case 1:
            case 2:
            case 4:
            case 5:
                a20Var.getClass();
                break;
            case 3:
                a20Var.mo3317(k81Var);
                break;
            case 6:
                a20Var.mo3316(k81Var);
                break;
            case 7:
                jk.m6316("ON_ANY must not been send by anybody");
                return;
            default:
                jw0.m6365();
                return;
        }
        i81 i81Var = (i81) obj2;
        if (i81Var != null) {
            i81Var.onStateChanged(k81Var, c81Var);
        }
    }
}
