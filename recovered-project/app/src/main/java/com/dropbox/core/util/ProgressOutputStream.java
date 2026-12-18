package com.dropbox.core.util;

import com.dropbox.core.util.IOUtil;
import java.io.OutputStream;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ProgressOutputStream extends OutputStream {
    private long completed;
    private IOUtil.ProgressListener listener;
    private OutputStream underlying;

    public ProgressOutputStream(OutputStream outputStream) {
        this.underlying = outputStream;
        this.completed = 0L;
    }

    public ProgressOutputStream(OutputStream outputStream, IOUtil.ProgressListener progressListener) {
        this(outputStream);
        this.listener = progressListener;
    }

    private void track(int i2) {
        long j = this.completed + i2;
        this.completed = j;
        IOUtil.ProgressListener progressListener = this.listener;
        if (progressListener != null) {
            progressListener.onProgress(j);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.underlying.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        this.underlying.flush();
    }

    public void setListener(IOUtil.ProgressListener progressListener) {
        this.listener = progressListener;
    }

    @Override // java.io.OutputStream
    public void write(int i2) {
        this.underlying.write(i2);
        track(1);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.underlying.write(bArr);
        track(bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) {
        this.underlying.write(bArr, i2, i3);
        track(i3);
    }
}
