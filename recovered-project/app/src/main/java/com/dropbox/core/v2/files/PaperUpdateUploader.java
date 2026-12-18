package com.dropbox.core.v2.files;

import com.dropbox.core.DbxUploader;
import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.v2.files.PaperUpdateError;
import com.dropbox.core.v2.files.PaperUpdateResult;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperUpdateUploader extends DbxUploader<PaperUpdateResult, PaperUpdateError, PaperUpdateErrorException> {
    public PaperUpdateUploader(HttpRequestor.Uploader uploader, String str) {
        super(uploader, PaperUpdateResult.Serializer.INSTANCE, PaperUpdateError.Serializer.INSTANCE, str);
    }

    @Override // com.dropbox.core.DbxUploader
    public PaperUpdateErrorException newException(DbxWrappedException dbxWrappedException) {
        return new PaperUpdateErrorException("2/files/paper/update", dbxWrappedException.getRequestId(), dbxWrappedException.getUserMessage(), (PaperUpdateError) dbxWrappedException.getErrorValue());
    }
}
