package acr.browser.lightning.dialog;

import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f400;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ CharSequence f401;

    public /* synthetic */ b(int i2, CharSequence charSequence) {
        this.f400 = i2;
        this.f401 = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f400;
        CharSequence charSequence = this.f401;
        if (i2 != 0) {
            MultiPostSocialMediaDownloadDialog.AnonymousClass2.m1524(charSequence);
        } else {
            LightningDialogBuilder.AnonymousClass16.m1504(charSequence);
        }
    }
}
