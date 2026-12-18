package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.activity.HideElementFilterSourceActivity;
import acr.browser.lightning.adapters.AppListAdapter;
import acr.browser.lightning.fragment.AccessibilitySettingsFragment;
import acr.browser.lightning.fragment.BookmarkSettingsFragment;
import acr.browser.lightning.utils.PageTranslator;
import acr.browser.lightning.utils.RemoteFile;
import acr.browser.lightning.view.JSInterface;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.LightningWebClient;
import acr.browser.lightning.view.OnRecyclerViewItemClickListener;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.SystemClock;
import android.preference.Preference;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import carbon.widget.CheckBox;
import carbon.widget.RadioButton;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebArchive;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.aspsine.multithreaddownload.core.ToolbarMenuInfo;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.dropbox.core.v2.DbxClientV2;
import com.dropbox.core.v2.files.DeleteArg;
import com.dropbox.core.v2.files.DeleteBatchJobStatus;
import com.dropbox.core.v2.files.DeleteBatchLaunch;
import com.dropbox.core.v2.files.DeleteBatchResultEntry;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloaderForSkipEditor;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.backup.BackupImporter$ImportResult;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class m1 implements ge0, li1, PopupMenu.OnMenuItemClickListener, ff, uf, OnRecyclerViewItemClickListener, SynchronizationGuard.CriticalSection, ed0, wr0, y2, f62, PageTranslator.TranslationStatusCallback {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9318;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f9319;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f9320;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f9321;

    public /* synthetic */ m1(yr0 yr0Var, List list, aj0 aj0Var) {
        this.f9318 = 21;
        this.f9319 = yr0Var;
        this.f9320 = list;
        this.f9321 = aj0Var;
    }

    public /* synthetic */ m1(Object obj, Object obj2, Object obj3, int i2) {
        this.f9318 = i2;
        this.f9319 = obj;
        this.f9321 = obj2;
        this.f9320 = obj3;
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        long j;
        qm m10207;
        long time;
        int i2 = this.f9318;
        Object obj = this.f9321;
        Object obj2 = this.f9320;
        Object obj3 = this.f9319;
        if (i2 == 11) {
            return DefaultScheduler.m2777((DefaultScheduler) obj3, (TransportContext) obj, (EventInternal) obj2);
        }
        qm qmVar = null;
        r4 = null;
        mj0 mj0Var = null;
        qm qmVar2 = null;
        if (i2 == 19) {
            fd0 fd0Var = (fd0) obj3;
            ArrayList arrayList = (ArrayList) obj;
            aj0 aj0Var = (aj0) obj2;
            DbxClientV2 m5357 = fd0Var.m5357();
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                aj0Var.m3507();
                int i5 = i3 + 999;
                int min = Math.min(i5, arrayList.size());
                ArrayList arrayList2 = new ArrayList();
                while (i3 < min) {
                    arrayList2.add(new DeleteArg((String) arrayList.get(i3)));
                    i3++;
                }
                aj0Var.m3507();
                DeleteBatchLaunch deleteBatch = m5357.files().deleteBatch(arrayList2);
                aj0Var.m3507();
                if (deleteBatch == null) {
                    throw new Exception(fd0Var.m5356(R.string.backup_batch_delete_initiate_failed, new Object[0]));
                }
                int i6 = 0;
                while (deleteBatch.isAsyncJobId()) {
                    int i7 = i6 + 1;
                    if (i6 < 600) {
                        aj0Var.m3507();
                        j = 500;
                        DeleteBatchJobStatus deleteBatchCheck = m5357.files().deleteBatchCheck(deleteBatch.getAsyncJobIdValue());
                        aj0Var.m3507();
                        if (deleteBatchCheck == null) {
                            throw new Exception(fd0Var.m5356(R.string.backup_invalid_delete_status_response, new Object[0]));
                        }
                        if (deleteBatchCheck.isFailed()) {
                            throw new Exception(fd0Var.m5356(R.string.backup_batch_delete_failed_x, deleteBatchCheck.getFailedValue()));
                        }
                        if (deleteBatchCheck.isComplete()) {
                            Iterator<DeleteBatchResultEntry> it = deleteBatchCheck.getCompleteValue().getEntries().iterator();
                            while (it.hasNext()) {
                                if (it.next().isFailure()) {
                                    i4++;
                                }
                            }
                        } else {
                            SystemClock.sleep(500L);
                            i6 = i7;
                        }
                    } else {
                        j = 500;
                    }
                    i6 = i7;
                }
                j = 500;
                if (i6 >= 600) {
                    throw new Exception(fd0Var.m5356(R.string.backup_batch_delete_timed_out_retry, new Object[0]));
                }
                if (min < arrayList.size()) {
                    aj0Var.m3507();
                    SystemClock.sleep(j);
                }
                i3 = i5;
            }
            if (i4 <= 0) {
                return null;
            }
            throw new Exception(fd0Var.m5356(R.string.backup_some_files_not_deleted_retry, new Object[0]));
        }
        yr0 yr0Var = (yr0) obj3;
        if (i2 != 20) {
            List<String> list = (List) obj2;
            aj0 aj0Var2 = (aj0) obj;
            try {
                String str = "batch_delete_" + System.currentTimeMillis();
                StringBuilder sb = new StringBuilder();
                for (String str2 : list) {
                    aj0Var2.m3507();
                    sb.append("--");
                    sb.append(str);
                    sb.append("\r\n");
                    sb.append("Content-Type: application/http\r\n");
                    sb.append("Content-ID: <");
                    sb.append(str2);
                    sb.append(">\r\n");
                    sb.append("\r\n");
                    sb.append("DELETE /drive/v3/files/");
                    sb.append(str2);
                    sb.append(" HTTP/1.1\r\n");
                    sb.append("\r\n");
                }
                sb.append("--");
                sb.append(str);
                sb.append("--\r\n");
                m10207 = yr0Var.m10207("https://www.googleapis.com/batch/drive/v3", aj0Var2);
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) m10207.f12394;
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty(HttpConnection.CONTENT_TYPE, "multipart/mixed; boundary=" + str);
                    m10207.m8648(sb.toString().getBytes("UTF-8"));
                    int m8654 = m10207.m8654();
                    yr0.m10204(m8654, m10207);
                    if (m8654 < 200 || m8654 >= 300) {
                        throw new IOException(yr0Var.m10209(R.string.backup_batch_delete_failed_x, m8654 + " " + m10207.m8649()));
                    }
                    String m8649 = m10207.m8649();
                    if (!TextUtils.isEmpty(m8649) && (m8649.contains("HTTP/1.1 4") || m8649.contains("HTTP/1.1 5"))) {
                        throw new IOException(yr0Var.m10209(R.string.backup_some_files_not_deleted_retry, new Object[0]));
                    }
                } catch (Throwable th) {
                    th = th;
                    qmVar2 = m10207;
                    if (qmVar2 != null) {
                        qmVar2.m8651();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            aj0 aj0Var3 = (aj0) obj2;
            String str3 = ((String[]) obj)[0];
            try {
                StringBuilder sb2 = new StringBuilder("https://www.googleapis.com/drive/v3/files?q='appDataFolder'+in+parents+and+trashed=false&spaces=appDataFolder&fields=nextPageToken,files(id,name,size,modifiedTime,mimeType)&orderBy=modifiedTime+desc&pageSize=999");
                if (!TextUtils.isEmpty(str3)) {
                    sb2.append("&pageToken=");
                    sb2.append(str3);
                }
                m10207 = yr0Var.m10207(sb2.toString(), aj0Var3);
                try {
                    ((HttpURLConnection) m10207.f12394).setRequestMethod("GET");
                    int m86542 = m10207.m8654();
                    yr0.m10204(m86542, m10207);
                    if (m86542 < 200 || m86542 >= 300) {
                        throw new IOException(yr0Var.m10209(R.string.backup_list_failed_x, m86542 + " " + m10207.m8649()));
                    }
                    JSONObject jSONObject = new JSONObject(m10207.m8649());
                    ArrayList arrayList3 = new ArrayList();
                    JSONArray optJSONArray = jSONObject.optJSONArray("files");
                    if (optJSONArray != null) {
                        for (int i8 = 0; i8 < optJSONArray.length(); i8++) {
                            aj0Var3.m3507();
                            JSONObject jSONObject2 = optJSONArray.getJSONObject(i8);
                            String optString = jSONObject2.optString("modifiedTime", "");
                            if (!TextUtils.isEmpty(optString)) {
                                try {
                                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
                                    simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
                                    time = simpleDateFormat.parse(optString).getTime();
                                } catch (Exception unused) {
                                }
                                arrayList3.add(new mc(jSONObject2.optString("name", ""), jSONObject2.optString("id", ""), jSONObject2.optLong("size", 0L), "application/vnd.1dm.backup", time));
                            }
                            time = 0;
                            arrayList3.add(new mc(jSONObject2.optString("name", ""), jSONObject2.optString("id", ""), jSONObject2.optLong("size", 0L), "application/vnd.1dm.backup", time));
                        }
                    }
                    mj0Var = new mj0(arrayList3, jSONObject.optString("nextPageToken", null));
                } catch (Throwable th3) {
                    th = th3;
                    qmVar = m10207;
                    if (qmVar != null) {
                        qmVar.m8651();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        m10207.m8651();
        return mj0Var;
    }

    @Override // i.y2
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        boolean lambda$startVoiceSearch$32;
        lambda$startVoiceSearch$32 = ((JSInterface) this.f9319).lambda$startVoiceSearch$32((vw0) this.f9321, (LightningView) this.f9320, i2, i3, intent);
        return lambda$startVoiceSearch$32;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f9318;
        Object obj = this.f9320;
        Object obj2 = this.f9321;
        Object obj3 = this.f9319;
        int i3 = 1;
        r3 = true;
        boolean m4749 = true;
        if (i2 == 1) {
            AccessibilitySettingsFragment.m1552((AccessibilitySettingsFragment) obj3, (AtomicInteger) obj2, (Preference) obj, mi1Var, m30Var);
            return;
        }
        HashSet hashSet = null;
        if (i2 == 3) {
            BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) obj3;
            BackupImporter$ImportResult backupImporter$ImportResult = (BackupImporter$ImportResult) obj2;
            Runnable runnable = (Runnable) obj;
            int i4 = BackupRestoreActivity.f18095;
            backupRestoreActivity.f18145 = null;
            if (runnable != null) {
                runnable.run();
            }
            Intent intent = new Intent();
            intent.putExtra("com.turbr00t.idm.backup.EXTRA_IMPORT_RESULT", backupImporter$ImportResult);
            backupRestoreActivity.setResult(-1, intent);
            backupRestoreActivity.finish();
            return;
        }
        if (i2 == 7) {
            ((BookmarkSettingsFragment) obj3).lambda$onPreferenceClick$0((RadioButton) obj2, (CheckBox) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 9) {
            ((BrowserActivity) obj3).lambda$showDownloadDialogList$52((AtomicReference) obj2, (LightningView) obj, mi1Var, m30Var);
            return;
        }
        switch (i2) {
            case 12:
                ok okVar = (ok) obj3;
                mi1 mi1Var2 = (mi1) obj2;
                Activity activity = (Activity) obj;
                String m4649 = d43.m4649(mi1Var.f9660);
                if (TextUtils.isEmpty(m4649)) {
                    mi1Var.f9660.setError(activity.getString(R.string.enter_x, activity.getString(R.string.title_user_agent).toLowerCase(activity.getResources().getConfiguration().locale)));
                    return;
                }
                okVar.mo1159(m4649);
                mi1Var.dismiss();
                mi1Var2.dismiss();
                return;
            case 13:
                c01 c01Var = (c01) obj3;
                Activity activity2 = (Activity) obj2;
                DownloadInfo downloadInfo = (DownloadInfo) obj;
                if (c01Var instanceof DownloaderForSkipEditor) {
                    idm.internet.download.manager.a.m10855(activity2.getApplicationContext(), downloadInfo, true);
                    idm.internet.download.manager.a.m10848(mi1Var, c01Var);
                    return;
                }
                break;
            case 14:
                MaterialEditText materialEditText = (MaterialEditText) obj3;
                DownloadInfo downloadInfo2 = (DownloadInfo) obj2;
                Runnable runnable2 = (Runnable) obj;
                ArrayList arrayList = new ArrayList();
                if (!d43.m4747(materialEditText.getText())) {
                    for (String str : materialEditText.getText().toString().split("(\r?\n|\t|\\s+)")) {
                        String trim = str.trim();
                        if (!d43.m4749(trim) && !arrayList.contains(trim)) {
                            arrayList.add(trim);
                        }
                    }
                }
                if (arrayList.size() == 0) {
                    arrayList.add("REMOVE");
                }
                downloadInfo2.getTorrent().setNewTrackers((String[]) arrayList.toArray(new String[0]));
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 15:
                Activity activity3 = (Activity) obj3;
                ox0 m4567 = d43.m4567(activity3);
                String m4429 = d43.m4429(m4567.f10937, m4567.f11104);
                ok okVar2 = new ok(activity3, (StringBuilder) obj2, (WebView) obj, 2);
                StringBuilder sb = new StringBuilder(d43.m4429(m4429));
                if (!"0".equals(m4429)) {
                    if (!HomeTabInfo.ALL_FRAG_POS.equals(m4429)) {
                        if (HomeTabInfo.DOWNLOADING_FRAG_POS.equals(m4429)) {
                            i3 = 2;
                        } else if (!TextUtils.isEmpty(m4429)) {
                            i3 = 3;
                        }
                    }
                    new ei1(activity3).autoDismiss(false).title(activity3.getString(R.string.title_user_agent)).items(activity3.getString(R.string.agent_default), activity3.getString(R.string.agent_desktop), activity3.getString(R.string.agent_mobile), activity3.getString(R.string.agent_custom)).alwaysCallSingleChoiceCallback().itemsCallbackSingleChoice(i3, new t30(i3, activity3, sb, okVar2)).show();
                    return;
                }
                i3 = 0;
                new ei1(activity3).autoDismiss(false).title(activity3.getString(R.string.title_user_agent)).items(activity3.getString(R.string.agent_default), activity3.getString(R.string.agent_desktop), activity3.getString(R.string.agent_mobile), activity3.getString(R.string.agent_custom)).alwaysCallSingleChoiceCallback().itemsCallbackSingleChoice(i3, new t30(i3, activity3, sb, okVar2)).show();
                return;
            case 16:
                AppListAdapter appListAdapter = (AppListAdapter) obj3;
                Activity activity4 = (Activity) obj2;
                n9 n9Var = (n9) obj;
                if (TextUtils.isEmpty(appListAdapter.getSelectedPackageName())) {
                    he0.m5796(mi1Var.f9645, activity4.getString(R.string.select_an_option), 5000).show();
                    return;
                } else {
                    n9Var.mo1159(appListAdapter.getSelectedPackageAndClassName());
                    break;
                }
            case 17:
                idm.internet.download.manager.a.m10855(((ub0) ((tb0) obj3).f13947).f14548.getApplicationContext(), (DownloadInfo) obj2, true);
                ((mi1) obj).dismiss();
                return;
            case 18:
                tb0 tb0Var = (tb0) obj3;
                new h80(tb0Var, ((bc0) tb0Var.f13947).f3147, (DownloadInfo) obj2, (mi1) obj, 2).execute();
                return;
            default:
                switch (i2) {
                    case 22:
                        ((GrabberActivity) obj3).lambda$setupHeaderView$15((EditText) obj2, (CheckBox) obj, mi1Var, m30Var);
                        return;
                    case 23:
                        ((HideElementFilterSourceActivity) obj3).lambda$showBulkHideElementFilterReviewDialog$5((mi1) obj2, (List) obj, mi1Var, m30Var);
                        return;
                    case 24:
                        AtomicInteger atomicInteger = (AtomicInteger) obj3;
                        StringBuilder sb2 = (StringBuilder) obj2;
                        nx0 nx0Var = (nx0) obj;
                        int i5 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
                        MaterialEditText materialEditText2 = mi1Var.f9660;
                        if (materialEditText2 != null) {
                            Editable text = materialEditText2.getText();
                            HashMap hashMap = d43.O;
                            if (text != null) {
                                try {
                                    m4749 = d43.m4749(text.toString().trim());
                                } catch (Exception unused) {
                                }
                            }
                            if (m4749) {
                                return;
                            }
                            atomicInteger.set(3);
                            sb2.setLength(0);
                            sb2.append(mi1Var.f9660.getText().toString().trim());
                            nx0Var.m7590("idm_pref_user_agent", sb2.toString());
                            return;
                        }
                        return;
                    default:
                        IDMSettingsActivity.GeneralPreferenceFragment generalPreferenceFragment = (IDMSettingsActivity.GeneralPreferenceFragment) obj3;
                        Preference preference = (Preference) obj2;
                        CharSequence[] charSequenceArr = (CharSequence[]) obj;
                        int i6 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
                        Integer[] m7287 = mi1Var.m7287();
                        ox0 m45672 = d43.m4567(generalPreferenceFragment.getActivity());
                        if (m7287 != null) {
                            m45672.getClass();
                            hashSet = new HashSet(Arrays.asList(m7287));
                        }
                        m45672.f11298 = hashSet;
                        nx0 m4566 = d43.m4566(d43.f4112);
                        HashSet hashSet2 = m45672.f11298;
                        m4566.m7590("seactioncond", hashSet2 == null ? "" : TextUtils.join(",", hashSet2));
                        IDMSettingsActivity.GeneralPreferenceFragment.m10730(preference, charSequenceArr, d43.m4567(generalPreferenceFragment.getActivity()).f11298);
                        return;
                }
        }
        mi1Var.dismiss();
    }

    @Override // acr.browser.lightning.view.OnRecyclerViewItemClickListener
    public void onItemClick(int i2, Object obj) {
        ((BrowserActivity) this.f9319).lambda$showDownloadDialogList$58((LightningView) this.f9321, (mi1) this.f9320, i2, (RemoteFile) obj);
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean lambda$setOnClickCopyOptionListener$31;
        boolean lambda$handleShortcutActionLongClick$71;
        String string;
        String string2;
        int i2 = this.f9318;
        Object obj = this.f9320;
        Object obj2 = this.f9321;
        Object obj3 = this.f9319;
        if (i2 == 2) {
            lambda$setOnClickCopyOptionListener$31 = ((AdblockerSourceManagementActivity) obj3).lambda$setOnClickCopyOptionListener$31((TextView) obj2, (String) obj, menuItem);
            return lambda$setOnClickCopyOptionListener$31;
        }
        if (i2 == 8) {
            lambda$handleShortcutActionLongClick$71 = ((BrowserActivity) obj3).lambda$handleShortcutActionLongClick$71((View) obj2, (MenuStripInfo) obj, menuItem);
            return lambda$handleShortcutActionLongClick$71;
        }
        Context context = (Context) obj3;
        StringPair stringPair = (StringPair) obj2;
        String str = (String) obj;
        if (menuItem.getItemId() == 1) {
            if (d43.m4371(context, stringPair.getKey(), false)) {
                string2 = context.getString(R.string.x_copied_to_clipboard, str);
                d43.m4244(context, string2, 1);
                return true;
            }
            string = context.getString(R.string.unable_to_copy_x, str);
            d43.m4315(context, string, 1);
            return true;
        }
        if (menuItem.getItemId() != 2) {
            return true;
        }
        if (d43.m4339(d43.m4667(context, null), stringPair.getKey(), stringPair.getVal())) {
            string2 = context.getString(R.string.hash_matched);
            d43.m4244(context, string2, 1);
            return true;
        }
        string = context.getString(R.string.hash_didnt_matched);
        d43.m4315(context, string, 1);
        return true;
    }

    @Override // acr.browser.lightning.utils.PageTranslator.TranslationStatusCallback
    public void onStatus(boolean z, String str) {
        ((LightningWebClient) this.f9319).lambda$applyTranslationSettings$5((WebView) this.f9321, (ox0) this.f9320, z, str);
    }

    @Override // i.f62
    public Object run() {
        Boolean lambda$shouldOverrideLoading$22;
        lambda$shouldOverrideLoading$22 = ((LightningWebClient) this.f9319).lambda$shouldOverrideLoading$22((WebView) this.f9321, (String) this.f9320);
        return lambda$shouldOverrideLoading$22;
    }

    @Override // i.ge0
    /* renamed from: run, reason: collision with other method in class */
    public void mo7149run() {
        AccessibilitySettingsFragment.m1543((AccessibilitySettingsFragment) this.f9319, (ToolbarMenuInfo) this.f9321, (List) this.f9320);
    }

    @Override // i.ff
    /* renamed from: ۦۖ۠ */
    public void mo5373(String str, Integer[] numArr) {
        BackupRestoreActivity backupRestoreActivity = (BackupRestoreActivity) this.f9319;
        lx0 lx0Var = (lx0) this.f9321;
        Runnable runnable = (Runnable) this.f9320;
        int i2 = BackupRestoreActivity.f18095;
        if (numArr.length == 0) {
            d43.m4315(backupRestoreActivity, backupRestoreActivity.getString(R.string.no_option_selected), 1);
        } else {
            backupRestoreActivity.m10937(lx0Var, Arrays.asList(numArr), str, false, new ei1(backupRestoreActivity).title(R.string.restore_in_progress).content(R.string.backup_restoring).progress(false, 100).positiveText(R.string.action_cancel).cancelable(false).show(), null, runnable);
        }
    }

    @Override // i.uf
    /* renamed from: ۦۖۨ */
    public void mo3793(Parcel parcel) {
        int i2 = this.f9318;
        Object obj = this.f9320;
        Object obj2 = this.f9321;
        Object obj3 = this.f9319;
        if (i2 == 5) {
            parcel.writeString((String) obj3);
            parcel.writeString(((lx0) obj2).f9191.getAbsolutePath());
            parcel.writeString(((lx0) obj).f9191.getAbsolutePath());
            return;
        }
        WebArchive webArchive = (WebArchive) obj3;
        parcel.writeString(webArchive.getUuid());
        parcel.writeLong(webArchive.getSaved());
        parcel.writeString(webArchive.getUrl());
        parcel.writeString(webArchive.getTitle());
        parcel.writeString(webArchive.getPath());
        parcel.writeString(webArchive.getIcon_path());
        parcel.writeString((String) obj2);
        parcel.writeString((String) obj);
    }
}
