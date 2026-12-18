package i;

import idm.internet.download.manager.MainActivity;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class nc1 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10198;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f10199;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f10200;

    public /* synthetic */ nc1(MainActivity mainActivity, boolean z, int i2) {
        this.f10198 = i2;
        this.f10199 = mainActivity;
        this.f10200 = z;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        nx0 m4566;
        String str;
        int i2 = this.f10198;
        boolean z = this.f10200;
        MainActivity mainActivity = this.f10199;
        if (i2 == 0) {
            int i3 = MainActivity.f17890;
            mi1Var.dismiss();
            ng1 ng1Var = new ng1(mainActivity, false, 0);
            ng1Var.f10240 = z;
            ng1Var.execute();
            return;
        }
        if (i2 == 1) {
            int i4 = MainActivity.f17890;
            rz0.m9008(mainActivity, "https://www.apps2sd.info/scoped?app=" + "1DMP".toLowerCase(Locale.ROOT) + "&providerok=" + (z ? 1 : 0));
            return;
        }
        int i5 = MainActivity.f17890;
        if (!z && d43.m4749(d43.m4567(mainActivity.getApplicationContext()).m7897())) {
            d43.m4567(mainActivity.getApplicationContext()).f11093 = false;
            d43.m4566(mainActivity.getApplicationContext()).m7591("download_folder_strict", false);
            if (!d43.m4749(d43.m4567(mainActivity.getApplicationContext()).f11082)) {
                d43.m4567(mainActivity.getApplicationContext()).f11081 = d43.m4567(mainActivity.getApplicationContext()).f11082;
                m4566 = d43.m4566(mainActivity.getApplicationContext());
                str = d43.m4567(mainActivity.getApplicationContext()).f11082;
            } else if (d43.m4749(d43.m4567(mainActivity.getApplicationContext()).f11085)) {
                d43.m4567(mainActivity.getApplicationContext()).f11081 = d43.m4601();
                d43.m4566(mainActivity.getApplicationContext()).m7590("download_folder_new", d43.m4601());
            } else {
                d43.m4567(mainActivity.getApplicationContext()).f11081 = d43.m4567(mainActivity.getApplicationContext()).f11085;
                m4566 = d43.m4566(mainActivity.getApplicationContext());
                str = d43.m4567(mainActivity.getApplicationContext()).f11085;
            }
            m4566.m7590("download_folder_new", str);
        }
        mi1Var.dismiss();
    }
}
