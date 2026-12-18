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
public final class MemberSelector {
    public static final MemberSelector OTHER = new MemberSelector().withTag(Tag.OTHER);
    private Tag _tag;
    private String dropboxIdValue;
    private String emailValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.MemberSelector$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$MemberSelector$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$MemberSelector$Tag = iArr;
            try {
                iArr[Tag.DROPBOX_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$MemberSelector$Tag[Tag.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$MemberSelector$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MemberSelector> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MemberSelector deserialize(f61 f61Var) {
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
            MemberSelector dropboxId = "dropbox_id".equals(readTag) ? MemberSelector.dropboxId((String) f30.m5273("dropbox_id", f61Var, f61Var)) : Scopes.EMAIL.equals(readTag) ? MemberSelector.email((String) f30.m5273(Scopes.EMAIL, f61Var, f61Var)) : MemberSelector.OTHER;
            if (z) {
                return dropboxId;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return dropboxId;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MemberSelector memberSelector, w51 w51Var) {
            StoneSerializer<String> string;
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$MemberSelector$Tag[memberSelector.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("dropbox_id", w51Var);
                w51Var.mo5803("dropbox_id");
                string = StoneSerializers.string();
                str = memberSelector.dropboxIdValue;
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag(Scopes.EMAIL, w51Var);
                w51Var.mo5803(Scopes.EMAIL);
                string = StoneSerializers.string();
                str = memberSelector.emailValue;
            }
            string.serialize((StoneSerializer<String>) str, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        DROPBOX_ID,
        EMAIL,
        OTHER
    }

    private MemberSelector() {
    }

    public static MemberSelector dropboxId(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else {
            if (str.length() >= 1) {
                return new MemberSelector().withTagAndDropboxId(Tag.DROPBOX_ID, str);
            }
            str2 = "String is shorter than 1";
        }
        jk.m6316(str2);
        return null;
    }

    public static MemberSelector email(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new MemberSelector().withTagAndEmail(Tag.EMAIL, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    private MemberSelector withTag(Tag tag) {
        MemberSelector memberSelector = new MemberSelector();
        memberSelector._tag = tag;
        return memberSelector;
    }

    private MemberSelector withTagAndDropboxId(Tag tag, String str) {
        MemberSelector memberSelector = new MemberSelector();
        memberSelector._tag = tag;
        memberSelector.dropboxIdValue = str;
        return memberSelector;
    }

    private MemberSelector withTagAndEmail(Tag tag, String str) {
        MemberSelector memberSelector = new MemberSelector();
        memberSelector._tag = tag;
        memberSelector.emailValue = str;
        return memberSelector;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof MemberSelector)) {
            MemberSelector memberSelector = (MemberSelector) obj;
            Tag tag = this._tag;
            if (tag == memberSelector._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$MemberSelector$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.dropboxIdValue;
                    String str2 = memberSelector.dropboxIdValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    String str3 = this.emailValue;
                    String str4 = memberSelector.emailValue;
                    if (str3 == str4 || str3.equals(str4)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getDropboxIdValue() {
        Tag tag = this._tag;
        if (tag == Tag.DROPBOX_ID) {
            return this.dropboxIdValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.DROPBOX_ID, but was Tag.");
        return null;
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
        return Arrays.hashCode(new Object[]{this._tag, this.dropboxIdValue, this.emailValue});
    }

    public boolean isDropboxId() {
        return this._tag == Tag.DROPBOX_ID;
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
