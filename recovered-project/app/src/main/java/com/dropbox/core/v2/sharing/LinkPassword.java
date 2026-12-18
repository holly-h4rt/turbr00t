package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class LinkPassword {
    private Tag _tag;
    private String setPasswordValue;
    public static final LinkPassword REMOVE_PASSWORD = new LinkPassword().withTag(Tag.REMOVE_PASSWORD);
    public static final LinkPassword OTHER = new LinkPassword().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.LinkPassword$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$LinkPassword$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$LinkPassword$Tag = iArr;
            try {
                iArr[Tag.REMOVE_PASSWORD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$LinkPassword$Tag[Tag.SET_PASSWORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$LinkPassword$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<LinkPassword> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public LinkPassword deserialize(f61 f61Var) {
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
            LinkPassword password = "remove_password".equals(readTag) ? LinkPassword.REMOVE_PASSWORD : "set_password".equals(readTag) ? LinkPassword.setPassword((String) f30.m5273("set_password", f61Var, f61Var)) : LinkPassword.OTHER;
            if (z) {
                return password;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return password;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(LinkPassword linkPassword, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$LinkPassword$Tag[linkPassword.tag().ordinal()];
            if (i2 == 1) {
                str = "remove_password";
            } else {
                if (i2 == 2) {
                    w51Var.mo5816();
                    writeTag("set_password", w51Var);
                    w51Var.mo5803("set_password");
                    StoneSerializers.string().serialize((StoneSerializer<String>) linkPassword.setPasswordValue, w51Var);
                    w51Var.mo5798();
                    return;
                }
                str = "other";
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        REMOVE_PASSWORD,
        SET_PASSWORD,
        OTHER
    }

    private LinkPassword() {
    }

    public static LinkPassword setPassword(String str) {
        if (str != null) {
            return new LinkPassword().withTagAndSetPassword(Tag.SET_PASSWORD, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    private LinkPassword withTag(Tag tag) {
        LinkPassword linkPassword = new LinkPassword();
        linkPassword._tag = tag;
        return linkPassword;
    }

    private LinkPassword withTagAndSetPassword(Tag tag, String str) {
        LinkPassword linkPassword = new LinkPassword();
        linkPassword._tag = tag;
        linkPassword.setPasswordValue = str;
        return linkPassword;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof LinkPassword)) {
            LinkPassword linkPassword = (LinkPassword) obj;
            Tag tag = this._tag;
            if (tag == linkPassword._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$LinkPassword$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    String str = this.setPasswordValue;
                    String str2 = linkPassword.setPasswordValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getSetPasswordValue() {
        Tag tag = this._tag;
        if (tag == Tag.SET_PASSWORD) {
            return this.setPasswordValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SET_PASSWORD, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.setPasswordValue});
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isRemovePassword() {
        return this._tag == Tag.REMOVE_PASSWORD;
    }

    public boolean isSetPassword() {
        return this._tag == Tag.SET_PASSWORD;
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
