package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final SearchError errorValue;

    public SearchErrorException(String str, String str2, LocalizedText localizedText, SearchError searchError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, searchError));
        if (searchError != null) {
            this.errorValue = searchError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
