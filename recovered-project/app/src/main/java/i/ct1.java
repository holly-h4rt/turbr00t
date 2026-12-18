package i;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import android.view.View;
import android.view.WindowManager;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ct1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f3848;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final DownloadService f3849;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public volatile boolean f3850 = false;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final LinkedHashMap f3847 = new LinkedHashMap();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Handler f3846 = new Handler(Looper.getMainLooper());

    public ct1(DownloadService downloadService) {
        this.f3848 = false;
        this.f3849 = downloadService;
        this.f3848 = d43.m4567(downloadService).f11148;
        try {
            downloadService.sendOrderedBroadcast(new Intent("com.turbr00t.idm:ACTION_APP_IN_FOREGROUND"), null, new j8(this, 9), null, 0, null, null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m4067(String str) {
        try {
            synchronized (this.f3847) {
                if (this.f3847.containsKey(str)) {
                    View view = (View) this.f3847.get(str);
                    WindowManager windowManager = (WindowManager) this.f3849.getSystemService("window");
                    windowManager.removeView(view);
                    this.f3847.remove(str);
                    if (this.f3847.size() > 0) {
                        int i2 = d43.m4567(this.f3849).f11130;
                        int i3 = i2 == d43.m4518(this.f3849).widthPixels ? 1 : 0;
                        int m7914 = d43.m4567(this.f3849).m7914();
                        int i4 = d43.m4567(this.f3849).f11261;
                        int i5 = d43.m4567(this.f3849).f11154;
                        for (Map.Entry entry : this.f3847.entrySet()) {
                            windowManager.removeView((View) entry.getValue());
                            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams((-2) >> i3, -2, 2038, 56, -3);
                            layoutParams.x = i4;
                            layoutParams.y = i5;
                            if (i3 == 0) {
                                layoutParams.width = i2;
                            }
                            layoutParams.height = m7914;
                            layoutParams.gravity = d43.m4567(this.f3849).m7917();
                            windowManager.addView((View) entry.getValue(), layoutParams);
                            i5 = ((View) entry.getValue()).getHeight() > m7914 ? i5 + ((View) entry.getValue()).getHeight() : i5 + m7914;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m4068(Spanned spanned, float f) {
        try {
            this.f3846.post(new k91(this, spanned, f));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m4069(String str) {
        try {
            this.f3846.post(new bt1(0, this, str));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m4070(DownloadInfo downloadInfo) {
        try {
            this.f3846.post(new ja0(29, this, downloadInfo));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m4071() {
        return this.f3850;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String m4072(DownloadInfo downloadInfo, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        boolean contains = arrayList.contains(1);
        DownloadService downloadService = this.f3849;
        if (contains) {
            sb.append(downloadInfo.getDownloadPerSize(downloadService));
        }
        if (arrayList.contains(2)) {
            if (sb.length() > 0) {
                sb.append(" | ");
            }
            sb.append(downloadInfo.getStatusText(downloadService, true, false));
        }
        if (arrayList.contains(3)) {
            String etaText = downloadInfo.getEtaText(downloadService);
            if (!d43.m4749(etaText)) {
                if (sb.length() > 0) {
                    sb.append(" | ");
                }
                sb.append(etaText);
            }
        }
        return sb.toString().trim();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m4073() {
        try {
            WindowManager windowManager = (WindowManager) this.f3849.getSystemService("window");
            synchronized (this.f3847) {
                Iterator it = this.f3847.entrySet().iterator();
                while (it.hasNext()) {
                    try {
                        windowManager.removeView((View) ((Map.Entry) it.next()).getValue());
                    } catch (Throwable unused) {
                    }
                }
                this.f3847.clear();
            }
        } catch (Throwable unused2) {
        }
    }
}
