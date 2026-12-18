package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import android.content.DialogInterface;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class qu1 implements DialogInterface.OnDismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12521;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PasswordManagerActivity f12522;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ mi1 f12523;

    public /* synthetic */ qu1(PasswordManagerActivity passwordManagerActivity, mi1 mi1Var, int i2) {
        this.f12521 = i2;
        this.f12522 = passwordManagerActivity;
        this.f12523 = mi1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.f12521;
        mi1 mi1Var = this.f12523;
        PasswordManagerActivity passwordManagerActivity = this.f12522;
        if (i2 == 0) {
            passwordManagerActivity.lambda$trackGeneratedRecoveryDialog$29(mi1Var, dialogInterface);
        } else if (i2 != 1) {
            passwordManagerActivity.lambda$showPasswordManagerResetDialog$8(mi1Var, dialogInterface);
        } else {
            passwordManagerActivity.lambda$showPlaintextExportWarning$48(mi1Var, dialogInterface);
        }
    }
}
