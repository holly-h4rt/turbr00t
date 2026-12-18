package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ThumbnailErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ThumbnailError errorValue;

    public ThumbnailErrorException(String str, String str2, LocalizedText localizedText, ThumbnailError thumbnailError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, thumbnailError));
        if (thumbnailError != null) {
            this.errorValue = thumbnailError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
