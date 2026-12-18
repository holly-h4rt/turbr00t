package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldsPolicyUpdateErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final LegalHoldsPolicyUpdateError errorValue;

    public LegalHoldsPolicyUpdateErrorException(String str, String str2, LocalizedText localizedText, LegalHoldsPolicyUpdateError legalHoldsPolicyUpdateError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, legalHoldsPolicyUpdateError));
        if (legalHoldsPolicyUpdateError != null) {
            this.errorValue = legalHoldsPolicyUpdateError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
