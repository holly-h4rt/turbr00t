package i;

import android.content.Intent;
import android.net.Uri;
import idm.internet.download.manager.DownloadService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w90 extends xg0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final StringBuilder f15636;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f15637 = false;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadService f15638;

    public w90(DownloadService downloadService, String str) {
        this.f15638 = downloadService;
        this.f15636 = new StringBuilder(str);
    }

    @Override // i.xg0
    public final Object doInBackground() {
        try {
            this.f15637 = d43.m4390(this.f15638.getApplicationContext(), this.f15636);
            return null;
        } catch (Exception unused) {
            this.f15637 = false;
            return null;
        }
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        if (this.f15637) {
            DownloadService downloadService = this.f15638;
            boolean z = d43.m4567(downloadService.getApplicationContext()).f11011;
            StringBuilder sb = this.f15636;
            if (z) {
                downloadService.m10675(sb.toString(), false);
                return;
            }
            Intent putExtra = rz0.m8974(downloadService.getApplicationContext()).addFlags(268435456).setData(Uri.parse(sb.toString())).putExtra("secure_uri", false);
            kr2 kr2Var = DownloadService.f17625;
            downloadService.m10671(putExtra);
        }
    }
}
