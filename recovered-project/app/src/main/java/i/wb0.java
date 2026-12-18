package i;

import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wb0 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ va3 f15689;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ li1 f15690;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public LinkedHashMap f15692;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f15693;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15691 = 0;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final StringBuilder f15694 = new StringBuilder();

    public wb0(bc0 bc0Var, va3 va3Var) {
        this.f15690 = bc0Var;
        this.f15689 = va3Var;
    }

    public wb0(je1 je1Var, va3 va3Var) {
        this.f15690 = je1Var;
        this.f15689 = va3Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        ak0 m4600;
        ak0 ak0Var;
        int i2 = this.f15691;
        va3 va3Var = this.f15689;
        li1 li1Var = this.f15690;
        StringBuilder sb = this.f15694;
        try {
            if (i2 != 0) {
                je1 je1Var = (je1) li1Var;
                AtomicReference atomicReference = je1Var.f7772;
                DownloadInfo downloadInfo = je1Var.f7734;
                va3 va3Var2 = va3.REDDIT;
                if (va3Var == va3Var2 || va3Var == va3.TIKTOK) {
                    this.f15693 = R.string.slide_number_x;
                    LinkedHashMap m4640 = va3Var == va3Var2 ? d43.m4640(downloadInfo.getUri(), atomicReference, sb) : d43.m4657(downloadInfo.getUri(), atomicReference, sb);
                    this.f15692 = m4640;
                    if (m4640 != null && m4640.size() > 0) {
                        downloadInfo.setReferer(downloadInfo.getUri());
                        if (this.f15692.size() == 1) {
                            ak0 ak0Var2 = new ak0((String) this.f15692.keySet().iterator().next(), downloadInfo.getUri(), sb.toString());
                            this.f15692.clear();
                            this.f15692 = null;
                            ak0Var = ak0Var2;
                        }
                    }
                    ak0Var = null;
                } else if (va3Var == va3.PINTEREST) {
                    ak0Var = d43.m4600(atomicReference, downloadInfo.getUri());
                } else {
                    if (va3Var == va3.GOOGLE_APP_IMAGE) {
                        ak0Var = d43.m4527(atomicReference, downloadInfo.getUri());
                    }
                    ak0Var = null;
                }
                if (ak0Var != null) {
                    downloadInfo.setUri(ak0Var.f2764);
                    downloadInfo.setReferer(ak0Var.f2763);
                    downloadInfo.setNameTitle(ak0Var.f2765);
                    return null;
                }
            } else {
                bc0 bc0Var = (bc0) li1Var;
                AtomicReference atomicReference2 = bc0Var.f3129;
                DownloadInfo downloadInfo2 = bc0Var.f3128;
                if (va3Var == va3.REDDIT) {
                    this.f15693 = R.string.slide_number_x;
                    LinkedHashMap m46402 = d43.m4640(downloadInfo2.getUri(), atomicReference2, sb);
                    this.f15692 = m46402;
                    if (m46402 == null || m46402.size() <= 0 || this.f15692.size() != 1) {
                        m4600 = null;
                    } else {
                        m4600 = new ak0((String) this.f15692.keySet().iterator().next(), downloadInfo2.getUri(), sb.toString());
                        this.f15692.clear();
                        this.f15692 = null;
                    }
                } else {
                    m4600 = va3Var == va3.PINTEREST ? d43.m4600(atomicReference2, downloadInfo2.getUri()) : va3Var == va3.GOOGLE_APP_IMAGE ? d43.m4527(atomicReference2, downloadInfo2.getUri()) : d43.m4654(atomicReference2, downloadInfo2.getUri());
                }
                if (m4600 != null) {
                    downloadInfo2.setUri(m4600.f2764);
                    downloadInfo2.setReferer(m4600.f2763);
                    downloadInfo2.setNameTitle(d43.m4429(m4600.f2765, bc0Var.f3161));
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        Context applicationContext;
        int i2 = this.f15691;
        va3 va3Var = this.f15689;
        li1 li1Var = this.f15690;
        StringBuilder sb = this.f15694;
        if (i2 != 0) {
            je1 je1Var = (je1) li1Var;
            mi1 mi1Var = je1Var.f7753;
            MaterialEditText materialEditText = je1Var.f7749;
            AtomicReference atomicReference = je1Var.f7767;
            MainActivity mainActivity = je1Var.f7775;
            DownloadInfo downloadInfo = je1Var.f7734;
            if (mi1Var.m7289() || mainActivity.isFinishing() || mainActivity.isDestroyed()) {
                return;
            }
            if (atomicReference.get() != null) {
                ((pu) atomicReference.get()).m8258();
            }
            if (materialEditText.length() == 0) {
                materialEditText.setTextProgrammatically(downloadInfo.getReferer());
            }
            LinkedHashMap linkedHashMap = this.f15692;
            if (linkedHashMap != null && linkedHashMap.size() != 0) {
                new MultiPostSocialMediaDownloadDialog(downloadInfo.getReferer(), va3Var, je1Var.f7754.isChecked(), mainActivity).showDialog(mainActivity, this.f15692, this.f15693, d43.m4429(downloadInfo.getNameTitle(), sb));
                return;
            }
            pu puVar = new pu(mainActivity, null, downloadInfo.getUri(), downloadInfo.getDir(), downloadInfo.getFinished(), downloadInfo.getUser(), downloadInfo.getPass(), je1Var.f7768, downloadInfo.getUserAgent(), downloadInfo.getCookies(), true, downloadInfo.isProxy(), downloadInfo.getReferer(), downloadInfo.getRefererOriginal(), downloadInfo.isWifiOnly(), d43.m4429(downloadInfo.getNameTitle(), sb), downloadInfo.getUseReferer(), downloadInfo.getAdditionalHeadersMap());
            atomicReference.set(puVar);
            try {
                je1Var.f7751.execute(puVar);
                return;
            } catch (Throwable th) {
                th = th;
                if (mi1Var.m7289()) {
                    return;
                } else {
                    applicationContext = mainActivity.getApplicationContext();
                }
            }
        } else {
            bc0 bc0Var = (bc0) li1Var;
            AtomicReference atomicReference2 = bc0Var.f3160;
            MaterialEditText materialEditText2 = bc0Var.f3124;
            Downloader downloader = bc0Var.f3147;
            DownloadInfo downloadInfo2 = bc0Var.f3128;
            if (atomicReference2.get() != null) {
                ((pu) atomicReference2.get()).m8258();
            }
            if (materialEditText2.length() == 0) {
                materialEditText2.setTextProgrammatically(downloadInfo2.getReferer());
            }
            LinkedHashMap linkedHashMap2 = this.f15692;
            if (linkedHashMap2 != null && linkedHashMap2.size() != 0) {
                new MultiPostSocialMediaDownloadDialog(downloadInfo2.getReferer(), va3Var, bc0Var.f3156.isChecked(), downloader).showDialog(downloader, this.f15692, this.f15693, sb.toString());
                return;
            }
            pu puVar2 = new pu(downloader, null, downloadInfo2.getUri(), downloadInfo2.getDir(), downloadInfo2.getFinished(), downloadInfo2.getUser(), downloadInfo2.getPass(), bc0Var.f3155, downloadInfo2.getUserAgent(), downloadInfo2.getCookies(), true, downloadInfo2.isProxy(), downloadInfo2.getReferer(), downloadInfo2.getRefererOriginal(), downloadInfo2.isWifiOnly(), d43.m4429(downloadInfo2.getNameTitle(), sb), downloadInfo2.getUseReferer(), downloadInfo2.getAdditionalHeadersMap());
            atomicReference2.set(puVar2);
            try {
                bc0Var.f3144.execute(puVar2);
                return;
            } catch (Throwable th2) {
                th = th2;
                if (bc0Var.f3138.m7289()) {
                    return;
                } else {
                    applicationContext = downloader.getApplicationContext();
                }
            }
        }
        d43.m4315(applicationContext, th.getMessage(), 1);
    }
}
