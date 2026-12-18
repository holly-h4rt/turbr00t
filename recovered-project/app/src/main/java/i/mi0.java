package i;

import java.math.BigInteger;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class mi0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final BigInteger f9639 = BigInteger.valueOf(5);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final BigInteger f9638 = BigInteger.valueOf(10000000000000000L);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final BigInteger f9640 = BigInteger.valueOf(152587890625L);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final BigInteger[] f9637 = {BigInteger.ONE, BigInteger.TEN, BigInteger.valueOf(100), BigInteger.valueOf(1000), BigInteger.valueOf(10000), BigInteger.valueOf(100000), BigInteger.valueOf(1000000), BigInteger.valueOf(10000000), BigInteger.valueOf(100000000), BigInteger.valueOf(1000000000), BigInteger.valueOf(10000000000L), BigInteger.valueOf(100000000000L), BigInteger.valueOf(1000000000000L), BigInteger.valueOf(10000000000000L), BigInteger.valueOf(100000000000000L), BigInteger.valueOf(1000000000000000L)};

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static li0 m7272(long j, long j2) {
        long j3 = j & 4294967295L;
        long j4 = j >>> 32;
        long j5 = j2 & 4294967295L;
        long j6 = j2 >>> 32;
        long j7 = j4 * j6;
        long j8 = j6 * j3;
        return new li0(j7 + ((((j4 * j5) + ((j3 * j5) >>> 32)) + (4294967295L & j8)) >>> 32) + (j8 >>> 32));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static BigInteger m7273(TreeMap treeMap, int i2) {
        int i3 = i2 & (-16);
        Map.Entry floorEntry = treeMap.floorEntry(Integer.valueOf(i3));
        int intValue = ((Integer) floorEntry.getKey()).intValue();
        BigInteger bigInteger = (BigInteger) floorEntry.getValue();
        if (intValue == i3) {
            return bigInteger;
        }
        int i4 = i3 - intValue;
        BigInteger bigInteger2 = (BigInteger) treeMap.get(Integer.valueOf(i4));
        if (bigInteger2 == null) {
            bigInteger2 = m7273(treeMap, i4);
            treeMap.put(Integer.valueOf(i4), bigInteger2);
        }
        return hj0.m5838(bigInteger, bigInteger2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static BigInteger m7274(NavigableMap navigableMap, int i2) {
        BigInteger[] bigIntegerArr = f9637;
        if (i2 < bigIntegerArr.length) {
            return bigIntegerArr[i2];
        }
        if (navigableMap == null) {
            return f9639.pow(i2).shiftLeft(i2);
        }
        Map.Entry floorEntry = navigableMap.floorEntry(Integer.valueOf(i2));
        Integer num = (Integer) floorEntry.getKey();
        return num.intValue() == i2 ? (BigInteger) floorEntry.getValue() : hj0.m5838((BigInteger) floorEntry.getValue(), m7274(navigableMap, i2 - num.intValue()));
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m7275(TreeMap treeMap, int i2, int i3) {
        if (i3 - i2 > 18) {
            int i4 = i3 - ((((i3 - ((i2 + i3) >>> 1)) + 15) >> 4) << 4);
            int i5 = i3 - i4;
            if (treeMap.containsKey(Integer.valueOf(i5))) {
                return;
            }
            m7275(treeMap, i2, i4);
            m7275(treeMap, i4, i3);
            treeMap.put(Integer.valueOf(i5), m7273(treeMap, i5));
        }
    }
}
