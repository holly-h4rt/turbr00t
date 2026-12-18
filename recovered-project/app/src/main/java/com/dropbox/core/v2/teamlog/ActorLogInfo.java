package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.AppLogInfo;
import com.dropbox.core.v2.teamlog.ResellerLogInfo;
import com.dropbox.core.v2.teamlog.UserLogInfo;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class ActorLogInfo {
    public static final ActorLogInfo ANONYMOUS = new ActorLogInfo().withTag(Tag.ANONYMOUS);
    public static final ActorLogInfo DROPBOX = new ActorLogInfo().withTag(Tag.DROPBOX);
    public static final ActorLogInfo OTHER = new ActorLogInfo().withTag(Tag.OTHER);
    private Tag _tag;
    private UserLogInfo adminValue;
    private AppLogInfo appValue;
    private ResellerLogInfo resellerValue;
    private UserLogInfo userValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.ActorLogInfo$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$ActorLogInfo$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$ActorLogInfo$Tag = iArr;
            try {
                iArr[Tag.ADMIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ActorLogInfo$Tag[Tag.ANONYMOUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ActorLogInfo$Tag[Tag.APP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ActorLogInfo$Tag[Tag.DROPBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ActorLogInfo$Tag[Tag.RESELLER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ActorLogInfo$Tag[Tag.USER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ActorLogInfo$Tag[Tag.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<ActorLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ActorLogInfo deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            ActorLogInfo actorLogInfo;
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
            if ("admin".equals(readTag)) {
                StoneSerializer.expectField("admin", f61Var);
                actorLogInfo = ActorLogInfo.admin(UserLogInfo.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("anonymous".equals(readTag)) {
                actorLogInfo = ActorLogInfo.ANONYMOUS;
            } else if ("app".equals(readTag)) {
                StoneSerializer.expectField("app", f61Var);
                actorLogInfo = ActorLogInfo.app(AppLogInfo.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("dropbox".equals(readTag)) {
                actorLogInfo = ActorLogInfo.DROPBOX;
            } else if ("reseller".equals(readTag)) {
                actorLogInfo = ActorLogInfo.reseller(ResellerLogInfo.Serializer.INSTANCE.deserialize(f61Var, true));
            } else if ("user".equals(readTag)) {
                StoneSerializer.expectField("user", f61Var);
                actorLogInfo = ActorLogInfo.user(UserLogInfo.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                actorLogInfo = ActorLogInfo.OTHER;
            }
            if (z) {
                return actorLogInfo;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return actorLogInfo;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000c. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ActorLogInfo actorLogInfo, w51 w51Var) {
            StoneSerializer stoneSerializer;
            Object obj;
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$ActorLogInfo$Tag[actorLogInfo.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("admin", w51Var);
                    w51Var.mo5803("admin");
                    stoneSerializer = UserLogInfo.Serializer.INSTANCE;
                    obj = actorLogInfo.adminValue;
                    stoneSerializer.serialize((StoneSerializer) obj, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    str = "anonymous";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    w51Var.mo5816();
                    writeTag("app", w51Var);
                    w51Var.mo5803("app");
                    stoneSerializer = AppLogInfo.Serializer.INSTANCE;
                    obj = actorLogInfo.appValue;
                    stoneSerializer.serialize((StoneSerializer) obj, w51Var);
                    w51Var.mo5798();
                    return;
                case 4:
                    str = "dropbox";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    w51Var.mo5816();
                    writeTag("reseller", w51Var);
                    ResellerLogInfo.Serializer.INSTANCE.serialize(actorLogInfo.resellerValue, w51Var, true);
                    w51Var.mo5798();
                    return;
                case 6:
                    w51Var.mo5816();
                    writeTag("user", w51Var);
                    w51Var.mo5803("user");
                    stoneSerializer = UserLogInfo.Serializer.INSTANCE;
                    obj = actorLogInfo.userValue;
                    stoneSerializer.serialize((StoneSerializer) obj, w51Var);
                    w51Var.mo5798();
                    return;
                default:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        ADMIN,
        ANONYMOUS,
        APP,
        DROPBOX,
        RESELLER,
        USER,
        OTHER
    }

    private ActorLogInfo() {
    }

    public static ActorLogInfo admin(UserLogInfo userLogInfo) {
        if (userLogInfo != null) {
            return new ActorLogInfo().withTagAndAdmin(Tag.ADMIN, userLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static ActorLogInfo app(AppLogInfo appLogInfo) {
        if (appLogInfo != null) {
            return new ActorLogInfo().withTagAndApp(Tag.APP, appLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static ActorLogInfo reseller(ResellerLogInfo resellerLogInfo) {
        if (resellerLogInfo != null) {
            return new ActorLogInfo().withTagAndReseller(Tag.RESELLER, resellerLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static ActorLogInfo user(UserLogInfo userLogInfo) {
        if (userLogInfo != null) {
            return new ActorLogInfo().withTagAndUser(Tag.USER, userLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ActorLogInfo withTag(Tag tag) {
        ActorLogInfo actorLogInfo = new ActorLogInfo();
        actorLogInfo._tag = tag;
        return actorLogInfo;
    }

    private ActorLogInfo withTagAndAdmin(Tag tag, UserLogInfo userLogInfo) {
        ActorLogInfo actorLogInfo = new ActorLogInfo();
        actorLogInfo._tag = tag;
        actorLogInfo.adminValue = userLogInfo;
        return actorLogInfo;
    }

    private ActorLogInfo withTagAndApp(Tag tag, AppLogInfo appLogInfo) {
        ActorLogInfo actorLogInfo = new ActorLogInfo();
        actorLogInfo._tag = tag;
        actorLogInfo.appValue = appLogInfo;
        return actorLogInfo;
    }

    private ActorLogInfo withTagAndReseller(Tag tag, ResellerLogInfo resellerLogInfo) {
        ActorLogInfo actorLogInfo = new ActorLogInfo();
        actorLogInfo._tag = tag;
        actorLogInfo.resellerValue = resellerLogInfo;
        return actorLogInfo;
    }

    private ActorLogInfo withTagAndUser(Tag tag, UserLogInfo userLogInfo) {
        ActorLogInfo actorLogInfo = new ActorLogInfo();
        actorLogInfo._tag = tag;
        actorLogInfo.userValue = userLogInfo;
        return actorLogInfo;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ActorLogInfo)) {
            ActorLogInfo actorLogInfo = (ActorLogInfo) obj;
            Tag tag = this._tag;
            if (tag == actorLogInfo._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$ActorLogInfo$Tag[tag.ordinal()]) {
                    case 1:
                        UserLogInfo userLogInfo = this.adminValue;
                        UserLogInfo userLogInfo2 = actorLogInfo.adminValue;
                        if (userLogInfo == userLogInfo2 || userLogInfo.equals(userLogInfo2)) {
                            return true;
                        }
                        break;
                    case 2:
                    case 4:
                    case 7:
                        return true;
                    case 3:
                        AppLogInfo appLogInfo = this.appValue;
                        AppLogInfo appLogInfo2 = actorLogInfo.appValue;
                        if (appLogInfo == appLogInfo2 || appLogInfo.equals(appLogInfo2)) {
                            return true;
                        }
                        break;
                    case 5:
                        ResellerLogInfo resellerLogInfo = this.resellerValue;
                        ResellerLogInfo resellerLogInfo2 = actorLogInfo.resellerValue;
                        if (resellerLogInfo == resellerLogInfo2 || resellerLogInfo.equals(resellerLogInfo2)) {
                            return true;
                        }
                        break;
                    case 6:
                        UserLogInfo userLogInfo3 = this.userValue;
                        UserLogInfo userLogInfo4 = actorLogInfo.userValue;
                        if (userLogInfo3 == userLogInfo4 || userLogInfo3.equals(userLogInfo4)) {
                            return true;
                        }
                        break;
                }
            }
        }
        return false;
    }

    public UserLogInfo getAdminValue() {
        Tag tag = this._tag;
        if (tag == Tag.ADMIN) {
            return this.adminValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ADMIN, but was Tag.");
        return null;
    }

    public AppLogInfo getAppValue() {
        Tag tag = this._tag;
        if (tag == Tag.APP) {
            return this.appValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.APP, but was Tag.");
        return null;
    }

    public ResellerLogInfo getResellerValue() {
        Tag tag = this._tag;
        if (tag == Tag.RESELLER) {
            return this.resellerValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.RESELLER, but was Tag.");
        return null;
    }

    public UserLogInfo getUserValue() {
        Tag tag = this._tag;
        if (tag == Tag.USER) {
            return this.userValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.USER, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.adminValue, this.appValue, this.resellerValue, this.userValue});
    }

    public boolean isAdmin() {
        return this._tag == Tag.ADMIN;
    }

    public boolean isAnonymous() {
        return this._tag == Tag.ANONYMOUS;
    }

    public boolean isApp() {
        return this._tag == Tag.APP;
    }

    public boolean isDropbox() {
        return this._tag == Tag.DROPBOX;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isReseller() {
        return this._tag == Tag.RESELLER;
    }

    public boolean isUser() {
        return this._tag == Tag.USER;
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
