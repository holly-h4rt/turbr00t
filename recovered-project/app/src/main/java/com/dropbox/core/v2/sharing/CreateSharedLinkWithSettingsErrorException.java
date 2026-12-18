package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CreateSharedLinkWithSettingsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final CreateSharedLinkWithSettingsError errorValue;

    public CreateSharedLinkWithSettingsErrorException(String str, String str2, LocalizedText localizedText, CreateSharedLinkWithSettingsError createSharedLinkWithSettingsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, createSharedLinkWithSettingsError));
        if (createSharedLinkWithSettingsError != null) {
            this.errorValue = createSharedLinkWithSettingsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
