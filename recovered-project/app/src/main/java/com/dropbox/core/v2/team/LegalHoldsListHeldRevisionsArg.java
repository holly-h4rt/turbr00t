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
public class LegalHoldsListHeldRevisionsArg {
    protected final String id;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LegalHoldsListHeldRevisionsArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LegalHoldsListHeldRevisionsArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LegalHoldsListHeldRevisionsArg legalHoldsListHeldRevisionsArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("id", f61Var)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    legalHoldsListHeldRevisionsArg = new LegalHoldsListHeldRevisionsArg(str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(legalHoldsListHeldRevisionsArg, legalHoldsListHeldRevisionsArg.toStringMultiline());
                    return legalHoldsListHeldRevisionsArg;
                }
                m5288 = "Required field \"id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return legalHoldsListHeldRevisionsArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LegalHoldsListHeldRevisionsArg legalHoldsListHeldRevisionsArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("id");
            StoneSerializers.string().serialize((StoneSerializer<String>) legalHoldsListHeldRevisionsArg.id, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LegalHoldsListHeldRevisionsArg(String str) {
        if (str == null) {
            jk.m6316("Required value for 'id' is null");
            throw null;
        }
        if (Pattern.matches("^pid_dbhid:.+", str)) {
            this.id = str;
        } else {
            jk.m6316("String 'id' does not match pattern");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.id) == (str2 = ((LegalHoldsListHeldRevisionsArg) obj).id) || str.equals(str2));
        }
        return true;
    }

    public String getId() {
        return this.id;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
