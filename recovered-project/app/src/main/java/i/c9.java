package i;

import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebArchive;
import idm.internet.download.manager.Archive;
import java.util.ArrayList;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class c9 implements n9 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Archive f3607;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f3608;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ WebArchive f3609;

    public /* synthetic */ c9(Archive archive, WebArchive webArchive, int i2) {
        this.f3608 = i2;
        this.f3607 = archive;
        this.f3609 = webArchive;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f3608;
        WebArchive webArchive = this.f3609;
        Archive archive = this.f3607;
        int i3 = 1;
        int i4 = 0;
        if (i2 != 0) {
            int i5 = Archive.f17556;
            archive.startActivityForResult(new Intent(archive.getApplicationContext(), (Class<?>) rz0.m8960(archive.getApplicationContext(), false)).putExtra("reordered", true).addFlags(131072).putExtra("extra_called_from_within_app", true).setData(Uri.parse(webArchive.getUrl())), R.styleable.AppCompatTheme_windowFixedHeightMajor);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        int i6 = Archive.f17556;
        if (!d43.m4567(archive.getApplicationContext()).f11376) {
            PreviewBottomSheet.newInstance(((StringPair) arrayList.get(0)).getKey(), null, webArchive.getIconBitmap(), new c9(archive, webArchive, i3), true, d43.m4567(archive.getApplicationContext()).f11258).show(archive);
            return;
        }
        View inflate = archive.getLayoutInflater().inflate(com.turbr00t.idm.R.layout.link_preview, (ViewGroup) null);
        WebView webView = (WebView) inflate.findViewById(com.turbr00t.idm.R.id.preview);
        rz0.m9085(webView, webArchive.getUrl(), true, true);
        MaterialProgressBar materialProgressBar = (MaterialProgressBar) inflate.findViewById(com.turbr00t.idm.R.id.progressWheel);
        webView.setWebChromeClient(new WebChromeClient());
        try {
            if (archive.isDarkTheme()) {
                inflate.findViewById(com.turbr00t.idm.R.id.previewLayout).setBackgroundColor(archive.getResources().getColor(com.turbr00t.idm.R.color.background_dark));
            }
        } catch (Exception unused) {
        }
        try {
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(!d43.m4567(archive.getApplicationContext()).m7927(false));
            settings.setDomStorageEnabled(true);
            settings.setCacheMode(-1);
            settings.setDatabaseEnabled(true);
            settings.setUserAgentString(d43.m4524(archive, d43.m4573(archive)));
        } catch (Throwable unused2) {
        }
        materialProgressBar.setVisibility(8);
        new ei1(archive).customView(inflate, false).title(webArchive.getDisplay()).negativeText(archive.getString(com.turbr00t.idm.R.string.close)).dismissListener(new f9(webView, 0)).show();
        webView.setDownloadListener(new z8(i4));
        webView.loadUrl(((StringPair) arrayList.get(0)).getKey());
    }
}
