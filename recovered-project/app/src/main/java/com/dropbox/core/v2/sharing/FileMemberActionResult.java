package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.FileMemberActionIndividualResult;
import com.dropbox.core.v2.sharing.MemberSelector;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FileMemberActionResult {
    protected final List<String> invitationSignature;
    protected final MemberSelector member;
    protected final FileMemberActionIndividualResult result;
    protected final String sckeySha1;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected List<String> invitationSignature;
        protected final MemberSelector member;
        protected final FileMemberActionIndividualResult result;
        protected String sckeySha1;

        public Builder(MemberSelector memberSelector, FileMemberActionIndividualResult fileMemberActionIndividualResult) {
            if (memberSelector == null) {
                jk.m6316("Required value for 'member' is null");
                throw null;
            }
            this.member = memberSelector;
            if (fileMemberActionIndividualResult == null) {
                jk.m6316("Required value for 'result' is null");
                throw null;
            }
            this.result = fileMemberActionIndividualResult;
            this.sckeySha1 = null;
            this.invitationSignature = null;
        }

        public FileMemberActionResult build() {
            return new FileMemberActionResult(this.member, this.result, this.sckeySha1, this.invitationSignature);
        }

        public Builder withInvitationSignature(List<String> list) {
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'invitationSignature' is null");
                        return null;
                    }
                }
            }
            this.invitationSignature = list;
            return this;
        }

        public Builder withSckeySha1(String str) {
            this.sckeySha1 = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<FileMemberActionResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileMemberActionResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileMemberActionResult fileMemberActionResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                MemberSelector memberSelector = null;
                FileMemberActionIndividualResult fileMemberActionIndividualResult = null;
                String str2 = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("member".equals(mo4081)) {
                        memberSelector = MemberSelector.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("result".equals(mo4081)) {
                        fileMemberActionIndividualResult = FileMemberActionIndividualResult.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("sckey_sha1".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("invitation_signature".equals(mo4081)) {
                        list = (List) zw1.m10452(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (memberSelector == null) {
                    m5288 = "Required field \"member\" missing.";
                } else {
                    if (fileMemberActionIndividualResult != null) {
                        fileMemberActionResult = new FileMemberActionResult(memberSelector, fileMemberActionIndividualResult, str2, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(fileMemberActionResult, fileMemberActionResult.toStringMultiline());
                        return fileMemberActionResult;
                    }
                    m5288 = "Required field \"result\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileMemberActionResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileMemberActionResult fileMemberActionResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("member");
            MemberSelector.Serializer.INSTANCE.serialize(fileMemberActionResult.member, w51Var);
            w51Var.mo5803("result");
            FileMemberActionIndividualResult.Serializer.INSTANCE.serialize(fileMemberActionResult.result, w51Var);
            if (fileMemberActionResult.sckeySha1 != null) {
                zw1.m10447("sckey_sha1", w51Var).serialize((StoneSerializer) fileMemberActionResult.sckeySha1, w51Var);
            }
            if (fileMemberActionResult.invitationSignature != null) {
                zw1.m10454("invitation_signature", w51Var).serialize((StoneSerializer) fileMemberActionResult.invitationSignature, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileMemberActionResult(MemberSelector memberSelector, FileMemberActionIndividualResult fileMemberActionIndividualResult) {
        this(memberSelector, fileMemberActionIndividualResult, null, null);
    }

    public FileMemberActionResult(MemberSelector memberSelector, FileMemberActionIndividualResult fileMemberActionIndividualResult, String str, List<String> list) {
        if (memberSelector == null) {
            jk.m6316("Required value for 'member' is null");
            throw null;
        }
        this.member = memberSelector;
        if (fileMemberActionIndividualResult == null) {
            jk.m6316("Required value for 'result' is null");
            throw null;
        }
        this.result = fileMemberActionIndividualResult;
        this.sckeySha1 = str;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'invitationSignature' is null");
                    throw null;
                }
            }
        }
        this.invitationSignature = list;
    }

    public static Builder newBuilder(MemberSelector memberSelector, FileMemberActionIndividualResult fileMemberActionIndividualResult) {
        return new Builder(memberSelector, fileMemberActionIndividualResult);
    }

    public boolean equals(Object obj) {
        FileMemberActionResult fileMemberActionResult;
        MemberSelector memberSelector;
        MemberSelector memberSelector2;
        FileMemberActionIndividualResult fileMemberActionIndividualResult;
        FileMemberActionIndividualResult fileMemberActionIndividualResult2;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((memberSelector = this.member) == (memberSelector2 = (fileMemberActionResult = (FileMemberActionResult) obj).member) || memberSelector.equals(memberSelector2)) && (((fileMemberActionIndividualResult = this.result) == (fileMemberActionIndividualResult2 = fileMemberActionResult.result) || fileMemberActionIndividualResult.equals(fileMemberActionIndividualResult2)) && ((str = this.sckeySha1) == (str2 = fileMemberActionResult.sckeySha1) || (str != null && str.equals(str2)))))) {
            List<String> list = this.invitationSignature;
            List<String> list2 = fileMemberActionResult.invitationSignature;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getInvitationSignature() {
        return this.invitationSignature;
    }

    public MemberSelector getMember() {
        return this.member;
    }

    public FileMemberActionIndividualResult getResult() {
        return this.result;
    }

    public String getSckeySha1() {
        return this.sckeySha1;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.member, this.result, this.sckeySha1, this.invitationSignature});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
