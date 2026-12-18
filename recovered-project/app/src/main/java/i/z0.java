package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.dialog.AdblockerHelper;
import acr.browser.lightning.fragment.AccessibilitySettingsFragment;
import acr.browser.lightning.fragment.AdvancedSettingsFragment;
import acr.browser.lightning.utils.AdBlock;
import android.view.View;
import idm.internet.download.manager.AdblockWhitelistActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class z0 implements ki1, li1, xw0, hi1, ji1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17056;

    public /* synthetic */ z0(int i2) {
        this.f17056 = i2;
    }

    @Override // i.xw0
    public boolean isCancelled() {
        boolean lambda$loadEngine$0;
        boolean lambda$refreshManualFilters$3;
        if (this.f17056 != 15) {
            lambda$refreshManualFilters$3 = AdBlock.Delegate.lambda$refreshManualFilters$3();
            return lambda$refreshManualFilters$3;
        }
        lambda$loadEngine$0 = AdBlock.Delegate.lambda$loadEngine$0();
        return lambda$loadEngine$0;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f17056;
        if (i2 == 14) {
            mi1Var.dismiss();
            return;
        }
        if (i2 == 21) {
            mi1Var.dismiss();
            return;
        }
        if (i2 == 24) {
            mi1Var.dismiss();
            return;
        }
        if (i2 == 18) {
            int i3 = AdblockWhitelistActivity.f17534;
            mi1Var.dismiss();
        } else {
            if (i2 == 19) {
                AdblockerHelper.m1437(mi1Var, m30Var);
                return;
            }
            if (i2 == 26) {
                mi1Var.dismiss();
            } else if (i2 != 27) {
                mi1Var.dismiss();
            } else {
                mi1Var.dismiss();
            }
        }
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
        int i2 = this.f17056;
        if (i2 == 17) {
            int i3 = AdblockWhitelistActivity.f17534;
            return;
        }
        if (i2 == 20) {
            AdblockerSourceManagementActivity.lambda$showManualFilterSourceAddCombinedInfo$20(mi1Var, charSequence);
        } else if (i2 != 25) {
            AdvancedSettingsFragment.lambda$onPreferenceClick$0(mi1Var, charSequence);
        } else {
            AdblockerSourceManagementActivity.lambda$showManualFilterSourceEditCombinedInfo$16(mi1Var, charSequence);
        }
    }

    @Override // i.ji1
    /* renamed from: ۦۖۢ */
    public boolean mo2111(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        boolean lambda$showResetDialog$2;
        boolean lambda$showDeleteCacheDialog$4;
        if (this.f17056 != 22) {
            lambda$showDeleteCacheDialog$4 = AdblockerSourceManagementActivity.lambda$showDeleteCacheDialog$4(mi1Var, numArr, charSequenceArr);
            return lambda$showDeleteCacheDialog$4;
        }
        lambda$showResetDialog$2 = AdblockerSourceManagementActivity.lambda$showResetDialog$2(mi1Var, numArr, charSequenceArr);
        return lambda$showResetDialog$2;
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$initPrefs$1;
        lambda$initPrefs$1 = AccessibilitySettingsFragment.lambda$initPrefs$1(mi1Var, view, i2, charSequence);
        return lambda$initPrefs$1;
    }
}
