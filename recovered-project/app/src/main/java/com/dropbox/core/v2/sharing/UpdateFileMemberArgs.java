package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
import com.dropbox.core.v2.sharing.MemberSelector;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UpdateFileMemberArgs {
    protected final AccessLevel accessLevel;
    protected final String file;
    protected final MemberSelector member;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UpdateFileMemberArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UpdateFileMemberArgs deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UpdateFileMemberArgs updateFileMemberArgs = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                MemberSelector memberSelector = null;
                AccessLevel accessLevel = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("file".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("member".equals(mo4081)) {
                        memberSelector = MemberSelector.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("access_level".equals(mo4081)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"file\" missing.";
                } else if (memberSelector == null) {
                    m5288 = "Required field \"member\" missing.";
                } else {
                    if (accessLevel != null) {
                        updateFileMemberArgs = new UpdateFileMemberArgs(str2, memberSelector, accessLevel);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(updateFileMemberArgs, updateFileMemberArgs.toStringMultiline());
                        return updateFileMemberArgs;
                    }
                    m5288 = "Required field \"access_level\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return updateFileMemberArgs;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UpdateFileMemberArgs updateFileMemberArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("file");
            StoneSerializers.string().serialize((StoneSerializer<String>) updateFileMemberArgs.file, w51Var);
            w51Var.mo5803("member");
            MemberSelector.Serializer.INSTANCE.serialize(updateFileMemberArgs.member, w51Var);
            w51Var.mo5803("access_level");
            AccessLevel.Serializer.INSTANCE.serialize(updateFileMemberArgs.accessLevel, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UpdateFileMemberArgs(String str, MemberSelector memberSelector, AccessLevel accessLevel) {
        if (str == null) {
            jk.m6316("Required value for 'file' is null");
            throw null;
        }
        if (str.length() < 1) {
            jk.m6316("String 'file' is shorter than 1");
            throw null;
        }
        if (!Pattern.matches("((/|id:).*|nspath:[0-9]+:.*)|ns:[0-9]+(/.*)?", str)) {
            jk.m6316("String 'file' does not match pattern");
            throw null;
        }
        this.file = str;
        if (memberSelector == null) {
            jk.m6316("Required value for 'member' is null");
            throw null;
        }
        this.member = memberSelector;
        if (accessLevel != null) {
            this.accessLevel = accessLevel;
        } else {
            jk.m6316("Required value for 'accessLevel' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        UpdateFileMemberArgs updateFileMemberArgs;
        String str;
        String str2;
        MemberSelector memberSelector;
        MemberSelector memberSelector2;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.file) == (str2 = (updateFileMemberArgs = (UpdateFileMemberArgs) obj).file) || str.equals(str2)) && (((memberSelector = this.member) == (memberSelector2 = updateFileMemberArgs.member) || memberSelector.equals(memberSelector2)) && ((accessLevel = this.accessLevel) == (accessLevel2 = updateFileMemberArgs.accessLevel) || accessLevel.equals(accessLevel2)));
        }
        return true;
    }

    public AccessLevel getAccessLevel() {
        return this.accessLevel;
    }

    public String getFile() {
        return this.file;
    }

    public MemberSelector getMember() {
        return this.member;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.file, this.member, this.accessLevel});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
