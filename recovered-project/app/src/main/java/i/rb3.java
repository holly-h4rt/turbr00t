package i;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class rb3 extends xb3 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static Field f12852;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static Class f12853;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static Field f12854;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static boolean f12855;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static Method f12856;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public j21 f12857;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public ac3 f12858;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public j21[] f12859;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public j21 f12860;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f12861;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final WindowInsets f12862;

    public rb3(ac3 ac3Var, WindowInsets windowInsets) {
        super(ac3Var);
        this.f12857 = null;
        this.f12862 = windowInsets;
    }

    public static boolean O(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    private j21 m8805() {
        ac3 ac3Var = this.f12858;
        return ac3Var != null ? ac3Var.f2670.mo9123() : j21.f7521;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    private j21 m8806(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            jw0.m6358("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!f12855) {
            m8807();
        }
        Method method = f12856;
        if (method == null || f12853 == null || f12854 == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(view, null);
            if (invoke == null) {
                return null;
            }
            Rect rect = (Rect) f12854.get(f12852.get(invoke));
            if (rect != null) {
                return j21.m6189(rect.left, rect.top, rect.right, rect.bottom);
            }
            return null;
        } catch (ReflectiveOperationException e) {
            e.getMessage();
            return null;
        }
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    private static void m8807() {
        try {
            f12856 = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f12853 = cls;
            f12854 = cls.getDeclaredField("mVisibleInsets");
            f12852 = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f12854.setAccessible(true);
            f12852.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            e.getMessage();
        }
        f12855 = true;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    private j21 m8808(int i2, boolean z) {
        j21 j21Var = j21.f7521;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                j21Var = j21.m6188(j21Var, m8818(i3, z));
            }
        }
        return j21Var;
    }

    @Override // i.xb3
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        rb3 rb3Var = (rb3) obj;
        return Objects.equals(this.f12860, rb3Var.f12860) && O(this.f12861, rb3Var.f12861);
    }

    @Override // i.xb3
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public void mo8809(j21[] j21VarArr) {
        this.f12859 = j21VarArr;
    }

    @Override // i.xb3
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public void mo8810(ac3 ac3Var) {
        this.f12858 = ac3Var;
    }

    @Override // i.xb3
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ac3 mo8811(int i2, int i3, int i4, int i5) {
        ac3 m3442 = ac3.m3442(null, this.f12862);
        int i6 = Build.VERSION.SDK_INT;
        qb3 pb3Var = i6 >= 34 ? new pb3(m3442) : i6 >= 30 ? new ob3(m3442) : new nb3(m3442);
        pb3Var.mo6746(ac3.m3441(mo8812(), i2, i3, i4, i5));
        pb3Var.mo6745(ac3.m3441(mo9123(), i2, i3, i4, i5));
        return pb3Var.mo6747();
    }

    @Override // i.xb3
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final j21 mo8812() {
        j21 j21Var = this.f12857;
        if (j21Var != null) {
            return j21Var;
        }
        WindowInsets windowInsets = this.f12862;
        j21 m6189 = j21.m6189(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.f12857 = m6189;
        return m6189;
    }

    @Override // i.xb3
    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean mo8813(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !m8820(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // i.xb3
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean mo8814() {
        return this.f12862.isRound();
    }

    @Override // i.xb3
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public j21 mo8815(int i2) {
        return m8808(i2, false);
    }

    @Override // i.xb3
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public void mo8816(View view) {
        j21 m8806 = m8806(view);
        if (m8806 == null) {
            m8806 = j21.f7521;
        }
        m8819(m8806);
    }

    @Override // i.xb3
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public j21 mo8817(int i2) {
        return m8808(i2, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v17, types: [i.xb3] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public j21 m8818(int i2, boolean z) {
        int i3;
        j21 mo9123;
        int i4;
        j21 j21Var = j21.f7521;
        if (i2 == 1) {
            if (z) {
                i3 = Math.max(m8805().f7523, mo8812().f7523);
            } else {
                if ((this.f12861 & 4) != 0) {
                    return j21Var;
                }
                i3 = mo8812().f7523;
            }
            return j21.m6189(0, i3, 0, 0);
        }
        if (i2 == 2) {
            if (z) {
                j21 m8805 = m8805();
                j21 mo91232 = mo9123();
                return j21.m6189(Math.max(m8805.f7524, mo91232.f7524), 0, Math.max(m8805.f7525, mo91232.f7525), Math.max(m8805.f7522, mo91232.f7522));
            }
            if ((this.f12861 & 2) != 0) {
                return j21Var;
            }
            j21 mo8812 = mo8812();
            ac3 ac3Var = this.f12858;
            mo9123 = ac3Var != null ? ac3Var.f2670.mo9123() : null;
            int i5 = mo8812.f7522;
            if (mo9123 != null) {
                i5 = Math.min(i5, mo9123.f7522);
            }
            return j21.m6189(mo8812.f7524, 0, mo8812.f7525, i5);
        }
        if (i2 == 8) {
            j21[] j21VarArr = this.f12859;
            mo9123 = j21VarArr != null ? j21VarArr[ji.m6296(8)] : null;
            if (mo9123 != null) {
                return mo9123;
            }
            j21 mo88122 = mo8812();
            j21 m88052 = m8805();
            int i6 = mo88122.f7522;
            if (i6 > m88052.f7522) {
                return j21.m6189(0, 0, 0, i6);
            }
            j21 j21Var2 = this.f12860;
            return (j21Var2 == null || j21Var2.equals(j21Var) || (i4 = this.f12860.f7522) <= m88052.f7522) ? j21Var : j21.m6189(0, 0, 0, i4);
        }
        if (i2 == 16) {
            return mo9468();
        }
        if (i2 == 32) {
            return mo9469();
        }
        if (i2 == 64) {
            return mo9467();
        }
        if (i2 != 128) {
            return j21Var;
        }
        ac3 ac3Var2 = this.f12858;
        ?? r4 = this;
        if (ac3Var2 != null) {
            r4 = ac3Var2.f2670;
        }
        v70 mo9296 = r4.mo9296();
        return mo9296 != null ? j21.m6189(i7.m6043(mo9296.f15033), i7.m6071(mo9296.f15033), i7.m6070(mo9296.f15033), i7.m6042(mo9296.f15033)) : j21Var;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public void m8819(j21 j21Var) {
        this.f12860 = j21Var;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public boolean m8820(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !m8818(i2, false).equals(j21.f7521);
    }

    @Override // i.xb3
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public void mo8821(int i2) {
        this.f12861 = i2;
    }
}
