package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class l4 implements li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8787;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AdblockerSourceManagementActivity f8788;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ List f8789;

    public /* synthetic */ l4(AdblockerSourceManagementActivity adblockerSourceManagementActivity, List list, int i2) {
        this.f8787 = i2;
        this.f8788 = adblockerSourceManagementActivity;
        this.f8789 = list;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f8787;
        List list = this.f8789;
        AdblockerSourceManagementActivity adblockerSourceManagementActivity = this.f8788;
        if (i2 != 0) {
            adblockerSourceManagementActivity.lambda$showDeleteCacheDialog$5(list, mi1Var, m30Var);
        } else {
            adblockerSourceManagementActivity.lambda$showFilterSourceDeleteInfo$27(list, mi1Var, m30Var);
        }
    }
}
