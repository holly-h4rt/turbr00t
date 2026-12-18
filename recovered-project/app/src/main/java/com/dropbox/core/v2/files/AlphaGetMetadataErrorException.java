package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AlphaGetMetadataErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final AlphaGetMetadataError errorValue;

    public AlphaGetMetadataErrorException(String str, String str2, LocalizedText localizedText, AlphaGetMetadataError alphaGetMetadataError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, alphaGetMetadataError));
        if (alphaGetMetadataError != null) {
            this.errorValue = alphaGetMetadataError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
