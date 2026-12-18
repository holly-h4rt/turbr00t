package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.view.JSInterface;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.TextView;
import com.aspsine.multithreaddownload.StringPair;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class mk implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f9669;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f9670;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f9671;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9672;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f9673;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f9674;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f9675;

    public /* synthetic */ mk(BrowserActivity browserActivity, HashSet hashSet, TextView textView, TextView textView2, ArrayList arrayList, TextView textView3) {
        this.f9672 = 0;
        this.f9673 = browserActivity;
        this.f9675 = hashSet;
        this.f9674 = textView;
        this.f9669 = textView2;
        this.f9671 = arrayList;
        this.f9670 = textView3;
    }

    public /* synthetic */ mk(Object obj, Object obj2, Object obj3, Comparable comparable, Object obj4, Object obj5, int i2) {
        this.f9672 = i2;
        this.f9673 = obj;
        this.f9675 = obj2;
        this.f9674 = obj3;
        this.f9669 = comparable;
        this.f9670 = obj4;
        this.f9671 = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f9672;
        Object obj = this.f9671;
        Object obj2 = this.f9670;
        Object obj3 = this.f9669;
        Object obj4 = this.f9674;
        Object obj5 = this.f9675;
        Object obj6 = this.f9673;
        if (i2 == 0) {
            ((BrowserActivity) obj6).lambda$showHideElementFiltersOverlay$103((HashSet) obj5, (TextView) obj4, (TextView) obj3, (ArrayList) obj, (TextView) obj2);
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((JSInterface) obj6).lambda$selectStartPageTileIcon$18((Context) obj5, (String) obj4, (Uri) obj3, (LightningView) obj2, (Activity) obj);
                return;
            }
            lz2 lz2Var = (lz2) obj6;
            String str = (String) obj5;
            xm xmVar = (xm) obj4;
            String str2 = (String) obj3;
            String str3 = (String) obj2;
            String str4 = (String) obj;
            if (lz2Var.f9265.remove(str, xmVar)) {
                lz2Var.O.remove(str);
                xmVar.cancel();
                lz2Var.m7133(str2, str3, "readystatechange", 0, "Request timeout", "", "", 4, 0, false, 0L, 0L, null, str4, null);
                lz2Var.m7133(str2, str3, "timeout", 0, "Request timeout", "", "", 4, 1, false, 0L, 0L, null, str4, null);
                lz2Var.m7133(str2, str3, "loadend", 0, "Request timeout", "", "", 4, 0, false, 0L, 0L, null, str4, null);
                return;
            }
            return;
        }
        i50 i50Var = (i50) obj6;
        AtomicReference atomicReference = (AtomicReference) obj5;
        StringBuilder sb = (StringBuilder) obj4;
        String str5 = (String) obj3;
        AdBlock adBlock = (AdBlock) obj2;
        WebView webView = (WebView) obj;
        try {
            if (atomicReference.get() == null || !sb.toString().equals(str5)) {
                atomicReference.set(rz0.m8981(adBlock, str5, 0, i50Var.f7026));
                sb.setLength(0);
                sb.append(str5);
            }
            if (atomicReference.get() != null) {
                if (!TextUtils.isEmpty(((StringPair) atomicReference.get()).getKey())) {
                    rz0.m8940(webView, ((StringPair) atomicReference.get()).getKey(), null);
                }
                if (TextUtils.isEmpty(((StringPair) atomicReference.get()).getVal())) {
                    return;
                }
                rz0.m8940(webView, ((StringPair) atomicReference.get()).getVal(), null);
            }
        } catch (Throwable unused) {
        }
    }
}
