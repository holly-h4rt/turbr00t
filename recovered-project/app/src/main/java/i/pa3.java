package i;

import android.view.View;
import idm.internet.download.manager.WebsiteDownloadLimit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pa3 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11613;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ WebsiteDownloadLimit f11614;

    public /* synthetic */ pa3(WebsiteDownloadLimit websiteDownloadLimit, int i2) {
        this.f11613 = i2;
        this.f11614 = websiteDownloadLimit;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f11613;
        WebsiteDownloadLimit websiteDownloadLimit = this.f11614;
        if (i2 != 0) {
            websiteDownloadLimit.m10842(null);
        } else {
            try {
                websiteDownloadLimit.finish();
            } catch (Exception unused) {
            }
        }
    }
}
