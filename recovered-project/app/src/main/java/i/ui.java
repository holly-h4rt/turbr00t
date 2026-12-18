package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.SearchView;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.Downloader;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ui implements AdapterView.OnItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14709;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f14710;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f14711;

    public /* synthetic */ ui(KeyEvent.Callback callback, Object obj, int i2) {
        this.f14709 = i2;
        this.f14710 = callback;
        this.f14711 = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        Context context;
        DownloadInfo downloadInfo;
        int i3 = this.f14709;
        Object obj = this.f14711;
        KeyEvent.Callback callback = this.f14710;
        if (i3 == 0) {
            ((BrowserActivity) callback).lambda$initializeSearchSuggestions$174((SearchView) obj, adapterView, view, i2, j);
            return;
        }
        if (i3 == 1) {
            MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) callback;
            int[] iArr = (int[]) obj;
            materialBetterSpinner.setSelectedIndex(i2);
            if (i2 < 0 || i2 >= 4) {
                return;
            }
            materialBetterSpinner.setTag(Integer.valueOf(iArr[i2]));
            return;
        }
        if (i3 != 2) {
            context = (MainActivity) callback;
            downloadInfo = (DownloadInfo) obj;
            int i4 = MainActivity.f17890;
        } else {
            context = (Downloader) callback;
            downloadInfo = (DownloadInfo) obj;
            int i5 = Downloader.f17708;
        }
        downloadInfo.setUserAgent(d43.m4567(context.getApplicationContext()).m7905(context.getApplicationContext(), i2));
    }
}
