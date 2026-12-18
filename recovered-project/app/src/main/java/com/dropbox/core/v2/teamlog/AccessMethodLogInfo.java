package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.ApiSessionLogInfo;
import com.dropbox.core.v2.teamlog.SessionLogInfo;
import com.dropbox.core.v2.teamlog.WebSessionLogInfo;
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
public final class AccessMethodLogInfo {
    public static final AccessMethodLogInfo OTHER = new AccessMethodLogInfo().withTag(Tag.OTHER);
    private Tag _tag;
    private WebSessionLogInfo adminConsoleValue;
    private ApiSessionLogInfo apiValue;
    private WebSessionLogInfo contentManagerValue;
    private SessionLogInfo endUserValue;
    private WebSessionLogInfo enterpriseConsoleValue;
    private WebSessionLogInfo signInAsValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.AccessMethodLogInfo$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$AccessMethodLogInfo$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$AccessMethodLogInfo$Tag = iArr;
            try {
                iArr[Tag.ADMIN_CONSOLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AccessMethodLogInfo$Tag[Tag.API.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AccessMethodLogInfo$Tag[Tag.CONTENT_MANAGER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AccessMethodLogInfo$Tag[Tag.END_USER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AccessMethodLogInfo$Tag[Tag.ENTERPRISE_CONSOLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AccessMethodLogInfo$Tag[Tag.SIGN_IN_AS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AccessMethodLogInfo$Tag[Tag.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<AccessMethodLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AccessMethodLogInfo deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            AccessMethodLogInfo enterpriseConsole;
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
            if ("admin_console".equals(readTag)) {
                enterpriseConsole = AccessMethodLogInfo.adminConsole(WebSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true));
            } else if ("api".equals(readTag)) {
                enterpriseConsole = AccessMethodLogInfo.api(ApiSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true));
            } else if ("content_manager".equals(readTag)) {
                enterpriseConsole = AccessMethodLogInfo.contentManager(WebSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true));
            } else if ("end_user".equals(readTag)) {
                StoneSerializer.expectField("end_user", f61Var);
                enterpriseConsole = AccessMethodLogInfo.endUser(SessionLogInfo.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                enterpriseConsole = "enterprise_console".equals(readTag) ? AccessMethodLogInfo.enterpriseConsole(WebSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : "sign_in_as".equals(readTag) ? AccessMethodLogInfo.signInAs(WebSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : AccessMethodLogInfo.OTHER;
            }
            if (z) {
                return enterpriseConsole;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return enterpriseConsole;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AccessMethodLogInfo accessMethodLogInfo, w51 w51Var) {
            WebSessionLogInfo.Serializer serializer;
            WebSessionLogInfo webSessionLogInfo;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$AccessMethodLogInfo$Tag[accessMethodLogInfo.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("admin_console", w51Var);
                    serializer = WebSessionLogInfo.Serializer.INSTANCE;
                    webSessionLogInfo = accessMethodLogInfo.adminConsoleValue;
                    break;
                case 2:
                    w51Var.mo5816();
                    writeTag("api", w51Var);
                    ApiSessionLogInfo.Serializer.INSTANCE.serialize(accessMethodLogInfo.apiValue, w51Var, true);
                    w51Var.mo5798();
                case 3:
                    w51Var.mo5816();
                    writeTag("content_manager", w51Var);
                    serializer = WebSessionLogInfo.Serializer.INSTANCE;
                    webSessionLogInfo = accessMethodLogInfo.contentManagerValue;
                    break;
                case 4:
                    w51Var.mo5816();
                    writeTag("end_user", w51Var);
                    w51Var.mo5803("end_user");
                    SessionLogInfo.Serializer.INSTANCE.serialize((SessionLogInfo.Serializer) accessMethodLogInfo.endUserValue, w51Var);
                    w51Var.mo5798();
                case 5:
                    w51Var.mo5816();
                    writeTag("enterprise_console", w51Var);
                    serializer = WebSessionLogInfo.Serializer.INSTANCE;
                    webSessionLogInfo = accessMethodLogInfo.enterpriseConsoleValue;
                    break;
                case 6:
                    w51Var.mo5816();
                    writeTag("sign_in_as", w51Var);
                    serializer = WebSessionLogInfo.Serializer.INSTANCE;
                    webSessionLogInfo = accessMethodLogInfo.signInAsValue;
                    break;
                default:
                    w51Var.mo5811("other");
                    return;
            }
            serializer.serialize(webSessionLogInfo, w51Var, true);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        ADMIN_CONSOLE,
        API,
        CONTENT_MANAGER,
        END_USER,
        ENTERPRISE_CONSOLE,
        SIGN_IN_AS,
        OTHER
    }

    private AccessMethodLogInfo() {
    }

    public static AccessMethodLogInfo adminConsole(WebSessionLogInfo webSessionLogInfo) {
        if (webSessionLogInfo != null) {
            return new AccessMethodLogInfo().withTagAndAdminConsole(Tag.ADMIN_CONSOLE, webSessionLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static AccessMethodLogInfo api(ApiSessionLogInfo apiSessionLogInfo) {
        if (apiSessionLogInfo != null) {
            return new AccessMethodLogInfo().withTagAndApi(Tag.API, apiSessionLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static AccessMethodLogInfo contentManager(WebSessionLogInfo webSessionLogInfo) {
        if (webSessionLogInfo != null) {
            return new AccessMethodLogInfo().withTagAndContentManager(Tag.CONTENT_MANAGER, webSessionLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static AccessMethodLogInfo endUser(SessionLogInfo sessionLogInfo) {
        if (sessionLogInfo != null) {
            return new AccessMethodLogInfo().withTagAndEndUser(Tag.END_USER, sessionLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static AccessMethodLogInfo enterpriseConsole(WebSessionLogInfo webSessionLogInfo) {
        if (webSessionLogInfo != null) {
            return new AccessMethodLogInfo().withTagAndEnterpriseConsole(Tag.ENTERPRISE_CONSOLE, webSessionLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static AccessMethodLogInfo signInAs(WebSessionLogInfo webSessionLogInfo) {
        if (webSessionLogInfo != null) {
            return new AccessMethodLogInfo().withTagAndSignInAs(Tag.SIGN_IN_AS, webSessionLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    private AccessMethodLogInfo withTag(Tag tag) {
        AccessMethodLogInfo accessMethodLogInfo = new AccessMethodLogInfo();
        accessMethodLogInfo._tag = tag;
        return accessMethodLogInfo;
    }

    private AccessMethodLogInfo withTagAndAdminConsole(Tag tag, WebSessionLogInfo webSessionLogInfo) {
        AccessMethodLogInfo accessMethodLogInfo = new AccessMethodLogInfo();
        accessMethodLogInfo._tag = tag;
        accessMethodLogInfo.adminConsoleValue = webSessionLogInfo;
        return accessMethodLogInfo;
    }

    private AccessMethodLogInfo withTagAndApi(Tag tag, ApiSessionLogInfo apiSessionLogInfo) {
        AccessMethodLogInfo accessMethodLogInfo = new AccessMethodLogInfo();
        accessMethodLogInfo._tag = tag;
        accessMethodLogInfo.apiValue = apiSessionLogInfo;
        return accessMethodLogInfo;
    }

    private AccessMethodLogInfo withTagAndContentManager(Tag tag, WebSessionLogInfo webSessionLogInfo) {
        AccessMethodLogInfo accessMethodLogInfo = new AccessMethodLogInfo();
        accessMethodLogInfo._tag = tag;
        accessMethodLogInfo.contentManagerValue = webSessionLogInfo;
        return accessMethodLogInfo;
    }

    private AccessMethodLogInfo withTagAndEndUser(Tag tag, SessionLogInfo sessionLogInfo) {
        AccessMethodLogInfo accessMethodLogInfo = new AccessMethodLogInfo();
        accessMethodLogInfo._tag = tag;
        accessMethodLogInfo.endUserValue = sessionLogInfo;
        return accessMethodLogInfo;
    }

    private AccessMethodLogInfo withTagAndEnterpriseConsole(Tag tag, WebSessionLogInfo webSessionLogInfo) {
        AccessMethodLogInfo accessMethodLogInfo = new AccessMethodLogInfo();
        accessMethodLogInfo._tag = tag;
        accessMethodLogInfo.enterpriseConsoleValue = webSessionLogInfo;
        return accessMethodLogInfo;
    }

    private AccessMethodLogInfo withTagAndSignInAs(Tag tag, WebSessionLogInfo webSessionLogInfo) {
        AccessMethodLogInfo accessMethodLogInfo = new AccessMethodLogInfo();
        accessMethodLogInfo._tag = tag;
        accessMethodLogInfo.signInAsValue = webSessionLogInfo;
        return accessMethodLogInfo;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof AccessMethodLogInfo)) {
            AccessMethodLogInfo accessMethodLogInfo = (AccessMethodLogInfo) obj;
            Tag tag = this._tag;
            if (tag == accessMethodLogInfo._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$AccessMethodLogInfo$Tag[tag.ordinal()]) {
                    case 1:
                        WebSessionLogInfo webSessionLogInfo = this.adminConsoleValue;
                        WebSessionLogInfo webSessionLogInfo2 = accessMethodLogInfo.adminConsoleValue;
                        if (webSessionLogInfo == webSessionLogInfo2 || webSessionLogInfo.equals(webSessionLogInfo2)) {
                            return true;
                        }
                        break;
                    case 2:
                        ApiSessionLogInfo apiSessionLogInfo = this.apiValue;
                        ApiSessionLogInfo apiSessionLogInfo2 = accessMethodLogInfo.apiValue;
                        if (apiSessionLogInfo == apiSessionLogInfo2 || apiSessionLogInfo.equals(apiSessionLogInfo2)) {
                            return true;
                        }
                        break;
                    case 3:
                        WebSessionLogInfo webSessionLogInfo3 = this.contentManagerValue;
                        WebSessionLogInfo webSessionLogInfo4 = accessMethodLogInfo.contentManagerValue;
                        if (webSessionLogInfo3 == webSessionLogInfo4 || webSessionLogInfo3.equals(webSessionLogInfo4)) {
                            return true;
                        }
                        break;
                    case 4:
                        SessionLogInfo sessionLogInfo = this.endUserValue;
                        SessionLogInfo sessionLogInfo2 = accessMethodLogInfo.endUserValue;
                        if (sessionLogInfo == sessionLogInfo2 || sessionLogInfo.equals(sessionLogInfo2)) {
                            return true;
                        }
                        break;
                    case 5:
                        WebSessionLogInfo webSessionLogInfo5 = this.enterpriseConsoleValue;
                        WebSessionLogInfo webSessionLogInfo6 = accessMethodLogInfo.enterpriseConsoleValue;
                        if (webSessionLogInfo5 == webSessionLogInfo6 || webSessionLogInfo5.equals(webSessionLogInfo6)) {
                            return true;
                        }
                        break;
                    case 6:
                        WebSessionLogInfo webSessionLogInfo7 = this.signInAsValue;
                        WebSessionLogInfo webSessionLogInfo8 = accessMethodLogInfo.signInAsValue;
                        if (webSessionLogInfo7 == webSessionLogInfo8 || webSessionLogInfo7.equals(webSessionLogInfo8)) {
                            return true;
                        }
                        break;
                    case 7:
                        return true;
                }
            }
        }
        return false;
    }

    public WebSessionLogInfo getAdminConsoleValue() {
        Tag tag = this._tag;
        if (tag == Tag.ADMIN_CONSOLE) {
            return this.adminConsoleValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ADMIN_CONSOLE, but was Tag.");
        return null;
    }

    public ApiSessionLogInfo getApiValue() {
        Tag tag = this._tag;
        if (tag == Tag.API) {
            return this.apiValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.API, but was Tag.");
        return null;
    }

    public WebSessionLogInfo getContentManagerValue() {
        Tag tag = this._tag;
        if (tag == Tag.CONTENT_MANAGER) {
            return this.contentManagerValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.CONTENT_MANAGER, but was Tag.");
        return null;
    }

    public SessionLogInfo getEndUserValue() {
        Tag tag = this._tag;
        if (tag == Tag.END_USER) {
            return this.endUserValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.END_USER, but was Tag.");
        return null;
    }

    public WebSessionLogInfo getEnterpriseConsoleValue() {
        Tag tag = this._tag;
        if (tag == Tag.ENTERPRISE_CONSOLE) {
            return this.enterpriseConsoleValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ENTERPRISE_CONSOLE, but was Tag.");
        return null;
    }

    public WebSessionLogInfo getSignInAsValue() {
        Tag tag = this._tag;
        if (tag == Tag.SIGN_IN_AS) {
            return this.signInAsValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SIGN_IN_AS, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.adminConsoleValue, this.apiValue, this.contentManagerValue, this.endUserValue, this.enterpriseConsoleValue, this.signInAsValue});
    }

    public boolean isAdminConsole() {
        return this._tag == Tag.ADMIN_CONSOLE;
    }

    public boolean isApi() {
        return this._tag == Tag.API;
    }

    public boolean isContentManager() {
        return this._tag == Tag.CONTENT_MANAGER;
    }

    public boolean isEndUser() {
        return this._tag == Tag.END_USER;
    }

    public boolean isEnterpriseConsole() {
        return this._tag == Tag.ENTERPRISE_CONSOLE;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isSignInAs() {
        return this._tag == Tag.SIGN_IN_AS;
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
