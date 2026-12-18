package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.InsufficientQuotaAmounts;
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
public final class MountFolderError {
    private Tag _tag;
    private SharedFolderAccessError accessErrorValue;
    private InsufficientQuotaAmounts insufficientQuotaValue;
    public static final MountFolderError INSIDE_SHARED_FOLDER = new MountFolderError().withTag(Tag.INSIDE_SHARED_FOLDER);
    public static final MountFolderError ALREADY_MOUNTED = new MountFolderError().withTag(Tag.ALREADY_MOUNTED);
    public static final MountFolderError NO_PERMISSION = new MountFolderError().withTag(Tag.NO_PERMISSION);
    public static final MountFolderError NOT_MOUNTABLE = new MountFolderError().withTag(Tag.NOT_MOUNTABLE);
    public static final MountFolderError OTHER = new MountFolderError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.MountFolderError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$MountFolderError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$MountFolderError$Tag = iArr;
            try {
                iArr[Tag.ACCESS_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$MountFolderError$Tag[Tag.INSIDE_SHARED_FOLDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$MountFolderError$Tag[Tag.INSUFFICIENT_QUOTA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$MountFolderError$Tag[Tag.ALREADY_MOUNTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$MountFolderError$Tag[Tag.NO_PERMISSION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$MountFolderError$Tag[Tag.NOT_MOUNTABLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$MountFolderError$Tag[Tag.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MountFolderError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MountFolderError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            MountFolderError insufficientQuota;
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
                insufficientQuota = MountFolderError.accessError(SharedFolderAccessError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                insufficientQuota = "inside_shared_folder".equals(readTag) ? MountFolderError.INSIDE_SHARED_FOLDER : "insufficient_quota".equals(readTag) ? MountFolderError.insufficientQuota(InsufficientQuotaAmounts.Serializer.INSTANCE.deserialize(f61Var, true)) : "already_mounted".equals(readTag) ? MountFolderError.ALREADY_MOUNTED : "no_permission".equals(readTag) ? MountFolderError.NO_PERMISSION : "not_mountable".equals(readTag) ? MountFolderError.NOT_MOUNTABLE : MountFolderError.OTHER;
            }
            if (z) {
                return insufficientQuota;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return insufficientQuota;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MountFolderError mountFolderError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$MountFolderError$Tag[mountFolderError.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("access_error", w51Var);
                    w51Var.mo5803("access_error");
                    SharedFolderAccessError.Serializer.INSTANCE.serialize(mountFolderError.accessErrorValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    str = "inside_shared_folder";
                    break;
                case 3:
                    w51Var.mo5816();
                    writeTag("insufficient_quota", w51Var);
                    InsufficientQuotaAmounts.Serializer.INSTANCE.serialize(mountFolderError.insufficientQuotaValue, w51Var, true);
                    w51Var.mo5798();
                    return;
                case 4:
                    str = "already_mounted";
                    break;
                case 5:
                    str = "no_permission";
                    break;
                case 6:
                    str = "not_mountable";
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
        INSIDE_SHARED_FOLDER,
        INSUFFICIENT_QUOTA,
        ALREADY_MOUNTED,
        NO_PERMISSION,
        NOT_MOUNTABLE,
        OTHER
    }

    private MountFolderError() {
    }

    public static MountFolderError accessError(SharedFolderAccessError sharedFolderAccessError) {
        if (sharedFolderAccessError != null) {
            return new MountFolderError().withTagAndAccessError(Tag.ACCESS_ERROR, sharedFolderAccessError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static MountFolderError insufficientQuota(InsufficientQuotaAmounts insufficientQuotaAmounts) {
        if (insufficientQuotaAmounts != null) {
            return new MountFolderError().withTagAndInsufficientQuota(Tag.INSUFFICIENT_QUOTA, insufficientQuotaAmounts);
        }
        jk.m6316("Value is null");
        return null;
    }

    private MountFolderError withTag(Tag tag) {
        MountFolderError mountFolderError = new MountFolderError();
        mountFolderError._tag = tag;
        return mountFolderError;
    }

    private MountFolderError withTagAndAccessError(Tag tag, SharedFolderAccessError sharedFolderAccessError) {
        MountFolderError mountFolderError = new MountFolderError();
        mountFolderError._tag = tag;
        mountFolderError.accessErrorValue = sharedFolderAccessError;
        return mountFolderError;
    }

    private MountFolderError withTagAndInsufficientQuota(Tag tag, InsufficientQuotaAmounts insufficientQuotaAmounts) {
        MountFolderError mountFolderError = new MountFolderError();
        mountFolderError._tag = tag;
        mountFolderError.insufficientQuotaValue = insufficientQuotaAmounts;
        return mountFolderError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof MountFolderError)) {
            MountFolderError mountFolderError = (MountFolderError) obj;
            Tag tag = this._tag;
            if (tag == mountFolderError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$MountFolderError$Tag[tag.ordinal()]) {
                    case 1:
                        SharedFolderAccessError sharedFolderAccessError = this.accessErrorValue;
                        SharedFolderAccessError sharedFolderAccessError2 = mountFolderError.accessErrorValue;
                        if (sharedFolderAccessError == sharedFolderAccessError2 || sharedFolderAccessError.equals(sharedFolderAccessError2)) {
                            return true;
                        }
                        break;
                    case 2:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    case 3:
                        InsufficientQuotaAmounts insufficientQuotaAmounts = this.insufficientQuotaValue;
                        InsufficientQuotaAmounts insufficientQuotaAmounts2 = mountFolderError.insufficientQuotaValue;
                        if (insufficientQuotaAmounts == insufficientQuotaAmounts2 || insufficientQuotaAmounts.equals(insufficientQuotaAmounts2)) {
                            return true;
                        }
                        break;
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

    public InsufficientQuotaAmounts getInsufficientQuotaValue() {
        Tag tag = this._tag;
        if (tag == Tag.INSUFFICIENT_QUOTA) {
            return this.insufficientQuotaValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.INSUFFICIENT_QUOTA, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.accessErrorValue, this.insufficientQuotaValue});
    }

    public boolean isAccessError() {
        return this._tag == Tag.ACCESS_ERROR;
    }

    public boolean isAlreadyMounted() {
        return this._tag == Tag.ALREADY_MOUNTED;
    }

    public boolean isInsideSharedFolder() {
        return this._tag == Tag.INSIDE_SHARED_FOLDER;
    }

    public boolean isInsufficientQuota() {
        return this._tag == Tag.INSUFFICIENT_QUOTA;
    }

    public boolean isNoPermission() {
        return this._tag == Tag.NO_PERMISSION;
    }

    public boolean isNotMountable() {
        return this._tag == Tag.NOT_MOUNTABLE;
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
