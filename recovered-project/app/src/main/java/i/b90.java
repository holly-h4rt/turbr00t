package i;

import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class b90 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f3078;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3079;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ long f3080;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f3081;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f3082;

    public /* synthetic */ b90(DownloadService downloadService, String str, long j, String str2) {
        this.f3079 = 0;
        this.f3082 = downloadService;
        this.f3081 = str;
        this.f3080 = j;
        this.f3078 = str2;
    }

    public /* synthetic */ b90(Object obj, Object obj2, Object obj3, long j, int i2) {
        this.f3079 = i2;
        this.f3082 = obj;
        this.f3081 = obj2;
        this.f3078 = obj3;
        this.f3080 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f3079;
        Object obj = this.f3082;
        if (i2 == 0) {
            String str = (String) this.f3081;
            long j = this.f3080;
            String str2 = (String) this.f3078;
            kr2 kr2Var = DownloadService.f17625;
            ((DownloadService) obj).m10589(j, str, str2);
            return;
        }
        if (i2 != 1) {
            k13 k13Var = (k13) this.f3081;
            d13 d13Var = (d13) this.f3078;
            long j2 = this.f3080;
            int i3 = UserScriptLogActivity.f18282;
            ((UserScriptLogActivity) obj).m10988(new fb(k13Var, d13Var, j2, 6));
            return;
        }
        kr2 kr2Var2 = (kr2) obj;
        DownloadInfo downloadInfo = (DownloadInfo) this.f3081;
        yq2 yq2Var = (yq2) this.f3078;
        long j3 = this.f3080;
        if (kr2Var2.f8549.m6134(downloadInfo.getHash()) == yq2Var && yq2Var.f16928 == j3) {
            kr2Var2.m6600(downloadInfo, j3);
        }
    }
}
