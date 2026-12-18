package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldsListPoliciesErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final LegalHoldsListPoliciesError errorValue;

    public LegalHoldsListPoliciesErrorException(String str, String str2, LocalizedText localizedText, LegalHoldsListPoliciesError legalHoldsListPoliciesError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, legalHoldsListPoliciesError));
        if (legalHoldsListPoliciesError != null) {
            this.errorValue = legalHoldsListPoliciesError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
