package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldsPolicyCreateErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final LegalHoldsPolicyCreateError errorValue;

    public LegalHoldsPolicyCreateErrorException(String str, String str2, LocalizedText localizedText, LegalHoldsPolicyCreateError legalHoldsPolicyCreateError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, legalHoldsPolicyCreateError));
        if (legalHoldsPolicyCreateError != null) {
            this.errorValue = legalHoldsPolicyCreateError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
