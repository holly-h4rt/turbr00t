package i;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.Credential;
import com.dropbox.core.util.IOUtil;
import com.frostwire.jlibtorrent.AnnounceEntry;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.error_code;
import com.turbr00t.idm.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zi0 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final boolean f17326;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final aj0 f17327;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Context f17329;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public String f17330;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String f17331;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f17332;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f17328 = false;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final AtomicReference f17333 = new AtomicReference();

    public zi0(Context context, String str, String str2, String str3, aj0 aj0Var, boolean z) {
        this.f17329 = context;
        this.f17330 = str;
        this.f17332 = str2;
        this.f17331 = str3;
        this.f17327 = aj0Var;
        this.f17326 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m10367();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(25:153|(1:435)(2:157|(16:328|329|330|331|332|333|334|(11:335|(3:337|338|340)(1:356)|342|343|344|345|346|(1:348)|349|350|351)|357|358|359|360|(7:362|(2:415|416)|364|(4:367|(3:369|370|371)(1:373)|372|365)|374|375|(6:377|(1:379)|384|385|386|387)(11:391|392|393|394|395|396|(2:403|404)|398|399|400|401))(4:417|(1:419)(2:422|(1:424)(2:425|421))|420|421)|388|192|193)(1:159))|160|161|162|163|164|(2:318|319)(1:166)|167|168|(1:170)|171|(1:173)(1:317)|(1:175)(1:316)|176|177|178|(1:180)|181|(1:183)(1:301)|184|(2:219|(1:300)(14:223|224|225|227|228|229|230|231|(2:232|(1:235)(1:234))|236|237|238|(11:240|(4:243|(2:245|246)(1:248)|247|241)|249|250|(1:252)|253|(1:255)|257|258|259|260)(5:275|276|277|(1:279)(2:282|(1:284))|280)|261))(2:188|(1:190)(3:194|(1:196)(2:198|(1:200)(2:201|(1:203)(2:204|(1:218)(6:208|209|210|(3:212|213|214)|216|214))))|197))|191|192|193) */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x07bf, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x07c0, code lost:
    
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x07c7, code lost:
    
        if (r0.getMessage() != null) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x07c9, code lost:
    
        r0 = r12.getString(com.turbr00t.idm.R.string.some_error_occurred);
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x07d5, code lost:
    
        r45.f17327.mo3510(r45.f17330, "", null, "", 0, null, 2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x07ea, code lost:
    
        r2 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x07d1, code lost:
    
        r0 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x07ef, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x07f0, code lost:
    
        i.d43.m4387(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x07f3, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x07c2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x0497, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x0484, code lost:
    
        r16 = "";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0251 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04ac A[Catch: all -> 0x07c2, TryCatch #17 {all -> 0x07c2, blocks: (B:164:0x0486, B:319:0x048e, B:168:0x049a, B:170:0x04ac, B:171:0x04ae, B:173:0x04bb, B:175:0x04c6, B:176:0x04cf), top: B:163:0x0486 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x04bb A[Catch: all -> 0x07c2, TryCatch #17 {all -> 0x07c2, blocks: (B:164:0x0486, B:319:0x048e, B:168:0x049a, B:170:0x04ac, B:171:0x04ae, B:173:0x04bb, B:175:0x04c6, B:176:0x04cf), top: B:163:0x0486 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04c6 A[Catch: all -> 0x07c2, TryCatch #17 {all -> 0x07c2, blocks: (B:164:0x0486, B:319:0x048e, B:168:0x049a, B:170:0x04ac, B:171:0x04ae, B:173:0x04bb, B:175:0x04c6, B:176:0x04cf), top: B:163:0x0486 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04f0 A[Catch: all -> 0x07bf, TryCatch #16 {all -> 0x07bf, blocks: (B:178:0x04ea, B:180:0x04f0, B:181:0x04f6, B:184:0x051a, B:186:0x054c, B:188:0x0552, B:190:0x055a, B:194:0x0578, B:196:0x0580, B:197:0x0621, B:198:0x058d, B:200:0x0595, B:201:0x05a2, B:203:0x05aa, B:204:0x05b6, B:206:0x05be, B:208:0x05c6, B:214:0x0611, B:218:0x0616, B:219:0x0631, B:221:0x0639, B:223:0x0655, B:261:0x078c, B:273:0x0797, B:274:0x07a0, B:296:0x0647, B:298:0x064d, B:300:0x07a1, B:266:0x0765, B:268:0x076b, B:269:0x0777, B:271:0x0773), top: B:177:0x04ea, inners: #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x076b A[Catch: all -> 0x0796, TryCatch #28 {all -> 0x0796, blocks: (B:266:0x0765, B:268:0x076b, B:269:0x0777, B:271:0x0773), top: B:265:0x0765, outer: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0773 A[Catch: all -> 0x0796, TryCatch #28 {all -> 0x0796, blocks: (B:266:0x0765, B:268:0x076b, B:269:0x0777, B:271:0x0773), top: B:265:0x0765, outer: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x07c9 A[Catch: all -> 0x07ef, TryCatch #5 {all -> 0x07ef, blocks: (B:305:0x07c3, B:307:0x07c9, B:308:0x07d5, B:311:0x07d1), top: B:304:0x07c3, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x07d1 A[Catch: all -> 0x07ef, TryCatch #5 {all -> 0x07ef, blocks: (B:305:0x07c3, B:307:0x07c9, B:308:0x07d5, B:311:0x07d1), top: B:304:0x07c3, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x044e A[Catch: all -> 0x046e, TryCatch #4 {all -> 0x046e, blocks: (B:346:0x0442, B:348:0x044e, B:349:0x045a), top: B:345:0x0442, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02c6 A[Catch: all -> 0x07f4, TryCatch #11 {all -> 0x07f4, blocks: (B:3:0x000f, B:6:0x002a, B:8:0x0030, B:13:0x0051, B:15:0x0057, B:17:0x005f, B:18:0x0069, B:19:0x007d, B:21:0x0083, B:23:0x0093, B:28:0x009b, B:31:0x00a5, B:33:0x00b7, B:34:0x00c0, B:36:0x00ce, B:38:0x00e4, B:39:0x00ed, B:41:0x00fa, B:43:0x010a, B:44:0x0113, B:45:0x0146, B:46:0x015c, B:48:0x010f, B:50:0x011a, B:52:0x0122, B:54:0x012a, B:59:0x013d, B:60:0x014e, B:62:0x016b, B:64:0x0173, B:66:0x0179, B:68:0x0185, B:70:0x0196, B:72:0x01a0, B:73:0x01a9, B:75:0x01a5, B:76:0x01bd, B:79:0x01c9, B:81:0x01d3, B:83:0x01e1, B:85:0x01ec, B:88:0x01ef, B:95:0x02bc, B:97:0x02c6, B:98:0x02cf, B:155:0x02e3, B:157:0x02e9, B:388:0x042b, B:192:0x07eb, B:350:0x0467, B:354:0x046f, B:355:0x0475, B:313:0x07f0, B:314:0x07f3, B:346:0x0442, B:348:0x044e, B:349:0x045a, B:305:0x07c3, B:307:0x07c9, B:308:0x07d5, B:311:0x07d1, B:12:0x0048), top: B:2:0x000f, inners: #4, #5, #31 }] */
    /* JADX WARN: Type inference failed for: r14v3, types: [i.w52] */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r3v59, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10367() {
        CharSequence charSequence;
        ?? r33;
        ByteArrayOutputStream byteArrayOutputStream;
        String str;
        StringBuilder sb;
        ?? m4590;
        String m4536;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        TorrentInfo torrentInfo;
        aj0 aj0Var;
        String str2;
        String string;
        String message;
        String basicAuthorization;
        CharSequence charSequence2;
        InputStream inputStream2;
        TorrentInfo torrentInfo2;
        CharSequence charSequence3;
        String str3;
        CharSequence charSequence4;
        byte[] bArr;
        TorrentInfo torrentInfo3;
        String str4;
        String substring;
        CharSequence charSequence5;
        CharSequence charSequence6;
        TorrentInfo torrentInfo4;
        TorrentInfo torrentInfo5;
        boolean z;
        aj0 aj0Var2;
        String string2;
        String str5;
        String str6;
        String str7;
        String str8;
        wq m7039;
        TorrentInfo torrentInfo6;
        String str9 = this.f17332;
        Context context = this.f17329;
        try {
            lx0 lx0Var = new lx0(this.f17330);
            ByteArrayOutputStream byteArrayOutputStream2 = null;
            r10 = null;
            TorrentInfo torrentInfo7 = null;
            r10 = null;
            String[] strArr = null;
            TorrentInfo torrentInfo8 = null;
            ByteArrayOutputStream byteArrayOutputStream3 = null;
            r10 = null;
            FileOutputStream fileOutputStream2 = null;
            String str10 = "";
            if (lx0Var.m7014()) {
                if (!lx0Var.m7024()) {
                    this.f17327.mo3510(this.f17330, "", null, lx0Var.m7008(), 0L, null, 2, context.getString(R.string.torrent_file_invalid));
                    return;
                }
                try {
                    torrentInfo6 = new TorrentInfo(lx0Var.m7038());
                } catch (Throwable unused) {
                    boolean z2 = lx0Var.f9191.canRead() || !((m7039 = lx0Var.m7039(lx0.f9183)) == null || TextUtils.isEmpty((String) m7039.f15862));
                    String str11 = this.f17330;
                    aj0Var2 = this.f17327;
                    if (z2) {
                        String m7008 = lx0Var.m7008();
                        str7 = str11;
                        str8 = m7008;
                    } else {
                        String m70082 = lx0Var.m7008();
                        string2 = context.getString(R.string.permission_denied);
                        str5 = str11;
                        str6 = m70082;
                    }
                }
                if (!torrentInfo6.isValid()) {
                    str10 = z41.m10297(torrentInfo6);
                    str8 = !d43.m4749(torrentInfo6.name()) ? torrentInfo6.name() : lx0Var.m7008();
                    aj0Var2 = this.f17327;
                    str7 = this.f17330;
                    torrentInfo7 = torrentInfo6;
                    string2 = context.getString(R.string.torrent_file_invalid);
                    str6 = str8;
                    str5 = str7;
                    aj0Var2.mo3510(str5, str10, torrentInfo7, str6, 0L, null, 2, string2);
                    return;
                }
                if (d43.m4749(this.f17331)) {
                    this.f17331 = d43.m4643(context, z41.m10297(torrentInfo6));
                }
                File file = new File(this.f17331);
                ArrayList arrayList = new ArrayList();
                Iterator<AnnounceEntry> it = torrentInfo6.trackers().iterator();
                while (it.hasNext()) {
                    AnnounceEntry next = it.next();
                    if (!d43.m4749(next.url())) {
                        arrayList.add(next.url());
                    }
                }
                boolean m7040 = lx0Var.m7040(file);
                String str12 = this.f17330;
                aj0 aj0Var3 = this.f17327;
                if (m7040) {
                    aj0Var3.mo3510(str12, z41.m10297(torrentInfo6), torrentInfo6, torrentInfo6.name(), torrentInfo6.totalSize(), arrayList.size() > 0 ? (String[]) arrayList.toArray(new String[0]) : null, 1, "");
                    return;
                } else {
                    aj0Var3.mo3510(str12, z41.m10297(torrentInfo6), torrentInfo6, torrentInfo6.name(), torrentInfo6.totalSize(), arrayList.size() > 0 ? (String[]) arrayList.toArray(new String[0]) : null, 2, context.getString(R.string.torrent_copy_error));
                    return;
                }
            }
            Uri parse = Uri.parse(this.f17330);
            if (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("magnet")) {
                error_code error_codeVar = new error_code();
                add_torrent_params parse_magnet_uri = add_torrent_params.parse_magnet_uri(this.f17330, error_codeVar);
                if (error_codeVar.value() != 0) {
                    this.f17327.mo3510(this.f17330, z41.m10296(parse_magnet_uri), null, parse_magnet_uri.getName(), 0L, null, 2, error_codeVar.message() == null ? context.getString(R.string.some_error_occurred) : error_codeVar.message());
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                if (parse_magnet_uri.get_trackers() != null) {
                    for (int i2 = 0; i2 < parse_magnet_uri.get_trackers().size(); i2++) {
                        if (!d43.m4749(parse_magnet_uri.get_trackers().get(i2))) {
                            arrayList2.add(parse_magnet_uri.get_trackers().get(i2));
                        }
                    }
                }
                String name = parse_magnet_uri.getName();
                String m10296 = z41.m10296(parse_magnet_uri);
                long j = 0;
                if (!d43.m4749(m10296)) {
                    try {
                        torrentInfo5 = new TorrentInfo(new File(d43.m4643(context, m10296)));
                    } catch (Throwable unused2) {
                        torrentInfo5 = null;
                    }
                    if (torrentInfo5.isValid()) {
                        try {
                            name = torrentInfo5.name();
                            j = torrentInfo5.totalSize();
                            Iterator<AnnounceEntry> it2 = torrentInfo5.trackers().iterator();
                            while (it2.hasNext()) {
                                AnnounceEntry next2 = it2.next();
                                if (!d43.m4749(next2.url()) && !arrayList2.contains(next2.url())) {
                                    arrayList2.add(next2.url());
                                }
                            }
                        } catch (Throwable unused3) {
                        }
                        z = true;
                        if (!z) {
                            try {
                                if (!this.f17328 && d43.m4567(context).m7950()) {
                                    DownloadInfo downloadInfo = new DownloadInfo();
                                    lc1 lc1Var = new lc1(context);
                                    lc1Var.start();
                                    ArrayList arrayList3 = new ArrayList();
                                    torrentInfo5 = lc1Var.m6759(m10296, this.f17330, downloadInfo, this.f17327, arrayList3);
                                    if (arrayList3.size() > 0) {
                                        Iterator it3 = arrayList3.iterator();
                                        while (it3.hasNext()) {
                                            String str13 = (String) it3.next();
                                            if (!arrayList2.contains(str13)) {
                                                arrayList2.add(str13);
                                            }
                                        }
                                    }
                                    j = downloadInfo.getLength();
                                    name = downloadInfo.getName();
                                    p7.m8078().m8121(new n1(lc1Var, 28));
                                }
                            } catch (Throwable unused4) {
                            }
                        }
                        torrentInfo4 = torrentInfo5;
                        this.f17327.mo3510(this.f17330, m10296, torrentInfo4, name, j, arrayList2.size() > 0 ? (String[]) arrayList2.toArray(new String[0]) : null, 1, "");
                        return;
                    }
                    z = false;
                    if (!z) {
                    }
                    torrentInfo4 = torrentInfo5;
                    this.f17327.mo3510(this.f17330, m10296, torrentInfo4, name, j, arrayList2.size() > 0 ? (String[]) arrayList2.toArray(new String[0]) : null, 1, "");
                    return;
                }
                torrentInfo4 = null;
                this.f17327.mo3510(this.f17330, m10296, torrentInfo4, name, j, arrayList2.size() > 0 ? (String[]) arrayList2.toArray(new String[0]) : null, 1, "");
                return;
            }
            if (parse == null || parse.getScheme() == null) {
                charSequence = "/";
                r33 = 1;
            } else {
                r33 = 1;
                if (parse.getScheme().equalsIgnoreCase("content")) {
                    try {
                        inputStream2 = context.getContentResolver().openInputStream(Uri.parse(this.f17330));
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                bArr = new byte[8192];
                            } catch (Throwable unused5) {
                                charSequence4 = "/";
                            }
                        } catch (Throwable unused6) {
                            charSequence2 = "/";
                            torrentInfo2 = null;
                            charSequence3 = charSequence2;
                            InputStream inputStream3 = inputStream2;
                            try {
                                aj0 aj0Var4 = this.f17327;
                                str3 = this.f17330;
                                if (str3.contains(charSequence3)) {
                                }
                                aj0Var4.mo3510(str3, "", torrentInfo2, str10, 0L, null, 2, context.getString(R.string.torrent_file_invalid));
                                return;
                            } finally {
                                d43.m4387(inputStream3);
                            }
                        }
                    } catch (Throwable unused7) {
                        charSequence2 = "/";
                        inputStream2 = null;
                    }
                    while (true) {
                        int read = inputStream2.read(bArr);
                        if (read < 0) {
                            break;
                        }
                        try {
                            byteArrayOutputStream.write(bArr, 0, read);
                        } catch (Throwable unused8) {
                            charSequence6 = "/";
                        }
                        charSequence4 = charSequence6;
                        torrentInfo2 = torrentInfo8;
                        byteArrayOutputStream3 = byteArrayOutputStream;
                        charSequence3 = charSequence4;
                        InputStream inputStream32 = inputStream2;
                        aj0 aj0Var42 = this.f17327;
                        str3 = this.f17330;
                        if (str3.contains(charSequence3)) {
                            String str14 = this.f17330;
                            str10 = str14.substring(str14.lastIndexOf(47) + 1);
                        }
                        aj0Var42.mo3510(str3, "", torrentInfo2, str10, 0L, null, 2, context.getString(R.string.torrent_file_invalid));
                        return;
                    }
                    ?? byteArray = byteArrayOutputStream.toByteArray();
                    TorrentInfo torrentInfo9 = new TorrentInfo(d43.m4336(byteArray));
                    try {
                        try {
                            if (torrentInfo9.isValid()) {
                                if (d43.m4749(this.f17331)) {
                                    try {
                                        this.f17331 = d43.m4643(context, z41.m10297(torrentInfo9));
                                    } catch (Throwable unused9) {
                                        torrentInfo3 = torrentInfo9;
                                        charSequence5 = "/";
                                        torrentInfo8 = torrentInfo3;
                                        charSequence6 = charSequence5;
                                        charSequence4 = charSequence6;
                                        torrentInfo2 = torrentInfo8;
                                        byteArrayOutputStream3 = byteArrayOutputStream;
                                        charSequence3 = charSequence4;
                                        InputStream inputStream322 = inputStream2;
                                        aj0 aj0Var422 = this.f17327;
                                        str3 = this.f17330;
                                        if (str3.contains(charSequence3)) {
                                        }
                                        aj0Var422.mo3510(str3, "", torrentInfo2, str10, 0L, null, 2, context.getString(R.string.torrent_file_invalid));
                                        return;
                                    }
                                }
                                lx0 lx0Var2 = new lx0(this.f17331);
                                ArrayList arrayList4 = new ArrayList();
                                Iterator<AnnounceEntry> it4 = torrentInfo9.trackers().iterator();
                                while (it4.hasNext()) {
                                    AnnounceEntry next3 = it4.next();
                                    if (!d43.m4749(next3.url())) {
                                        arrayList4.add(next3.url());
                                    }
                                }
                                try {
                                    if (lx0.m6981(lx0Var2.m7011(), byteArray)) {
                                        String str15 = this.f17331;
                                        this.f17330 = str15;
                                        try {
                                            this.f17327.mo3510(str15, z41.m10297(torrentInfo9), torrentInfo9, torrentInfo9.name(), torrentInfo9.totalSize(), arrayList4.size() > 0 ? (String[]) arrayList4.toArray(new String[0]) : null, 1, "");
                                        } catch (Throwable unused10) {
                                            torrentInfo3 = torrentInfo9;
                                            charSequence5 = "/";
                                            torrentInfo8 = torrentInfo3;
                                            charSequence6 = charSequence5;
                                            charSequence4 = charSequence6;
                                            torrentInfo2 = torrentInfo8;
                                            byteArrayOutputStream3 = byteArrayOutputStream;
                                            charSequence3 = charSequence4;
                                            InputStream inputStream3222 = inputStream2;
                                            aj0 aj0Var4222 = this.f17327;
                                            str3 = this.f17330;
                                            if (str3.contains(charSequence3)) {
                                            }
                                            aj0Var4222.mo3510(str3, "", torrentInfo2, str10, 0L, null, 2, context.getString(R.string.torrent_file_invalid));
                                            return;
                                        }
                                    } else {
                                        torrentInfo3 = torrentInfo9;
                                        try {
                                            aj0 aj0Var5 = this.f17327;
                                            charSequence5 = "/";
                                            try {
                                                String str16 = this.f17330;
                                                String m10297 = z41.m10297(torrentInfo3);
                                                String name2 = torrentInfo3.name();
                                                long j2 = torrentInfo3.totalSize();
                                                if (arrayList4.size() > 0) {
                                                    try {
                                                        strArr = (String[]) arrayList4.toArray(new String[0]);
                                                    } catch (Throwable unused11) {
                                                        torrentInfo8 = torrentInfo3;
                                                        charSequence6 = charSequence5;
                                                        charSequence4 = charSequence6;
                                                        torrentInfo2 = torrentInfo8;
                                                        byteArrayOutputStream3 = byteArrayOutputStream;
                                                        charSequence3 = charSequence4;
                                                        InputStream inputStream32222 = inputStream2;
                                                        aj0 aj0Var42222 = this.f17327;
                                                        str3 = this.f17330;
                                                        if (str3.contains(charSequence3)) {
                                                        }
                                                        aj0Var42222.mo3510(str3, "", torrentInfo2, str10, 0L, null, 2, context.getString(R.string.torrent_file_invalid));
                                                        return;
                                                    }
                                                }
                                                aj0Var5.mo3510(str16, m10297, torrentInfo3, name2, j2, strArr, 2, context.getString(R.string.torrent_copy_error));
                                            } catch (Throwable unused12) {
                                                byteArray = charSequence5;
                                                torrentInfo8 = torrentInfo3;
                                                charSequence4 = byteArray;
                                                torrentInfo2 = torrentInfo8;
                                                byteArrayOutputStream3 = byteArrayOutputStream;
                                                charSequence3 = charSequence4;
                                                InputStream inputStream322222 = inputStream2;
                                                aj0 aj0Var422222 = this.f17327;
                                                str3 = this.f17330;
                                                if (str3.contains(charSequence3)) {
                                                }
                                                aj0Var422222.mo3510(str3, "", torrentInfo2, str10, 0L, null, 2, context.getString(R.string.torrent_file_invalid));
                                                return;
                                            }
                                        } catch (Throwable unused13) {
                                            byteArray = "/";
                                            torrentInfo8 = torrentInfo3;
                                            charSequence4 = byteArray;
                                            torrentInfo2 = torrentInfo8;
                                            byteArrayOutputStream3 = byteArrayOutputStream;
                                            charSequence3 = charSequence4;
                                            InputStream inputStream3222222 = inputStream2;
                                            aj0 aj0Var4222222 = this.f17327;
                                            str3 = this.f17330;
                                            if (str3.contains(charSequence3)) {
                                            }
                                            aj0Var4222222.mo3510(str3, "", torrentInfo2, str10, 0L, null, 2, context.getString(R.string.torrent_file_invalid));
                                            return;
                                        }
                                    }
                                } catch (Throwable unused14) {
                                    byteArray = "/";
                                    torrentInfo3 = torrentInfo9;
                                }
                            } else {
                                String m102972 = z41.m10297(torrentInfo9);
                                if (!d43.m4749(torrentInfo9.name())) {
                                    substring = torrentInfo9.name();
                                } else if (this.f17330.contains("/")) {
                                    String str17 = this.f17330;
                                    substring = str17.substring(str17.lastIndexOf(47) + 1);
                                } else {
                                    str4 = "";
                                    this.f17327.mo3510(this.f17330, m102972, torrentInfo9, str4, 0L, null, 2, context.getString(R.string.torrent_file_invalid));
                                }
                                str4 = substring;
                                this.f17327.mo3510(this.f17330, m102972, torrentInfo9, str4, 0L, null, 2, context.getString(R.string.torrent_file_invalid));
                            }
                            d43.m4387(inputStream2);
                            d43.m4387(byteArrayOutputStream);
                            return;
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        torrentInfo3 = torrentInfo9;
                    }
                } else {
                    charSequence = "/";
                }
            }
            String str18 = d43.m4480(this.f17330);
            Credential credential = d43.m4478(this.f17330);
            if (credential != null) {
                try {
                    basicAuthorization = credential.getBasicAuthorization();
                } catch (Exception unused17) {
                    str = "";
                    String m4525 = d43.m4525(context);
                    int m7904 = d43.m4567(context).m7904();
                    if (TextUtils.isEmpty(str9)) {
                    }
                    String str19 = str9;
                    sb = new StringBuilder();
                    m4590 = d43.m4590(sb, this.f17330, this.f17326, str18, str, credential == null ? credential.getUsername() : null, credential == null ? credential.getPassword() : null, m4525, null, str19, m7904, "bytes=0-", d43.f4076, true, new AtomicBoolean(false), null, this.f17333, null);
                    if (sb.length() > 0) {
                    }
                    String mo8325 = m4590.mo8325();
                    String mo8315 = m4590.mo8315();
                    CharSequence[] charSequenceArr = new CharSequence[3];
                    charSequenceArr[0] = sb;
                    charSequenceArr[r33] = mo8325;
                    charSequenceArr[2] = mo8315;
                    String m4476 = d43.m4476(d43.m4429(charSequenceArr), m4590, d43.m4484(m4590, m4590.mo8313() != 206 ? r33 : false));
                    String mo83252 = m4590.mo8325();
                    String mo83152 = m4590.mo8315();
                    CharSequence[] charSequenceArr2 = new CharSequence[3];
                    charSequenceArr2[0] = sb;
                    charSequenceArr2[r33] = mo83252;
                    charSequenceArr2[2] = mo83152;
                    m4536 = d43.m4536(d43.m4429(charSequenceArr2), m4590.header("Content-Disposition"), m4476, null);
                    if (m4590.mo8313() != 200) {
                    }
                    if (d43.m4749(m4536)) {
                    }
                    this.f17327.mo3510(this.f17330, "", null, "", 0L, null, 2, context.getString(R.string.torrent_link_invalid));
                    byteArrayOutputStream = m4590;
                    d43.m4387(byteArrayOutputStream);
                    return;
                }
            } else {
                basicAuthorization = "";
            }
            str = basicAuthorization;
            String m45252 = d43.m4525(context);
            int m79042 = d43.m4567(context).m7904();
            if (TextUtils.isEmpty(str9)) {
                str9 = this.f17330;
            }
            String str192 = str9;
            sb = new StringBuilder();
            m4590 = d43.m4590(sb, this.f17330, this.f17326, str18, str, credential == null ? credential.getUsername() : null, credential == null ? credential.getPassword() : null, m45252, null, str192, m79042, "bytes=0-", d43.f4076, true, new AtomicBoolean(false), null, this.f17333, null);
            if (sb.length() > 0) {
                this.f17330 = sb.toString();
            }
            String mo83253 = m4590.mo8325();
            String mo83153 = m4590.mo8315();
            CharSequence[] charSequenceArr3 = new CharSequence[3];
            charSequenceArr3[0] = sb;
            charSequenceArr3[r33] = mo83253;
            charSequenceArr3[2] = mo83153;
            String m44762 = d43.m4476(d43.m4429(charSequenceArr3), m4590, d43.m4484(m4590, m4590.mo8313() != 206 ? r33 : false));
            String mo832522 = m4590.mo8325();
            String mo831522 = m4590.mo8315();
            CharSequence[] charSequenceArr22 = new CharSequence[3];
            charSequenceArr22[0] = sb;
            charSequenceArr22[r33] = mo832522;
            charSequenceArr22[2] = mo831522;
            m4536 = d43.m4536(d43.m4429(charSequenceArr22), m4590.header("Content-Disposition"), m44762, null);
            if (m4590.mo8313() != 200 || m4590.mo8313() == 206) {
                if (!(d43.m4749(m4536) && m4536.toLowerCase(Locale.ROOT).endsWith(".torrent")) && (d43.m4749(m44762) || !m44762.equalsIgnoreCase("application/x-bittorrent"))) {
                    this.f17327.mo3510(this.f17330, "", null, "", 0L, null, 2, context.getString(R.string.torrent_link_invalid));
                } else {
                    lx0 lx0Var3 = new lx0(File.createTempFile("torrent", null, context.getCacheDir()));
                    try {
                        inputStream = m4590.body().mo8306();
                        try {
                            fileOutputStream = lx0Var3.m7025(null);
                            try {
                                byte[] bArr2 = new byte[IOUtil.DEFAULT_COPY_BUFFER_SIZE];
                                while (true) {
                                    int read2 = inputStream.read(bArr2);
                                    if (read2 == -1) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr2, 0, read2);
                                    }
                                }
                                d43.m4387(inputStream);
                                d43.m4387(fileOutputStream);
                                TorrentInfo torrentInfo10 = new TorrentInfo(lx0Var3.m7011());
                                try {
                                    if (torrentInfo10.isValid()) {
                                        ArrayList arrayList5 = new ArrayList();
                                        Iterator<AnnounceEntry> it5 = torrentInfo10.trackers().iterator();
                                        while (it5.hasNext()) {
                                            AnnounceEntry next4 = it5.next();
                                            if (!d43.m4749(next4.url())) {
                                                arrayList5.add(next4.url());
                                            }
                                        }
                                        if (d43.m4749(this.f17331)) {
                                            this.f17331 = d43.m4643(context, z41.m10297(torrentInfo10));
                                        }
                                        lx0Var3.m7040(new File(this.f17331));
                                        try {
                                            this.f17327.mo3510(this.f17330, z41.m10297(torrentInfo10), torrentInfo10, torrentInfo10.name(), torrentInfo10.totalSize(), arrayList5.size() > 0 ? (String[]) arrayList5.toArray(new String[0]) : null, 1, "");
                                        } catch (Throwable th) {
                                            th = th;
                                            torrentInfo = torrentInfo10;
                                            try {
                                                this.f17327.mo3510(this.f17330, "", torrentInfo, "", 0L, null, 2, th.getMessage() == null ? context.getString(R.string.some_error_occurred) : th.getMessage());
                                                d43.m4387(inputStream);
                                                d43.m4387(fileOutputStream);
                                                lx0Var3.m7000();
                                                byteArrayOutputStream = m4590;
                                                d43.m4387(byteArrayOutputStream);
                                                return;
                                            } catch (Throwable th2) {
                                                d43.m4387(inputStream);
                                                d43.m4387(fileOutputStream);
                                                lx0Var3.m7000();
                                                throw th2;
                                            }
                                        }
                                    } else {
                                        torrentInfo = torrentInfo10;
                                        try {
                                            lx0Var3.m7000();
                                            String m102973 = z41.m10297(torrentInfo);
                                            if (!d43.m4749(torrentInfo.name())) {
                                                str10 = torrentInfo.name();
                                            } else if (this.f17330.contains(charSequence)) {
                                                String str20 = this.f17330;
                                                str10 = str20.substring(str20.lastIndexOf(47) + 1);
                                            }
                                            this.f17327.mo3510(this.f17330, m102973, torrentInfo, str10, 0L, null, 2, context.getString(R.string.torrent_file_invalid));
                                        } catch (Throwable th3) {
                                            th = th3;
                                            this.f17327.mo3510(this.f17330, "", torrentInfo, "", 0L, null, 2, th.getMessage() == null ? context.getString(R.string.some_error_occurred) : th.getMessage());
                                            d43.m4387(inputStream);
                                            d43.m4387(fileOutputStream);
                                            lx0Var3.m7000();
                                            byteArrayOutputStream = m4590;
                                            d43.m4387(byteArrayOutputStream);
                                            return;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    torrentInfo = torrentInfo10;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                fileOutputStream2 = fileOutputStream;
                                fileOutputStream = fileOutputStream2;
                                torrentInfo = null;
                                this.f17327.mo3510(this.f17330, "", torrentInfo, "", 0L, null, 2, th.getMessage() == null ? context.getString(R.string.some_error_occurred) : th.getMessage());
                                d43.m4387(inputStream);
                                d43.m4387(fileOutputStream);
                                lx0Var3.m7000();
                                byteArrayOutputStream = m4590;
                                d43.m4387(byteArrayOutputStream);
                                return;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        inputStream = null;
                    }
                    d43.m4387(inputStream);
                    d43.m4387(fileOutputStream);
                    lx0Var3.m7000();
                }
            } else if (m4590.mo8313() == 401) {
                this.f17327.mo3510(this.f17330, "", null, "", 0L, null, 2, context.getString(R.string.invalid_login_credentials_missing_browser_cookies));
            } else {
                if (m4590.mo8313() == 404) {
                    aj0Var = this.f17327;
                    str2 = this.f17330;
                    string = context.getString(R.string.file_not_found_server);
                } else if (m4590.mo8313() == 403) {
                    aj0Var = this.f17327;
                    str2 = this.f17330;
                    string = context.getString(R.string.access_forbidden_server);
                } else if (m4590.mo8313() == 407) {
                    aj0Var = this.f17327;
                    str2 = this.f17330;
                    string = context.getString(R.string.proxy_requires_auth);
                } else if (m4590.mo8313() == 410 || m4590.mo8313() == 400) {
                    aj0Var = this.f17327;
                    str2 = this.f17330;
                    string = context.getString(R.string.download_link_expired);
                } else {
                    String str21 = context.getString(R.string.unsupported_response_code) + ": " + m4590.mo8313();
                    try {
                        message = m4590.message();
                    } catch (Throwable unused18) {
                    }
                    if (!d43.m4749(message)) {
                        string = str21 + ", " + context.getString(R.string.error_message) + ": " + message;
                        aj0Var = this.f17327;
                        str2 = this.f17330;
                    }
                    string = str21;
                    aj0Var = this.f17327;
                    str2 = this.f17330;
                }
                aj0Var.mo3510(str2, "", null, "", 0L, null, 2, string);
            }
            byteArrayOutputStream = m4590;
            d43.m4387(byteArrayOutputStream);
            return;
        } catch (Throwable th8) {
            this.f17327.mo3510(this.f17330, "", null, "", 0L, null, 2, th8.getMessage() != null ? context.getString(R.string.some_error_occurred) : th8.getMessage());
        }
        this.f17327.mo3510(this.f17330, "", null, "", 0L, null, 2, th8.getMessage() != null ? context.getString(R.string.some_error_occurred) : th8.getMessage());
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10368() {
        this.f17327.f2750.set(true);
        try {
            xm xmVar = (xm) this.f17333.get();
            if (xmVar != null) {
                xmVar.cancel();
            }
        } catch (Throwable unused) {
        }
    }
}
