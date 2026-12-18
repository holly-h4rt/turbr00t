package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserActivity;
import android.view.View;
import i.n9;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f54;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ n9 f55;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ BrowserActivity.LinkAdapter f56;

    public /* synthetic */ f(n9 n9Var, BrowserActivity.LinkAdapter linkAdapter, int i2) {
        this.f54 = i2;
        this.f55 = n9Var;
        this.f56 = linkAdapter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f54;
        BrowserActivity.LinkAdapter linkAdapter = this.f56;
        n9 n9Var = this.f55;
        if (i2 != 0) {
            n9Var.mo1159(linkAdapter);
        } else {
            ((e) n9Var).mo1159((BrowserActivity.AnonymousClass25) linkAdapter);
        }
    }
}
