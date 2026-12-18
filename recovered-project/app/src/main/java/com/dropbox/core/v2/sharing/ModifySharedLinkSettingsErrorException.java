package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ModifySharedLinkSettingsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ModifySharedLinkSettingsError errorValue;

    public ModifySharedLinkSettingsErrorException(String str, String str2, LocalizedText localizedText, ModifySharedLinkSettingsError modifySharedLinkSettingsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, modifySharedLinkSettingsError));
        if (modifySharedLinkSettingsError != null) {
            this.errorValue = modifySharedLinkSettingsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
