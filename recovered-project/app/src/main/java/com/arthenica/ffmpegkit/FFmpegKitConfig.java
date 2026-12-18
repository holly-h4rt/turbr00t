package com.arthenica.ffmpegkit;

import android.os.ParcelFileDescriptor;
import android.util.SparseArray;
import i.ci0;
import i.d43;
import i.di0;
import i.e10;
import i.f30;
import i.fc2;
import i.hh0;
import i.ht1;
import i.jj1;
import i.ob1;
import i.oc0;
import i.qb1;
import i.qc0;
import i.t0;
import i.uv2;
import i.vs1;
import i.w;
import i.z33;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class FFmpegKitConfig {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final Object f1778;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final ExecutorService f1779;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final LinkedList f1780;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static fc2 f1781;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static oc0 f1782;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final int f1783;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final int f1784;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int f1785;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final ci0 f1786;

    /* JADX WARN: Code restructure failed: missing block: B:133:0x02b6, code lost:
    
        if (r1.contains("twolame") != false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x037a, code lost:
    
        if (r1.contains("x265") != false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03a7, code lost:
    
        r7 = "xvid";
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03a5, code lost:
    
        if (r1.contains("x265") != false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0204, code lost:
    
        if (r1.contains("xvid") != false) goto L144;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0208  */
    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String str;
        int i2 = hh0.f6648;
        w.f15501.add("com.arthenica");
        e10.m5044("ffmpegkit");
        f1785 = f30.m5285(e10.m5046() ? getNativeLogLevel() : 48);
        f1779 = Executors.newFixedThreadPool(10);
        f1784 = 10;
        f1786 = new ci0();
        f1780 = new LinkedList();
        f1778 = new Object();
        f1782 = null;
        f1783 = 2;
        f1781 = null;
        if (e10.m5046()) {
            enableNativeRedirection();
        }
        if (e10.m5046()) {
            ArrayList arrayList = ht1.f6843;
            String nativeBuildConf = AbiDetect.getNativeBuildConf();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ht1.f6843.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!nativeBuildConf.contains("enable-" + str2)) {
                    if (nativeBuildConf.contains("enable-lib" + str2)) {
                    }
                }
                arrayList2.add(str2);
            }
            Collections.sort(arrayList2);
            boolean contains = arrayList2.contains("speex");
            boolean contains2 = arrayList2.contains("fribidi");
            boolean contains3 = arrayList2.contains("gnutls");
            boolean contains4 = arrayList2.contains("xvid");
            boolean z7 = true;
            boolean z8 = false;
            if (!contains) {
                if (!contains2) {
                    if (contains4) {
                        z = false;
                        z2 = false;
                        if (!contains3) {
                            z4 = false;
                            z5 = false;
                            z6 = false;
                            z8 = true;
                            z7 = false;
                            boolean z9 = z2;
                            boolean z10 = z4;
                            boolean z11 = z5;
                            boolean z12 = z7;
                            boolean z13 = z8;
                            boolean z14 = z6;
                            if (z) {
                            }
                            arrayList2.contains(str);
                        }
                        z3 = z7;
                        z7 = false;
                    } else if (contains3) {
                        z = false;
                        z2 = false;
                        z3 = false;
                    } else {
                        z7 = false;
                    }
                }
                z = false;
                z2 = z7;
                z7 = false;
                z3 = z7;
                z7 = false;
            } else if (contains2) {
                if (contains4) {
                    z = true;
                    z2 = false;
                    z4 = false;
                    z5 = false;
                    z7 = false;
                    z6 = false;
                } else {
                    z = false;
                    z2 = false;
                    z4 = false;
                    z5 = false;
                    z6 = false;
                }
                boolean z92 = z2;
                boolean z102 = z4;
                boolean z112 = z5;
                boolean z122 = z7;
                boolean z132 = z8;
                boolean z142 = z6;
                if (z) {
                    if (arrayList2.contains("dav1d")) {
                        if (arrayList2.contains("fontconfig")) {
                            if (arrayList2.contains("freetype")) {
                                if (arrayList2.contains("fribidi")) {
                                    if (arrayList2.contains("gmp")) {
                                        if (arrayList2.contains("gnutls")) {
                                            if (arrayList2.contains("kvazaar")) {
                                                if (arrayList2.contains("mp3lame")) {
                                                    if (arrayList2.contains("libass")) {
                                                        if (arrayList2.contains("iconv")) {
                                                            if (arrayList2.contains("libilbc")) {
                                                                if (arrayList2.contains("libtheora")) {
                                                                    if (arrayList2.contains("libvidstab")) {
                                                                        if (arrayList2.contains("libvorbis")) {
                                                                            if (arrayList2.contains("libvpx")) {
                                                                                if (arrayList2.contains("libwebp")) {
                                                                                    if (arrayList2.contains("libxml2")) {
                                                                                        if (arrayList2.contains("opencore-amr")) {
                                                                                            if (arrayList2.contains("opus")) {
                                                                                                if (arrayList2.contains("shine")) {
                                                                                                    if (arrayList2.contains("snappy")) {
                                                                                                        if (arrayList2.contains("soxr")) {
                                                                                                            if (arrayList2.contains("speex")) {
                                                                                                                if (arrayList2.contains("twolame")) {
                                                                                                                    if (arrayList2.contains("x264")) {
                                                                                                                        if (arrayList2.contains("x265")) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (z122) {
                    if (arrayList2.contains("dav1d")) {
                        if (arrayList2.contains("fontconfig")) {
                            if (arrayList2.contains("freetype")) {
                                if (arrayList2.contains("fribidi")) {
                                    if (arrayList2.contains("gmp")) {
                                        if (arrayList2.contains("gnutls")) {
                                            if (arrayList2.contains("kvazaar")) {
                                                if (arrayList2.contains("mp3lame")) {
                                                    if (arrayList2.contains("libass")) {
                                                        if (arrayList2.contains("iconv")) {
                                                            if (arrayList2.contains("libilbc")) {
                                                                if (arrayList2.contains("libtheora")) {
                                                                    if (arrayList2.contains("libvorbis")) {
                                                                        if (arrayList2.contains("libvpx")) {
                                                                            if (arrayList2.contains("libwebp")) {
                                                                                if (arrayList2.contains("libxml2")) {
                                                                                    if (arrayList2.contains("opencore-amr")) {
                                                                                        if (arrayList2.contains("opus")) {
                                                                                            if (arrayList2.contains("shine")) {
                                                                                                if (arrayList2.contains("snappy")) {
                                                                                                    if (arrayList2.contains("soxr")) {
                                                                                                        if (arrayList2.contains("speex")) {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (z92) {
                    if (arrayList2.contains("dav1d") && arrayList2.contains("fontconfig") && arrayList2.contains("freetype") && arrayList2.contains("fribidi") && arrayList2.contains("kvazaar") && arrayList2.contains("libass") && arrayList2.contains("iconv") && arrayList2.contains("libtheora") && arrayList2.contains("libvpx") && arrayList2.contains("libwebp") && arrayList2.contains("snappy")) {
                        Object obj = "zimg";
                        arrayList2.contains(obj);
                    }
                } else if (z102) {
                    str = (arrayList2.contains("mp3lame") && arrayList2.contains("libilbc") && arrayList2.contains("libvorbis") && arrayList2.contains("opencore-amr") && arrayList2.contains("opus") && arrayList2.contains("shine") && arrayList2.contains("soxr") && arrayList2.contains("speex")) ? "twolame" : "zimg";
                } else {
                    if (z112) {
                        if (arrayList2.contains("gmp")) {
                            if (arrayList2.contains("gnutls")) {
                                if (arrayList2.contains("libvidstab")) {
                                    if (arrayList2.contains("x264")) {
                                    }
                                }
                            }
                        }
                    } else if (z142) {
                        if (arrayList2.contains("gmp")) {
                            arrayList2.contains("gnutls");
                        }
                    } else if (!z132) {
                        arrayList2.size();
                    } else if (arrayList2.contains("libvidstab")) {
                        if (arrayList2.contains("x264")) {
                        }
                    }
                    arrayList2.contains(obj);
                }
                arrayList2.contains(str);
            } else {
                z = true;
                z7 = false;
                z2 = z7;
                z7 = false;
                z3 = z7;
                z7 = false;
            }
            z5 = z3;
            z6 = z7;
            z7 = false;
            z4 = z;
            z = false;
            boolean z922 = z2;
            boolean z1022 = z4;
            boolean z1122 = z5;
            boolean z1222 = z7;
            boolean z1322 = z8;
            boolean z1422 = z6;
            if (z) {
            }
            arrayList2.contains(str);
        }
        if (e10.m5046()) {
            AbiDetect.getNativeAbi();
        }
        if (e10.m5046()) {
            m2637();
        } else if (e10.m5046()) {
            AbiDetect.isNativeLTSBuild();
        }
        if (e10.m5046()) {
            getNativeBuildDate();
        } else {
            new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        }
    }

    private static native void disableNativeRedirection();

    private static native void enableNativeRedirection();

    private static native String getNativeBuildDate();

    private static native String getNativeFFmpegVersion();

    public static native int getNativeLogLevel();

    private static native String getNativeVersion();

    private static native void ignoreNativeSignal(int i2);

    private static void log(long j, int i2, byte[] bArr) {
        int m5285 = f30.m5285(i2);
        ob1 ob1Var = new ob1(new String(bArr), m5285, j);
        int i3 = f1783;
        int i4 = f1785;
        if ((i4 != 2 || i2 == -16) && i2 <= f30.m5284(i4)) {
            t0 m2635 = m2635(j);
            if (m2635 != null) {
                i3 = m2635.f13699;
                synchronized (m2635.f13705) {
                    m2635.f13701.add(ob1Var);
                }
            }
            int m9748 = vs1.m9748(i3);
            if (m9748 == 1 || m9748 == 2 || m9748 == 3 || m9748 != 4) {
                vs1.m9748(m5285);
            }
        }
    }

    public static native int messagesInTransmit(long j);

    public static native void nativeFFmpegCancel(long j);

    private static native int nativeFFmpegExecute(long j, String[] strArr);

    public static native int nativeFFprobeExecute(long j, String[] strArr);

    private static native int registerNewNativeFFmpegPipe(String str);

    private static int safClose(int i2) {
        f1781.getClass();
        if (i2 > 0) {
            try {
                ParcelFileDescriptor.adoptFd(i2).close();
                return 1;
            } catch (Throwable th) {
                String.format("Failed to close SAF fd: %d. %s", Integer.valueOf(i2), th.getMessage());
            }
        }
        return 0;
    }

    private static int safOpen(int i2) {
        f1781.getClass();
        int i3 = -1;
        try {
            synchronized (d43.f4193) {
                SparseArray sparseArray = d43.f4196;
                int indexOfKey = sparseArray.indexOfKey(i2);
                if (indexOfKey < 0) {
                    String.format("SAF id %d not found", Integer.valueOf(i2));
                } else {
                    z33 z33Var = (z33) sparseArray.valueAt(indexOfKey);
                    sparseArray.removeAt(indexOfKey);
                    int m7026 = z33Var.f17121.m7026(z33Var.f17120);
                    if (m7026 == -1) {
                        throw new Exception("Unable to open file");
                    }
                    i3 = m7026;
                }
            }
        } catch (Throwable th) {
            String.format("Failed to open SAF id: %d. %s", Integer.valueOf(i2), th.getMessage());
        }
        return i3;
    }

    private static native int setNativeEnvironmentVariable(String str, String str2);

    private static native void setNativeLogLevel(int i2);

    /* JADX WARN: Type inference failed for: r0v0, types: [i.di2, java.lang.Object] */
    private static void statistics(long j, int i2, float f, float f2, long j2, double d, double d2, double d3) {
        ?? obj = new Object();
        obj.f4483 = j;
        obj.f4482 = i2;
        obj.f4484 = f;
        obj.f4479 = f2;
        obj.f4477 = j2;
        obj.f4478 = d;
        obj.f4480 = d2;
        obj.f4481 = d3;
        t0 m2635 = m2635(j);
        if (m2635 != null && m2635.mo4846()) {
            di0 di0Var = (di0) m2635;
            synchronized (di0Var.f4476) {
                di0Var.f4475.add(obj);
            }
        }
        oc0 oc0Var = f1782;
        if (oc0Var != null) {
            try {
                qc0 qc0Var = (qc0) oc0Var.f10654;
                AtomicLong atomicLong = (AtomicLong) oc0Var.f10653;
                long j3 = oc0Var.f10652;
                try {
                    if (System.currentTimeMillis() - atomicLong.get() >= 1000) {
                        atomicLong.set(System.currentTimeMillis());
                        qc0Var.m8466((float) ((obj.f4478 * 100.0d) / j3), qc0Var.f12190);
                    }
                } catch (Throwable unused) {
                }
            } catch (Exception e) {
                "Exception thrown inside global statistics callback.".concat(hh0.m5832(e));
            }
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m2634(jj1 jj1Var) {
        jj1Var.f13706 = 2;
        jj1Var.f13709 = new Date();
        String[] strArr = jj1Var.f13700;
        try {
            int nativeFFprobeExecute = nativeFFprobeExecute(jj1Var.f13708, strArr);
            jj1Var.f13703 = new qb1(nativeFFprobeExecute, 2);
            jj1Var.f13706 = 4;
            jj1Var.f13702 = new Date();
            if (nativeFFprobeExecute == 0) {
                LinkedList m9222 = jj1Var.m9222();
                StringBuilder sb = new StringBuilder();
                int size = m9222.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ob1 ob1Var = (ob1) m9222.get(i2);
                    if (ob1Var.f10648 == 1) {
                        sb.append(ob1Var.f10650);
                    }
                }
                jj1Var.f7855 = uv2.m9585(sb.toString());
            }
        } catch (Exception e) {
            jj1Var.f13704 = hh0.m5832(e);
            jj1Var.f13706 = 3;
            jj1Var.f13702 = new Date();
            m2640(strArr);
            hh0.m5832(e);
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static t0 m2635(long j) {
        t0 t0Var;
        synchronized (f1778) {
            t0Var = (t0) f1786.get(Long.valueOf(j));
        }
        return t0Var;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m2636(di0 di0Var) {
        di0Var.f13706 = 2;
        di0Var.f13709 = new Date();
        String[] strArr = di0Var.f13700;
        try {
            di0Var.f13703 = new qb1(nativeFFmpegExecute(di0Var.f13708, strArr), 2);
            di0Var.f13706 = 4;
            di0Var.f13702 = new Date();
        } catch (Exception e) {
            di0Var.f13704 = hh0.m5832(e);
            di0Var.f13706 = 3;
            di0Var.f13702 = new Date();
            m2640(strArr);
            hh0.m5832(e);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static String m2637() {
        return AbiDetect.isNativeLTSBuild() ? vs1.m9737(getNativeVersion(), "-lts") : getNativeVersion();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m2638() {
        f1785 = 4;
        setNativeLogLevel(f30.m5284(4));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m2639() {
        disableNativeRedirection();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m2640(String[] strArr) {
        if (strArr == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (i2 > 0) {
                sb.append(" ");
            }
            sb.append(strArr[i2]);
        }
        return sb.toString();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m2641() {
        enableNativeRedirection();
    }
}
