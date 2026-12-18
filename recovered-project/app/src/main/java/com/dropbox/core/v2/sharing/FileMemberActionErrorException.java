package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FileMemberActionErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final FileMemberActionError errorValue;

    public FileMemberActionErrorException(String str, String str2, LocalizedText localizedText, FileMemberActionError fileMemberActionError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, fileMemberActionError));
        if (fileMemberActionError != null) {
            this.errorValue = fileMemberActionError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
