package i;

import android.content.ContentValues;
import android.content.Context;
import android.os.Looper;
import android.webkit.WebView;
import androidx.work.WorkerParameters;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p12 implements jx, la3, r31, p20, bc, js2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f11461;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final p12 f11450 = new p12(1);

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ p12 f11452 = new p12(2);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final /* synthetic */ p12 f11451 = new p12(3);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final p12 f11447 = new p12(4);

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final p12 f11448 = new p12(5);

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final String[] f11449 = new String[0];

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final p12 f11459 = new p12(7);

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final /* synthetic */ p12 f11460 = new p12(8);

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final p12 f11455 = new p12(9);

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final p12 f11453 = new p12(10);

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final p12 f11454 = new p12(12);

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final p12 f11457 = new p12(13);

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final p12 f11458 = new p12(14);

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static final p12 f11456 = new p12(15);
    public static final p12 O = new p12(16);

    public /* synthetic */ p12(int i2) {
        this.f11461 = i2;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static void m8019(Object obj, z12 z12Var) {
        vx1 m9851;
        Map mo7983 = ((ox1) obj).mo7983();
        qx1 m9204 = sx1.m9204();
        for (Map.Entry entry : mo7983.entrySet()) {
            mx1 mx1Var = (mx1) entry.getKey();
            Object value = entry.getValue();
            String str = mx1Var.f9887;
            if (value instanceof Boolean) {
                m9851 = wx1.m9851();
                boolean booleanValue = ((Boolean) value).booleanValue();
                m9851.m4905();
                wx1.m9843((wx1) m9851.f4572, booleanValue);
            } else if (value instanceof Float) {
                m9851 = wx1.m9851();
                float floatValue = ((Number) value).floatValue();
                m9851.m4905();
                wx1.m9844((wx1) m9851.f4572, floatValue);
            } else if (value instanceof Double) {
                m9851 = wx1.m9851();
                double doubleValue = ((Number) value).doubleValue();
                m9851.m4905();
                wx1.m9850((wx1) m9851.f4572, doubleValue);
            } else if (value instanceof Integer) {
                m9851 = wx1.m9851();
                int intValue = ((Number) value).intValue();
                m9851.m4905();
                wx1.m9845((wx1) m9851.f4572, intValue);
            } else if (value instanceof Long) {
                m9851 = wx1.m9851();
                long longValue = ((Number) value).longValue();
                m9851.m4905();
                wx1.m9848((wx1) m9851.f4572, longValue);
            } else if (value instanceof String) {
                m9851 = wx1.m9851();
                m9851.m4905();
                wx1.m9846((wx1) m9851.f4572, (String) value);
            } else if (value instanceof Set) {
                m9851 = wx1.m9851();
                tx1 m9599 = ux1.m9599();
                m9599.m4905();
                ux1.m9598((ux1) m9599.f4572, (Set) value);
                m9851.m4905();
                wx1.m9847((wx1) m9851.f4572, (ux1) m9599.m4904());
            } else {
                if (!(value instanceof byte[])) {
                    jk.m6318("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                m9851 = wx1.m9851();
                byte[] bArr = (byte[]) value;
                wl m10149 = yl.m10149(bArr, 0, bArr.length);
                m9851.m4905();
                wx1.m9849((wx1) m9851.f4572, m10149);
            }
            wx1 wx1Var = (wx1) m9851.m4904();
            m9204.getClass();
            str.getClass();
            m9204.m4905();
            sx1.m9205((sx1) m9204.f4572).put(str, wx1Var);
        }
        sx1 sx1Var = (sx1) m9204.m4904();
        int mo5014 = sx1Var.mo5014(null);
        Logger logger = hr.f6811;
        if (mo5014 > 4096) {
            mo5014 = 4096;
        }
        hr hrVar = new hr(z12Var, mo5014);
        sx1Var.mo5013(hrVar);
        if (hrVar.f6814 > 0) {
            hrVar.m5900();
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static xl m8020(byte[] bArr) {
        xl xlVar = xl.f16322;
        int length = bArr.length;
        long j = length;
        lt2.m6863(j, 0L, j);
        return new xl(ja.m6212(bArr, 0, length));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0056. Please report as an issue. */
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static sn1 m8021(FileInputStream fileInputStream) {
        byte[] bArr;
        mx1 mx1Var;
        Object valueOf;
        try {
            sx1 m9206 = sx1.m9206(fileInputStream);
            sn1 sn1Var = new sn1(false);
            nx1[] nx1VarArr = (nx1[]) Arrays.copyOf(new nx1[0], 0);
            sn1Var.m9185();
            if (nx1VarArr.length > 0) {
                nx1 nx1Var = nx1VarArr[0];
                throw null;
            }
            Map m9207 = m9206.m9207();
            m9207.getClass();
            for (Map.Entry entry : m9207.entrySet()) {
                String str = (String) entry.getKey();
                wx1 wx1Var = (wx1) entry.getValue();
                str.getClass();
                wx1Var.getClass();
                int m9856 = wx1Var.m9856();
                switch (m9856 == 0 ? -1 : px1.f11892[vs1.m9748(m9856)]) {
                    case -1:
                        throw new IOException("Value case is null.", null);
                    case 0:
                    default:
                        jw0.m6365();
                        return null;
                    case 1:
                        mx1Var = new mx1(str);
                        valueOf = Boolean.valueOf(wx1Var.m9859());
                        sn1Var.m9184(mx1Var, valueOf);
                    case 2:
                        mx1Var = new mx1(str);
                        valueOf = Float.valueOf(wx1Var.m9854());
                        sn1Var.m9184(mx1Var, valueOf);
                    case 3:
                        mx1Var = new mx1(str);
                        valueOf = Double.valueOf(wx1Var.m9853());
                        sn1Var.m9184(mx1Var, valueOf);
                    case 4:
                        mx1Var = new mx1(str);
                        valueOf = Integer.valueOf(wx1Var.m9857());
                        sn1Var.m9184(mx1Var, valueOf);
                    case 5:
                        mx1Var = new mx1(str);
                        valueOf = Long.valueOf(wx1Var.m9858());
                        sn1Var.m9184(mx1Var, valueOf);
                    case 6:
                        mx1Var = new mx1(str);
                        valueOf = wx1Var.m9855();
                        valueOf.getClass();
                        sn1Var.m9184(mx1Var, valueOf);
                    case 7:
                        mx1Var = new mx1(str);
                        v21 m9600 = wx1Var.O().m9600();
                        m9600.getClass();
                        valueOf = lr.m6850(m9600);
                        sn1Var.m9184(mx1Var, valueOf);
                    case 8:
                        mx1 mx1Var2 = new mx1(str);
                        yl m9860 = wx1Var.m9860();
                        int size = m9860.size();
                        if (size == 0) {
                            bArr = w21.f15530;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m9860.mo9496(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        sn1Var.m9184(mx1Var2, bArr);
                    case 9:
                        throw new IOException("Value not set.", null);
                }
            }
            return new sn1(new LinkedHashMap(sn1Var.mo7983()), true);
        } catch (c31 e) {
            throw new IOException("Unable to parse preferences proto.", e);
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static oa m8022() {
        gb gbVar = oa.f10634;
        oa oaVar = ((oa[]) gbVar.f6062)[1];
        long nanoTime = System.nanoTime();
        if (oaVar == null) {
            oa.f10630.await(oa.f10631, TimeUnit.MILLISECONDS);
            if (((oa[]) gbVar.f6062)[1] == null && System.nanoTime() - nanoTime >= oa.f10629) {
                return oa.f10632;
            }
        } else {
            long j = oaVar.f10637 - nanoTime;
            if (j <= 0) {
                gbVar.m5501(oaVar);
                oaVar.f10635 = 2;
                return oaVar;
            }
            oa.f10630.await(j, TimeUnit.NANOSECONDS);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8023(oa oaVar) {
        long mo4871;
        int i2;
        oa[] oaVarArr;
        if (oa.f10632 == null) {
            oa.f10632 = new oa();
            Thread thread = new Thread("Okio Watchdog");
            thread.setDaemon(true);
            thread.start();
        }
        long nanoTime = System.nanoTime();
        long j = oaVar.f4550;
        boolean z = oaVar.f4549;
        if (j != 0) {
            if (z) {
                oaVar.f10637 = Math.min(j, oaVar.mo4871() - nanoTime) + nanoTime;
                gb gbVar = oa.f10634;
                i2 = gbVar.f6061 + 1;
                gbVar.f6061 = i2;
                oaVarArr = (oa[]) gbVar.f6062;
                if (i2 == oaVarArr.length) {
                    oa[] oaVarArr2 = new oa[i2 << 1];
                    ja.m6211(oaVarArr, oaVarArr2, 0, 0, 14);
                    gbVar.f6062 = oaVarArr2;
                }
                gbVar.m5511(i2, oaVar);
                if (oaVar.f10636 != 1) {
                    oa.f10630.signal();
                    return;
                }
                return;
            }
            mo4871 = nanoTime + j;
        } else {
            if (!z) {
                throw new AssertionError();
            }
            mo4871 = oaVar.mo4871();
        }
        oaVar.f10637 = mo4871;
        gb gbVar2 = oa.f10634;
        i2 = gbVar2.f6061 + 1;
        gbVar2.f6061 = i2;
        oaVarArr = (oa[]) gbVar2.f6062;
        if (i2 == oaVarArr.length) {
        }
        gbVar2.m5511(i2, oaVar);
        if (oaVar.f10636 != 1) {
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static xl m8024(String str) {
        if (str.length() % 2 != 0) {
            jk.m6317("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 << 1;
            bArr[i2] = (byte) (qk0.m8564(str.charAt(i3 + 1)) + (qk0.m8564(str.charAt(i3)) << 4));
        }
        return new xl(bArr);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static xl m8025(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(yp.f16917);
        bytes.getClass();
        xl xlVar = new xl(bytes);
        xlVar.f16325 = str;
        return xlVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c7, code lost:
    
        r6 = null;
     */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xl m8026(String str) {
        int i2;
        int i3;
        char charAt;
        str.getClass();
        byte[] bArr = a.f2454;
        int length = str.length();
        while (length > 0 && ((charAt = str.charAt(length - 1)) == '=' || charAt == '\n' || charAt == '\r' || charAt == ' ' || charAt == '\t')) {
            length = i3;
        }
        int i4 = (int) ((length * 6) / 8);
        byte[] bArr2 = new byte[i4];
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i5 < length) {
                char charAt2 = str.charAt(i5);
                if ('A' <= charAt2 && charAt2 < '[') {
                    i2 = charAt2 - 'A';
                } else if ('a' <= charAt2 && charAt2 < '{') {
                    i2 = charAt2 - 'G';
                } else if ('0' <= charAt2 && charAt2 < ':') {
                    i2 = charAt2 + 4;
                } else if (charAt2 == '+' || charAt2 == '-') {
                    i2 = 62;
                } else if (charAt2 == '/' || charAt2 == '_') {
                    i2 = 63;
                } else {
                    if (charAt2 != '\n' && charAt2 != '\r' && charAt2 != ' ' && charAt2 != '\t') {
                        break;
                    }
                    i5++;
                }
                i7 = (i7 << 6) | i2;
                i6++;
                if (i6 % 4 == 0) {
                    bArr2[i8] = (byte) (i7 >> 16);
                    int i9 = i8 + 2;
                    bArr2[i8 + 1] = (byte) (i7 >> 8);
                    i8 += 3;
                    bArr2[i9] = (byte) i7;
                }
                i5++;
            } else {
                int i10 = i6 % 4;
                if (i10 != 1) {
                    if (i10 == 2) {
                        bArr2[i8] = (byte) ((i7 << 12) >> 16);
                        i8++;
                    } else if (i10 == 3) {
                        int i11 = i7 << 6;
                        int i12 = i8 + 1;
                        bArr2[i8] = (byte) (i11 >> 16);
                        i8 += 2;
                        bArr2[i12] = (byte) (i11 >> 8);
                    }
                    if (i8 != i4) {
                        bArr2 = Arrays.copyOf(bArr2, i8);
                    }
                }
            }
        }
        if (bArr2 != null) {
            return new xl(bArr2);
        }
        return null;
    }

    @Override // i.la3
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // i.la3
    public ProfileStoreBoundaryInterface getProfileStore() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // i.la3
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // i.la3
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public HashMap m8027(Object obj) {
        ConcurrentHashMap concurrentHashMap = h7.f6496;
        Class<?> cls = obj.getClass();
        HashMap hashMap = new HashMap();
        Map map = (Map) h7.f6496.get(cls);
        Map map2 = map;
        if (map == null) {
            HashMap hashMap2 = new HashMap();
            h7.m5736(cls, new HashMap(), hashMap2);
            map2 = hashMap2;
        }
        if (!map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                HashSet hashSet = new HashSet();
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    hashSet.add(new zg0((Method) it.next(), obj));
                }
                hashMap.put(entry.getKey(), hashSet);
            }
        }
        return hashMap;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public void m8028(ol olVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        StringBuilder sb = new StringBuilder("Event bus ");
        sb.append(olVar);
        Looper myLooper = Looper.myLooper();
        sb.append(" accessed from non-main thread ");
        sb.append(myLooper);
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public HashMap m8029(Object obj) {
        ConcurrentHashMap concurrentHashMap = h7.f6496;
        Class<?> cls = obj.getClass();
        HashMap hashMap = new HashMap();
        Map map = (Map) h7.f6497.get(cls);
        Map map2 = map;
        if (map == null) {
            HashMap hashMap2 = new HashMap();
            h7.m5736(cls, hashMap2, new HashMap());
            map2 = hashMap2;
        }
        if (!map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                hashMap.put(entry.getKey(), new gh0((Method) entry.getValue(), obj));
            }
        }
        return hashMap;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public void m8030(bq0 bq0Var) {
        double floatValue;
        long longValue;
        int intValue;
        int i2 = this.f11461;
        bq0Var.getClass();
        if (i2 != 22) {
            bq0Var.m3813("UPDATE WorkSpec SET `last_enqueue_time` = -1 WHERE `last_enqueue_time` = 0");
            return;
        }
        bq0Var.m3813("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("last_enqueue_time", Long.valueOf(System.currentTimeMillis()));
        int i3 = 0;
        Object[] objArr = new Object[0];
        if (contentValues.size() == 0) {
            jk.m6316("Empty values");
            return;
        }
        int size = contentValues.size();
        Object[] objArr2 = new Object[size];
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(bq0.f3375[3]);
        sb.append("WorkSpec SET ");
        int i4 = 0;
        for (String str : contentValues.keySet()) {
            sb.append(i4 > 0 ? "," : "");
            sb.append(str);
            objArr2[i4] = contentValues.get(str);
            sb.append("=?");
            i4++;
        }
        for (int i5 = size; i5 < size; i5++) {
            objArr2[i5] = objArr[i5 - size];
        }
        sb.append(" WHERE last_enqueue_time = 0 AND interval_duration <> 0 ");
        iq0 m3814 = bq0Var.m3814(sb.toString());
        while (i3 < size) {
            Object obj = objArr2[i3];
            i3++;
            if (obj == null) {
                m3814.mo5887(i3);
            } else if (obj instanceof byte[]) {
                m3814.f6807.bindBlob(i3, (byte[]) obj);
            } else {
                if (obj instanceof Float) {
                    floatValue = ((Number) obj).floatValue();
                } else if (obj instanceof Double) {
                    floatValue = ((Number) obj).doubleValue();
                } else {
                    if (obj instanceof Long) {
                        longValue = ((Number) obj).longValue();
                    } else {
                        if (obj instanceof Integer) {
                            intValue = ((Number) obj).intValue();
                        } else if (obj instanceof Short) {
                            intValue = ((Number) obj).shortValue();
                        } else if (obj instanceof Byte) {
                            intValue = ((Number) obj).byteValue();
                        } else if (obj instanceof String) {
                            m3814.f6807.bindString(i3, (String) obj);
                        } else {
                            if (!(obj instanceof Boolean)) {
                                throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i3 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                            }
                            longValue = ((Boolean) obj).booleanValue() ? 1L : 0L;
                        }
                        longValue = intValue;
                    }
                    m3814.mo5886(i3, longValue);
                }
                m3814.mo5883(i3, floatValue);
            }
        }
        m3814.f7399.executeUpdateDelete();
    }

    @Override // i.bc
    /* renamed from: ۦۖۡ */
    public ma mo3539(f72 f72Var, v52 v52Var) {
        return null;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public sa1 m8031(Context context, String str, WorkerParameters workerParameters) {
        context.getClass();
        str.getClass();
        workerParameters.getClass();
        try {
            Class<? extends U> asSubclass = Class.forName(str).asSubclass(sa1.class);
            asSubclass.getClass();
            try {
                Object newInstance = asSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                newInstance.getClass();
                sa1 sa1Var = (sa1) newInstance;
                if (!sa1Var.f13412) {
                    return sa1Var;
                }
                jk.m6318(vs1.m9730("WorkerFactory (", p12.class.getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
                return null;
            } catch (Throwable th) {
                qb1.m8390().m8393(qd3.f12263, "Could not instantiate ".concat(str), th);
                throw th;
            }
        } catch (Throwable th2) {
            qb1.m8390().m8393(qd3.f12263, "Invalid class: ".concat(str), th2);
            throw th2;
        }
    }

    @Override // i.la3
    /* renamed from: ۦۖۨ */
    public String[] mo6723() {
        return f11449;
    }

    @Override // i.p20
    /* renamed from: ۦۖ۫ */
    public boolean mo5390(SSLSocket sSLSocket) {
        return jj2.m6307(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // i.p20
    /* renamed from: ۦۖ۬ */
    public ag2 mo5391(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> cls2 = cls;
        while (!cls2.getSimpleName().equals("OpenSSLSocketImpl")) {
            cls2 = cls2.getSuperclass();
            if (cls2 == null) {
                mw.m7327(cls, "No OpenSSLSocketImpl superclass of socket of type ");
                return null;
            }
        }
        return new c6(cls2);
    }
}
