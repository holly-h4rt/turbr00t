package com.dropbox.core;

import com.dropbox.core.util.IOUtil;
import com.dropbox.core.util.ProgressOutputStream;
import i.jk;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxDownloader<R> implements Closeable {
    private final InputStream body;
    private boolean closed;
    private final String contentType;
    private final R result;

    public DbxDownloader(R r, InputStream inputStream) {
        this(r, inputStream, null);
    }

    public DbxDownloader(R r, InputStream inputStream, String str) {
        this.result = r;
        this.body = inputStream;
        this.contentType = str;
        this.closed = false;
    }

    private void assertOpen() {
        if (this.closed) {
            jk.m6318("This downloader is already closed.");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        IOUtil.closeQuietly(this.body);
        this.closed = true;
    }

    public R download(OutputStream outputStream) {
        try {
            try {
                try {
                    IOUtil.copyStreamToStream(getInputStream(), outputStream);
                    close();
                    return this.result;
                } catch (IOException e) {
                    throw new NetworkIOException(e);
                }
            } catch (IOUtil.WriteException e2) {
                throw e2.getCause();
            }
        } catch (Throwable th) {
            close();
            throw th;
        }
    }

    public R download(OutputStream outputStream, IOUtil.ProgressListener progressListener) {
        return download(new ProgressOutputStream(outputStream, progressListener));
    }

    public String getContentType() {
        return this.contentType;
    }

    public InputStream getInputStream() {
        assertOpen();
        return this.body;
    }

    public R getResult() {
        return this.result;
    }
}
