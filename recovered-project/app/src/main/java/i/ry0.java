package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.widget.SeekBar;
import carbon.widget.CheckBox;
import carbon.widget.RadioButton;
import com.rengwuxian.materialedittext.MaterialEditText;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ry0 implements Runnable {
    public final /* synthetic */ CheckBox O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13150;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ RadioButton f13151;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13152;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13153;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ RadioButton f13154;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13155;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13156;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13157;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f13158;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13159;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f13160;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f13161;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13162;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f13163;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13164;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13165;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13166;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13167;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13168;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13169;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13170;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13171;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13172;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f13173;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ MyAppCompatActivity f13174;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13175;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final /* synthetic */ oc1 f13176;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f13177;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f13178;

    public /* synthetic */ ry0(MaterialEditText materialEditText, RadioButton radioButton, MaterialEditText materialEditText2, MaterialEditText materialEditText3, MaterialEditText materialEditText4, RadioButton radioButton2, MaterialEditText materialEditText5, MaterialEditText materialEditText6, MyAppCompatActivity myAppCompatActivity, MaterialEditText materialEditText7, MaterialEditText materialEditText8, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, CheckBox checkBox6, CheckBox checkBox7, SeekBar seekBar, SeekBar seekBar2, StringBuilder sb, MaterialEditText materialEditText9, MaterialEditText materialEditText10, AtomicBoolean atomicBoolean, CheckBox checkBox8, CheckBox checkBox9, CheckBox checkBox10, AtomicBoolean atomicBoolean2, CheckBox checkBox11, oc1 oc1Var) {
        this.f13153 = materialEditText;
        this.f13154 = radioButton;
        this.f13156 = materialEditText2;
        this.f13155 = materialEditText3;
        this.f13150 = materialEditText4;
        this.f13151 = radioButton2;
        this.f13152 = materialEditText5;
        this.f13173 = materialEditText6;
        this.f13174 = myAppCompatActivity;
        this.f13168 = materialEditText7;
        this.f13166 = materialEditText8;
        this.f13167 = checkBox;
        this.f13171 = checkBox2;
        this.f13172 = checkBox3;
        this.f13169 = checkBox4;
        this.O = checkBox5;
        this.f13170 = checkBox6;
        this.f13162 = checkBox7;
        this.f13163 = seekBar;
        this.f13160 = seekBar2;
        this.f13161 = sb;
        this.f13164 = materialEditText9;
        this.f13165 = materialEditText10;
        this.f13158 = atomicBoolean;
        this.f13159 = checkBox8;
        this.f13157 = checkBox9;
        this.f13178 = checkBox10;
        this.f13177 = atomicBoolean2;
        this.f13175 = checkBox11;
        this.f13176 = oc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String m9734 = vs1.m9734(this.f13153);
        ArrayList arrayList = new ArrayList();
        if (this.f13154.isChecked()) {
            MaterialEditText materialEditText = this.f13156;
            if (materialEditText.getText().length() > 0) {
                MaterialEditText materialEditText2 = this.f13155;
                if (materialEditText2.getText().length() > 0) {
                    MaterialEditText materialEditText3 = this.f13150;
                    if (materialEditText3.getText().length() > 0) {
                        BigInteger bigInteger = new BigInteger(materialEditText.getText().toString());
                        BigInteger bigInteger2 = new BigInteger(materialEditText2.getText().toString());
                        BigInteger bigInteger3 = new BigInteger(materialEditText3.getText().toString());
                        BigInteger bigInteger4 = BigInteger.ZERO;
                        if (bigInteger.compareTo(bigInteger4) >= 0 && bigInteger2.compareTo(bigInteger4) >= 0 && bigInteger3.compareTo(bigInteger4) > 0) {
                            if (bigInteger.compareTo(bigInteger2) > 0) {
                                bigInteger = bigInteger2;
                                bigInteger2 = bigInteger;
                            }
                            while (bigInteger.compareTo(bigInteger2) <= 0) {
                                arrayList.add(m9734.replace("*", String.format("%0" + bigInteger3 + "d", bigInteger)));
                                bigInteger = bigInteger.add(BigInteger.ONE);
                            }
                        }
                    }
                }
            }
        } else if (this.f13151.isChecked()) {
            MaterialEditText materialEditText4 = this.f13152;
            if (materialEditText4.getText().toString().trim().length() > 0) {
                MaterialEditText materialEditText5 = this.f13173;
                if (materialEditText5.getText().toString().trim().length() > 0) {
                    char charAt = materialEditText4.getText().toString().trim().charAt(0);
                    char charAt2 = materialEditText5.getText().toString().trim().charAt(0);
                    int i2 = charAt;
                    if (charAt > charAt2) {
                        charAt2 = charAt;
                        i2 = charAt2;
                    }
                    while (i2 <= charAt2) {
                        arrayList.add(m9734.replace("*", String.valueOf((char) i2)));
                        i2++;
                    }
                }
            }
        }
        new ug(this.f13174, arrayList, vs1.m9734(this.f13168), vs1.m9734(this.f13166), this.f13167.isChecked(), this.f13171.isChecked(), this.f13172.isChecked(), this.f13169.isChecked(), this.O.isChecked(), this.f13170.isChecked(), this.f13162.isChecked(), true, this.f13163.getProgress() + 1, d43.m4617(this.f13160.getProgress(), false), this.f13161.toString(), vs1.m9734(this.f13164), vs1.m9734(this.f13165), this.f13158.get() && this.f13159.isChecked(), this.f13157.isChecked(), this.f13178.isChecked(), this.f13177.get(), this.f13175.m2625(), this.f13176).execute();
        arrayList.clear();
    }
}
