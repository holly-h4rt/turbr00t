package i;

import com.aspsine.multithreaddownload.StringPair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dz2 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public List f4743;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public String f4744;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f4745;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public g91 f4746;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean f4747;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public boolean f4748;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public List f4749;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f4750;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f4751;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public String f4752;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public boolean f4753;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f4754;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f4755;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f4756;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f4757;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f4758;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f4759;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public String f4760;

    public dz2(String str, StringPair stringPair, String str2, boolean z, List list, List list2) {
        this.f4759 = str;
        this.f4752 = str2;
        this.f4750 = z;
        this.f4749 = Collections.unmodifiableList(new ArrayList(list));
        this.f4743 = Collections.unmodifiableList(new ArrayList(list2));
        if (stringPair != null) {
            m4984(stringPair);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m4982(dz2 dz2Var, k13 k13Var) {
        synchronized (dz2Var) {
            if (dz2Var.f4757) {
                if (k13Var.f8119.get()) {
                    dz2Var.f4749 = k13Var.m6439(lz2.f9217, dz2Var.f4759, dz2Var.f4754).f6417;
                    dz2Var.f4743 = k13Var.m6439(lz2.f9212, dz2Var.f4759, dz2Var.f4754).f6417;
                }
                dz2Var.f4757 = false;
                dz2Var.f4744 = null;
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String m4983(dz2 dz2Var, lz2 lz2Var, boolean z, boolean z2, String str, List list, List list2) {
        String m7058;
        synchronized (dz2Var) {
            if (z) {
                if (dz2Var.f4756 && rz0.f13226) {
                    dz2Var.f4752 = rz0.m8971(d43.m4508(dz2Var.f4759));
                    dz2Var.f4756 = false;
                    dz2Var.f4744 = null;
                }
                m7058 = dz2Var.f4744;
                if (m7058 == null) {
                    m7058 = lz2.m7058(str, dz2Var.f4758, dz2Var.f4760, dz2Var.f4753, dz2Var.f4752, lz2Var.m7095(dz2Var.f4749), lz2Var.m7095(dz2Var.f4743), true);
                    dz2Var.f4744 = m7058;
                }
            } else {
                m7058 = lz2.m7058(str, dz2Var.f4758, z2 ? null : dz2Var.f4760, dz2Var.f4753, null, list, list2, false);
            }
        }
        return m7058;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final synchronized void m4984(StringPair stringPair) {
        this.f4758 = stringPair.getKey();
        this.f4760 = stringPair.getVal();
        this.f4753 = true;
        this.f4744 = null;
    }
}
