package i;

import acr.browser.lightning.activity.PasswordManagerActivity;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class tu1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f14262;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PasswordManagerActivity f14263;

    public /* synthetic */ tu1(PasswordManagerActivity passwordManagerActivity, int i2) {
        this.f14262 = i2;
        this.f14263 = passwordManagerActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f14262;
        PasswordManagerActivity passwordManagerActivity = this.f14263;
        if (i2 != 0) {
            passwordManagerActivity.lambda$new$0();
        } else {
            passwordManagerActivity.supportInvalidateOptionsMenu();
        }
    }
}
