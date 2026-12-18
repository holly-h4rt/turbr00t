package i;

import acr.browser.lightning.adapters.ActionableAdapter;
import acr.browser.lightning.dialog.IActionableDialogStringResProvider;
import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.MainActivity;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class l40 implements li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f8790;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f8791;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f8792;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8793 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f8794;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f8795;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f8796;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f8797;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f8798;

    public /* synthetic */ l40(ActionableAdapter actionableAdapter, IActionableDialogStringResProvider iActionableDialogStringResProvider, Activity activity, n9 n9Var, AtomicReference atomicReference, c01 c01Var, boolean z, View view) {
        this.f8796 = actionableAdapter;
        this.f8795 = iActionableDialogStringResProvider;
        this.f8790 = activity;
        this.f8791 = n9Var;
        this.f8792 = atomicReference;
        this.f8797 = c01Var;
        this.f8794 = z;
        this.f8798 = view;
    }

    public /* synthetic */ l40(fe1 fe1Var, DownloadInfo downloadInfo, boolean z, CheckBox checkBox, AtomicBoolean atomicBoolean, CheckBox checkBox2, List list, mi1 mi1Var) {
        this.f8796 = fe1Var;
        this.f8795 = downloadInfo;
        this.f8794 = z;
        this.f8790 = checkBox;
        this.f8791 = atomicBoolean;
        this.f8792 = checkBox2;
        this.f8797 = list;
        this.f8798 = mi1Var;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        du2 du2Var;
        xg0 ie1Var;
        int i2 = this.f8793;
        KeyEvent.Callback callback = this.f8798;
        Object obj = this.f8797;
        Object obj2 = this.f8792;
        Object obj3 = this.f8791;
        KeyEvent.Callback callback2 = this.f8790;
        Object obj4 = this.f8795;
        Object obj5 = this.f8796;
        if (i2 != 0) {
            fe1 fe1Var = (fe1) obj5;
            DownloadInfo downloadInfo = (DownloadInfo) obj4;
            CheckBox checkBox = (CheckBox) callback2;
            AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
            CheckBox checkBox2 = (CheckBox) obj2;
            List list = (List) obj;
            mi1 mi1Var2 = (mi1) callback;
            MainActivity mainActivity = ((je1) fe1Var.f5568).f7775;
            if (mi1Var.m7286() == 0) {
                ie1Var = new de1(fe1Var, mainActivity, downloadInfo, this.f8794, checkBox, atomicBoolean, checkBox2, list, mi1Var, mi1Var2);
            } else {
                if (mi1Var.m7286() != 1) {
                    mi1Var.dismiss();
                    mi1Var2.dismiss();
                    return;
                }
                ie1Var = new ie1(fe1Var, mainActivity, downloadInfo, list, mi1Var, mi1Var2, 1);
            }
            ie1Var.execute();
            return;
        }
        ActionableAdapter actionableAdapter = (ActionableAdapter) obj5;
        IActionableDialogStringResProvider iActionableDialogStringResProvider = (IActionableDialogStringResProvider) obj4;
        Activity activity = (Activity) callback2;
        n9 n9Var = (n9) obj3;
        AtomicReference atomicReference = (AtomicReference) obj2;
        c01 c01Var = (c01) obj;
        View view = (View) callback;
        int selectedCount = actionableAdapter.getSelectedCount();
        CharSequence confirmationText = iActionableDialogStringResProvider.getConfirmationText(activity, actionableAdapter.getSelectedCount());
        boolean z = this.f8794;
        if (confirmationText == null) {
            mi1Var.dismiss();
            c01 c01Var2 = (c01) atomicReference.get();
            HashMap hashMap = d43.O;
            if (c01Var2 != null) {
                c01Var = c01Var2;
            }
            du2Var = new du2(c01Var, actionableAdapter.getSelectedItems(), Boolean.valueOf(z));
        } else {
            if (selectedCount <= 0) {
                he0.m5796(view, iActionableDialogStringResProvider.getNothingText(activity), -1).show();
                return;
            }
            if (confirmationText.length() != 0) {
                idm.internet.download.manager.a.m10846(activity, iActionableDialogStringResProvider.getConfirmationText(activity, actionableAdapter.getSelectedCount()), new s30(mi1Var, n9Var, atomicReference, c01Var, actionableAdapter, z), false);
                return;
            }
            mi1Var.dismiss();
            c01 c01Var3 = (c01) atomicReference.get();
            HashMap hashMap2 = d43.O;
            if (c01Var3 != null) {
                c01Var = c01Var3;
            }
            du2Var = new du2(c01Var, actionableAdapter.getSelectedItems(), Boolean.valueOf(z));
        }
        n9Var.mo1159(du2Var);
    }
}
