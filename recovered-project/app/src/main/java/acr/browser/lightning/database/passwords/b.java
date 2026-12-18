package acr.browser.lightning.database.passwords;

import acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet;
import acr.browser.lightning.database.passwords.PasswordAutofillManager;
import android.app.Activity;
import android.webkit.WebView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements PasswordAutofillBottomSheet.NewAccountAction, PasswordAutofillBottomSheet.SaveUpdateAction {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ int f279;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ long f280;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ PasswordAutofillManager.PendingSubmission f281;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ Activity f282;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ WebView f283;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ PasswordAutofillManager f284;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f285 = 2;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f286;

    public /* synthetic */ b(int i2, long j, PasswordAutofillManager.PendingSubmission pendingSubmission, PasswordAutofillManager passwordAutofillManager, PasswordEntry passwordEntry, Activity activity, WebView webView) {
        this.f284 = passwordAutofillManager;
        this.f282 = activity;
        this.f283 = webView;
        this.f281 = pendingSubmission;
        this.f286 = passwordEntry;
        this.f279 = i2;
        this.f280 = j;
    }

    public /* synthetic */ b(PasswordAutofillManager passwordAutofillManager, String str, PasswordAutofillManager.PendingSubmission pendingSubmission, int i2, long j, Activity activity, WebView webView) {
        this.f284 = passwordAutofillManager;
        this.f286 = str;
        this.f281 = pendingSubmission;
        this.f279 = i2;
        this.f280 = j;
        this.f282 = activity;
        this.f283 = webView;
    }

    public /* synthetic */ b(PasswordAutofillManager passwordAutofillManager, String str, Activity activity, WebView webView, PasswordAutofillManager.PendingSubmission pendingSubmission, int i2, long j) {
        this.f284 = passwordAutofillManager;
        this.f286 = str;
        this.f282 = activity;
        this.f283 = webView;
        this.f281 = pendingSubmission;
        this.f279 = i2;
        this.f280 = j;
    }

    @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.SaveUpdateAction
    public void onClick() {
        int i2 = this.f285;
        Object obj = this.f286;
        if (i2 == 1) {
            Activity activity = this.f282;
            WebView webView = this.f283;
            this.f284.lambda$showUnknownAccountChooser$29((String) obj, this.f281, this.f279, this.f280, activity, webView);
            return;
        }
        PasswordEntry passwordEntry = (PasswordEntry) obj;
        int i3 = this.f279;
        long j = this.f280;
        this.f284.lambda$showUpdatePrompt$31(this.f282, this.f283, this.f281, passwordEntry, i3, j);
    }

    @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.NewAccountAction
    public CharSequence onSave(String str) {
        CharSequence lambda$showNewAccountPrompt$30;
        lambda$showNewAccountPrompt$30 = this.f284.lambda$showNewAccountPrompt$30((String) this.f286, this.f282, this.f283, this.f281, this.f279, this.f280, str);
        return lambda$showNewAccountPrompt$30;
    }
}
