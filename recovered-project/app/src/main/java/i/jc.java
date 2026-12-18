package i;

import acr.browser.lightning.security.Pbkdf2HmacSha256;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class jc {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final byte[] f7688 = {49, 68, 77, 67, 82, 89, 80, 84};

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final byte[] f7687 = {0, 1};

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final long f7689 = 58;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static ic m6232(OutputStream outputStream, char[] cArr) {
        if (cArr.length <= 1024 && Pbkdf2HmacSha256.isWellFormedUtf16(cArr)) {
            try {
                SecureRandom secureRandom = new SecureRandom();
                byte[] bArr = new byte[16];
                byte[] bArr2 = new byte[12];
                secureRandom.nextBytes(bArr);
                secureRandom.nextBytes(bArr2);
                byte[] array = ByteBuffer.allocate(4).putInt(600000).array();
                SecretKeySpec m6237 = m6237(cArr, bArr, 600000);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, m6237, new GCMParameterSpec(128, bArr2));
                byte[] bArr3 = f7688;
                byte[] bArr4 = f7687;
                ByteBuffer allocate = ByteBuffer.allocate(42);
                allocate.put(bArr3).put(bArr4).put(array).put(bArr).put(bArr2);
                if (allocate.position() != allocate.capacity()) {
                    throw new IllegalStateException("AAD buffer not fully populated");
                }
                cipher.updateAAD(allocate.array());
                outputStream.write(allocate.array());
                return new ic(outputStream, cipher);
            } catch (IOException | GeneralSecurityException unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0022, code lost:
    
        if (r1 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r1 != null) goto L19;
     */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m6233(lx0 lx0Var) {
        boolean z = false;
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = lx0Var.m7012();
            if (fileInputStream != null) {
                byte[] bArr = f7688;
                byte[] bArr2 = new byte[8];
                m6235(fileInputStream, bArr2);
                if (Arrays.equals(bArr2, bArr)) {
                    z = true;
                }
            }
        } catch (IOException unused) {
        } catch (Throwable th) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
        return z;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static ic m6234(FileOutputStream fileOutputStream, String str) {
        if (str.length() > 1024) {
            return null;
        }
        char[] charArray = str.toCharArray();
        try {
            return m6232(fileOutputStream, charArray);
        } finally {
            Arrays.fill(charArray, (char) 0);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m6235(InputStream inputStream, byte[] bArr) {
        int i2 = 0;
        while (true) {
            int length = bArr.length;
            if (i2 >= length) {
                return;
            }
            int read = inputStream.read(bArr, i2, length - i2);
            if (read == -1) {
                throw new IOException("Unexpected end of stream while reading header fields. Expected " + length + " bytes but got " + i2);
            }
            i2 += read;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static hc m6236(FileInputStream fileInputStream, String str) {
        if (str.length() > 1024) {
            return null;
        }
        char[] charArray = str.toCharArray();
        try {
            return m6238(fileInputStream, charArray);
        } finally {
            Arrays.fill(charArray, (char) 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0042  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SecretKeySpec m6237(char[] cArr, byte[] bArr, int i2) {
        byte[] bArr2;
        if (cArr.length > 1024) {
            throw new GeneralSecurityException("Backup password exceeds the character limit");
        }
        byte[] bArr3 = null;
        try {
            byte[] utf8 = Pbkdf2HmacSha256.utf8(cArr);
            try {
                bArr3 = Pbkdf2HmacSha256.derive(utf8, bArr, i2, 32);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr3, "AES");
                if (utf8 != null) {
                    Arrays.fill(utf8, (byte) 0);
                }
                if (bArr3 != null) {
                    Arrays.fill(bArr3, (byte) 0);
                }
                return secretKeySpec;
            } catch (IOException e) {
                e = e;
                byte[] bArr4 = bArr3;
                bArr3 = utf8;
                bArr2 = bArr4;
                try {
                    throw new GeneralSecurityException("Unable to encode backup password", e);
                } catch (Throwable th) {
                    th = th;
                    if (bArr3 != null) {
                        Arrays.fill(bArr3, (byte) 0);
                    }
                    if (bArr2 != null) {
                        Arrays.fill(bArr2, (byte) 0);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                byte[] bArr5 = bArr3;
                bArr3 = utf8;
                bArr2 = bArr5;
                if (bArr3 != null) {
                }
                if (bArr2 != null) {
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            bArr2 = null;
        } catch (Throwable th3) {
            th = th3;
            bArr2 = null;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static hc m6238(InputStream inputStream, char[] cArr) {
        if (cArr.length <= 1024 && Pbkdf2HmacSha256.isWellFormedUtf16(cArr)) {
            try {
                byte[] bArr = f7688;
                byte[] bArr2 = new byte[8];
                m6235(inputStream, bArr2);
                if (!Arrays.equals(bArr2, bArr)) {
                    throw new GeneralSecurityException("Invalid magic header: NOT an encrypted backup");
                }
                byte[] bArr3 = f7687;
                byte[] bArr4 = new byte[2];
                m6235(inputStream, bArr4);
                if (!Arrays.equals(bArr4, bArr3)) {
                    throw new GeneralSecurityException("Unsupported backup version: " + Arrays.toString(bArr4));
                }
                byte[] bArr5 = new byte[4];
                m6235(inputStream, bArr5);
                int i2 = ByteBuffer.wrap(bArr5).getInt();
                if (i2 < 1000 || i2 > 1000000) {
                    throw new GeneralSecurityException("Invalid iteration count detected: " + i2 + " (must be between 1000 and 1000000)");
                }
                byte[] bArr6 = new byte[16];
                m6235(inputStream, bArr6);
                byte[] bArr7 = new byte[12];
                m6235(inputStream, bArr7);
                SecretKeySpec m6237 = m6237(cArr, bArr6, i2);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, m6237, new GCMParameterSpec(128, bArr7));
                ByteBuffer allocate = ByteBuffer.allocate(42);
                allocate.put(bArr).put(bArr4).put(bArr5).put(bArr6).put(bArr7);
                if (allocate.position() != allocate.capacity()) {
                    throw new IllegalStateException("AAD buffer not fully populated");
                }
                cipher.updateAAD(allocate.array());
                return new hc(inputStream, cipher);
            } catch (IOException | GeneralSecurityException unused) {
            }
        }
        return null;
    }
}
