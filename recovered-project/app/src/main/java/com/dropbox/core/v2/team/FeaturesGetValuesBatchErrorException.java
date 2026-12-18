package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FeaturesGetValuesBatchErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final FeaturesGetValuesBatchError errorValue;

    public FeaturesGetValuesBatchErrorException(String str, String str2, LocalizedText localizedText, FeaturesGetValuesBatchError featuresGetValuesBatchError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, featuresGetValuesBatchError));
        if (featuresGetValuesBatchError != null) {
            this.errorValue = featuresGetValuesBatchError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
