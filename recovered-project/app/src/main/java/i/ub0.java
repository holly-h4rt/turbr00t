package i;

import acr.browser.lightning.view.FileNameView;
import android.widget.SeekBar;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.Downloader;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ub0 implements li1 {
    public final /* synthetic */ SeekBar O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ TextView f14541;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ MaterialBetterSpinner f14542;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f14543;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f14544;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f14545;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ FileNameView f14546;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f14547;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final /* synthetic */ Downloader f14548;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f14549;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final /* synthetic */ StringBuilder f14550;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ List f14551;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f14552;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f14553;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f14554;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f14555;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f14556;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f14557;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f14558;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f14559;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f14560;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f14561;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f14562;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ MaterialEditText f14563;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f14564;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f14565;

    public ub0(Downloader downloader, MaterialEditText materialEditText, MaterialEditText materialEditText2, DownloadInfo downloadInfo, FileNameView fileNameView, TextView textView, MaterialBetterSpinner materialBetterSpinner, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, SeekBar seekBar, SeekBar seekBar2, MaterialEditText materialEditText3, MaterialEditText materialEditText4, SeekBar seekBar3, CheckBox checkBox6, MaterialEditText materialEditText5, MaterialEditText materialEditText6, List list, mi1 mi1Var, CheckBox checkBox7, CheckBox checkBox8, CheckBox checkBox9, StringBuilder sb) {
        this.f14548 = downloader;
        this.f14544 = materialEditText;
        this.f14545 = materialEditText2;
        this.f14547 = downloadInfo;
        this.f14546 = fileNameView;
        this.f14541 = textView;
        this.f14542 = materialBetterSpinner;
        this.f14543 = checkBox;
        this.f14564 = checkBox2;
        this.f14565 = checkBox3;
        this.f14559 = checkBox4;
        this.f14557 = checkBox5;
        this.f14558 = seekBar;
        this.f14562 = seekBar2;
        this.f14563 = materialEditText3;
        this.f14560 = materialEditText4;
        this.O = seekBar3;
        this.f14561 = checkBox6;
        this.f14553 = materialEditText5;
        this.f14554 = materialEditText6;
        this.f14551 = list;
        this.f14552 = mi1Var;
        this.f14555 = checkBox7;
        this.f14556 = checkBox8;
        this.f14549 = checkBox9;
        this.f14550 = sb;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        String m4649 = d43.m4649(this.f14544);
        new h80(this, this.f14548, m4649, new mb0(this, this.f14547, this.f14546, m4649, this.f14541, d43.m4649(this.f14545), this.f14542, this.f14543, this.f14564, this.f14565, this.f14559, this.f14557, this.f14558, this.f14562, this.f14563, this.f14560, this.O, this.f14561, this.f14553, this.f14554, this.f14551, mi1Var, this.f14552, this.f14555, this.f14556, this.f14549), 1).execute();
    }
}
