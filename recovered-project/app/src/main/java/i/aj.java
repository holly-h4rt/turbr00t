package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.database.passwords.PasswordAutofillManager;
import android.app.Activity;
import android.webkit.WebView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class aj implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f2743;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f2744;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f2745;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2746 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f2747;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f2748;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f2749;

    public /* synthetic */ aj(BrowserActivity browserActivity, int i2, int i3, int i4, String str, Exception exc) {
        this.f2743 = browserActivity;
        this.f2747 = i2;
        this.f2749 = i3;
        this.f2748 = i4;
        this.f2744 = str;
        this.f2745 = exc;
    }

    public /* synthetic */ aj(PasswordAutofillManager passwordAutofillManager, Activity activity, WebView webView, int i2, int i3, int i4) {
        this.f2743 = passwordAutofillManager;
        this.f2744 = activity;
        this.f2745 = webView;
        this.f2747 = i2;
        this.f2749 = i3;
        this.f2748 = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f2746;
        Object obj = this.f2745;
        Object obj2 = this.f2744;
        Object obj3 = this.f2743;
        if (i2 != 0) {
            PasswordAutofillManager.m1397((PasswordAutofillManager) obj3, (Activity) obj2, (WebView) obj, this.f2747, this.f2749, this.f2748);
        } else {
            ((BrowserActivity) obj3).lambda$uploadStartPageNativeReverseImage$178(this.f2747, this.f2749, this.f2748, (String) obj2, (Exception) obj);
        }
    }
}
