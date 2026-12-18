package acr.browser.lightning.dialog;

import acr.browser.lightning.dialog.BrowserDialog;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.view.LightningView;
import com.aspsine.multithreaddownload.core.Pair;
import i.n9;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements n9 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ BrowserDialog.Item f402;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ String f403;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f404;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ LightningView f405;

    public /* synthetic */ c(BrowserDialog.Item item, String str, LightningView lightningView, int i2) {
        this.f404 = i2;
        this.f402 = item;
        this.f403 = str;
        this.f405 = lightningView;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        int i2 = this.f404;
        LightningView lightningView = this.f405;
        String str = this.f403;
        BrowserDialog.Item item = this.f402;
        if (i2 == 0) {
            ((LightningDialogBuilder.AnonymousClass19) item).lambda$onClick$0(str, lightningView, (Pair) obj);
            return;
        }
        if (i2 == 1) {
            ((LightningDialogBuilder.AnonymousClass20) item).lambda$onClick$0(str, lightningView, (Pair) obj);
            return;
        }
        if (i2 == 2) {
            ((LightningDialogBuilder.AnonymousClass28) item).lambda$onClick$0(str, lightningView, (Pair) obj);
        } else if (i2 != 3) {
            ((LightningDialogBuilder.AnonymousClass38) item).lambda$onClick$0(str, lightningView, (Pair) obj);
        } else {
            ((LightningDialogBuilder.AnonymousClass37) item).lambda$onClick$0(str, lightningView, (Pair) obj);
        }
    }
}
