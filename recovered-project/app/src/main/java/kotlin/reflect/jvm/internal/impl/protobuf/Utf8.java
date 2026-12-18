package kotlin.reflect.jvm.internal.impl.protobuf;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
final class Utf8 {
    private static int incompleteStateFor(int i2) {
        if (i2 > -12) {
            return -1;
        }
        return i2;
    }

    private static int incompleteStateFor(int i2, int i3) {
        if (i2 > -12 || i3 > -65) {
            return -1;
        }
        return i2 ^ (i3 << 8);
    }

    private static int incompleteStateFor(int i2, int i3, int i4) {
        if (i2 > -12 || i3 > -65 || i4 > -65) {
            return -1;
        }
        return (i2 ^ (i3 << 8)) ^ (i4 << 16);
    }

    private static int incompleteStateFor(byte[] bArr, int i2, int i3) {
        byte b = bArr[i2 - 1];
        int i4 = i3 - i2;
        if (i4 == 0) {
            return incompleteStateFor(b);
        }
        if (i4 == 1) {
            return incompleteStateFor(b, bArr[i2]);
        }
        if (i4 == 2) {
            return incompleteStateFor(b, bArr[i2], bArr[i2 + 1]);
        }
        throw new AssertionError();
    }

    public static boolean isValidUtf8(byte[] bArr) {
        return isValidUtf8(bArr, 0, bArr.length);
    }

    public static boolean isValidUtf8(byte[] bArr, int i2, int i3) {
        return partialIsValidUtf8(bArr, i2, i3) == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0042, code lost:
    
        if (r7[r8] <= (-65)) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0080, code lost:
    
        if (r7[r6] > (-65)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (r7[r8] > (-65)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0044, code lost:
    
        r8 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int partialIsValidUtf8(int i2, byte[] bArr, int i3, int i4) {
        byte b;
        int i5;
        int i6;
        if (i2 != 0) {
            if (i3 >= i4) {
                return i2;
            }
            byte b2 = (byte) i2;
            if (b2 < -32) {
                if (b2 >= -62) {
                    i6 = i3 + 1;
                }
                return -1;
            }
            if (b2 < -16) {
                byte b3 = (byte) (~(i2 >> 8));
                if (b3 == 0) {
                    int i7 = i3 + 1;
                    byte b4 = bArr[i3];
                    if (i7 >= i4) {
                        return incompleteStateFor(b2, b4);
                    }
                    i3 = i7;
                    b3 = b4;
                }
                if (b3 <= -65 && ((b2 != -32 || b3 >= -96) && (b2 != -19 || b3 < -96))) {
                    i6 = i3 + 1;
                }
            } else {
                byte b5 = (byte) (~(i2 >> 8));
                if (b5 == 0) {
                    i5 = i3 + 1;
                    b5 = bArr[i3];
                    if (i5 >= i4) {
                        return incompleteStateFor(b2, b5);
                    }
                    b = 0;
                } else {
                    b = (byte) (i2 >> 16);
                    i5 = i3;
                }
                if (b == 0) {
                    int i8 = i5 + 1;
                    byte b6 = bArr[i5];
                    if (i8 >= i4) {
                        return incompleteStateFor(b2, b5, b6);
                    }
                    b = b6;
                    i5 = i8;
                }
                if (b5 <= -65) {
                    if ((((b5 + 112) + (b2 << 28)) >> 30) == 0 && b <= -65) {
                        i3 = i5 + 1;
                    }
                }
            }
            return -1;
        }
        return partialIsValidUtf8(bArr, i3, i4);
    }

    public static int partialIsValidUtf8(byte[] bArr, int i2, int i3) {
        while (i2 < i3) {
            if (bArr[i2] < 0) {
                return partialIsValidUtf8NonAscii(bArr, i2, i3);
            }
            i2++;
        }
        return 0;
    }

    private static int partialIsValidUtf8NonAscii(byte[] bArr, int i2, int i3) {
        while (i2 < i3) {
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b < 0) {
                if (b < -32) {
                    if (i4 >= i3) {
                        return b;
                    }
                    if (b >= -62) {
                        i2 += 2;
                        if (bArr[i4] > -65) {
                        }
                    }
                    return -1;
                }
                if (b < -16) {
                    if (i4 >= i3 - 1) {
                        return incompleteStateFor(bArr, i4, i3);
                    }
                    int i5 = i2 + 2;
                    byte b2 = bArr[i4];
                    if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                        i2 += 3;
                        if (bArr[i5] > -65) {
                        }
                    }
                    return -1;
                }
                if (i4 >= i3 - 2) {
                    return incompleteStateFor(bArr, i4, i3);
                }
                int i6 = i2 + 2;
                byte b3 = bArr[i4];
                if (b3 <= -65) {
                    if ((((b3 + 112) + (b << 28)) >> 30) == 0) {
                        int i7 = i2 + 3;
                        if (bArr[i6] <= -65) {
                            i2 += 4;
                            if (bArr[i7] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i2 = i4;
        }
        return 0;
    }
}
