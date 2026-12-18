package i;

import android.app.Activity;
import android.view.View;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class x30 implements View.OnClickListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f16044;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16045;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f16046;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f16047;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f16048;

    public /* synthetic */ x30(CustomDNSInfo customDNSInfo, boolean z, String str, Runnable[] runnableArr) {
        this.f16045 = 0;
        this.f16048 = customDNSInfo;
        this.f16046 = z;
        this.f16047 = str;
        this.f16044 = runnableArr;
    }

    public /* synthetic */ x30(v7 v7Var, DownloadInfo downloadInfo, ThreadInfo threadInfo, boolean z, int i2) {
        this.f16045 = i2;
        this.f16048 = v7Var;
        this.f16047 = downloadInfo;
        this.f16044 = threadInfo;
        this.f16046 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.f1803) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
    
        r11 = r0.f1803;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        r11 = r0.m2646();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (android.text.TextUtils.isEmpty(r0.f1803) != false) goto L21;
     */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        Activity activity;
        DownloadInfo downloadInfo;
        ThreadInfo threadInfo;
        String m2646;
        int i2 = this.f16045;
        Object obj = this.f16044;
        Object obj2 = this.f16047;
        Object obj3 = this.f16048;
        if (i2 == 0) {
            CustomDNSInfo customDNSInfo = (CustomDNSInfo) obj3;
            int type = customDNSInfo.getType();
            customDNSInfo.removeCustomDnsEntry(this.f16046, type, (String) obj2);
            ((Runnable[]) obj)[0].run();
            return;
        }
        if (i2 != 1) {
            activity = (MainActivity) obj3;
            downloadInfo = (DownloadInfo) obj2;
            threadInfo = (ThreadInfo) obj;
            int i3 = MainActivity.f17890;
            if ((downloadInfo.getLinkType() == 1 || downloadInfo.isForeverStream()) && threadInfo != null) {
            }
            m2646 = downloadInfo.getUri();
        } else {
            activity = (Downloader) obj3;
            downloadInfo = (DownloadInfo) obj2;
            threadInfo = (ThreadInfo) obj;
            int i4 = Downloader.f17708;
            if ((downloadInfo.getLinkType() == 1 || downloadInfo.isForeverStream()) && threadInfo != null) {
            }
            m2646 = downloadInfo.getUri();
        }
        DownloadInfo downloadInfo2 = downloadInfo;
        Activity activity2 = activity;
        int type2 = downloadInfo2.getType();
        String contentType = downloadInfo2.getContentType();
        String refererAny = downloadInfo2.getRefererAny();
        String cookies = downloadInfo2.getCookies();
        String userAgent = downloadInfo2.getUserAgent();
        Map<String, String> additionalHeadersMap = downloadInfo2.getAdditionalHeadersMap();
        String string = activity2.getString(R.string.stream_using);
        activity2.getString(R.string.err_stream_app_not_found);
        d43.m4515(activity2, m2646, type2, contentType, refererAny, cookies, userAgent, additionalHeadersMap, string, this.f16046);
    }
}
