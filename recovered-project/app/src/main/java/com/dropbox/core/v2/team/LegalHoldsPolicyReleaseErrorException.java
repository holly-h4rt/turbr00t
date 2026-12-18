package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldsPolicyReleaseErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final LegalHoldsPolicyReleaseError errorValue;

    public LegalHoldsPolicyReleaseErrorException(String str, String str2, LocalizedText localizedText, LegalHoldsPolicyReleaseError legalHoldsPolicyReleaseError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, legalHoldsPolicyReleaseError));
        if (legalHoldsPolicyReleaseError != null) {
            this.errorValue = legalHoldsPolicyReleaseError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
