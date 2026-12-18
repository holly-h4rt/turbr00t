package i;

import android.app.Activity;
import android.app.Dialog;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.DownloadService;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class de1 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f4385;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f4386;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f4387;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4388;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f4389;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f4390;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f4391;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ Dialog f4392;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ List f4393;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ kr0 f4394;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de1(fe1 fe1Var, Activity activity, DownloadInfo downloadInfo, boolean z, CheckBox checkBox, AtomicBoolean atomicBoolean, CheckBox checkBox2, List list, mi1 mi1Var, mi1 mi1Var2) {
        super(activity, false, -1);
        this.f4388 = 3;
        this.f4394 = fe1Var;
        this.f4389 = downloadInfo;
        this.f4391 = z;
        this.f4385 = checkBox;
        this.f4386 = atomicBoolean;
        this.f4387 = checkBox2;
        this.f4393 = list;
        this.f4390 = mi1Var;
        this.f4392 = mi1Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de1(fe1 fe1Var, Activity activity, DownloadInfo downloadInfo, boolean z, mi1 mi1Var, CheckBox checkBox, AtomicBoolean atomicBoolean, CheckBox checkBox2, List list, mi1 mi1Var2) {
        super(activity, false, -1);
        this.f4388 = 1;
        this.f4394 = fe1Var;
        this.f4389 = downloadInfo;
        this.f4391 = z;
        this.f4390 = mi1Var;
        this.f4385 = checkBox;
        this.f4386 = atomicBoolean;
        this.f4387 = checkBox2;
        this.f4393 = list;
        this.f4392 = mi1Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ de1(kr0 kr0Var, Activity activity, DownloadInfo downloadInfo, boolean z, CheckBox checkBox, AtomicBoolean atomicBoolean, CheckBox checkBox2, List list, Dialog dialog, mi1 mi1Var, int i2) {
        super(activity, false, -1);
        this.f4388 = i2;
        this.f4394 = kr0Var;
        this.f4389 = downloadInfo;
        this.f4391 = z;
        this.f4385 = checkBox;
        this.f4386 = atomicBoolean;
        this.f4387 = checkBox2;
        this.f4393 = list;
        this.f4392 = dialog;
        this.f4390 = mi1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if (r4.get() != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (r4.get() != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f5, code lost:
    
        if (r4.get() != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0123, code lost:
    
        if (r4.get() != false) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16, types: [i.je1] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        je1 je1Var = this.f4388;
        List list = this.f4393;
        CheckBox checkBox = this.f4387;
        AtomicBoolean atomicBoolean = this.f4386;
        CheckBox checkBox2 = this.f4385;
        kr0 kr0Var = this.f4394;
        boolean z = this.f4391;
        DownloadInfo downloadInfo = this.f4389;
        if (je1Var == 0) {
            DownloadInfo resetDynamicData = downloadInfo.resetDynamicData(false, z);
            ((ge1) ((fe1) kr0Var).f5568).f6144.getApplicationContext();
            resetDynamicData.setName(d43.m4506(downloadInfo, true));
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused) {
            }
            if (checkBox2.isChecked()) {
            }
            t80.m9252().m9257().m7422(downloadInfo, list);
            return null;
        }
        if (je1Var == 1) {
            downloadInfo.resetDynamicData(false, z);
            mi1 mi1Var = this.f4390;
            if (mi1Var.m7286() == 2) {
                t80.m9252().m9257().m7369(downloadInfo.getDir(), downloadInfo.getName());
            }
            if (mi1Var.m7286() == 2 || d43.m4520(downloadInfo)) {
                d43.m4405(((ge1) ((fe1) kr0Var).f5568).f6144.getApplicationContext(), downloadInfo, true);
            }
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused2) {
            }
            if (checkBox2.isChecked()) {
            }
            t80.m9252().m9257().m7422(downloadInfo, list);
            return null;
        }
        DownloadInfo resetDynamicData2 = downloadInfo.resetDynamicData(false, z);
        fe1 fe1Var = (fe1) kr0Var;
        if (je1Var != 2) {
            je1Var = (je1) fe1Var.f5568;
            je1Var.f7775.getApplicationContext();
            resetDynamicData2.setName(d43.m4506(downloadInfo, true));
            try {
                t80.m9252().m9258(downloadInfo.getUUID());
            } catch (Throwable unused3) {
            }
            if (checkBox2.isChecked()) {
                je1Var = je1Var;
            }
            t80.m9252().m9257().m7422(downloadInfo, list);
            DownloadService.m10560(je1Var.f7775.getApplicationContext(), downloadInfo, false);
            return null;
        }
        je1Var = (je1) fe1Var.f5568;
        je1Var.f7775.getApplicationContext();
        resetDynamicData2.setName(d43.m4506(downloadInfo, true));
        try {
            t80.m9252().m9258(downloadInfo.getUUID());
        } catch (Throwable unused4) {
        }
        if (checkBox2.isChecked()) {
            je1Var = je1Var;
        }
        t80.m9252().m9257().m7422(downloadInfo, list);
        DownloadService.m10560(je1Var.f7775.getApplicationContext(), downloadInfo, false);
        return null;
        t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), checkBox.isChecked());
        t80.m9252().m9257().m7422(downloadInfo, list);
        DownloadService.m10560(je1Var.f7775.getApplicationContext(), downloadInfo, false);
        return null;
        t80.m9252().m9257().m7437(0L, d43.m4508(downloadInfo.getUri()), downloadInfo.getUser(), downloadInfo.getPass(), checkBox.isChecked());
        t80.m9252().m9257().m7422(downloadInfo, list);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        r1.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0023, code lost:
    
        if (r1 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0011, code lost:
    
        if (r1 != null) goto L14;
     */
    @Override // i.kr0, i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostExecute(Void r5) {
        int i2 = this.f4388;
        Dialog dialog = this.f4392;
        mi1 mi1Var = this.f4390;
        if (i2 == 0) {
            super.onPostExecute(r5);
        } else {
            if (i2 == 1 || i2 != 2) {
                super.onPostExecute(r5);
                mi1Var.dismiss();
                ((mi1) dialog).dismiss();
                return;
            }
            super.onPostExecute(r5);
        }
        mi1Var.dismiss();
    }
}
