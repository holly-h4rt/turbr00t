package acr.browser.lightning.bottomsheets;

import acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet;
import android.view.View;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f252;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f253;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f254;

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.f252 = i2;
        this.f253 = obj;
        this.f254 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f252;
        Object obj = this.f254;
        Object obj2 = this.f253;
        if (i2 == 0) {
            PasswordAutofillBottomSheet.CredentialChipAdapter.m1199((PasswordAutofillBottomSheet.CredentialChipAdapter) obj2, (PasswordAutofillBottomSheet.CredentialChipAdapter.Holder) obj, view);
        } else if (i2 != 1) {
            PasswordAutofillBottomSheet.m1196((PasswordAutofillBottomSheet.StripPrompt) obj2, (PasswordAutofillBottomSheet.SaveUpdateAction) obj, view);
        } else {
            PasswordAutofillBottomSheet.CredentialChipAdapter.m1202((PasswordAutofillBottomSheet.CredentialChipAdapter) obj2, (PasswordAutofillBottomSheet.CredentialChipAdapter.Holder) obj, view);
        }
    }
}
