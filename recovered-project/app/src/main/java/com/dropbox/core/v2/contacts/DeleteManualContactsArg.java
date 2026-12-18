package com.dropbox.core.v2.contacts;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DeleteManualContactsArg {
    protected final List<String> emailAddresses;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<DeleteManualContactsArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DeleteManualContactsArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DeleteManualContactsArg deleteManualContactsArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("email_addresses", f61Var)) {
                        list = (List) vs1.O(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    deleteManualContactsArg = new DeleteManualContactsArg(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(deleteManualContactsArg, deleteManualContactsArg.toStringMultiline());
                    return deleteManualContactsArg;
                }
                m5288 = "Required field \"email_addresses\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return deleteManualContactsArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeleteManualContactsArg deleteManualContactsArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("email_addresses", w51Var).serialize((StoneSerializer) deleteManualContactsArg.emailAddresses, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeleteManualContactsArg(List<String> list) {
        if (list == null) {
            jk.m6316("Required value for 'emailAddresses' is null");
            throw null;
        }
        for (String str : list) {
            if (str == null) {
                jk.m6316("An item in list 'emailAddresses' is null");
                throw null;
            }
            if (str.length() > 255) {
                jk.m6316("Stringan item in list 'emailAddresses' is longer than 255");
                throw null;
            }
            if (!Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                jk.m6316("Stringan item in list 'emailAddresses' does not match pattern");
                throw null;
            }
        }
        this.emailAddresses = list;
    }

    public boolean equals(Object obj) {
        List<String> list;
        List<String> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.emailAddresses) == (list2 = ((DeleteManualContactsArg) obj).emailAddresses) || list.equals(list2));
        }
        return true;
    }

    public List<String> getEmailAddresses() {
        return this.emailAddresses;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.emailAddresses});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
