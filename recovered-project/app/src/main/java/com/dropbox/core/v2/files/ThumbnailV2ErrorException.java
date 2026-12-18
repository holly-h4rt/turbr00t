package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ThumbnailV2ErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ThumbnailV2Error errorValue;

    public ThumbnailV2ErrorException(String str, String str2, LocalizedText localizedText, ThumbnailV2Error thumbnailV2Error) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, thumbnailV2Error));
        if (thumbnailV2Error != null) {
            this.errorValue = thumbnailV2Error;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
