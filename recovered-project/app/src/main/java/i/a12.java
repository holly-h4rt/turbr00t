package i;

import android.view.KeyEvent;
import android.view.View;
import com.google.android.material.timepicker.TimeModel;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a12 implements View.OnKeyListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ d12 f2490;

    public a12(d12 d12Var) {
        this.f2490 = d12Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1) {
            return false;
        }
        d12 d12Var = this.f2490;
        if (i2 != 111 && i2 != 4) {
            if (i2 == 61) {
                if (!d12Var.f3979) {
                    return false;
                }
                if (d12Var.m4182()) {
                    d12Var.m4179(true);
                }
            } else if (i2 == 66) {
                if (d12Var.f3979) {
                    if (d12Var.m4182()) {
                        d12Var.m4179(false);
                    }
                }
                c12 c12Var = d12Var.f3974;
                if (c12Var != null) {
                    c12Var.mo3895(d12Var.f3989.getHours(), d12Var.f3989.getMinutes());
                }
            } else {
                if (i2 == 67) {
                    if (!d12Var.f3979 || d12Var.f3980.isEmpty()) {
                        return false;
                    }
                    int m4181 = d12Var.m4181();
                    ji.m6302(d12Var.f3989, String.format(d12Var.f3986, m4181 == d12Var.m4180(0) ? d12Var.f3992 : m4181 == d12Var.m4180(1) ? d12Var.f3993 : String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(d12.m4171(m4181)))));
                    d12Var.m4172(true);
                    return false;
                }
                if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10 && i2 != 11 && i2 != 12 && i2 != 13 && i2 != 14 && i2 != 15 && i2 != 16) {
                    if (d12Var.f3984.booleanValue()) {
                        return false;
                    }
                    if (i2 != d12Var.m4180(0) && i2 != d12Var.m4180(1)) {
                        return false;
                    }
                }
                if (d12Var.f3979) {
                    if (d12Var.m4185(i2)) {
                        d12Var.m4172(false);
                    }
                } else if (d12Var.f3989 != null) {
                    d12Var.f3980.clear();
                    d12Var.m4174(i2);
                }
            }
            return true;
        }
        d12Var.dismiss();
        return true;
    }
}
