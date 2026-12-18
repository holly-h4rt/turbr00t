package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.dialog.BrowserDialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.webkit.WebView;
import carbon.widget.CheckBox;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class ek implements DialogInterface.OnDismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5068;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f5069;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f5070;

    public /* synthetic */ ek(int i2, Object obj, Object obj2) {
        this.f5068 = i2;
        this.f5069 = obj;
        this.f5070 = obj2;
    }

    public /* synthetic */ ek(AtomicReference atomicReference, Runnable runnable) {
        this.f5068 = 3;
        this.f5070 = atomicReference;
        this.f5069 = runnable;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.f5068;
        Object obj = this.f5070;
        Object obj2 = this.f5069;
        if (i2 == 0) {
            ((BrowserActivity) obj2).lambda$addPageToHomeScreen$125((AtomicReference) obj, dialogInterface);
            return;
        }
        if (i2 == 1) {
            ((BrowserActivity) obj2).lambda$showDownloadDialogList$56((CheckBox) obj, dialogInterface);
            return;
        }
        if (i2 == 2) {
            BrowserDialog.lambda$showEditText$5((AtomicBoolean) obj2, (BrowserDialog.EditorListener) obj, dialogInterface);
            return;
        }
        if (i2 == 3) {
            Runnable runnable = (Runnable) obj2;
            idm.internet.download.manager.a.O((Bitmap) ((AtomicReference) obj).getAndSet(null));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        WebView webView = (WebView) obj2;
        WebView webView2 = (WebView) obj;
        try {
            webView.stopLoading();
            webView.onPause();
            webView.clearHistory();
            webView.setVisibility(8);
            webView.removeAllViews();
            webView.destroyDrawingCache();
            webView.destroy();
        } catch (Throwable unused) {
        }
        try {
            webView2.stopLoading();
            webView2.onPause();
            webView2.clearHistory();
            webView2.setVisibility(8);
            webView2.removeAllViews();
            webView2.destroyDrawingCache();
            webView2.destroy();
        } catch (Throwable unused2) {
        }
    }
}
