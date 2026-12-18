package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.SharedFolderAccessError;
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
public final class RelinquishFolderMembershipError {
    private Tag _tag;
    private SharedFolderAccessError accessErrorValue;
    public static final RelinquishFolderMembershipError FOLDER_OWNER = new RelinquishFolderMembershipError().withTag(Tag.FOLDER_OWNER);
    public static final RelinquishFolderMembershipError MOUNTED = new RelinquishFolderMembershipError().withTag(Tag.MOUNTED);
    public static final RelinquishFolderMembershipError GROUP_ACCESS = new RelinquishFolderMembershipError().withTag(Tag.GROUP_ACCESS);
    public static final RelinquishFolderMembershipError TEAM_FOLDER = new RelinquishFolderMembershipError().withTag(Tag.TEAM_FOLDER);
    public static final RelinquishFolderMembershipError NO_PERMISSION = new RelinquishFolderMembershipError().withTag(Tag.NO_PERMISSION);
    public static final RelinquishFolderMembershipError NO_EXPLICIT_ACCESS = new RelinquishFolderMembershipError().withTag(Tag.NO_EXPLICIT_ACCESS);
    public static final RelinquishFolderMembershipError OTHER = new RelinquishFolderMembershipError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.RelinquishFolderMembershipError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$RelinquishFolderMembershipError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$RelinquishFolderMembershipError$Tag = iArr;
            try {
                iArr[Tag.ACCESS_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RelinquishFolderMembershipError$Tag[Tag.FOLDER_OWNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RelinquishFolderMembershipError$Tag[Tag.MOUNTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RelinquishFolderMembershipError$Tag[Tag.GROUP_ACCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RelinquishFolderMembershipError$Tag[Tag.TEAM_FOLDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RelinquishFolderMembershipError$Tag[Tag.NO_PERMISSION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RelinquishFolderMembershipError$Tag[Tag.NO_EXPLICIT_ACCESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RelinquishFolderMembershipError$Tag[Tag.OTHER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RelinquishFolderMembershipError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RelinquishFolderMembershipError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            RelinquishFolderMembershipError relinquishFolderMembershipError;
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
                relinquishFolderMembershipError = RelinquishFolderMembershipError.accessError(SharedFolderAccessError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                relinquishFolderMembershipError = "folder_owner".equals(readTag) ? RelinquishFolderMembershipError.FOLDER_OWNER : "mounted".equals(readTag) ? RelinquishFolderMembershipError.MOUNTED : "group_access".equals(readTag) ? RelinquishFolderMembershipError.GROUP_ACCESS : "team_folder".equals(readTag) ? RelinquishFolderMembershipError.TEAM_FOLDER : "no_permission".equals(readTag) ? RelinquishFolderMembershipError.NO_PERMISSION : "no_explicit_access".equals(readTag) ? RelinquishFolderMembershipError.NO_EXPLICIT_ACCESS : RelinquishFolderMembershipError.OTHER;
            }
            if (z) {
                return relinquishFolderMembershipError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return relinquishFolderMembershipError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RelinquishFolderMembershipError relinquishFolderMembershipError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$RelinquishFolderMembershipError$Tag[relinquishFolderMembershipError.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("access_error", w51Var);
                    w51Var.mo5803("access_error");
                    SharedFolderAccessError.Serializer.INSTANCE.serialize(relinquishFolderMembershipError.accessErrorValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    str = "folder_owner";
                    break;
                case 3:
                    str = "mounted";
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
                    str = "no_explicit_access";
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
        FOLDER_OWNER,
        MOUNTED,
        GROUP_ACCESS,
        TEAM_FOLDER,
        NO_PERMISSION,
        NO_EXPLICIT_ACCESS,
        OTHER
    }

    private RelinquishFolderMembershipError() {
    }

    public static RelinquishFolderMembershipError accessError(SharedFolderAccessError sharedFolderAccessError) {
        if (sharedFolderAccessError != null) {
            return new RelinquishFolderMembershipError().withTagAndAccessError(Tag.ACCESS_ERROR, sharedFolderAccessError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RelinquishFolderMembershipError withTag(Tag tag) {
        RelinquishFolderMembershipError relinquishFolderMembershipError = new RelinquishFolderMembershipError();
        relinquishFolderMembershipError._tag = tag;
        return relinquishFolderMembershipError;
    }

    private RelinquishFolderMembershipError withTagAndAccessError(Tag tag, SharedFolderAccessError sharedFolderAccessError) {
        RelinquishFolderMembershipError relinquishFolderMembershipError = new RelinquishFolderMembershipError();
        relinquishFolderMembershipError._tag = tag;
        relinquishFolderMembershipError.accessErrorValue = sharedFolderAccessError;
        return relinquishFolderMembershipError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RelinquishFolderMembershipError)) {
            RelinquishFolderMembershipError relinquishFolderMembershipError = (RelinquishFolderMembershipError) obj;
            Tag tag = this._tag;
            if (tag == relinquishFolderMembershipError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$RelinquishFolderMembershipError$Tag[tag.ordinal()]) {
                    case 1:
                        SharedFolderAccessError sharedFolderAccessError = this.accessErrorValue;
                        SharedFolderAccessError sharedFolderAccessError2 = relinquishFolderMembershipError.accessErrorValue;
                        if (sharedFolderAccessError == sharedFolderAccessError2 || sharedFolderAccessError.equals(sharedFolderAccessError2)) {
                            return true;
                        }
                        break;
                    case 2:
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

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.accessErrorValue});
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

    public boolean isMounted() {
        return this._tag == Tag.MOUNTED;
    }

    public boolean isNoExplicitAccess() {
        return this._tag == Tag.NO_EXPLICIT_ACCESS;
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
