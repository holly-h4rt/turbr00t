package com.dropbox.core.v2.paper;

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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperFolderCreateArg {
    protected final Boolean isTeamFolder;
    protected final String name;
    protected final String parentFolderId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected Boolean isTeamFolder;
        protected final String name;
        protected String parentFolderId;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'name' is null");
                throw null;
            }
            this.name = str;
            this.parentFolderId = null;
            this.isTeamFolder = null;
        }

        public PaperFolderCreateArg build() {
            return new PaperFolderCreateArg(this.name, this.parentFolderId, this.isTeamFolder);
        }

        public Builder withIsTeamFolder(Boolean bool) {
            this.isTeamFolder = bool;
            return this;
        }

        public Builder withParentFolderId(String str) {
            this.parentFolderId = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PaperFolderCreateArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperFolderCreateArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperFolderCreateArg paperFolderCreateArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("parent_folder_id".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("is_team_folder".equals(mo4081)) {
                        bool = (Boolean) zw1.m10456(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    paperFolderCreateArg = new PaperFolderCreateArg(str2, str3, bool);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(paperFolderCreateArg, paperFolderCreateArg.toStringMultiline());
                    return paperFolderCreateArg;
                }
                m5288 = "Required field \"name\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperFolderCreateArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperFolderCreateArg paperFolderCreateArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("name");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperFolderCreateArg.name, w51Var);
            if (paperFolderCreateArg.parentFolderId != null) {
                zw1.m10447("parent_folder_id", w51Var).serialize((StoneSerializer) paperFolderCreateArg.parentFolderId, w51Var);
            }
            if (paperFolderCreateArg.isTeamFolder != null) {
                zw1.m10453("is_team_folder", w51Var).serialize((StoneSerializer) paperFolderCreateArg.isTeamFolder, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperFolderCreateArg(String str) {
        this(str, null, null);
    }

    public PaperFolderCreateArg(String str, String str2, Boolean bool) {
        if (str == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str;
        this.parentFolderId = str2;
        this.isTeamFolder = bool;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        PaperFolderCreateArg paperFolderCreateArg;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.name) == (str2 = (paperFolderCreateArg = (PaperFolderCreateArg) obj).name) || str.equals(str2)) && ((str3 = this.parentFolderId) == (str4 = paperFolderCreateArg.parentFolderId) || (str3 != null && str3.equals(str4))))) {
            Boolean bool = this.isTeamFolder;
            Boolean bool2 = paperFolderCreateArg.isTeamFolder;
            if (bool == bool2) {
                return true;
            }
            if (bool != null && bool.equals(bool2)) {
                return true;
            }
        }
        return false;
    }

    public Boolean getIsTeamFolder() {
        return this.isTeamFolder;
    }

    public String getName() {
        return this.name;
    }

    public String getParentFolderId() {
        return this.parentFolderId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, this.parentFolderId, this.isTeamFolder});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
