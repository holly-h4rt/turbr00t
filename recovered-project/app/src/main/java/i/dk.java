package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.ShortcutMenuStripSettingsActivity;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.ImageView;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.turbr00t.idm.R;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class dk implements DialogInterface.OnShowListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f4502;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f4503;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4504 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f4505;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f4506;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f4507;

    public /* synthetic */ dk(BrowserActivity browserActivity, int i2, AtomicReference atomicReference, ImageView imageView, LightningView lightningView) {
        this.f4507 = browserActivity;
        this.f4505 = i2;
        this.f4506 = atomicReference;
        this.f4502 = imageView;
        this.f4503 = lightningView;
    }

    public /* synthetic */ dk(ShortcutMenuStripSettingsActivity.ShortcutAdapter shortcutAdapter, int i2, MenuStripInfo menuStripInfo, AtomicReference atomicReference, ImageView imageView) {
        this.f4507 = shortcutAdapter;
        this.f4505 = i2;
        this.f4503 = menuStripInfo;
        this.f4506 = atomicReference;
        this.f4502 = imageView;
    }

    public /* synthetic */ dk(WebView webView, WebView webView2, String str, Activity activity, int i2) {
        this.f4507 = webView;
        this.f4506 = webView2;
        this.f4502 = str;
        this.f4503 = activity;
        this.f4505 = i2;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        StringBuilder sb;
        String str;
        int i2 = this.f4504;
        Object obj = this.f4502;
        Object obj2 = this.f4506;
        Object obj3 = this.f4503;
        Object obj4 = this.f4507;
        if (i2 == 0) {
            ((BrowserActivity) obj4).lambda$addPageToHomeScreen$124(this.f4505, (AtomicReference) obj2, (ImageView) obj, (LightningView) obj3, dialogInterface);
            return;
        }
        if (i2 != 1) {
            ((ShortcutMenuStripSettingsActivity.ShortcutAdapter) obj4).lambda$showSelectionDialog$18(this.f4505, (MenuStripInfo) obj3, (AtomicReference) obj2, (ImageView) obj, dialogInterface);
            return;
        }
        WebView webView = (WebView) obj4;
        WebView webView2 = (WebView) obj2;
        String str2 = (String) obj;
        Activity activity = (Activity) obj3;
        webView.setWebViewClient(new u50(webView, 0));
        webView2.setWebViewClient(new u50(webView2, 1));
        boolean isEmpty = TextUtils.isEmpty(str2);
        int i3 = this.f4505;
        if (isEmpty) {
            webView.loadData("<!DOCTYPE html><html><body>" + activity.getString(R.string.title_text_size) + " - " + activity.getString(R.string.agent_default) + "</body></html>", "text/html", null);
            sb = new StringBuilder("<!DOCTYPE html><html><body>");
            sb.append(activity.getString(R.string.title_text_size));
            sb.append(" - ");
            sb.append(i3);
            str = "%</body></html>";
        } else {
            StringBuilder m9758 = vs1.m9758("<!DOCTYPE html><html><body><span style='color:", str2, ";'>");
            m9758.append(activity.getString(R.string.title_text_size));
            m9758.append(" - ");
            m9758.append(activity.getString(R.string.agent_default));
            m9758.append("</span></body></html>");
            webView.loadData(m9758.toString(), "text/html", null);
            sb = vs1.m9758("<!DOCTYPE html><html><body><span style='color:", str2, ";'>");
            sb.append(activity.getString(R.string.title_text_size));
            sb.append(" - ");
            sb.append(i3);
            str = "%</span></body></html>";
        }
        sb.append(str);
        webView2.loadData(sb.toString(), "text/html", null);
    }
}
