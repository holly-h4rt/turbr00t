package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AudienceExceptionContentInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AudienceExceptions {
    protected final long count;
    protected final List<AudienceExceptionContentInfo> exceptions;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<AudienceExceptions> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AudienceExceptions deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AudienceExceptions audienceExceptions = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("count".equals(mo4081)) {
                        l = StoneSerializers.uInt32().deserialize(f61Var);
                    } else if ("exceptions".equals(mo4081)) {
                        list = (List) StoneSerializers.list(AudienceExceptionContentInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (l == null) {
                    m5288 = "Required field \"count\" missing.";
                } else {
                    if (list != null) {
                        audienceExceptions = new AudienceExceptions(l.longValue(), list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(audienceExceptions, audienceExceptions.toStringMultiline());
                        return audienceExceptions;
                    }
                    m5288 = "Required field \"exceptions\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return audienceExceptions;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AudienceExceptions audienceExceptions, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("count");
            StoneSerializers.uInt32().serialize((StoneSerializer<Long>) Long.valueOf(audienceExceptions.count), w51Var);
            w51Var.mo5803("exceptions");
            StoneSerializers.list(AudienceExceptionContentInfo.Serializer.INSTANCE).serialize((StoneSerializer) audienceExceptions.exceptions, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AudienceExceptions(long j, List<AudienceExceptionContentInfo> list) {
        this.count = j;
        if (list == null) {
            jk.m6316("Required value for 'exceptions' is null");
            throw null;
        }
        Iterator<AudienceExceptionContentInfo> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'exceptions' is null");
                throw null;
            }
        }
        this.exceptions = list;
    }

    public boolean equals(Object obj) {
        List<AudienceExceptionContentInfo> list;
        List<AudienceExceptionContentInfo> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            AudienceExceptions audienceExceptions = (AudienceExceptions) obj;
            if (this.count == audienceExceptions.count && ((list = this.exceptions) == (list2 = audienceExceptions.exceptions) || list.equals(list2))) {
                return true;
            }
        }
        return false;
    }

    public long getCount() {
        return this.count;
    }

    public List<AudienceExceptionContentInfo> getExceptions() {
        return this.exceptions;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.count), this.exceptions});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
