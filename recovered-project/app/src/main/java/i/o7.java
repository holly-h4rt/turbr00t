package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.BrowserHistoryActivity;
import acr.browser.lightning.activity.HideElementFilterSourceActivity;
import acr.browser.lightning.browser.BrowserPresenter;
import acr.browser.lightning.utils.FileUtils;
import acr.browser.lightning.utils.RemoteFile;
import acr.browser.lightning.view.ESearchView;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.ListView;
import androidx.core.content.ContextCompat;
import androidx.work.impl.WorkDatabase;
import com.dropbox.core.android.AuthActivity;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.EnhancedIntentService;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class o7 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10592;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f10593;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f10594;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f10595;

    public /* synthetic */ o7(Object obj, Object obj2, Object obj3, int i2) {
        this.f10592 = i2;
        this.f10593 = obj;
        this.f10595 = obj2;
        this.f10594 = obj3;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000b. Please report as an issue. */
    @Override // java.lang.Runnable
    public final void run() {
        ei1 title;
        String string;
        String str;
        BackupRestoreActivity backupRestoreActivity;
        ei1 title2;
        String string2;
        ei1 content;
        String str2 = null;
        switch (this.f10592) {
            case 0:
                p7 p7Var = (p7) this.f10593;
                Runnable runnable = (Runnable) this.f10595;
                Runnable runnable2 = (Runnable) this.f10594;
                p7Var.getClass();
                runnable.run();
                p7Var.m8117(runnable2);
                return;
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.f10593;
                f62 f62Var = (f62) this.f10595;
                CountDownLatch countDownLatch = (CountDownLatch) this.f10594;
                try {
                    atomicReference.set(f62Var.run());
                } catch (Throwable unused) {
                }
                countDownLatch.countDown();
                return;
            case 2:
                ib ibVar = (ib) this.f10593;
                View view = (View) this.f10595;
                ArrayList arrayList = (ArrayList) this.f10594;
                try {
                    Downloader downloader = ibVar.f7145;
                    new ce0(downloader, view, arrayList, ContextCompat.getDrawable(downloader, d43.m4716(downloader) ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new mz(ibVar, 8)).m3956();
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 3:
                AuthActivity.m2708((AuthActivity) this.f10593, (Intent) this.f10595, (String) this.f10594);
                return;
            case 4:
                BackupRestoreActivity backupRestoreActivity2 = (BackupRestoreActivity) this.f10593;
                yy yyVar = (yy) this.f10595;
                mi1 mi1Var = (mi1) this.f10594;
                int i2 = BackupRestoreActivity.f18095;
                dd0 dd0Var = new dd0(backupRestoreActivity2, mi1Var);
                try {
                    yyVar.O(dd0Var);
                    yyVar.mo4056(dd0Var);
                    return;
                } catch (CancellationException unused3) {
                    dd0Var.m3503();
                    return;
                } catch (Exception e) {
                    dd0Var.m3504(e.getMessage());
                    return;
                }
            case 5:
                BackupRestoreActivity backupRestoreActivity3 = (BackupRestoreActivity) this.f10593;
                mi1 mi1Var2 = (mi1) this.f10595;
                Exception exc = (Exception) this.f10594;
                int i3 = BackupRestoreActivity.f18095;
                mi1Var2.dismiss();
                if (backupRestoreActivity3.isFinishing()) {
                    return;
                }
                title = new ei1(backupRestoreActivity3).title(R.string.title_error);
                string = backupRestoreActivity3.getString(R.string.restore_failed_with_error, exc.getMessage());
                content = title.content(string);
                content.positiveText(R.string.close).show();
                return;
            case 6:
                te teVar = (te) this.f10593;
                mi1 mi1Var3 = (mi1) this.f10595;
                str = (String) this.f10594;
                mi1Var3.dismiss();
                backupRestoreActivity = teVar.f14035;
                if (backupRestoreActivity.isFinishing()) {
                    return;
                }
                d43.m4315(backupRestoreActivity, str, 1);
                return;
            case 7:
                q7 q7Var = (q7) this.f10593;
                mi1 mi1Var4 = (mi1) this.f10595;
                String str3 = (String) this.f10594;
                mi1Var4.dismiss();
                BackupRestoreActivity backupRestoreActivity4 = (BackupRestoreActivity) q7Var.f12063;
                if (backupRestoreActivity4.isFinishing()) {
                    return;
                }
                int i4 = BackupRestoreActivity.f18095;
                backupRestoreActivity4.m10936();
                title2 = new ei1(backupRestoreActivity4).title(R.string.title_error);
                string2 = backupRestoreActivity4.getString(R.string.backup_failed_with_error, str3);
                content = title2.content(string2);
                content.positiveText(R.string.close).show();
                return;
            case 8:
                q7 q7Var2 = (q7) this.f10593;
                mi1 mi1Var5 = (mi1) this.f10595;
                cr crVar = (cr) this.f10594;
                mi1Var5.dismiss();
                BackupRestoreActivity backupRestoreActivity5 = (BackupRestoreActivity) q7Var2.f12063;
                if (backupRestoreActivity5.isFinishing()) {
                    return;
                }
                d43.m4244(backupRestoreActivity5, backupRestoreActivity5.getString(R.string.backup_successful), 1);
                int i5 = BackupRestoreActivity.f18095;
                backupRestoreActivity5.m10936();
                backupRestoreActivity5.f18142.remove(Integer.valueOf(crVar.mo4054()));
                return;
            case 9:
                ue ueVar = (ue) this.f10593;
                mi1 mi1Var6 = (mi1) this.f10595;
                String str4 = (String) this.f10594;
                mi1Var6.dismiss();
                BackupRestoreActivity backupRestoreActivity6 = ueVar.f14626;
                if (backupRestoreActivity6.isFinishing()) {
                    return;
                }
                title = new ei1(backupRestoreActivity6).title(R.string.title_error);
                string = backupRestoreActivity6.getString(R.string.restore_failed_with_error, str4);
                content = title.content(string);
                content.positiveText(R.string.close).show();
                return;
            case 10:
                we weVar = (we) this.f10593;
                mi1 mi1Var7 = (mi1) this.f10595;
                mi1 mi1Var8 = (mi1) this.f10594;
                backupRestoreActivity = weVar.f15734;
                if (mi1Var7 != null) {
                    mi1Var7.dismiss();
                }
                if (mi1Var8 != null) {
                    mi1Var8.dismiss();
                }
                if (backupRestoreActivity.isFinishing()) {
                    return;
                }
                str = backupRestoreActivity.getString(R.string.restore_cancelled_partial);
                d43.m4315(backupRestoreActivity, str, 1);
                return;
            case 11:
                dd0 dd0Var2 = (dd0) this.f10593;
                mi1 mi1Var9 = (mi1) this.f10595;
                String str5 = (String) this.f10594;
                mi1Var9.dismiss();
                BackupRestoreActivity backupRestoreActivity7 = (BackupRestoreActivity) dd0Var2.f4363;
                if (backupRestoreActivity7.isFinishing()) {
                    return;
                }
                title2 = new ei1(backupRestoreActivity7).title(R.string.title_error);
                string2 = backupRestoreActivity7.getString(R.string.connection_failed_with_error, str5);
                content = title2.content(string2);
                content.positiveText(R.string.close).show();
                return;
            case 12:
                dd0 dd0Var3 = (dd0) this.f10593;
                mi1 mi1Var10 = (mi1) this.f10595;
                ki2 ki2Var = (ki2) this.f10594;
                mi1Var10.dismiss();
                BackupRestoreActivity backupRestoreActivity8 = (BackupRestoreActivity) dd0Var3.f4363;
                if (backupRestoreActivity8.isFinishing()) {
                    return;
                }
                StringBuilder sb = new StringBuilder(backupRestoreActivity8.getString(R.string.connection_successful));
                if (ki2Var.f8441 || ki2Var.f8443 >= 0 || ki2Var.f8442 >= 0) {
                    sb.append("\n");
                    int i6 = BackupRestoreActivity.f18095;
                    sb.append((CharSequence) backupRestoreActivity8.m10946(ki2Var, false));
                }
                content = new ei1(backupRestoreActivity8).title(R.string.test_connection).content(sb);
                content.positiveText(R.string.close).show();
                return;
            case 13:
                ((BrowserActivity) this.f10593).lambda$triggerCapturedDownload$187((LightningView) this.f10595, (RemoteFile) this.f10594);
                return;
            case 14:
                ((BrowserActivity) this.f10593).lambda$addItemToHistory$173((String) this.f10595, (String) this.f10594);
                return;
            case 15:
                ((BrowserHistoryActivity) this.f10593).lambda$toggleMultiSelect$15((ESearchView) this.f10595, (MenuItem) this.f10594);
                return;
            case 16:
                ((BrowserPresenter) this.f10593).lambda$onNewIntent$2((Intent) this.f10595, (Context) this.f10594);
                return;
            case 17:
                WorkDatabase workDatabase = (WorkDatabase) this.f10593;
                String str6 = (String) this.f10595;
                zc3 zc3Var = (zc3) this.f10594;
                nd3 mo2603 = workDatabase.mo2603();
                mo2603.getClass();
                str6.getClass();
                Iterator it = ((List) lt2.m6906(mo2603.f10214, true, false, new y20(str6, 12))).iterator();
                while (it.hasNext()) {
                    uv2.m9562(zc3Var, (String) it.next());
                }
                return;
            case 18:
                ls lsVar = (ls) this.f10593;
                View view2 = (View) this.f10595;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f10594;
                try {
                    view2.setDrawingCacheEnabled(true);
                    lsVar.f9109 = Bitmap.createBitmap(view2.getDrawingCache());
                    view2.setDrawingCacheEnabled(false);
                } catch (Throwable unused4) {
                }
                atomicBoolean.set(true);
                return;
            case 19:
                androidx.fragment.app.f fVar = (androidx.fragment.app.f) this.f10593;
                View view3 = (View) this.f10595;
                androidx.fragment.app.d dVar = (androidx.fragment.app.d) this.f10594;
                fVar.f1157.endViewTransition(view3);
                dVar.m2297();
                return;
            case 20:
                ((o60) this.f10593).m7627((Activity) this.f10595, (View) this.f10594);
                return;
            case 21:
                Downloader downloader2 = (Downloader) this.f10593;
                Uri uri = (Uri) this.f10595;
                Intent intent = (Intent) this.f10594;
                int i7 = Downloader.f17708;
                try {
                    str2 = lx0.m6951(downloader2.getApplicationContext(), uri);
                } catch (Throwable unused5) {
                }
                downloader2.runOnUiThread(new xd(downloader2, uri, str2, intent, 11));
                return;
            case 22:
                yr0 yr0Var = (yr0) this.f10593;
                qe3 qe3Var = (qe3) this.f10595;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f10594;
                try {
                    on0 m3616 = b23.m3616(yr0Var.f16945);
                    if (m3616 == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    nn0 nn0Var = (nn0) ((ze0) m3616.f15735);
                    synchronized (nn0Var.f10315) {
                        try {
                            nn0Var.f10311 = threadPoolExecutor;
                        } finally {
                        }
                    }
                    ((ze0) m3616.f15735).mo7554(new cf0(qe3Var, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    qe3Var.mo3960(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 23:
                EnhancedIntentService.m3180((EnhancedIntentService) this.f10593, (Intent) this.f10595, (TaskCompletionSource) this.f10594);
                return;
            case 24:
                xg0.m9919((xg0) this.f10593, this.f10595, (Throwable) this.f10594);
                return;
            case 25:
                FileUtils.m1721((Application) this.f10593, (String) this.f10595, (Bundle) this.f10594);
                return;
            case 26:
                HideElementFilterSourceActivity.lambda$onCreateOptionsMenu$11((ESearchView) this.f10593, (MenuItem) this.f10595, (String) this.f10594);
                return;
            case 27:
                IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) this.f10593;
                AtomicInteger atomicInteger = (AtomicInteger) this.f10595;
                ListView listView = (ListView) this.f10594;
                String str7 = IDMSettingsActivity.f17843;
                if (atomicInteger.get() < 0 || atomicInteger.get() >= iDMSettingsActivity.f17852.size()) {
                    return;
                }
                listView.setItemChecked(atomicInteger.get(), true);
                return;
            case 28:
                n9 n9Var = (n9) this.f10593;
                WebView webView = (WebView) this.f10595;
                String str8 = (String) this.f10594;
                if (n9Var != null) {
                    try {
                        if (!webView.getSettings().getJavaScriptEnabled()) {
                            throw new Exception(webView.getContext().getString(R.string.java));
                        }
                    } catch (Exception e2) {
                        if (n9Var != null) {
                            n9Var.mo1159(e2);
                            return;
                        }
                        return;
                    }
                }
                webView.evaluateJavascript(str8, null);
                return;
            default:
                WebView webView2 = (WebView) this.f10593;
                String str9 = (String) this.f10595;
                ValueCallback<String> valueCallback = (ValueCallback) this.f10594;
                try {
                    webView2.evaluateJavascript(str9, valueCallback);
                    return;
                } catch (Exception unused6) {
                    valueCallback.onReceiveValue(null);
                    return;
                }
        }
    }
}
