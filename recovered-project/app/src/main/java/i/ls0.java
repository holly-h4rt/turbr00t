package i;

import i.u41;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ls0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final l51 f9116;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final ls0 f9117;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final List f9118;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final nw f9119;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final bo0 f9120 = bo0.f3337;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final int f9122 = 1;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final int f9123 = 1;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final int f9121 = 2;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public ph0 f9136 = ph0.f11695;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final int f9126 = 1;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int f9127 = f9122;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final HashMap f9135 = new HashMap();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList f9137 = new ArrayList();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList f9130 = new ArrayList();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f9128 = 2;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f9129 = 2;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean f9133 = true;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final bo0 f9134 = f9120;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean f9131 = true;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f9124 = f9123;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f9125 = f9121;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final ArrayDeque f9132 = new ArrayDeque();

    static {
        nw nwVar = new nw(Collections.EMPTY_MAP, true, Collections.EMPTY_LIST);
        f9119 = nwVar;
        l51 l51Var = new l51(nwVar);
        f9116 = l51Var;
        ls0 ls0Var = new ls0();
        f9117 = ls0Var;
        f9118 = ls0Var.m6857(nwVar, l51Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static List m6856(AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        if (abstractCollection.size() == 1) {
            return Collections.singletonList(abstractCollection instanceof List ? ((List) abstractCollection).get(0) : abstractCollection.iterator().next());
        }
        return Collections.unmodifiableList(Arrays.asList(abstractCollection.toArray()));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final List m6857(nw nwVar, l51 l51Var) {
        gv2 gv2Var;
        gv2 gv2Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(rv2.O);
        int i2 = this.f9124;
        int i3 = 1;
        arrayList.add(i2 == 1 ? gr1.f6287 : new er1(i2));
        arrayList.add(this.f9136);
        ArrayList arrayList2 = this.f9137;
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            Collections.reverse(arrayList3);
            arrayList.addAll(arrayList3);
        }
        ArrayList arrayList4 = this.f9130;
        if (!arrayList4.isEmpty()) {
            ArrayList arrayList5 = new ArrayList(arrayList4);
            Collections.reverse(arrayList5);
            arrayList.addAll(arrayList5);
        }
        boolean z = ah2.f2727;
        int i4 = this.f9128;
        int i5 = this.f9129;
        int i6 = 0;
        u41.b bVar = null;
        if (i4 != 2 || i5 != 2) {
            gv2 gv2Var3 = new gv2(Date.class, new k10(j10.f7508, i4, i5), i6);
            if (z) {
                zg2 zg2Var = ah2.f2728;
                zg2Var.getClass();
                gv2Var2 = new gv2(zg2Var.f7509, new k10(zg2Var, i4, i5), i6);
                zg2 zg2Var2 = ah2.f2726;
                zg2Var2.getClass();
                gv2Var = new gv2(zg2Var2.f7509, new k10(zg2Var2, i4, i5), i6);
            } else {
                gv2Var = null;
                gv2Var2 = null;
            }
            arrayList.add(gv2Var3);
            if (z) {
                arrayList.add(gv2Var2);
                arrayList.add(gv2Var);
            }
        }
        arrayList.add(rv2.f13092);
        arrayList.add(rv2.f13105);
        arrayList.add(rv2.f13102);
        arrayList.add(rv2.f13100);
        arrayList.add(rv2.f13101);
        if (this.f9126 == 0) {
            throw null;
        }
        pu2 pu2Var = rv2.f13096;
        arrayList.add(new hv2(Long.TYPE, Long.class, pu2Var));
        arrayList.add(new hv2(Double.TYPE, Double.class, rv2.f13094));
        arrayList.add(new hv2(Float.TYPE, Float.class, rv2.f13097));
        int i7 = this.f9125;
        arrayList.add(i7 == 2 ? xq1.f16367 : new vq1(new xq1(i7), 0));
        arrayList.add(rv2.f13106);
        arrayList.add(rv2.f13103);
        Objects.requireNonNull(pu2Var);
        arrayList.add(new gv2(AtomicLong.class, new ou2(pu2Var, 1).m6635(), i6));
        arrayList.add(new gv2(AtomicLongArray.class, new ou2(pu2Var, 0).m6635(), i6));
        arrayList.add(rv2.f13104);
        arrayList.add(rv2.f13095);
        arrayList.add(rv2.f13093);
        arrayList.add(rv2.f13117);
        arrayList.add(rv2.f13099);
        arrayList.add(rv2.f13098);
        arrayList.add(rv2.f13091);
        arrayList.add(rv2.f13118);
        arrayList.add(rv2.f13112);
        arrayList.add(rv2.f13111);
        arrayList.add(rv2.f13115);
        arrayList.add(rv2.f13113);
        arrayList.add(rv2.f13110);
        arrayList.add(rv2.f13107);
        arrayList.add(k10.f8097);
        arrayList.add(rv2.f13116);
        try {
            t41 t41Var = u41.f14424;
            ((u41) ((qv2) u41.class.getDeclaredConstructor(null).newInstance(null))).getClass();
            bVar = u41.f14428;
        } catch (LinkageError | ReflectiveOperationException unused) {
        }
        if (bVar != null) {
            arrayList.add(bVar);
        }
        arrayList.addAll(ah2.f2725);
        arrayList.add(ea.f4944);
        arrayList.add(rv2.f13108);
        arrayList.add(new kr(nwVar, i6));
        arrayList.add(new kr(nwVar, i3));
        arrayList.add(l51Var);
        arrayList.add(rv2.f13114);
        arrayList.add(new l42(nwVar, this.f9127, this.f9136, l51Var, m6856(this.f9132)));
        arrayList.trimToSize();
        return Collections.unmodifiableList(arrayList);
    }
}
