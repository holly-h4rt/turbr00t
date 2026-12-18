package i;

import acr.browser.lightning.view.FileNameView;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.Xml;
import android.widget.TextView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Downloader;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gb implements lu {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f6061;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f6062;

    public gb(int i2, ArrayList arrayList) {
        if (i2 != 4) {
            this.f6061 = 0;
        }
        this.f6062 = arrayList;
    }

    public gb(int i2, boolean z) {
        if (i2 != 7) {
            this.f6061 = 1;
            this.f6062 = Collections.singletonList(null);
        } else {
            this.f6061 = 0;
            this.f6062 = new int[2048];
        }
    }

    public gb(Context context, XmlResourceParser xmlResourceParser) {
        this.f6061 = -1;
        this.f6062 = new SparseArray();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m02.f9311);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                this.f6061 = obtainStyledAttributes.getResourceId(index, this.f6061);
            }
        }
        obtainStyledAttributes.recycle();
        try {
            int eventType = xmlResourceParser.getEventType();
            bi2 bi2Var = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                bi2 bi2Var2 = new bi2(context, xmlResourceParser);
                                ((SparseArray) this.f6062).put(bi2Var2.f3279, bi2Var2);
                                bi2Var = bi2Var2;
                                break;
                            } else {
                                break;
                            }
                        case 1301459538:
                            name.equals("LayoutDescription");
                            break;
                        case 1382829617:
                            name.equals("StateSet");
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                ci2 ci2Var = new ci2(context, xmlResourceParser);
                                if (bi2Var != null) {
                                    bi2Var.f3278.add(ci2Var);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                } else if (eventType != 3) {
                    continue;
                } else if ("StateSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public gb(x62 x62Var, int i2) {
        this.f6062 = x62Var;
        this.f6061 = i2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.OutputStream, i.ql, java.lang.Object] */
    public gb(byte[] bArr) {
        ?? outputStream = new OutputStream();
        outputStream.f12364 = bArr;
        outputStream.f12365 = bArr.length;
        this.f6062 = outputStream;
        this.f6061 = 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m5498(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = y21.m10004(str.charAt(!z ? i2 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i2, length + 1).toString().length() != 0) {
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception unused) {
            }
        }
    }

    @Override // i.lu
    public boolean isDataUsageExceededLimitInCurrentSession() {
        return false;
    }

    @Override // i.lu
    public boolean isLowBattery(Context context) {
        return false;
    }

    @Override // i.lu
    public void onConnectCanceled() {
        m5512(new e5(1));
    }

    @Override // i.lu
    public void onConnectFailed(q80 q80Var, int i2, long j) {
        m5512(new fb(this, q80Var, j, 0));
    }

    @Override // i.lu
    public void onConnectPaused() {
        m5512(new e5(1));
    }

    @Override // i.lu
    public void onConnectTorrent(String str) {
    }

    @Override // i.lu
    public void onConnected(String str, String str2, final String str3, long j, final long j2, final boolean z, final String str4, int i2, final String str5, String str6, ArrayList arrayList, boolean z2, String str7, final int i3, final String str8, int i4, int i5, String str9, boolean z3, double d, boolean z4, boolean z5, boolean z6, int i6, String str10, String str11, boolean z7, String str12, String str13) {
        m5512(new Runnable() { // from class: i.eb
            @Override // java.lang.Runnable
            public final void run() {
                int lastIndexOf;
                ib ibVar = (ib) gb.this.f6062;
                DownloadInfo downloadInfo = ibVar.f7146;
                downloadInfo.setUserAgent(str3).setCookies(str8);
                downloadInfo.setUseReferer(i3);
                long j3 = j2;
                downloadInfo.setLength(j3).setContentType(str5).setAcceptRanges(z);
                TextView textView = ibVar.f7134;
                Downloader downloader = ibVar.f7145;
                textView.setText(downloader.getString(R.string.av_size_breakdown, d43.m4674(j3, false), d43.m4674(downloadInfo.getAvTypeLength(2), false), d43.m4674(downloadInfo.getAvTypeLength(1), false)));
                String str14 = str4;
                String m4429 = d43.m4429(d43.m4542(str14, true), "mp4");
                FileNameView fileNameView = ibVar.f7133;
                String fileName = fileNameView.getFileName();
                if (TextUtils.isEmpty(fileName) && (lastIndexOf = (fileName = d43.m4429(downloadInfo.getNameTitle(), str14)).lastIndexOf(46)) > 0) {
                    fileName = fileName.substring(0, lastIndexOf);
                }
                fileNameView.setFileNameRaw(fileName, m4429);
                downloadInfo.setConnectOk(true);
                ibVar.f7157 = false;
                ibVar.f7151.m7278(downloader.getString(R.string.start));
            }
        });
    }

    @Override // i.lu
    public void onConnecting() {
    }

    @Override // i.lu
    public void onCreateFile(long j, long j2) {
    }

    @Override // i.lu
    public void onM3u8Connected(List list, long j, int i2, String str, int i3, int i4) {
    }

    @Override // i.lu
    public void onPotentialM3u8AesKey(int i2, String str, String str2, String str3, String str4) {
    }

    @Override // i.lu
    public void onResourcesNotFetched(int i2, Set set, boolean z) {
    }

    @Override // i.lu
    public void onResponse(String str, int i2, int i3, int i4, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, String str8, String str9, List list, String str10, boolean z2, String str11, int i5, int i6, int i7, String str12, boolean z3, String str13, String str14) {
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public void m5499(int[] iArr) {
        m5503(iArr.length);
        for (int i2 : iArr) {
            m5506(i2);
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public void m5500(int i2) {
        ql qlVar = (ql) this.f6062;
        int i3 = this.f6061;
        this.f6061 = i3 + 1;
        qlVar.m8603(i3, (byte) i2);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public void m5501(oa oaVar) {
        oa oaVar2;
        int i2 = oaVar.f10636;
        if (i2 == -1) {
            jk.m6316("Failed requirement.");
            return;
        }
        int i3 = this.f6061;
        oa oaVar3 = ((oa[]) this.f6062)[i3];
        oaVar3.getClass();
        oaVar.f10636 = -1;
        ((oa[]) this.f6062)[i3] = null;
        this.f6061 = i3 - 1;
        if (oaVar != oaVar3) {
            int m10005 = y21.m10005(0L, oaVar3.f10637 - oaVar.f10637);
            if (m10005 == 0) {
                ((oa[]) this.f6062)[i2] = oaVar3;
            } else {
                if (m10005 >= 0) {
                    m5511(i2, oaVar3);
                    return;
                }
                while (true) {
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    int i6 = this.f6061;
                    if (i5 > i6) {
                        if (i4 > i6) {
                            break;
                        }
                        oaVar2 = ((oa[]) this.f6062)[i4];
                        oaVar2.getClass();
                    } else {
                        oaVar2 = ((oa[]) this.f6062)[i4];
                        oaVar2.getClass();
                        oa oaVar4 = ((oa[]) this.f6062)[i5];
                        oaVar4.getClass();
                        if (y21.m10005(0L, oaVar4.f10637 - oaVar2.f10637) >= 0) {
                            oaVar2 = oaVar4;
                        }
                    }
                    if (y21.m10005(0L, oaVar2.f10637 - oaVar3.f10637) <= 0) {
                        break;
                    }
                    int i7 = oaVar2.f10636;
                    oaVar2.f10636 = i2;
                    ((oa[]) this.f6062)[i2] = oaVar2;
                    i2 = i7;
                }
                ((oa[]) this.f6062)[i2] = oaVar3;
            }
            oaVar3.f10636 = i2;
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public void m5502(String str) {
        m5503(str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            ql qlVar = (ql) this.f6062;
            int i3 = this.f6061;
            this.f6061 = i3 + 1;
            qlVar.m8603(i3, (byte) str.charAt(i2));
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public void m5503(int i2) {
        ql qlVar = (ql) this.f6062;
        int i3 = this.f6061;
        if (i2 <= 127) {
            this.f6061 = i3 + 1;
            qlVar.m8603(i3, (byte) i2);
        } else {
            this.f6061 = i3 + 1;
            qlVar.m8603(i3, (byte) -1);
            m5506(i2);
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public void m5504(bq0 bq0Var, int i2, int i3) {
        ((x62) this.f6062).m9890(new kk2(bq0Var), i2, i3);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public void m5505(int i2) {
        int[] iArr = (int[]) this.f6062;
        int i3 = this.f6061;
        this.f6061 = i3 + 1;
        iArr[i3] = i2;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public void m5506(int i2) {
        ql qlVar = (ql) this.f6062;
        int i3 = this.f6061;
        this.f6061 = i3 + 1;
        qlVar.m8603(i3, (byte) (i2 >>> 24));
        ql qlVar2 = (ql) this.f6062;
        int i4 = this.f6061;
        this.f6061 = i4 + 1;
        qlVar2.m8603(i4, (byte) (i2 >>> 16));
        ql qlVar3 = (ql) this.f6062;
        int i5 = this.f6061;
        this.f6061 = i5 + 1;
        qlVar3.m8603(i5, (byte) (i2 >>> 8));
        ql qlVar4 = (ql) this.f6062;
        int i6 = this.f6061;
        this.f6061 = i6 + 1;
        qlVar4.m8603(i6, (byte) i2);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public void m5507(String str) {
        String m4997 = e.m4997(str);
        m5503(m4997.length());
        for (int i2 = 0; i2 < m4997.length(); i2++) {
            ql qlVar = (ql) this.f6062;
            int i3 = this.f6061;
            this.f6061 = i3 + 1;
            qlVar.m8603(i3, (byte) m4997.charAt(i2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public String m5508() {
        String str;
        int i2;
        int m5510 = m5510();
        int i3 = this.f6061 + m5510;
        this.f6061 = i3;
        byte[] copyOfRange = Arrays.copyOfRange(((ql) this.f6062).f12364, i3 - m5510, i3);
        String str2 = new String(copyOfRange, 0, copyOfRange.length);
        Pattern pattern = e.f4761;
        int length = str2.length();
        ArrayList arrayList = new ArrayList(length);
        int lastIndexOf = str2.lastIndexOf(45);
        if (lastIndexOf < 0) {
            lastIndexOf = 0;
        }
        int i4 = 0;
        while (true) {
            int i5 = 128;
            if (i4 >= lastIndexOf) {
                int i6 = 1;
                int i7 = lastIndexOf > 0 ? lastIndexOf + 1 : 0;
                int i8 = 72;
                int i9 = 0;
                loop1: while (i7 < length) {
                    int i10 = 36;
                    int i11 = i6;
                    int i12 = i9;
                    int i13 = 36;
                    while (i7 < length) {
                        int i14 = i7 + 1;
                        char charAt = str2.charAt(i7);
                        int i15 = i6;
                        if (charAt - '0' < 10) {
                            i2 = charAt - 22;
                        } else {
                            int i16 = charAt - 'A';
                            if (i16 < 26) {
                                i2 = i16;
                            } else {
                                i2 = charAt - 'a';
                                if (i2 >= 26) {
                                    i2 = i10;
                                }
                            }
                        }
                        if (i2 < i10) {
                            int i17 = i2;
                            if (i2 <= Math.floor((Integer.MAX_VALUE - i12) / i11)) {
                                i12 += i17 * i11;
                                int i18 = i13 <= i8 ? i15 : i13 >= i8 + 26 ? 26 : i13 - i8;
                                if (i17 < i18) {
                                    int size = arrayList.size() + 1;
                                    i8 = e.m5002(i12 - i9, size, i9 == 0 ? i15 : 0);
                                    double d = i12 / size;
                                    if (Math.floor(d) <= Integer.MAX_VALUE - i5) {
                                        i5 = (int) (Math.floor(d) + i5);
                                        int i19 = i12 % size;
                                        i9 = i19 + 1;
                                        arrayList.add(i19, Integer.valueOf(i5));
                                        i6 = i15;
                                        i7 = i14;
                                    }
                                } else {
                                    int i20 = 36 - i18;
                                    if (i11 <= Math.floor(2.1474836E9f / i20)) {
                                        i11 *= i20;
                                        i13 += 36;
                                        i6 = i15;
                                        i7 = i14;
                                        i10 = 36;
                                    }
                                }
                            }
                        }
                        str = "Overflow: input needs wider integers to process";
                        break loop1;
                    }
                    str = "Invalid input";
                }
                return new String(arrayList.stream().mapToInt(new d(0)).toArray(), 0, arrayList.size());
            }
            char charAt2 = str2.charAt(i4);
            if (charAt2 >= 128) {
                str = "Illegal input >= 0x80 (not a basic code point)";
                break;
            }
            arrayList.add(Integer.valueOf(charAt2));
            i4++;
        }
        jk.m6316(str);
        return null;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int m5509() {
        ql qlVar = (ql) this.f6062;
        int i2 = this.f6061;
        int i3 = i2 + 1;
        this.f6061 = i3;
        byte[] bArr = qlVar.f12364;
        int i4 = bArr[i2] << 24;
        int i5 = i2 + 2;
        this.f6061 = i5;
        int i6 = (bArr[i3] & 255) << 16;
        int i7 = i2 + 3;
        this.f6061 = i7;
        int i8 = i6 | ((bArr[i5] & 255) << 8);
        this.f6061 = i2 + 4;
        return i4 + ((bArr[i7] & 255) | i8);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int m5510() {
        int m5514 = m5514();
        return m5514 == -1 ? m5509() : m5514;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public void m5511(int i2, oa oaVar) {
        while (true) {
            int i3 = i2 >> 1;
            if (i3 == 0) {
                break;
            }
            oa oaVar2 = ((oa[]) this.f6062)[i3];
            oaVar2.getClass();
            if (y21.m10005(0L, oaVar.f10637 - oaVar2.f10637) <= 0) {
                break;
            }
            oaVar2.f10636 = i2;
            ((oa[]) this.f6062)[i2] = oaVar2;
            i2 = i3;
        }
        ((oa[]) this.f6062)[i2] = oaVar;
        oaVar.f10636 = i2;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public void m5512(Runnable runnable) {
        ((ib) this.f6062).f7145.runOnUiThread(new z4(3, this, runnable));
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int[] m5513() {
        int m5510 = m5510();
        int[] iArr = new int[m5510];
        for (int i2 = 0; i2 < m5510; i2++) {
            iArr[i2] = m5509();
        }
        return iArr;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int m5514() {
        ql qlVar = (ql) this.f6062;
        int i2 = this.f6061;
        this.f6061 = i2 + 1;
        return qlVar.f12364[i2];
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m5515() {
        ql qlVar = (ql) this.f6062;
        if (qlVar != null) {
            qlVar.f12364 = null;
            qlVar.f12365 = -1;
            this.f6062 = null;
        }
        this.f6061 = 0;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public String m5516() {
        int m5510 = m5510();
        int i2 = this.f6061 + m5510;
        this.f6061 = i2;
        byte[] copyOfRange = Arrays.copyOfRange(((ql) this.f6062).f12364, i2 - m5510, i2);
        return new String(copyOfRange, 0, copyOfRange.length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r0 == (-1)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0063, code lost:
    
        return ((i.ci2) r5.get(r0)).f3735;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return r4.f3280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0056, code lost:
    
        if (r0 == (-1)) goto L29;
     */
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m5517(int i2) {
        bi2 bi2Var;
        ArrayList arrayList;
        SparseArray sparseArray = (SparseArray) this.f6062;
        int i3 = 0;
        if (-1 == i2) {
            bi2Var = (bi2) (i2 == -1 ? sparseArray.valueAt(0) : sparseArray.get(-1));
            if (bi2Var == null) {
                return -1;
            }
            arrayList = bi2Var.f3278;
            while (true) {
                if (i3 >= arrayList.size()) {
                    i3 = -1;
                    break;
                }
                if (((ci2) arrayList.get(i3)).m3979(-1.0f, -1.0f)) {
                    break;
                }
                i3++;
            }
            if (-1 == i3) {
                return -1;
            }
        } else {
            bi2Var = (bi2) sparseArray.get(i2);
            if (bi2Var == null) {
                return -1;
            }
            arrayList = bi2Var.f3278;
            while (true) {
                if (i3 >= arrayList.size()) {
                    i3 = -1;
                    break;
                }
                if (((ci2) arrayList.get(i3)).m3979(-1.0f, -1.0f)) {
                    break;
                }
                i3++;
            }
        }
    }
}
