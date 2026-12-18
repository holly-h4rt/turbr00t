package acr.browser.lightning.download;

import acr.browser.lightning.app.BrowserApp;
import android.app.Activity;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import com.turbr00t.idm.R;
import i.ei1;
import i.fv1;
import i.li1;
import i.m30;
import i.mi1;
import i.t80;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LightningDownloadListener implements DownloadListener {
    private final Activity mActivity;

    public LightningDownloadListener(Activity activity) {
        BrowserApp.getAppComponent().inject(this);
        this.mActivity = activity;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(final String str, final String str2, final String str3, final String str4, long j) {
        t80.m9254().m9263(this.mActivity, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, new fv1() { // from class: acr.browser.lightning.download.LightningDownloadListener.1
            @Override // i.fv1
            public void onDenied(String str5) {
            }

            @Override // i.fv1
            public void onGranted() {
                new ei1(LightningDownloadListener.this.mActivity).title(URLUtil.guessFileName(str, str3, str4)).content(LightningDownloadListener.this.mActivity.getString(R.string.dialog_download)).positiveText(LightningDownloadListener.this.mActivity.getString(R.string.action_download)).negativeText(LightningDownloadListener.this.mActivity.getString(R.string.action_cancel)).onPositive(new li1() { // from class: acr.browser.lightning.download.LightningDownloadListener.1.1
                    @Override // i.li1
                    public void onClick(mi1 mi1Var, m30 m30Var) {
                        Activity activity = LightningDownloadListener.this.mActivity;
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        DownloadHandler.onDownloadStart(activity, str, str2, str3, str4);
                    }
                }).show();
            }
        });
    }
}
