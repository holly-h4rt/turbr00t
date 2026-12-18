package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.PaperDocPermissionLevel;
import com.dropbox.core.v2.sharing.MemberSelector;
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
public class AddMember {
    protected final MemberSelector member;
    protected final PaperDocPermissionLevel permissionLevel;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<AddMember> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AddMember deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AddMember addMember = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                PaperDocPermissionLevel paperDocPermissionLevel = PaperDocPermissionLevel.EDIT;
                MemberSelector memberSelector = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("member".equals(mo4081)) {
                        memberSelector = MemberSelector.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("permission_level".equals(mo4081)) {
                        paperDocPermissionLevel = PaperDocPermissionLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (memberSelector != null) {
                    addMember = new AddMember(memberSelector, paperDocPermissionLevel);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(addMember, addMember.toStringMultiline());
                    return addMember;
                }
                m5288 = "Required field \"member\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return addMember;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AddMember addMember, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("member");
            MemberSelector.Serializer.INSTANCE.serialize(addMember.member, w51Var);
            w51Var.mo5803("permission_level");
            PaperDocPermissionLevel.Serializer.INSTANCE.serialize(addMember.permissionLevel, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AddMember(MemberSelector memberSelector) {
        this(memberSelector, PaperDocPermissionLevel.EDIT);
    }

    public AddMember(MemberSelector memberSelector, PaperDocPermissionLevel paperDocPermissionLevel) {
        if (paperDocPermissionLevel == null) {
            jk.m6316("Required value for 'permissionLevel' is null");
            throw null;
        }
        this.permissionLevel = paperDocPermissionLevel;
        if (memberSelector != null) {
            this.member = memberSelector;
        } else {
            jk.m6316("Required value for 'member' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        AddMember addMember;
        MemberSelector memberSelector;
        MemberSelector memberSelector2;
        PaperDocPermissionLevel paperDocPermissionLevel;
        PaperDocPermissionLevel paperDocPermissionLevel2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((memberSelector = this.member) == (memberSelector2 = (addMember = (AddMember) obj).member) || memberSelector.equals(memberSelector2)) && ((paperDocPermissionLevel = this.permissionLevel) == (paperDocPermissionLevel2 = addMember.permissionLevel) || paperDocPermissionLevel.equals(paperDocPermissionLevel2));
        }
        return true;
    }

    public MemberSelector getMember() {
        return this.member;
    }

    public PaperDocPermissionLevel getPermissionLevel() {
        return this.permissionLevel;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.permissionLevel, this.member});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
