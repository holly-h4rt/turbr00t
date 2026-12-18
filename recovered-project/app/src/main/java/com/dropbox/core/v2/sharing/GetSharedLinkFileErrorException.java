package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetSharedLinkFileErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GetSharedLinkFileError errorValue;

    public GetSharedLinkFileErrorException(String str, String str2, LocalizedText localizedText, GetSharedLinkFileError getSharedLinkFileError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, getSharedLinkFileError));
        if (getSharedLinkFileError != null) {
            this.errorValue = getSharedLinkFileError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
