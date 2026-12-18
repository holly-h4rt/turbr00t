package com.dropbox.core;

import com.dropbox.core.util.IOUtil;
import i.jk;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.Throwable;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class DbxStreamReader<E extends Throwable> {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ByteArrayCopier extends DbxStreamReader<RuntimeException> {
        private final byte[] data;
        private final int length;
        private final int offset;

        public ByteArrayCopier(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }

        public ByteArrayCopier(byte[] bArr, int i2, int i3) {
            int length;
            if (bArr == null) {
                jk.m6316("'data' can't be null");
                throw null;
            }
            if (i2 < 0 || i2 >= (length = bArr.length)) {
                jk.m6316("'offset' is out of bounds");
                throw null;
            }
            int i4 = i2 + i3;
            if (i4 < i2 || i4 > length) {
                jk.m6316("'offset+length' is out of bounds");
                throw null;
            }
            this.data = bArr;
            this.offset = i2;
            this.length = i3;
        }

        @Override // com.dropbox.core.DbxStreamReader
        public void read(NoThrowInputStream noThrowInputStream) {
            noThrowInputStream.read(this.data, this.offset, this.length);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class OutputStreamCopier extends DbxStreamReader<IOException> {
        private final OutputStream dest;

        public OutputStreamCopier(OutputStream outputStream) {
            this.dest = outputStream;
        }

        @Override // com.dropbox.core.DbxStreamReader
        public void read(NoThrowInputStream noThrowInputStream) {
            IOUtil.copyStreamToStream(noThrowInputStream, this.dest);
        }
    }

    public abstract void read(NoThrowInputStream noThrowInputStream);
}
