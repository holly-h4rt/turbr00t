package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.google.android.gms.common.Scopes;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class InviteeInfo {
    public static final InviteeInfo OTHER = new InviteeInfo().withTag(Tag.OTHER);
    private Tag _tag;
    private String emailValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.InviteeInfo$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$InviteeInfo$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$InviteeInfo$Tag = iArr;
            try {
                iArr[Tag.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$InviteeInfo$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<InviteeInfo> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public InviteeInfo deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag == null) {
                hb1.m5791("Required field missing: .tag", f61Var);
                return null;
            }
            InviteeInfo email = Scopes.EMAIL.equals(readTag) ? InviteeInfo.email((String) f30.m5273(Scopes.EMAIL, f61Var, f61Var)) : InviteeInfo.OTHER;
            if (z) {
                return email;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return email;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(InviteeInfo inviteeInfo, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$InviteeInfo$Tag[inviteeInfo.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag(Scopes.EMAIL, w51Var);
            w51Var.mo5803(Scopes.EMAIL);
            StoneSerializers.string().serialize((StoneSerializer<String>) inviteeInfo.emailValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        EMAIL,
        OTHER
    }

    private InviteeInfo() {
    }

    public static InviteeInfo email(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new InviteeInfo().withTagAndEmail(Tag.EMAIL, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    private InviteeInfo withTag(Tag tag) {
        InviteeInfo inviteeInfo = new InviteeInfo();
        inviteeInfo._tag = tag;
        return inviteeInfo;
    }

    private InviteeInfo withTagAndEmail(Tag tag, String str) {
        InviteeInfo inviteeInfo = new InviteeInfo();
        inviteeInfo._tag = tag;
        inviteeInfo.emailValue = str;
        return inviteeInfo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof InviteeInfo)) {
            InviteeInfo inviteeInfo = (InviteeInfo) obj;
            Tag tag = this._tag;
            if (tag == inviteeInfo._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$InviteeInfo$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.emailValue;
                    String str2 = inviteeInfo.emailValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getEmailValue() {
        Tag tag = this._tag;
        if (tag == Tag.EMAIL) {
            return this.emailValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.EMAIL, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.emailValue});
    }

    public boolean isEmail() {
        return this._tag == Tag.EMAIL;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public Tag tag() {
        return this._tag;
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
