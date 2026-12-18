package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetSharedLinksErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GetSharedLinksError errorValue;

    public GetSharedLinksErrorException(String str, String str2, LocalizedText localizedText, GetSharedLinksError getSharedLinksError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, getSharedLinksError));
        if (getSharedLinksError != null) {
            this.errorValue = getSharedLinksError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
