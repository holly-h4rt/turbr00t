package i;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.activity.MediaController;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.SearchActionView;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.view.View;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class j3 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7538;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f7539;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f7540;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f7541;

    public /* synthetic */ j3(int i2, Activity activity, AdblockerListSource adblockerListSource) {
        this.f7538 = 5;
        this.f7539 = i2;
        this.f7541 = activity;
        this.f7540 = adblockerListSource;
    }

    public /* synthetic */ j3(Object obj, int i2, Object obj2, int i3) {
        this.f7538 = i3;
        this.f7541 = obj;
        this.f7539 = i2;
        this.f7540 = obj2;
    }

    public /* synthetic */ j3(Object obj, Object obj2, int i2, int i3) {
        this.f7538 = i3;
        this.f7541 = obj;
        this.f7540 = obj2;
        this.f7539 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x014e, code lost:
    
        if (i.zw1.m10435(r5, false) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0150, code lost:
    
        i.rz0.m8931(r5, r5.m10609(r1, r7, r8, r9), r7, r8, true, r1.get(), r9.get(), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ac, code lost:
    
        if (i.zw1.m10435(r5, false) == false) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        AtomicBoolean atomicBoolean;
        StringBuilder sb;
        StringBuilder sb2;
        AtomicInteger atomicInteger;
        Context applicationContext;
        StringBuilder sb3;
        String string;
        int i2 = this.f7538;
        int i3 = this.f7539;
        Object obj = this.f7540;
        Object obj2 = this.f7541;
        switch (i2) {
            case 0:
                ((AdBlock.Delegate) obj2).lambda$loadEngine$1((Context) obj, i3);
                return;
            case 1:
                ((AdblockerSourceManagementActivity) obj2).lambda$showManualFilterSourceEditCombinedInfo$19((AdblockerListSource) obj, i3);
                return;
            case 2:
                qt qtVar = (qt) obj2;
                Object obj3 = ((e1) obj).f4775;
                String str = (String) qtVar.f4817.get(Integer.valueOf(i3));
                if (str != null) {
                    a3 a3Var = (a3) qtVar.f4812.get(str);
                    if ((a3Var != null ? a3Var.f2498 : null) == null) {
                        qtVar.f4815.remove(str);
                        qtVar.f4813.put(str, obj3);
                        return;
                    }
                    u2 u2Var = a3Var.f2498;
                    u2Var.getClass();
                    if (qtVar.f4814.remove(str)) {
                        u2Var.mo2314(obj3);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((qt) obj2).m5068(i3, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                return;
            case 4:
                ((i30) obj2).f6996.mo3848(i3, obj);
                return;
            case 5:
                Activity activity = (Activity) obj2;
                AdblockerListSource adblockerListSource = (AdblockerListSource) obj;
                if (i3 == 2) {
                    d43.m4315(activity, activity.getString(R.string.filter_list_added_rebuild_manually), 1);
                } else {
                    d43.m4244(activity, activity.getString(i3 == 0 ? R.string.filter_list_added_rebuilding : R.string.filter_list_added_rebuild_later), 1);
                }
                if (!(activity instanceof q60) || idm.internet.download.manager.a.m10879(activity)) {
                    return;
                }
                ((q60) activity).onFilterListAdded(adblockerListSource);
                return;
            case 6:
                z90 z90Var = (z90) obj2;
                q80 q80Var = (q80) obj;
                DownloadInfo downloadInfo = z90Var.f17194;
                DownloadService downloadService = z90Var.f17196;
                AtomicBoolean atomicBoolean2 = downloadService.f17645;
                AtomicBoolean atomicBoolean3 = downloadService.f17640;
                if (atomicBoolean2.get() || downloadService.f17641.get(downloadInfo.getUUID()) != z90Var) {
                    return;
                }
                if (downloadInfo.isPausingOrCancelingOrPausedOrCanceled()) {
                    z90Var.mo5746();
                    downloadInfo.resetRetries();
                    if (downloadInfo.getState() == 112) {
                        z90Var.mo5751();
                    } else if (downloadInfo.getState() == 113) {
                        z90Var.mo5758();
                    } else if (downloadInfo.getState() != 106 && downloadInfo.getState() != 107) {
                        z90Var.m10340("retry_stopped");
                        downloadInfo.resetRetries();
                        downloadInfo.setState(i3);
                        atomicBoolean = new AtomicBoolean(false);
                        sb = new StringBuilder();
                        sb2 = new StringBuilder();
                        atomicInteger = new AtomicInteger(0);
                        if (atomicBoolean3.get()) {
                            break;
                        } else {
                            if (d43.m4567(downloadService.getApplicationContext()).f11031) {
                                rz0.m8931(downloadService, downloadService.m10609(atomicBoolean, sb, sb2, atomicInteger), sb, sb2, false, atomicBoolean.get(), atomicInteger.get(), true);
                            } else {
                                rz0.m9060(downloadService, downloadInfo);
                            }
                            if (d43.m4567(downloadService.getApplicationContext()).f11032) {
                                applicationContext = downloadService.getApplicationContext();
                                sb3 = new StringBuilder();
                                string = downloadService.getString(R.string.download_error, downloadInfo.getName());
                                sb3.append(string);
                                sb3.append(". ");
                                sb3.append(q80Var.getMessage());
                                d43.m4315(applicationContext, sb3.toString(), 1);
                            }
                        }
                        downloadService.f17648.m4069(downloadInfo.getUUID());
                        z90Var.m10341(downloadInfo);
                    }
                    downloadService.m10643();
                    return;
                }
                try {
                    downloadInfo.incrementRetries();
                    downloadService.m10674(downloadInfo, new rd0(downloadInfo.clone(false), true), z90Var, true);
                    return;
                } catch (Exception unused) {
                    z90Var.mo5746();
                    downloadInfo.resetRetries();
                    z90Var.m10340("retry_start_failed");
                    downloadInfo.setState(i3);
                    atomicBoolean = new AtomicBoolean(false);
                    sb = new StringBuilder();
                    sb2 = new StringBuilder();
                    atomicInteger = new AtomicInteger(0);
                    if (atomicBoolean3.get()) {
                        break;
                    } else {
                        if (d43.m4567(downloadService.getApplicationContext()).f11031) {
                            rz0.m8931(downloadService, downloadService.m10609(atomicBoolean, sb, sb2, atomicInteger), sb, sb2, false, atomicBoolean.get(), atomicInteger.get(), true);
                        } else {
                            rz0.m9060(downloadService, downloadInfo);
                        }
                        if (d43.m4567(downloadService.getApplicationContext()).f11032) {
                            applicationContext = downloadService.getApplicationContext();
                            sb3 = new StringBuilder();
                            string = downloadService.getString(R.string.download_error, downloadInfo.getName());
                        }
                    }
                }
                break;
            case 7:
                je0 je0Var = (je0) obj2;
                je0Var.f7727 = rz0.m8995(je0Var, je0Var.mo6250(), je0Var.mo6246(), i3, null);
                p7.m8078().m8117((h3) obj);
                return;
            case 8:
                ((EWebView) obj2).lambda$stageStartPageClipboardImage$1(i3, (EWebView.StartPageClipboardImage) obj);
                return;
            case 9:
                MediaController.lambda$createOverlay$3((View) obj2, i3, (dj1) obj);
                return;
            case 10:
                ((MediaController) obj2).lambda$leaveFailedPipFullscreen$13(i3, (LightningView) obj);
                return;
            default:
                ((SearchActionView) obj2).lambda$showKeyboardWhenReady$4((MaterialEditText) obj, i3);
                return;
        }
    }
}
