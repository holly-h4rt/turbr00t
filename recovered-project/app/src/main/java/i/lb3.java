package i;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lb3 extends qb3 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static Field f8908;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static boolean f8909;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static Constructor f8910;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static boolean f8911;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public j21 f8912;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public WindowInsets f8913;

    public lb3() {
        this.f8913 = m6744();
    }

    public lb3(ac3 ac3Var) {
        super(ac3Var);
        this.f8913 = ac3Var.m3445();
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    private static WindowInsets m6744() {
        if (!f8909) {
            try {
                f8908 = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f8909 = true;
        }
        Field field = f8908;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!f8911) {
            try {
                f8910 = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            f8911 = true;
        }
        Constructor constructor = f8910;
        if (constructor == null) {
            return null;
        }
        try {
            return (WindowInsets) constructor.newInstance(new Rect());
        } catch (ReflectiveOperationException unused4) {
            return null;
        }
    }

    @Override // i.qb3
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void mo6745(j21 j21Var) {
        this.f8912 = j21Var;
    }

    @Override // i.qb3
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void mo6746(j21 j21Var) {
        WindowInsets windowInsets = this.f8913;
        if (windowInsets != null) {
            this.f8913 = windowInsets.replaceSystemWindowInsets(j21Var.f7524, j21Var.f7523, j21Var.f7525, j21Var.f7522);
        }
    }

    @Override // i.qb3
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public ac3 mo6747() {
        m8397();
        ac3 m3442 = ac3.m3442(null, this.f8913);
        j21[] j21VarArr = this.f12171;
        xb3 xb3Var = m3442.f2670;
        xb3Var.mo8809(j21VarArr);
        xb3Var.mo9121(this.f8912);
        return m3442;
    }
}
