package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.view.View;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class yf1 implements li1, di1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16743;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f16744;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f16745;

    public /* synthetic */ yf1(MainActivity.a aVar, DownloadInfo downloadInfo, int i2) {
        this.f16743 = i2;
        this.f16744 = aVar;
        this.f16745 = downloadInfo;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f16743;
        DownloadInfo downloadInfo = this.f16745;
        MainActivity.a aVar = this.f16744;
        if (i2 != 0) {
            if (i2 == 1) {
                try {
                    if (mi1Var.f9660.getText().toString().trim().length() > 0) {
                        downloadInfo.setUri(mi1Var.f9660.getText().toString().trim()).setState(0);
                        t80.m9252().m9257().m7425(downloadInfo);
                    }
                } catch (Exception e) {
                    d43.m4315(aVar.getActivity(), e.getMessage(), 1);
                }
            } else {
                if (i2 != 2) {
                    try {
                        d43.m4234(aVar.getActivity(), downloadInfo);
                        return;
                    } catch (Exception e2) {
                        d43.m4315(aVar.getActivity(), e2.getMessage(), 1);
                        return;
                    }
                }
                String m9734 = vs1.m9734(mi1Var.f9660);
                if (m9734.length() <= 0 || !d43.m4277(m9734)) {
                    mi1Var.f9660.setError(aVar.getString(R.string.please_enter_valid_x, aVar.getString(R.string.referrer_page_link).toLowerCase(aVar.getResources().getConfiguration().locale)));
                    return;
                }
                if (downloadInfo.getUseReferer() <= 0 || !d43.m4273(m9734, downloadInfo.getRefererAny())) {
                    downloadInfo.setUseReferer(1);
                }
                downloadInfo.setReferer(m9734).setRefererOriginal("");
                t80.m9252().m9257().m7425(downloadInfo);
            }
        } else if (mi1Var.f9660.getText().toString().trim().length() > 0) {
            MaterialEditText materialEditText = mi1Var.f9660;
            int i3 = MainActivity.f17890;
            String trimmedText = MyAppCompatActivity.getTrimmedText(materialEditText);
            downloadInfo.setUri(trimmedText);
            downloadInfo.setInitialUrl(trimmedText);
            d43.m4227(downloadInfo);
            t80.m9252().m9257().m7425(downloadInfo);
            DownloadService.m10560(aVar.getActivity().getApplicationContext(), downloadInfo, false);
        }
        mi1Var.dismiss();
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ */
    public void mo2112(mi1 mi1Var, View view) {
        this.f16744.m10812(this.f16745, true);
    }
}
