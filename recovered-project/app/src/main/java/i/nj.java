package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.IDMDownloadListener;
import android.view.View;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class nj implements View.OnLongClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10270;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f10271;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f10272;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f10273;

    public /* synthetic */ nj(Object obj, MaterialEditText materialEditText, DownloadInfo downloadInfo, int i2) {
        this.f10270 = i2;
        this.f10272 = obj;
        this.f10271 = materialEditText;
        this.f10273 = downloadInfo;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        boolean lambda$showAddDialog$190;
        boolean lambda$showAddDialog$9;
        int i2 = this.f10270;
        DownloadInfo downloadInfo = this.f10273;
        MaterialEditText materialEditText = this.f10271;
        Object obj = this.f10272;
        if (i2 != 0) {
            lambda$showAddDialog$9 = ((IDMDownloadListener) obj).lambda$showAddDialog$9(materialEditText, downloadInfo, view);
            return lambda$showAddDialog$9;
        }
        lambda$showAddDialog$190 = ((BrowserActivity) obj).lambda$showAddDialog$190(materialEditText, downloadInfo, view);
        return lambda$showAddDialog$190;
    }
}
