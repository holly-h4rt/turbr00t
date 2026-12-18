package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DownloadErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final DownloadError errorValue;

    public DownloadErrorException(String str, String str2, LocalizedText localizedText, DownloadError downloadError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, downloadError));
        if (downloadError != null) {
            this.errorValue = downloadError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
