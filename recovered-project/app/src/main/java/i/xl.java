package i;

import java.io.EOFException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class xl implements Serializable, Comparable {
    private static final long serialVersionUID = 1;

    /* renamed from: ۦۖۜ */
    public static final xl f16322 = new xl(new byte[0]);

    /* renamed from: ۦۖۘ */
    public final byte[] f16323;

    /* renamed from: ۦۖۙ */
    public transient int f16324;

    /* renamed from: ۦۖ۟ */
    public transient String f16325;

    public xl(byte[] bArr) {
        bArr.getClass();
        this.f16323 = bArr;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        int readInt = objectInputStream.readInt();
        if (readInt < 0) {
            jk.m6317(f30.m5276(readInt, "byteCount < 0: "));
            return;
        }
        byte[] bArr = new byte[readInt];
        int i2 = 0;
        while (i2 < readInt) {
            int read = objectInputStream.read(bArr, i2, readInt - i2);
            if (read == -1) {
                throw new EOFException();
            }
            i2 += read;
        }
        xl xlVar = new xl(bArr);
        Field declaredField = xl.class.getDeclaredField("ۦۖۘ");
        declaredField.setAccessible(true);
        declaredField.set(this, xlVar.f16323);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(this.f16323.length);
        objectOutputStream.write(this.f16323);
    }

    /* renamed from: ۦۖۚ */
    public static int m9925(xl xlVar, xl xlVar2) {
        xlVar.getClass();
        xlVar2.getClass();
        return xlVar.mo9136(xlVar2.mo9137());
    }

    /* renamed from: ۦۖۜ */
    public static /* synthetic */ xl m9926(xl xlVar, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = -1234567890;
        }
        return xlVar.mo9131(i2, i3);
    }

    /* renamed from: ۦۖۦ */
    public static int m9927(xl xlVar, xl xlVar2) {
        xlVar.getClass();
        xlVar2.getClass();
        return xlVar.mo9133(0, xlVar2.mo9137());
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof xl)) {
                return false;
            }
            xl xlVar = (xl) obj;
            int mo9134 = xlVar.mo9134();
            byte[] bArr = this.f16323;
            int length = bArr.length;
            if (mo9134 != length || !xlVar.mo9128(0, bArr, 0, length)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i2 = this.f16324;
        if (i2 != 0) {
            return i2;
        }
        int hashCode = Arrays.hashCode(this.f16323);
        this.f16324 = hashCode;
        return hashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x00db, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x010f, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0113, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x00bb, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0152, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0159, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x014b, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0187, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x018a, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x018d, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x011f, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0190, code lost:
    
        if (r5 != 64) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x000d, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0083, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00a9, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0072, code lost:
    
        if (r5 == 64) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00e3, code lost:
    
        if (r5 == 64) goto L389;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        StringBuilder sb;
        int i2;
        xl xlVar = this;
        byte[] bArr = xlVar.f16323;
        int length = bArr.length;
        if (length == 0) {
            return "[size=0]";
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        loop0: while (true) {
            if (i3 >= length) {
                break;
            }
            byte b = bArr[i3];
            if (b >= 0) {
                int i6 = i4 + 1;
                if (i4 != 64) {
                    if ((b != 10 && b != 13 && ((b >= 0 && b < 32) || (Byte.MAX_VALUE <= b && b < 160))) || b == 65533) {
                        break;
                    }
                    i5 += b < 65536 ? 1 : 2;
                    i3++;
                    i4 = i6;
                    while (i3 < length) {
                        byte b2 = bArr[i3];
                        if (b2 >= 0) {
                            i3++;
                            int i7 = i4 + 1;
                            if (i4 != 64) {
                                if ((b2 != 10 && b2 != 13 && ((b2 >= 0 && b2 < 32) || (Byte.MAX_VALUE <= b2 && b2 < 160))) || b2 == 65533) {
                                    break loop0;
                                }
                                i5 += b2 < 65536 ? 1 : 2;
                                i4 = i7;
                            } else {
                                break loop0;
                            }
                        }
                    }
                } else {
                    break;
                }
            } else if ((b >> 5) == -2) {
                int i8 = i3 + 1;
                if (length > i8) {
                    byte b3 = bArr[i8];
                    if ((b3 & 192) == 128) {
                        int i9 = (b3 ^ 3968) ^ (b << 6);
                        if (i9 >= 128) {
                            i2 = i4 + 1;
                            if (i4 != 64) {
                                if ((i9 != 10 && i9 != 13 && ((i9 >= 0 && i9 < 32) || (127 <= i9 && i9 < 160))) || i9 == 65533) {
                                    break;
                                }
                                i5 += i9 < 65536 ? 1 : 2;
                                i3 += 2;
                                i4 = i2;
                            } else {
                                break;
                            }
                        }
                    }
                }
            } else if ((b >> 4) == -2) {
                int i10 = i3 + 2;
                if (length > i10) {
                    byte b4 = bArr[i3 + 1];
                    if ((b4 & 192) == 128) {
                        byte b5 = bArr[i10];
                        if ((b5 & 192) == 128) {
                            int i11 = ((b5 ^ (-123008)) ^ (b4 << 6)) ^ (b << 12);
                            if (i11 >= 2048) {
                                if (55296 > i11 || i11 >= 57344) {
                                    i2 = i4 + 1;
                                    if (i4 != 64) {
                                        if ((i11 != 10 && i11 != 13 && ((i11 >= 0 && i11 < 32) || (127 <= i11 && i11 < 160))) || i11 == 65533) {
                                            break;
                                        }
                                        i5 += i11 < 65536 ? 1 : 2;
                                        i3 += 3;
                                        i4 = i2;
                                    } else {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            } else if ((b >> 3) == -2) {
                int i12 = i3 + 3;
                if (length > i12) {
                    byte b6 = bArr[i3 + 1];
                    if ((b6 & 192) == 128) {
                        byte b7 = bArr[i3 + 2];
                        if ((b7 & 192) == 128) {
                            byte b8 = bArr[i12];
                            if ((b8 & 192) == 128) {
                                int i13 = (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12)) ^ (b << 18);
                                if (i13 <= 1114111) {
                                    if (55296 > i13 || i13 >= 57344) {
                                        if (i13 >= 65536) {
                                            i2 = i4 + 1;
                                            if (i4 != 64) {
                                                if ((i13 != 10 && i13 != 13 && ((i13 >= 0 && i13 < 32) || (127 <= i13 && i13 < 160))) || i13 == 65533) {
                                                    break;
                                                }
                                                i5 += i13 < 65536 ? 1 : 2;
                                                i3 += 4;
                                                i4 = i2;
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        i5 = -1;
        if (i5 != -1) {
            String m9928 = xlVar.m9928();
            String m6308 = jj2.m6308(jj2.m6308(jj2.m6308(m9928.substring(0, i5), "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i5 >= m9928.length()) {
                return "[text=" + m6308 + ']';
            }
            sb = new StringBuilder("[size=");
            sb.append(xlVar.f16323.length);
            sb.append(" text=");
            sb.append(m6308);
        } else {
            if (xlVar.f16323.length <= 64) {
                return "[hex=" + xlVar.mo9132() + ']';
            }
            sb = new StringBuilder("[size=");
            sb.append(xlVar.f16323.length);
            sb.append(" hex=");
            byte[] bArr2 = xlVar.f16323;
            int length2 = bArr2.length;
            if (64 > length2) {
                jk.m6317(f30.m5297(new StringBuilder("endIndex > length("), xlVar.f16323.length, ')'));
                return null;
            }
            if (64 != length2) {
                xlVar = new xl(ja.m6212(bArr2, 0, 64));
            }
            sb.append(xlVar.mo9132());
        }
        sb.append("…]");
        return sb.toString();
    }

    /* renamed from: ۥۡ۬ۗ */
    public xl mo9126() {
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f16323;
            int length = bArr.length;
            if (i2 >= length) {
                return this;
            }
            byte b = bArr[i2];
            if (b >= 65 && b <= 90) {
                byte[] copyOf = Arrays.copyOf(bArr, length);
                copyOf[i2] = (byte) (b + 32);
                for (int i3 = i2 + 1; i3 < copyOf.length; i3++) {
                    byte b2 = copyOf[i3];
                    if (b2 >= 65 && b2 <= 90) {
                        copyOf[i3] = (byte) (b2 + 32);
                    }
                }
                return new xl(copyOf);
            }
            i2++;
        }
    }

    /* renamed from: ۦۖۖ */
    public final String m9928() {
        String str = this.f16325;
        if (str != null) {
            return str;
        }
        byte[] mo9137 = mo9137();
        mo9137.getClass();
        String str2 = new String(mo9137, yp.f16917);
        this.f16325 = str2;
        return str2;
    }

    /* renamed from: ۦۖۗ */
    public void mo9127(zk zkVar, int i2) {
        zkVar.write(this.f16323, 0, i2);
    }

    /* renamed from: ۦۖۘ */
    public boolean mo9128(int i2, byte[] bArr, int i3, int i4) {
        bArr.getClass();
        if (i2 >= 0) {
            byte[] bArr2 = this.f16323;
            if (i2 <= bArr2.length - i4 && i3 >= 0 && i3 <= bArr.length - i4 && lt2.m6877(bArr2, i2, i3, bArr, i4)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖۙ */
    public String mo9129(Charset charset) {
        charset.getClass();
        return new String(this.f16323, charset);
    }

    /* renamed from: ۦۖۛ */
    public boolean mo9130(int i2, xl xlVar, int i3) {
        xlVar.getClass();
        return xlVar.mo9128(0, this.f16323, i2, i3);
    }

    /* renamed from: ۦۖ۟ */
    public xl mo9131(int i2, int i3) {
        String str;
        if (i3 == -1234567890) {
            i3 = mo9134();
        }
        if (i2 >= 0) {
            byte[] bArr = this.f16323;
            int length = bArr.length;
            if (i3 > length) {
                jk.m6317(f30.m5297(new StringBuilder("endIndex > length("), this.f16323.length, ')'));
                return null;
            }
            if (i3 - i2 >= 0) {
                return (i2 == 0 && i3 == length) ? this : new xl(ja.m6212(bArr, i2, i3));
            }
            str = "endIndex < beginIndex";
        } else {
            str = "beginIndex < 0";
        }
        jk.m6316(str);
        return null;
    }

    /* renamed from: ۦۖ۠ */
    public String mo9132() {
        byte[] bArr = this.f16323;
        char[] cArr = new char[bArr.length << 1];
        int i2 = 0;
        for (byte b : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = b23.f2968;
            cArr[i2] = cArr2[(b >> 4) & 15];
            i2 += 2;
            cArr[i3] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* renamed from: ۦۖۡ */
    public int mo9133(int i2, byte[] bArr) {
        bArr.getClass();
        int length = this.f16323.length;
        int length2 = bArr.length;
        int i3 = length - length2;
        int max = Math.max(i2, 0);
        if (max <= i3) {
            while (!lt2.m6877(this.f16323, max, 0, bArr, length2)) {
                if (max != i3) {
                    max++;
                }
            }
            return max;
        }
        return -1;
    }

    /* renamed from: ۦۖۢ */
    public int mo9134() {
        return this.f16323.length;
    }

    /* renamed from: ۦۖۤ */
    public byte mo9135(int i2) {
        return this.f16323[i2];
    }

    /* renamed from: ۦۖۥ */
    public int mo9136(byte[] bArr) {
        bArr.getClass();
        int mo9134 = mo9134();
        int length = this.f16323.length;
        int length2 = bArr.length;
        for (int min = Math.min(mo9134, length - length2); -1 < min; min--) {
            if (lt2.m6877(this.f16323, min, 0, bArr, length2)) {
                return min;
            }
        }
        return -1;
    }

    /* renamed from: ۦۖۧ */
    public byte[] mo9137() {
        return this.f16323;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r0 < r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        if (r7 < r8) goto L31;
     */
    @Override // java.lang.Comparable
    /* renamed from: ۦۖۨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compareTo(xl xlVar) {
        xlVar.getClass();
        int mo9134 = mo9134();
        int mo91342 = xlVar.mo9134();
        int min = Math.min(mo9134, mo91342);
        for (int i2 = 0; i2 < min; i2++) {
            int mo9135 = mo9135(i2) & 255;
            int mo91352 = xlVar.mo9135(i2) & 255;
            if (mo9135 == mo91352) {
            }
        }
        if (mo9134 == mo91342) {
            return 0;
        }
    }

    /* renamed from: ۦۖ۫ */
    public String mo9138() {
        byte[] bArr = this.f16323;
        byte[] bArr2 = a.f2454;
        bArr.getClass();
        bArr2.getClass();
        int length = bArr.length;
        byte[] bArr3 = new byte[((length + 2) / 3) << 2];
        int i2 = length - (length % 3);
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            byte b = bArr[i3];
            int i5 = i3 + 2;
            byte b2 = bArr[i3 + 1];
            i3 += 3;
            byte b3 = bArr[i5];
            bArr3[i4] = bArr2[(b & 255) >> 2];
            bArr3[i4 + 1] = bArr2[((b & 3) << 4) | ((b2 & 255) >> 4)];
            int i6 = i4 + 3;
            bArr3[i4 + 2] = bArr2[((b2 & 15) << 2) | ((b3 & 255) >> 6)];
            i4 += 4;
            bArr3[i6] = bArr2[b3 & 63];
        }
        int i7 = length - i2;
        if (i7 == 1) {
            byte b4 = bArr[i3];
            bArr3[i4] = bArr2[(b4 & 255) >> 2];
            bArr3[i4 + 1] = bArr2[(b4 & 3) << 4];
            bArr3[i4 + 2] = 61;
            bArr3[i4 + 3] = 61;
        } else if (i7 == 2) {
            byte b5 = bArr[i3];
            byte b6 = bArr[i3 + 1];
            bArr3[i4] = bArr2[(b5 & 255) >> 2];
            bArr3[i4 + 1] = bArr2[((b5 & 3) << 4) | ((b6 & 255) >> 4)];
            bArr3[i4 + 2] = bArr2[(b6 & 15) << 2];
            bArr3[i4 + 3] = 61;
        }
        return new String(bArr3, yp.f16917);
    }

    /* renamed from: ۦۖ۬ */
    public xl mo9139(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f16323, 0, mo9134());
        byte[] digest = messageDigest.digest();
        digest.getClass();
        return new xl(digest);
    }
}
