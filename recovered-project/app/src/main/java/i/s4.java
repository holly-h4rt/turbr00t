package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.BrowserHistoryActivity;
import acr.browser.lightning.activity.HideElementFilterSourceActivity;
import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.adapters.SearchableAdapter;
import acr.browser.lightning.dialog.BrowserDialog;
import acr.browser.lightning.dialog.DataUsageDialog;
import acr.browser.lightning.fragment.AdvancedSettingsFragment;
import acr.browser.lightning.view.PinchWebview;
import android.animation.Animator;
import android.app.Activity;
import android.content.Intent;
import android.os.SystemClock;
import android.preference.Preference;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.PopupMenu;
import androidx.fragment.app.FragmentManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.transition.Transition;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.dropbox.core.DbxException;
import com.dropbox.core.InvalidAccessTokenException;
import com.dropbox.core.v2.DbxClientV2;
import com.dropbox.core.v2.files.FileMetadata;
import com.dropbox.core.v2.files.ListFolderResult;
import com.dropbox.core.v2.files.Metadata;
import com.dropbox.core.v2.users.SpaceUsage;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.EnhancedIntentService;
import com.turbr00t.idm.R;
import idm.internet.download.manager.BadFiltersManagement;
import idm.internet.download.manager.ColorSelection;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class s4 implements li1, PopupMenu.OnMenuItemClickListener, ii1, rn, g62, m01, zk2, ra0, ed0, OnCompleteListener, wr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13321;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f13322;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f13323;

    public /* synthetic */ s4(int i2, Object obj, Object obj2) {
        this.f13321 = i2;
        this.f13322 = obj;
        this.f13323 = obj2;
    }

    @Override // i.ed0
    public Object execute() {
        int i2 = this.f13321;
        Object obj = this.f13323;
        Object obj2 = this.f13322;
        if (i2 != 24) {
            if (i2 == 25) {
                te teVar = (te) obj;
                DbxClientV2 m5357 = ((fd0) obj2).m5357();
                teVar.m3507();
                SpaceUsage spaceUsage = m5357.users().getSpaceUsage();
                teVar.m3507();
                return new ki2(0L, spaceUsage.getAllocation().isIndividual() ? spaceUsage.getAllocation().getIndividualValue().getAllocated() : -1L, 0L);
            }
            yr0 yr0Var = (yr0) obj2;
            try {
                qm m10207 = yr0Var.m10207("https://www.googleapis.com/drive/v3/about?fields=storageQuota", (te) obj);
                ((HttpURLConnection) m10207.f12394).setRequestMethod("GET");
                int m8654 = m10207.m8654();
                yr0.m10204(m8654, m10207);
                if (m8654 < 200 || m8654 >= 300) {
                    throw new IOException(yr0Var.m10209(R.string.backup_about_failed_x, m8654 + " " + m10207.m8649()));
                }
                JSONObject optJSONObject = new JSONObject(m10207.m8649()).optJSONObject("storageQuota");
                ki2 ki2Var = new ki2(0L, optJSONObject != null ? optJSONObject.optLong("limit", -1L) : -1L, 0L);
                ki2Var.f8441 = (optJSONObject == null || optJSONObject.has("limit")) ? false : true;
                m10207.m8651();
                return ki2Var;
            } finally {
            }
        } else {
            aj0 aj0Var = (aj0) obj;
            DbxClientV2 m53572 = ((fd0) obj2).m5357();
            ArrayList arrayList = new ArrayList();
            try {
                aj0Var.m3507();
                ListFolderResult listFolder = m53572.files().listFolder("/1DMP_Settings_Backups");
                while (true) {
                    aj0Var.m3507();
                    for (Metadata metadata : listFolder.getEntries()) {
                        aj0Var.m3507();
                        if (metadata instanceof FileMetadata) {
                            FileMetadata fileMetadata = (FileMetadata) metadata;
                            arrayList.add(new mc(fileMetadata.getName(), fileMetadata.getPathDisplay(), fileMetadata.getSize(), "application/vnd.1dm.backup", (fileMetadata.getServerModified() != null ? Long.valueOf(fileMetadata.getServerModified().getTime()) : null).longValue()));
                        }
                    }
                    if (!listFolder.getHasMore()) {
                        return new mj0(arrayList, null);
                    }
                    aj0Var.m3507();
                    SystemClock.sleep(500L);
                    aj0Var.m3507();
                    listFolder = m53572.files().listFolderContinue(listFolder.getCursor());
                }
            } catch (DbxException e) {
                if (e instanceof InvalidAccessTokenException) {
                    throw e;
                }
                if (e.getMessage() == null) {
                    throw e;
                }
                if (e.getMessage().contains("path/not_found")) {
                    return new mj0(new ArrayList(), null);
                }
                throw e;
            }
        }
    }

    @Override // i.rn
    public void onCancel() {
        int i2 = this.f13321;
        Object obj = this.f13323;
        Object obj2 = this.f13322;
        if (i2 != 12) {
            ((Transition) obj2).cancel();
            ((z4) obj).run();
            return;
        }
        androidx.fragment.app.z zVar = (androidx.fragment.app.z) obj;
        ((Animator) obj2).end();
        if (FragmentManager.isLoggingEnabled(2)) {
            zVar.toString();
        }
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f13321;
        Object obj = this.f13323;
        Object obj2 = this.f13322;
        switch (i2) {
            case 0:
                ((AdblockerSourceManagementActivity) obj2).lambda$showParseFilterConfirmationIfRequired$13((Runnable) obj, mi1Var, m30Var);
                return;
            case 1:
                AdvancedSettingsFragment.m1556((AdvancedSettingsFragment) obj2, (Preference) obj, mi1Var, m30Var);
                return;
            case 2:
                ib ibVar = (ib) obj2;
                DownloadInfo downloadInfo = (DownloadInfo) obj;
                if (downloadInfo.isConnectOk() || ibVar.f7157) {
                    ibVar.m6095(true);
                    return;
                } else {
                    if (downloadInfo.isConnecting()) {
                        return;
                    }
                    ibVar.m6089();
                    return;
                }
            case 3:
                int i3 = BadFiltersManagement.f17562;
                new g9((BadFiltersManagement) obj2, mi1Var, (Collection) obj, mi1Var, 1).execute();
                return;
            case 4:
            case 8:
            case 9:
            case 12:
            case 15:
            case 17:
            case 21:
            default:
                ((HideElementFilterSourceActivity) obj2).lambda$deleteRecords$16((Collection) obj, mi1Var, m30Var);
                return;
            case 5:
                ((BrowserActivity) obj2).lambda$showDefaultBrowserCheckoutDialog$2((Intent) obj, mi1Var, m30Var);
                return;
            case 6:
                ((BrowserActivity) obj2).lambda$addBookmarkAllTabs$118((LinkedHashMap) obj, mi1Var, m30Var);
                return;
            case 7:
                ((BrowserActivity) obj2).lambda$openGrabber$133((ArrayList) obj, mi1Var, m30Var);
                return;
            case 10:
                ColorSelection colorSelection = ((ls) obj2).f9113;
                if (d43.m4371(colorSelection, (String) obj, false)) {
                    d43.m4244(colorSelection, colorSelection.getString(R.string.message_link_copied), 1);
                    return;
                } else {
                    d43.m4315(colorSelection, colorSelection.getString(R.string.unable_to_copy_text), 1);
                    return;
                }
            case 11:
                ((DataUsageDialog) obj2).lambda$show$16((mi1) obj, mi1Var, m30Var);
                return;
            case 13:
                ((n9) obj2).mo1159(new Pair(mi1Var, (String) obj));
                return;
            case 14:
                MyAppCompatActivity myAppCompatActivity = (MyAppCompatActivity) obj2;
                ce ceVar = (ce) obj;
                String m4649 = d43.m4649(mi1Var.f9660);
                if (!TextUtils.isEmpty(m4649) && d43.m4277(m4649)) {
                    new c60(myAppCompatActivity, myAppCompatActivity, m4649, ceVar, null).execute();
                    break;
                } else {
                    he0.m5796(mi1Var.f9645, myAppCompatActivity.getString(R.string.please_enter_valid_x, myAppCompatActivity.getString(R.string.script_url)), 5000).show();
                    return;
                }
            case 16:
                ox0 m4567 = d43.m4567((Activity) obj2);
                m4567.f11341 = true;
                m4567.f11344 = 0;
                m4567.f11342 = true;
                m4567.f11340 = 0;
                d43.m4566(d43.f4112).m7609("n_g_o_l_tb");
                d43.m4566(d43.f4112).m7609("n_g_o_l_p");
                d43.m4566(d43.f4112).m7609("n_g_o_l_dp");
                d43.m4566(d43.f4112).m7609("n_g_o_r_tb");
                d43.m4566(d43.f4112).m7609("n_g_o_r_p");
                d43.m4566(d43.f4112).m7609("n_g_o_r_dp");
                ((z4) obj).run();
                return;
            case 18:
                ok okVar = (ok) obj2;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    n01 n01Var = (n01) it.next();
                    if (n01Var.isSelected()) {
                        arrayList.add(n01Var);
                    }
                }
                okVar.mo1159(arrayList);
                break;
            case 19:
                HashMap hashMap = (HashMap) obj;
                Iterator it2 = ((ArrayList) obj2).iterator();
                while (it2.hasNext()) {
                    n01 n01Var2 = (n01) it2.next();
                    n01Var2.setSelected(Boolean.TRUE.equals(hashMap.get(n01Var2)));
                }
                break;
            case 20:
                SearchableAdapter searchableAdapter = (SearchableAdapter) obj;
                Iterator it3 = ((ArrayList) obj2).iterator();
                while (it3.hasNext()) {
                    ((n01) it3.next()).setSelected(false);
                }
                searchableAdapter.notifyDataSetChanged();
                return;
            case 22:
                ((mi1) obj2).dismiss();
                ((xd) obj).run();
                return;
        }
        mi1Var.dismiss();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        EnhancedIntentService.m3179((EnhancedIntentService) this.f13322, (Intent) this.f13323, task);
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$showClosedTabsStack$67;
        boolean lambda$new$0;
        int i2 = this.f13321;
        Object obj = this.f13323;
        Object obj2 = this.f13322;
        if (i2 != 4) {
            lambda$new$0 = ((BrowserHistoryActivity.HistoryAdapter.ViewHolder) obj2).lambda$new$0((List) obj, menuItem);
            return lambda$new$0;
        }
        lambda$showClosedTabsStack$67 = ((BrowserActivity) obj2).lambda$showClosedTabsStack$67((List) obj, menuItem);
        return lambda$showClosedTabsStack$67;
    }

    @Override // i.m01
    /* renamed from: ۦۖ۠ */
    public void mo1158(int i2, int i3, n01 n01Var) {
        m01 m01Var = (m01) this.f13322;
        mi1 mi1Var = (mi1) this.f13323;
        m01Var.mo1158(i2, i3, n01Var);
        mi1Var.dismiss();
    }

    @Override // i.ra0
    /* renamed from: ۦۖۢ */
    public fq mo6678(fq fqVar) {
        ArrayList arrayList = (ArrayList) this.f13322;
        boolean[] zArr = (boolean[]) this.f13323;
        List list = (List) fqVar.f5709;
        ArrayList arrayList2 = new ArrayList(list);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            qa0 qa0Var = (qa0) it.next();
            if (!arrayList2.contains(qa0Var)) {
                if (arrayList2.size() >= 1024) {
                    zArr[0] = false;
                    break;
                }
                arrayList2.add(qa0Var);
            }
        }
        if (arrayList2.size() == list.size()) {
            return null;
        }
        return new fq(fqVar.f5708, arrayList2);
    }

    @Override // i.zk2
    /* renamed from: ۦۖۨ */
    public void mo7545() {
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) this.f13322;
        PinchWebview pinchWebview = (PinchWebview) this.f13323;
        try {
            swipeRefreshLayout.setRefreshing(true);
            pinchWebview.reload();
        } catch (Throwable unused) {
        }
    }

    @Override // i.g62
    /* renamed from: ۦۖ۫ */
    public String mo5488(Object obj) {
        String m4429;
        Activity activity = (Activity) this.f13322;
        DownloadInfo downloadInfo = (DownloadInfo) this.f13323;
        String str = (String) obj;
        try {
        } catch (Throwable th) {
            m4429 = d43.m4429(th.getMessage(), activity.getString(R.string.some_error_occurred_try_again));
        }
        if (!downloadInfo.isFinished()) {
            lx0 lx0Var = new lx0(downloadInfo.getDir(), downloadInfo.getName());
            boolean m7014 = lx0Var.m7014();
            return (!m7014 || lx0Var.m7037(str)) ? idm.internet.download.manager.a.m10874(activity, downloadInfo, str, m7014) : activity.getString(R.string.some_error_occurred_try_again);
        }
        lx0 lx0Var2 = new lx0(downloadInfo.getDir(), downloadInfo.getName());
        ArrayList arrayList = new ArrayList();
        d43.m4422(lx0Var2, arrayList);
        if (lx0Var2.m7037(str)) {
            m4429 = idm.internet.download.manager.a.m10874(activity, downloadInfo, str, true);
            if (m4429 == null || !lx0Var2.m7014()) {
                d43.m4253(arrayList);
                lx0 lx0Var3 = new lx0(downloadInfo.getDir(), str);
                try {
                    ArrayList arrayList2 = new ArrayList();
                    d43.m4422(lx0Var3, arrayList2);
                    if (arrayList2.size() > 0) {
                        bd3.m3775(d43.f4112, arrayList2);
                    }
                } catch (Throwable unused) {
                }
            }
        } else {
            m4429 = activity.getString(R.string.some_error_occurred_try_again);
        }
        arrayList.clear();
        return m4429;
    }

    @Override // i.ii1
    /* renamed from: ۦۖ۬ */
    public void mo5475(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        BrowserDialog.lambda$showWithDismissListener$1((ArrayList) this.f13322, (Activity) this.f13323, mi1Var, view, i2, charSequence);
    }
}
