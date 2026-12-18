package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MemberSuggestDetails {
    protected final List<String> suggestedMembers;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberSuggestDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberSuggestDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberSuggestDetails memberSuggestDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("suggested_members", f61Var)) {
                        list = (List) vs1.O(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    memberSuggestDetails = new MemberSuggestDetails(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(memberSuggestDetails, memberSuggestDetails.toStringMultiline());
                    return memberSuggestDetails;
                }
                m5288 = "Required field \"suggested_members\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberSuggestDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberSuggestDetails memberSuggestDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("suggested_members", w51Var).serialize((StoneSerializer) memberSuggestDetails.suggestedMembers, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberSuggestDetails(List<String> list) {
        if (list == null) {
            jk.m6316("Required value for 'suggestedMembers' is null");
            throw null;
        }
        for (String str : list) {
            if (str == null) {
                jk.m6316("An item in list 'suggestedMembers' is null");
                throw null;
            }
            if (str.length() > 255) {
                jk.m6316("Stringan item in list 'suggestedMembers' is longer than 255");
                throw null;
            }
        }
        this.suggestedMembers = list;
    }

    public boolean equals(Object obj) {
        List<String> list;
        List<String> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.suggestedMembers) == (list2 = ((MemberSuggestDetails) obj).suggestedMembers) || list.equals(list2));
        }
        return true;
    }

    public List<String> getSuggestedMembers() {
        return this.suggestedMembers;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.suggestedMembers});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
