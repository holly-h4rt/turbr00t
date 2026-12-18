package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.SharedFolderMetadata;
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
public final class SharePathError {
    private Tag _tag;
    private SharedFolderMetadata alreadySharedValue;
    public static final SharePathError IS_FILE = new SharePathError().withTag(Tag.IS_FILE);
    public static final SharePathError INSIDE_SHARED_FOLDER = new SharePathError().withTag(Tag.INSIDE_SHARED_FOLDER);
    public static final SharePathError CONTAINS_SHARED_FOLDER = new SharePathError().withTag(Tag.CONTAINS_SHARED_FOLDER);
    public static final SharePathError CONTAINS_APP_FOLDER = new SharePathError().withTag(Tag.CONTAINS_APP_FOLDER);
    public static final SharePathError CONTAINS_TEAM_FOLDER = new SharePathError().withTag(Tag.CONTAINS_TEAM_FOLDER);
    public static final SharePathError IS_APP_FOLDER = new SharePathError().withTag(Tag.IS_APP_FOLDER);
    public static final SharePathError INSIDE_APP_FOLDER = new SharePathError().withTag(Tag.INSIDE_APP_FOLDER);
    public static final SharePathError IS_PUBLIC_FOLDER = new SharePathError().withTag(Tag.IS_PUBLIC_FOLDER);
    public static final SharePathError INSIDE_PUBLIC_FOLDER = new SharePathError().withTag(Tag.INSIDE_PUBLIC_FOLDER);
    public static final SharePathError INVALID_PATH = new SharePathError().withTag(Tag.INVALID_PATH);
    public static final SharePathError IS_OSX_PACKAGE = new SharePathError().withTag(Tag.IS_OSX_PACKAGE);
    public static final SharePathError INSIDE_OSX_PACKAGE = new SharePathError().withTag(Tag.INSIDE_OSX_PACKAGE);
    public static final SharePathError IS_VAULT = new SharePathError().withTag(Tag.IS_VAULT);
    public static final SharePathError IS_VAULT_LOCKED = new SharePathError().withTag(Tag.IS_VAULT_LOCKED);
    public static final SharePathError IS_FAMILY = new SharePathError().withTag(Tag.IS_FAMILY);
    public static final SharePathError OTHER = new SharePathError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.SharePathError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag = iArr;
            try {
                iArr[Tag.IS_FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.INSIDE_SHARED_FOLDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.CONTAINS_SHARED_FOLDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.CONTAINS_APP_FOLDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.CONTAINS_TEAM_FOLDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.IS_APP_FOLDER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.INSIDE_APP_FOLDER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.IS_PUBLIC_FOLDER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.INSIDE_PUBLIC_FOLDER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.ALREADY_SHARED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.INVALID_PATH.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.IS_OSX_PACKAGE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.INSIDE_OSX_PACKAGE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.IS_VAULT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.IS_VAULT_LOCKED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.IS_FAMILY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[Tag.OTHER.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SharePathError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SharePathError deserialize(f61 f61Var) {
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
            SharePathError alreadyShared = "is_file".equals(readTag) ? SharePathError.IS_FILE : "inside_shared_folder".equals(readTag) ? SharePathError.INSIDE_SHARED_FOLDER : "contains_shared_folder".equals(readTag) ? SharePathError.CONTAINS_SHARED_FOLDER : "contains_app_folder".equals(readTag) ? SharePathError.CONTAINS_APP_FOLDER : "contains_team_folder".equals(readTag) ? SharePathError.CONTAINS_TEAM_FOLDER : "is_app_folder".equals(readTag) ? SharePathError.IS_APP_FOLDER : "inside_app_folder".equals(readTag) ? SharePathError.INSIDE_APP_FOLDER : "is_public_folder".equals(readTag) ? SharePathError.IS_PUBLIC_FOLDER : "inside_public_folder".equals(readTag) ? SharePathError.INSIDE_PUBLIC_FOLDER : "already_shared".equals(readTag) ? SharePathError.alreadyShared(SharedFolderMetadata.Serializer.INSTANCE.deserialize(f61Var, true)) : "invalid_path".equals(readTag) ? SharePathError.INVALID_PATH : "is_osx_package".equals(readTag) ? SharePathError.IS_OSX_PACKAGE : "inside_osx_package".equals(readTag) ? SharePathError.INSIDE_OSX_PACKAGE : "is_vault".equals(readTag) ? SharePathError.IS_VAULT : "is_vault_locked".equals(readTag) ? SharePathError.IS_VAULT_LOCKED : "is_family".equals(readTag) ? SharePathError.IS_FAMILY : SharePathError.OTHER;
            if (z) {
                return alreadyShared;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return alreadyShared;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000c. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SharePathError sharePathError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[sharePathError.tag().ordinal()]) {
                case 1:
                    str = "is_file";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "inside_shared_folder";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "contains_shared_folder";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "contains_app_folder";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "contains_team_folder";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "is_app_folder";
                    w51Var.mo5811(str);
                    return;
                case 7:
                    str = "inside_app_folder";
                    w51Var.mo5811(str);
                    return;
                case 8:
                    str = "is_public_folder";
                    w51Var.mo5811(str);
                    return;
                case 9:
                    str = "inside_public_folder";
                    w51Var.mo5811(str);
                    return;
                case 10:
                    w51Var.mo5816();
                    writeTag("already_shared", w51Var);
                    SharedFolderMetadata.Serializer.INSTANCE.serialize(sharePathError.alreadySharedValue, w51Var, true);
                    w51Var.mo5798();
                    return;
                case 11:
                    str = "invalid_path";
                    w51Var.mo5811(str);
                    return;
                case 12:
                    str = "is_osx_package";
                    w51Var.mo5811(str);
                    return;
                case 13:
                    str = "inside_osx_package";
                    w51Var.mo5811(str);
                    return;
                case 14:
                    str = "is_vault";
                    w51Var.mo5811(str);
                    return;
                case 15:
                    str = "is_vault_locked";
                    w51Var.mo5811(str);
                    return;
                case 16:
                    str = "is_family";
                    w51Var.mo5811(str);
                    return;
                default:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        IS_FILE,
        INSIDE_SHARED_FOLDER,
        CONTAINS_SHARED_FOLDER,
        CONTAINS_APP_FOLDER,
        CONTAINS_TEAM_FOLDER,
        IS_APP_FOLDER,
        INSIDE_APP_FOLDER,
        IS_PUBLIC_FOLDER,
        INSIDE_PUBLIC_FOLDER,
        ALREADY_SHARED,
        INVALID_PATH,
        IS_OSX_PACKAGE,
        INSIDE_OSX_PACKAGE,
        IS_VAULT,
        IS_VAULT_LOCKED,
        IS_FAMILY,
        OTHER
    }

    private SharePathError() {
    }

    public static SharePathError alreadyShared(SharedFolderMetadata sharedFolderMetadata) {
        if (sharedFolderMetadata != null) {
            return new SharePathError().withTagAndAlreadyShared(Tag.ALREADY_SHARED, sharedFolderMetadata);
        }
        jk.m6316("Value is null");
        return null;
    }

    private SharePathError withTag(Tag tag) {
        SharePathError sharePathError = new SharePathError();
        sharePathError._tag = tag;
        return sharePathError;
    }

    private SharePathError withTagAndAlreadyShared(Tag tag, SharedFolderMetadata sharedFolderMetadata) {
        SharePathError sharePathError = new SharePathError();
        sharePathError._tag = tag;
        sharePathError.alreadySharedValue = sharedFolderMetadata;
        return sharePathError;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof SharePathError)) {
            SharePathError sharePathError = (SharePathError) obj;
            Tag tag = this._tag;
            if (tag == sharePathError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$SharePathError$Tag[tag.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                        return true;
                    case 10:
                        SharedFolderMetadata sharedFolderMetadata = this.alreadySharedValue;
                        SharedFolderMetadata sharedFolderMetadata2 = sharePathError.alreadySharedValue;
                        if (sharedFolderMetadata == sharedFolderMetadata2 || sharedFolderMetadata.equals(sharedFolderMetadata2)) {
                            return true;
                        }
                        break;
                    default:
                        return false;
                }
            }
        }
        return false;
    }

    public SharedFolderMetadata getAlreadySharedValue() {
        Tag tag = this._tag;
        if (tag == Tag.ALREADY_SHARED) {
            return this.alreadySharedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ALREADY_SHARED, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.alreadySharedValue});
    }

    public boolean isAlreadyShared() {
        return this._tag == Tag.ALREADY_SHARED;
    }

    public boolean isContainsAppFolder() {
        return this._tag == Tag.CONTAINS_APP_FOLDER;
    }

    public boolean isContainsSharedFolder() {
        return this._tag == Tag.CONTAINS_SHARED_FOLDER;
    }

    public boolean isContainsTeamFolder() {
        return this._tag == Tag.CONTAINS_TEAM_FOLDER;
    }

    public boolean isInsideAppFolder() {
        return this._tag == Tag.INSIDE_APP_FOLDER;
    }

    public boolean isInsideOsxPackage() {
        return this._tag == Tag.INSIDE_OSX_PACKAGE;
    }

    public boolean isInsidePublicFolder() {
        return this._tag == Tag.INSIDE_PUBLIC_FOLDER;
    }

    public boolean isInsideSharedFolder() {
        return this._tag == Tag.INSIDE_SHARED_FOLDER;
    }

    public boolean isInvalidPath() {
        return this._tag == Tag.INVALID_PATH;
    }

    public boolean isIsAppFolder() {
        return this._tag == Tag.IS_APP_FOLDER;
    }

    public boolean isIsFamily() {
        return this._tag == Tag.IS_FAMILY;
    }

    public boolean isIsFile() {
        return this._tag == Tag.IS_FILE;
    }

    public boolean isIsOsxPackage() {
        return this._tag == Tag.IS_OSX_PACKAGE;
    }

    public boolean isIsPublicFolder() {
        return this._tag == Tag.IS_PUBLIC_FOLDER;
    }

    public boolean isIsVault() {
        return this._tag == Tag.IS_VAULT;
    }

    public boolean isIsVaultLocked() {
        return this._tag == Tag.IS_VAULT_LOCKED;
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
