package i;

import acr.browser.lightning.utils.VpnHelper;
import android.app.Activity;
import android.content.Intent;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class r93 implements y2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Activity f12831;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12832;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ VpnHelper f12833;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ n9 f12834;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ vw0 f12835;

    public /* synthetic */ r93(VpnHelper vpnHelper, vw0 vw0Var, n9 n9Var, Activity activity, int i2) {
        this.f12832 = i2;
        this.f12833 = vpnHelper;
        this.f12835 = vw0Var;
        this.f12834 = n9Var;
        this.f12831 = activity;
    }

    @Override // i.y2
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        int i4 = this.f12832;
        n9 n9Var = this.f12834;
        Activity activity = this.f12831;
        VpnHelper vpnHelper = this.f12833;
        return i4 != 0 ? VpnHelper.m1762(vpnHelper, this.f12835, n9Var, activity, i2, i3, intent) : VpnHelper.m1763(vpnHelper, this.f12835, n9Var, activity, i2, i3, intent);
    }
}
