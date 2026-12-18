package i;

import android.view.View;
import android.widget.FrameLayout;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xr implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16369;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ bs f16370;

    public /* synthetic */ xr(bs bsVar, int i2) {
        this.f16369 = i2;
        this.f16370 = bsVar;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        FrameLayout frameLayout;
        View m3828;
        int i2 = this.f16369;
        bs bsVar = this.f16370;
        if (i2 == 0) {
            bsVar.f3389.onColorSelected(bsVar.f3387, bsVar.f3391);
        } else {
            if (i2 == 1) {
                bsVar.f3390.removeAllViews();
                int i3 = bsVar.f3386;
                if (i3 == 0) {
                    bsVar.f3386 = 1;
                    mi1Var.m7277(bsVar.getString(R.string.cpv_custom));
                    frameLayout = bsVar.f3390;
                    m3828 = bsVar.m3828();
                } else {
                    if (i3 != 1) {
                        return;
                    }
                    bsVar.f3386 = 0;
                    mi1Var.m7277(bsVar.getString(R.string.cpv_presets));
                    frameLayout = bsVar.f3390;
                    m3828 = bsVar.m3826();
                }
                frameLayout.addView(m3828);
                return;
            }
            cs csVar = bsVar.f3389;
            if (csVar != null) {
                csVar.onDialogCancelClicked(bsVar.f3387);
            }
        }
        mi1Var.dismiss();
    }
}
