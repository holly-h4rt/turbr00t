package com.dropbox.core;

import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.json.JsonWriter;
import i.cu1;
import i.f30;
import i.f61;
import i.mw;
import i.o61;
import i.w51;
import i.z51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class DbxHost {
    public static final DbxHost DEFAULT = new DbxHost("api.dropboxapi.com", "content.dropboxapi.com", "www.dropbox.com", "notify.dropboxapi.com");
    public static final JsonReader<DbxHost> Reader = new JsonReader<DbxHost>() { // from class: com.dropbox.core.DbxHost.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public DbxHost read(f61 f61Var) {
            String str;
            o61 o61Var = ((cu1) f61Var).f3865;
            if (o61Var == o61.f10576) {
                String mo5314 = f61Var.mo5314();
                JsonReader.nextToken(f61Var);
                return DbxHost.fromBaseHost(mo5314);
            }
            if (o61Var != o61.f10581) {
                throw new JsonReadException("expecting a string or an object", f61Var.mo5317());
            }
            z51 mo5317 = f61Var.mo5317();
            JsonReader.nextToken(f61Var);
            String str2 = null;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                try {
                    if (mo4081.equals("api")) {
                        str2 = JsonReader.StringReader.readField(f61Var, mo4081, str2);
                    } else if (mo4081.equals("content")) {
                        str3 = JsonReader.StringReader.readField(f61Var, mo4081, str3);
                    } else if (mo4081.equals("web")) {
                        str4 = JsonReader.StringReader.readField(f61Var, mo4081, str4);
                    } else {
                        if (!mo4081.equals("notify")) {
                            throw new JsonReadException("unknown field", f61Var.mo5311());
                        }
                        str5 = JsonReader.StringReader.readField(f61Var, mo4081, str5);
                    }
                } catch (JsonReadException e) {
                    throw e.addFieldContext(mo4081);
                }
            }
            JsonReader.expectObjectEnd(f61Var);
            if (str2 == null) {
                str = "missing field \"api\"";
            } else if (str3 == null) {
                str = "missing field \"content\"";
            } else if (str4 == null) {
                str = "missing field \"web\"";
            } else {
                if (str5 != null) {
                    return new DbxHost(str2, str3, str4, str5);
                }
                str = "missing field \"notify\"";
            }
            mw.m7329(str, mo5317);
            return null;
        }
    };
    public static final JsonWriter<DbxHost> Writer = new JsonWriter<DbxHost>() { // from class: com.dropbox.core.DbxHost.2
        @Override // com.dropbox.core.json.JsonWriter
        public void write(DbxHost dbxHost, w51 w51Var) {
            String inferBaseHost = dbxHost.inferBaseHost();
            if (inferBaseHost != null) {
                w51Var.mo5811(inferBaseHost);
                return;
            }
            w51Var.mo5816();
            w51Var.m9772("api", dbxHost.api);
            w51Var.m9772("content", dbxHost.content);
            w51Var.m9772("web", dbxHost.web);
            w51Var.m9772("notify", dbxHost.notify);
            w51Var.mo5798();
        }
    };
    private final String api;
    private final String content;
    private final String notify;
    private final String web;

    public DbxHost(String str, String str2, String str3, String str4) {
        this.api = str;
        this.content = str2;
        this.web = str3;
        this.notify = str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DbxHost fromBaseHost(String str) {
        return new DbxHost(f30.m5292("api-", str), f30.m5292("api-content-", str), f30.m5292("meta-", str), f30.m5292("api-notify-", str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String inferBaseHost() {
        if (this.web.startsWith("meta-") && this.api.startsWith("api-") && this.content.startsWith("api-content-") && this.notify.startsWith("api-notify-")) {
            String substring = this.web.substring(5);
            String substring2 = this.api.substring(4);
            String substring3 = this.content.substring(12);
            String substring4 = this.notify.substring(11);
            if (substring.equals(substring2) && substring.equals(substring3) && substring.equals(substring4)) {
                return substring;
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof DbxHost) {
            DbxHost dbxHost = (DbxHost) obj;
            if (dbxHost.api.equals(this.api) && dbxHost.content.equals(this.content) && dbxHost.web.equals(this.web) && dbxHost.notify.equals(this.notify)) {
                return true;
            }
        }
        return false;
    }

    public String getApi() {
        return this.api;
    }

    public String getContent() {
        return this.content;
    }

    public String getNotify() {
        return this.notify;
    }

    public String getWeb() {
        return this.web;
    }

    public int hashCode() {
        return Arrays.hashCode(new String[]{this.api, this.content, this.web, this.notify});
    }
}
