package com.dropbox.core.v2.teamlog;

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

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class TeamFolderRenameDetails {
    protected final String newFolderName;
    protected final String previousFolderName;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamFolderRenameDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamFolderRenameDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamFolderRenameDetails teamFolderRenameDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_folder_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("new_folder_name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"previous_folder_name\" missing.";
                } else {
                    if (str3 != null) {
                        teamFolderRenameDetails = new TeamFolderRenameDetails(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamFolderRenameDetails, teamFolderRenameDetails.toStringMultiline());
                        return teamFolderRenameDetails;
                    }
                    m5288 = "Required field \"new_folder_name\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamFolderRenameDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamFolderRenameDetails teamFolderRenameDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_folder_name");
            zw1.m10459(StoneSerializers.string(), teamFolderRenameDetails.previousFolderName, w51Var, "new_folder_name").serialize((StoneSerializer) teamFolderRenameDetails.newFolderName, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamFolderRenameDetails(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'previousFolderName' is null");
            throw null;
        }
        this.previousFolderName = str;
        if (str2 != null) {
            this.newFolderName = str2;
        } else {
            jk.m6316("Required value for 'newFolderName' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamFolderRenameDetails teamFolderRenameDetails;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.previousFolderName) == (str2 = (teamFolderRenameDetails = (TeamFolderRenameDetails) obj).previousFolderName) || str.equals(str2)) && ((str3 = this.newFolderName) == (str4 = teamFolderRenameDetails.newFolderName) || str3.equals(str4));
        }
        return true;
    }

    public String getNewFolderName() {
        return this.newFolderName;
    }

    public String getPreviousFolderName() {
        return this.previousFolderName;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousFolderName, this.newFolderName});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
