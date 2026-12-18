package i;

import com.aspsine.multithreaddownload.util.HomeTabInfo;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n70 implements Closeable, Flushable {
    public boolean O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final zu1 f10027;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final zu1 f10028;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public long f10029;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final zu1 f10030;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final m70 f10031;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final zu1 f10032;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final long f10033;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final dm2 f10034;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final l70 f10035;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f10036;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public boolean f10037;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f10038;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f10039;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public long f10040;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public boolean f10041;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean f10042;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public a22 f10043;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final LinkedHashMap f10044;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final n42 f10023 = new n42("[a-z0-9_-]{1,120}");

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static final String f10024 = "CLEAN";

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static final String f10025 = "DIRTY";

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static final String f10026 = "REMOVE";

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static final String f10022 = "READ";

    public n70(wj0 wj0Var, zu1 zu1Var, em2 em2Var) {
        wj0Var.getClass();
        em2Var.getClass();
        this.f10030 = zu1Var;
        this.f10031 = new m70(wj0Var);
        this.f10033 = 52428800L;
        this.f10044 = new LinkedHashMap(0, 0.75f, true);
        this.f10034 = em2Var.m5177();
        this.f10035 = new l70(vs1.m9757(new StringBuilder(), ve3.f15212, " Cache"), 0, this);
        this.f10032 = zu1Var.m10427("journal");
        this.f10027 = zu1Var.m10427("journal.tmp");
        this.f10028 = zu1Var.m10427("journal.bkp");
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static void m7480(String str) {
        if (f10023.m7460(str)) {
            return;
        }
        jw0.m6369(str, "keys must match regex [a-z0-9_-]{1,120}: \"");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f10041 && !this.f10042) {
            Collection values = this.f10044.values();
            values.getClass();
            for (j70 j70Var : (j70[]) values.toArray(new j70[0])) {
                j70Var.getClass();
                qm qmVar = j70Var.f7625;
                if (qmVar != null) {
                    qmVar.m8656();
                }
            }
            m7492();
            a22 a22Var = this.f10043;
            if (a22Var != null) {
                te3.m9321(a22Var);
            }
            this.f10043 = null;
        }
        this.f10042 = true;
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f10041) {
            m7485();
            m7492();
            a22 a22Var = this.f10043;
            a22Var.getClass();
            a22Var.flush();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0066 A[Catch: all -> 0x00c5, TRY_ENTER, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x0013, B:11:0x0021, B:12:0x002b, B:13:0x0030, B:19:0x006c, B:23:0x0078, B:21:0x00ba, B:26:0x0082, B:29:0x00b3, B:32:0x00b7, B:33:0x00b9, B:44:0x0066, B:45:0x00c0, B:56:0x0056, B:53:0x0051, B:28:0x00a9, B:16:0x0042), top: B:3:0x0003, inners: #2, #4, #5, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0 A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x0013, B:11:0x0021, B:12:0x002b, B:13:0x0030, B:19:0x006c, B:23:0x0078, B:21:0x00ba, B:26:0x0082, B:29:0x00b3, B:32:0x00b7, B:33:0x00b9, B:44:0x0066, B:45:0x00c0, B:56:0x0056, B:53:0x0051, B:28:0x00a9, B:16:0x0042), top: B:3:0x0003, inners: #2, #4, #5, #8 }] */
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m7481() {
        boolean z;
        String str = ve3.f15212;
        if (!this.f10041) {
            if (this.f10031.m9806(this.f10028)) {
                boolean m9806 = this.f10031.m9806(this.f10032);
                m70 m70Var = this.f10031;
                zu1 zu1Var = this.f10028;
                if (m9806) {
                    m70Var.getClass();
                    zu1Var.getClass();
                    m70Var.mo7183(zu1Var);
                } else {
                    m70Var.mo7184(zu1Var, this.f10032);
                }
            }
            m70 m70Var2 = this.f10031;
            zu1 zu1Var2 = this.f10028;
            byte[] bArr = te3.f14049;
            m70Var2.getClass();
            zu1Var2.getClass();
            nf2 mo7190 = m70Var2.mo7190(zu1Var2);
            try {
                m70Var2.f9455.mo7183(zu1Var2);
                if (mo7190 != null) {
                    try {
                        mo7190.close();
                    } catch (Throwable unused) {
                    }
                }
                z = true;
            } catch (IOException unused2) {
                if (mo7190 != null) {
                    try {
                        mo7190.close();
                    } catch (Throwable th) {
                        th = th;
                        th = th;
                        if (th != null) {
                            throw th;
                        }
                        m70Var2.f9455.mo7183(zu1Var2);
                        z = false;
                        this.f10037 = z;
                        if (this.f10031.m9806(this.f10032)) {
                        }
                        m7490();
                        this.f10041 = true;
                    }
                }
                th = null;
                th = th;
                if (th != null) {
                }
            } catch (Throwable th2) {
                th = th2;
                if (mo7190 != null) {
                    try {
                        mo7190.close();
                    } catch (Throwable th3) {
                        uv2.m9561(th, th3);
                    }
                }
                if (th != null) {
                }
            }
            this.f10037 = z;
            if (this.f10031.m9806(this.f10032)) {
                try {
                    m7486();
                    m7488();
                    this.f10041 = true;
                } catch (IOException e) {
                    Logger logger = lv1.f9168;
                    lv1.f9169.mo3671(5, "DiskLruCache " + this.f10030 + " is corrupt: " + e.getMessage() + ", removing");
                    try {
                        close();
                        te3.m9323(this.f10031, this.f10030);
                        this.f10042 = false;
                    } catch (Throwable th4) {
                        this.f10042 = false;
                        throw th4;
                    }
                }
            }
            m7490();
            this.f10041 = true;
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final synchronized qm m7482(long j, String str) {
        qm qmVar;
        str.getClass();
        m7481();
        m7485();
        m7480(str);
        j70 j70Var = (j70) this.f10044.get(str);
        qmVar = null;
        if (j == -1 || (j70Var != null && j70Var.f7623 == j)) {
            if ((j70Var != null ? j70Var.f7625 : null) == null && (j70Var == null || j70Var.f7626 == 0)) {
                if (this.f10039 || this.O) {
                    this.f10034.m4864(this.f10035, 0L);
                } else {
                    a22 a22Var = this.f10043;
                    a22Var.getClass();
                    a22Var.mo3319(f10025);
                    a22Var.writeByte(32);
                    a22Var.mo3319(str);
                    a22Var.writeByte(10);
                    a22Var.flush();
                    if (!this.f10036) {
                        if (j70Var == null) {
                            j70Var = new j70(this, str);
                            this.f10044.put(str, j70Var);
                        }
                        qmVar = new qm(this, j70Var);
                        j70Var.f7625 = qmVar;
                    }
                }
            }
        }
        return qmVar;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final synchronized k70 m7483(String str) {
        k70 m6201;
        str.getClass();
        m7481();
        m7485();
        m7480(str);
        j70 j70Var = (j70) this.f10044.get(str);
        if (j70Var == null || (m6201 = j70Var.m6201()) == null) {
            return null;
        }
        this.f10038++;
        a22 a22Var = this.f10043;
        a22Var.getClass();
        a22Var.mo3319(f10022);
        a22Var.writeByte(32);
        a22Var.mo3319(str);
        a22Var.writeByte(10);
        if (m7487()) {
            this.f10034.m4864(this.f10035, 0L);
        }
        return m6201;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final synchronized void m7484(qm qmVar, boolean z) {
        j70 j70Var = (j70) qmVar.f12394;
        if (!y21.m9980(j70Var.f7625, qmVar)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z && !j70Var.f7620) {
            for (int i2 = 0; i2 < 2; i2++) {
                boolean[] zArr = (boolean[]) qmVar.f12393;
                zArr.getClass();
                if (!zArr[i2]) {
                    qmVar.m8658();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                }
                if (!this.f10031.m9806((zu1) j70Var.f7622.get(i2))) {
                    qmVar.m8658();
                    break;
                }
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            zu1 zu1Var = (zu1) j70Var.f7622.get(i3);
            if (!z || j70Var.f7621) {
                te3.m9316(this.f10031, zu1Var);
            } else if (this.f10031.m9806(zu1Var)) {
                zu1 zu1Var2 = (zu1) j70Var.f7629.get(i3);
                this.f10031.mo7184(zu1Var, zu1Var2);
                long j = j70Var.f7627[i3];
                Long l = (Long) this.f10031.m9807(zu1Var2).f3540;
                long longValue = l != null ? l.longValue() : 0L;
                j70Var.f7627[i3] = longValue;
                this.f10029 = (this.f10029 - j) + longValue;
            }
        }
        j70Var.f7625 = null;
        if (j70Var.f7621) {
            m7493(j70Var);
        } else {
            this.f10038++;
            a22 a22Var = this.f10043;
            a22Var.getClass();
            if (j70Var.f7620 || z) {
                j70Var.f7620 = true;
                a22Var.mo3319(f10024);
                a22Var.writeByte(32);
                a22Var.mo3319(j70Var.f7628);
                for (long j2 : j70Var.f7627) {
                    a22Var.writeByte(32);
                    a22Var.mo3321(j2);
                }
                a22Var.writeByte(10);
                if (z) {
                    long j3 = this.f10040;
                    this.f10040 = 1 + j3;
                    j70Var.f7623 = j3;
                }
            } else {
                this.f10044.remove(j70Var.f7628);
                a22Var.mo3319(f10026);
                a22Var.writeByte(32);
                a22Var.mo3319(j70Var.f7628);
                a22Var.writeByte(10);
            }
            a22Var.flush();
            if (this.f10029 > this.f10033 || m7487()) {
                this.f10034.m4864(this.f10035, 0L);
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final synchronized void m7485() {
        if (this.f10042) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final void m7486() {
        fg2 mo7189 = this.f10031.mo7189(this.f10032);
        mo7189.getClass();
        b22 b22Var = new b22(mo7189);
        try {
            String mo3609 = b22Var.mo3609(Long.MAX_VALUE);
            String mo36092 = b22Var.mo3609(Long.MAX_VALUE);
            String mo36093 = b22Var.mo3609(Long.MAX_VALUE);
            String mo36094 = b22Var.mo3609(Long.MAX_VALUE);
            String mo36095 = b22Var.mo3609(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(mo3609) || !HomeTabInfo.ALL_FRAG_POS.equals(mo36092) || !y21.m9980(String.valueOf(201105), mo36093) || !y21.m9980(String.valueOf(2), mo36094) || mo36095.length() > 0) {
                throw new IOException("unexpected journal header: [" + mo3609 + ", " + mo36092 + ", " + mo36094 + ", " + mo36095 + ']');
            }
            int i2 = 0;
            while (true) {
                try {
                    m7491(b22Var.mo3609(Long.MAX_VALUE));
                    i2++;
                } catch (EOFException unused) {
                    this.f10038 = i2 - this.f10044.size();
                    if (b22Var.m3607()) {
                        a22 a22Var = this.f10043;
                        if (a22Var != null) {
                            te3.m9321(a22Var);
                        }
                        this.f10043 = m7489();
                    } else {
                        m7490();
                    }
                    try {
                        b22Var.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (th != null) {
                        throw th;
                    }
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                b22Var.close();
            } catch (Throwable th3) {
                uv2.m9561(th, th3);
            }
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final boolean m7487() {
        int i2 = this.f10038;
        return i2 >= 2000 && i2 >= this.f10044.size();
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final void m7488() {
        zu1 zu1Var = this.f10027;
        m70 m70Var = this.f10031;
        te3.m9316(m70Var, zu1Var);
        Iterator it = this.f10044.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            j70 j70Var = (j70) next;
            int i2 = 0;
            if (j70Var.f7625 == null) {
                while (i2 < 2) {
                    this.f10029 += j70Var.f7627[i2];
                    i2++;
                }
            } else {
                j70Var.f7625 = null;
                while (i2 < 2) {
                    te3.m9316(m70Var, (zu1) j70Var.f7629.get(i2));
                    te3.m9316(m70Var, (zu1) j70Var.f7622.get(i2));
                    i2++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final a22 m7489() {
        m70 m70Var = this.f10031;
        m70Var.getClass();
        zu1 zu1Var = this.f10032;
        zu1Var.getClass();
        return new a22(new ui0(m70Var.f9455.mo7185(zu1Var), new s(this, 1)));
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final synchronized void m7490() {
        Throwable th;
        a22 a22Var = this.f10043;
        if (a22Var != null) {
            a22Var.close();
        }
        nf2 mo7190 = this.f10031.mo7190(this.f10027);
        mo7190.getClass();
        a22 a22Var2 = new a22(mo7190);
        try {
            a22Var2.mo3319("libcore.io.DiskLruCache");
            a22Var2.writeByte(10);
            a22Var2.mo3319(HomeTabInfo.ALL_FRAG_POS);
            a22Var2.writeByte(10);
            a22Var2.mo3321(201105L);
            a22Var2.writeByte(10);
            a22Var2.mo3321(2L);
            a22Var2.writeByte(10);
            a22Var2.writeByte(10);
            for (Object obj : this.f10044.values()) {
                obj.getClass();
                j70 j70Var = (j70) obj;
                if (j70Var.f7625 != null) {
                    a22Var2.mo3319(f10025);
                    a22Var2.writeByte(32);
                    a22Var2.mo3319(j70Var.f7628);
                } else {
                    a22Var2.mo3319(f10024);
                    a22Var2.writeByte(32);
                    a22Var2.mo3319(j70Var.f7628);
                    for (long j : j70Var.f7627) {
                        a22Var2.writeByte(32);
                        a22Var2.mo3321(j);
                    }
                }
                a22Var2.writeByte(10);
            }
            try {
                a22Var2.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            try {
                a22Var2.close();
            } catch (Throwable th4) {
                uv2.m9561(th3, th4);
            }
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        boolean m9806 = this.f10031.m9806(this.f10032);
        m70 m70Var = this.f10031;
        if (m9806) {
            m70Var.mo7184(this.f10032, this.f10028);
            this.f10031.mo7184(this.f10027, this.f10032);
            te3.m9316(this.f10031, this.f10028);
        } else {
            m70Var.mo7184(this.f10027, this.f10032);
        }
        a22 a22Var3 = this.f10043;
        if (a22Var3 != null) {
            te3.m9321(a22Var3);
        }
        this.f10043 = m7489();
        this.f10036 = false;
        this.O = false;
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final void m7491(String str) {
        String substring;
        int m3990 = cj2.m3990(str, ' ', 0, 6);
        if (m3990 != -1) {
            int i2 = m3990 + 1;
            int m39902 = cj2.m3990(str, ' ', i2, 4);
            LinkedHashMap linkedHashMap = this.f10044;
            if (m39902 == -1) {
                substring = str.substring(i2);
                String str2 = f10026;
                if (m3990 == str2.length() && jj2.m6307(str, str2, false)) {
                    linkedHashMap.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i2, m39902);
            }
            j70 j70Var = (j70) linkedHashMap.get(substring);
            if (j70Var == null) {
                j70Var = new j70(this, substring);
                linkedHashMap.put(substring, j70Var);
            }
            if (m39902 != -1) {
                String str3 = f10024;
                if (m3990 == str3.length() && jj2.m6307(str, str3, false)) {
                    List m3999 = cj2.m3999(str.substring(m39902 + 1), new char[]{' '});
                    j70Var.f7620 = true;
                    j70Var.f7625 = null;
                    int size = m3999.size();
                    j70Var.f7624.getClass();
                    if (size == 2) {
                        try {
                            int size2 = m3999.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                j70Var.f7627[i3] = Long.parseLong((String) m3999.get(i3));
                            }
                            return;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    c53.m3922(m3999, "unexpected journal line: ");
                    return;
                }
            }
            if (m39902 == -1) {
                String str4 = f10025;
                if (m3990 == str4.length() && jj2.m6307(str, str4, false)) {
                    j70Var.f7625 = new qm(this, j70Var);
                    return;
                }
            }
            if (m39902 == -1) {
                String str5 = f10022;
                if (m3990 == str5.length() && jj2.m6307(str, str5, false)) {
                    return;
                }
            }
        }
        vk0.m9708("unexpected journal line: ".concat(str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        m7493(r1);
     */
    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7492() {
        while (this.f10029 > this.f10033) {
            for (Object obj : this.f10044.values()) {
                obj.getClass();
                j70 j70Var = (j70) obj;
                if (!j70Var.f7621) {
                    break;
                }
            }
            return;
        }
        this.f10039 = false;
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public final void m7493(j70 j70Var) {
        a22 a22Var;
        String str = j70Var.f7628;
        if (!this.f10037) {
            if (j70Var.f7626 > 0 && (a22Var = this.f10043) != null) {
                a22Var.mo3319(f10025);
                a22Var.writeByte(32);
                a22Var.mo3319(str);
                a22Var.writeByte(10);
                a22Var.flush();
            }
            if (j70Var.f7626 > 0 || j70Var.f7625 != null) {
                j70Var.f7621 = true;
                return;
            }
        }
        qm qmVar = j70Var.f7625;
        if (qmVar != null) {
            qmVar.m8656();
        }
        for (int i2 = 0; i2 < 2; i2++) {
            te3.m9316(this.f10031, (zu1) j70Var.f7629.get(i2));
            long j = this.f10029;
            long[] jArr = j70Var.f7627;
            this.f10029 = j - jArr[i2];
            jArr[i2] = 0;
        }
        this.f10038++;
        a22 a22Var2 = this.f10043;
        if (a22Var2 != null) {
            a22Var2.mo3319(f10026);
            a22Var2.writeByte(32);
            a22Var2.mo3319(str);
            a22Var2.writeByte(10);
        }
        this.f10044.remove(str);
        if (m7487()) {
            this.f10034.m4864(this.f10035, 0L);
        }
    }
}
