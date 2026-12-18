package i;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jz {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final LinkedHashMap f8051;

    public jz(int i2) {
        this.f8051 = i2 != 1 ? i2 != 2 ? new LinkedHashMap() : new LinkedHashMap() : new LinkedHashMap();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public sh2 m6378(xc3 xc3Var) {
        LinkedHashMap linkedHashMap = this.f8051;
        Object obj = linkedHashMap.get(xc3Var);
        if (obj == null) {
            obj = new sh2(xc3Var);
            linkedHashMap.put(xc3Var, obj);
        }
        return (sh2) obj;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public List m6379(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.f8051;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            if (y21.m9980(((xc3) entry.getKey()).f16205, str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap2.remove((xc3) it.next());
        }
        return lr.m6836(linkedHashMap.values());
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m6380(HashMap hashMap) {
        Object[] objArr;
        hashMap.getClass();
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            str.getClass();
            if (value == null) {
                value = null;
            } else {
                Class<?> cls = value.getClass();
                b42 b42Var = a42.f2510;
                KClass orCreateKotlinClass = b42Var.getOrCreateKotlinClass(cls);
                if (!y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Boolean.TYPE)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Byte.TYPE)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Integer.TYPE)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Long.TYPE)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Float.TYPE)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Double.TYPE)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(String.class)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Boolean[].class)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Byte[].class)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Integer[].class)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Long[].class)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Float[].class)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(Double[].class)) && !y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(String[].class))) {
                    int i2 = 0;
                    if (y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(boolean[].class))) {
                        boolean[] zArr = (boolean[]) value;
                        String str2 = w00.f15506;
                        int length = zArr.length;
                        objArr = new Boolean[length];
                        while (i2 < length) {
                            objArr[i2] = Boolean.valueOf(zArr[i2]);
                            i2++;
                        }
                    } else if (y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(byte[].class))) {
                        byte[] bArr = (byte[]) value;
                        String str3 = w00.f15506;
                        int length2 = bArr.length;
                        objArr = new Byte[length2];
                        while (i2 < length2) {
                            objArr[i2] = Byte.valueOf(bArr[i2]);
                            i2++;
                        }
                    } else if (y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(int[].class))) {
                        int[] iArr = (int[]) value;
                        String str4 = w00.f15506;
                        int length3 = iArr.length;
                        objArr = new Integer[length3];
                        while (i2 < length3) {
                            objArr[i2] = Integer.valueOf(iArr[i2]);
                            i2++;
                        }
                    } else if (y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(long[].class))) {
                        long[] jArr = (long[]) value;
                        String str5 = w00.f15506;
                        int length4 = jArr.length;
                        objArr = new Long[length4];
                        while (i2 < length4) {
                            objArr[i2] = Long.valueOf(jArr[i2]);
                            i2++;
                        }
                    } else if (y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(float[].class))) {
                        float[] fArr = (float[]) value;
                        String str6 = w00.f15506;
                        int length5 = fArr.length;
                        objArr = new Float[length5];
                        while (i2 < length5) {
                            objArr[i2] = Float.valueOf(fArr[i2]);
                            i2++;
                        }
                    } else {
                        if (!y21.m9980(orCreateKotlinClass, b42Var.getOrCreateKotlinClass(double[].class))) {
                            mw.m7328("Key ", str, " has invalid type ", orCreateKotlinClass);
                            return;
                        }
                        double[] dArr = (double[]) value;
                        String str7 = w00.f15506;
                        int length6 = dArr.length;
                        objArr = new Double[length6];
                        while (i2 < length6) {
                            objArr[i2] = Double.valueOf(dArr[i2]);
                            i2++;
                        }
                    }
                    value = objArr;
                }
            }
            this.f8051.put(str, value);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m6381(yl1 yl1Var) {
        yl1Var.getClass();
        int i2 = yl1Var.f16827;
        int i3 = yl1Var.f16826;
        Integer valueOf = Integer.valueOf(i2);
        LinkedHashMap linkedHashMap = this.f8051;
        Object obj = linkedHashMap.get(valueOf);
        if (obj == null) {
            obj = new TreeMap();
            linkedHashMap.put(valueOf, obj);
        }
        TreeMap treeMap = (TreeMap) obj;
        if (treeMap.containsKey(Integer.valueOf(i3))) {
            Objects.toString(treeMap.get(Integer.valueOf(i3)));
            yl1Var.toString();
        }
        treeMap.put(Integer.valueOf(i3), yl1Var);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public sh2 m6382(xc3 xc3Var) {
        xc3Var.getClass();
        return (sh2) this.f8051.remove(xc3Var);
    }
}
