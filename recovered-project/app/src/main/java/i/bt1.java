package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.constant.StartPageHelper;
import acr.browser.lightning.database.passwords.PasswordAutofillManager;
import acr.browser.lightning.database.passwords.PasswordManagerStorageException;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.LightningWebClient;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.view.View;
import androidx.media3.ui.PlayerView;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.userscript.UserScript;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class bt1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3419;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f3420;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f3421;

    public /* synthetic */ bt1(int i2, Object obj, Object obj2) {
        this.f3419 = i2;
        this.f3420 = obj;
        this.f3421 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        CountDownLatch countDownLatch;
        switch (this.f3419) {
            case 0:
                ct1 ct1Var = (ct1) this.f3420;
                try {
                    ct1Var.m4067((String) this.f3421);
                    if (ct1Var.f3848) {
                        ct1Var.m4067("COMBINED_NOTIFICATION_ID");
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                ((PasswordAutofillManager) this.f3420).lambda$handleCredentialStorageFailure$39((Activity) this.f3421);
                return;
            case 2:
                ((PasswordManagerActivity) this.f3420).lambda$handlePasswordManagerStorageFailure$5((PasswordManagerStorageException) this.f3421);
                return;
            case 3:
                PlayerView.m2376((PlayerView) this.f3420, (Bitmap) this.f3421);
                return;
            case 4:
                PreviewBottomSheet.lambda$shouldOverrideLoading$28((UserScript) this.f3420, (Activity) this.f3421);
                return;
            case 5:
                ((PreviewBottomSheet) this.f3420).lambda$isMailOrIntent$30((Intent) this.f3421);
                return;
            case 6:
                ((PreviewBottomSheet) this.f3420).lambda$isMailOrIntent$34((Uri) this.f3421);
                return;
            case 7:
                ((PreviewBottomSheet) this.f3420).lambda$updateSSlState$24((String) this.f3421);
                return;
            case 8:
                my1 my1Var = (my1) this.f3420;
                xc3 xc3Var = (xc3) this.f3421;
                synchronized (my1Var.f9920) {
                    arrayList = new ArrayList(my1Var.f9925);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((rh0) it.next()).mo2615(xc3Var, false);
                }
                return;
            case 9:
                ((s52) this.f3420).onFontRetrieved((Typeface) this.f3421);
                return;
            case 10:
                androidx.fragment.app.f fVar = (androidx.fragment.app.f) this.f3420;
                androidx.fragment.app.z zVar = (androidx.fragment.app.z) this.f3421;
                fVar.f1156.remove(zVar);
                fVar.f1158.remove(zVar);
                return;
            case 11:
                StartPageHelper.lambda$execute$1((AtomicInteger) this.f3420, (Application) this.f3421);
                return;
            case 12:
                StartPageHelper.lambda$execute$2((mh2) this.f3420, (AtomicInteger) this.f3421);
                return;
            case 13:
                Context context = (Context) this.f3420;
                HashMap hashMap = (HashMap) this.f3421;
                mz m7342 = mz.m7342(context);
                synchronized (m7342) {
                    ((om2) m7342.f9939).m7740(hashMap);
                }
                return;
            case 14:
                ((fd1) ((p7) this.f3420).f11549).m5361((sh2) this.f3421, 3);
                return;
            case 15:
                kr2 kr2Var = (kr2) this.f3420;
                countDownLatch = (CountDownLatch) this.f3421;
                kr2Var.getClass();
                try {
                    ox0 m4567 = d43.m4567(kr2Var.f8555);
                    Context context2 = kr2Var.f8555;
                    m4567.m7969(d43.m4439(context2, d43.m4567(context2).f11348));
                    break;
                } catch (Throwable unused2) {
                    break;
                }
            case 16:
                w80 w80Var = (w80) this.f3420;
                countDownLatch = (CountDownLatch) this.f3421;
                try {
                    w80Var.run();
                    break;
                } finally {
                    countDownLatch.countDown();
                }
            case 17:
                ((wr2) this.f3420).m9831((DownloadInfo) this.f3421);
                return;
            case 18:
                Runnable runnable = (Runnable) this.f3420;
                z7 z7Var = (z7) this.f3421;
                try {
                    runnable.run();
                    return;
                } finally {
                    z7Var.m10332();
                }
            case 19:
                lz2 lz2Var = (lz2) this.f3420;
                dz2 dz2Var = (dz2) this.f3421;
                LightningWebClient lightningWebClient = lz2Var.f9254.getLightningWebClient();
                if (lightningWebClient == null || lz2Var.f9250) {
                    return;
                }
                lightningWebClient.applyInitialCosmeticFilters(dz2Var.f4759);
                return;
            case 20:
                lz2 lz2Var2 = (lz2) this.f3420;
                String str = (String) this.f3421;
                LightningView lightningView = lz2Var2.f9254;
                try {
                    lightningView.getUserscriptUIMethods().focusTabForUserscript(lightningView.getId());
                    return;
                } catch (Throwable th) {
                    lz2Var2.m7122(str, "window.focus", th.getMessage());
                    return;
                }
            case 21:
                qz2 qz2Var = (qz2) this.f3420;
                rz2 rz2Var = (rz2) this.f3421;
                sz2 sz2Var = (sz2) qz2Var.f12627.f5779;
                new d9(sz2Var, sz2Var, rz2Var.f13250).execute();
                return;
            case 22:
                ((k13) this.f3420).f8114.remove(this.f3421);
                return;
            case 23:
                ((VideoPlayerOverlay) this.f3420).lambda$toggleLoop$33((boolean[]) this.f3421);
                return;
            case 24:
                ((VideoPlayerOverlay) this.f3420).lambda$ensureEqualizer$75((List) this.f3421);
                return;
            default:
                w83 w83Var = (w83) this.f3420;
                View[] viewArr = (View[]) this.f3421;
                if (w83Var.f15617 != -1) {
                    for (View view : viewArr) {
                        view.setTag(w83Var.f15617, Long.valueOf(System.nanoTime()));
                    }
                }
                if (w83Var.f15610 != -1) {
                    for (View view2 : viewArr) {
                        view2.setTag(w83Var.f15610, null);
                    }
                    return;
                }
                return;
        }
    }
}
