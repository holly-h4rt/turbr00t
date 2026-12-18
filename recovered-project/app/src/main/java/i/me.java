package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import com.turbr00t.idm.R;
import idm.internet.download.manager.ColorSelection;
import idm.internet.download.manager.backup.BackupRestoreActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class me implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9565;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f9566;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f9567;

    public /* synthetic */ me(int i2, Object obj, boolean z) {
        this.f9565 = i2;
        this.f9567 = obj;
        this.f9566 = z;
    }

    public /* synthetic */ me(lx0 lx0Var, boolean z) {
        this.f9565 = 0;
        this.f9566 = z;
        this.f9567 = lx0Var;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f9565;
        boolean z = this.f9566;
        Object obj = this.f9567;
        if (i2 == 0) {
            lx0 lx0Var = (lx0) obj;
            int i3 = BackupRestoreActivity.f18095;
            if (z) {
                lx0Var.m7000();
            }
            mi1Var.dismiss();
            return;
        }
        if (i2 != 1) {
            ((PasswordManagerActivity) obj).lambda$showSetupOrChangePinDialog$15(z, mi1Var, m30Var);
            return;
        }
        is isVar = (is) obj;
        String substring = isVar.f7411.substring(2);
        ColorSelection colorSelection = isVar.f7412;
        d43.m4566(colorSelection.getApplicationContext()).m7590(z ? "theme_custom_dark_colors" : "theme_custom_light_colors", substring);
        d43.m4567(colorSelection.getApplicationContext()).m7981(colorSelection.f17594);
        d43.m4567(colorSelection.getApplicationContext()).m7972(substring, z);
        d43.m4244(colorSelection.getApplicationContext(), colorSelection.getString(R.string.import_theme_success), 1);
        colorSelection.f17593.replace(colorSelection.m10502());
        colorSelection.f17596 = true;
    }
}
