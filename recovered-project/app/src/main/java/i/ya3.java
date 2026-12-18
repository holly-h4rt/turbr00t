package i;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ya3 extends lt2 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ int f16679;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ ab3 f16680;

    public /* synthetic */ ya3(ab3 ab3Var, int i2) {
        this.f16679 = i2;
        this.f16680 = ab3Var;
    }

    @Override // i.f83
    public final void onAnimationEnd(View view) {
        View view2;
        int i2 = this.f16679;
        ab3 ab3Var = this.f16680;
        if (i2 != 0) {
            ab3Var.f2660 = null;
            ab3Var.f2648.requestLayout();
            return;
        }
        if (ab3Var.f2644 && (view2 = ab3Var.f2651) != null) {
            view2.setTranslationY(0.0f);
            ab3Var.f2648.setTranslationY(0.0f);
        }
        ab3Var.f2648.setVisibility(8);
        ab3Var.f2648.setTransitioning(false);
        ab3Var.f2660 = null;
        yy yyVar = ab3Var.f2642;
        if (yyVar != null) {
            yyVar.mo5976(ab3Var.f2650);
            ab3Var.f2650 = null;
            ab3Var.f2642 = null;
        }
        ActionBarOverlayLayout actionBarOverlayLayout = ab3Var.f2655;
        if (actionBarOverlayLayout != null) {
            u53 u53Var = i63.f7043;
            x53.m9886(actionBarOverlayLayout);
        }
    }
}
