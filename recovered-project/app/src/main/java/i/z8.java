package i;

import acr.browser.lightning.activity.PageResourceListActivity;
import android.webkit.DownloadListener;
import idm.internet.download.manager.Archive;
import idm.internet.download.manager.MainActivity;
import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class z8 implements DownloadListener {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f17181;

    public /* synthetic */ z8(int i2) {
        this.f17181 = i2;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        int i2 = this.f17181;
        if (i2 == 0) {
            int i3 = Archive.f17556;
            return;
        }
        if (i2 == 1) {
            Set set = idm.internet.download.manager.a.f18045;
            return;
        }
        if (i2 == 2) {
            LinkedHashMap linkedHashMap = rz0.O;
        } else if (i2 != 3) {
            PageResourceListActivity.lambda$showCosmeticInfo$7(str, str2, str3, str4, j);
        } else {
            int i4 = MainActivity.f17890;
        }
    }
}
