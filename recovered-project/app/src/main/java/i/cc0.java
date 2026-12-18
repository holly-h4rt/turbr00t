package i;

import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cc0 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f3641;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f3642;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ String f3643;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public LinkedHashMap f3644;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final StringBuilder f3645 = new StringBuilder();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ va3 f3646;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f3647;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ ExecutorService f3648;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f3649;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ ib0 f3650;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f3651;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ Downloader f3652;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f3653;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f3654;

    public cc0(Downloader downloader, va3 va3Var, DownloadInfo downloadInfo, AtomicReference atomicReference, String str, AtomicReference atomicReference2, MaterialEditText materialEditText, ib0 ib0Var, ExecutorService executorService, mi1 mi1Var, CheckBox checkBox) {
        this.f3652 = downloader;
        this.f3646 = va3Var;
        this.f3641 = downloadInfo;
        this.f3642 = atomicReference;
        this.f3643 = str;
        this.f3653 = atomicReference2;
        this.f3654 = materialEditText;
        this.f3650 = ib0Var;
        this.f3648 = executorService;
        this.f3649 = mi1Var;
        this.f3651 = checkBox;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        ak0 m4600;
        StringBuilder sb = this.f3645;
        try {
            va3 va3Var = this.f3646;
            va3 va3Var2 = va3.REDDIT;
            AtomicReference atomicReference = this.f3642;
            DownloadInfo downloadInfo = this.f3641;
            if (va3Var == va3Var2) {
                this.f3647 = R.string.slide_number_x;
                LinkedHashMap m4640 = d43.m4640(downloadInfo.getUri(), atomicReference, sb);
                this.f3644 = m4640;
                if (m4640 == null || m4640.size() <= 0 || this.f3644.size() != 1) {
                    m4600 = null;
                } else {
                    m4600 = new ak0((String) this.f3644.keySet().iterator().next(), downloadInfo.getUri(), sb.toString());
                    this.f3644.clear();
                    this.f3644 = null;
                }
            } else {
                m4600 = va3Var == va3.PINTEREST ? d43.m4600(atomicReference, downloadInfo.getUri()) : va3Var == va3.GOOGLE_APP_IMAGE ? d43.m4527(atomicReference, downloadInfo.getUri()) : d43.m4654(atomicReference, downloadInfo.getUri());
            }
            if (m4600 != null) {
                downloadInfo.setUri(m4600.f2764);
                downloadInfo.setReferer(m4600.f2763);
                downloadInfo.setNameTitle(d43.m4429(m4600.f2765, this.f3643));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        AtomicReference atomicReference = this.f3653;
        if (atomicReference.get() != null) {
            ((pu) atomicReference.get()).m8258();
        }
        MaterialEditText materialEditText = this.f3654;
        int length = materialEditText.length();
        DownloadInfo downloadInfo = this.f3641;
        if (length == 0) {
            materialEditText.setTextProgrammatically(downloadInfo.getReferer());
        }
        LinkedHashMap linkedHashMap = this.f3644;
        StringBuilder sb = this.f3645;
        Downloader downloader = this.f3652;
        if (linkedHashMap != null && linkedHashMap.size() != 0) {
            new MultiPostSocialMediaDownloadDialog(downloadInfo.getReferer(), this.f3646, this.f3651.isChecked(), downloader).showDialog(downloader, this.f3644, this.f3647, sb.toString());
            return;
        }
        pu puVar = new pu(downloader, null, downloadInfo.getUri(), downloadInfo.getDir(), downloadInfo.getFinished(), downloadInfo.getUser(), downloadInfo.getPass(), this.f3650, downloadInfo.getUserAgent(), downloadInfo.getCookies(), true, downloadInfo.isProxy(), downloadInfo.getReferer(), downloadInfo.getRefererOriginal(), downloadInfo.isWifiOnly(), d43.m4429(downloadInfo.getNameTitle(), sb), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
        atomicReference.set(puVar);
        try {
            this.f3648.execute(puVar);
        } catch (Throwable th) {
            if (this.f3649.m7289()) {
                return;
            }
            d43.m4315(downloader.getApplicationContext(), th.getMessage(), 1);
        }
    }
}
