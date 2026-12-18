package i;

import android.view.View;
import android.view.Window;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ft implements i81 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5769;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f5770;

    public /* synthetic */ ft(Object obj, int i2) {
        this.f5769 = i2;
        this.f5770 = obj;
    }

    @Override // i.i81
    public final void onStateChanged(k81 k81Var, c81 c81Var) {
        Window window;
        View peekDecorView;
        int i2 = this.f5769;
        Object obj = this.f5770;
        if (i2 == 0) {
            tt ttVar = (tt) obj;
            if (c81Var != c81.ON_STOP || (window = ttVar.getWindow()) == null || (peekDecorView = window.peekDecorView()) == null) {
                return;
            }
            peekDecorView.cancelPendingInputEvents();
            return;
        }
        if (i2 == 1) {
            tt.m9388((tt) obj, k81Var, c81Var);
            return;
        }
        nb2 nb2Var = (nb2) obj;
        if (c81Var == c81.ON_START) {
            nb2Var.f10189 = true;
        } else if (c81Var == c81.ON_STOP) {
            nb2Var.f10189 = false;
        }
    }
}
