package com.dropbox.core;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.util.IOUtil;
import i.h61;
import i.jk;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class DbxUploader<R, E, X extends DbxApiException> implements Closeable {
    private final StoneSerializer<E> errorSerializer;
    private final HttpRequestor.Uploader httpUploader;
    private final StoneSerializer<R> responseSerializer;
    private final String userId;
    private boolean closed = false;
    private boolean finished = false;

    public DbxUploader(HttpRequestor.Uploader uploader, StoneSerializer<R> stoneSerializer, StoneSerializer<E> stoneSerializer2, String str) {
        this.httpUploader = uploader;
        this.responseSerializer = stoneSerializer;
        this.errorSerializer = stoneSerializer2;
        this.userId = str;
    }

    private void assertOpenAndUnfinished() {
        String str;
        if (this.closed) {
            str = "This uploader is already closed.";
        } else if (!this.finished) {
            return;
        } else {
            str = "This uploader is already finished and cannot be used to upload more data.";
        }
        jk.m6318(str);
    }

    public void abort() {
        this.httpUploader.abort();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.httpUploader.close();
        this.closed = true;
    }

    public R finish() {
        assertOpenAndUnfinished();
        HttpRequestor.Response response = null;
        try {
            try {
                HttpRequestor.Response finish = this.httpUploader.finish();
                try {
                    if (finish.getStatusCode() != 200) {
                        if (finish.getStatusCode() == 409) {
                            throw newException(DbxWrappedException.fromResponse(this.errorSerializer, finish, this.userId));
                        }
                        throw DbxRequestUtil.unexpectedStatus(finish);
                    }
                    R deserialize = this.responseSerializer.deserialize(finish.getBody());
                    IOUtil.closeQuietly(finish.getBody());
                    this.finished = true;
                    return deserialize;
                } catch (h61 e) {
                    throw new BadResponseException(DbxRequestUtil.getRequestId(finish), "Bad JSON in response: " + e, e);
                }
            } catch (IOException e2) {
                throw new NetworkIOException(e2);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                IOUtil.closeQuietly(response.getBody());
            }
            this.finished = true;
            throw th;
        }
    }

    public OutputStream getOutputStream() {
        assertOpenAndUnfinished();
        return this.httpUploader.getBody();
    }

    public OutputStream getOutputStream(IOUtil.ProgressListener progressListener) {
        this.httpUploader.setProgressListener(progressListener);
        return getOutputStream();
    }

    public abstract X newException(DbxWrappedException dbxWrappedException);

    public R uploadAndFinish(InputStream inputStream) {
        return uploadAndFinish(inputStream, (IOUtil.ProgressListener) null);
    }

    public R uploadAndFinish(InputStream inputStream, long j) {
        return uploadAndFinish(IOUtil.limit(inputStream, j));
    }

    public R uploadAndFinish(InputStream inputStream, long j, IOUtil.ProgressListener progressListener) {
        return uploadAndFinish(IOUtil.limit(inputStream, j), progressListener);
    }

    public R uploadAndFinish(InputStream inputStream, IOUtil.ProgressListener progressListener) {
        try {
            try {
                this.httpUploader.setProgressListener(progressListener);
                this.httpUploader.upload(inputStream);
                return finish();
            } catch (IOUtil.ReadException e) {
                throw e.getCause();
            } catch (IOException e2) {
                throw new NetworkIOException(e2);
            }
        } finally {
            close();
        }
    }
}
