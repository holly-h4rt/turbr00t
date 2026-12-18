package i;

import android.app.Dialog;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.Downloader;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class nb0 implements n9 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f10169;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ List f10170;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f10171;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f10172;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ kr0 f10173;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ DownloadInfo f10174;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f10175;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f10176;

    public /* synthetic */ nb0(kr0 kr0Var, DownloadInfo downloadInfo, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, List list, mi1 mi1Var, int i2) {
        this.f10175 = i2;
        this.f10173 = kr0Var;
        this.f10174 = downloadInfo;
        this.f10176 = checkBox;
        this.f10171 = checkBox2;
        this.f10169 = checkBox3;
        this.f10170 = list;
        this.f10172 = mi1Var;
    }

    @Override // i.n9
    /* renamed from: ۦۖ۫ */
    public final void mo1159(Object obj) {
        Downloader downloader;
        DownloadInfo downloadInfo;
        CheckBox checkBox;
        CheckBox checkBox2;
        CheckBox checkBox3;
        List list;
        mi1 mi1Var;
        int i2;
        int i3 = this.f10175;
        tb0 tb0Var = (tb0) this.f10173;
        Dialog dialog = (Dialog) obj;
        li1 li1Var = tb0Var.f13947;
        if (i3 != 0) {
            downloader = ((bc0) li1Var).f3147;
            downloadInfo = this.f10174;
            checkBox = this.f10176;
            checkBox2 = this.f10171;
            checkBox3 = this.f10169;
            list = this.f10170;
            mi1Var = this.f10172;
            i2 = 1;
        } else {
            downloader = ((ub0) li1Var).f14548;
            downloadInfo = this.f10174;
            checkBox = this.f10176;
            checkBox2 = this.f10171;
            checkBox3 = this.f10169;
            list = this.f10170;
            mi1Var = this.f10172;
            i2 = 0;
        }
        new pb0(tb0Var, downloader, downloadInfo, checkBox, checkBox2, checkBox3, list, dialog, mi1Var, i2).execute();
    }
}
