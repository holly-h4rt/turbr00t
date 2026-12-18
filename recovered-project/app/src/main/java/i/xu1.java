package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import android.content.DialogInterface;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class xu1 implements DialogInterface.OnDismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16405;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PasswordManagerActivity f16406;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f16407;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f16408;

    public /* synthetic */ xu1(PasswordManagerActivity passwordManagerActivity, MaterialEditText materialEditText, mi1 mi1Var, int i2) {
        this.f16405 = i2;
        this.f16406 = passwordManagerActivity;
        this.f16408 = materialEditText;
        this.f16407 = mi1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.f16405;
        mi1 mi1Var = this.f16407;
        MaterialEditText materialEditText = this.f16408;
        PasswordManagerActivity passwordManagerActivity = this.f16406;
        if (i2 != 0) {
            passwordManagerActivity.lambda$showImportPasswordDialog$42(materialEditText, mi1Var, dialogInterface);
        } else {
            passwordManagerActivity.lambda$showPinDialog$13(materialEditText, mi1Var, dialogInterface);
        }
    }
}
