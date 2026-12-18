package com.dropbox.core.util;

import i.f30;
import i.jk;
import i.jw0;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class IOUtil {
    public static final int DEFAULT_COPY_BUFFER_SIZE = 16384;
    public static final InputStream EmptyInputStream = new InputStream() { // from class: com.dropbox.core.util.IOUtil.1
        @Override // java.io.InputStream
        public int read() {
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr) {
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) {
            return -1;
        }
    };
    public static final OutputStream BlackHoleOutputStream = new OutputStream() { // from class: com.dropbox.core.util.IOUtil.2
        @Override // java.io.OutputStream
        public void write(int i2) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i2, int i3) {
        }
    };

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class LimitInputStream extends FilterInputStream {
        private long left;

        public LimitInputStream(InputStream inputStream, long j) {
            super(inputStream);
            if (inputStream == null) {
                jk.m6313("in");
                throw null;
            }
            if (j >= 0) {
                this.left = j;
            } else {
                jk.m6316("limit must be non-negative");
                throw null;
            }
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() {
            return (int) Math.min(((FilterInputStream) this).in.available(), this.left);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public boolean markSupported() {
            return false;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() {
            if (this.left == 0) {
                return -1;
            }
            int read = ((FilterInputStream) this).in.read();
            if (read != -1) {
                this.left--;
            }
            return read;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) {
            long j = this.left;
            if (j == 0) {
                return -1;
            }
            int read = ((FilterInputStream) this).in.read(bArr, i2, (int) Math.min(i3, j));
            if (read != -1) {
                this.left -= read;
            }
            return read;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() {
            throw new IOException("mark not supported");
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j) {
            long skip = ((FilterInputStream) this).in.skip(Math.min(j, this.left));
            this.left -= skip;
            return skip;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface ProgressListener {
        void onProgress(long j);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ReadException extends WrappedException {
        private static final long serialVersionUID = 0;

        public ReadException(IOException iOException) {
            super(iOException);
        }

        public ReadException(String str, IOException iOException) {
            super(str, iOException);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static abstract class WrappedException extends IOException {
        private static final long serialVersionUID = 0;

        public WrappedException(IOException iOException) {
            super(iOException);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public WrappedException(String str, IOException iOException) {
            super(r2.toString(), iOException);
            StringBuilder m5294 = f30.m5294(str, ": ");
            m5294.append(iOException.getMessage());
        }

        @Override // java.lang.Throwable
        public IOException getCause() {
            return (IOException) super.getCause();
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            String message = super.getCause().getMessage();
            return message == null ? "" : message;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class WriteException extends WrappedException {
        private static final long serialVersionUID = 0;

        public WriteException(IOException iOException) {
            super(iOException);
        }

        public WriteException(String str, IOException iOException) {
            super(str, iOException);
        }
    }

    public static void closeInput(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void closeInput(Reader reader) {
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException unused) {
            }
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

    public static void copyStreamToStream(InputStream inputStream, OutputStream outputStream) {
        copyStreamToStream(inputStream, outputStream, DEFAULT_COPY_BUFFER_SIZE);
    }

    public static void copyStreamToStream(InputStream inputStream, OutputStream outputStream, int i2) {
        copyStreamToStream(inputStream, outputStream, new byte[i2]);
    }

    public static void copyStreamToStream(InputStream inputStream, OutputStream outputStream, byte[] bArr) {
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return;
                }
                try {
                    outputStream.write(bArr, 0, read);
                } catch (IOException e) {
                    throw new WriteException(e);
                }
            } catch (IOException e2) {
                throw new ReadException(e2);
            }
        }
    }

    public static InputStream limit(InputStream inputStream, long j) {
        return new LimitInputStream(inputStream, j);
    }

    public static byte[] slurp(InputStream inputStream, int i2) {
        return slurp(inputStream, i2, new byte[DEFAULT_COPY_BUFFER_SIZE]);
    }

    public static byte[] slurp(InputStream inputStream, int i2, byte[] bArr) {
        if (i2 < 0) {
            jw0.m6363(f30.m5276(i2, "'byteLimit' must be non-negative: "));
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copyStreamToStream(inputStream, byteArrayOutputStream, bArr);
        return byteArrayOutputStream.toByteArray();
    }

    public static String toUtf8String(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            copyStreamToStream(inputStream, byteArrayOutputStream);
            return StringUtil.utf8ToString(byteArrayOutputStream.toByteArray());
        } catch (WriteException e) {
            jk.m6320("impossible", e);
            return null;
        }
    }

    public static Reader utf8Reader(InputStream inputStream) {
        return new InputStreamReader(inputStream, StringUtil.UTF8.newDecoder());
    }

    public static Writer utf8Writer(OutputStream outputStream) {
        return new OutputStreamWriter(outputStream, StringUtil.UTF8.newEncoder());
    }

    public void copyFileToStream(File file, OutputStream outputStream) {
        copyFileToStream(file, outputStream, DEFAULT_COPY_BUFFER_SIZE);
    }

    public void copyFileToStream(File file, OutputStream outputStream, int i2) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                copyStreamToStream(fileInputStream, outputStream, i2);
            } finally {
                closeInput(fileInputStream);
            }
        } catch (IOException e) {
            throw new ReadException(e);
        }
    }

    public void copyStreamToFile(InputStream inputStream, File file) {
        copyStreamToFile(inputStream, file, DEFAULT_COPY_BUFFER_SIZE);
    }

    public void copyStreamToFile(InputStream inputStream, File file, int i2) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                copyStreamToStream(inputStream, fileOutputStream, i2);
                try {
                    fileOutputStream.close();
                } catch (IOException e) {
                    throw new WriteException(e);
                }
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                    throw th;
                } catch (IOException e2) {
                    throw new WriteException(e2);
                }
            }
        } catch (IOException e3) {
            throw new WriteException(e3);
        }
    }
}
