package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.IdentifierType;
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
public class ExternalUserLogInfo {
    protected final IdentifierType identifierType;
    protected final String userIdentifier;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ExternalUserLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ExternalUserLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ExternalUserLogInfo externalUserLogInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                IdentifierType identifierType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("user_identifier".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("identifier_type".equals(mo4081)) {
                        identifierType = IdentifierType.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"user_identifier\" missing.";
                } else {
                    if (identifierType != null) {
                        externalUserLogInfo = new ExternalUserLogInfo(str2, identifierType);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(externalUserLogInfo, externalUserLogInfo.toStringMultiline());
                        return externalUserLogInfo;
                    }
                    m5288 = "Required field \"identifier_type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return externalUserLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ExternalUserLogInfo externalUserLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("user_identifier");
            StoneSerializers.string().serialize((StoneSerializer<String>) externalUserLogInfo.userIdentifier, w51Var);
            w51Var.mo5803("identifier_type");
            IdentifierType.Serializer.INSTANCE.serialize(externalUserLogInfo.identifierType, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ExternalUserLogInfo(String str, IdentifierType identifierType) {
        if (str == null) {
            jk.m6316("Required value for 'userIdentifier' is null");
            throw null;
        }
        this.userIdentifier = str;
        if (identifierType != null) {
            this.identifierType = identifierType;
        } else {
            jk.m6316("Required value for 'identifierType' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ExternalUserLogInfo externalUserLogInfo;
        String str;
        String str2;
        IdentifierType identifierType;
        IdentifierType identifierType2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.userIdentifier) == (str2 = (externalUserLogInfo = (ExternalUserLogInfo) obj).userIdentifier) || str.equals(str2)) && ((identifierType = this.identifierType) == (identifierType2 = externalUserLogInfo.identifierType) || identifierType.equals(identifierType2));
        }
        return true;
    }

    public IdentifierType getIdentifierType() {
        return this.identifierType;
    }

    public String getUserIdentifier() {
        return this.userIdentifier;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.userIdentifier, this.identifierType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
