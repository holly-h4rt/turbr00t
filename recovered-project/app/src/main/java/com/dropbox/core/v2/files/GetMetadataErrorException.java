package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetMetadataErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GetMetadataError errorValue;

    public GetMetadataErrorException(String str, String str2, LocalizedText localizedText, GetMetadataError getMetadataError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, getMetadataError));
        if (getMetadataError != null) {
            this.errorValue = getMetadataError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
