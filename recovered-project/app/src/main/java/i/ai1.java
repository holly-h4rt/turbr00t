package i;

import acr.browser.lightning.adapters.ActionableAdapter;
import acr.browser.lightning.adapters.AppListAdapter;
import acr.browser.lightning.view.SettingsSearchAdapter;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ai1 implements TextWatcher {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2740;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f2741;

    public /* synthetic */ ai1(Object obj, int i2) {
        this.f2740 = i2;
        this.f2741 = obj;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    private final void m3489(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    private final void m3490(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    private final void m3491(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    private final void m3492(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m3493(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    private final void m3494(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    private final void m3495(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    private final void m3496(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    private final void m3497(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m3498(Editable editable) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m3499(Editable editable) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m3500(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i2 = this.f2740;
        Object obj = this.f2741;
        if (i2 == 0 || i2 == 1) {
            return;
        }
        if (i2 == 2) {
            ((AppListAdapter) obj).search(editable.toString().trim());
            return;
        }
        if (i2 == 3) {
            ((ActionableAdapter) obj).search(editable.toString().trim());
        } else if (i2 != 4) {
            ((SettingsSearchAdapter) obj).search(editable.toString().trim());
        } else {
            g60 g60Var = (g60) obj;
            ((b71) g60Var.f5965).m3687(((AtomicBoolean) g60Var.f5958).get(), editable);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5 = this.f2740;
        Object obj = this.f2741;
        boolean z = false;
        if (i5 != 0) {
            if (i5 == 1) {
                df dfVar = (df) obj;
                kf kfVar = dfVar.f4424;
                if (kfVar != null) {
                    String charSequence2 = charSequence == null ? "" : charSequence.toString();
                    kfVar.f8397 = charSequence2 != null ? charSequence2.trim().toLowerCase(Locale.ROOT) : "";
                    kfVar.m6527();
                }
                dfVar.f4428.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
                return;
            }
            return;
        }
        int length = charSequence.toString().length();
        mi1 mi1Var = (mi1) obj;
        ei1 ei1Var = mi1Var.f9647;
        if (!ei1Var.inputAllowEmpty) {
            boolean z2 = length == 0;
            mi1Var.m7293(m30.f9336).setEnabled(!z2);
            z = z2;
        }
        mi1Var.m7292(length, z);
        if (ei1Var.alwaysCallInputCallback) {
            ei1Var.inputCallback.onInput(mi1Var, charSequence);
        }
    }
}
