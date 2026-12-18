package com.dropbox.core.v2.users;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GetAccountErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GetAccountError errorValue;

    public GetAccountErrorException(String str, String str2, LocalizedText localizedText, GetAccountError getAccountError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, getAccountError));
        if (getAccountError != null) {
            this.errorValue = getAccountError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
