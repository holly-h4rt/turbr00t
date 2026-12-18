package com.dropbox.core.oauth;

import com.dropbox.core.DbxAuthFinish;
import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import i.cu1;
import i.f61;
import i.jk;
import i.mw;
import i.o61;
import i.z51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxRefreshResult {
    public static final JsonReader<DbxRefreshResult> Reader = new JsonReader<DbxRefreshResult>() { // from class: com.dropbox.core.oauth.DbxRefreshResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public DbxRefreshResult read(f61 f61Var) {
            String str;
            z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
            String str2 = null;
            String str3 = null;
            Long l = null;
            String str4 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                JsonReader.nextToken(f61Var);
                try {
                    if (mo4081.equals("token_type")) {
                        str2 = DbxAuthFinish.BearerTokenTypeReader.readField(f61Var, mo4081, str2);
                    } else if (mo4081.equals("access_token")) {
                        str3 = DbxAuthFinish.AccessTokenReader.readField(f61Var, mo4081, str3);
                    } else if (mo4081.equals("expires_in")) {
                        l = JsonReader.UInt64Reader.readField(f61Var, mo4081, l);
                    } else if (mo4081.equals("scope")) {
                        str4 = JsonReader.StringReader.readField(f61Var, mo4081, str4);
                    } else {
                        JsonReader.skipValue(f61Var);
                    }
                } catch (JsonReadException e) {
                    throw e.addFieldContext(mo4081);
                }
            }
            JsonReader.expectObjectEnd(f61Var);
            if (str2 == null) {
                str = "missing field \"token_type\"";
            } else if (str3 == null) {
                str = "missing field \"access_token\"";
            } else {
                if (l != null) {
                    return new DbxRefreshResult(str3, l.longValue(), str4);
                }
                str = "missing field \"expires_in\"";
            }
            mw.m7329(str, expectObjectStart);
            return null;
        }
    };
    private final String accessToken;
    private final long expiresIn;
    private long issueTime;
    private String scope;

    public DbxRefreshResult(String str, long j) {
        this(str, j, null);
    }

    public DbxRefreshResult(String str, long j, String str2) {
        if (str == null) {
            jk.m6316("access token can't be null.");
            throw null;
        }
        this.accessToken = str;
        this.expiresIn = j;
        this.issueTime = System.currentTimeMillis();
        this.scope = str2;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public Long getExpiresAt() {
        return Long.valueOf((this.expiresIn * 1000) + this.issueTime);
    }

    public String getScope() {
        return this.scope;
    }

    public void setIssueTime(long j) {
        this.issueTime = j;
    }
}
