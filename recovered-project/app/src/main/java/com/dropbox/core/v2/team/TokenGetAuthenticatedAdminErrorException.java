package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TokenGetAuthenticatedAdminErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TokenGetAuthenticatedAdminError errorValue;

    public TokenGetAuthenticatedAdminErrorException(String str, String str2, LocalizedText localizedText, TokenGetAuthenticatedAdminError tokenGetAuthenticatedAdminError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, tokenGetAuthenticatedAdminError));
        if (tokenGetAuthenticatedAdminError != null) {
            this.errorValue = tokenGetAuthenticatedAdminError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
