package i;

import acr.browser.lightning.activity.ReadingActivity;
import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.activity.WebsiteSettingsListActivity;
import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import acr.browser.lightning.dialog.ReorderableSelectableMenuDialog;
import acr.browser.lightning.view.ReorderableSelectableAdapter;
import acr.browser.lightning.view.ReorderableSelectableMenuAdapter;
import acr.browser.lightning.view.ServiceWorkerDownloadBridge;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import android.widget.SeekBar;
import androidx.appcompat.widget.PopupMenu;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.turbr00t.idm.R;
import idm.internet.download.manager.SeekPreference;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class x12 implements li1, ca3, PopupMenu.OnMenuItemClickListener, SynchronizationGuard.CriticalSection, i01, y2, gn {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16022;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f16023;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f16024;

    public /* synthetic */ x12(int i2, Object obj, Object obj2) {
        this.f16022 = i2;
        this.f16023 = obj;
        this.f16024 = obj2;
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        Object lambda$logAndUpdateState$5;
        Object lambda$logAndUpdateState$7;
        int i2 = this.f16022;
        Object obj = this.f16024;
        Uploader uploader = (Uploader) this.f16023;
        if (i2 != 7) {
            lambda$logAndUpdateState$7 = uploader.lambda$logAndUpdateState$7((HashMap) obj);
            return lambda$logAndUpdateState$7;
        }
        lambda$logAndUpdateState$5 = uploader.lambda$logAndUpdateState$5((ArrayList) obj);
        return lambda$logAndUpdateState$5;
    }

    @Override // i.y2
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        boolean lambda$openSubtitlePicker$35;
        lambda$openSubtitlePicker$35 = ((VideoPlayerOverlay) this.f16023).lambda$openSubtitlePicker$35((vw0) this.f16024, i2, i3, intent);
        return lambda$openSubtitlePicker$35;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f16022;
        Object obj = this.f16024;
        Object obj2 = this.f16023;
        if (i2 == 0) {
            ((ReadingActivity) obj2).lambda$onOptionsItemSelected$4((SeekBar) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 1) {
            ReorderableSelectableDialog.m1528((ReorderableSelectableDialog) obj2, (ReorderableSelectableAdapter) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 2) {
            ((ReorderableSelectableMenuDialog) obj2).lambda$show$3((ReorderableSelectableMenuAdapter) obj, mi1Var, m30Var);
            return;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                ((WebsiteSettingsListActivity) obj2).lambda$deleteSettings$4((Collection) obj, mi1Var, m30Var);
                return;
            } else {
                SeekPreference.m10828((SeekPreference) obj2, (View) obj, mi1Var);
                return;
            }
        }
        b71 b71Var = (b71) obj2;
        View view = (View) obj;
        t62 t62Var = (t62) b71Var.f3036;
        int i3 = t62Var.f13838;
        ArrayList arrayList = t62Var.f13837;
        if (i3 < 0 || i3 >= arrayList.size()) {
            he0.m5797(R.string.select_an_option, mi1Var.f9645).show();
            return;
        }
        if (((u62) b71Var.f3034) != null) {
            v62 v62Var = (v62) arrayList.get(t62Var.f13838);
            ((u62) b71Var.f3034).mo6760(v62Var.f15029, b71.m3685(view.getContext(), v62Var.f15029, v62Var.f15028));
        }
        mi1Var.dismiss();
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        wq2 wq2Var = (wq2) this.f16023;
        Uri uri = (Uri) this.f16024;
        try {
            if (menuItem.getItemId() == 1) {
                wq2Var.startActivity(new Intent(wq2Var.getActivity(), (Class<?>) rz0.m8960(wq2Var.getActivity(), false)).putExtra("reordered", true).addFlags(131072).putExtra("extra_called_from_within_app", true).setData(uri));
            } else {
                d43.m4240(wq2Var.getActivity(), new Intent("android.intent.action.VIEW", uri).addFlags(268435456));
            }
        } catch (Exception e) {
            d43.m4315(wq2Var.getActivity(), e.getMessage(), 1);
        }
        return true;
    }

    @Override // i.i01
    /* renamed from: ۦۖۡ */
    public void mo3821(String str) {
        UserScriptListActivity userScriptListActivity = (UserScriptListActivity) this.f16023;
        sz2 sz2Var = (sz2) this.f16024;
        int i2 = UserScriptListActivity.f18279;
        try {
            if (TextUtils.isEmpty(str)) {
                d43.m4315(userScriptListActivity, userScriptListActivity.getString(R.string.select_file), 1);
            } else {
                new b03(userScriptListActivity, userScriptListActivity, str, sz2Var).execute();
            }
        } catch (Throwable th) {
            d43.m4243(userScriptListActivity, th);
        }
    }

    @Override // i.ca3
    /* renamed from: ۦۖۨ */
    public void mo3952(WebView webView, x93 x93Var, Uri uri, boolean z, s41 s41Var) {
        ServiceWorkerDownloadBridge.lambda$install$0((WebView) this.f16023, (ServiceWorkerDownloadBridge) this.f16024, webView, x93Var, uri, z, s41Var);
    }

    @Override // i.gn
    /* renamed from: ۦۖ۫ */
    public Object mo5681(fn fnVar) {
        Executor executor = (Executor) this.f16023;
        lq0 lq0Var = (lq0) this.f16024;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        na1 na1Var = new na1(atomicBoolean, 1);
        n52 n52Var = fnVar.f5678;
        if (n52Var != null) {
            n52Var.addListener(na1Var, f70.f5422);
        }
        executor.execute(new z81(atomicBoolean, fnVar, lq0Var, 17));
        return zw2.f17509;
    }
}
