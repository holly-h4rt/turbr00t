package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldsGetPolicyErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final LegalHoldsGetPolicyError errorValue;

    public LegalHoldsGetPolicyErrorException(String str, String str2, LocalizedText localizedText, LegalHoldsGetPolicyError legalHoldsGetPolicyError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, legalHoldsGetPolicyError));
        if (legalHoldsGetPolicyError != null) {
            this.errorValue = legalHoldsGetPolicyError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
