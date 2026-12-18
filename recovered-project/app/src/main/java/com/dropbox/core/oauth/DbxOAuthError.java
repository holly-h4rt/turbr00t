package com.dropbox.core.oauth;

import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.google.firebase.messaging.Constants;
import i.cu1;
import i.f61;
import i.mw;
import i.o61;
import i.z51;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxOAuthError {
    public static final String UNKNOWN = "unknown";
    private final String error;
    private final String errorDescription;
    public static final String INVALID_REQUEST = "invalid_request";
    public static final String INVALID_GRANT = "invalid_grant";
    public static final String UNSUPPORTED_GRANT_TYPE = "unsupported_grant_type";
    public static final Set<String> ERRORS = new HashSet(Arrays.asList(INVALID_REQUEST, INVALID_GRANT, UNSUPPORTED_GRANT_TYPE));
    public static final JsonReader<DbxOAuthError> Reader = new JsonReader<DbxOAuthError>() { // from class: com.dropbox.core.oauth.DbxOAuthError.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public final DbxOAuthError read(f61 f61Var) {
            z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
            String str = null;
            String str2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                try {
                    if (mo4081.equals(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                        str = JsonReader.StringReader.readField(f61Var, mo4081, str);
                    } else if (mo4081.equals("error_description")) {
                        str2 = JsonReader.StringReader.readField(f61Var, mo4081, str2);
                    } else {
                        JsonReader.skipValue(f61Var);
                    }
                } catch (JsonReadException e) {
                    throw e.addFieldContext(mo4081);
                }
            }
            JsonReader.expectObjectEnd(f61Var);
            if (str != null) {
                return new DbxOAuthError(str, str2);
            }
            mw.m7329("missing field \"error\"", expectObjectStart);
            return null;
        }
    };

    public DbxOAuthError(String str, String str2) {
        this.error = ERRORS.contains(str) ? str : UNKNOWN;
        this.errorDescription = str2;
    }

    public String getError() {
        return this.error;
    }

    public String getErrorDescription() {
        return this.errorDescription;
    }
}
