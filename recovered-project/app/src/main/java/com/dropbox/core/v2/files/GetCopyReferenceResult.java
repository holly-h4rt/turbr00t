package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.files.Metadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetCopyReferenceResult {
    protected final String copyReference;
    protected final Date expires;
    protected final Metadata metadata;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GetCopyReferenceResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetCopyReferenceResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GetCopyReferenceResult getCopyReferenceResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Metadata metadata = null;
                String str2 = null;
                Date date = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("metadata".equals(mo4081)) {
                        metadata = Metadata.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("copy_reference".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("expires".equals(mo4081)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (metadata == null) {
                    m5288 = "Required field \"metadata\" missing.";
                } else if (str2 == null) {
                    m5288 = "Required field \"copy_reference\" missing.";
                } else {
                    if (date != null) {
                        getCopyReferenceResult = new GetCopyReferenceResult(metadata, str2, date);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(getCopyReferenceResult, getCopyReferenceResult.toStringMultiline());
                        return getCopyReferenceResult;
                    }
                    m5288 = "Required field \"expires\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return getCopyReferenceResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetCopyReferenceResult getCopyReferenceResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("metadata");
            Metadata.Serializer.INSTANCE.serialize((Metadata.Serializer) getCopyReferenceResult.metadata, w51Var);
            w51Var.mo5803("copy_reference");
            StoneSerializers.string().serialize((StoneSerializer<String>) getCopyReferenceResult.copyReference, w51Var);
            w51Var.mo5803("expires");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) getCopyReferenceResult.expires, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetCopyReferenceResult(Metadata metadata, String str, Date date) {
        if (metadata == null) {
            jk.m6316("Required value for 'metadata' is null");
            throw null;
        }
        this.metadata = metadata;
        if (str == null) {
            jk.m6316("Required value for 'copyReference' is null");
            throw null;
        }
        this.copyReference = str;
        if (date != null) {
            this.expires = LangUtil.truncateMillis(date);
        } else {
            jk.m6316("Required value for 'expires' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        GetCopyReferenceResult getCopyReferenceResult;
        Metadata metadata;
        Metadata metadata2;
        String str;
        String str2;
        Date date;
        Date date2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((metadata = this.metadata) == (metadata2 = (getCopyReferenceResult = (GetCopyReferenceResult) obj).metadata) || metadata.equals(metadata2)) && (((str = this.copyReference) == (str2 = getCopyReferenceResult.copyReference) || str.equals(str2)) && ((date = this.expires) == (date2 = getCopyReferenceResult.expires) || date.equals(date2)));
        }
        return true;
    }

    public String getCopyReference() {
        return this.copyReference;
    }

    public Date getExpires() {
        return this.expires;
    }

    public Metadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.metadata, this.copyReference, this.expires});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
