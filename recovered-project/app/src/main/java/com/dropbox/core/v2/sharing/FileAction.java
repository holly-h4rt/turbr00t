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
public enum FileAction {
    DISABLE_VIEWER_INFO,
    EDIT_CONTENTS,
    ENABLE_VIEWER_INFO,
    INVITE_VIEWER,
    INVITE_VIEWER_NO_COMMENT,
    INVITE_EDITOR,
    UNSHARE,
    RELINQUISH_MEMBERSHIP,
    SHARE_LINK,
    CREATE_LINK,
    CREATE_VIEW_LINK,
    CREATE_EDIT_LINK,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.FileAction$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$FileAction;

        static {
            int[] iArr = new int[FileAction.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$FileAction = iArr;
            try {
                iArr[FileAction.DISABLE_VIEWER_INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileAction[FileAction.EDIT_CONTENTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileAction[FileAction.ENABLE_VIEWER_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileAction[FileAction.INVITE_VIEWER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileAction[FileAction.INVITE_VIEWER_NO_COMMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileAction[FileAction.INVITE_EDITOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileAction[FileAction.UNSHARE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileAction[FileAction.RELINQUISH_MEMBERSHIP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileAction[FileAction.SHARE_LINK.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileAction[FileAction.CREATE_LINK.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileAction[FileAction.CREATE_VIEW_LINK.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$FileAction[FileAction.CREATE_EDIT_LINK.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<FileAction> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public FileAction deserialize(f61 f61Var) {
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
            FileAction fileAction = "disable_viewer_info".equals(readTag) ? FileAction.DISABLE_VIEWER_INFO : "edit_contents".equals(readTag) ? FileAction.EDIT_CONTENTS : "enable_viewer_info".equals(readTag) ? FileAction.ENABLE_VIEWER_INFO : "invite_viewer".equals(readTag) ? FileAction.INVITE_VIEWER : "invite_viewer_no_comment".equals(readTag) ? FileAction.INVITE_VIEWER_NO_COMMENT : "invite_editor".equals(readTag) ? FileAction.INVITE_EDITOR : "unshare".equals(readTag) ? FileAction.UNSHARE : "relinquish_membership".equals(readTag) ? FileAction.RELINQUISH_MEMBERSHIP : "share_link".equals(readTag) ? FileAction.SHARE_LINK : "create_link".equals(readTag) ? FileAction.CREATE_LINK : "create_view_link".equals(readTag) ? FileAction.CREATE_VIEW_LINK : "create_edit_link".equals(readTag) ? FileAction.CREATE_EDIT_LINK : FileAction.OTHER;
            if (z) {
                return fileAction;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return fileAction;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(FileAction fileAction, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$FileAction[fileAction.ordinal()]) {
                case 1:
                    str = "disable_viewer_info";
                    break;
                case 2:
                    str = "edit_contents";
                    break;
                case 3:
                    str = "enable_viewer_info";
                    break;
                case 4:
                    str = "invite_viewer";
                    break;
                case 5:
                    str = "invite_viewer_no_comment";
                    break;
                case 6:
                    str = "invite_editor";
                    break;
                case 7:
                    str = "unshare";
                    break;
                case 8:
                    str = "relinquish_membership";
                    break;
                case 9:
                    str = "share_link";
                    break;
                case 10:
                    str = "create_link";
                    break;
                case 11:
                    str = "create_view_link";
                    break;
                case 12:
                    str = "create_edit_link";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
