package com.aspsine.multithreaddownload.core;

import i.d43;
import java.util.Comparator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AlphanumComparator implements Comparator<String> {
    private String getChunk(String str, int i2, int i3) {
        StringBuilder sb = new StringBuilder();
        char charAt = str.charAt(i3);
        sb.append(charAt);
        int i4 = i3 + 1;
        if (!isDigit(charAt)) {
            while (i4 < i2) {
                char charAt2 = str.charAt(i4);
                if (isDigit(charAt2)) {
                    break;
                }
                sb.append(charAt2);
                i4++;
            }
        } else {
            while (i4 < i2) {
                char charAt3 = str.charAt(i4);
                if (!isDigit(charAt3)) {
                    break;
                }
                sb.append(charAt3);
                i4++;
            }
        }
        return sb.toString();
    }

    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    @Override // java.util.Comparator
    public int compare(String str, String str2) {
        int compareToIgnoreCase;
        if (str == null || str2 == null) {
            return 0;
        }
        try {
            int length = str.length();
            int length2 = str2.length();
            int i2 = 0;
            int i3 = 0;
            loop0: while (i2 < length && i3 < length2) {
                String chunk = getChunk(str, length, i2);
                i2 += chunk.length();
                String chunk2 = getChunk(str2, length2, i3);
                i3 += chunk2.length();
                if (isDigit(chunk.charAt(0)) && isDigit(chunk2.charAt(0))) {
                    int length3 = chunk.length();
                    compareToIgnoreCase = length3 - chunk2.length();
                    if (compareToIgnoreCase == 0) {
                        for (int i4 = 0; i4 < length3; i4++) {
                            compareToIgnoreCase = chunk.charAt(i4) - chunk2.charAt(i4);
                            if (compareToIgnoreCase != 0) {
                                break loop0;
                            }
                        }
                    }
                } else {
                    compareToIgnoreCase = chunk.compareToIgnoreCase(chunk2);
                }
                if (compareToIgnoreCase != 0) {
                    return compareToIgnoreCase;
                }
            }
            return length - length2;
        } catch (Throwable unused) {
            return d43.m4389(str, str2);
        }
    }
}
