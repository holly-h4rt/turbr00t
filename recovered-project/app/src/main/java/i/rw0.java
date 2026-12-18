package i;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class rw0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final xl f13119;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final xl f13120;

    static {
        xl xlVar = xl.f16322;
        f13120 = p12.m8025("\"\\");
        f13119 = p12.m8025("\t ,=");
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final boolean m8924(zk zkVar) {
        boolean z = false;
        while (!zkVar.m10396()) {
            byte m10394 = zkVar.m10394(0L);
            if (m10394 != 44) {
                if (m10394 != 32 && m10394 != 9) {
                    break;
                }
                zkVar.readByte();
            } else {
                zkVar.readByte();
                z = true;
            }
        }
        return z;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final void m8925(fx fxVar, tw0 tw0Var, it0 it0Var) {
        fxVar.getClass();
        tw0Var.getClass();
        it0Var.getClass();
        if (fxVar != fx.f5793) {
            Pattern pattern = dx.f4703;
            List m8583 = qk0.m8583(tw0Var, it0Var);
            if (m8583.isEmpty()) {
                return;
            }
            fxVar.mo5352(tw0Var, m8583);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00f7, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f7, code lost:
    
        continue;
     */
    /* JADX WARN: Type inference failed for: r6v8, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8926(zk zkVar, ArrayList arrayList) {
        String m8928;
        int m9313;
        LinkedHashMap linkedHashMap;
        String m89282;
        while (true) {
            String str = null;
            while (true) {
                if (str == null) {
                    m8924(zkVar);
                    str = m8928(zkVar);
                    if (str == null) {
                        return;
                    }
                }
                boolean m8924 = m8924(zkVar);
                m8928 = m8928(zkVar);
                if (m8928 == null) {
                    if (zkVar.m10396()) {
                        arrayList.add(new oo(str, yf0.f16742));
                        return;
                    }
                    return;
                }
                m9313 = te3.m9313(zkVar);
                boolean m89242 = m8924(zkVar);
                if (m8924 || (!m89242 && !zkVar.m10396())) {
                    linkedHashMap = new LinkedHashMap();
                    int m93132 = te3.m9313(zkVar) + m9313;
                    while (true) {
                        if (m8928 == null) {
                            m8928 = m8928(zkVar);
                            if (!m8924(zkVar)) {
                                m93132 = te3.m9313(zkVar);
                            }
                        }
                        if (m93132 != 0) {
                            if (m93132 > 1 || m8924(zkVar)) {
                                return;
                            }
                            if (zkVar.m10396() || zkVar.m10394(0L) != 34) {
                                m89282 = m8928(zkVar);
                            } else {
                                if (zkVar.readByte() != 34) {
                                    jk.m6316("Failed requirement.");
                                    return;
                                }
                                ?? obj = new Object();
                                while (true) {
                                    long m10393 = zkVar.m10393(f13120);
                                    if (m10393 != -1) {
                                        if (zkVar.m10394(m10393) != 34) {
                                            if (zkVar.f17356 == m10393 + 1) {
                                                break;
                                            }
                                            obj.write(zkVar, m10393);
                                            zkVar.readByte();
                                            obj.write(zkVar, 1L);
                                        } else {
                                            obj.write(zkVar, m10393);
                                            zkVar.readByte();
                                            m89282 = obj.m10415();
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                                m89282 = null;
                            }
                            if (m89282 == null || ((String) linkedHashMap.put(m8928, m89282)) != null) {
                                return;
                            }
                            if (!m8924(zkVar) && !zkVar.m10396()) {
                                return;
                            } else {
                                m8928 = null;
                            }
                        }
                    }
                }
                arrayList.add(new oo(str, linkedHashMap));
                str = m8928;
            }
            StringBuilder m10436 = zw1.m10436(m8928);
            m10436.append(jj2.m6311(m9313, "="));
            Map singletonMap = Collections.singletonMap(null, m10436.toString());
            singletonMap.getClass();
            arrayList.add(new oo(str, singletonMap));
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final boolean m8927(v52 v52Var) {
        int i2;
        return (y21.m9980((String) v52Var.f15010.f9493, "HEAD") || ((((i2 = v52Var.f15012) >= 100 && i2 < 200) || i2 == 204 || i2 == 304) && ve3.m9663(v52Var) == -1 && !"chunked".equalsIgnoreCase(v52.m9610(v52Var, "Transfer-Encoding")))) ? false : true;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final String m8928(zk zkVar) {
        long m10393 = zkVar.m10393(f13119);
        if (m10393 == -1) {
            m10393 = zkVar.f17356;
        }
        if (m10393 != 0) {
            return zkVar.m10402(m10393, yp.f16917);
        }
        return null;
    }
}
