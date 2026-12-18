package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.utils.RemoteFile;
import acr.browser.lightning.view.LightningView;
import android.view.View;
import i.ki1;
import i.li1;
import i.m30;
import i.mi1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class a0 implements li1, ki1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f4;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f5;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f6;

    public /* synthetic */ a0(Object obj, Object obj2, Object obj3, int i2) {
        this.f4 = obj;
        this.f6 = obj2;
        this.f5 = obj3;
        this.f3 = i2;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        ((BrowserActivity.LinkAdapter.ViewHolder.AnonymousClass1) this.f4).lambda$onClick$1((BrowserActivity.M3u8AesKeyAdapter) this.f6, (RemoteFile) this.f5, this.f3, mi1Var, m30Var);
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$chooseSiteMode$3;
        lambda$chooseSiteMode$3 = ((TranslationBarController) this.f4).lambda$chooseSiteMode$3((LightningView) this.f6, (String) this.f5, this.f3, mi1Var, view, i2, charSequence);
        return lambda$chooseSiteMode$3;
    }
}
