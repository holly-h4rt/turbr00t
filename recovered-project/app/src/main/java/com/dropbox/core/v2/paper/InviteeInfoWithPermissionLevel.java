package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.PaperDocPermissionLevel;
import com.dropbox.core.v2.sharing.InviteeInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class InviteeInfoWithPermissionLevel {
    protected final InviteeInfo invitee;
    protected final PaperDocPermissionLevel permissionLevel;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<InviteeInfoWithPermissionLevel> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public InviteeInfoWithPermissionLevel deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            InviteeInfoWithPermissionLevel inviteeInfoWithPermissionLevel = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                InviteeInfo inviteeInfo = null;
                PaperDocPermissionLevel paperDocPermissionLevel = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("invitee".equals(mo4081)) {
                        inviteeInfo = InviteeInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("permission_level".equals(mo4081)) {
                        paperDocPermissionLevel = PaperDocPermissionLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (inviteeInfo == null) {
                    m5288 = "Required field \"invitee\" missing.";
                } else {
                    if (paperDocPermissionLevel != null) {
                        inviteeInfoWithPermissionLevel = new InviteeInfoWithPermissionLevel(inviteeInfo, paperDocPermissionLevel);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(inviteeInfoWithPermissionLevel, inviteeInfoWithPermissionLevel.toStringMultiline());
                        return inviteeInfoWithPermissionLevel;
                    }
                    m5288 = "Required field \"permission_level\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return inviteeInfoWithPermissionLevel;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(InviteeInfoWithPermissionLevel inviteeInfoWithPermissionLevel, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("invitee");
            InviteeInfo.Serializer.INSTANCE.serialize(inviteeInfoWithPermissionLevel.invitee, w51Var);
            w51Var.mo5803("permission_level");
            PaperDocPermissionLevel.Serializer.INSTANCE.serialize(inviteeInfoWithPermissionLevel.permissionLevel, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public InviteeInfoWithPermissionLevel(InviteeInfo inviteeInfo, PaperDocPermissionLevel paperDocPermissionLevel) {
        if (inviteeInfo == null) {
            jk.m6316("Required value for 'invitee' is null");
            throw null;
        }
        this.invitee = inviteeInfo;
        if (paperDocPermissionLevel != null) {
            this.permissionLevel = paperDocPermissionLevel;
        } else {
            jk.m6316("Required value for 'permissionLevel' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        InviteeInfoWithPermissionLevel inviteeInfoWithPermissionLevel;
        InviteeInfo inviteeInfo;
        InviteeInfo inviteeInfo2;
        PaperDocPermissionLevel paperDocPermissionLevel;
        PaperDocPermissionLevel paperDocPermissionLevel2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((inviteeInfo = this.invitee) == (inviteeInfo2 = (inviteeInfoWithPermissionLevel = (InviteeInfoWithPermissionLevel) obj).invitee) || inviteeInfo.equals(inviteeInfo2)) && ((paperDocPermissionLevel = this.permissionLevel) == (paperDocPermissionLevel2 = inviteeInfoWithPermissionLevel.permissionLevel) || paperDocPermissionLevel.equals(paperDocPermissionLevel2));
        }
        return true;
    }

    public InviteeInfo getInvitee() {
        return this.invitee;
    }

    public PaperDocPermissionLevel getPermissionLevel() {
        return this.permissionLevel;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.invitee, this.permissionLevel});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
