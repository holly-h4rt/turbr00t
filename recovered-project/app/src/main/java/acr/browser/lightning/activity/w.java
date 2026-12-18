package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.LightningView;
import android.app.Dialog;
import com.aspsine.multithreaddownload.DownloadInfo;
import i.kr0;
import i.mi1;
import i.n9;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class w implements n9 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ mi1 f210;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ kr0 f211;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ LightningView f212;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f213;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f214;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ List f215;

    public /* synthetic */ w(kr0 kr0Var, DownloadInfo downloadInfo, List list, LightningView lightningView, mi1 mi1Var, int i2) {
        this.f214 = i2;
        this.f211 = kr0Var;
        this.f213 = downloadInfo;
        this.f215 = list;
        this.f212 = lightningView;
        this.f210 = mi1Var;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f214;
        kr0 kr0Var = this.f211;
        if (i2 != 0) {
            ((BrowserActivity.AnonymousClass64.AnonymousClass1) kr0Var).lambda$onPostExecute$1(this.f213, this.f215, this.f212, this.f210, (Dialog) obj);
            return;
        }
        ((BrowserActivity.AnonymousClass63.AnonymousClass1) kr0Var).lambda$onPostExecute$1(this.f213, this.f215, this.f212, this.f210, (Dialog) obj);
    }
}
