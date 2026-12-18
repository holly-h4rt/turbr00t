package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public enum FolderAction {
    CHANGE_OPTIONS,
    DISABLE_VIEWER_INFO,
    EDIT_CONTENTS,
    ENABLE_VIEWER_INFO,
    INVITE_EDITOR,
    INVITE_VIEWER,
    INVITE_VIEWER_NO_COMMENT,
    RELINQUISH_MEMBERSHIP,
    UNMOUNT,
    UNSHARE,
    LEAVE_A_COPY,
    SHARE_LINK,
    CREATE_LINK,
    SET_ACCESS_INHERITANCE,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.FolderAction$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$FolderAction;

        static {
            int[] iArr = new int[FolderAction.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$FolderAction = iArr;
            try {
                iArr[FolderAction.CHANGE_OPTIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.DISABLE_VIEWER_INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.EDIT_CONTENTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.ENABLE_VIEWER_INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.INVITE_EDITOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.INVITE_VIEWER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.INVITE_VIEWER_NO_COMMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.RELINQUISH_MEMBERSHIP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.UNMOUNT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.UNSHARE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.LEAVE_A_COPY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.SHARE_LINK.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.CREATE_LINK.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FolderAction[FolderAction.SET_ACCESS_INHERITANCE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<FolderAction> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public FolderAction deserialize(f61 f61Var) {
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
            FolderAction folderAction = "change_options".equals(readTag) ? FolderAction.CHANGE_OPTIONS : "disable_viewer_info".equals(readTag) ? FolderAction.DISABLE_VIEWER_INFO : "edit_contents".equals(readTag) ? FolderAction.EDIT_CONTENTS : "enable_viewer_info".equals(readTag) ? FolderAction.ENABLE_VIEWER_INFO : "invite_editor".equals(readTag) ? FolderAction.INVITE_EDITOR : "invite_viewer".equals(readTag) ? FolderAction.INVITE_VIEWER : "invite_viewer_no_comment".equals(readTag) ? FolderAction.INVITE_VIEWER_NO_COMMENT : "relinquish_membership".equals(readTag) ? FolderAction.RELINQUISH_MEMBERSHIP : "unmount".equals(readTag) ? FolderAction.UNMOUNT : "unshare".equals(readTag) ? FolderAction.UNSHARE : "leave_a_copy".equals(readTag) ? FolderAction.LEAVE_A_COPY : "share_link".equals(readTag) ? FolderAction.SHARE_LINK : "create_link".equals(readTag) ? FolderAction.CREATE_LINK : "set_access_inheritance".equals(readTag) ? FolderAction.SET_ACCESS_INHERITANCE : FolderAction.OTHER;
            if (z) {
                return folderAction;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return folderAction;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(FolderAction folderAction, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$FolderAction[folderAction.ordinal()]) {
                case 1:
                    str = "change_options";
                    break;
                case 2:
                    str = "disable_viewer_info";
                    break;
                case 3:
                    str = "edit_contents";
                    break;
                case 4:
                    str = "enable_viewer_info";
                    break;
                case 5:
                    str = "invite_editor";
                    break;
                case 6:
                    str = "invite_viewer";
                    break;
                case 7:
                    str = "invite_viewer_no_comment";
                    break;
                case 8:
                    str = "relinquish_membership";
                    break;
                case 9:
                    str = "unmount";
                    break;
                case 10:
                    str = "unshare";
                    break;
                case 11:
                    str = "leave_a_copy";
                    break;
                case 12:
                    str = "share_link";
                    break;
                case 13:
                    str = "create_link";
                    break;
                case 14:
                    str = "set_access_inheritance";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
