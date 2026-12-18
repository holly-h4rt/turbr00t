package i;

import acr.browser.lightning.view.DismissListener;
import acr.browser.lightning.view.PinchWebview;
import android.content.DialogInterface;
import android.webkit.WebView;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f50 extends DismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5396;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f5397;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f5398;

    public /* synthetic */ f50(int i2, Object obj, Object obj2) {
        this.f5396 = i2;
        this.f5397 = obj;
        this.f5398 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f A[LOOP:0: B:23:0x0079->B:25:0x007f, LOOP_END] */
    @Override // acr.browser.lightning.view.DismissListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDialogDismiss(DialogInterface dialogInterface) {
        p7 m8078;
        Runnable runnable;
        Iterator it;
        int i2 = this.f5396;
        Object obj = this.f5397;
        if (i2 == 0) {
            PinchWebview pinchWebview = (PinchWebview) obj;
            try {
                pinchWebview.stopLoading();
                pinchWebview.onPause();
                pinchWebview.clearHistory();
                pinchWebview.setVisibility(8);
                pinchWebview.removeAllViews();
                pinchWebview.destroyDrawingCache();
                pinchWebview.destroy();
                pinchWebview.destroy2();
            } catch (Throwable unused) {
            }
            try {
                ((ExecutorService) this.f5398).shutdown();
                return;
            } catch (Throwable unused2) {
                return;
            }
        }
        char c = 1;
        if (i2 == 1) {
            WebView webView = (WebView) obj;
            try {
                webView.stopLoading();
                webView.onPause();
                webView.clearHistory();
                webView.setVisibility(8);
                webView.removeAllViews();
                webView.destroyDrawingCache();
                webView.destroy();
            } catch (Throwable unused3) {
            }
            Runnable runnable2 = (Runnable) this.f5398;
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            return;
        }
        x12 x12Var = (x12) obj;
        final int i3 = 0;
        int i4 = ((int[]) this.f5398)[0];
        lz2 lz2Var = (lz2) x12Var.f16023;
        final yy2 yy2Var = (yy2) x12Var.f16024;
        if (lz2Var.f9247 == yy2Var) {
            lz2Var.f9247 = null;
            lz2Var.f9239 = null;
        }
        if (!lz2Var.f9250 && yy2Var.f17031 == lz2Var.f9260.get()) {
            final k13 m6389 = k13.m6389(lz2Var.f9252);
            if (i4 == 2) {
                m8078 = p7.m8078();
                runnable = new Runnable() { // from class: i.py2
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i5 = i3;
                        yy2 yy2Var2 = yy2Var;
                        k13 k13Var = m6389;
                        if (i5 != 0) {
                            k13Var.m6444(yy2Var2.f17034, yy2Var2.f17033);
                        } else {
                            k13Var.m6411(yy2Var2.f17034, yy2Var2.f17033);
                        }
                    }
                };
            } else {
                if (i4 == 0) {
                    m8078 = p7.m8078();
                    final char c2 = c == true ? 1 : 0;
                    runnable = new Runnable() { // from class: i.py2
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i5 = c2;
                            yy2 yy2Var2 = yy2Var;
                            k13 k13Var = m6389;
                            if (i5 != 0) {
                                k13Var.m6444(yy2Var2.f17034, yy2Var2.f17033);
                            } else {
                                k13Var.m6411(yy2Var2.f17034, yy2Var2.f17033);
                            }
                        }
                    };
                }
                if (lz2Var.f9246.size() >= 64) {
                    lz2Var.f9246.clear();
                }
                lz2Var.f9246.put(yy2Var.f17035, Boolean.valueOf(i4 != 0));
                it = lz2Var.m7141(yy2Var).iterator();
                while (it.hasNext()) {
                    ((cz2) it.next()).f3950.run();
                }
            }
            m8078.m8121(runnable);
            if (lz2Var.f9246.size() >= 64) {
            }
            lz2Var.f9246.put(yy2Var.f17035, Boolean.valueOf(i4 != 0));
            it = lz2Var.m7141(yy2Var).iterator();
            while (it.hasNext()) {
            }
        }
        lz2Var.m7128();
    }
}
