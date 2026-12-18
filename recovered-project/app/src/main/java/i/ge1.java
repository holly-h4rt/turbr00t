package i;

import acr.browser.lightning.view.FileNameView;
import android.widget.SeekBar;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.MainActivity;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ge1 implements li1 {
    public final /* synthetic */ SeekBar O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ TextView f6119;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f6120;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f6121;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f6122;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f6123;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f6124;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f6125;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f6126;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f6127;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f6128;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6129;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final /* synthetic */ List f6130;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f6131;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f6132;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f6133;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f6134;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f6135;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f6136;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f6137;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f6138;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f6139;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f6140;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f6141;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f6142;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f6143;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f6144;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6145;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f6146;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f6147;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f6148;

    public ge1(MainActivity mainActivity, MaterialEditText materialEditText, MaterialEditText materialEditText2, DownloadInfo downloadInfo, FileNameView fileNameView, TextView textView, MaterialBetterSpinner materialBetterSpinner, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, MaterialEditText materialEditText3, MaterialEditText materialEditText4, SeekBar seekBar3, CheckBox checkBox6, MaterialEditText materialEditText5, MaterialEditText materialEditText6, boolean z, List list, boolean z2, CheckBox checkBox7, mi1 mi1Var, CheckBox checkBox8, AtomicBoolean atomicBoolean, CheckBox checkBox9, CheckBox checkBox10, boolean z3, StringBuilder sb) {
        this.f6144 = mainActivity;
        this.f6122 = materialEditText;
        this.f6123 = materialEditText2;
        this.f6125 = downloadInfo;
        this.f6124 = fileNameView;
        this.f6119 = textView;
        this.f6120 = materialBetterSpinner;
        this.f6121 = checkBox;
        this.f6142 = checkBox2;
        this.f6143 = checkBox3;
        this.f6137 = checkBox4;
        this.f6135 = checkBox5;
        this.f6136 = seekBar;
        this.f6140 = seekBar2;
        this.f6141 = materialEditText3;
        this.f6138 = materialEditText4;
        this.O = seekBar3;
        this.f6139 = checkBox6;
        this.f6131 = materialEditText5;
        this.f6132 = materialEditText6;
        this.f6129 = z;
        this.f6130 = list;
        this.f6133 = z2;
        this.f6134 = checkBox7;
        this.f6127 = mi1Var;
        this.f6128 = checkBox8;
        this.f6126 = atomicBoolean;
        this.f6148 = checkBox9;
        this.f6147 = checkBox10;
        this.f6145 = z3;
        this.f6146 = sb;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        String m4649 = d43.m4649(this.f6122);
        new h80(this, this.f6144, m4649, new zd1(this, this.f6125, this.f6124, m4649, this.f6119, d43.m4649(this.f6123), this.f6120, this.f6121, this.f6142, this.f6143, this.f6137, this.f6135, this.f6136, this.f6140, this.f6141, this.f6138, this.O, this.f6139, this.f6131, this.f6132, this.f6129, this.f6130, this.f6133, this.f6134, mi1Var, this.f6127, this.f6128, this.f6126, this.f6148, this.f6147, this.f6145), 7).execute();
    }
}
