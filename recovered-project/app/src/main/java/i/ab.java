package i;

import android.text.Editable;
import android.text.TextWatcher;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ab implements TextWatcher {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f2621;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Downloader f2622;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ib f2623;

    public ab(ib ibVar, DownloadInfo downloadInfo, Downloader downloader) {
        this.f2623 = ibVar;
        this.f2621 = downloadInfo;
        this.f2622 = downloader;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ib ibVar = this.f2623;
        mi1 mi1Var = ibVar.f7151;
        if (mi1Var != null) {
            DownloadInfo downloadInfo = this.f2621;
            if (downloadInfo.isConnecting()) {
                ibVar.m6096();
            }
            if (downloadInfo.isConnectOk() || ibVar.f7157) {
                downloadInfo.setConnectOk(false);
                ibVar.f7157 = false;
                mi1Var.m7278(this.f2622.getString(R.string.connect));
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
