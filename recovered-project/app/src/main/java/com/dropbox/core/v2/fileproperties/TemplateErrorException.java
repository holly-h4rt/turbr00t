package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TemplateErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TemplateError errorValue;

    public TemplateErrorException(String str, String str2, LocalizedText localizedText, TemplateError templateError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, templateError));
        if (templateError != null) {
            this.errorValue = templateError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
