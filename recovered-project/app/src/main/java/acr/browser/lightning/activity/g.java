package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.view.LightningView;
import carbon.widget.CheckBox;
import i.li1;
import i.m30;
import i.mi1;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity.LinkAdapter f61;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f62 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity f63;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f64;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ LightningView f65;

    public /* synthetic */ g(BrowserActivity browserActivity, LightningView lightningView, CheckBox checkBox, BrowserActivity.LinkAdapter linkAdapter) {
        this.f63 = browserActivity;
        this.f65 = lightningView;
        this.f64 = checkBox;
        this.f61 = linkAdapter;
    }

    public /* synthetic */ g(BrowserActivity browserActivity, AtomicReference atomicReference, BrowserActivity.AnonymousClass25 anonymousClass25, LightningView lightningView) {
        this.f63 = browserActivity;
        this.f64 = atomicReference;
        this.f61 = anonymousClass25;
        this.f65 = lightningView;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f62;
        Object obj = this.f64;
        if (i2 != 0) {
            this.f63.lambda$showDownloadDialogList$48(this.f65, (CheckBox) obj, this.f61, mi1Var, m30Var);
        } else {
            BrowserActivity.AnonymousClass25 anonymousClass25 = (BrowserActivity.AnonymousClass25) this.f61;
            LightningView lightningView = this.f65;
            this.f63.lambda$showDownloadDialogList$53((AtomicReference) obj, anonymousClass25, lightningView, mi1Var, m30Var);
        }
    }
}
