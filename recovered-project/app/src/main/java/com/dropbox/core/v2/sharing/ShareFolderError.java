package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.SharePathError;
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
public final class ShareFolderError {
    private Tag _tag;
    private SharePathError badPathValue;
    public static final ShareFolderError EMAIL_UNVERIFIED = new ShareFolderError().withTag(Tag.EMAIL_UNVERIFIED);
    public static final ShareFolderError TEAM_POLICY_DISALLOWS_MEMBER_POLICY = new ShareFolderError().withTag(Tag.TEAM_POLICY_DISALLOWS_MEMBER_POLICY);
    public static final ShareFolderError DISALLOWED_SHARED_LINK_POLICY = new ShareFolderError().withTag(Tag.DISALLOWED_SHARED_LINK_POLICY);
    public static final ShareFolderError OTHER = new ShareFolderError().withTag(Tag.OTHER);
    public static final ShareFolderError NO_PERMISSION = new ShareFolderError().withTag(Tag.NO_PERMISSION);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.ShareFolderError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$ShareFolderError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$ShareFolderError$Tag = iArr;
            try {
                iArr[Tag.EMAIL_UNVERIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ShareFolderError$Tag[Tag.BAD_PATH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ShareFolderError$Tag[Tag.TEAM_POLICY_DISALLOWS_MEMBER_POLICY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ShareFolderError$Tag[Tag.DISALLOWED_SHARED_LINK_POLICY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ShareFolderError$Tag[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ShareFolderError$Tag[Tag.NO_PERMISSION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ShareFolderError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ShareFolderError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            ShareFolderError shareFolderError;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag != null) {
                if ("email_unverified".equals(readTag)) {
                    shareFolderError = ShareFolderError.EMAIL_UNVERIFIED;
                } else if ("bad_path".equals(readTag)) {
                    StoneSerializer.expectField("bad_path", f61Var);
                    shareFolderError = ShareFolderError.badPath(SharePathError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("team_policy_disallows_member_policy".equals(readTag)) {
                    shareFolderError = ShareFolderError.TEAM_POLICY_DISALLOWS_MEMBER_POLICY;
                } else if ("disallowed_shared_link_policy".equals(readTag)) {
                    shareFolderError = ShareFolderError.DISALLOWED_SHARED_LINK_POLICY;
                } else if ("other".equals(readTag)) {
                    shareFolderError = ShareFolderError.OTHER;
                } else if ("no_permission".equals(readTag)) {
                    shareFolderError = ShareFolderError.NO_PERMISSION;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return shareFolderError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return shareFolderError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000c. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ShareFolderError shareFolderError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$ShareFolderError$Tag[shareFolderError.tag().ordinal()]) {
                case 1:
                    str = "email_unverified";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    w51Var.mo5816();
                    writeTag("bad_path", w51Var);
                    w51Var.mo5803("bad_path");
                    SharePathError.Serializer.INSTANCE.serialize(shareFolderError.badPathValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 3:
                    str = "team_policy_disallows_member_policy";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "disallowed_shared_link_policy";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "no_permission";
                    w51Var.mo5811(str);
                    return;
                default:
                    ab2.m3406(shareFolderError.tag(), "Unrecognized tag: ");
                    return;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        EMAIL_UNVERIFIED,
        BAD_PATH,
        TEAM_POLICY_DISALLOWS_MEMBER_POLICY,
        DISALLOWED_SHARED_LINK_POLICY,
        OTHER,
        NO_PERMISSION
    }

    private ShareFolderError() {
    }

    public static ShareFolderError badPath(SharePathError sharePathError) {
        if (sharePathError != null) {
            return new ShareFolderError().withTagAndBadPath(Tag.BAD_PATH, sharePathError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ShareFolderError withTag(Tag tag) {
        ShareFolderError shareFolderError = new ShareFolderError();
        shareFolderError._tag = tag;
        return shareFolderError;
    }

    private ShareFolderError withTagAndBadPath(Tag tag, SharePathError sharePathError) {
        ShareFolderError shareFolderError = new ShareFolderError();
        shareFolderError._tag = tag;
        shareFolderError.badPathValue = sharePathError;
        return shareFolderError;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ShareFolderError)) {
            ShareFolderError shareFolderError = (ShareFolderError) obj;
            Tag tag = this._tag;
            if (tag == shareFolderError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$ShareFolderError$Tag[tag.ordinal()]) {
                    case 1:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    case 2:
                        SharePathError sharePathError = this.badPathValue;
                        SharePathError sharePathError2 = shareFolderError.badPathValue;
                        if (sharePathError == sharePathError2 || sharePathError.equals(sharePathError2)) {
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

    public SharePathError getBadPathValue() {
        Tag tag = this._tag;
        if (tag == Tag.BAD_PATH) {
            return this.badPathValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.BAD_PATH, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.badPathValue});
    }

    public boolean isBadPath() {
        return this._tag == Tag.BAD_PATH;
    }

    public boolean isDisallowedSharedLinkPolicy() {
        return this._tag == Tag.DISALLOWED_SHARED_LINK_POLICY;
    }

    public boolean isEmailUnverified() {
        return this._tag == Tag.EMAIL_UNVERIFIED;
    }

    public boolean isNoPermission() {
        return this._tag == Tag.NO_PERMISSION;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isTeamPolicyDisallowsMemberPolicy() {
        return this._tag == Tag.TEAM_POLICY_DISALLOWS_MEMBER_POLICY;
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
