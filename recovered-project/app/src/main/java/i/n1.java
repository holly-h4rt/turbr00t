package i;

import acr.browser.lightning.activity.BrowserHistoryActivity;
import acr.browser.lightning.constant.StartPageClipboardImageProvider;
import acr.browser.lightning.fragment.AccessibilitySettingsFragment;
import acr.browser.lightning.view.BannerManager;
import acr.browser.lightning.view.EWebView;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.media3.ui.DefaultTimeBar;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.firebase.installations.FirebaseInstallations;
import idm.internet.download.manager.Archive;
import idm.internet.download.manager.DomainPartLimitActivity;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.ExitAppUiAndDownloadService;
import idm.internet.download.manager.ExitDownloadService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class n1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9960;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f9961;

    public /* synthetic */ n1(Object obj, int i2) {
        this.f9960 = i2;
        this.f9961 = obj;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:219:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0381 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        f6 m9327;
        boolean z;
        DownloadService downloadService;
        View findDrawerWithGravity;
        int width;
        int i2 = this.f9960;
        Object obj = this.f9961;
        Object obj2 = null;
        try {
            switch (i2) {
                case 0:
                    AccessibilitySettingsFragment.m1548((AccessibilitySettingsFragment) obj);
                    return;
                case 1:
                    y6 y6Var = (y6) ((y6) obj).f16577.f9939;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    ArrayList arrayList = y6Var.f16575;
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        ud0 ud0Var = (ud0) arrayList.get(i3);
                        if (ud0Var != null) {
                            df2 df2Var = y6Var.f16576;
                            Long l = (Long) df2Var.get(ud0Var);
                            if (l != null) {
                                if (l.longValue() < uptimeMillis2) {
                                    df2Var.remove(ud0Var);
                                }
                            }
                            long j = ud0Var.f14599;
                            if (j == 0) {
                                ud0Var.f14599 = uptimeMillis;
                                ud0Var.m9475(ud0Var.f14600);
                            } else {
                                long j2 = uptimeMillis - j;
                                ud0Var.f14599 = uptimeMillis;
                                long j3 = ud0.m9474().f16573 == 0.0f ? 2147483647L : ((float) j2) / r12;
                                sg2 sg2Var = (sg2) ud0Var;
                                boolean z2 = sg2Var.f13474;
                                float f2 = sg2Var.f13476;
                                if (z2) {
                                    if (f2 != Float.MAX_VALUE) {
                                        sg2Var.f13475.f14066 = f2;
                                        sg2Var.f13476 = Float.MAX_VALUE;
                                    }
                                    sg2Var.f14600 = (float) sg2Var.f13475.f14066;
                                    sg2Var.f14601 = 0.0f;
                                    sg2Var.f13474 = false;
                                } else {
                                    tg2 tg2Var = sg2Var.f13475;
                                    float f3 = sg2Var.f14600;
                                    float f4 = sg2Var.f14601;
                                    if (f2 != Float.MAX_VALUE) {
                                        long j4 = j3 / 2;
                                        f6 m93272 = tg2Var.m9327(f3, f4, j4);
                                        tg2 tg2Var2 = sg2Var.f13475;
                                        tg2Var2.f14066 = sg2Var.f13476;
                                        f = Float.MAX_VALUE;
                                        sg2Var.f13476 = Float.MAX_VALUE;
                                        m9327 = tg2Var2.m9327(m93272.f5408, m93272.f5407, j4);
                                    } else {
                                        f = Float.MAX_VALUE;
                                        m9327 = tg2Var.m9327(f3, f4, j3);
                                    }
                                    float f5 = m9327.f5408;
                                    sg2Var.f14600 = f5;
                                    sg2Var.f14601 = m9327.f5407;
                                    float max = Math.max(f5, sg2Var.f14598);
                                    sg2Var.f14600 = max;
                                    sg2Var.f14600 = Math.min(max, f);
                                    float f6 = sg2Var.f14601;
                                    tg2 tg2Var3 = sg2Var.f13475;
                                    tg2Var3.getClass();
                                    if (Math.abs(f6) >= tg2Var3.f14063 || Math.abs(r4 - ((float) tg2Var3.f14066)) >= tg2Var3.f14065) {
                                        z = false;
                                        float min = Math.min(ud0Var.f14600, Float.MAX_VALUE);
                                        ud0Var.f14600 = min;
                                        float max2 = Math.max(min, ud0Var.f14598);
                                        ud0Var.f14600 = max2;
                                        ud0Var.m9475(max2);
                                        if (!z) {
                                            ud0Var.m9477(false);
                                        }
                                    } else {
                                        sg2Var.f14600 = (float) sg2Var.f13475.f14066;
                                        sg2Var.f14601 = 0.0f;
                                    }
                                }
                                z = true;
                                float min2 = Math.min(ud0Var.f14600, Float.MAX_VALUE);
                                ud0Var.f14600 = min2;
                                float max22 = Math.max(min2, ud0Var.f14598);
                                ud0Var.f14600 = max22;
                                ud0Var.m9475(max22);
                                if (!z) {
                                }
                            }
                        }
                    }
                    if (y6Var.f16571) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            if (arrayList.get(size) == null) {
                                arrayList.remove(size);
                            }
                        }
                        if (arrayList.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                            y6Var.f16574.m9773();
                        }
                        y6Var.f16571 = false;
                    }
                    if (arrayList.size() > 0) {
                        ((Choreographer) y6Var.f16570.f17017).postFrameCallback(new x6(y6Var.f16572));
                        return;
                    }
                    return;
                case 2:
                    Archive archive = (Archive) obj;
                    int i4 = Archive.f17556;
                    try {
                        Iterator it = archive.f17557.values().iterator();
                        while (it.hasNext()) {
                            new File((String) it.next()).delete();
                        }
                        return;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                case 3:
                    qk0.m8569(((ib) obj).f7151);
                    return;
                case 4:
                    BannerManager.m1771((BannerManager) obj);
                    return;
                case 5:
                    ug ugVar = (ug) obj;
                    mi1 mi1Var = ugVar.f14648;
                    if (mi1Var == null || !mi1Var.isShowing()) {
                        return;
                    }
                    ugVar.f14648.m7285(ugVar.m9488());
                    return;
                case 6:
                    ((BrowserHistoryActivity.HistoryAdapter) obj).notifyDataSetChanged();
                    return;
                case 7:
                    ((CarouselLayoutManager) obj).refreshKeylineState();
                    return;
                case 8:
                    pt ptVar = (pt) obj;
                    Runnable runnable = ptVar.f11814;
                    if (runnable != null) {
                        runnable.run();
                        ptVar.f11814 = null;
                        return;
                    }
                    return;
                case 9:
                    ut.m9546((ut) obj);
                    return;
                case 10:
                    int i5 = DefaultTimeBar.f1233;
                    ((DefaultTimeBar) obj).m2353(false);
                    return;
                case 11:
                    ((xz2) obj).m9961();
                    return;
                case 12:
                    o60 o60Var = (o60) obj;
                    if (o60Var.f10564 == 0) {
                        o60Var.m7630();
                        return;
                    }
                    return;
                case 13:
                    int i6 = DomainPartLimitActivity.f17619;
                    d43.m4513(true);
                    Context applicationContext = ((DomainPartLimitActivity) obj).getApplicationContext();
                    kr2 kr2Var = DownloadService.f17625;
                    if (rz0.m9012(applicationContext)) {
                        Intent intent = new Intent(applicationContext, (Class<?>) DownloadService.class);
                        intent.setAction("com.turbr00t.idm:action_refresh_domain_part_limit");
                        rz0.m9082(applicationContext, intent);
                        return;
                    }
                    return;
                case 14:
                    kr2 kr2Var2 = (kr2) obj;
                    kr2 kr2Var3 = DownloadService.f17625;
                    try {
                        kr2Var2.stop();
                        DownloadService.f17626 = false;
                    } catch (Throwable th2) {
                        try {
                            th2.printStackTrace();
                            DownloadService.f17626 = true;
                        } catch (Throwable th3) {
                            DownloadService.f17626 = true;
                            kr2Var2.f8543.decrementAndGet();
                            throw th3;
                        }
                    }
                    kr2Var2.f8543.decrementAndGet();
                    return;
                case 15:
                    DownloadService downloadService2 = ((m90) obj).f9487;
                    e90 e90Var = downloadService2.f17699;
                    ClipboardManager clipboardManager = (ClipboardManager) downloadService2.getSystemService("clipboard");
                    try {
                        clipboardManager.removePrimaryClipChangedListener(e90Var);
                    } catch (Throwable unused) {
                    }
                    if (d43.m4567(downloadService2.getApplicationContext()).f11008) {
                        clipboardManager.addPrimaryClipChangedListener(e90Var);
                        return;
                    }
                    return;
                case 16:
                    q90 q90Var = (q90) obj;
                    AtomicBoolean atomicBoolean = q90Var.f12128;
                    try {
                        DownloadService.m10540(q90Var.f12129);
                    } catch (Throwable unused2) {
                    }
                    atomicBoolean.set(false);
                    return;
                case 17:
                    downloadService = ((r90) obj).f12809;
                    downloadService.O.decrementAndGet();
                    if (downloadService.f17641.size() != 0 || downloadService.f17643.m10272() != 0) {
                        return;
                    }
                    downloadService.m10693();
                    return;
                case 18:
                    downloadService = ((s90) obj).f13393;
                    downloadService.O.decrementAndGet();
                    if (downloadService.f17641.size() != 0 || downloadService.f17643.m10272() != 0) {
                        return;
                    }
                    downloadService.m10693();
                    return;
                case 19:
                    downloadService = ((t90) obj).f13886;
                    downloadService.O.decrementAndGet();
                    if (downloadService.f17641.size() != 0 || downloadService.f17643.m10272() != 0) {
                        return;
                    }
                    downloadService.m10693();
                    return;
                case 20:
                    ma0 ma0Var = (ma0) obj;
                    ma0Var.getClass();
                    ox0 ox0Var = d43.f4089;
                    if (ox0Var == null || !ox0Var.f11181) {
                        return;
                    }
                    String str = System.currentTimeMillis() + " session=" + ma0Var.f9506 + " pid=" + Process.myPid() + " event=intentional_process_exit\n";
                    synchronized (ma0.f9498) {
                        ma0Var.m7204(str);
                    }
                    return;
                case 21:
                    ((DrawerLayout) obj).closeDrawers();
                    return;
                case 22:
                    androidx.drawerlayout.widget.c cVar = (androidx.drawerlayout.widget.c) obj;
                    DrawerLayout drawerLayout = cVar.f1088;
                    int i7 = cVar.f1089.f8831;
                    int i8 = cVar.f1090;
                    boolean z3 = i8 == 3;
                    if (z3) {
                        findDrawerWithGravity = drawerLayout.findDrawerWithGravity(3);
                        width = (findDrawerWithGravity != null ? -findDrawerWithGravity.getWidth() : 0) + i7;
                    } else {
                        findDrawerWithGravity = drawerLayout.findDrawerWithGravity(5);
                        width = drawerLayout.getWidth() - i7;
                    }
                    if (findDrawerWithGravity != null) {
                        int left = findDrawerWithGravity.getLeft();
                        if (z3) {
                            if (left >= width) {
                                return;
                            }
                        } else if (left <= width) {
                            return;
                        }
                        if (drawerLayout.getDrawerLockMode(findDrawerWithGravity) == 0) {
                            DrawerLayout.LayoutParams layoutParams = (DrawerLayout.LayoutParams) findDrawerWithGravity.getLayoutParams();
                            cVar.f1089.m6706(findDrawerWithGravity, width, findDrawerWithGravity.getTop());
                            layoutParams.f1080 = true;
                            drawerLayout.invalidate();
                            View findDrawerWithGravity2 = drawerLayout.findDrawerWithGravity(i8 == 3 ? 5 : 3);
                            if (findDrawerWithGravity2 != null) {
                                drawerLayout.closeDrawer(findDrawerWithGravity2);
                            }
                            drawerLayout.cancelChildViewTouch();
                            return;
                        }
                        return;
                    }
                    return;
                case 23:
                    StartPageClipboardImageProvider.clear((Uri) obj);
                    return;
                case 24:
                    EWebView.lambda$cleanupStartPageClipboardImageAsync$4((File) obj);
                    return;
                case 25:
                    xg0 xg0Var = (xg0) obj;
                    int i9 = 24;
                    try {
                        Process.setThreadPriority(0);
                        Object doInBackground = xg0Var.doInBackground();
                        try {
                            Binder.flushPendingCommands();
                            p7.m8078().m8117(new o7(xg0Var, doInBackground, obj2, i9));
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            obj2 = doInBackground;
                            p7.m8078().m8117(new o7(xg0Var, obj2, th, i9));
                            return;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                case 26:
                    ((ExitAppUiAndDownloadService) obj).finish();
                    return;
                case 27:
                    ExitDownloadService exitDownloadService = (ExitDownloadService) obj;
                    int i10 = ExitDownloadService.f17790;
                    try {
                        exitDownloadService.moveTaskToBack(true);
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                    exitDownloadService.finish();
                    return;
                case 28:
                    ((lc1) obj).stop();
                    return;
                default:
                    ((FirebaseInstallations) obj).lambda$getId$1();
                    return;
            }
        } catch (Throwable unused3) {
        }
    }
}
