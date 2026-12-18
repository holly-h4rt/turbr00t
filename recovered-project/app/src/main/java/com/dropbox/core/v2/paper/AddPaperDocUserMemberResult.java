package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.AddPaperDocUserResult;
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
public class AddPaperDocUserMemberResult {
    protected final MemberSelector member;
    protected final AddPaperDocUserResult result;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<AddPaperDocUserMemberResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AddPaperDocUserMemberResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AddPaperDocUserMemberResult addPaperDocUserMemberResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                MemberSelector memberSelector = null;
                AddPaperDocUserResult addPaperDocUserResult = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("member".equals(mo4081)) {
                        memberSelector = MemberSelector.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("result".equals(mo4081)) {
                        addPaperDocUserResult = AddPaperDocUserResult.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (memberSelector == null) {
                    m5288 = "Required field \"member\" missing.";
                } else {
                    if (addPaperDocUserResult != null) {
                        addPaperDocUserMemberResult = new AddPaperDocUserMemberResult(memberSelector, addPaperDocUserResult);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(addPaperDocUserMemberResult, addPaperDocUserMemberResult.toStringMultiline());
                        return addPaperDocUserMemberResult;
                    }
                    m5288 = "Required field \"result\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return addPaperDocUserMemberResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AddPaperDocUserMemberResult addPaperDocUserMemberResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("member");
            MemberSelector.Serializer.INSTANCE.serialize(addPaperDocUserMemberResult.member, w51Var);
            w51Var.mo5803("result");
            AddPaperDocUserResult.Serializer.INSTANCE.serialize(addPaperDocUserMemberResult.result, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AddPaperDocUserMemberResult(MemberSelector memberSelector, AddPaperDocUserResult addPaperDocUserResult) {
        if (memberSelector == null) {
            jk.m6316("Required value for 'member' is null");
            throw null;
        }
        this.member = memberSelector;
        if (addPaperDocUserResult != null) {
            this.result = addPaperDocUserResult;
        } else {
            jk.m6316("Required value for 'result' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        AddPaperDocUserMemberResult addPaperDocUserMemberResult;
        MemberSelector memberSelector;
        MemberSelector memberSelector2;
        AddPaperDocUserResult addPaperDocUserResult;
        AddPaperDocUserResult addPaperDocUserResult2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((memberSelector = this.member) == (memberSelector2 = (addPaperDocUserMemberResult = (AddPaperDocUserMemberResult) obj).member) || memberSelector.equals(memberSelector2)) && ((addPaperDocUserResult = this.result) == (addPaperDocUserResult2 = addPaperDocUserMemberResult.result) || addPaperDocUserResult.equals(addPaperDocUserResult2));
        }
        return true;
    }

    public MemberSelector getMember() {
        return this.member;
    }

    public AddPaperDocUserResult getResult() {
        return this.result;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.member, this.result});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
