package com.frostwire.jlibtorrent;

import i.f30;
import i.jk;
import i.vk0;
import i.vs1;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
final class Files {
    private static final int EOF = -1;

    private Files() {
    }

    public static byte[] bytes(File file) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = openInputStream(file);
            try {
                byte[] byteArray = toByteArray(fileInputStream, file.length());
                closeQuietly((InputStream) fileInputStream);
                return byteArray;
            } catch (Throwable th) {
                th = th;
                closeQuietly((InputStream) fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void closeQuietly(InputStream inputStream) {
        closeQuietly((Closeable) inputStream);
    }

    private static FileInputStream openInputStream(File file) {
        String valueOf;
        String str;
        if (!file.exists()) {
            throw new FileNotFoundException(f30.m5288("File '", String.valueOf(file), "' does not exist"));
        }
        if (file.isDirectory()) {
            valueOf = String.valueOf(file);
            str = "' exists but is a directory";
        } else {
            if (file.canRead()) {
                return new FileInputStream(file);
            }
            valueOf = String.valueOf(file);
            str = "' cannot be read";
        }
        vk0.m9708(f30.m5288("File '", valueOf, str));
        return null;
    }

    private static byte[] toByteArray(InputStream inputStream, int i2) {
        if (i2 < 0) {
            jk.m6316(f30.m5276(i2, "Size must be equal or greater than zero: "));
            return null;
        }
        int i3 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i2];
        while (i3 < i2) {
            int read = inputStream.read(bArr, i3, i2 - i3);
            if (read == -1) {
                break;
            }
            i3 += read;
        }
        if (i3 == i2) {
            return bArr;
        }
        vk0.m9708(vs1.m9735(i3, i2, "Unexpected readed size. current: ", ", excepted: "));
        return null;
    }

    private static byte[] toByteArray(InputStream inputStream, long j) {
        if (j <= 2147483647L) {
            return toByteArray(inputStream, (int) j);
        }
        jk.m6316(f30.m5270(j, "Size cannot be greater than Integer max value: "));
        return null;
    }
}
