package i;

import android.view.View;
import android.widget.TextView;
import carbon.widget.RadioButton;
import com.rengwuxian.materialedittext.MaterialEditText;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yy0 implements View.OnClickListener {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ RadioButton f17019;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f17020;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f17021;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17022;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ View f17023;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ View f17024;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ RadioButton f17025;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f17026;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ TextView f17027;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f17028;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f17029;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f17030;

    public /* synthetic */ yy0(View view, RadioButton radioButton, View view2, RadioButton radioButton2, MaterialEditText materialEditText, MaterialEditText materialEditText2, MaterialEditText materialEditText3, MaterialEditText materialEditText4, MaterialEditText materialEditText5, MaterialEditText materialEditText6, TextView textView, int i2) {
        this.f17022 = i2;
        this.f17023 = view;
        this.f17025 = radioButton;
        this.f17024 = view2;
        this.f17019 = radioButton2;
        this.f17020 = materialEditText;
        this.f17021 = materialEditText2;
        this.f17029 = materialEditText3;
        this.f17030 = materialEditText4;
        this.f17028 = materialEditText5;
        this.f17026 = materialEditText6;
        this.f17027 = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f17022;
        RadioButton radioButton = this.f17019;
        View view2 = this.f17024;
        View view3 = this.f17023;
        RadioButton radioButton2 = this.f17025;
        if (i2 != 0) {
            rz0.m8941(view3, radioButton2.getId(), false);
            rz0.m8941(view2, radioButton.getId(), true);
            radioButton2.setChecked(false);
            rz0.m8949(this.f17020, radioButton2, this.f17019, this.f17021, this.f17029, this.f17030, this.f17028, this.f17026, this.f17027);
            return;
        }
        rz0.m8941(view3, radioButton2.getId(), true);
        rz0.m8941(view2, radioButton.getId(), false);
        radioButton.setChecked(false);
        rz0.m8949(this.f17020, this.f17025, this.f17019, this.f17021, this.f17029, this.f17030, this.f17028, this.f17026, this.f17027);
    }
}
