package acr.browser.lightning.bottomsheets;

import acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f248;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PasswordAutofillBottomSheet.CredentialChipAdapter f249;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f250;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ RecyclerView f251;

    public /* synthetic */ c(PasswordAutofillBottomSheet.CredentialChipAdapter credentialChipAdapter, RecyclerView recyclerView, int i2, int i3) {
        this.f248 = i3;
        this.f249 = credentialChipAdapter;
        this.f251 = recyclerView;
        this.f250 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f248;
        int i3 = this.f250;
        RecyclerView recyclerView = this.f251;
        PasswordAutofillBottomSheet.CredentialChipAdapter credentialChipAdapter = this.f249;
        if (i2 == 0) {
            credentialChipAdapter.lambda$ensureItemFullyVisibleAfterLayout$4(recyclerView, i3);
        } else if (i2 != 1) {
            credentialChipAdapter.lambda$scrollItemFullyVisible$3(recyclerView, i3);
        } else {
            credentialChipAdapter.lambda$scrollItemFullyVisible$2(recyclerView, i3);
        }
    }
}
