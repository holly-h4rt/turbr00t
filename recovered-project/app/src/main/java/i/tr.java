package i;

import android.view.View;
import com.jaredrummler.android.colorpicker.ColorPanelView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tr implements View.OnLongClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14229;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f14230;

    public /* synthetic */ tr(Object obj, int i2) {
        this.f14229 = i2;
        this.f14230 = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ColorPanelView colorPanelView;
        int i2 = this.f14229;
        Object obj = this.f14230;
        if (i2 == 0) {
            colorPanelView = ((ur) obj).f14815;
        } else {
            if (i2 != 1) {
                yl2 yl2Var = (yl2) obj;
                ed1 ed1Var = yl2Var.f16874;
                if (ed1Var == null || !yl2Var.O.contains((int) yl2Var.f16881, (int) yl2Var.f16882)) {
                    return false;
                }
                ed1Var.m5110(yl2Var);
                return true;
            }
            colorPanelView = (ColorPanelView) obj;
        }
        colorPanelView.m3228();
        return true;
    }
}
