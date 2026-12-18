package i;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import carbon.widget.CheckBox;
import carbon.widget.RadioButton;
import com.aspsine.multithreaddownload.util.Credential;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class az0 implements TextWatcher {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f2912;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f2913;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f2914;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f2915 = null;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f2916;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ RadioButton f2917;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ RadioButton f2918;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f2919;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f2920;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ TextView f2921;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f2922;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f2923;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f2924;

    public az0(MaterialEditText materialEditText, RadioButton radioButton, RadioButton radioButton2, MaterialEditText materialEditText2, MaterialEditText materialEditText3, MaterialEditText materialEditText4, MaterialEditText materialEditText5, MaterialEditText materialEditText6, TextView textView, MaterialEditText materialEditText7, MaterialEditText materialEditText8, CheckBox checkBox) {
        this.f2916 = materialEditText;
        this.f2918 = radioButton;
        this.f2917 = radioButton2;
        this.f2912 = materialEditText2;
        this.f2913 = materialEditText3;
        this.f2914 = materialEditText4;
        this.f2923 = materialEditText5;
        this.f2924 = materialEditText6;
        this.f2921 = textView;
        this.f2919 = materialEditText7;
        this.f2920 = materialEditText8;
        this.f2922 = checkBox;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        rz0.m8949(this.f2916, this.f2918, this.f2917, this.f2912, this.f2913, this.f2914, this.f2923, this.f2924, this.f2921);
        try {
            boolean m4431 = d43.m4431(d43.m4508(editable.toString()), d43.m4508(this.f2915));
            MaterialEditText materialEditText = this.f2919;
            MaterialEditText materialEditText2 = this.f2920;
            if (!m4431 || materialEditText.getText().length() == 0 || materialEditText2.getText().length() == 0) {
                Credential m4478 = d43.m4478(editable.toString());
                CheckBox checkBox = this.f2922;
                if (m4478 != null) {
                    materialEditText.setTextProgrammatically(m4478.getUsername());
                    materialEditText2.setTextProgrammatically(m4478.getPassword());
                    z = m4478.isUse4SubDomain();
                } else {
                    materialEditText.setTextProgrammatically("");
                    materialEditText2.setTextProgrammatically("");
                    z = false;
                }
                checkBox.setChecked(z);
            }
        } catch (Throwable unused) {
        }
        this.f2915 = editable.toString();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
