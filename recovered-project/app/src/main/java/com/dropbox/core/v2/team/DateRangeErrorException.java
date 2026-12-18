package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DateRangeErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final DateRangeError errorValue;

    public DateRangeErrorException(String str, String str2, LocalizedText localizedText, DateRangeError dateRangeError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, dateRangeError));
        if (dateRangeError != null) {
            this.errorValue = dateRangeError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
