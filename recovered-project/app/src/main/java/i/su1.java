package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import android.view.View;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class su1 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13623;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PasswordManagerActivity f13624;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13625;

    public /* synthetic */ su1(PasswordManagerActivity passwordManagerActivity, MaterialEditText materialEditText, int i2) {
        this.f13623 = i2;
        this.f13624 = passwordManagerActivity;
        this.f13625 = materialEditText;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f13623;
        MaterialEditText materialEditText = this.f13625;
        PasswordManagerActivity passwordManagerActivity = this.f13624;
        if (i2 != 0) {
            passwordManagerActivity.lambda$setupPasswordVisibilityToggle$33(materialEditText, view);
        } else {
            passwordManagerActivity.lambda$configureGeneratePasswordButton$32(materialEditText, view);
        }
    }
}
