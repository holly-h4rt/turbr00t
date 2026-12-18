package com.dropbox.core.v2.team;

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
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class DeleteSecondaryEmailResult {
    public static final DeleteSecondaryEmailResult OTHER = new DeleteSecondaryEmailResult().withTag(Tag.OTHER);
    private Tag _tag;
    private String cannotRemovePrimaryValue;
    private String notFoundValue;
    private String successValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.DeleteSecondaryEmailResult$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$DeleteSecondaryEmailResult$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$DeleteSecondaryEmailResult$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$DeleteSecondaryEmailResult$Tag[Tag.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$DeleteSecondaryEmailResult$Tag[Tag.CANNOT_REMOVE_PRIMARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$DeleteSecondaryEmailResult$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<DeleteSecondaryEmailResult> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public DeleteSecondaryEmailResult deserialize(f61 f61Var) {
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
            DeleteSecondaryEmailResult success = "success".equals(readTag) ? DeleteSecondaryEmailResult.success((String) f30.m5273("success", f61Var, f61Var)) : "not_found".equals(readTag) ? DeleteSecondaryEmailResult.notFound((String) f30.m5273("not_found", f61Var, f61Var)) : "cannot_remove_primary".equals(readTag) ? DeleteSecondaryEmailResult.cannotRemovePrimary((String) f30.m5273("cannot_remove_primary", f61Var, f61Var)) : DeleteSecondaryEmailResult.OTHER;
            if (z) {
                return success;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return success;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(DeleteSecondaryEmailResult deleteSecondaryEmailResult, w51 w51Var) {
            StoneSerializer<String> string;
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$DeleteSecondaryEmailResult$Tag[deleteSecondaryEmailResult.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("success", w51Var);
                w51Var.mo5803("success");
                string = StoneSerializers.string();
                str = deleteSecondaryEmailResult.successValue;
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag("not_found", w51Var);
                w51Var.mo5803("not_found");
                string = StoneSerializers.string();
                str = deleteSecondaryEmailResult.notFoundValue;
            } else {
                if (i2 != 3) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("cannot_remove_primary", w51Var);
                w51Var.mo5803("cannot_remove_primary");
                string = StoneSerializers.string();
                str = deleteSecondaryEmailResult.cannotRemovePrimaryValue;
            }
            string.serialize((StoneSerializer<String>) str, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        SUCCESS,
        NOT_FOUND,
        CANNOT_REMOVE_PRIMARY,
        OTHER
    }

    private DeleteSecondaryEmailResult() {
    }

    public static DeleteSecondaryEmailResult cannotRemovePrimary(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new DeleteSecondaryEmailResult().withTagAndCannotRemovePrimary(Tag.CANNOT_REMOVE_PRIMARY, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static DeleteSecondaryEmailResult notFound(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new DeleteSecondaryEmailResult().withTagAndNotFound(Tag.NOT_FOUND, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static DeleteSecondaryEmailResult success(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new DeleteSecondaryEmailResult().withTagAndSuccess(Tag.SUCCESS, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    private DeleteSecondaryEmailResult withTag(Tag tag) {
        DeleteSecondaryEmailResult deleteSecondaryEmailResult = new DeleteSecondaryEmailResult();
        deleteSecondaryEmailResult._tag = tag;
        return deleteSecondaryEmailResult;
    }

    private DeleteSecondaryEmailResult withTagAndCannotRemovePrimary(Tag tag, String str) {
        DeleteSecondaryEmailResult deleteSecondaryEmailResult = new DeleteSecondaryEmailResult();
        deleteSecondaryEmailResult._tag = tag;
        deleteSecondaryEmailResult.cannotRemovePrimaryValue = str;
        return deleteSecondaryEmailResult;
    }

    private DeleteSecondaryEmailResult withTagAndNotFound(Tag tag, String str) {
        DeleteSecondaryEmailResult deleteSecondaryEmailResult = new DeleteSecondaryEmailResult();
        deleteSecondaryEmailResult._tag = tag;
        deleteSecondaryEmailResult.notFoundValue = str;
        return deleteSecondaryEmailResult;
    }

    private DeleteSecondaryEmailResult withTagAndSuccess(Tag tag, String str) {
        DeleteSecondaryEmailResult deleteSecondaryEmailResult = new DeleteSecondaryEmailResult();
        deleteSecondaryEmailResult._tag = tag;
        deleteSecondaryEmailResult.successValue = str;
        return deleteSecondaryEmailResult;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof DeleteSecondaryEmailResult)) {
            DeleteSecondaryEmailResult deleteSecondaryEmailResult = (DeleteSecondaryEmailResult) obj;
            Tag tag = this._tag;
            if (tag == deleteSecondaryEmailResult._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$DeleteSecondaryEmailResult$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.successValue;
                    String str2 = deleteSecondaryEmailResult.successValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    String str3 = this.notFoundValue;
                    String str4 = deleteSecondaryEmailResult.notFoundValue;
                    if (str3 == str4 || str3.equals(str4)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    String str5 = this.cannotRemovePrimaryValue;
                    String str6 = deleteSecondaryEmailResult.cannotRemovePrimaryValue;
                    if (str5 == str6 || str5.equals(str6)) {
                        return true;
                    }
                } else if (i2 == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getCannotRemovePrimaryValue() {
        Tag tag = this._tag;
        if (tag == Tag.CANNOT_REMOVE_PRIMARY) {
            return this.cannotRemovePrimaryValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.CANNOT_REMOVE_PRIMARY, but was Tag.");
        return null;
    }

    public String getNotFoundValue() {
        Tag tag = this._tag;
        if (tag == Tag.NOT_FOUND) {
            return this.notFoundValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.NOT_FOUND, but was Tag.");
        return null;
    }

    public String getSuccessValue() {
        Tag tag = this._tag;
        if (tag == Tag.SUCCESS) {
            return this.successValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SUCCESS, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.successValue, this.notFoundValue, this.cannotRemovePrimaryValue});
    }

    public boolean isCannotRemovePrimary() {
        return this._tag == Tag.CANNOT_REMOVE_PRIMARY;
    }

    public boolean isNotFound() {
        return this._tag == Tag.NOT_FOUND;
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
