package i;

import acr.browser.lightning.database.passwords.PasswordAutofillManager;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class eu1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5209;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PasswordAutofillManager f5210;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f5211;

    public /* synthetic */ eu1(PasswordAutofillManager passwordAutofillManager, int i2, int i3) {
        this.f5209 = i3;
        this.f5210 = passwordAutofillManager;
        this.f5211 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f5209;
        int i3 = this.f5211;
        PasswordAutofillManager passwordAutofillManager = this.f5210;
        if (i2 != 0) {
            passwordAutofillManager.lambda$scheduleCredentialCacheLoad$8(i3);
        } else {
            passwordAutofillManager.lambda$scheduleDetectedFormsCollection$6(i3);
        }
    }
}
