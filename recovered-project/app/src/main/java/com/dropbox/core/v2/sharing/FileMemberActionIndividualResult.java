package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
import com.dropbox.core.v2.sharing.FileMemberActionError;
import i.ab2;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class FileMemberActionIndividualResult {
    private Tag _tag;
    private FileMemberActionError memberErrorValue;
    private AccessLevel successValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.FileMemberActionIndividualResult$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$FileMemberActionIndividualResult$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$FileMemberActionIndividualResult$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileMemberActionIndividualResult$Tag[Tag.MEMBER_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<FileMemberActionIndividualResult> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public FileMemberActionIndividualResult deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            FileMemberActionIndividualResult memberError;
            cu1 cu1Var = (cu1) f61Var;
            if (cu1Var.f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            FileMemberActionIndividualResult fileMemberActionIndividualResult = null;
            AccessLevel accessLevel = null;
            if (readTag != null) {
                if ("success".equals(readTag)) {
                    if (cu1Var.f3865 != o61.f10575) {
                        StoneSerializer.expectField("success", f61Var);
                        accessLevel = (AccessLevel) StoneSerializers.nullable(AccessLevel.Serializer.INSTANCE).deserialize(f61Var);
                    }
                    memberError = accessLevel == null ? FileMemberActionIndividualResult.success() : FileMemberActionIndividualResult.success(accessLevel);
                } else if ("member_error".equals(readTag)) {
                    StoneSerializer.expectField("member_error", f61Var);
                    memberError = FileMemberActionIndividualResult.memberError(FileMemberActionError.Serializer.INSTANCE.deserialize(f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                fileMemberActionIndividualResult = memberError;
                if (!z) {
                    StoneSerializer.skipFields(f61Var);
                    StoneSerializer.expectEndObject(f61Var);
                }
                return fileMemberActionIndividualResult;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return fileMemberActionIndividualResult;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(FileMemberActionIndividualResult fileMemberActionIndividualResult, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$FileMemberActionIndividualResult$Tag[fileMemberActionIndividualResult.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("success", w51Var);
                w51Var.mo5803("success");
                StoneSerializers.nullable(AccessLevel.Serializer.INSTANCE).serialize((StoneSerializer) fileMemberActionIndividualResult.successValue, w51Var);
            } else {
                if (i2 != 2) {
                    ab2.m3406(fileMemberActionIndividualResult.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("member_error", w51Var);
                w51Var.mo5803("member_error");
                FileMemberActionError.Serializer.INSTANCE.serialize(fileMemberActionIndividualResult.memberErrorValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        SUCCESS,
        MEMBER_ERROR
    }

    private FileMemberActionIndividualResult() {
    }

    public static FileMemberActionIndividualResult memberError(FileMemberActionError fileMemberActionError) {
        if (fileMemberActionError != null) {
            return new FileMemberActionIndividualResult().withTagAndMemberError(Tag.MEMBER_ERROR, fileMemberActionError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static FileMemberActionIndividualResult success() {
        return success(null);
    }

    public static FileMemberActionIndividualResult success(AccessLevel accessLevel) {
        return new FileMemberActionIndividualResult().withTagAndSuccess(Tag.SUCCESS, accessLevel);
    }

    private FileMemberActionIndividualResult withTag(Tag tag) {
        FileMemberActionIndividualResult fileMemberActionIndividualResult = new FileMemberActionIndividualResult();
        fileMemberActionIndividualResult._tag = tag;
        return fileMemberActionIndividualResult;
    }

    private FileMemberActionIndividualResult withTagAndMemberError(Tag tag, FileMemberActionError fileMemberActionError) {
        FileMemberActionIndividualResult fileMemberActionIndividualResult = new FileMemberActionIndividualResult();
        fileMemberActionIndividualResult._tag = tag;
        fileMemberActionIndividualResult.memberErrorValue = fileMemberActionError;
        return fileMemberActionIndividualResult;
    }

    private FileMemberActionIndividualResult withTagAndSuccess(Tag tag, AccessLevel accessLevel) {
        FileMemberActionIndividualResult fileMemberActionIndividualResult = new FileMemberActionIndividualResult();
        fileMemberActionIndividualResult._tag = tag;
        fileMemberActionIndividualResult.successValue = accessLevel;
        return fileMemberActionIndividualResult;
    }

    public boolean equals(Object obj) {
        FileMemberActionError fileMemberActionError;
        FileMemberActionError fileMemberActionError2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof FileMemberActionIndividualResult)) {
            FileMemberActionIndividualResult fileMemberActionIndividualResult = (FileMemberActionIndividualResult) obj;
            Tag tag = this._tag;
            if (tag == fileMemberActionIndividualResult._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$FileMemberActionIndividualResult$Tag[tag.ordinal()];
                if (i2 == 1) {
                    AccessLevel accessLevel = this.successValue;
                    AccessLevel accessLevel2 = fileMemberActionIndividualResult.successValue;
                    if (accessLevel == accessLevel2) {
                        return true;
                    }
                    if (accessLevel != null && accessLevel.equals(accessLevel2)) {
                        return true;
                    }
                } else if (i2 == 2 && ((fileMemberActionError = this.memberErrorValue) == (fileMemberActionError2 = fileMemberActionIndividualResult.memberErrorValue) || fileMemberActionError.equals(fileMemberActionError2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public FileMemberActionError getMemberErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.MEMBER_ERROR) {
            return this.memberErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.MEMBER_ERROR, but was Tag.");
        return null;
    }

    public AccessLevel getSuccessValue() {
        Tag tag = this._tag;
        if (tag == Tag.SUCCESS) {
            return this.successValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SUCCESS, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.successValue, this.memberErrorValue});
    }

    public boolean isMemberError() {
        return this._tag == Tag.MEMBER_ERROR;
    }

    public boolean isSuccess() {
        return this._tag == Tag.SUCCESS;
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
