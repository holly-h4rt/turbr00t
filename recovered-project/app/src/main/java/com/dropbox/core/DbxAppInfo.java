package com.dropbox.core;

import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.util.DumpWriter;
import com.dropbox.core.util.Dumpable;
import com.dropbox.core.util.StringUtil;
import i.cu1;
import i.d61;
import i.f61;
import i.jk;
import i.mw;
import i.o61;
import i.z51;
import i.zw1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxAppInfo extends Dumpable {
    private final DbxHost host;
    private final String key;
    private final String secret;
    public static final JsonReader<DbxAppInfo> Reader = new JsonReader<DbxAppInfo>() { // from class: com.dropbox.core.DbxAppInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public final DbxAppInfo read(f61 f61Var) {
            z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
            String str = null;
            DbxHost dbxHost = null;
            String str2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                try {
                    if (mo4081.equals("key")) {
                        str = DbxAppInfo.KeyReader.readField(f61Var, mo4081, str);
                    } else if (mo4081.equals("secret")) {
                        str2 = DbxAppInfo.SecretReader.readField(f61Var, mo4081, str2);
                    } else if (mo4081.equals("host")) {
                        dbxHost = DbxHost.Reader.readField(f61Var, mo4081, dbxHost);
                    } else {
                        JsonReader.skipValue(f61Var);
                    }
                } catch (JsonReadException e) {
                    throw e.addFieldContext(mo4081);
                }
            }
            JsonReader.expectObjectEnd(f61Var);
            if (str == null) {
                mw.m7329("missing field \"key\"", expectObjectStart);
                return null;
            }
            if (dbxHost == null) {
                dbxHost = DbxHost.DEFAULT;
            }
            return new DbxAppInfo(str, str2, dbxHost);
        }
    };
    public static final JsonReader<String> KeyReader = new JsonReader<String>() { // from class: com.dropbox.core.DbxAppInfo.2
        @Override // com.dropbox.core.json.JsonReader
        public String read(f61 f61Var) {
            try {
                String mo5314 = f61Var.mo5314();
                String keyFormatError = DbxAppInfo.getKeyFormatError(mo5314);
                if (keyFormatError != null) {
                    throw new JsonReadException("bad format for app key: ".concat(keyFormatError), f61Var.mo5317());
                }
                f61Var.mo5318();
                return mo5314;
            } catch (d61 e) {
                throw JsonReadException.fromJackson(e);
            }
        }
    };
    public static final JsonReader<String> SecretReader = new JsonReader<String>() { // from class: com.dropbox.core.DbxAppInfo.3
        @Override // com.dropbox.core.json.JsonReader
        public String read(f61 f61Var) {
            try {
                String mo5314 = f61Var.mo5314();
                String keyFormatError = DbxAppInfo.getKeyFormatError(mo5314);
                if (keyFormatError != null) {
                    throw new JsonReadException("bad format for app secret: ".concat(keyFormatError), f61Var.mo5317());
                }
                f61Var.mo5318();
                return mo5314;
            } catch (d61 e) {
                throw JsonReadException.fromJackson(e);
            }
        }
    };

    public DbxAppInfo(String str) {
        this(str, null);
    }

    public DbxAppInfo(String str, String str2) {
        checkKeyArg(str);
        checkSecretArg(str2);
        this.key = str;
        this.secret = str2;
        this.host = DbxHost.DEFAULT;
    }

    public DbxAppInfo(String str, String str2, DbxHost dbxHost) {
        checkKeyArg(str);
        checkSecretArg(str2);
        this.key = str;
        this.secret = str2;
        this.host = dbxHost;
    }

    public static void checkKeyArg(String str) {
        String tokenPartError = str == null ? "can't be null" : getTokenPartError(str);
        if (tokenPartError != null) {
            jk.m6316("Bad 'key': ".concat(tokenPartError));
        }
    }

    public static void checkSecretArg(String str) {
        String tokenPartError = getTokenPartError(str);
        if (tokenPartError != null) {
            jk.m6316("Bad 'secret': ".concat(tokenPartError));
        }
    }

    public static String getKeyFormatError(String str) {
        return getTokenPartError(str);
    }

    public static String getSecretFormatError(String str) {
        return getTokenPartError(str);
    }

    public static String getTokenPartError(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "can't be empty";
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt < '!' || charAt > '~') {
                StringBuilder m10439 = zw1.m10439(i2, "invalid character at index ", ": ");
                m10439.append(StringUtil.jq(String.valueOf(charAt)));
                return m10439.toString();
            }
        }
        return null;
    }

    @Override // com.dropbox.core.util.Dumpable
    public void dumpFields(DumpWriter dumpWriter) {
        dumpWriter.f("key").v(this.key);
        dumpWriter.f("secret").v(this.secret);
    }

    public DbxHost getHost() {
        return this.host;
    }

    public String getKey() {
        return this.key;
    }

    public String getSecret() {
        return this.secret;
    }

    public boolean hasSecret() {
        return this.secret != null;
    }
}
