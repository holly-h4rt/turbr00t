package com.dropbox.core;

import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.json.JsonWriter;
import i.cu1;
import i.f61;
import i.jk;
import i.mw;
import i.o61;
import i.w51;
import i.z51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class DbxAuthInfo {
    public static final JsonReader<DbxAuthInfo> Reader = new JsonReader<DbxAuthInfo>() { // from class: com.dropbox.core.DbxAuthInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public final DbxAuthInfo read(f61 f61Var) {
            z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
            String str = null;
            DbxHost dbxHost = null;
            Long l = null;
            String str2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                try {
                    if (mo4081.equals("host")) {
                        dbxHost = DbxHost.Reader.readField(f61Var, mo4081, dbxHost);
                    } else if (mo4081.equals("expires_at")) {
                        l = JsonReader.Int64Reader.readField(f61Var, mo4081, l);
                    } else if (mo4081.equals("refresh_token")) {
                        str2 = JsonReader.StringReader.readField(f61Var, mo4081, str2);
                    } else if (mo4081.equals("access_token")) {
                        str = JsonReader.StringReader.readField(f61Var, mo4081, str);
                    } else {
                        JsonReader.skipValue(f61Var);
                    }
                } catch (JsonReadException e) {
                    throw e.addFieldContext(mo4081);
                }
            }
            JsonReader.expectObjectEnd(f61Var);
            if (str == null) {
                mw.m7329("missing field \"access_token\"", expectObjectStart);
                return null;
            }
            if (dbxHost == null) {
                dbxHost = DbxHost.DEFAULT;
            }
            return new DbxAuthInfo(str, l, str2, dbxHost);
        }
    };
    public static final JsonWriter<DbxAuthInfo> Writer = new JsonWriter<DbxAuthInfo>() { // from class: com.dropbox.core.DbxAuthInfo.2
        @Override // com.dropbox.core.json.JsonWriter
        public void write(DbxAuthInfo dbxAuthInfo, w51 w51Var) {
            w51Var.mo5816();
            w51Var.m9772("access_token", dbxAuthInfo.accessToken);
            if (dbxAuthInfo.expiresAt != null) {
                long longValue = dbxAuthInfo.expiresAt.longValue();
                w51Var.mo5803("expires_at");
                w51Var.mo5806(longValue);
            }
            if (dbxAuthInfo.refreshToken != null) {
                w51Var.m9772("refresh_token", dbxAuthInfo.refreshToken);
            }
            if (!dbxAuthInfo.host.equals(DbxHost.DEFAULT)) {
                w51Var.mo5803("host");
                DbxHost.Writer.write(dbxAuthInfo.host, w51Var);
            }
            w51Var.mo5798();
        }
    };
    private final String accessToken;
    private final Long expiresAt;
    private final DbxHost host;
    private final String refreshToken;

    public DbxAuthInfo(String str, DbxHost dbxHost) {
        this(str, null, null, dbxHost);
    }

    public DbxAuthInfo(String str, Long l, String str2, DbxHost dbxHost) {
        if (str == null) {
            jk.m6316("'accessToken' can't be null");
            throw null;
        }
        if (dbxHost == null) {
            jk.m6316("'host' can't be null");
            throw null;
        }
        this.accessToken = str;
        this.expiresAt = l;
        this.refreshToken = str2;
        this.host = dbxHost;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public Long getExpiresAt() {
        return this.expiresAt;
    }

    public DbxHost getHost() {
        return this.host;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }
}
