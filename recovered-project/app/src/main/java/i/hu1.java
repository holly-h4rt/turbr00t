package i;

import acr.browser.lightning.database.passwords.PasswordAutofillManager;
import android.app.Activity;
import android.webkit.WebView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class hu1 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ int f6849;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ int f6850;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6851;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ PasswordAutofillManager f6852;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ WebView f6853;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Activity f6854;

    public /* synthetic */ hu1(PasswordAutofillManager passwordAutofillManager, Activity activity, WebView webView, int i2, int i3, int i4) {
        this.f6851 = i4;
        this.f6852 = passwordAutofillManager;
        this.f6854 = activity;
        this.f6853 = webView;
        this.f6849 = i2;
        this.f6850 = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f6851;
        int i3 = this.f6850;
        int i4 = this.f6849;
        WebView webView = this.f6853;
        Activity activity = this.f6854;
        PasswordAutofillManager passwordAutofillManager = this.f6852;
        if (i2 == 0) {
            passwordAutofillManager.lambda$updatePassword$35(activity, webView, i4, i3);
            return;
        }
        if (i2 == 1) {
            passwordAutofillManager.lambda$generateAndFill$11(activity, webView, i4, i3);
            return;
        }
        if (i2 == 2) {
            passwordAutofillManager.lambda$handleCredentialChanged$37(activity, webView, i4, i3);
        } else if (i2 != 3) {
            passwordAutofillManager.lambda$saveNewPassword$33(activity, webView, i4, i3);
        } else {
            passwordAutofillManager.lambda$handleDuplicateCredential$38(activity, webView, i4, i3);
        }
    }
}
