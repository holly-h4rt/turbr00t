package i;

import android.app.Activity;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class r81 implements di1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12787;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Activity f12788;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f12789;

    public /* synthetic */ r81(Activity activity, boolean z, int i2) {
        this.f12787 = i2;
        this.f12788 = activity;
        this.f12789 = z;
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ */
    public final void mo2112(mi1 mi1Var, View view) {
        int i2 = this.f12787;
        boolean z = this.f12789;
        Activity activity = this.f12788;
        if (i2 == 0) {
            idm.internet.download.manager.a.m10892(activity, z);
        } else if (i2 != 1) {
            idm.internet.download.manager.a.m10892(activity, z);
        } else {
            idm.internet.download.manager.a.m10892(activity, z);
        }
    }
}
