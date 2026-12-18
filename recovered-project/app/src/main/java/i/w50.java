package i;

import android.app.Activity;
import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w50 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ List f15562;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Activity f15563;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f15564;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15565;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f15566;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ boolean f15567;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f15568;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ c01 f15569;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f15570;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Runnable f15571;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ boolean f15572;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w50(c01 c01Var, DownloadInfo downloadInfo, boolean z, boolean z2, List list, Activity activity, boolean z3, Runnable runnable, boolean z4, mi1 mi1Var, c01 c01Var2, int i2) {
        super(c01Var);
        this.f15565 = i2;
        this.f15566 = downloadInfo;
        this.f15568 = z;
        this.f15567 = z2;
        this.f15562 = list;
        this.f15563 = activity;
        this.f15564 = z3;
        this.f15571 = runnable;
        this.f15572 = z4;
        this.f15570 = mi1Var;
        this.f15569 = c01Var2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f15565;
        Activity activity = this.f15563;
        boolean z = this.f15564;
        List list = this.f15562;
        boolean z2 = this.f15568;
        DownloadInfo downloadInfo = this.f15566;
        if (i2 == 0) {
            downloadInfo.resetDynamicData(false, false).setName(d43.m4506(downloadInfo, false));
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused) {
            }
            if (z2) {
                try {
                    t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), this.f15567);
                } catch (Throwable unused2) {
                }
            }
            if (t80.m9252().m9257().m7422(downloadInfo, list)) {
                if (!z) {
                    return null;
                }
                DownloadService.m10560(d43.f4112, downloadInfo, false);
                return null;
            }
            jk.m6318(activity.getString(R.string.some_error_occurred));
            return null;
        }
        downloadInfo.resetDynamicData(false, false);
        t80.m9252().m9257().m7369(downloadInfo.getDir(), downloadInfo.getName());
        d43.m4405(d43.f4112, downloadInfo, true);
        try {
            t80.m9252().m9258(downloadInfo.getUUID());
        } catch (Throwable unused3) {
        }
        if (z2) {
            try {
                t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), this.f15567);
            } catch (Throwable unused4) {
            }
        }
        if (t80.m9252().m9257().m7422(downloadInfo, list)) {
            if (!z) {
                return null;
            }
            DownloadService.m10560(d43.f4112, downloadInfo, false);
            return null;
        }
        jk.m6318(activity.getString(R.string.some_error_occurred));
        return null;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        Context context;
        String string;
        int i2 = this.f15565;
        c01 c01Var = this.f15569;
        mi1 mi1Var = this.f15570;
        boolean z = this.f15572;
        Runnable runnable = this.f15571;
        boolean z2 = this.f15564;
        Activity activity = this.f15563;
        DownloadInfo downloadInfo = this.f15566;
        int i3 = R.string.added_file;
        if (i2 != 0) {
            if (runnable != null) {
                runnable.run();
            }
            if (!z2) {
                idm.internet.download.manager.a.m10855(activity.getApplicationContext(), downloadInfo, false);
            }
            if (z && !d43.m4567(d43.f4112).f11030) {
                context = d43.f4112;
                if (z2) {
                    i3 = R.string.downloading_file;
                }
                string = activity.getString(i3, downloadInfo.getName());
                d43.m4244(context, string, 1);
            }
        } else {
            if (runnable != null) {
                runnable.run();
            }
            if (!z2) {
                idm.internet.download.manager.a.m10855(activity.getApplicationContext(), downloadInfo, false);
            }
            if (z && !d43.m4567(d43.f4112).f11030) {
                context = d43.f4112;
                if (z2) {
                    i3 = R.string.downloading_file;
                }
                string = activity.getString(i3, downloadInfo.getName());
                d43.m4244(context, string, 1);
            }
        }
        idm.internet.download.manager.a.m10848(mi1Var, c01Var);
    }
}
