package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetFileMetadataErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GetFileMetadataError errorValue;

    public GetFileMetadataErrorException(String str, String str2, LocalizedText localizedText, GetFileMetadataError getFileMetadataError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, getFileMetadataError));
        if (getFileMetadataError != null) {
            this.errorValue = getFileMetadataError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
