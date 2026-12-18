package i;

import acr.browser.lightning.activity.BrowserLauncher;
import acr.browser.lightning.activity.PageResourceListActivity;
import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.bottomsheets.PopupBottomSheet;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.database.passwords.GeneratedPasswordRecovery;
import acr.browser.lightning.database.passwords.PasswordEntry;
import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import acr.browser.lightning.view.ReorderableSelectableAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.graphics.drawable.IconCompat;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.userscript.UserScriptLog;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ma1 implements gn, li1, j62, di1, PopupMenu.OnMenuItemClickListener, y2, SynchronizationGuard.CriticalSection {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9509;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f9510;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f9511;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f9512;

    public /* synthetic */ ma1(Object obj, Object obj2, Object obj3, int i2) {
        this.f9509 = i2;
        this.f9510 = obj;
        this.f9512 = obj2;
        this.f9511 = obj3;
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        Object lambda$logAndUpdateState$4;
        lambda$logAndUpdateState$4 = ((Uploader) this.f9510).lambda$logAndUpdateState$4((ArrayList) this.f9512, (TransportContext) this.f9511, 0L);
        return lambda$logAndUpdateState$4;
    }

    @Override // i.y2
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        return ReorderableSelectableAdapter.m2049((ReorderableSelectableAdapter) this.f9510, (c01) this.f9512, (String) this.f9511, i2, i3, intent);
    }

    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Object, i.kb] */
    /* JADX WARN: Type inference failed for: r1v9, types: [i.ne2, java.lang.Object] */
    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        String str;
        int i2 = this.f9509;
        Object obj = this.f9511;
        Object obj2 = this.f9512;
        Object obj3 = this.f9510;
        int i3 = 1;
        if (i2 == 1) {
            MainActivity mainActivity = (MainActivity) obj3;
            Runnable runnable = (Runnable) obj;
            int i4 = MainActivity.f17890;
            ((ox0) obj2).f11374 = true;
            d43.m4566(d43.f4112).m7591("idm_pref_hide_samsung_sleeping_apps", true);
            int i5 = runnable != null ? 158 : 138;
            try {
                try {
                    mainActivity.startActivityForResult(new Intent("com.samsung.android.sm.ACTION_OPEN_CHECKABLE_LISTACTIVITY").setPackage("com.samsung.android.lool").putExtra("activity_type", 2), i5);
                    return;
                } catch (Throwable unused) {
                    mainActivity.startActivityForResult(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", mainActivity.getPackageName(), null)), i5);
                    return;
                }
            } catch (Throwable th) {
                d43.m4315(mainActivity.getApplicationContext(), th.getMessage(), 1);
                return;
            }
        }
        if (i2 == 2) {
            MainActivity mainActivity2 = (MainActivity) obj3;
            int i6 = MainActivity.f17890;
            boolean z = !((CheckBox) obj).isChecked();
            ((ox0) obj2).f11377 = z;
            d43.m4566(d43.f4112).m7591("sbscm", z);
            LinkedHashMap linkedHashMap = rz0.O;
            Context applicationContext = mainActivity2.getApplicationContext();
            d43.m4567(mainActivity2).m7971(1);
            p7.m8078().m8122(new y7(applicationContext, 11));
            ?? obj4 = new Object();
            obj4.f10227 = mainActivity2;
            obj4.f10226 = "idm_plus_browser_shortcut_l";
            obj4.f10224 = mainActivity2.getString(R.string.app_name_browser);
            obj4.f10222 = mainActivity2.getString(R.string.app_name_browser);
            obj4.f10223 = IconCompat.m2243(mainActivity2, t8.f13848[t8.m9241(mainActivity2)]);
            obj4.f10228 = new Intent[]{new Intent(mainActivity2, (Class<?>) BrowserLauncher.class).setAction("android.intent.action.VIEW").putExtra("extra_data", "MainActivity")};
            if (TextUtils.isEmpty(obj4.f10224)) {
                str = "Shortcut must have a non-empty label";
            } else {
                Intent[] intentArr = obj4.f10228;
                if (intentArr != null && intentArr.length != 0) {
                    pe2.m8185(mainActivity2, obj4);
                    if (pe2.m8197(mainActivity2)) {
                        return;
                    }
                    d43.m4244(mainActivity2, mainActivity2.getString(R.string.message_added_to_homescreen), 1);
                    return;
                }
                str = "Shortcut must have an intent";
            }
            jk.m6316(str);
            return;
        }
        if (i2 == 3) {
            fe1 fe1Var = (fe1) obj3;
            new h80(fe1Var, ((je1) fe1Var.f5568).f7775, (DownloadInfo) obj2, (mi1) obj, 8).execute();
            return;
        }
        if (i2 == 4) {
            MainActivity.a aVar = (MainActivity.a) obj3;
            DownloadInfo downloadInfo = (DownloadInfo) obj2;
            DownloadInfo downloadInfo2 = (DownloadInfo) obj;
            List asList = mi1Var.m7287() != null ? Arrays.asList(mi1Var.m7287()) : Collections.EMPTY_LIST;
            new idm.internet.download.manager.p0(aVar, aVar.getActivity(), aVar.getString(R.string.av_merging), new DownloadInfo(true), aVar.getActivity().getApplicationContext(), downloadInfo, downloadInfo2, new Object(), asList.contains(1), asList.contains(0)).execute();
            return;
        }
        if (i2 == 9) {
            ((PasswordManagerActivity) obj3).lambda$confirmDiscardGeneratedPasswordRecovery$27((GeneratedPasswordRecovery) obj2, (mi1) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 10) {
            ((PasswordManagerActivity) obj3).lambda$showPinDialog$10((MaterialEditText) obj2, (Runnable) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 17) {
            ((ReorderableSelectableDialog) obj3).lambda$show$0((MaterialEditText) obj2, (ReorderableSelectableAdapter) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 18) {
            b71 b71Var = (b71) obj3;
            AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
            EditText editText = (EditText) obj;
            atomicBoolean.set(!atomicBoolean.get());
            mi1Var.m7293(m30Var).setText(atomicBoolean.get() ? R.string.external : R.string.internal);
            b71Var.m3687(atomicBoolean.get(), editText.getVisibility() == 0 ? editText.getText() : null);
            return;
        }
        switch (i2) {
            case 12:
                ((PasswordManagerActivity) obj3).lambda$showImportPasswordDialog$40((MaterialEditText) obj2, (String) obj, mi1Var, m30Var);
                return;
            case 13:
                ((PasswordManagerActivity) obj3).lambda$showEncryptedExportPasswordDialog$44((MaterialEditText) obj2, (MaterialEditText) obj, mi1Var, m30Var);
                return;
            case 14:
                ((PopupBottomSheet) obj3).lambda$onCreateSheetView$2((q) obj2, (View) obj, mi1Var, m30Var);
                return;
            default:
                int i7 = UserScriptLogActivity.f18282;
                ((UserScriptLogActivity) obj3).m10988(new g03((k13) obj2, (UserScriptLog) obj, i3));
                return;
        }
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$setOnClickCopyOptionListener$5;
        boolean lambda$showItemActionsPopup$53;
        boolean lambda$onCreateSheetView$5;
        int i2 = this.f9509;
        Object obj = this.f9511;
        Object obj2 = this.f9512;
        Object obj3 = this.f9510;
        if (i2 == 8) {
            lambda$setOnClickCopyOptionListener$5 = ((PageResourceListActivity) obj3).lambda$setOnClickCopyOptionListener$5((TextView) obj2, (String) obj, menuItem);
            return lambda$setOnClickCopyOptionListener$5;
        }
        if (i2 != 11) {
            lambda$onCreateSheetView$5 = ((PreviewBottomSheet) obj3).lambda$onCreateSheetView$5((Activity) obj2, (String) obj, menuItem);
            return lambda$onCreateSheetView$5;
        }
        lambda$showItemActionsPopup$53 = ((PasswordManagerActivity) obj3).lambda$showItemActionsPopup$53((List) obj2, (PasswordEntry) obj, menuItem);
        return lambda$showItemActionsPopup$53;
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ */
    public void mo2112(mi1 mi1Var, View view) {
        ((PageResourceListActivity) this.f9510).lambda$showInfo$10((ai) this.f9512, (View) this.f9511, mi1Var, view);
    }

    @Override // i.j62
    /* renamed from: ۦۖۨ */
    public boolean mo4981(b01 b01Var) {
        int i2 = this.f9509;
        Object obj = this.f9511;
        Object obj2 = this.f9512;
        p7 p7Var = (p7) this.f9510;
        a52 a52Var = (a52) obj2;
        if (i2 != 5) {
            AtomicReference atomicReference = (AtomicReference) obj;
            cp1 cp1Var = (cp1) b01Var;
            if (!cp1Var.m4047(a52Var) || p7Var.O(cp1Var)) {
                return true;
            }
            atomicReference.set(cp1Var);
            return false;
        }
        ArrayList arrayList = (ArrayList) obj;
        cp1 cp1Var2 = (cp1) b01Var;
        if (!cp1Var2.m4047(a52Var) || p7Var.O(cp1Var2)) {
            return true;
        }
        arrayList.add(cp1Var2);
        return true;
    }

    @Override // i.gn
    /* renamed from: ۦۖ۫ */
    public Object mo5681(fn fnVar) {
        kx kxVar = (kx) this.f9510;
        wx wxVar = (wx) this.f9512;
        oq0 oq0Var = (oq0) this.f9511;
        ym0 ym0Var = new ym0((a51) kxVar.mo5993(p12.f11460), 8);
        n52 n52Var = fnVar.f5678;
        if (n52Var != null) {
            n52Var.addListener(ym0Var, f70.f5422);
        }
        return qe3.m8504(qe3.m8500(kxVar), null, wxVar, new fp(oq0Var, fnVar, null, 4), 1);
    }
}
