package i;

import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class l30 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final /* synthetic */ int f8785 = 0;

    static {
        qb1.m8389("DiagnosticsWrkr");
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final void m6667(dd3 dd3Var, pd3 pd3Var, hl2 hl2Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jd3 jd3Var = (jd3) it.next();
            xc3 m6892 = lt2.m6892(jd3Var);
            String str = jd3Var.f7716;
            hl2Var.getClass();
            String str2 = m6892.f16205;
            int i2 = m6892.f16204;
            str2.getClass();
            fl2 fl2Var = (fl2) lt2.m6906(hl2Var.f6724, true, false, new gl2(str2, i2, 0));
            Integer valueOf = fl2Var != null ? Integer.valueOf(fl2Var.f5666) : null;
            dd3Var.getClass();
            str.getClass();
            String m6817 = lr.m6817((List) lt2.m6906(dd3Var.f4371, true, false, new y20(str, 6)), ",", null, null, null, 62);
            pd3Var.getClass();
            String m68172 = lr.m6817((List) lt2.m6906(pd3Var.f11655, true, false, new y20(str, 19)), ",", null, null, null, 62);
            String str3 = jd3Var.f7717;
            String name = jd3Var.f7715.name();
            StringBuilder m10437 = zw1.m10437("\n", str, "\t ", str3, "\t ");
            m10437.append(valueOf);
            m10437.append("\t ");
            m10437.append(name);
            m10437.append("\t ");
            zw1.m10434(m10437, m6817, "\t ", m68172, "\t");
        }
    }
}
