package com.dropbox.core.v2.users;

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
/* loaded from: classes2.dex */
public final class GetAccountBatchError {
    public static final GetAccountBatchError OTHER = new GetAccountBatchError().withTag(Tag.OTHER);
    private Tag _tag;
    private String noAccountValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.users.GetAccountBatchError$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$users$GetAccountBatchError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$users$GetAccountBatchError$Tag = iArr;
            try {
                iArr[Tag.NO_ACCOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$users$GetAccountBatchError$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<GetAccountBatchError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GetAccountBatchError deserialize(f61 f61Var) {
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
            GetAccountBatchError noAccount = "no_account".equals(readTag) ? GetAccountBatchError.noAccount((String) f30.m5273("no_account", f61Var, f61Var)) : GetAccountBatchError.OTHER;
            if (z) {
                return noAccount;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return noAccount;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GetAccountBatchError getAccountBatchError, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$users$GetAccountBatchError$Tag[getAccountBatchError.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("no_account", w51Var);
            w51Var.mo5803("no_account");
            StoneSerializers.string().serialize((StoneSerializer<String>) getAccountBatchError.noAccountValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        NO_ACCOUNT,
        OTHER
    }

    private GetAccountBatchError() {
    }

    public static GetAccountBatchError noAccount(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() < 40) {
            str2 = "String is shorter than 40";
        } else {
            if (str.length() <= 40) {
                return new GetAccountBatchError().withTagAndNoAccount(Tag.NO_ACCOUNT, str);
            }
            str2 = "String is longer than 40";
        }
        jk.m6316(str2);
        return null;
    }

    private GetAccountBatchError withTag(Tag tag) {
        GetAccountBatchError getAccountBatchError = new GetAccountBatchError();
        getAccountBatchError._tag = tag;
        return getAccountBatchError;
    }

    private GetAccountBatchError withTagAndNoAccount(Tag tag, String str) {
        GetAccountBatchError getAccountBatchError = new GetAccountBatchError();
        getAccountBatchError._tag = tag;
        getAccountBatchError.noAccountValue = str;
        return getAccountBatchError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof GetAccountBatchError)) {
            GetAccountBatchError getAccountBatchError = (GetAccountBatchError) obj;
            Tag tag = this._tag;
            if (tag == getAccountBatchError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$users$GetAccountBatchError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.noAccountValue;
                    String str2 = getAccountBatchError.noAccountValue;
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

    public String getNoAccountValue() {
        Tag tag = this._tag;
        if (tag == Tag.NO_ACCOUNT) {
            return this.noAccountValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.NO_ACCOUNT, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.noAccountValue});
    }

    public boolean isNoAccount() {
        return this._tag == Tag.NO_ACCOUNT;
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
