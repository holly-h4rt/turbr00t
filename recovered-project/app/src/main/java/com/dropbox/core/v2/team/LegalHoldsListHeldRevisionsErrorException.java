package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldsListHeldRevisionsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final LegalHoldsListHeldRevisionsError errorValue;

    public LegalHoldsListHeldRevisionsErrorException(String str, String str2, LocalizedText localizedText, LegalHoldsListHeldRevisionsError legalHoldsListHeldRevisionsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, legalHoldsListHeldRevisionsError));
        if (legalHoldsListHeldRevisionsError != null) {
            this.errorValue = legalHoldsListHeldRevisionsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
