package acr.browser.lightning.download;

import acr.browser.lightning.utils.Utils;
import android.app.Activity;
import android.app.DownloadManager;
import android.os.Environment;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import com.turbr00t.idm.R;
import i.d43;
import i.e10;
import i.om2;
import i.sb2;
import i.w52;
import i.z42;
import java.io.IOException;
import java.net.URL;
import org.jsoup.helper.HttpConnection;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FetchUrlMimeType extends Thread {
    private static final String TAG = "FetchUrlMimeType";
    private final Activity mContext;
    private final String mCookies;
    private final DownloadManager.Request mRequest;
    private final String mUri;
    private final boolean mUseProxy;
    private final String mUserAgent;

    public FetchUrlMimeType(Activity activity, DownloadManager.Request request, String str, String str2, String str3, boolean z) {
        this.mContext = activity;
        this.mRequest = request;
        this.mUri = str;
        this.mCookies = str2;
        this.mUserAgent = str3;
        this.mUseProxy = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runUsingOkHttp$0(String str) {
        Utils.showSnackbar(this.mContext, this.mContext.getString(R.string.download_pending) + ' ' + str);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void runUsingOkHttp() {
        w52 w52Var;
        String str;
        String str2;
        final String str3;
        sb2 m5045;
        Runnable runnable;
        String mimeTypeFromExtension;
        w52 w52Var2 = null;
        String str4 = null;
        try {
            URL url = new URL(this.mUri);
            z42 z42Var = new z42();
            z42Var.m10302(url);
            String str5 = this.mCookies;
            if (str5 != null && !str5.isEmpty()) {
                z42Var.m10306("Cookie", this.mCookies);
                d43.m4308(url, z42Var, this.mUserAgent);
            }
            w52Var = d43.m4589(this.mUseProxy).mo8060(z42Var.m10313()).execute();
            try {
                try {
                    if (w52Var.mo8329()) {
                        str = w52Var.header(HttpConnection.CONTENT_TYPE);
                        if (str != null) {
                            try {
                                int indexOf = str.indexOf(59);
                                if (indexOf != -1) {
                                    str = str.substring(0, indexOf);
                                }
                            } catch (IOException | IllegalArgumentException unused) {
                                d43.m4387(w52Var);
                                String str6 = str;
                                str2 = null;
                                str4 = str6;
                                if (str4 == null) {
                                }
                                ((DownloadManager) this.mContext.getSystemService("download")).enqueue(this.mRequest);
                                ((om2) e10.m5045()).execute(new Runnable() { // from class: acr.browser.lightning.download.a
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        FetchUrlMimeType.this.lambda$runUsingOkHttp$0(str3);
                                    }
                                });
                            }
                        } else {
                            str = null;
                        }
                        String header = w52Var.header("Content-Disposition");
                        String str7 = str;
                        str2 = header != null ? header : null;
                        str4 = str7;
                    } else {
                        str2 = null;
                    }
                    d43.m4387(w52Var);
                } catch (Throwable th) {
                    th = th;
                    w52Var2 = w52Var;
                    d43.m4387(w52Var2);
                    throw th;
                }
            } catch (IOException | IllegalArgumentException unused2) {
                str = null;
            }
        } catch (IOException | IllegalArgumentException unused3) {
            w52Var = null;
            str = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (str4 == null) {
            if ((str4.equalsIgnoreCase("text/plain") || str4.equalsIgnoreCase("application/octet-stream")) && (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(DownloadHandler.guessFileExtension(this.mUri))) != null) {
                this.mRequest.setMimeType(mimeTypeFromExtension);
            }
            str3 = URLUtil.guessFileName(this.mUri, str2, str4);
            this.mRequest.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str3);
        } else {
            str3 = "";
        }
        try {
            ((DownloadManager) this.mContext.getSystemService("download")).enqueue(this.mRequest);
        } catch (IllegalArgumentException unused4) {
            m5045 = e10.m5045();
            runnable = new Runnable() { // from class: acr.browser.lightning.download.FetchUrlMimeType.1
                @Override // java.lang.Runnable
                public void run() {
                    Utils.showSnackbar(FetchUrlMimeType.this.mContext, R.string.cannot_download);
                }
            };
            ((om2) m5045).execute(runnable);
            ((om2) e10.m5045()).execute(new Runnable() { // from class: acr.browser.lightning.download.a
                @Override // java.lang.Runnable
                public final void run() {
                    FetchUrlMimeType.this.lambda$runUsingOkHttp$0(str3);
                }
            });
        } catch (SecurityException unused5) {
            m5045 = e10.m5045();
            runnable = new Runnable() { // from class: acr.browser.lightning.download.FetchUrlMimeType.2
                @Override // java.lang.Runnable
                public void run() {
                    Utils.showSnackbar(FetchUrlMimeType.this.mContext, R.string.problem_location_download);
                }
            };
            ((om2) m5045).execute(runnable);
            ((om2) e10.m5045()).execute(new Runnable() { // from class: acr.browser.lightning.download.a
                @Override // java.lang.Runnable
                public final void run() {
                    FetchUrlMimeType.this.lambda$runUsingOkHttp$0(str3);
                }
            });
        }
        ((om2) e10.m5045()).execute(new Runnable() { // from class: acr.browser.lightning.download.a
            @Override // java.lang.Runnable
            public final void run() {
                FetchUrlMimeType.this.lambda$runUsingOkHttp$0(str3);
            }
        });
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        runUsingOkHttp();
    }
}
