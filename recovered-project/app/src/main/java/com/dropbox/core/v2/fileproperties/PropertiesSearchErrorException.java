package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PropertiesSearchErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final PropertiesSearchError errorValue;

    public PropertiesSearchErrorException(String str, String str2, LocalizedText localizedText, PropertiesSearchError propertiesSearchError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, propertiesSearchError));
        if (propertiesSearchError != null) {
            this.errorValue = propertiesSearchError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
