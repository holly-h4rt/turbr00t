package com.dropbox.core.v2.team;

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
import i.zw1;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldsPolicyCreateArg {
    protected final String description;
    protected final Date endDate;
    protected final List<String> members;
    protected final String name;
    protected final Date startDate;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String description;
        protected Date endDate;
        protected final List<String> members;
        protected final String name;
        protected Date startDate;

        public Builder(String str, List<String> list) {
            if (str == null) {
                jk.m6316("Required value for 'name' is null");
                throw null;
            }
            if (str.length() > 140) {
                jk.m6316("String 'name' is longer than 140");
                throw null;
            }
            this.name = str;
            if (list == null) {
                jk.m6316("Required value for 'members' is null");
                throw null;
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'members' is null");
                    throw null;
                }
            }
            this.members = list;
            this.description = null;
            this.startDate = null;
            this.endDate = null;
        }

        public LegalHoldsPolicyCreateArg build() {
            return new LegalHoldsPolicyCreateArg(this.name, this.members, this.description, this.startDate, this.endDate);
        }

        public Builder withDescription(String str) {
            if (str == null || str.length() <= 501) {
                this.description = str;
                return this;
            }
            jk.m6316("String 'description' is longer than 501");
            return null;
        }

        public Builder withEndDate(Date date) {
            this.endDate = LangUtil.truncateMillis(date);
            return this;
        }

        public Builder withStartDate(Date date) {
            this.startDate = LangUtil.truncateMillis(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LegalHoldsPolicyCreateArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LegalHoldsPolicyCreateArg deserialize(f61 f61Var, boolean z) {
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
                List list = null;
                String str3 = null;
                Date date = null;
                Date date2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("members".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else if ("description".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("start_date".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("end_date".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else {
                    if (list != null) {
                        LegalHoldsPolicyCreateArg legalHoldsPolicyCreateArg = new LegalHoldsPolicyCreateArg(str2, list, str3, date, date2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(legalHoldsPolicyCreateArg, legalHoldsPolicyCreateArg.toStringMultiline());
                        return legalHoldsPolicyCreateArg;
                    }
                    m5288 = "Required field \"members\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LegalHoldsPolicyCreateArg legalHoldsPolicyCreateArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("name");
            StoneSerializers.string().serialize((StoneSerializer<String>) legalHoldsPolicyCreateArg.name, w51Var);
            w51Var.mo5803("members");
            StoneSerializers.list(StoneSerializers.string()).serialize((StoneSerializer) legalHoldsPolicyCreateArg.members, w51Var);
            if (legalHoldsPolicyCreateArg.description != null) {
                zw1.m10447("description", w51Var).serialize((StoneSerializer) legalHoldsPolicyCreateArg.description, w51Var);
            }
            if (legalHoldsPolicyCreateArg.startDate != null) {
                vs1.m9740("start_date", w51Var).serialize((StoneSerializer) legalHoldsPolicyCreateArg.startDate, w51Var);
            }
            if (legalHoldsPolicyCreateArg.endDate != null) {
                vs1.m9740("end_date", w51Var).serialize((StoneSerializer) legalHoldsPolicyCreateArg.endDate, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LegalHoldsPolicyCreateArg(String str, List<String> list) {
        this(str, list, null, null, null);
    }

    public LegalHoldsPolicyCreateArg(String str, List<String> list, String str2, Date date, Date date2) {
        if (str == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        if (str.length() > 140) {
            jk.m6316("String 'name' is longer than 140");
            throw null;
        }
        this.name = str;
        if (str2 != null && str2.length() > 501) {
            jk.m6316("String 'description' is longer than 501");
            throw null;
        }
        this.description = str2;
        if (list == null) {
            jk.m6316("Required value for 'members' is null");
            throw null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'members' is null");
                throw null;
            }
        }
        this.members = list;
        this.startDate = LangUtil.truncateMillis(date);
        this.endDate = LangUtil.truncateMillis(date2);
    }

    public static Builder newBuilder(String str, List<String> list) {
        return new Builder(str, list);
    }

    public boolean equals(Object obj) {
        LegalHoldsPolicyCreateArg legalHoldsPolicyCreateArg;
        String str;
        String str2;
        List<String> list;
        List<String> list2;
        String str3;
        String str4;
        Date date;
        Date date2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.name) == (str2 = (legalHoldsPolicyCreateArg = (LegalHoldsPolicyCreateArg) obj).name) || str.equals(str2)) && (((list = this.members) == (list2 = legalHoldsPolicyCreateArg.members) || list.equals(list2)) && (((str3 = this.description) == (str4 = legalHoldsPolicyCreateArg.description) || (str3 != null && str3.equals(str4))) && ((date = this.startDate) == (date2 = legalHoldsPolicyCreateArg.startDate) || (date != null && date.equals(date2))))))) {
            Date date3 = this.endDate;
            Date date4 = legalHoldsPolicyCreateArg.endDate;
            if (date3 == date4) {
                return true;
            }
            if (date3 != null && date3.equals(date4)) {
                return true;
            }
        }
        return false;
    }

    public String getDescription() {
        return this.description;
    }

    public Date getEndDate() {
        return this.endDate;
    }

    public List<String> getMembers() {
        return this.members;
    }

    public String getName() {
        return this.name;
    }

    public Date getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, this.description, this.members, this.startDate, this.endDate});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
