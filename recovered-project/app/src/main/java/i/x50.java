package i;

import acr.browser.lightning.adapters.SearchableAdapter;
import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x50 implements TextWatcher {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16087;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ SearchableAdapter f16088;

    public /* synthetic */ x50(SearchableAdapter searchableAdapter, int i2) {
        this.f16087 = i2;
        this.f16088 = searchableAdapter;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m9878(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m9879(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m9880(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m9881(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f16088.search(editable.toString().trim());
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
