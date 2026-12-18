package i;

import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z02 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17070;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ d12 f17071;

    public /* synthetic */ z02(d12 d12Var, int i2) {
        this.f17070 = i2;
        this.f17071 = d12Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f17070;
        d12 d12Var = this.f17071;
        if (i2 == 0) {
            d12Var.m4175(0, true, false, true);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    d12Var.m4178();
                    if (i2 != 3) {
                        if (i2 != 4) {
                            int isCurrentlyAmOrPm = d12Var.f3989.getIsCurrentlyAmOrPm();
                            int i3 = isCurrentlyAmOrPm != 0 ? isCurrentlyAmOrPm == 1 ? 0 : isCurrentlyAmOrPm : 1;
                            d12Var.m4177(i3);
                            d12Var.f3989.setAmOrPm(i3);
                            return;
                        }
                        c12 c12Var = d12Var.f3974;
                        if (c12Var != null) {
                            c12Var.mo3894();
                        }
                    }
                } else {
                    if (d12Var.f3979 && d12Var.m4182()) {
                        d12Var.m4179(false);
                    } else {
                        d12Var.m4178();
                    }
                    c12 c12Var2 = d12Var.f3974;
                    if (c12Var2 != null) {
                        c12Var2.mo3895(d12Var.f3989.getHours(), d12Var.f3989.getMinutes());
                    }
                }
                d12Var.dismiss();
                return;
            }
            d12Var.m4175(1, true, false, true);
        }
        d12Var.m4178();
    }
}
