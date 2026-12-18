package i;

import acr.browser.lightning.database.passwords.PasswordAutofillManager;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class gu1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6322;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PasswordAutofillManager f6323;

    public /* synthetic */ gu1(PasswordAutofillManager passwordAutofillManager, int i2) {
        this.f6322 = i2;
        this.f6323 = passwordAutofillManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f6322;
        PasswordAutofillManager passwordAutofillManager = this.f6323;
        if (i2 == 0) {
            passwordAutofillManager.clearResolvedPendingCredentialState();
            return;
        }
        if (i2 == 1) {
            passwordAutofillManager.lambda$prepareSaveOrUpdatePrompt$22();
            return;
        }
        if (i2 == 2) {
            passwordAutofillManager.lambda$new$0();
        } else if (i2 != 3) {
            passwordAutofillManager.expirePendingSubmissionCandidateWhenDue();
        } else {
            passwordAutofillManager.lambda$new$1();
        }
    }
}
