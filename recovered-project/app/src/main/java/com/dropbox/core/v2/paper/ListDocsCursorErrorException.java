package com.dropbox.core.v2.paper;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListDocsCursorErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListDocsCursorError errorValue;

    public ListDocsCursorErrorException(String str, String str2, LocalizedText localizedText, ListDocsCursorError listDocsCursorError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listDocsCursorError));
        if (listDocsCursorError != null) {
            this.errorValue = listDocsCursorError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
