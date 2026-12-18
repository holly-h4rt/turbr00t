package com.dropbox.core.v2;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.DbxUploader;
import com.dropbox.core.util.IOUtil;
import java.io.InputStream;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class DbxUploadStyleBuilder<R, E, X extends DbxApiException> {
    public abstract DbxUploader<R, E, X> start();

    public R uploadAndFinish(InputStream inputStream) {
        return start().uploadAndFinish(inputStream);
    }

    public R uploadAndFinish(InputStream inputStream, long j) {
        return start().uploadAndFinish(inputStream, j);
    }

    public R uploadAndFinish(InputStream inputStream, long j, IOUtil.ProgressListener progressListener) {
        return start().uploadAndFinish(inputStream, j, progressListener);
    }

    public R uploadAndFinish(InputStream inputStream, IOUtil.ProgressListener progressListener) {
        return start().uploadAndFinish(inputStream, progressListener);
    }
}
