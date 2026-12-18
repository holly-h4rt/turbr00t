package i;

import acr.browser.lightning.activity.BrowserActivity;
import android.app.role.RoleManager;
import android.content.res.Configuration;
import android.view.View;
import androidx.fragment.app.Fragment;
import idm.internet.download.manager.Archive;
import idm.internet.download.manager.backup.BackupRestoreActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class c5 implements li1, hi1, ki1, ji1 {

    /* renamed from: ۦۖۘ */
    public final /* synthetic */ int f3558;

    public /* synthetic */ c5(int i2) {
        this.f3558 = i2;
    }

    /* renamed from: ۦۖ۠ */
    public static /* bridge */ /* synthetic */ Class m3914() {
        return RoleManager.class;
    }

    /* renamed from: ۦۖۡ */
    public static /* bridge */ /* synthetic */ void m3915(Configuration configuration, int i2) {
        configuration.colorMode = i2;
    }

    /* renamed from: ۦۖۦ */
    public static /* synthetic */ void m3916(Fragment fragment, String str) {
        throw new IllegalStateException(str + ((Object) fragment.toString()) + ((Object) " is already attached to a FragmentManager."));
    }

    /* renamed from: ۦۖۧ */
    public static /* bridge */ /* synthetic */ int m3917(Configuration configuration) {
        return configuration.fontWeightAdjustment;
    }

    /* renamed from: ۦۖۨ */
    public static /* bridge */ /* synthetic */ RoleManager m3918(Object obj) {
        return (RoleManager) obj;
    }

    /* renamed from: ۦۖ۫ */
    public static /* bridge */ /* synthetic */ int m3919(Configuration configuration) {
        return configuration.colorMode;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f3558;
        if (i2 == 0) {
            mi1Var.dismiss();
            return;
        }
        if (i2 != 7) {
            if (i2 == 14) {
                mi1Var.dismiss();
                return;
            }
            if (i2 == 16) {
                mi1Var.dismiss();
                return;
            }
            if (i2 == 19) {
                mi1Var.dismiss();
                return;
            }
            if (i2 == 22) {
                mi1Var.dismiss();
                return;
            }
            if (i2 != 9 && i2 != 10) {
                if (i2 == 24) {
                    mi1Var.dismiss();
                    return;
                } else if (i2 != 25) {
                    mi1Var.dismiss();
                    return;
                } else {
                    mi1Var.dismiss();
                    return;
                }
            }
            int i3 = BackupRestoreActivity.f18095;
        }
        mi1Var.dismiss();
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
        int i2 = this.f3558;
        if (i2 == 6) {
            int i3 = Archive.f17556;
            return;
        }
        if (i2 == 18) {
            BrowserActivity.lambda$openAgentPicker$88(mi1Var, charSequence);
        } else if (i2 != 26) {
            BrowserActivity.lambda$addBookmarkAllTabs$116(mi1Var, charSequence);
        } else {
            BrowserActivity.lambda$openSearchEngineDialog$82(mi1Var, charSequence);
        }
    }

    @Override // i.ji1
    /* renamed from: ۦۖۢ */
    public boolean mo2111(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        boolean lambda$onCreate$12;
        boolean lambda$openClearBrowsingData$128;
        boolean lambda$confirmBrowserAppCloseWithoutSave$64;
        boolean lambda$openLoginExternalBrowser$145;
        boolean lambda$openGrabber$131;
        int i2 = this.f3558;
        if (i2 == 15) {
            lambda$onCreate$12 = BrowserActivity.lambda$onCreate$12(mi1Var, numArr, charSequenceArr);
            return lambda$onCreate$12;
        }
        if (i2 == 23) {
            lambda$openClearBrowsingData$128 = BrowserActivity.lambda$openClearBrowsingData$128(mi1Var, numArr, charSequenceArr);
            return lambda$openClearBrowsingData$128;
        }
        if (i2 == 20) {
            lambda$confirmBrowserAppCloseWithoutSave$64 = BrowserActivity.lambda$confirmBrowserAppCloseWithoutSave$64(mi1Var, numArr, charSequenceArr);
            return lambda$confirmBrowserAppCloseWithoutSave$64;
        }
        if (i2 != 21) {
            lambda$openGrabber$131 = BrowserActivity.lambda$openGrabber$131(mi1Var, numArr, charSequenceArr);
            return lambda$openGrabber$131;
        }
        lambda$openLoginExternalBrowser$145 = BrowserActivity.lambda$openLoginExternalBrowser$145(mi1Var, numArr, charSequenceArr);
        return lambda$openLoginExternalBrowser$145;
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$showDownloadLink$175;
        if (this.f3558 != 11) {
            lambda$showDownloadLink$175 = BrowserActivity.lambda$showDownloadLink$175(mi1Var, view, i2, charSequence);
            return lambda$showDownloadLink$175;
        }
        int i3 = BackupRestoreActivity.f18095;
        return false;
    }
}
