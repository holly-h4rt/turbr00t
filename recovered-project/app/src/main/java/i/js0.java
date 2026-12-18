package i;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class js0 implements tb2, hs1, rh0 {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final my1 f7972;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Context f7973;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f7975;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final s20 f7976;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public Boolean f7977;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final em f7978;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final rr f7980;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final p7 f7981;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final fd1 f7982;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final gu f7983;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final HashMap f7974 = new HashMap();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Object f7970 = new Object();

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final fd1 f7971 = new fd1(new jz(2));

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final HashMap f7979 = new HashMap();

    static {
        qb1.m8389("GreedyScheduler");
    }

    public js0(Context context, gu guVar, rr rrVar, my1 my1Var, fd1 fd1Var, rr rrVar2) {
        this.f7973 = context;
        mz mzVar = guVar.f6315;
        this.f7976 = new s20(this, mzVar, guVar.f6312);
        this.f7981 = new p7(mzVar, fd1Var);
        this.f7980 = rrVar2;
        this.f7978 = new em(rrVar);
        this.f7983 = guVar;
        this.f7972 = my1Var;
        this.f7982 = fd1Var;
    }

    @Override // i.tb2
    /* renamed from: ۦۖ۠ */
    public final void mo6330(jd3... jd3VarArr) {
        long max;
        Boolean bool = this.f7977;
        if (bool == null) {
            bool = Boolean.valueOf(ly1.m7048(this.f7973, this.f7983));
            this.f7977 = bool;
        }
        if (!bool.booleanValue()) {
            qb1.m8390().getClass();
            return;
        }
        if (!this.f7975) {
            this.f7972.m7339(this);
            this.f7975 = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (jd3 jd3Var : jd3VarArr) {
            if (!this.f7971.m5371(lt2.m6892(jd3Var))) {
                synchronized (this.f7970) {
                    xc3 m6892 = lt2.m6892(jd3Var);
                    is0 is0Var = (is0) this.f7979.get(m6892);
                    if (is0Var == null) {
                        int i2 = jd3Var.f7704;
                        this.f7983.f6312.getClass();
                        is0Var = new is0(i2, System.currentTimeMillis());
                        this.f7979.put(m6892, is0Var);
                    }
                    max = (Math.max((jd3Var.f7704 - is0Var.f7415) - 5, 0) * 30000) + is0Var.f7414;
                }
                long max2 = Math.max(jd3Var.m6242(), max);
                this.f7983.f6312.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (jd3Var.f7715 == yc3.f16702) {
                    if (currentTimeMillis < max2) {
                        s20 s20Var = this.f7976;
                        if (s20Var != null) {
                            mz mzVar = s20Var.f13280;
                            HashMap hashMap = s20Var.f13279;
                            Runnable runnable = (Runnable) hashMap.remove(jd3Var.f7716);
                            if (runnable != null) {
                                ((Handler) mzVar.f9939).removeCallbacks(runnable);
                            }
                            xq0 xq0Var = new xq0(s20Var, jd3Var, false, 5);
                            hashMap.put(jd3Var.f7716, xq0Var);
                            s20Var.f13282.getClass();
                            ((Handler) mzVar.f9939).postDelayed(xq0Var, max2 - System.currentTimeMillis());
                        }
                    } else if (!y21.m9980(gw.f6351, jd3Var.f7712)) {
                        gw gwVar = jd3Var.f7712;
                        if (gwVar.f6354 || !gwVar.f6355.isEmpty()) {
                            qb1 m8390 = qb1.m8390();
                            jd3Var.toString();
                            m8390.getClass();
                        } else {
                            hashSet.add(jd3Var);
                            hashSet2.add(jd3Var.f7716);
                        }
                    } else if (!this.f7971.m5371(lt2.m6892(jd3Var))) {
                        qb1.m8390().getClass();
                        fd1 fd1Var = this.f7971;
                        fd1Var.getClass();
                        sh2 m5365 = fd1Var.m5365(lt2.m6892(jd3Var));
                        this.f7981.m8113(m5365);
                        fd1 fd1Var2 = this.f7982;
                        fd1Var2.getClass();
                        fd1Var2.m5360(m5365, null);
                    }
                }
            }
        }
        synchronized (this.f7970) {
            if (!hashSet.isEmpty()) {
                TextUtils.join(",", hashSet2);
                qb1.m8390().getClass();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    jd3 jd3Var2 = (jd3) it.next();
                    xc3 m68922 = lt2.m6892(jd3Var2);
                    if (!this.f7974.containsKey(m68922)) {
                        this.f7974.put(m68922, oc3.m7649(this.f7978, jd3Var2, (nx) this.f7980.f13005, this));
                    }
                }
            }
        }
    }

    @Override // i.rh0
    /* renamed from: ۦۖۢ */
    public final void mo2615(xc3 xc3Var, boolean z) {
        a51 a51Var;
        sh2 m5362 = this.f7971.m5362(xc3Var);
        if (m5362 != null) {
            this.f7981.m8090(m5362);
        }
        synchronized (this.f7970) {
            a51Var = (a51) this.f7974.remove(xc3Var);
        }
        if (a51Var != null) {
            qb1 m8390 = qb1.m8390();
            Objects.toString(xc3Var);
            m8390.getClass();
            a51Var.mo3328(null);
        }
        if (z) {
            return;
        }
        synchronized (this.f7970) {
            this.f7979.remove(xc3Var);
        }
    }

    @Override // i.tb2
    /* renamed from: ۦۖۨ */
    public final void mo6332(String str) {
        List<sh2> m6379;
        Runnable runnable;
        Boolean bool = this.f7977;
        if (bool == null) {
            bool = Boolean.valueOf(ly1.m7048(this.f7973, this.f7983));
            this.f7977 = bool;
        }
        if (!bool.booleanValue()) {
            qb1.m8390().getClass();
            return;
        }
        if (!this.f7975) {
            this.f7972.m7339(this);
            this.f7975 = true;
        }
        qb1.m8390().getClass();
        s20 s20Var = this.f7976;
        if (s20Var != null && (runnable = (Runnable) s20Var.f13279.remove(str)) != null) {
            ((Handler) s20Var.f13280.f9939).removeCallbacks(runnable);
        }
        fd1 fd1Var = this.f7971;
        fd1Var.getClass();
        str.getClass();
        synchronized (fd1Var.f5531) {
            m6379 = ((jz) fd1Var.f5530).m6379(str);
        }
        for (sh2 sh2Var : m6379) {
            this.f7981.m8090(sh2Var);
            fd1 fd1Var2 = this.f7982;
            fd1Var2.getClass();
            fd1Var2.m5361(sh2Var, -512);
        }
    }

    @Override // i.tb2
    /* renamed from: ۦۖ۫ */
    public final boolean mo6333() {
        return false;
    }

    @Override // i.hs1
    /* renamed from: ۦۖ۬ */
    public final void mo5161(jd3 jd3Var, kw kwVar) {
        xc3 m6892 = lt2.m6892(jd3Var);
        boolean z = kwVar instanceof iw;
        fd1 fd1Var = this.f7982;
        p7 p7Var = this.f7981;
        fd1 fd1Var2 = this.f7971;
        if (z) {
            if (fd1Var2.m5371(m6892)) {
                return;
            }
            qb1 m8390 = qb1.m8390();
            m6892.toString();
            m8390.getClass();
            sh2 m5365 = fd1Var2.m5365(m6892);
            p7Var.m8113(m5365);
            fd1Var.getClass();
            fd1Var.m5360(m5365, null);
            return;
        }
        qb1 m83902 = qb1.m8390();
        m6892.toString();
        m83902.getClass();
        sh2 m5362 = fd1Var2.m5362(m6892);
        if (m5362 != null) {
            p7Var.m8090(m5362);
            int i2 = ((jw) kwVar).f8026;
            fd1Var.getClass();
            fd1Var.m5361(m5362, i2);
        }
    }
}
