package com.google.android.material.color.utilities;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class QuantizerWsmeans {
    private static final int MAX_ITERATIONS = 10;
    private static final double MIN_MOVEMENT_DISTANCE = 3.0d;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class Distance implements Comparable<Distance> {
        int index = -1;
        double distance = -1.0d;

        @Override // java.lang.Comparable
        public int compareTo(Distance distance) {
            return Double.valueOf(this.distance).compareTo(Double.valueOf(distance.distance));
        }
    }

    private QuantizerWsmeans() {
    }

    public static Map<Integer, Integer> quantize(int[] iArr, int[] iArr2, int i2) {
        boolean z;
        double[] dArr;
        double[] dArr2;
        Integer valueOf;
        int valueOf2;
        Random random = new Random(272008L);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = iArr.length;
        double[][] dArr3 = new double[length];
        int[] iArr3 = new int[length];
        PointProviderLab pointProviderLab = new PointProviderLab();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            z = true;
            if (i3 >= length) {
                break;
            }
            int i5 = iArr[i3];
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i5));
            if (num == null) {
                dArr3[i4] = pointProviderLab.fromInt(i5);
                iArr3[i4] = i5;
                i4++;
                valueOf = Integer.valueOf(i5);
                valueOf2 = 1;
            } else {
                valueOf = Integer.valueOf(i5);
                valueOf2 = Integer.valueOf(num.intValue() + 1);
            }
            linkedHashMap.put(valueOf, valueOf2);
            i3++;
        }
        int[] iArr4 = new int[i4];
        for (int i6 = 0; i6 < i4; i6++) {
            iArr4[i6] = ((Integer) linkedHashMap.get(Integer.valueOf(iArr3[i6]))).intValue();
        }
        int min = Math.min(i2, i4);
        int length2 = iArr2.length;
        if (length2 != 0) {
            min = Math.min(min, length2);
        }
        double[][] dArr4 = new double[min];
        int i7 = 0;
        for (int i8 = 0; i8 < length2; i8++) {
            dArr4[i8] = pointProviderLab.fromInt(iArr2[i8]);
            i7++;
        }
        int i9 = min - i7;
        if (i9 > 0) {
            for (int i10 = 0; i10 < i9; i10++) {
            }
        }
        int[] iArr5 = new int[i4];
        for (int i11 = 0; i11 < i4; i11++) {
            iArr5[i11] = random.nextInt(min);
        }
        int[][] iArr6 = new int[min];
        for (int i12 = 0; i12 < min; i12++) {
            iArr6[i12] = new int[min];
        }
        Distance[][] distanceArr = new Distance[min];
        for (int i13 = 0; i13 < min; i13++) {
            distanceArr[i13] = new Distance[min];
            for (int i14 = 0; i14 < min; i14++) {
                distanceArr[i13][i14] = new Distance();
            }
        }
        int[] iArr7 = new int[min];
        int i15 = 0;
        while (i15 < 10) {
            int i16 = 0;
            while (i16 < min) {
                int i17 = i16 + 1;
                int i18 = i17;
                while (i18 < min) {
                    int[] iArr8 = iArr4;
                    double distance = pointProviderLab.distance(dArr4[i16], dArr4[i18]);
                    Distance distance2 = distanceArr[i18][i16];
                    distance2.distance = distance;
                    distance2.index = i16;
                    Distance distance3 = distanceArr[i16][i18];
                    distance3.distance = distance;
                    distance3.index = i18;
                    i18++;
                    iArr4 = iArr8;
                    iArr5 = iArr5;
                    z = z;
                }
                int[] iArr9 = iArr4;
                int[] iArr10 = iArr5;
                boolean z2 = z;
                Arrays.sort(distanceArr[i16]);
                for (int i19 = 0; i19 < min; i19++) {
                    iArr6[i16][i19] = distanceArr[i16][i19].index;
                }
                iArr4 = iArr9;
                iArr5 = iArr10;
                i16 = i17;
                z = z2;
            }
            int[] iArr11 = iArr4;
            int[] iArr12 = iArr5;
            boolean z3 = z;
            int i20 = 0;
            int i21 = 0;
            while (i20 < i4) {
                double[] dArr5 = dArr3[i20];
                int i22 = iArr12[i20];
                double distance4 = pointProviderLab.distance(dArr5, dArr4[i22]);
                int i23 = i20;
                double d = distance4;
                int i24 = -1;
                int i25 = 0;
                while (i25 < min) {
                    int i26 = i21;
                    int[][] iArr13 = iArr6;
                    if (distanceArr[i22][i25].distance < 4.0d * distance4) {
                        double distance5 = pointProviderLab.distance(dArr5, dArr4[i25]);
                        if (distance5 < d) {
                            d = distance5;
                            i24 = i25;
                        }
                    }
                    i25++;
                    iArr6 = iArr13;
                    i21 = i26;
                }
                int i27 = i21;
                int[][] iArr14 = iArr6;
                if (i24 == -1 || Math.abs(Math.sqrt(d) - Math.sqrt(distance4)) <= 3.0d) {
                    i21 = i27;
                } else {
                    i21 = i27 + 1;
                    iArr12[i23] = i24;
                }
                i20 = i23 + 1;
                iArr6 = iArr14;
            }
            int[][] iArr15 = iArr6;
            if (i21 == 0 && i15 != 0) {
                break;
            }
            double[] dArr6 = new double[min];
            double[] dArr7 = new double[min];
            double[] dArr8 = new double[min];
            boolean z4 = false;
            Arrays.fill(iArr7, 0);
            int i28 = 0;
            while (i28 < i4) {
                int i29 = iArr12[i28];
                double[] dArr9 = dArr3[i28];
                boolean z5 = z4;
                int i30 = iArr11[i28];
                iArr7[i29] = iArr7[i29] + i30;
                double d2 = i30;
                dArr6[i29] = (dArr9[z5 ? 1 : 0] * d2) + dArr6[i29];
                dArr7[i29] = (dArr9[z3 ? 1 : 0] * d2) + dArr7[i29];
                dArr8[i29] = (dArr9[2] * d2) + dArr8[i29];
                i28++;
                z4 = false;
            }
            int i31 = 0;
            while (i31 < min) {
                int i32 = iArr7[i31];
                if (i32 == 0) {
                    dArr4[i31] = new double[]{0.0d, 0.0d, 0.0d};
                    dArr = dArr6;
                    dArr2 = dArr7;
                } else {
                    double d3 = dArr6[i31];
                    dArr = dArr6;
                    dArr2 = dArr7;
                    double d4 = i32;
                    double d5 = d3 / d4;
                    double d6 = dArr2[i31] / d4;
                    double d7 = dArr8[i31] / d4;
                    double[] dArr10 = dArr4[i31];
                    dArr10[0] = d5;
                    dArr10[z3 ? 1 : 0] = d6;
                    dArr10[2] = d7;
                }
                i31++;
                dArr6 = dArr;
                dArr7 = dArr2;
            }
            i15++;
            iArr4 = iArr11;
            iArr5 = iArr12;
            z = z3 ? 1 : 0;
            iArr6 = iArr15;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (int i33 = 0; i33 < min; i33++) {
            int i34 = iArr7[i33];
            if (i34 != 0) {
                int i35 = pointProviderLab.toInt(dArr4[i33]);
                if (!linkedHashMap2.containsKey(Integer.valueOf(i35))) {
                    linkedHashMap2.put(Integer.valueOf(i35), Integer.valueOf(i34));
                }
            }
        }
        return linkedHashMap2;
    }
}
