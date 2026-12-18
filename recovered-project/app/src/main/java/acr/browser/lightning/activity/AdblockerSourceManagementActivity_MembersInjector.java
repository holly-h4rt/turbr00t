package acr.browser.lightning.activity;

import acr.browser.lightning.utils.AdBlock;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AdblockerSourceManagementActivity_MembersInjector implements pk1 {
    private final rz1 mAdBlockProvider;

    private AdblockerSourceManagementActivity_MembersInjector(rz1 rz1Var) {
        this.mAdBlockProvider = rz1Var;
    }

    public static pk1 create(rz1 rz1Var) {
        return new AdblockerSourceManagementActivity_MembersInjector(rz1Var);
    }

    public static void injectMAdBlock(AdblockerSourceManagementActivity adblockerSourceManagementActivity, AdBlock adBlock) {
        adblockerSourceManagementActivity.mAdBlock = adBlock;
    }

    public void injectMembers(AdblockerSourceManagementActivity adblockerSourceManagementActivity) {
        injectMAdBlock(adblockerSourceManagementActivity, (AdBlock) this.mAdBlockProvider.get());
    }
}
