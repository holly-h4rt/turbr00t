package i;

import acr.browser.lightning.utils.AdBlock;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aspsine.multithreaddownload.StringPair;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i50 extends WebChromeClient {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ ExecutorService f7020;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ AdBlock f7021;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f7022;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ MaterialProgressBar f7023;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ SwipeRefreshLayout f7024;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f7025;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f7026 = rz0.m8994(10);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f7027;

    public i50(AtomicBoolean atomicBoolean, AtomicReference atomicReference, StringBuilder sb, ExecutorService executorService, AdBlock adBlock, MaterialProgressBar materialProgressBar, SwipeRefreshLayout swipeRefreshLayout) {
        this.f7025 = atomicBoolean;
        this.f7027 = atomicReference;
        this.f7022 = sb;
        this.f7020 = executorService;
        this.f7021 = adBlock;
        this.f7023 = materialProgressBar;
        this.f7024 = swipeRefreshLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // android.webkit.WebChromeClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onProgressChanged(WebView webView, int i2) {
        i50 i50Var;
        String url;
        AtomicReference atomicReference = this.f7027;
        super.onProgressChanged(webView, i2);
        try {
            url = webView.getUrl();
            rz0.m8942(webView, d43.m4508(url), null, null);
        } catch (Throwable unused) {
        }
        if (this.f7025.get()) {
            Object obj = atomicReference.get();
            StringBuilder sb = this.f7022;
            if (obj == null || !sb.toString().equals(url)) {
                i50Var = this;
                try {
                    this.f7020.execute(new mk(i50Var, atomicReference, sb, url, this.f7021, webView, 1));
                } catch (Throwable unused2) {
                }
                if (i2 < 100) {
                    try {
                        i50Var.f7023.setVisibility(8);
                    } catch (Exception unused3) {
                    }
                    try {
                        i50Var.f7024.setRefreshing(false);
                        return;
                    } catch (Throwable unused4) {
                        return;
                    }
                }
                return;
            }
            if (atomicReference.get() != null) {
                if (!TextUtils.isEmpty(((StringPair) atomicReference.get()).getKey())) {
                    rz0.m8940(webView, ((StringPair) atomicReference.get()).getKey(), null);
                }
                if (!TextUtils.isEmpty(((StringPair) atomicReference.get()).getVal())) {
                    rz0.m8940(webView, ((StringPair) atomicReference.get()).getVal(), null);
                }
            }
        }
        i50Var = this;
        if (i2 < 100) {
        }
    }
}
