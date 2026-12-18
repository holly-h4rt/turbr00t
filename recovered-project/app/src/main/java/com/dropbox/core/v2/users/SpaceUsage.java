package com.dropbox.core.v2.users;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.users.SpaceAllocation;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SpaceUsage {
    protected final SpaceAllocation allocation;
    protected final long used;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SpaceUsage> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SpaceUsage deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SpaceUsage spaceUsage = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                SpaceAllocation spaceAllocation = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("used".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("allocation".equals(mo4081)) {
                        spaceAllocation = SpaceAllocation.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (l == null) {
                    m5288 = "Required field \"used\" missing.";
                } else {
                    if (spaceAllocation != null) {
                        spaceUsage = new SpaceUsage(l.longValue(), spaceAllocation);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(spaceUsage, spaceUsage.toStringMultiline());
                        return spaceUsage;
                    }
                    m5288 = "Required field \"allocation\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return spaceUsage;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SpaceUsage spaceUsage, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("used");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(spaceUsage.used), w51Var);
            w51Var.mo5803("allocation");
            SpaceAllocation.Serializer.INSTANCE.serialize(spaceUsage.allocation, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SpaceUsage(long j, SpaceAllocation spaceAllocation) {
        this.used = j;
        if (spaceAllocation != null) {
            this.allocation = spaceAllocation;
        } else {
            jk.m6316("Required value for 'allocation' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        SpaceAllocation spaceAllocation;
        SpaceAllocation spaceAllocation2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            SpaceUsage spaceUsage = (SpaceUsage) obj;
            if (this.used == spaceUsage.used && ((spaceAllocation = this.allocation) == (spaceAllocation2 = spaceUsage.allocation) || spaceAllocation.equals(spaceAllocation2))) {
                return true;
            }
        }
        return false;
    }

    public SpaceAllocation getAllocation() {
        return this.allocation;
    }

    public long getUsed() {
        return this.used;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.used), this.allocation});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
