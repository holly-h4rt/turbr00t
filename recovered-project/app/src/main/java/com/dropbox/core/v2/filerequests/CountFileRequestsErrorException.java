package com.dropbox.core.v2.filerequests;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CountFileRequestsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final CountFileRequestsError errorValue;

    public CountFileRequestsErrorException(String str, String str2, LocalizedText localizedText, CountFileRequestsError countFileRequestsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, countFileRequestsError));
        if (countFileRequestsError != null) {
            this.errorValue = countFileRequestsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
