package i;

import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ke1 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f8364;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f8365;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f8366;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public LinkedHashMap f8367;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final StringBuilder f8368 = new StringBuilder();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ va3 f8369;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f8370;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ ExecutorService f8371;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f8372;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ xd1 f8373;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f8374;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f8375;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f8376;

    public ke1(MainActivity mainActivity, va3 va3Var, DownloadInfo downloadInfo, AtomicReference atomicReference, mi1 mi1Var, AtomicReference atomicReference2, MaterialEditText materialEditText, xd1 xd1Var, ExecutorService executorService, CheckBox checkBox) {
        this.f8374 = mainActivity;
        this.f8369 = va3Var;
        this.f8364 = downloadInfo;
        this.f8365 = atomicReference;
        this.f8366 = mi1Var;
        this.f8375 = atomicReference2;
        this.f8376 = materialEditText;
        this.f8373 = xd1Var;
        this.f8371 = executorService;
        this.f8372 = checkBox;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0086 A[Catch: all -> 0x0095, TRY_LEAVE, TryCatch #0 {all -> 0x0095, blocks: (B:3:0x0001, B:6:0x000b, B:8:0x000f, B:10:0x0013, B:12:0x0086, B:16:0x001c, B:18:0x0020, B:20:0x0029, B:23:0x0032, B:24:0x0043, B:26:0x0047, B:28:0x004d, B:30:0x005d, B:31:0x003b), top: B:2:0x0001 }] */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        va3 va3Var;
        va3 va3Var2;
        AtomicReference atomicReference;
        DownloadInfo downloadInfo;
        ak0 ak0Var;
        try {
            va3Var = this.f8369;
            va3Var2 = va3.REDDIT;
            atomicReference = this.f8365;
            downloadInfo = this.f8364;
        } catch (Throwable unused) {
        }
        if (va3Var != va3Var2 && va3Var != va3.TIKTOK) {
            if (va3Var == va3.PINTEREST) {
                ak0Var = d43.m4600(atomicReference, downloadInfo.getUri());
            } else {
                if (va3Var == va3.GOOGLE_APP_IMAGE) {
                    ak0Var = d43.m4527(atomicReference, downloadInfo.getUri());
                }
                ak0Var = null;
            }
            if (ak0Var != null) {
            }
            return null;
        }
        this.f8370 = R.string.slide_number_x;
        StringBuilder sb = this.f8368;
        LinkedHashMap m4640 = va3Var == va3Var2 ? d43.m4640(downloadInfo.getUri(), atomicReference, sb) : d43.m4657(downloadInfo.getUri(), atomicReference, sb);
        this.f8367 = m4640;
        if (m4640 != null && m4640.size() > 0) {
            downloadInfo.setReferer(downloadInfo.getUri());
            if (this.f8367.size() == 1) {
                ak0 ak0Var2 = new ak0((String) this.f8367.keySet().iterator().next(), downloadInfo.getUri(), sb.toString());
                this.f8367.clear();
                this.f8367 = null;
                ak0Var = ak0Var2;
                if (ak0Var != null) {
                    downloadInfo.setUri(ak0Var.f2764);
                    downloadInfo.setReferer(ak0Var.f2763);
                    downloadInfo.setNameTitle(ak0Var.f2765);
                }
                return null;
            }
        }
        ak0Var = null;
        if (ak0Var != null) {
        }
        return null;
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        mi1 mi1Var = this.f8366;
        if (mi1Var.m7289()) {
            return;
        }
        MainActivity mainActivity = this.f8374;
        if (mainActivity.isFinishing() || mainActivity.isDestroyed()) {
            return;
        }
        AtomicReference atomicReference = this.f8375;
        if (atomicReference.get() != null) {
            ((pu) atomicReference.get()).m8258();
        }
        MaterialEditText materialEditText = this.f8376;
        int length = materialEditText.length();
        DownloadInfo downloadInfo = this.f8364;
        if (length == 0) {
            materialEditText.setTextProgrammatically(downloadInfo.getReferer());
        }
        LinkedHashMap linkedHashMap = this.f8367;
        StringBuilder sb = this.f8368;
        if (linkedHashMap != null && linkedHashMap.size() != 0) {
            new MultiPostSocialMediaDownloadDialog(downloadInfo.getReferer(), this.f8369, this.f8372.isChecked(), mainActivity).showDialog(mainActivity, this.f8367, this.f8370, d43.m4429(downloadInfo.getNameTitle(), sb));
            return;
        }
        pu puVar = new pu(mainActivity, null, downloadInfo.getUri(), downloadInfo.getDir(), downloadInfo.getFinished(), downloadInfo.getUser(), downloadInfo.getPass(), this.f8373, downloadInfo.getUserAgent(), downloadInfo.getCookies(), true, downloadInfo.isProxy(), downloadInfo.getReferer(), downloadInfo.getRefererOriginal(), downloadInfo.isWifiOnly(), d43.m4429(downloadInfo.getNameTitle(), sb), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
        atomicReference.set(puVar);
        try {
            this.f8371.execute(puVar);
        } catch (Throwable th) {
            if (mi1Var.m7289()) {
                return;
            }
            d43.m4315(mainActivity.getApplicationContext(), th.getMessage(), 1);
        }
    }
}
