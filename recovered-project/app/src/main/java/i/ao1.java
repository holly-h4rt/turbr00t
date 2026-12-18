package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.bottomsheets.PopupBottomSheet;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import android.app.ActivityManager;
import android.content.Intent;
import android.view.View;
import com.aspsine.multithreaddownload.core.Pair;
import com.google.firebase.components.DependencyException;
import i.ab2;
import idm.internet.download.manager.SavedPasswords;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ao1 implements i62, xw0, li1, ki1, hi1, ji1, eu, bc {

    /* renamed from: ۦۖۘ */
    public final /* synthetic */ int f2800;

    public /* synthetic */ ao1(int i2) {
        this.f2800 = i2;
    }

    /* renamed from: ۥۡ۬ۗ */
    public static /* synthetic */ void m3524(int i2, String str) {
        throw new IllegalStateException((str + i2).toString());
    }

    /* renamed from: ۦۖۖ */
    public static /* synthetic */ void m3525(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    /* renamed from: ۦۖۗ */
    public static /* synthetic */ void m3526(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(str + obj + obj2 + obj3);
    }

    /* renamed from: ۦۖۘ */
    public static /* synthetic */ void m3527(Object obj, String str) {
        throw new IllegalStateException(ab2.AnonymousClass0.m(str, obj).toString());
    }

    /* renamed from: ۦۖۙ */
    public static /* synthetic */ void m3528(Object obj, String str, Object obj2) {
        throw new DependencyException(str + obj + obj2);
    }

    /* renamed from: ۦۖۚ */
    public static /* synthetic */ void m3529(Object obj, Object obj2, Object obj3, Object obj4, String str) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    /* renamed from: ۦۖۛ */
    public static /* synthetic */ void m3530(Object obj, Object obj2, Object obj3, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString(), th);
    }

    /* renamed from: ۦۖۜ */
    public static /* synthetic */ void m3531(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3).toString());
    }

    /* renamed from: ۦۖ۟ */
    public static /* synthetic */ void m3532(Object obj, StringBuilder sb) {
        sb.append(", ");
        sb.append(obj);
        throw new IllegalStateException(sb.toString().toString());
    }

    /* renamed from: ۦۖۤ */
    public static /* synthetic */ void m3533(int i2, String str) {
        throw new IllegalStateException(str + i2);
    }

    /* renamed from: ۦۖۥ */
    public static /* synthetic */ void m3534(Object obj, f61 f61Var, Exception exc) {
        throw new d61(f61Var, "Malformed numeric value (" + obj + ((Object) ")"), exc);
    }

    /* renamed from: ۦۖۦ */
    public static /* bridge */ /* synthetic */ int m3535(ActivityManager.RecentTaskInfo recentTaskInfo) {
        return recentTaskInfo.taskId;
    }

    /* renamed from: ۦۖۧ */
    public static /* bridge */ /* synthetic */ Intent m3536(ActivityManager.RecentTaskInfo recentTaskInfo) {
        return recentTaskInfo.baseIntent;
    }

    /* renamed from: ۦۗ۫ */
    public static /* synthetic */ void m3537(Object obj, String str) {
        throw new IllegalStateException((str + obj + '\'').toString());
    }

    @Override // i.xw0
    public boolean isCancelled() {
        return false;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        switch (this.f2800) {
            case 10:
                mi1Var.dismiss();
                return;
            case 11:
                mi1Var.dismiss();
                return;
            case 12:
                mi1Var.dismiss();
                return;
            case 13:
            default:
                int i2 = SavedPasswords.f17984;
                mi1Var.dismiss();
                return;
            case 14:
                mi1Var.dismiss();
                return;
            case 15:
                mi1Var.dismiss();
                return;
        }
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
        PopupBottomSheet.lambda$onCreateSheetView$1(mi1Var, charSequence);
    }

    @Override // i.i62
    /* renamed from: ۦۖ۠ */
    public b01 mo3538(gb gbVar) {
        return cp1.m4030(gbVar);
    }

    @Override // i.bc
    /* renamed from: ۦۖۡ */
    public ma mo3539(f72 f72Var, v52 v52Var) {
        n22 n22Var;
        ma maVar = v52Var.f15010;
        o22 o22Var = (o22) maVar.m7197();
        if (o22Var == null || (n22Var = o22Var.f10519) == null || ((it0) maVar.f9497).m6156("Proxy-Authorization") != null) {
            return null;
        }
        String str = n22Var.f9970;
        String str2 = n22Var.f9969;
        str.getClass();
        str2.getClass();
        String m3629 = b23.m3629(str, str2, yp.f16916);
        y42 m7198 = maVar.m7198();
        m7198.m10032("Proxy-Authorization", m3629);
        return new ma(m7198);
    }

    @Override // i.ji1
    /* renamed from: ۦۖۢ */
    public boolean mo2111(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        boolean lambda$onReceivedSslError$17;
        lambda$onReceivedSslError$17 = PreviewBottomSheet.lambda$onReceivedSslError$17(mi1Var, numArr, charSequenceArr);
        return lambda$onReceivedSslError$17;
    }

    @Override // i.eu
    /* renamed from: ۦۖۨ */
    public void mo3540(Object obj) {
        PreviewBottomSheet.lambda$cancelPendingSslErrors$25((Pair) obj);
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$startExport$38;
        lambda$startExport$38 = PasswordManagerActivity.lambda$startExport$38(mi1Var, view, i2, charSequence);
        return lambda$startExport$38;
    }
}
