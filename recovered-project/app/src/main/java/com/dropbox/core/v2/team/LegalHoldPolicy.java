package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.team.LegalHoldStatus;
import com.dropbox.core.v2.team.MembersInfo;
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
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldPolicy {
    protected final Date activationTime;
    protected final String description;
    protected final Date endDate;
    protected final String id;
    protected final MembersInfo members;
    protected final String name;
    protected final Date startDate;
    protected final LegalHoldStatus status;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected Date activationTime;
        protected String description;
        protected Date endDate;
        protected final String id;
        protected final MembersInfo members;
        protected final String name;
        protected final Date startDate;
        protected final LegalHoldStatus status;

        public Builder(String str, String str2, MembersInfo membersInfo, LegalHoldStatus legalHoldStatus, Date date) {
            if (str == null) {
                jk.m6316("Required value for 'id' is null");
                throw null;
            }
            if (!Pattern.matches("^pid_dbhid:.+", str)) {
                jk.m6316("String 'id' does not match pattern");
                throw null;
            }
            this.id = str;
            if (str2 == null) {
                jk.m6316("Required value for 'name' is null");
                throw null;
            }
            if (str2.length() > 140) {
                jk.m6316("String 'name' is longer than 140");
                throw null;
            }
            this.name = str2;
            if (membersInfo == null) {
                jk.m6316("Required value for 'members' is null");
                throw null;
            }
            this.members = membersInfo;
            if (legalHoldStatus == null) {
                jk.m6316("Required value for 'status' is null");
                throw null;
            }
            this.status = legalHoldStatus;
            if (date == null) {
                jk.m6316("Required value for 'startDate' is null");
                throw null;
            }
            this.startDate = LangUtil.truncateMillis(date);
            this.description = null;
            this.activationTime = null;
            this.endDate = null;
        }

        public LegalHoldPolicy build() {
            return new LegalHoldPolicy(this.id, this.name, this.members, this.status, this.startDate, this.description, this.activationTime, this.endDate);
        }

        public Builder withActivationTime(Date date) {
            this.activationTime = LangUtil.truncateMillis(date);
            return this;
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
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LegalHoldPolicy> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LegalHoldPolicy deserialize(f61 f61Var, boolean z) {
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
                MembersInfo membersInfo = null;
                LegalHoldStatus legalHoldStatus = null;
                Date date = null;
                String str4 = null;
                Date date2 = null;
                Date date3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("members".equals(mo4081)) {
                        membersInfo = MembersInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("status".equals(mo4081)) {
                        legalHoldStatus = LegalHoldStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("start_date".equals(mo4081)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
                    } else if ("description".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("activation_time".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else if ("end_date".equals(mo4081)) {
                        date3 = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (membersInfo == null) {
                    m5288 = "Required field \"members\" missing.";
                } else if (legalHoldStatus == null) {
                    m5288 = "Required field \"status\" missing.";
                } else {
                    if (date != null) {
                        LegalHoldPolicy legalHoldPolicy = new LegalHoldPolicy(str2, str3, membersInfo, legalHoldStatus, date, str4, date2, date3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(legalHoldPolicy, legalHoldPolicy.toStringMultiline());
                        return legalHoldPolicy;
                    }
                    m5288 = "Required field \"start_date\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LegalHoldPolicy legalHoldPolicy, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("id");
            zw1.m10459(StoneSerializers.string(), legalHoldPolicy.id, w51Var, "name").serialize((StoneSerializer) legalHoldPolicy.name, w51Var);
            w51Var.mo5803("members");
            MembersInfo.Serializer.INSTANCE.serialize((MembersInfo.Serializer) legalHoldPolicy.members, w51Var);
            w51Var.mo5803("status");
            LegalHoldStatus.Serializer.INSTANCE.serialize(legalHoldPolicy.status, w51Var);
            w51Var.mo5803("start_date");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) legalHoldPolicy.startDate, w51Var);
            if (legalHoldPolicy.description != null) {
                zw1.m10447("description", w51Var).serialize((StoneSerializer) legalHoldPolicy.description, w51Var);
            }
            if (legalHoldPolicy.activationTime != null) {
                vs1.m9740("activation_time", w51Var).serialize((StoneSerializer) legalHoldPolicy.activationTime, w51Var);
            }
            if (legalHoldPolicy.endDate != null) {
                vs1.m9740("end_date", w51Var).serialize((StoneSerializer) legalHoldPolicy.endDate, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LegalHoldPolicy(String str, String str2, MembersInfo membersInfo, LegalHoldStatus legalHoldStatus, Date date) {
        this(str, str2, membersInfo, legalHoldStatus, date, null, null, null);
    }

    public LegalHoldPolicy(String str, String str2, MembersInfo membersInfo, LegalHoldStatus legalHoldStatus, Date date, String str3, Date date2, Date date3) {
        if (str == null) {
            jk.m6316("Required value for 'id' is null");
            throw null;
        }
        if (!Pattern.matches("^pid_dbhid:.+", str)) {
            jk.m6316("String 'id' does not match pattern");
            throw null;
        }
        this.id = str;
        if (str2 == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        if (str2.length() > 140) {
            jk.m6316("String 'name' is longer than 140");
            throw null;
        }
        this.name = str2;
        if (str3 != null && str3.length() > 501) {
            jk.m6316("String 'description' is longer than 501");
            throw null;
        }
        this.description = str3;
        this.activationTime = LangUtil.truncateMillis(date2);
        if (membersInfo == null) {
            jk.m6316("Required value for 'members' is null");
            throw null;
        }
        this.members = membersInfo;
        if (legalHoldStatus == null) {
            jk.m6316("Required value for 'status' is null");
            throw null;
        }
        this.status = legalHoldStatus;
        if (date == null) {
            jk.m6316("Required value for 'startDate' is null");
            throw null;
        }
        this.startDate = LangUtil.truncateMillis(date);
        this.endDate = LangUtil.truncateMillis(date3);
    }

    public static Builder newBuilder(String str, String str2, MembersInfo membersInfo, LegalHoldStatus legalHoldStatus, Date date) {
        return new Builder(str, str2, membersInfo, legalHoldStatus, date);
    }

    public boolean equals(Object obj) {
        LegalHoldPolicy legalHoldPolicy;
        String str;
        String str2;
        String str3;
        String str4;
        MembersInfo membersInfo;
        MembersInfo membersInfo2;
        LegalHoldStatus legalHoldStatus;
        LegalHoldStatus legalHoldStatus2;
        Date date;
        Date date2;
        String str5;
        String str6;
        Date date3;
        Date date4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.id) == (str2 = (legalHoldPolicy = (LegalHoldPolicy) obj).id) || str.equals(str2)) && (((str3 = this.name) == (str4 = legalHoldPolicy.name) || str3.equals(str4)) && (((membersInfo = this.members) == (membersInfo2 = legalHoldPolicy.members) || membersInfo.equals(membersInfo2)) && (((legalHoldStatus = this.status) == (legalHoldStatus2 = legalHoldPolicy.status) || legalHoldStatus.equals(legalHoldStatus2)) && (((date = this.startDate) == (date2 = legalHoldPolicy.startDate) || date.equals(date2)) && (((str5 = this.description) == (str6 = legalHoldPolicy.description) || (str5 != null && str5.equals(str6))) && ((date3 = this.activationTime) == (date4 = legalHoldPolicy.activationTime) || (date3 != null && date3.equals(date4)))))))))) {
            Date date5 = this.endDate;
            Date date6 = legalHoldPolicy.endDate;
            if (date5 == date6) {
                return true;
            }
            if (date5 != null && date5.equals(date6)) {
                return true;
            }
        }
        return false;
    }

    public Date getActivationTime() {
        return this.activationTime;
    }

    public String getDescription() {
        return this.description;
    }

    public Date getEndDate() {
        return this.endDate;
    }

    public String getId() {
        return this.id;
    }

    public MembersInfo getMembers() {
        return this.members;
    }

    public String getName() {
        return this.name;
    }

    public Date getStartDate() {
        return this.startDate;
    }

    public LegalHoldStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.name, this.description, this.activationTime, this.members, this.status, this.startDate, this.endDate});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
