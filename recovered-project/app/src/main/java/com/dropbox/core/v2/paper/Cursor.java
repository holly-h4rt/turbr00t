package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class Cursor {
    protected final Date expiration;
    protected final String value;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<Cursor> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public Cursor deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            Cursor cursor = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                Date date = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("value".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("expiration".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    cursor = new Cursor(str2, date);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(cursor, cursor.toStringMultiline());
                    return cursor;
                }
                m5288 = "Required field \"value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return cursor;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(Cursor cursor, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("value");
            StoneSerializers.string().serialize((StoneSerializer<String>) cursor.value, w51Var);
            if (cursor.expiration != null) {
                vs1.m9740("expiration", w51Var).serialize((StoneSerializer) cursor.expiration, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public Cursor(String str) {
        this(str, null);
    }

    public Cursor(String str, Date date) {
        if (str == null) {
            jk.m6316("Required value for 'value' is null");
            throw null;
        }
        this.value = str;
        this.expiration = LangUtil.truncateMillis(date);
    }

    public boolean equals(Object obj) {
        Cursor cursor;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.value) == (str2 = (cursor = (Cursor) obj).value) || str.equals(str2))) {
            Date date = this.expiration;
            Date date2 = cursor.expiration;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    public Date getExpiration() {
        return this.expiration;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.value, this.expiration});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
