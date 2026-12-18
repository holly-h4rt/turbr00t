package com.dropbox.core.v2.secondaryemails;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.google.android.gms.common.Scopes;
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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SecondaryEmail {
    protected final String email;
    protected final boolean isVerified;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SecondaryEmail> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SecondaryEmail deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SecondaryEmail secondaryEmail = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if (Scopes.EMAIL.equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("is_verified".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"email\" missing.";
                } else {
                    if (bool != null) {
                        secondaryEmail = new SecondaryEmail(str2, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(secondaryEmail, secondaryEmail.toStringMultiline());
                        return secondaryEmail;
                    }
                    m5288 = "Required field \"is_verified\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return secondaryEmail;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SecondaryEmail secondaryEmail, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803(Scopes.EMAIL);
            zw1.m10443(StoneSerializers.string(), secondaryEmail.email, w51Var, "is_verified").serialize((StoneSerializer) Boolean.valueOf(secondaryEmail.isVerified), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SecondaryEmail(String str, boolean z) {
        if (str == null) {
            jk.m6316("Required value for 'email' is null");
            throw null;
        }
        if (str.length() > 255) {
            jk.m6316("String 'email' is longer than 255");
            throw null;
        }
        if (!Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
            jk.m6316("String 'email' does not match pattern");
            throw null;
        }
        this.email = str;
        this.isVerified = z;
    }

    public boolean equals(Object obj) {
        SecondaryEmail secondaryEmail;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.email) == (str2 = (secondaryEmail = (SecondaryEmail) obj).email) || str.equals(str2)) && this.isVerified == secondaryEmail.isVerified;
        }
        return true;
    }

    public String getEmail() {
        return this.email;
    }

    public boolean getIsVerified() {
        return this.isVerified;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.email, Boolean.valueOf(this.isVerified)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
