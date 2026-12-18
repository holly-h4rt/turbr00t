package com.dropbox.core.v2.users;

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

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class Name {
    protected final String abbreviatedName;
    protected final String displayName;
    protected final String familiarName;
    protected final String givenName;
    protected final String surname;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<Name> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public Name deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("given_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("surname".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("familiar_name".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("display_name".equals(mo4081)) {
                        str5 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("abbreviated_name".equals(mo4081)) {
                        str6 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"given_name\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"surname\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"familiar_name\" missing.";
                } else if (str5 == null) {
                    m5288 = "Required field \"display_name\" missing.";
                } else {
                    if (str6 != null) {
                        Name name = new Name(str2, str3, str4, str5, str6);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(name, name.toStringMultiline());
                        return name;
                    }
                    m5288 = "Required field \"abbreviated_name\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(Name name, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("given_name");
            zw1.m10459(zw1.m10459(zw1.m10459(zw1.m10459(StoneSerializers.string(), name.givenName, w51Var, "surname"), name.surname, w51Var, "familiar_name"), name.familiarName, w51Var, "display_name"), name.displayName, w51Var, "abbreviated_name").serialize((StoneSerializer) name.abbreviatedName, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public Name(String str, String str2, String str3, String str4, String str5) {
        if (str == null) {
            jk.m6316("Required value for 'givenName' is null");
            throw null;
        }
        this.givenName = str;
        if (str2 == null) {
            jk.m6316("Required value for 'surname' is null");
            throw null;
        }
        this.surname = str2;
        if (str3 == null) {
            jk.m6316("Required value for 'familiarName' is null");
            throw null;
        }
        this.familiarName = str3;
        if (str4 == null) {
            jk.m6316("Required value for 'displayName' is null");
            throw null;
        }
        this.displayName = str4;
        if (str5 != null) {
            this.abbreviatedName = str5;
        } else {
            jk.m6316("Required value for 'abbreviatedName' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        Name name;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.givenName) == (str2 = (name = (Name) obj).givenName) || str.equals(str2)) && (((str3 = this.surname) == (str4 = name.surname) || str3.equals(str4)) && (((str5 = this.familiarName) == (str6 = name.familiarName) || str5.equals(str6)) && (((str7 = this.displayName) == (str8 = name.displayName) || str7.equals(str8)) && ((str9 = this.abbreviatedName) == (str10 = name.abbreviatedName) || str9.equals(str10)))));
        }
        return true;
    }

    public String getAbbreviatedName() {
        return this.abbreviatedName;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getFamiliarName() {
        return this.familiarName;
    }

    public String getGivenName() {
        return this.givenName;
    }

    public String getSurname() {
        return this.surname;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.givenName, this.surname, this.familiarName, this.displayName, this.abbreviatedName});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
