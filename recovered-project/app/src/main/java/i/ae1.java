package i;

import android.app.Dialog;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.MainActivity;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class ae1 implements n9 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f2679;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f2680;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f2681;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final /* synthetic */ kr0 f2682;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ List f2683;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f2684;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f2685;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f2686;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ boolean f2687;

    public /* synthetic */ ae1(kr0 kr0Var, DownloadInfo downloadInfo, boolean z, CheckBox checkBox, AtomicBoolean atomicBoolean, CheckBox checkBox2, List list, mi1 mi1Var, int i2) {
        this.f2686 = i2;
        this.f2682 = kr0Var;
        this.f2685 = downloadInfo;
        this.f2687 = z;
        this.f2681 = checkBox;
        this.f2679 = atomicBoolean;
        this.f2680 = checkBox2;
        this.f2683 = list;
        this.f2684 = mi1Var;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        MainActivity mainActivity;
        DownloadInfo downloadInfo;
        boolean z;
        CheckBox checkBox;
        AtomicBoolean atomicBoolean;
        CheckBox checkBox2;
        List list;
        mi1 mi1Var;
        int i2;
        int i3 = this.f2686;
        fe1 fe1Var = (fe1) this.f2682;
        Dialog dialog = (Dialog) obj;
        li1 li1Var = fe1Var.f5568;
        if (i3 != 0) {
            mainActivity = ((je1) li1Var).f7775;
            downloadInfo = this.f2685;
            z = this.f2687;
            checkBox = this.f2681;
            atomicBoolean = this.f2679;
            checkBox2 = this.f2680;
            list = this.f2683;
            mi1Var = this.f2684;
            i2 = 2;
        } else {
            mainActivity = ((ge1) li1Var).f6144;
            downloadInfo = this.f2685;
            z = this.f2687;
            checkBox = this.f2681;
            atomicBoolean = this.f2679;
            checkBox2 = this.f2680;
            list = this.f2683;
            mi1Var = this.f2684;
            i2 = 0;
        }
        new de1(fe1Var, mainActivity, downloadInfo, z, checkBox, atomicBoolean, checkBox2, list, dialog, mi1Var, i2).execute();
    }
}
