package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.LinkAudience;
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
public class AudienceRestrictingSharedFolder {
    protected final LinkAudience audience;
    protected final String name;
    protected final String sharedFolderId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<AudienceRestrictingSharedFolder> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AudienceRestrictingSharedFolder deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AudienceRestrictingSharedFolder audienceRestrictingSharedFolder = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                LinkAudience linkAudience = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_folder_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("audience".equals(mo4081)) {
                        linkAudience = LinkAudience.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"shared_folder_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else {
                    if (linkAudience != null) {
                        audienceRestrictingSharedFolder = new AudienceRestrictingSharedFolder(str2, str3, linkAudience);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(audienceRestrictingSharedFolder, audienceRestrictingSharedFolder.toStringMultiline());
                        return audienceRestrictingSharedFolder;
                    }
                    m5288 = "Required field \"audience\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return audienceRestrictingSharedFolder;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AudienceRestrictingSharedFolder audienceRestrictingSharedFolder, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_folder_id");
            zw1.m10459(StoneSerializers.string(), audienceRestrictingSharedFolder.sharedFolderId, w51Var, "name").serialize((StoneSerializer) audienceRestrictingSharedFolder.name, w51Var);
            w51Var.mo5803("audience");
            LinkAudience.Serializer.INSTANCE.serialize(audienceRestrictingSharedFolder.audience, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AudienceRestrictingSharedFolder(String str, String str2, LinkAudience linkAudience) {
        if (str == null) {
            jk.m6316("Required value for 'sharedFolderId' is null");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            jk.m6316("String 'sharedFolderId' does not match pattern");
            throw null;
        }
        this.sharedFolderId = str;
        if (str2 == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str2;
        if (linkAudience != null) {
            this.audience = linkAudience;
        } else {
            jk.m6316("Required value for 'audience' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        AudienceRestrictingSharedFolder audienceRestrictingSharedFolder;
        String str;
        String str2;
        String str3;
        String str4;
        LinkAudience linkAudience;
        LinkAudience linkAudience2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.sharedFolderId) == (str2 = (audienceRestrictingSharedFolder = (AudienceRestrictingSharedFolder) obj).sharedFolderId) || str.equals(str2)) && (((str3 = this.name) == (str4 = audienceRestrictingSharedFolder.name) || str3.equals(str4)) && ((linkAudience = this.audience) == (linkAudience2 = audienceRestrictingSharedFolder.audience) || linkAudience.equals(linkAudience2)));
        }
        return true;
    }

    public LinkAudience getAudience() {
        return this.audience;
    }

    public String getName() {
        return this.name;
    }

    public String getSharedFolderId() {
        return this.sharedFolderId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedFolderId, this.name, this.audience});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
