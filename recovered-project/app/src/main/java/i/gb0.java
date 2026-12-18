package i;

import acr.browser.lightning.view.FileNameView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gb0 implements Runnable {
    public final /* synthetic */ String O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ String f6063;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ String f6064;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ int f6065;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ String f6066;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f6067;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ String f6068;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ String f6069;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f6070;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public final /* synthetic */ long f6071;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6072;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final /* synthetic */ int f6073;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final /* synthetic */ String f6074;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6075;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6076;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final /* synthetic */ String f6077;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public final /* synthetic */ boolean f6078;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ double f6079;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6080;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6081;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6082;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final /* synthetic */ String f6083;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final /* synthetic */ String f6084;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ String f6085;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ int f6086;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ int f6087;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final /* synthetic */ ib0 f6088;

    public gb0(ib0 ib0Var, String str, String str2, String str3, String str4, String str5, String str6, int i2, int i3, int i4, boolean z, double d, boolean z2, String str7, String str8, boolean z3, String str9, String str10, boolean z4, boolean z5, int i5, String str11, String str12, boolean z6, long j, int i6, ArrayList arrayList) {
        this.f6088 = ib0Var;
        this.f6066 = str;
        this.f6067 = str2;
        this.f6069 = str3;
        this.f6068 = str4;
        this.f6063 = str5;
        this.f6064 = str6;
        this.f6065 = i2;
        this.f6086 = i3;
        this.f6087 = i4;
        this.f6081 = z;
        this.f6079 = d;
        this.f6080 = z2;
        this.f6084 = str7;
        this.f6085 = str8;
        this.f6082 = z3;
        this.O = str9;
        this.f6083 = str10;
        this.f6075 = z4;
        this.f6076 = z5;
        this.f6073 = i5;
        this.f6074 = str11;
        this.f6077 = str12;
        this.f6078 = z6;
        this.f6071 = j;
        this.f6072 = i6;
        this.f6070 = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0409 A[Catch: all -> 0x0479, TryCatch #0 {all -> 0x0479, blocks: (B:3:0x0004, B:5:0x0015, B:7:0x0047, B:8:0x0059, B:12:0x00cf, B:14:0x00d5, B:15:0x00d8, B:17:0x00e1, B:19:0x00e9, B:21:0x010b, B:23:0x0115, B:24:0x0188, B:26:0x01c3, B:27:0x01d0, B:34:0x020d, B:36:0x0217, B:39:0x00f9, B:41:0x0101, B:43:0x0227, B:46:0x026f, B:47:0x0276, B:49:0x02ca, B:50:0x02ce, B:52:0x02d4, B:54:0x02ed, B:56:0x0305, B:57:0x030c, B:59:0x031d, B:62:0x032a, B:63:0x0399, B:65:0x03c4, B:67:0x03ea, B:69:0x03f0, B:70:0x03fb, B:72:0x0409, B:73:0x0437, B:74:0x043a, B:76:0x0448, B:78:0x044e, B:79:0x0458, B:82:0x040e, B:84:0x0414, B:86:0x041a, B:87:0x03f9, B:88:0x0362, B:90:0x0273, B:29:0x0204), top: B:2:0x0004, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0448 A[Catch: all -> 0x0479, TryCatch #0 {all -> 0x0479, blocks: (B:3:0x0004, B:5:0x0015, B:7:0x0047, B:8:0x0059, B:12:0x00cf, B:14:0x00d5, B:15:0x00d8, B:17:0x00e1, B:19:0x00e9, B:21:0x010b, B:23:0x0115, B:24:0x0188, B:26:0x01c3, B:27:0x01d0, B:34:0x020d, B:36:0x0217, B:39:0x00f9, B:41:0x0101, B:43:0x0227, B:46:0x026f, B:47:0x0276, B:49:0x02ca, B:50:0x02ce, B:52:0x02d4, B:54:0x02ed, B:56:0x0305, B:57:0x030c, B:59:0x031d, B:62:0x032a, B:63:0x0399, B:65:0x03c4, B:67:0x03ea, B:69:0x03f0, B:70:0x03fb, B:72:0x0409, B:73:0x0437, B:74:0x043a, B:76:0x0448, B:78:0x044e, B:79:0x0458, B:82:0x040e, B:84:0x0414, B:86:0x041a, B:87:0x03f9, B:88:0x0362, B:90:0x0273, B:29:0x0204), top: B:2:0x0004, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x040e A[Catch: all -> 0x0479, TryCatch #0 {all -> 0x0479, blocks: (B:3:0x0004, B:5:0x0015, B:7:0x0047, B:8:0x0059, B:12:0x00cf, B:14:0x00d5, B:15:0x00d8, B:17:0x00e1, B:19:0x00e9, B:21:0x010b, B:23:0x0115, B:24:0x0188, B:26:0x01c3, B:27:0x01d0, B:34:0x020d, B:36:0x0217, B:39:0x00f9, B:41:0x0101, B:43:0x0227, B:46:0x026f, B:47:0x0276, B:49:0x02ca, B:50:0x02ce, B:52:0x02d4, B:54:0x02ed, B:56:0x0305, B:57:0x030c, B:59:0x031d, B:62:0x032a, B:63:0x0399, B:65:0x03c4, B:67:0x03ea, B:69:0x03f0, B:70:0x03fb, B:72:0x0409, B:73:0x0437, B:74:0x043a, B:76:0x0448, B:78:0x044e, B:79:0x0458, B:82:0x040e, B:84:0x0414, B:86:0x041a, B:87:0x03f9, B:88:0x0362, B:90:0x0273, B:29:0x0204), top: B:2:0x0004, inners: #1 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String string;
        String str;
        String fileNameWithExtension;
        FileNameView fileNameView;
        try {
            this.f6088.f7190.f17709 = false;
            if (this.f6088.f7166.isShowing()) {
                this.f6088.f7165.setUri(this.f6066).setCookies(this.f6067);
                this.f6088.f7165.setAudioUri(this.f6069);
                this.f6088.f7165.setContentEncoding(this.f6068);
                this.f6088.f7165.setUserAgent(this.f6063);
                if (!TextUtils.isEmpty(this.f6064)) {
                    this.f6088.f7165.setReferer(this.f6064);
                    this.f6088.f7179.setTextProgrammatically(this.f6064);
                }
                this.f6088.f7165.setUseReferer(this.f6065).setLinkType(this.f6086).setSpecialType(this.f6087).setConversionNeeded(this.f6081).setRuntime(this.f6079).setM3u8(this.f6080).setIdentifier(this.f6084).setAdditionalHeaders(this.f6085).setM3u8DecryptionKeyRequired(this.f6082).setInitialUrl(this.O).setAdditionalFields(this.f6083);
                this.f6088.f7165.setM3u8EncryptedStream(this.f6075).setSplitFileType(this.f6076).setTotalPartsCount(this.f6073);
                this.f6088.f7183.setTextProgrammatically(this.f6066);
                ib0 ib0Var = this.f6088;
                View view = ib0Var.f7184;
                int i2 = ib0Var.f7165.isM3u8DecryptionKeyRequired() ? 0 : 8;
                if (view != null && view.getVisibility() != i2) {
                    view.setVisibility(i2);
                }
                if (d43.f4106.get() && ((!d43.m4749(this.f6074) && this.f6074.toLowerCase(Locale.ROOT).endsWith(".torrent")) || (!d43.m4749(this.f6077) && this.f6077.equalsIgnoreCase("application/x-bittorrent")))) {
                    if (!this.f6088.f7165.isTorrent()) {
                        Torrent torrent = new Torrent();
                        torrent.setSequential(d43.m4567(this.f6088.f7190.getApplicationContext()).f11080);
                        ib0 ib0Var2 = this.f6088;
                        ib0Var2.f7165.setDir(d43.m4505(ib0Var2.f7190.getApplicationContext(), this.f6088.f7181.toString(), 8, false));
                        ib0 ib0Var3 = this.f6088;
                        ib0Var3.O.setTextProgrammatically(ib0Var3.f7165.getDir());
                        this.f6088.f7165.setTorrent(torrent);
                        ib0 ib0Var4 = this.f6088;
                        ib0Var4.f7182.setProgress(d43.m4602(ib0Var4.f7165.getUpLimit(), true));
                        this.f6088.f7174.setVisibility(0);
                        ib0 ib0Var5 = this.f6088;
                        ib0Var5.f7175.setChecked(ib0Var5.f7165.getTorrent().isSequential());
                        this.f6088.f7175.setVisibility(0);
                    }
                    this.f6088.f7172.setEnabled(false);
                    this.f6088.f7185.setVisibility(8);
                    this.f6088.f7180.setVisibility(8);
                    this.f6088.f7173.setVisibility(8);
                    this.f6088.f7176.setVisibility(8);
                    this.f6088.f7177.setVisibility(8);
                    this.f6088.f7170.setVisibility(8);
                    if (this.f6088.f7171.get() != null) {
                        ((zi0) this.f6088.f7171.get()).m10368();
                    }
                    ib0 ib0Var6 = this.f6088;
                    Downloader downloader = ib0Var6.f7190;
                    String uri = ib0Var6.f7165.getUri();
                    String refererAny = this.f6088.f7165.getRefererAny();
                    String torrentFile = this.f6088.f7165.getTorrent().getTorrentFile();
                    ib0 ib0Var7 = this.f6088;
                    zi0 zi0Var = new zi0(downloader, uri, refererAny, torrentFile, ib0Var7.f7169, ib0Var7.f7165.isProxy());
                    this.f6088.f7171.set(zi0Var);
                    try {
                        this.f6088.f7198.execute(zi0Var);
                        return;
                    } catch (Throwable th) {
                        if (this.f6088.f7166.m7289()) {
                            return;
                        }
                        d43.m4315(this.f6088.f7190.getApplicationContext(), th.getMessage(), 1);
                        return;
                    }
                }
                this.f6088.f7174.setVisibility(8);
                this.f6088.f7175.setVisibility(8);
                this.f6088.f7172.setEnabled(true);
                this.f6088.f7185.setVisibility(0);
                this.f6088.f7180.setVisibility(0);
                this.f6088.f7173.setVisibility(0);
                this.f6088.f7176.setVisibility(0);
                this.f6088.f7177.setVisibility(0);
                boolean m4749 = d43.m4749(this.f6088.f7190.f17725);
                LinearLayout linearLayout = this.f6088.f7170;
                if (m4749) {
                    linearLayout.setVisibility(0);
                } else {
                    linearLayout.setVisibility(8);
                }
                this.f6088.f7183.setEnabled(true);
                this.f6088.f7179.setEnabled(true);
                this.f6088.f7165.resetDynamicData(true, false);
                this.f6088.f7165.setConnectOk(true);
                this.f6088.f7165.setAcceptRanges(this.f6078);
                this.f6088.f7165.setLength(this.f6071);
                this.f6088.f7165.setResume(this.f6078);
                this.f6088.f7165.setContentType(this.f6077);
                this.f6088.f7165.setType(this.f6072);
                this.f6088.f7197.clear();
                ArrayList arrayList = this.f6070;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ThreadInfo threadInfo = (ThreadInfo) it.next();
                        threadInfo.m2644(this.f6088.f7165.getUUID());
                        this.f6088.f7197.add(threadInfo);
                    }
                }
                ib0 ib0Var8 = this.f6088;
                TextView textView = ib0Var8.f7192;
                long length = ib0Var8.f7165.getLength();
                long approxLengthForM3u8 = this.f6088.f7165.getApproxLengthForM3u8(this.f6070);
                ArrayList arrayList2 = this.f6070;
                rz0.m9047(textView, length, approxLengthForM3u8, arrayList2 != null ? arrayList2.size() : 0, this.f6088.f7165.getRuntime());
                boolean z = this.f6078;
                ib0 ib0Var9 = this.f6088;
                TextView textView2 = ib0Var9.f7193;
                Downloader downloader2 = ib0Var9.f7190;
                if (z) {
                    string = downloader2.getString(R.string.link_resume, "<font color='" + d43.m4481(this.f6088.f7190.getApplicationContext()) + "'>" + this.f6088.f7190.getString(R.string.action_yes) + "</font>");
                } else {
                    string = downloader2.getString(R.string.link_resume, "<font color='" + d43.m4482(this.f6088.f7190.getApplicationContext()) + "'>" + this.f6088.f7190.getString(R.string.action_no) + "</font>");
                }
                textView2.setText(Html.fromHtml(string));
                this.f6088.f7191.setVisibility(8);
                this.f6088.f7196.setText("");
                this.f6088.f7196.setTag("");
                this.f6088.f7196.setVisibility(8);
                ib0 ib0Var10 = this.f6088;
                if (ib0Var10.f7190.f17724) {
                    ib0Var10.f7165.setNameOrig(this.f6074);
                    ib0 ib0Var11 = this.f6088;
                    ib0Var11.f7165.setNameTitle(d43.m4587(ib0Var11.f7190.f17722, d43.m4542(this.f6074, false)));
                    CheckBox checkBox = this.f6088.f7194;
                    if (checkBox.getVisibility() == 0 && checkBox.isChecked()) {
                        str = this.f6088.f7165.getNameTitle();
                        fileNameWithExtension = this.f6088.f7172.getFileNameWithExtension();
                        if (fileNameWithExtension.length() <= 0) {
                            if (!fileNameWithExtension.contains(".") && str.contains(".")) {
                                fileNameView = this.f6088.f7172;
                                str = fileNameWithExtension + str.substring(str.lastIndexOf(46));
                            }
                            ib0 ib0Var12 = this.f6088;
                            Downloader downloader3 = ib0Var12.f7190;
                            View view2 = ib0Var12.f7195;
                            View view3 = ib0Var12.f7189;
                            DownloadInfo downloadInfo = ib0Var12.f7165;
                            ArrayList arrayList3 = this.f6070;
                            downloader3.m10704(view2, view3, downloadInfo, (arrayList3 != null || arrayList3.size() <= 0) ? null : (ThreadInfo) this.f6070.get(0));
                            ib0 ib0Var13 = this.f6088;
                            mi1 mi1Var = ib0Var13.f7166;
                            mi1Var.m7278(ib0Var13.f7190.getString(R.string.start));
                            mi1Var.m7277(this.f6088.f7190.getString(R.string.add));
                        }
                        fileNameView = this.f6088.f7172;
                        fileNameView.setFileName(str);
                        ib0 ib0Var122 = this.f6088;
                        Downloader downloader32 = ib0Var122.f7190;
                        View view22 = ib0Var122.f7195;
                        View view32 = ib0Var122.f7189;
                        DownloadInfo downloadInfo2 = ib0Var122.f7165;
                        ArrayList arrayList32 = this.f6070;
                        downloader32.m10704(view22, view32, downloadInfo2, (arrayList32 != null || arrayList32.size() <= 0) ? null : (ThreadInfo) this.f6070.get(0));
                        ib0 ib0Var132 = this.f6088;
                        mi1 mi1Var2 = ib0Var132.f7166;
                        mi1Var2.m7278(ib0Var132.f7190.getString(R.string.start));
                        mi1Var2.m7277(this.f6088.f7190.getString(R.string.add));
                    }
                }
                str = this.f6074;
                fileNameWithExtension = this.f6088.f7172.getFileNameWithExtension();
                if (fileNameWithExtension.length() <= 0) {
                }
                fileNameView.setFileName(str);
                ib0 ib0Var1222 = this.f6088;
                Downloader downloader322 = ib0Var1222.f7190;
                View view222 = ib0Var1222.f7195;
                View view322 = ib0Var1222.f7189;
                DownloadInfo downloadInfo22 = ib0Var1222.f7165;
                ArrayList arrayList322 = this.f6070;
                downloader322.m10704(view222, view322, downloadInfo22, (arrayList322 != null || arrayList322.size() <= 0) ? null : (ThreadInfo) this.f6070.get(0));
                ib0 ib0Var1322 = this.f6088;
                mi1 mi1Var22 = ib0Var1322.f7166;
                mi1Var22.m7278(ib0Var1322.f7190.getString(R.string.start));
                mi1Var22.m7277(this.f6088.f7190.getString(R.string.add));
            }
        } catch (Throwable unused) {
        }
    }
}
