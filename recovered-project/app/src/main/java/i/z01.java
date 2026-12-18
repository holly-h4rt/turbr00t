package i;

import java.net.URL;
import java.util.TreeMap;
import java.util.function.Consumer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z01 {

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final a11 f17060 = new a11(null, new byte[0]);

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f17061;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f17062;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final i52 f17063;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public mm f17064;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f17065;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public Consumer f17066;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f17067;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final URL f17068;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final TreeMap f17069;

    public z01(z42 z42Var) {
        this.f17068 = z42Var.f17139;
        this.f17067 = z42Var.f17138;
        this.f17069 = z42Var.f17140;
        this.f17063 = z42Var.f17134;
        this.f17061 = z42Var.f17132;
        this.f17062 = z42Var.f17133;
        this.f17065 = z42Var.f17136;
        this.f17066 = z42Var.f17137;
        this.f17064 = z42Var.f17135;
    }

    public z01(URL url, String str, TreeMap treeMap, i52 i52Var) {
        this.f17061 = false;
        this.f17062 = true;
        this.f17065 = 0;
        this.f17068 = url;
        this.f17067 = str;
        this.f17069 = treeMap;
        this.f17063 = i52Var;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static z01 m10278(z01 z01Var) {
        if (z01Var != null) {
            return z01Var;
        }
        throw new IllegalArgumentException("Unsupported Request implementation: ".concat(z01Var == null ? "null" : z01.class.getName()));
    }

    public final String toString() {
        return "Request{method=" + this.f17067 + ", url=" + this.f17068 + '}';
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String m10279(String str) {
        return (String) this.f17069.remove(str);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final z01 m10280(String str) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        treeMap.putAll(this.f17069);
        z01 z01Var = new z01(new URL(str), this.f17067, treeMap, this.f17063);
        z01Var.f17061 = this.f17061;
        z01Var.f17062 = this.f17062;
        z01Var.f17065 = this.f17065;
        z01Var.f17066 = this.f17066;
        z01Var.f17064 = this.f17064;
        return z01Var;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String m10281(String str) {
        return (String) this.f17069.get(str);
    }
}
