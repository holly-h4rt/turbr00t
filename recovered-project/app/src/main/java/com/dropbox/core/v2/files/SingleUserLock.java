package com.dropbox.core.v2.files;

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
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SingleUserLock {
    protected final Date created;
    protected final String lockHolderAccountId;
    protected final String lockHolderTeamId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SingleUserLock> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SingleUserLock deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SingleUserLock singleUserLock = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Date date = null;
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("created".equals(mo4081)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
                    } else if ("lock_holder_account_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("lock_holder_team_id".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (date == null) {
                    m5288 = "Required field \"created\" missing.";
                } else {
                    if (str2 != null) {
                        singleUserLock = new SingleUserLock(date, str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(singleUserLock, singleUserLock.toStringMultiline());
                        return singleUserLock;
                    }
                    m5288 = "Required field \"lock_holder_account_id\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return singleUserLock;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SingleUserLock singleUserLock, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("created");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) singleUserLock.created, w51Var);
            w51Var.mo5803("lock_holder_account_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) singleUserLock.lockHolderAccountId, w51Var);
            if (singleUserLock.lockHolderTeamId != null) {
                zw1.m10447("lock_holder_team_id", w51Var).serialize((StoneSerializer) singleUserLock.lockHolderTeamId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SingleUserLock(Date date, String str) {
        this(date, str, null);
    }

    public SingleUserLock(Date date, String str, String str2) {
        if (date == null) {
            jk.m6316("Required value for 'created' is null");
            throw null;
        }
        this.created = LangUtil.truncateMillis(date);
        if (str == null) {
            jk.m6316("Required value for 'lockHolderAccountId' is null");
            throw null;
        }
        if (str.length() < 40) {
            jk.m6316("String 'lockHolderAccountId' is shorter than 40");
            throw null;
        }
        if (str.length() > 40) {
            jk.m6316("String 'lockHolderAccountId' is longer than 40");
            throw null;
        }
        this.lockHolderAccountId = str;
        this.lockHolderTeamId = str2;
    }

    public boolean equals(Object obj) {
        SingleUserLock singleUserLock;
        Date date;
        Date date2;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((date = this.created) == (date2 = (singleUserLock = (SingleUserLock) obj).created) || date.equals(date2)) && ((str = this.lockHolderAccountId) == (str2 = singleUserLock.lockHolderAccountId) || str.equals(str2)))) {
            String str3 = this.lockHolderTeamId;
            String str4 = singleUserLock.lockHolderTeamId;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public Date getCreated() {
        return this.created;
    }

    public String getLockHolderAccountId() {
        return this.lockHolderAccountId;
    }

    public String getLockHolderTeamId() {
        return this.lockHolderTeamId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.created, this.lockHolderAccountId, this.lockHolderTeamId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
