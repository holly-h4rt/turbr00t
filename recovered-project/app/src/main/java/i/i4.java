package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import com.aspsine.multithreaddownload.util.AdblockerListSource;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class i4 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7011;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AdblockerSourceManagementActivity f7012;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f7013;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ AdblockerListSource f7014;

    public /* synthetic */ i4(AdblockerSourceManagementActivity adblockerSourceManagementActivity, AdblockerListSource adblockerListSource, int i2, int i3) {
        this.f7011 = i3;
        this.f7012 = adblockerSourceManagementActivity;
        this.f7014 = adblockerListSource;
        this.f7013 = i2;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f7011;
        int i3 = this.f7013;
        AdblockerListSource adblockerListSource = this.f7014;
        AdblockerSourceManagementActivity adblockerSourceManagementActivity = this.f7012;
        if (i2 == 0) {
            adblockerSourceManagementActivity.lambda$showManualFilterSourceAddCombinedInfo$22(adblockerListSource, i3, mi1Var, m30Var);
        } else if (i2 != 1) {
            adblockerSourceManagementActivity.lambda$showManualFilterSourceEditCombinedInfo$18(adblockerListSource, i3, mi1Var, m30Var);
        } else {
            adblockerSourceManagementActivity.lambda$showManualFilterSourceDeleteInfo$26(adblockerListSource, i3, mi1Var, m30Var);
        }
    }
}
