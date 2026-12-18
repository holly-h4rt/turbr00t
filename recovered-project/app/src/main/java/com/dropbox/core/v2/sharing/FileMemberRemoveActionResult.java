package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.FileMemberActionError;
import com.dropbox.core.v2.sharing.MemberAccessLevelResult;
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
public final class FileMemberRemoveActionResult {
    public static final FileMemberRemoveActionResult OTHER = new FileMemberRemoveActionResult().withTag(Tag.OTHER);
    private Tag _tag;
    private FileMemberActionError memberErrorValue;
    private MemberAccessLevelResult successValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.FileMemberRemoveActionResult$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$FileMemberRemoveActionResult$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$FileMemberRemoveActionResult$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileMemberRemoveActionResult$Tag[Tag.MEMBER_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileMemberRemoveActionResult$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<FileMemberRemoveActionResult> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public FileMemberRemoveActionResult deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            FileMemberRemoveActionResult fileMemberRemoveActionResult;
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
            if ("success".equals(readTag)) {
                fileMemberRemoveActionResult = FileMemberRemoveActionResult.success(MemberAccessLevelResult.Serializer.INSTANCE.deserialize(f61Var, true));
            } else if ("member_error".equals(readTag)) {
                StoneSerializer.expectField("member_error", f61Var);
                fileMemberRemoveActionResult = FileMemberRemoveActionResult.memberError(FileMemberActionError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                fileMemberRemoveActionResult = FileMemberRemoveActionResult.OTHER;
            }
            if (z) {
                return fileMemberRemoveActionResult;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return fileMemberRemoveActionResult;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(FileMemberRemoveActionResult fileMemberRemoveActionResult, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$FileMemberRemoveActionResult$Tag[fileMemberRemoveActionResult.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("success", w51Var);
                MemberAccessLevelResult.Serializer.INSTANCE.serialize(fileMemberRemoveActionResult.successValue, w51Var, true);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("member_error", w51Var);
                w51Var.mo5803("member_error");
                FileMemberActionError.Serializer.INSTANCE.serialize(fileMemberRemoveActionResult.memberErrorValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        SUCCESS,
        MEMBER_ERROR,
        OTHER
    }

    private FileMemberRemoveActionResult() {
    }

    public static FileMemberRemoveActionResult memberError(FileMemberActionError fileMemberActionError) {
        if (fileMemberActionError != null) {
            return new FileMemberRemoveActionResult().withTagAndMemberError(Tag.MEMBER_ERROR, fileMemberActionError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static FileMemberRemoveActionResult success(MemberAccessLevelResult memberAccessLevelResult) {
        if (memberAccessLevelResult != null) {
            return new FileMemberRemoveActionResult().withTagAndSuccess(Tag.SUCCESS, memberAccessLevelResult);
        }
        jk.m6316("Value is null");
        return null;
    }

    private FileMemberRemoveActionResult withTag(Tag tag) {
        FileMemberRemoveActionResult fileMemberRemoveActionResult = new FileMemberRemoveActionResult();
        fileMemberRemoveActionResult._tag = tag;
        return fileMemberRemoveActionResult;
    }

    private FileMemberRemoveActionResult withTagAndMemberError(Tag tag, FileMemberActionError fileMemberActionError) {
        FileMemberRemoveActionResult fileMemberRemoveActionResult = new FileMemberRemoveActionResult();
        fileMemberRemoveActionResult._tag = tag;
        fileMemberRemoveActionResult.memberErrorValue = fileMemberActionError;
        return fileMemberRemoveActionResult;
    }

    private FileMemberRemoveActionResult withTagAndSuccess(Tag tag, MemberAccessLevelResult memberAccessLevelResult) {
        FileMemberRemoveActionResult fileMemberRemoveActionResult = new FileMemberRemoveActionResult();
        fileMemberRemoveActionResult._tag = tag;
        fileMemberRemoveActionResult.successValue = memberAccessLevelResult;
        return fileMemberRemoveActionResult;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof FileMemberRemoveActionResult)) {
            FileMemberRemoveActionResult fileMemberRemoveActionResult = (FileMemberRemoveActionResult) obj;
            Tag tag = this._tag;
            if (tag == fileMemberRemoveActionResult._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$FileMemberRemoveActionResult$Tag[tag.ordinal()];
                if (i2 == 1) {
                    MemberAccessLevelResult memberAccessLevelResult = this.successValue;
                    MemberAccessLevelResult memberAccessLevelResult2 = fileMemberRemoveActionResult.successValue;
                    if (memberAccessLevelResult == memberAccessLevelResult2 || memberAccessLevelResult.equals(memberAccessLevelResult2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    FileMemberActionError fileMemberActionError = this.memberErrorValue;
                    FileMemberActionError fileMemberActionError2 = fileMemberRemoveActionResult.memberErrorValue;
                    if (fileMemberActionError == fileMemberActionError2 || fileMemberActionError.equals(fileMemberActionError2)) {
                        return true;
                    }
                } else if (i2 == 3) {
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

    public MemberAccessLevelResult getSuccessValue() {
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

    public boolean isOther() {
        return this._tag == Tag.OTHER;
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
