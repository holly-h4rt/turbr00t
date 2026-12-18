package com.dropbox.core.v2.paper;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperFolderCreateErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final PaperFolderCreateError errorValue;

    public PaperFolderCreateErrorException(String str, String str2, LocalizedText localizedText, PaperFolderCreateError paperFolderCreateError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, paperFolderCreateError));
        if (paperFolderCreateError != null) {
            this.errorValue = paperFolderCreateError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
