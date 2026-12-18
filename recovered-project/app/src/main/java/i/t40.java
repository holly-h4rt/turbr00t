package i;

import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.PasswordManagerPasswordEditText;
import android.content.DialogInterface;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class t40 implements DialogInterface.OnDismissListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13804;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f13805;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f13806;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f13807;

    public /* synthetic */ t40(Object obj, Object obj2, Object obj3, int i2) {
        this.f13804 = i2;
        this.f13805 = obj;
        this.f13807 = obj2;
        this.f13806 = obj3;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.f13804;
        Object obj = this.f13806;
        Object obj2 = this.f13807;
        Object obj3 = this.f13805;
        if (i2 != 0) {
            ((PasswordManagerActivity) obj3).lambda$trackCredentialEditorDialog$9((PasswordManagerPasswordEditText) obj2, (mi1) obj, dialogInterface);
        } else {
            ((LightningView) obj3).loadUrl(d43.m4429((CharSequence) ((AtomicReference) obj2).get(), (String) obj));
        }
    }
}
