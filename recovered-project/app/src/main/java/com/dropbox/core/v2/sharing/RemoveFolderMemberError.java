package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.SharedFolderAccessError;
import com.dropbox.core.v2.sharing.SharedFolderMemberError;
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
public final class RemoveFolderMemberError {
    private Tag _tag;
    private SharedFolderAccessError accessErrorValue;
    private SharedFolderMemberError memberErrorValue;
    public static final RemoveFolderMemberError FOLDER_OWNER = new RemoveFolderMemberError().withTag(Tag.FOLDER_OWNER);
    public static final RemoveFolderMemberError GROUP_ACCESS = new RemoveFolderMemberError().withTag(Tag.GROUP_ACCESS);
    public static final RemoveFolderMemberError TEAM_FOLDER = new RemoveFolderMemberError().withTag(Tag.TEAM_FOLDER);
    public static final RemoveFolderMemberError NO_PERMISSION = new RemoveFolderMemberError().withTag(Tag.NO_PERMISSION);
    public static final RemoveFolderMemberError TOO_MANY_FILES = new RemoveFolderMemberError().withTag(Tag.TOO_MANY_FILES);
    public static final RemoveFolderMemberError OTHER = new RemoveFolderMemberError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.RemoveFolderMemberError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$RemoveFolderMemberError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$RemoveFolderMemberError$Tag = iArr;
            try {
                iArr[Tag.ACCESS_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RemoveFolderMemberError$Tag[Tag.MEMBER_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RemoveFolderMemberError$Tag[Tag.FOLDER_OWNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RemoveFolderMemberError$Tag[Tag.GROUP_ACCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RemoveFolderMemberError$Tag[Tag.TEAM_FOLDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RemoveFolderMemberError$Tag[Tag.NO_PERMISSION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RemoveFolderMemberError$Tag[Tag.TOO_MANY_FILES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RemoveFolderMemberError$Tag[Tag.OTHER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RemoveFolderMemberError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RemoveFolderMemberError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            RemoveFolderMemberError removeFolderMemberError;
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
            if ("access_error".equals(readTag)) {
                StoneSerializer.expectField("access_error", f61Var);
                removeFolderMemberError = RemoveFolderMemberError.accessError(SharedFolderAccessError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("member_error".equals(readTag)) {
                StoneSerializer.expectField("member_error", f61Var);
                removeFolderMemberError = RemoveFolderMemberError.memberError(SharedFolderMemberError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                removeFolderMemberError = "folder_owner".equals(readTag) ? RemoveFolderMemberError.FOLDER_OWNER : "group_access".equals(readTag) ? RemoveFolderMemberError.GROUP_ACCESS : "team_folder".equals(readTag) ? RemoveFolderMemberError.TEAM_FOLDER : "no_permission".equals(readTag) ? RemoveFolderMemberError.NO_PERMISSION : "too_many_files".equals(readTag) ? RemoveFolderMemberError.TOO_MANY_FILES : RemoveFolderMemberError.OTHER;
            }
            if (z) {
                return removeFolderMemberError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return removeFolderMemberError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RemoveFolderMemberError removeFolderMemberError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$RemoveFolderMemberError$Tag[removeFolderMemberError.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("access_error", w51Var);
                    w51Var.mo5803("access_error");
                    SharedFolderAccessError.Serializer.INSTANCE.serialize(removeFolderMemberError.accessErrorValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    w51Var.mo5816();
                    writeTag("member_error", w51Var);
                    w51Var.mo5803("member_error");
                    SharedFolderMemberError.Serializer.INSTANCE.serialize(removeFolderMemberError.memberErrorValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 3:
                    str = "folder_owner";
                    break;
                case 4:
                    str = "group_access";
                    break;
                case 5:
                    str = "team_folder";
                    break;
                case 6:
                    str = "no_permission";
                    break;
                case 7:
                    str = "too_many_files";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ACCESS_ERROR,
        MEMBER_ERROR,
        FOLDER_OWNER,
        GROUP_ACCESS,
        TEAM_FOLDER,
        NO_PERMISSION,
        TOO_MANY_FILES,
        OTHER
    }

    private RemoveFolderMemberError() {
    }

    public static RemoveFolderMemberError accessError(SharedFolderAccessError sharedFolderAccessError) {
        if (sharedFolderAccessError != null) {
            return new RemoveFolderMemberError().withTagAndAccessError(Tag.ACCESS_ERROR, sharedFolderAccessError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RemoveFolderMemberError memberError(SharedFolderMemberError sharedFolderMemberError) {
        if (sharedFolderMemberError != null) {
            return new RemoveFolderMemberError().withTagAndMemberError(Tag.MEMBER_ERROR, sharedFolderMemberError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RemoveFolderMemberError withTag(Tag tag) {
        RemoveFolderMemberError removeFolderMemberError = new RemoveFolderMemberError();
        removeFolderMemberError._tag = tag;
        return removeFolderMemberError;
    }

    private RemoveFolderMemberError withTagAndAccessError(Tag tag, SharedFolderAccessError sharedFolderAccessError) {
        RemoveFolderMemberError removeFolderMemberError = new RemoveFolderMemberError();
        removeFolderMemberError._tag = tag;
        removeFolderMemberError.accessErrorValue = sharedFolderAccessError;
        return removeFolderMemberError;
    }

    private RemoveFolderMemberError withTagAndMemberError(Tag tag, SharedFolderMemberError sharedFolderMemberError) {
        RemoveFolderMemberError removeFolderMemberError = new RemoveFolderMemberError();
        removeFolderMemberError._tag = tag;
        removeFolderMemberError.memberErrorValue = sharedFolderMemberError;
        return removeFolderMemberError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RemoveFolderMemberError)) {
            RemoveFolderMemberError removeFolderMemberError = (RemoveFolderMemberError) obj;
            Tag tag = this._tag;
            if (tag == removeFolderMemberError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$RemoveFolderMemberError$Tag[tag.ordinal()]) {
                    case 1:
                        SharedFolderAccessError sharedFolderAccessError = this.accessErrorValue;
                        SharedFolderAccessError sharedFolderAccessError2 = removeFolderMemberError.accessErrorValue;
                        if (sharedFolderAccessError == sharedFolderAccessError2 || sharedFolderAccessError.equals(sharedFolderAccessError2)) {
                            return true;
                        }
                        break;
                    case 2:
                        SharedFolderMemberError sharedFolderMemberError = this.memberErrorValue;
                        SharedFolderMemberError sharedFolderMemberError2 = removeFolderMemberError.memberErrorValue;
                        if (sharedFolderMemberError == sharedFolderMemberError2 || sharedFolderMemberError.equals(sharedFolderMemberError2)) {
                            return true;
                        }
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        return true;
                }
            }
        }
        return false;
    }

    public SharedFolderAccessError getAccessErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.ACCESS_ERROR) {
            return this.accessErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ACCESS_ERROR, but was Tag.");
        return null;
    }

    public SharedFolderMemberError getMemberErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.MEMBER_ERROR) {
            return this.memberErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.MEMBER_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.accessErrorValue, this.memberErrorValue});
    }

    public boolean isAccessError() {
        return this._tag == Tag.ACCESS_ERROR;
    }

    public boolean isFolderOwner() {
        return this._tag == Tag.FOLDER_OWNER;
    }

    public boolean isGroupAccess() {
        return this._tag == Tag.GROUP_ACCESS;
    }

    public boolean isMemberError() {
        return this._tag == Tag.MEMBER_ERROR;
    }

    public boolean isNoPermission() {
        return this._tag == Tag.NO_PERMISSION;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isTeamFolder() {
        return this._tag == Tag.TEAM_FOLDER;
    }

    public boolean isTooManyFiles() {
        return this._tag == Tag.TOO_MANY_FILES;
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
