package i;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s63 extends z52 implements oq0, tq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f13373;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f13374;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ View f13375;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ Object f13376;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s63(View view, bx bxVar) {
        super(bxVar);
        this.f13375 = view;
        this.f13373 = 2;
    }

    @Override // i.mg
    public final bx create(Object obj, bx bxVar) {
        s63 s63Var = new s63(this.f13375, bxVar);
        s63Var.f13376 = obj;
        return s63Var;
    }

    @Override // i.tq0
    public final int getArity() {
        return this.f13373;
    }

    @Override // i.oq0
    public final Object invoke(Object obj, Object obj2) {
        return ((s63) create((dd2) obj, (bx) obj2)).invokeSuspend(zw2.f17509);
    }

    @Override // i.mg
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        int i2 = this.f13374;
        View view = this.f13375;
        Object obj3 = ux.f14912;
        if (i2 == 0) {
            qk0.m8597(obj);
            dd2 dd2Var = (dd2) this.f13376;
            this.f13376 = dd2Var;
            this.f13374 = 1;
            dd2Var.f4367 = view;
            dd2Var.f4366 = 3;
            dd2Var.f4368 = this;
            return obj3;
        }
        Object obj4 = zw2.f17509;
        if (i2 == 1) {
            dd2 dd2Var2 = (dd2) this.f13376;
            qk0.m8597(obj);
            if (view instanceof ViewGroup) {
                this.f13376 = null;
                this.f13374 = 2;
                dd2Var2.getClass();
                ns2 ns2Var = new ns2(new a0((ViewGroup) view, 2));
                if (ns2Var.f10356.hasNext()) {
                    dd2Var2.f4369 = ns2Var;
                    dd2Var2.f4366 = 2;
                    dd2Var2.f4368 = this;
                    obj2 = obj3;
                } else {
                    obj2 = obj4;
                }
                if (obj2 != obj3) {
                    obj2 = obj4;
                }
                if (obj2 == obj3) {
                    return obj3;
                }
            }
        } else {
            if (i2 != 2) {
                jk.m6318("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qk0.m8597(obj);
        }
        return obj4;
    }

    @Override // i.mg
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String renderLambdaToString = a42.f2510.renderLambdaToString(this);
        renderLambdaToString.getClass();
        return renderLambdaToString;
    }
}
