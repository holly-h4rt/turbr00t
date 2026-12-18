package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.dialog.ReorderableSelectableMenuDialog;
import acr.browser.lightning.view.ReorderableSelectableMenuAdapter;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import com.rengwuxian.materialedittext.MaterialEditText;
import idm.internet.download.manager.IDMSettingsActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class u4 implements DialogInterface.OnShowListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14408;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f14409;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f14410;

    public /* synthetic */ u4(int i2, Object obj, Object obj2) {
        this.f14408 = i2;
        this.f14409 = obj;
        this.f14410 = obj2;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        vw0 vw0Var;
        y2 p4Var;
        int i2 = this.f14408;
        Object obj = this.f14410;
        Object obj2 = this.f14409;
        if (i2 == 0) {
            ((AdblockerSourceManagementActivity) obj2).lambda$showAddOrEditFiltersDialog$11((EditText) obj, dialogInterface);
            return;
        }
        int i3 = 1;
        if (i2 == 1) {
            ((BrowserActivity) obj2).lambda$showMultiLinkDialog$40((MaterialEditText) obj, dialogInterface);
            return;
        }
        if (i2 != 2) {
            int i4 = 5;
            int i5 = 3;
            if (i2 == 3) {
                try {
                    ((View) obj2).postDelayed(new re((mi1) obj, i4), 10L);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            } else if (i2 == 4) {
                vw0Var = ((r11) obj2).f12654;
                p4Var = new oi((MaterialEditText) obj, i5);
            } else {
                if (i2 != 5) {
                    ReorderableSelectableMenuDialog.lambda$show$5((ReorderableSelectableMenuAdapter) obj2, (RecyclerView) obj, dialogInterface);
                    return;
                }
                jk1 jk1Var = (jk1) obj;
                ComponentCallbacks2 componentCallbacks2 = (Activity) ((fc0) obj2).f5499;
                if (!(componentCallbacks2 instanceof vw0)) {
                    return;
                }
                vw0Var = (vw0) componentCallbacks2;
                p4Var = new dk1(jk1Var);
            }
        } else {
            vw0Var = (IDMSettingsActivity) obj2;
            p4Var = new p4((EditText) obj, i3);
        }
        vw0Var.setActivityResultListener(p4Var);
    }
}
