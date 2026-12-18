package com.dropbox.core;

import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.util.StringUtil;
import i.cu1;
import i.d61;
import i.f61;
import i.jk;
import i.mw;
import i.o61;
import i.z51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class DbxAuthFinish {
    private final String accessToken;
    private final String accountId;
    private final Long expiresIn;
    private long issueTime;
    private final String refreshToken;
    private final String scope;
    private final String teamId;
    private final String urlState;
    private final String userId;
    public static final JsonReader<DbxAuthFinish> Reader = new JsonReader<DbxAuthFinish>() { // from class: com.dropbox.core.DbxAuthFinish.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public DbxAuthFinish read(f61 f61Var) {
            String str;
            z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
            String str2 = null;
            String str3 = null;
            Long l = null;
            String str4 = null;
            String str5 = null;
            String str6 = null;
            String str7 = null;
            String str8 = null;
            String str9 = null;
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
                    } else if (mo4081.equals("refresh_token")) {
                        str4 = JsonReader.StringReader.readField(f61Var, mo4081, str4);
                    } else if (mo4081.equals("uid")) {
                        str5 = JsonReader.StringReader.readField(f61Var, mo4081, str5);
                    } else if (mo4081.equals("account_id")) {
                        str7 = JsonReader.StringReader.readField(f61Var, mo4081, str7);
                    } else if (mo4081.equals("team_id")) {
                        str6 = JsonReader.StringReader.readField(f61Var, mo4081, str6);
                    } else if (mo4081.equals("state")) {
                        str8 = JsonReader.StringReader.readField(f61Var, mo4081, str8);
                    } else if (mo4081.equals("scope")) {
                        str9 = JsonReader.StringReader.readField(f61Var, mo4081, str9);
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
            } else if (str5 == null) {
                str = "missing field \"uid\"";
            } else if (str7 == null && str6 == null) {
                str = "missing field \"account_id\" and missing field \"team_id\"";
            } else {
                if (str4 == null || l != null) {
                    return new DbxAuthFinish(str3, l, str4, str5, str6, str7, str8, str9);
                }
                str = "missing field \"expires_in\"";
            }
            mw.m7329(str, expectObjectStart);
            return null;
        }
    };
    public static final JsonReader<String> BearerTokenTypeReader = new JsonReader<String>() { // from class: com.dropbox.core.DbxAuthFinish.2
        @Override // com.dropbox.core.json.JsonReader
        public String read(f61 f61Var) {
            try {
                String mo5314 = f61Var.mo5314();
                if (mo5314.equals("Bearer") || mo5314.equals("bearer")) {
                    f61Var.mo5318();
                    return mo5314;
                }
                throw new JsonReadException("expecting \"Bearer\": got " + StringUtil.jq(mo5314), f61Var.mo5317());
            } catch (d61 e) {
                throw JsonReadException.fromJackson(e);
            }
        }
    };
    public static final JsonReader<String> AccessTokenReader = new JsonReader<String>() { // from class: com.dropbox.core.DbxAuthFinish.3
        @Override // com.dropbox.core.json.JsonReader
        public String read(f61 f61Var) {
            try {
                String mo5314 = f61Var.mo5314();
                String tokenPartError = DbxAppInfo.getTokenPartError(mo5314);
                if (tokenPartError != null) {
                    throw new JsonReadException(tokenPartError, f61Var.mo5317());
                }
                f61Var.mo5318();
                return mo5314;
            } catch (d61 e) {
                throw JsonReadException.fromJackson(e);
            }
        }
    };

    public DbxAuthFinish(String str, Long l, String str2, String str3, String str4, String str5, String str6) {
        this(str, l, str2, str3, str4, str5, str6, null);
    }

    public DbxAuthFinish(String str, Long l, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.accessToken = str;
        this.expiresIn = l;
        this.refreshToken = str2;
        this.userId = str3;
        this.accountId = str5;
        this.teamId = str4;
        this.urlState = str6;
        this.issueTime = System.currentTimeMillis();
        this.scope = str7;
    }

    public DbxAuthFinish(String str, String str2, String str3, String str4, String str5) {
        this(str, null, null, str2, str4, str3, str5);
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public Long getExpiresAt() {
        Long l = this.expiresIn;
        if (l == null) {
            return null;
        }
        return Long.valueOf((l.longValue() * 1000) + this.issueTime);
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public String getScope() {
        return this.scope;
    }

    public String getTeamId() {
        return this.teamId;
    }

    public String getUrlState() {
        return this.urlState;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setIssueTime(long j) {
        this.issueTime = j;
    }

    public DbxAuthFinish withUrlState(String str) {
        if (this.urlState != null) {
            jk.m6318("Already have URL state.");
            return null;
        }
        DbxAuthFinish dbxAuthFinish = new DbxAuthFinish(this.accessToken, this.expiresIn, this.refreshToken, this.userId, this.teamId, this.accountId, str, this.scope);
        dbxAuthFinish.setIssueTime(this.issueTime);
        return dbxAuthFinish;
    }
}
