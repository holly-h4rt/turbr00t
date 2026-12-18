package i;

import androidx.transition.Transition;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wp0 extends ws2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ yp0 f15855;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f15856;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f15857;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f15858;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f15859;

    public wp0(yp0 yp0Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f15855 = yp0Var;
        this.f15858 = obj;
        this.f15857 = arrayList;
        this.f15859 = obj2;
        this.f15856 = arrayList2;
    }

    @Override // i.ws2, i.us2
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // i.ws2, i.us2
    public final void onTransitionStart(Transition transition) {
        yp0 yp0Var = this.f15855;
        Object obj = this.f15858;
        if (obj != null) {
            yp0Var.m10173(obj, this.f15857, null);
        }
        Object obj2 = this.f15859;
        if (obj2 != null) {
            yp0Var.m10173(obj2, this.f15856, null);
        }
    }
}
