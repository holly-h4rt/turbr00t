package i;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.Downloader;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pb0 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f11615;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ List f11616;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Dialog f11617;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11618;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f11619;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f11620;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f11621;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ mi1 f11622;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ kr0 f11623;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb0(fe1 fe1Var, Activity activity, mi1 mi1Var, DownloadInfo downloadInfo, CheckBox checkBox, AtomicBoolean atomicBoolean, CheckBox checkBox2, List list, mi1 mi1Var2) {
        super(activity, false, -1);
        this.f11618 = 2;
        this.f11623 = fe1Var;
        this.f11622 = mi1Var;
        this.f11619 = downloadInfo;
        this.f11621 = checkBox;
        this.f11615 = atomicBoolean;
        this.f11620 = checkBox2;
        this.f11616 = list;
        this.f11617 = mi1Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pb0(kr0 kr0Var, Activity activity, DownloadInfo downloadInfo, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, List list, Dialog dialog, mi1 mi1Var, int i2) {
        super(activity, false, -1);
        this.f11618 = i2;
        this.f11623 = kr0Var;
        this.f11619 = downloadInfo;
        this.f11621 = checkBox;
        this.f11620 = checkBox2;
        this.f11615 = checkBox3;
        this.f11616 = list;
        this.f11617 = dialog;
        this.f11622 = mi1Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        String string;
        Context applicationContext;
        int i2 = this.f11618;
        List list = this.f11616;
        CheckBox checkBox = this.f11620;
        Object obj = this.f11615;
        CheckBox checkBox2 = this.f11621;
        DownloadInfo downloadInfo = this.f11619;
        kr0 kr0Var = this.f11623;
        if (i2 != 0) {
            if (i2 != 1) {
                je1 je1Var = (je1) ((fe1) kr0Var).f5568;
                mi1 mi1Var = this.f11622;
                if (mi1Var.m7286() == 2) {
                    t80.m9252().m9257().m7369(downloadInfo.getDir(), downloadInfo.getName());
                }
                if (mi1Var.m7286() == 2 || d43.m4520(downloadInfo)) {
                    d43.m4405(je1Var.f7775.getApplicationContext(), downloadInfo, true);
                }
                try {
                    t80.m9252().m9258(downloadInfo.getUUID());
                } catch (Throwable unused) {
                }
                try {
                    if (checkBox2.isChecked() && ((AtomicBoolean) obj).get()) {
                        t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), checkBox.isChecked());
                    }
                } catch (Exception unused2) {
                }
                t80.m9252().m9257().m7422(downloadInfo, list);
                applicationContext = je1Var.f7775.getApplicationContext();
            } else {
                DownloadInfo resetDynamicData = downloadInfo.resetDynamicData(false, false);
                bc0 bc0Var = (bc0) ((tb0) kr0Var).f13947;
                bc0Var.f3147.getApplicationContext();
                resetDynamicData.setName(d43.m4506(downloadInfo, true));
                try {
                    t80.m9252().m9258(downloadInfo.getUUID());
                } catch (Throwable unused3) {
                }
                try {
                    if (checkBox2.isChecked() && checkBox.isChecked()) {
                        t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), ((CheckBox) obj).isChecked());
                    }
                } catch (Exception unused4) {
                }
                boolean m7422 = t80.m9252().m9257().m7422(downloadInfo, list);
                Downloader downloader = bc0Var.f3147;
                if (m7422) {
                    applicationContext = downloader.getApplicationContext();
                } else {
                    string = downloader.getString(R.string.some_error_occurred);
                }
            }
            DownloadService.m10560(applicationContext, downloadInfo, false);
            return null;
        }
        DownloadInfo resetDynamicData2 = downloadInfo.resetDynamicData(false, false);
        ub0 ub0Var = (ub0) ((tb0) kr0Var).f13947;
        ub0Var.f14548.getApplicationContext();
        resetDynamicData2.setName(d43.m4506(downloadInfo, true));
        try {
            t80.m9252().m9258(downloadInfo.getUUID());
        } catch (Throwable unused5) {
        }
        try {
            if (checkBox2.isChecked() && checkBox.isChecked()) {
                t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), ((CheckBox) obj).isChecked());
            }
        } catch (Exception unused6) {
        }
        if (t80.m9252().m9257().m7422(downloadInfo, list)) {
            return null;
        }
        string = ub0Var.f14548.getString(R.string.some_error_occurred);
        jk.m6318(string);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0049, code lost:
    
        if (r3 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0086, code lost:
    
        r3.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0084, code lost:
    
        if (r3 != null) goto L16;
     */
    @Override // i.kr0, i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostExecute(Void r8) {
        int i2 = this.f11618;
        DownloadInfo downloadInfo = this.f11619;
        kr0 kr0Var = this.f11623;
        Dialog dialog = this.f11617;
        mi1 mi1Var = this.f11622;
        super.onPostExecute(r8);
        if (i2 == 0) {
            ub0 ub0Var = (ub0) ((tb0) kr0Var).f13947;
            if (!d43.m4567(ub0Var.f14548.getApplicationContext()).f11030) {
                d43.m4244(ub0Var.f14548.getApplicationContext(), ub0Var.f14548.getString(R.string.added_file, downloadInfo.getName()), 1);
            }
            idm.internet.download.manager.a.m10855(ub0Var.f14548.getApplicationContext(), downloadInfo, false);
        } else if (i2 != 1) {
            mi1Var.dismiss();
            ((mi1) dialog).dismiss();
            return;
        } else {
            bc0 bc0Var = (bc0) ((tb0) kr0Var).f13947;
            if (!d43.m4567(bc0Var.f3147.getApplicationContext()).f11030) {
                d43.m4244(bc0Var.f3147.getApplicationContext(), bc0Var.f3147.getString(R.string.downloading_file, downloadInfo.getName()), 1);
            }
        }
        mi1Var.dismiss();
    }
}
