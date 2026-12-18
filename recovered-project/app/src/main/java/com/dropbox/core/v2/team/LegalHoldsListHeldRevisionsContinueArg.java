package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldsListHeldRevisionsContinueArg {
    protected final String cursor;
    protected final String id;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LegalHoldsListHeldRevisionsContinueArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LegalHoldsListHeldRevisionsContinueArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LegalHoldsListHeldRevisionsContinueArg legalHoldsListHeldRevisionsContinueArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("cursor".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    legalHoldsListHeldRevisionsContinueArg = new LegalHoldsListHeldRevisionsContinueArg(str2, str3);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(legalHoldsListHeldRevisionsContinueArg, legalHoldsListHeldRevisionsContinueArg.toStringMultiline());
                    return legalHoldsListHeldRevisionsContinueArg;
                }
                m5288 = "Required field \"id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return legalHoldsListHeldRevisionsContinueArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LegalHoldsListHeldRevisionsContinueArg legalHoldsListHeldRevisionsContinueArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("id");
            StoneSerializers.string().serialize((StoneSerializer<String>) legalHoldsListHeldRevisionsContinueArg.id, w51Var);
            if (legalHoldsListHeldRevisionsContinueArg.cursor != null) {
                zw1.m10447("cursor", w51Var).serialize((StoneSerializer) legalHoldsListHeldRevisionsContinueArg.cursor, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LegalHoldsListHeldRevisionsContinueArg(String str) {
        this(str, null);
    }

    public LegalHoldsListHeldRevisionsContinueArg(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'id' is null");
            throw null;
        }
        if (!Pattern.matches("^pid_dbhid:.+", str)) {
            jk.m6316("String 'id' does not match pattern");
            throw null;
        }
        this.id = str;
        if (str2 == null || str2.length() >= 1) {
            this.cursor = str2;
        } else {
            jk.m6316("String 'cursor' is shorter than 1");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        LegalHoldsListHeldRevisionsContinueArg legalHoldsListHeldRevisionsContinueArg;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.id) == (str2 = (legalHoldsListHeldRevisionsContinueArg = (LegalHoldsListHeldRevisionsContinueArg) obj).id) || str.equals(str2))) {
            String str3 = this.cursor;
            String str4 = legalHoldsListHeldRevisionsContinueArg.cursor;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public String getCursor() {
        return this.cursor;
    }

    public String getId() {
        return this.id;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.cursor});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
