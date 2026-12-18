package i;

import android.os.Looper;
import androidx.fragment.app.Fragment;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class wa1 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final Object f15670 = new Object();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public volatile Object f15671;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public volatile Object f15672;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f15673;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f15674;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final zh1 f15675;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f15676;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f15677;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final qa2 f15678;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f15679;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f15680;

    public wa1() {
        this.f15679 = new Object();
        this.f15678 = new qa2();
        this.f15680 = 0;
        Object obj = f15670;
        this.f15672 = obj;
        this.f15675 = new zh1(this, 13);
        this.f15671 = obj;
        this.f15676 = -1;
    }

    public wa1(int i2) {
        ts1 ts1Var = us1.f14845;
        this.f15679 = new Object();
        this.f15678 = new qa2();
        this.f15680 = 0;
        this.f15672 = f15670;
        this.f15675 = new zh1(this, 13);
        this.f15671 = ts1Var;
        this.f15676 = 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9781(String str) {
        y8.m10053().f16627.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            jk.m6318(f30.m5288("Cannot invoke ", str, " on a background thread"));
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m9782(nr1 nr1Var) {
        m9781("removeObserver");
        qa2 qa2Var = this.f15678;
        WeakHashMap weakHashMap = qa2Var.f12152;
        na2 na2Var = qa2Var.f12149;
        while (na2Var != null && !na2Var.f10161.equals(nr1Var)) {
            na2Var = na2Var.f10164;
        }
        va1 va1Var = null;
        if (na2Var != null) {
            qa2Var.f12151--;
            if (!weakHashMap.isEmpty()) {
                Iterator it = weakHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ((pa2) it.next()).mo7206(na2Var);
                }
            }
            na2 na2Var2 = na2Var.f10163;
            na2 na2Var3 = na2Var.f10164;
            if (na2Var2 != null) {
                na2Var2.f10164 = na2Var3;
            } else {
                qa2Var.f12149 = na2Var3;
            }
            na2 na2Var4 = na2Var.f10164;
            if (na2Var4 != null) {
                na2Var4.f10163 = na2Var2;
            } else {
                qa2Var.f12150 = na2Var2;
            }
            na2Var.f10164 = null;
            na2Var.f10163 = null;
            va1Var = na2Var.f10162;
        }
        if (va1Var != null) {
            va1Var.mo9464();
            va1Var.m9626(false);
        }
    }

    /* renamed from: ۦۖۡ */
    public abstract void mo8841(Object obj);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9783(Fragment fragment, nr1 nr1Var) {
        m9781("observe");
        if (((n81) fragment.getLifecycle()).f10101 != d81.f4273) {
            ua1 ua1Var = new ua1(this, fragment, nr1Var);
            va1 va1Var = (va1) this.f15678.m8388(nr1Var, ua1Var);
            if (va1Var == null) {
                fragment.getLifecycle().mo5099(ua1Var);
            } else {
                if (va1Var.mo9465(fragment)) {
                    return;
                }
                jk.m6316("Cannot add the same observer with different lifecycles");
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9784(va1 va1Var) {
        if (va1Var.f15101) {
            if (!va1Var.mo9289()) {
                va1Var.m9626(false);
                return;
            }
            int i2 = va1Var.f15103;
            int i3 = this.f15676;
            if (i2 < i3) {
                va1Var.f15103 = i3;
                va1Var.f15100.mo6107(this.f15671);
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9785(va1 va1Var) {
        if (this.f15677) {
            this.f15674 = true;
            return;
        }
        this.f15677 = true;
        do {
            this.f15674 = false;
            if (va1Var == null) {
                qa2 qa2Var = this.f15678;
                qa2Var.getClass();
                oa2 oa2Var = new oa2(qa2Var);
                qa2Var.f12152.put(oa2Var, Boolean.FALSE);
                while (oa2Var.hasNext()) {
                    m9784((va1) ((Map.Entry) oa2Var.next()).getValue());
                    if (this.f15674) {
                        break;
                    }
                }
            } else {
                m9784(va1Var);
                va1Var = null;
            }
        } while (this.f15674);
        this.f15677 = false;
    }
}
