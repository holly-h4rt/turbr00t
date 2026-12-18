package i;

import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.async.ImageDownloadTask;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.JSInterface;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.LightningWebClient;
import android.app.Activity;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.preference.Preference;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.core.BannerInfo;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.messaging.ImageDownload;
import com.turbr00t.idm.R;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.HostsWhitelistManagement;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.ProgressView;
import idm.internet.download.manager.userscript.UserScript;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ja0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7651;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f7652;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f7653;

    public /* synthetic */ ja0(int i2, Object obj, Object obj2) {
        this.f7651 = i2;
        this.f7652 = obj;
        this.f7653 = obj2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0005. Please report as an issue. */
    @Override // java.lang.Runnable
    public final void run() {
        kr0 kr0Var;
        dc1 dc1Var;
        vb1 vb1Var;
        try {
        } catch (Exception unused) {
            return;
        }
        switch (this.f7651) {
            case 0:
                ma0 ma0Var = (ma0) this.f7652;
                String str = (String) this.f7653;
                Semaphore semaphore = ma0Var.f9508;
                try {
                    int andSet = ma0Var.f9502.getAndSet(0);
                    if (andSet != 0) {
                        String str2 = "dropped_events=" + andSet + "\n";
                        synchronized (ma0.f9498) {
                            try {
                                ma0Var.m7204(str2);
                            } finally {
                            }
                        }
                    }
                    synchronized (ma0.f9498) {
                        ma0Var.m7204(str);
                    }
                } catch (Throwable unused2) {
                }
                semaphore.release();
                return;
            case 1:
                EWebView.lambda$hideSelectedElement$0((boolean[]) this.f7652, (ActionMode) this.f7653);
                return;
            case 2:
                ((EWebView) this.f7652).lambda$consumeStartPagePastedImageUriForFileChooser$3((Uri) this.f7653);
                return;
            case 3:
                AtomicLong atomicLong = (AtomicLong) this.f7652;
                Intent intent = (Intent) this.f7653;
                int i2 = FolderPicker.f17791;
                atomicLong.set(new lx0(intent.getStringExtra("result")).m7021(false));
                return;
            case 4:
                kr0.m6579((kr0) this.f7652, (CharSequence) this.f7653);
                return;
            case 5:
                ((GrabberActivity) this.f7652).lambda$processUrls$31((pu) this.f7653);
                return;
            case 6:
                ((qn) this.f7652).m8676((ts0) this.f7653);
                return;
            case 7:
                st0 st0Var = (st0) this.f7652;
                st0Var.getDialog().m7284(((ArrayList) this.f7653).size());
                st0Var.getDialog().m7279(0);
                return;
            case 8:
                kr0Var = (st0) this.f7652;
                kr0Var.getDialog().m7279(((AtomicInteger) this.f7653).get());
                return;
            case 9:
                mu0 mu0Var = (mu0) this.f7652;
                HostSource hostSource = (HostSource) this.f7653;
                HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) mu0Var.f9836.f4830;
                mz.m7342(hostsWhitelistManagement.getApplicationContext()).m7453(hostSource);
                hostsWhitelistManagement.f17838.set(true);
                return;
            case 10:
                IDMSettingsActivity.AutomationPreferenceFragment automationPreferenceFragment = (IDMSettingsActivity.AutomationPreferenceFragment) this.f7652;
                Preference preference = (Preference) this.f7653;
                int i3 = IDMSettingsActivity.AutomationPreferenceFragment.f17857;
                preference.setSummary(IDMSettingsActivity.AutomationPreferenceFragment.m10729(automationPreferenceFragment.getActivity()));
                return;
            case 11:
                BrowserApp.getBus((Context) this.f7652).m7683(this.f7653);
                return;
            case 12:
                Activity activity = (Activity) this.f7652;
                activity.startActivity((Intent) this.f7653);
                activity.overridePendingTransition(0, 0);
                return;
            case 13:
                Object obj = this.f7652;
                n9 n9Var = (n9) this.f7653;
                if (rz0.f13226) {
                    rz0.O.remove(obj);
                    n9Var.mo1159(Boolean.TRUE);
                    return;
                }
                rz0.O.put(obj, n9Var);
                if (rz0.f13227) {
                    return;
                }
                rz0.f13227 = true;
                try {
                    p7.m8078().m8116(new e5(10), new e5(11));
                    return;
                } catch (Exception unused3) {
                    rz0.m8961();
                    return;
                }
            case 14:
                ImageDownload.m3213((ImageDownload) this.f7652, (TaskCompletionSource) this.f7653);
                return;
            case 15:
                ImageDownloadTask.m1183((ImageDownloadTask) this.f7652, (Bitmap) this.f7653);
                return;
            case 16:
                ((JSInterface) this.f7652).lambda$handleBannerClick$17((BannerInfo) this.f7653);
                return;
            case 17:
                JSInterface.lambda$onHideElementPickerState$4((LightningView) this.f7652, (String) this.f7653);
                return;
            case 18:
                ((JSInterface) this.f7652).lambda$grabFiles$14((Intent) this.f7653);
                return;
            case 19:
                JobInfoSchedulerService.m2779((JobInfoSchedulerService) this.f7652, (JobParameters) this.f7653);
                return;
            case 20:
                ((LightningWebClient) this.f7652).lambda$isMailOrIntent$28((Uri) this.f7653);
                return;
            case 21:
                ((LightningWebClient) this.f7652).lambda$shouldOverrideLoading$19((UserScript) this.f7653);
                return;
            case 22:
                ((LightningWebClient) this.f7652).lambda$isMailOrIntent$24((Intent) this.f7653);
                return;
            case 23:
                ((LightningWebClient) this.f7652).lambda$isMailOrIntent$27((String) this.f7653);
                return;
            case 24:
                dc1Var = (dc1) this.f7652;
                vb1Var = (vb1) this.f7653;
                dc1Var.f4347.f4993.f16182.m5347(vb1Var);
                return;
            case 25:
                cc1 cc1Var = (cc1) this.f7652;
                vb1Var = (vb1) this.f7653;
                dc1Var = (dc1) cc1Var.f3656;
                dc1Var.f4347.f4993.f16182.m5347(vb1Var);
                return;
            case 26:
                MainActivity mainActivity = (MainActivity) this.f7652;
                ox0 ox0Var = (ox0) this.f7653;
                int i4 = MainActivity.f17890;
                View inflate = mainActivity.getLayoutInflater().inflate(R.layout.dialog_browser_shortcut, (ViewGroup) null);
                CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.dont_show);
                int i5 = 2;
                ((TextView) inflate.findViewById(R.id.note)).setText(mainActivity.getBoldString(R.string.note_create_browser_shortcut_anytime, mainActivity.getString(R.string.accessibility_settings), mainActivity.getString(R.string.app_name_browser)));
                ei1 customView = new ei1(mainActivity).title(R.string.app_name_browser).icon(ContextCompat.getDrawable(mainActivity, mainActivity.isDarkTheme() ? R.drawable.ic_action_browser_dark : R.drawable.ic_action_browser_light)).cancelable(false).customView(inflate, true);
                LinkedHashMap linkedHashMap = rz0.O;
                customView.positiveText(TextUtils.concat(mainActivity.getString(R.string.yes), ", ", mainActivity.getString(R.string.create))).negativeText(R.string.action_cancel).onNegative(new hu0(13, ox0Var, checkBox)).onPositive(new ma1(mainActivity, ox0Var, checkBox, i5)).show();
                return;
            case 27:
                kr0Var = (id1) this.f7652;
                kr0Var.getDialog().m7279(((AtomicInteger) this.f7653).get());
                return;
            case 28:
                ((MaterialButton) this.f7652).lambda$maybeRunAfterWidthAnimation$0((Runnable) this.f7653);
                return;
            default:
                ct1 ct1Var = (ct1) this.f7652;
                DownloadInfo downloadInfo = (DownloadInfo) this.f7653;
                WindowManager windowManager = (WindowManager) ct1Var.f3849.getSystemService("window");
                boolean m7979 = d43.m4567(ct1Var.f3849).m7979(ct1Var.f3849);
                LinkedHashMap linkedHashMap2 = ct1Var.f3847;
                if (!m7979) {
                    synchronized (linkedHashMap2) {
                        Iterator it = ct1Var.f3847.entrySet().iterator();
                        while (it.hasNext()) {
                            try {
                                windowManager.removeView((View) ((Map.Entry) it.next()).getValue());
                            } catch (Throwable unused4) {
                            }
                        }
                        ct1Var.f3847.clear();
                    }
                    return;
                }
                synchronized (linkedHashMap2) {
                    try {
                        if (!ct1Var.f3850) {
                            ct1Var.m4067("COMBINED_NOTIFICATION_ID");
                            if (!ct1Var.f3847.containsKey(downloadInfo.getUUID())) {
                                int i6 = d43.m4567(ct1Var.f3849).f11130;
                                int i7 = i6 == d43.m4518(ct1Var.f3849).widthPixels ? 1 : 0;
                                int m7914 = d43.m4567(ct1Var.f3849).m7914();
                                int i8 = d43.m4567(ct1Var.f3849).f11261;
                                int i9 = d43.m4567(ct1Var.f3849).f11154;
                                if (ct1Var.f3847.size() > 0) {
                                    for (Map.Entry entry : ct1Var.f3847.entrySet()) {
                                        i9 = ((View) entry.getValue()).getHeight() > m7914 ? i9 + ((View) entry.getValue()).getHeight() : i9 + m7914;
                                    }
                                }
                                int i10 = d43.m4567(ct1Var.f3849).f11125;
                                int i11 = d43.m4567(ct1Var.f3849).f11126;
                                int i12 = d43.m4567(ct1Var.f3849).f11120;
                                int i13 = d43.m4567(ct1Var.f3849).f11122;
                                ArrayList arrayList = d43.m4567(ct1Var.f3849).f11129;
                                int i14 = i7;
                                View inflate2 = ((LayoutInflater) ct1Var.f3849.getSystemService("layout_inflater")).inflate(R.layout.overlay_notification, (ViewGroup) null);
                                TextView textView = (TextView) inflate2.findViewById(R.id.filename);
                                TextView textView2 = (TextView) inflate2.findViewById(R.id.information);
                                ProgressView progressView = (ProgressView) inflate2.findViewById(R.id.progressView);
                                progressView.setBackgroundColor(i10);
                                progressView.setProgressColor(i11);
                                textView.setTextColor(i12);
                                textView2.setTextColor(i12);
                                float f = i13;
                                textView.setTextSize(0, f);
                                textView2.setTextSize(0, f);
                                if (arrayList.contains(0)) {
                                    textView.setVisibility(0);
                                    textView.setText(downloadInfo.getName());
                                } else {
                                    textView.setVisibility(8);
                                }
                                String m4072 = ct1Var.m4072(downloadInfo, arrayList);
                                if (d43.m4749(m4072)) {
                                    textView2.setVisibility(8);
                                } else {
                                    textView2.setVisibility(0);
                                    textView2.setText(m4072);
                                }
                                progressView.setNumPart(1);
                                progressView.setProgressPercent(downloadInfo.getProgressFloat());
                                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams((-2) >> i14, -2, 2038, 56, -3);
                                layoutParams.x = i8;
                                layoutParams.y = i9;
                                if (i14 == 0) {
                                    layoutParams.width = i6;
                                }
                                layoutParams.height = m7914;
                                layoutParams.gravity = d43.m4567(ct1Var.f3849).m7917();
                                windowManager.addView(inflate2, layoutParams);
                                synchronized (ct1Var.f3847) {
                                    ct1Var.f3847.put(downloadInfo.getUUID(), inflate2);
                                }
                                return;
                            }
                            View view = (View) ct1Var.f3847.get(downloadInfo.getUUID());
                            view.setVisibility(0);
                            TextView textView3 = (TextView) view.findViewById(R.id.filename);
                            TextView textView4 = (TextView) view.findViewById(R.id.information);
                            ProgressView progressView2 = (ProgressView) view.findViewById(R.id.progressView);
                            ArrayList arrayList2 = d43.m4567(ct1Var.f3849).f11129;
                            if (arrayList2.contains(0)) {
                                textView3.setVisibility(0);
                                textView3.setText(downloadInfo.getName());
                            } else {
                                textView3.setVisibility(8);
                            }
                            String m40722 = ct1Var.m4072(downloadInfo, arrayList2);
                            if (d43.m4749(m40722)) {
                                textView4.setVisibility(8);
                            } else {
                                textView4.setVisibility(0);
                                textView4.setText(m40722);
                            }
                            progressView2.setProgressPercent(downloadInfo.getProgressFloat());
                        } else if (ct1Var.f3847.size() > 0) {
                            Iterator it2 = ct1Var.f3847.entrySet().iterator();
                            while (it2.hasNext()) {
                                try {
                                    ((View) ((Map.Entry) it2.next()).getValue()).setVisibility(8);
                                } catch (Throwable unused5) {
                                }
                            }
                        }
                        return;
                    } finally {
                    }
                }
                return;
        }
    }
}
