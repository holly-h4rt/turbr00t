package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetThumbnailBatchErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GetThumbnailBatchError errorValue;

    public GetThumbnailBatchErrorException(String str, String str2, LocalizedText localizedText, GetThumbnailBatchError getThumbnailBatchError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, getThumbnailBatchError));
        if (getThumbnailBatchError != null) {
            this.errorValue = getThumbnailBatchError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
