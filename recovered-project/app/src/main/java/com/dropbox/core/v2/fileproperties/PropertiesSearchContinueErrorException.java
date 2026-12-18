package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PropertiesSearchContinueErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final PropertiesSearchContinueError errorValue;

    public PropertiesSearchContinueErrorException(String str, String str2, LocalizedText localizedText, PropertiesSearchContinueError propertiesSearchContinueError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, propertiesSearchContinueError));
        if (propertiesSearchContinueError != null) {
            this.errorValue = propertiesSearchContinueError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
