package com.dropbox.core.v2.auth;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TokenFromOAuth1ErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TokenFromOAuth1Error errorValue;

    public TokenFromOAuth1ErrorException(String str, String str2, LocalizedText localizedText, TokenFromOAuth1Error tokenFromOAuth1Error) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, tokenFromOAuth1Error));
        if (tokenFromOAuth1Error != null) {
            this.errorValue = tokenFromOAuth1Error;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
