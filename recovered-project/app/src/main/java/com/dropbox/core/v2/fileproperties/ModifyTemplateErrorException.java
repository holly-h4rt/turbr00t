package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ModifyTemplateErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ModifyTemplateError errorValue;

    public ModifyTemplateErrorException(String str, String str2, LocalizedText localizedText, ModifyTemplateError modifyTemplateError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, modifyTemplateError));
        if (modifyTemplateError != null) {
            this.errorValue = modifyTemplateError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
