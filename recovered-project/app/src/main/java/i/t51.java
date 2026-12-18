package i;

import java.io.OutputStream;
import java.io.StringReader;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t51 extends tn2 {
    private static final long serialVersionUID = 2;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final int f13814;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static final nd2 f13815;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final int f13816;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final int f13817;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f13818;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final qi2 f13819;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final nd2 f13820;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final transient xp f13821;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final transient sl f13822;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f13823;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f13824;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final char f13825;

    static {
        int i2 = 0;
        for (int i3 : vs1.m9749(5)) {
            if (i3 == 0) {
                throw null;
            }
            i2 |= f30.m5287(i3);
        }
        f13817 = i2;
        int i4 = 0;
        for (e61 e61Var : e61.values()) {
            if (e61Var.f4894) {
                i4 |= e61Var.f4895;
            }
        }
        f13816 = i4;
        int i5 = 0;
        for (v51 v51Var : v51.values()) {
            if (v51Var.f15005) {
                i5 |= v51Var.f15006;
            }
        }
        f13814 = i5;
        f13815 = d20.f4011;
    }

    public t51() {
        long currentTimeMillis = System.currentTimeMillis();
        this.f13821 = new xp((((int) currentTimeMillis) + ((int) (currentTimeMillis >>> 32))) | 1);
        long currentTimeMillis2 = System.currentTimeMillis();
        this.f13822 = new sl((((int) currentTimeMillis2) + ((int) (currentTimeMillis2 >>> 32))) | 1);
        this.f13824 = f13817;
        this.f13823 = f13816;
        this.f13818 = f13814;
        this.f13820 = f13815;
        this.f13825 = '\"';
        this.f13819 = qi2.f12329;
    }

    public t51(t51 t51Var) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f13821 = new xp((((int) currentTimeMillis) + ((int) (currentTimeMillis >>> 32))) | 1);
        long currentTimeMillis2 = System.currentTimeMillis();
        this.f13822 = new sl((((int) currentTimeMillis2) + ((int) (currentTimeMillis2 >>> 32))) | 1);
        this.f13824 = f13817;
        this.f13823 = f13816;
        this.f13818 = f13814;
        this.f13820 = f13815;
        this.f13824 = t51Var.f13824;
        this.f13823 = t51Var.f13823;
        this.f13818 = t51Var.f13818;
        qi2 qi2Var = t51Var.f13819;
        this.f13819 = qi2Var == null ? qi2.f12329 : qi2Var;
        this.f13820 = t51Var.f13820;
        this.f13825 = t51Var.f13825;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static ww m9226(Object obj) {
        return new ww(obj, true);
    }

    public Object readResolve() {
        return new t51(this);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final u12 m9227(String str) {
        int length = str.length();
        int i2 = this.f13824;
        xp xpVar = this.f13821;
        if (length > 32768) {
            StringReader stringReader = new StringReader(str);
            return new u12(m9229(m9226(stringReader), false), this.f13823, stringReader, new xp(xpVar, i2, xpVar.f16360, (wp) xpVar.f16358.get()));
        }
        g01 m9229 = m9229(m9226(str), true);
        g01.m5463(m9229.f5850);
        char[] m3797 = m9229.f5847.m3797(0, length);
        m9229.f5850 = m3797;
        str.getChars(0, length, m3797, 0);
        return new u12(m9229, this.f13823, new xp(xpVar, i2, xpVar.f16360, (wp) xpVar.f16358.get()), m3797, length);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final cu1 m9228(byte[] bArr) {
        return new tl(m9229(m9226(bArr), true), bArr, bArr.length).m9346(this.f13823, this.f13822, this.f13821, this.f13824);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final g01 m9229(ww wwVar, boolean z) {
        bl blVar;
        SoftReference softReference;
        if (f30.m5286(4, this.f13824)) {
            ThreadLocal threadLocal = cl.f3773;
            SoftReference softReference2 = (SoftReference) threadLocal.get();
            blVar = softReference2 == null ? null : (bl) softReference2.get();
            if (blVar == null) {
                blVar = new bl();
                fd1 fd1Var = cl.f3774;
                if (fd1Var != null) {
                    ReferenceQueue referenceQueue = (ReferenceQueue) fd1Var.f5531;
                    softReference = new SoftReference(blVar, referenceQueue);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fd1Var.f5530;
                    concurrentHashMap.put(softReference, Boolean.TRUE);
                    while (true) {
                        SoftReference softReference3 = (SoftReference) referenceQueue.poll();
                        if (softReference3 == null) {
                            break;
                        }
                        concurrentHashMap.remove(softReference3);
                    }
                } else {
                    softReference = new SoftReference(blVar);
                }
                threadLocal.set(softReference);
            }
        } else {
            blVar = new bl();
        }
        return new g01(this.f13819, blVar, wwVar, z);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final nw2 m9230(OutputStream outputStream) {
        g01 m9229 = m9229(m9226(outputStream), false);
        m9229.f5856 = 1;
        nw2 nw2Var = new nw2(m9229, this.f13818, outputStream, this.f13825);
        nd2 nd2Var = f13815;
        nd2 nd2Var2 = this.f13820;
        if (nd2Var2 != nd2Var) {
            nw2Var.f16094 = nd2Var2;
        }
        return nw2Var;
    }
}
