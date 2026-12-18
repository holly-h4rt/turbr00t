package i;

import android.text.Editable;
import android.text.TextWatcher;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lb0 implements TextWatcher {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8901;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f8902;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f8903;

    public /* synthetic */ lb0(MaterialEditText materialEditText, CheckBox checkBox, int i2) {
        this.f8901 = i2;
        this.f8902 = materialEditText;
        this.f8903 = checkBox;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    private final void m6724(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    private final void m6725(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    private final void m6726(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    private final void m6727(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    private final void m6728(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    private final void m6729(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    private final void m6730(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    private final void m6731(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    private final void m6732(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    private final void m6733(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m6734(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    private final void m6735(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i2 = this.f8901;
        if (i2 != 0) {
            if (i2 != 1) {
                MaterialEditText materialEditText = this.f8902;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (materialEditText.isProgrammaticChange()) {
                                return;
                            }
                        } else if (materialEditText.isProgrammaticChange()) {
                            return;
                        }
                    } else if (materialEditText.isProgrammaticChange()) {
                        return;
                    }
                } else if (materialEditText.isProgrammaticChange()) {
                    return;
                }
            } else if (this.f8902.isProgrammaticChange()) {
                return;
            }
        } else if (this.f8902.isProgrammaticChange()) {
            return;
        }
        this.f8903.setChecked(true);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
