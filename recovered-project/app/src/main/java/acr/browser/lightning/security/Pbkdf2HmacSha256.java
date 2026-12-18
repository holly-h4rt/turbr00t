package acr.browser.lightning.security;

import i.jk;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class Pbkdf2HmacSha256 {
    private static final String MAC_ALGORITHM = "HmacSHA256";

    private Pbkdf2HmacSha256() {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] derive(byte[] bArr, byte[] bArr2, int i2, int i3) {
        byte[] bArr3;
        String str;
        byte[] bArr4;
        byte[] bArr5;
        int length;
        if (i2 <= 0) {
            bArr3 = null;
            str = "Iterations must be positive";
        } else {
            if (i3 > 0) {
                Mac mac = Mac.getInstance(MAC_ALGORITHM);
                mac.init(new SecretKeySpec(bArr, MAC_ALGORITHM));
                int macLength = mac.getMacLength();
                int i4 = 1;
                int i5 = ((i3 + macLength) - 1) / macLength;
                byte[] bArr6 = new byte[i3];
                byte[] copyOf = Arrays.copyOf(bArr2, bArr2.length + 4);
                byte[] bArr7 = new byte[macLength];
                byte[] bArr8 = new byte[macLength];
                int i6 = 1;
                int i7 = 0;
                while (i6 <= i5) {
                    try {
                        length = copyOf.length;
                        bArr4 = null;
                    } catch (Throwable th) {
                        th = th;
                        bArr4 = null;
                    }
                    try {
                        copyOf[length - 4] = (byte) (i6 >>> 24);
                        copyOf[length - 3] = (byte) (i6 >>> 16);
                        copyOf[length - 2] = (byte) (i6 >>> 8);
                        copyOf[length - 1] = (byte) i6;
                        bArr5 = mac.doFinal(copyOf);
                        try {
                            System.arraycopy(bArr5, 0, bArr7, 0, macLength);
                            int i8 = i4;
                            while (i8 < i2) {
                                mac.update(bArr5);
                                mac.doFinal(bArr8, 0);
                                for (int i9 = 0; i9 < macLength; i9++) {
                                    bArr7[i9] = (byte) (bArr7[i9] ^ bArr8[i9]);
                                }
                                i8++;
                                byte[] bArr9 = bArr8;
                                bArr8 = bArr5;
                                bArr5 = bArr9;
                            }
                            int min = Math.min(macLength, i3 - i7);
                            System.arraycopy(bArr7, 0, bArr6, i7, min);
                            i7 += min;
                            Arrays.fill(bArr7, (byte) 0);
                            Arrays.fill(bArr5, (byte) 0);
                            i6++;
                            i4 = 1;
                        } catch (Throwable th2) {
                            th = th2;
                            Arrays.fill(copyOf, (byte) 0);
                            Arrays.fill(bArr7, (byte) 0);
                            if (bArr5 != null) {
                                Arrays.fill(bArr5, (byte) 0);
                            }
                            Arrays.fill(bArr8, (byte) 0);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bArr5 = bArr4;
                        Arrays.fill(copyOf, (byte) 0);
                        Arrays.fill(bArr7, (byte) 0);
                        if (bArr5 != null) {
                        }
                        Arrays.fill(bArr8, (byte) 0);
                        throw th;
                    }
                }
                Arrays.fill(copyOf, (byte) 0);
                Arrays.fill(bArr7, (byte) 0);
                Arrays.fill(bArr8, (byte) 0);
                return bArr6;
            }
            bArr3 = null;
            str = "Output length must be positive";
        }
        jk.m6316(str);
        return bArr3;
    }

    public static boolean isWellFormedUtf16(char[] cArr) {
        int i2 = 0;
        while (true) {
            int length = cArr.length;
            if (i2 >= length) {
                return true;
            }
            char c = cArr[i2];
            if (Character.isHighSurrogate(c)) {
                i2++;
                if (i2 >= length || !Character.isLowSurrogate(cArr[i2])) {
                    return false;
                }
            } else if (Character.isLowSurrogate(c)) {
                return false;
            }
            i2++;
        }
    }

    public static byte[] utf8(char[] cArr) {
        if (!isWellFormedUtf16(cArr)) {
            throw new MalformedInputException(1);
        }
        CharsetEncoder newEncoder = StandardCharsets.UTF_8.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ByteBuffer encode = newEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(cArr));
        byte[] bArr = null;
        try {
            bArr = new byte[encode.remaining()];
            encode.get(bArr);
            if (encode.hasArray()) {
                Arrays.fill(encode.array(), (byte) 0);
            }
            return bArr;
        } catch (Throwable th) {
            if (encode.hasArray()) {
                Arrays.fill(encode.array(), (byte) 0);
            }
            if (bArr != null) {
                Arrays.fill(bArr, (byte) 0);
            }
            throw th;
        }
    }
}
