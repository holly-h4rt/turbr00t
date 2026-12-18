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
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldsPolicyUpdateArg {
    protected final String description;
    protected final String id;
    protected final List<String> members;
    protected final String name;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String description;
        protected final String id;
        protected List<String> members;
        protected String name;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'id' is null");
                throw null;
            }
            if (!Pattern.matches("^pid_dbhid:.+", str)) {
                jk.m6316("String 'id' does not match pattern");
                throw null;
            }
            this.id = str;
            this.name = null;
            this.description = null;
            this.members = null;
        }

        public LegalHoldsPolicyUpdateArg build() {
            return new LegalHoldsPolicyUpdateArg(this.id, this.name, this.description, this.members);
        }

        public Builder withDescription(String str) {
            if (str == null || str.length() <= 501) {
                this.description = str;
                return this;
            }
            jk.m6316("String 'description' is longer than 501");
            return null;
        }

        public Builder withMembers(List<String> list) {
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'members' is null");
                        return null;
                    }
                }
            }
            this.members = list;
            return this;
        }

        public Builder withName(String str) {
            if (str == null || str.length() <= 140) {
                this.name = str;
                return this;
            }
            jk.m6316("String 'name' is longer than 140");
            return null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LegalHoldsPolicyUpdateArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LegalHoldsPolicyUpdateArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LegalHoldsPolicyUpdateArg legalHoldsPolicyUpdateArg = null;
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
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("description".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("members".equals(mo4081)) {
                        list = (List) zw1.m10452(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    legalHoldsPolicyUpdateArg = new LegalHoldsPolicyUpdateArg(str2, str3, str4, list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(legalHoldsPolicyUpdateArg, legalHoldsPolicyUpdateArg.toStringMultiline());
                    return legalHoldsPolicyUpdateArg;
                }
                m5288 = "Required field \"id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return legalHoldsPolicyUpdateArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LegalHoldsPolicyUpdateArg legalHoldsPolicyUpdateArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("id");
            StoneSerializers.string().serialize((StoneSerializer<String>) legalHoldsPolicyUpdateArg.id, w51Var);
            if (legalHoldsPolicyUpdateArg.name != null) {
                zw1.m10447("name", w51Var).serialize((StoneSerializer) legalHoldsPolicyUpdateArg.name, w51Var);
            }
            if (legalHoldsPolicyUpdateArg.description != null) {
                zw1.m10447("description", w51Var).serialize((StoneSerializer) legalHoldsPolicyUpdateArg.description, w51Var);
            }
            if (legalHoldsPolicyUpdateArg.members != null) {
                zw1.m10454("members", w51Var).serialize((StoneSerializer) legalHoldsPolicyUpdateArg.members, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LegalHoldsPolicyUpdateArg(String str) {
        this(str, null, null, null);
    }

    public LegalHoldsPolicyUpdateArg(String str, String str2, String str3, List<String> list) {
        if (str == null) {
            jk.m6316("Required value for 'id' is null");
            throw null;
        }
        if (!Pattern.matches("^pid_dbhid:.+", str)) {
            jk.m6316("String 'id' does not match pattern");
            throw null;
        }
        this.id = str;
        if (str2 != null && str2.length() > 140) {
            jk.m6316("String 'name' is longer than 140");
            throw null;
        }
        this.name = str2;
        if (str3 != null && str3.length() > 501) {
            jk.m6316("String 'description' is longer than 501");
            throw null;
        }
        this.description = str3;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'members' is null");
                    throw null;
                }
            }
        }
        this.members = list;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        LegalHoldsPolicyUpdateArg legalHoldsPolicyUpdateArg;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.id) == (str2 = (legalHoldsPolicyUpdateArg = (LegalHoldsPolicyUpdateArg) obj).id) || str.equals(str2)) && (((str3 = this.name) == (str4 = legalHoldsPolicyUpdateArg.name) || (str3 != null && str3.equals(str4))) && ((str5 = this.description) == (str6 = legalHoldsPolicyUpdateArg.description) || (str5 != null && str5.equals(str6)))))) {
            List<String> list = this.members;
            List<String> list2 = legalHoldsPolicyUpdateArg.members;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public String getDescription() {
        return this.description;
    }

    public String getId() {
        return this.id;
    }

    public List<String> getMembers() {
        return this.members;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.name, this.description, this.members});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
