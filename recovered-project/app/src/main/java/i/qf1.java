package i;

import acr.browser.lightning.view.DismissListener;
import android.content.DialogInterface;
import carbon.widget.CheckBox;
import idm.internet.download.manager.IntegerPair;
import idm.internet.download.manager.MainActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qf1 extends DismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f12295;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f12296;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f12297;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f12298;

    public qf1(MainActivity mainActivity, CheckBox checkBox, AtomicBoolean atomicBoolean, boolean z) {
        this.f12297 = mainActivity;
        this.f12295 = checkBox;
        this.f12296 = atomicBoolean;
        this.f12298 = z;
    }

    @Override // acr.browser.lightning.view.DismissListener
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        int i2;
        MainActivity mainActivity = this.f12297;
        ox0 m4567 = d43.m4567(mainActivity.getApplicationContext());
        CheckBox checkBox = this.f12295;
        m4567.f11004 = checkBox.isChecked();
        d43.m4566(mainActivity.getApplicationContext()).m7591("idm_pref_disable_cataloguing", checkBox.isChecked());
        new sg1(mainActivity, false, false).execute();
        mainActivity.f17923.m9365("nav_download_location_selection", rz0.m8976(mainActivity));
        to1 to1Var = mainActivity.f17923;
        boolean isChecked = checkBox.isChecked();
        IntegerPair integerPair = (IntegerPair) to1Var.f14203.get("nav_disable_cataloguing_selection");
        if (integerPair != null && (i2 = integerPair.f17888) >= 0) {
            uo1 uo1Var = (uo1) to1Var.f14206.get(i2);
            if (uo1Var.f14789 != isChecked) {
                uo1Var.f14789 = isChecked;
                int i3 = integerPair.f17889;
                if (i3 >= 0) {
                    to1Var.notifyItemChanged(i3);
                }
            }
        }
        if (this.f12296.get()) {
            return;
        }
        ng1 ng1Var = new ng1(mainActivity, true, 0);
        ng1Var.f10240 = this.f12298;
        ng1Var.execute();
    }
}
