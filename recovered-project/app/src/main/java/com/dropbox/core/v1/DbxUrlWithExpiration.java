package com.dropbox.core.v1;

import com.dropbox.core.json.JsonDateReader;
import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import i.cu1;
import i.f61;
import i.mw;
import i.o61;
import i.z51;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class DbxUrlWithExpiration {
    public static final JsonReader<DbxUrlWithExpiration> Reader = new JsonReader<DbxUrlWithExpiration>() { // from class: com.dropbox.core.v1.DbxUrlWithExpiration.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public DbxUrlWithExpiration read(f61 f61Var) {
            String str;
            z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
            String str2 = null;
            Date date = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                try {
                    if (mo4081.equals("url")) {
                        str2 = JsonReader.StringReader.readField(f61Var, mo4081, str2);
                    } else if (mo4081.equals("expires")) {
                        date = JsonDateReader.Dropbox.readField(f61Var, mo4081, date);
                    } else {
                        JsonReader.skipValue(f61Var);
                    }
                } catch (JsonReadException e) {
                    throw e.addFieldContext(mo4081);
                }
            }
            JsonReader.expectObjectEnd(f61Var);
            if (str2 == null) {
                str = "missing field \"url\"";
            } else {
                if (date != null) {
                    return new DbxUrlWithExpiration(str2, date);
                }
                str = "missing field \"expires\"";
            }
            mw.m7329(str, expectObjectStart);
            return null;
        }
    };
    public final Date expires;
    public final String url;

    public DbxUrlWithExpiration(String str, Date date) {
        this.url = str;
        this.expires = date;
    }
}
