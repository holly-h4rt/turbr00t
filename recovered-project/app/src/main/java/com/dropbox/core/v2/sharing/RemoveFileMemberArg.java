package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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
public class RemoveFileMemberArg {
    protected final String file;
    protected final MemberSelector member;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RemoveFileMemberArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RemoveFileMemberArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RemoveFileMemberArg removeFileMemberArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                MemberSelector memberSelector = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("file".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("member".equals(mo4081)) {
                        memberSelector = MemberSelector.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"file\" missing.";
                } else {
                    if (memberSelector != null) {
                        removeFileMemberArg = new RemoveFileMemberArg(str2, memberSelector);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(removeFileMemberArg, removeFileMemberArg.toStringMultiline());
                        return removeFileMemberArg;
                    }
                    m5288 = "Required field \"member\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return removeFileMemberArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RemoveFileMemberArg removeFileMemberArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("file");
            StoneSerializers.string().serialize((StoneSerializer<String>) removeFileMemberArg.file, w51Var);
            w51Var.mo5803("member");
            MemberSelector.Serializer.INSTANCE.serialize(removeFileMemberArg.member, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RemoveFileMemberArg(String str, MemberSelector memberSelector) {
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
        if (memberSelector != null) {
            this.member = memberSelector;
        } else {
            jk.m6316("Required value for 'member' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        RemoveFileMemberArg removeFileMemberArg;
        String str;
        String str2;
        MemberSelector memberSelector;
        MemberSelector memberSelector2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.file) == (str2 = (removeFileMemberArg = (RemoveFileMemberArg) obj).file) || str.equals(str2)) && ((memberSelector = this.member) == (memberSelector2 = removeFileMemberArg.member) || memberSelector.equals(memberSelector2));
        }
        return true;
    }

    public String getFile() {
        return this.file;
    }

    public MemberSelector getMember() {
        return this.member;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.file, this.member});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
