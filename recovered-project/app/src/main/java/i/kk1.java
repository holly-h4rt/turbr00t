package i;

import android.app.Activity;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class kk1 implements di1, li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ fc0 f8453;

    public /* synthetic */ kk1(fc0 fc0Var) {
        this.f8453 = fc0Var;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        mi1Var.dismiss();
        ((nk1) this.f8453.f5495).onFinish(false);
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ */
    public void mo2112(mi1 mi1Var, View view) {
        fc0 fc0Var = this.f8453;
        boolean z = fc0Var.f5500;
        Activity activity = (Activity) fc0Var.f5499;
        if (z) {
            idm.internet.download.manager.a.m10872(activity, d43.m4716(activity), "https://www.googleapis.com/auth/drive.readonly", null, null);
        } else {
            rz0.m9045(activity, "https://mega.nz/login/aff=D7g6AhD2zOA", null);
        }
    }
}
