package i;

import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.activity.HideElementFilterSourceActivity;
import acr.browser.lightning.fragment.GeneralSettingsFragment;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.view.View;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import i.ab2;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.HostsWhitelistManagement;
import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class vk0 implements LibraryVersionComponent.VersionExtractor, hi1, li1, ki1, ji1 {

    /* renamed from: ۦۖۘ */
    public final /* synthetic */ int f15285;

    public /* synthetic */ vk0(int i2) {
        this.f15285 = i2;
    }

    /* renamed from: ۦۖ۠ */
    public static /* synthetic */ void m9706(Object obj, Object obj2, Object obj3, Object obj4, String str) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4);
    }

    /* renamed from: ۦۖۡ */
    public static /* synthetic */ void m9707(Object obj, String str) {
        throw new IllegalArgumentException(ab2.AnonymousClass0.m(str, obj));
    }

    /* renamed from: ۦۖۦ */
    public static /* synthetic */ void m9708(String str) {
        throw new IOException(str);
    }

    /* renamed from: ۦۖۧ */
    public static /* synthetic */ void m9709(Object obj, Object obj2, Object obj3, Object obj4, String str) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    /* renamed from: ۦۖۨ */
    public static /* synthetic */ void m9710(int i2, String str) {
        throw new IllegalArgumentException(str + i2);
    }

    /* renamed from: ۦۖ۫ */
    public static /* bridge */ /* synthetic */ ApplicationExitInfo m9711(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String extract(Object obj) {
        String lambda$getComponents$1;
        String lambda$getComponents$2;
        String lambda$getComponents$3;
        int i2 = this.f15285;
        Context context = (Context) obj;
        if (i2 == 0) {
            lambda$getComponents$1 = FirebaseCommonRegistrar.lambda$getComponents$1(context);
            return lambda$getComponents$1;
        }
        if (i2 != 1) {
            lambda$getComponents$3 = FirebaseCommonRegistrar.lambda$getComponents$3(context);
            return lambda$getComponents$3;
        }
        lambda$getComponents$2 = FirebaseCommonRegistrar.lambda$getComponents$2(context);
        return lambda$getComponents$2;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f15285;
        if (i2 == 14) {
            mi1Var.dismiss();
            return;
        }
        if (i2 == 16) {
            mi1Var.dismiss();
            return;
        }
        if (i2 == 23) {
            mi1Var.dismiss();
            return;
        }
        if (i2 == 18) {
            mi1Var.dismiss();
            return;
        }
        if (i2 == 19) {
            mi1Var.dismiss();
            return;
        }
        switch (i2) {
            case 25:
                mi1Var.dismiss();
                return;
            case 26:
                mi1Var.dismiss();
                return;
            case 27:
                mi1Var.dismiss();
                return;
            default:
                int i3 = HostsWhitelistManagement.f17835;
                mi1Var.dismiss();
                return;
        }
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
        int i2 = this.f15285;
        if (i2 == 3) {
            int i3 = FolderPicker.f17791;
            return;
        }
        if (i2 == 22) {
            HideElementFilterSourceActivity.lambda$showHideElementFilterSourceAddCombinedInfo$7(mi1Var, charSequence);
            return;
        }
        if (i2 == 24) {
            HideElementFilterSourceActivity.lambda$showEditRecordsDialog$12(mi1Var, charSequence);
            return;
        }
        if (i2 == 12) {
            GrabberActivity.lambda$setupHeaderView$19(mi1Var, charSequence);
            return;
        }
        if (i2 == 13) {
            GrabberActivity.lambda$onOptionsItemSelected$33(mi1Var, charSequence);
            return;
        }
        switch (i2) {
            case 8:
                GeneralSettingsFragment.lambda$searchUrlPicker$0(mi1Var, charSequence);
                return;
            case 9:
                GeneralSettingsFragment.lambda$agentPicker$11(mi1Var, charSequence);
                return;
            case 10:
                GeneralSettingsFragment.lambda$homePicker$8(mi1Var, charSequence);
                return;
            default:
                int i4 = HostsWhitelistManagement.f17835;
                return;
        }
    }

    @Override // i.ji1
    /* renamed from: ۦۖۢ */
    public boolean mo2111(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        boolean lambda$onCreate$3;
        lambda$onCreate$3 = GrabberActivity.lambda$onCreate$3(mi1Var, numArr, charSequenceArr);
        return lambda$onCreate$3;
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$onOptionsItemSelected$36;
        lambda$onOptionsItemSelected$36 = GrabberActivity.lambda$onOptionsItemSelected$36(mi1Var, view, i2, charSequence);
        return lambda$onOptionsItemSelected$36;
    }
}
