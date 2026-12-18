package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.view.PasswordManagerPasswordEditText;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class pu1 implements li1, PasswordManagerPasswordEditText.SensitiveClipboardHandler {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11858;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PasswordManagerActivity f11859;

    public /* synthetic */ pu1(PasswordManagerActivity passwordManagerActivity, int i2) {
        this.f11858 = i2;
        this.f11859 = passwordManagerActivity;
    }

    @Override // acr.browser.lightning.view.PasswordManagerPasswordEditText.SensitiveClipboardHandler
    public boolean copy(String str) {
        boolean copySensitivePasswordToClipboard;
        copySensitivePasswordToClipboard = this.f11859.copySensitivePasswordToClipboard(str);
        return copySensitivePasswordToClipboard;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f11858;
        PasswordManagerActivity passwordManagerActivity = this.f11859;
        if (i2 == 0) {
            passwordManagerActivity.lambda$startExport$39(mi1Var, m30Var);
            return;
        }
        if (i2 == 1) {
            passwordManagerActivity.lambda$showPlaintextExportWarning$47(mi1Var, m30Var);
            return;
        }
        if (i2 == 3) {
            passwordManagerActivity.lambda$showPinDialog$11(mi1Var, m30Var);
        } else if (i2 != 4) {
            passwordManagerActivity.lambda$showPasswordManagerResetDialog$7(mi1Var, m30Var);
        } else {
            passwordManagerActivity.lambda$showPasswordManagerResetDialog$6(mi1Var, m30Var);
        }
    }
}
