package i;

import android.app.Activity;
import com.aspsine.multithreaddownload.DownloadInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class q30 implements li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ String f11973;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ boolean f11974;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f11975;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11976 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Activity f11977;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f11978;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f11979;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f11980;

    public /* synthetic */ q30(Activity activity, String str, String str2, String str3, boolean z, String str4, boolean z2) {
        this.f11977 = activity;
        this.f11979 = str;
        this.f11978 = str2;
        this.f11973 = str3;
        this.f11974 = z;
        this.f11980 = str4;
        this.f11975 = z2;
    }

    public /* synthetic */ q30(Activity activity, String str, boolean z, String str2, String str3, boolean z2, n9 n9Var) {
        this.f11977 = activity;
        this.f11979 = str;
        this.f11974 = z;
        this.f11978 = str2;
        this.f11973 = str3;
        this.f11975 = z2;
        this.f11980 = n9Var;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f11976;
        Object obj = this.f11980;
        if (i2 == 0) {
            DownloadInfo downloadInfo = new DownloadInfo(true);
            Activity activity = this.f11977;
            DownloadInfo dir = downloadInfo.setDir(d43.m4505(activity, d43.m4567(activity).m7897(), 7, false));
            dir.setWifiOnly(d43.m4561(activity, false).f11001).setUri(this.f11979).setSecureUri(this.f11974).setReferer(this.f11978).setUserAgent(this.f11973).setRetry(d43.m4561(activity, false).f11024).setMaxRetries(d43.m4561(activity, false).f11026).setProxy(this.f11975).setThreadnum(d43.m4561(activity, false).f11066, true).setDefaultLimits(activity);
            ((n9) obj).mo1159(dir);
            return;
        }
        boolean z = this.f11975;
        rz0.m9024(this.f11977, this.f11979, this.f11978, this.f11973, this.f11974, (String) obj, z);
    }
}
