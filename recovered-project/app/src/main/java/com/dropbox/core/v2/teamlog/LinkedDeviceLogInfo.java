package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.DesktopDeviceSessionLogInfo;
import com.dropbox.core.v2.teamlog.LegacyDeviceSessionLogInfo;
import com.dropbox.core.v2.teamlog.MobileDeviceSessionLogInfo;
import com.dropbox.core.v2.teamlog.WebDeviceSessionLogInfo;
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
public final class LinkedDeviceLogInfo {
    public static final LinkedDeviceLogInfo OTHER = new LinkedDeviceLogInfo().withTag(Tag.OTHER);
    private Tag _tag;
    private DesktopDeviceSessionLogInfo desktopDeviceSessionValue;
    private LegacyDeviceSessionLogInfo legacyDeviceSessionValue;
    private MobileDeviceSessionLogInfo mobileDeviceSessionValue;
    private WebDeviceSessionLogInfo webDeviceSessionValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.LinkedDeviceLogInfo$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$LinkedDeviceLogInfo$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$LinkedDeviceLogInfo$Tag = iArr;
            try {
                iArr[Tag.DESKTOP_DEVICE_SESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$LinkedDeviceLogInfo$Tag[Tag.LEGACY_DEVICE_SESSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$LinkedDeviceLogInfo$Tag[Tag.MOBILE_DEVICE_SESSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$LinkedDeviceLogInfo$Tag[Tag.WEB_DEVICE_SESSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$LinkedDeviceLogInfo$Tag[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<LinkedDeviceLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public LinkedDeviceLogInfo deserialize(f61 f61Var) {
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
            LinkedDeviceLogInfo desktopDeviceSession = "desktop_device_session".equals(readTag) ? LinkedDeviceLogInfo.desktopDeviceSession(DesktopDeviceSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : "legacy_device_session".equals(readTag) ? LinkedDeviceLogInfo.legacyDeviceSession(LegacyDeviceSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : "mobile_device_session".equals(readTag) ? LinkedDeviceLogInfo.mobileDeviceSession(MobileDeviceSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : "web_device_session".equals(readTag) ? LinkedDeviceLogInfo.webDeviceSession(WebDeviceSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : LinkedDeviceLogInfo.OTHER;
            if (z) {
                return desktopDeviceSession;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return desktopDeviceSession;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(LinkedDeviceLogInfo linkedDeviceLogInfo, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$LinkedDeviceLogInfo$Tag[linkedDeviceLogInfo.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("desktop_device_session", w51Var);
                DesktopDeviceSessionLogInfo.Serializer.INSTANCE.serialize(linkedDeviceLogInfo.desktopDeviceSessionValue, w51Var, true);
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag("legacy_device_session", w51Var);
                LegacyDeviceSessionLogInfo.Serializer.INSTANCE.serialize(linkedDeviceLogInfo.legacyDeviceSessionValue, w51Var, true);
            } else if (i2 == 3) {
                w51Var.mo5816();
                writeTag("mobile_device_session", w51Var);
                MobileDeviceSessionLogInfo.Serializer.INSTANCE.serialize(linkedDeviceLogInfo.mobileDeviceSessionValue, w51Var, true);
            } else if (i2 != 4) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("web_device_session", w51Var);
                WebDeviceSessionLogInfo.Serializer.INSTANCE.serialize(linkedDeviceLogInfo.webDeviceSessionValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        DESKTOP_DEVICE_SESSION,
        LEGACY_DEVICE_SESSION,
        MOBILE_DEVICE_SESSION,
        WEB_DEVICE_SESSION,
        OTHER
    }

    private LinkedDeviceLogInfo() {
    }

    public static LinkedDeviceLogInfo desktopDeviceSession(DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo) {
        if (desktopDeviceSessionLogInfo != null) {
            return new LinkedDeviceLogInfo().withTagAndDesktopDeviceSession(Tag.DESKTOP_DEVICE_SESSION, desktopDeviceSessionLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static LinkedDeviceLogInfo legacyDeviceSession(LegacyDeviceSessionLogInfo legacyDeviceSessionLogInfo) {
        if (legacyDeviceSessionLogInfo != null) {
            return new LinkedDeviceLogInfo().withTagAndLegacyDeviceSession(Tag.LEGACY_DEVICE_SESSION, legacyDeviceSessionLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static LinkedDeviceLogInfo mobileDeviceSession(MobileDeviceSessionLogInfo mobileDeviceSessionLogInfo) {
        if (mobileDeviceSessionLogInfo != null) {
            return new LinkedDeviceLogInfo().withTagAndMobileDeviceSession(Tag.MOBILE_DEVICE_SESSION, mobileDeviceSessionLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static LinkedDeviceLogInfo webDeviceSession(WebDeviceSessionLogInfo webDeviceSessionLogInfo) {
        if (webDeviceSessionLogInfo != null) {
            return new LinkedDeviceLogInfo().withTagAndWebDeviceSession(Tag.WEB_DEVICE_SESSION, webDeviceSessionLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    private LinkedDeviceLogInfo withTag(Tag tag) {
        LinkedDeviceLogInfo linkedDeviceLogInfo = new LinkedDeviceLogInfo();
        linkedDeviceLogInfo._tag = tag;
        return linkedDeviceLogInfo;
    }

    private LinkedDeviceLogInfo withTagAndDesktopDeviceSession(Tag tag, DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo) {
        LinkedDeviceLogInfo linkedDeviceLogInfo = new LinkedDeviceLogInfo();
        linkedDeviceLogInfo._tag = tag;
        linkedDeviceLogInfo.desktopDeviceSessionValue = desktopDeviceSessionLogInfo;
        return linkedDeviceLogInfo;
    }

    private LinkedDeviceLogInfo withTagAndLegacyDeviceSession(Tag tag, LegacyDeviceSessionLogInfo legacyDeviceSessionLogInfo) {
        LinkedDeviceLogInfo linkedDeviceLogInfo = new LinkedDeviceLogInfo();
        linkedDeviceLogInfo._tag = tag;
        linkedDeviceLogInfo.legacyDeviceSessionValue = legacyDeviceSessionLogInfo;
        return linkedDeviceLogInfo;
    }

    private LinkedDeviceLogInfo withTagAndMobileDeviceSession(Tag tag, MobileDeviceSessionLogInfo mobileDeviceSessionLogInfo) {
        LinkedDeviceLogInfo linkedDeviceLogInfo = new LinkedDeviceLogInfo();
        linkedDeviceLogInfo._tag = tag;
        linkedDeviceLogInfo.mobileDeviceSessionValue = mobileDeviceSessionLogInfo;
        return linkedDeviceLogInfo;
    }

    private LinkedDeviceLogInfo withTagAndWebDeviceSession(Tag tag, WebDeviceSessionLogInfo webDeviceSessionLogInfo) {
        LinkedDeviceLogInfo linkedDeviceLogInfo = new LinkedDeviceLogInfo();
        linkedDeviceLogInfo._tag = tag;
        linkedDeviceLogInfo.webDeviceSessionValue = webDeviceSessionLogInfo;
        return linkedDeviceLogInfo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof LinkedDeviceLogInfo)) {
            LinkedDeviceLogInfo linkedDeviceLogInfo = (LinkedDeviceLogInfo) obj;
            Tag tag = this._tag;
            if (tag == linkedDeviceLogInfo._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$LinkedDeviceLogInfo$Tag[tag.ordinal()];
                if (i2 == 1) {
                    DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo = this.desktopDeviceSessionValue;
                    DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo2 = linkedDeviceLogInfo.desktopDeviceSessionValue;
                    if (desktopDeviceSessionLogInfo == desktopDeviceSessionLogInfo2 || desktopDeviceSessionLogInfo.equals(desktopDeviceSessionLogInfo2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    LegacyDeviceSessionLogInfo legacyDeviceSessionLogInfo = this.legacyDeviceSessionValue;
                    LegacyDeviceSessionLogInfo legacyDeviceSessionLogInfo2 = linkedDeviceLogInfo.legacyDeviceSessionValue;
                    if (legacyDeviceSessionLogInfo == legacyDeviceSessionLogInfo2 || legacyDeviceSessionLogInfo.equals(legacyDeviceSessionLogInfo2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    MobileDeviceSessionLogInfo mobileDeviceSessionLogInfo = this.mobileDeviceSessionValue;
                    MobileDeviceSessionLogInfo mobileDeviceSessionLogInfo2 = linkedDeviceLogInfo.mobileDeviceSessionValue;
                    if (mobileDeviceSessionLogInfo == mobileDeviceSessionLogInfo2 || mobileDeviceSessionLogInfo.equals(mobileDeviceSessionLogInfo2)) {
                        return true;
                    }
                } else if (i2 == 4) {
                    WebDeviceSessionLogInfo webDeviceSessionLogInfo = this.webDeviceSessionValue;
                    WebDeviceSessionLogInfo webDeviceSessionLogInfo2 = linkedDeviceLogInfo.webDeviceSessionValue;
                    if (webDeviceSessionLogInfo == webDeviceSessionLogInfo2 || webDeviceSessionLogInfo.equals(webDeviceSessionLogInfo2)) {
                        return true;
                    }
                } else if (i2 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public DesktopDeviceSessionLogInfo getDesktopDeviceSessionValue() {
        Tag tag = this._tag;
        if (tag == Tag.DESKTOP_DEVICE_SESSION) {
            return this.desktopDeviceSessionValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.DESKTOP_DEVICE_SESSION, but was Tag.");
        return null;
    }

    public LegacyDeviceSessionLogInfo getLegacyDeviceSessionValue() {
        Tag tag = this._tag;
        if (tag == Tag.LEGACY_DEVICE_SESSION) {
            return this.legacyDeviceSessionValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.LEGACY_DEVICE_SESSION, but was Tag.");
        return null;
    }

    public MobileDeviceSessionLogInfo getMobileDeviceSessionValue() {
        Tag tag = this._tag;
        if (tag == Tag.MOBILE_DEVICE_SESSION) {
            return this.mobileDeviceSessionValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.MOBILE_DEVICE_SESSION, but was Tag.");
        return null;
    }

    public WebDeviceSessionLogInfo getWebDeviceSessionValue() {
        Tag tag = this._tag;
        if (tag == Tag.WEB_DEVICE_SESSION) {
            return this.webDeviceSessionValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.WEB_DEVICE_SESSION, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.desktopDeviceSessionValue, this.legacyDeviceSessionValue, this.mobileDeviceSessionValue, this.webDeviceSessionValue});
    }

    public boolean isDesktopDeviceSession() {
        return this._tag == Tag.DESKTOP_DEVICE_SESSION;
    }

    public boolean isLegacyDeviceSession() {
        return this._tag == Tag.LEGACY_DEVICE_SESSION;
    }

    public boolean isMobileDeviceSession() {
        return this._tag == Tag.MOBILE_DEVICE_SESSION;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isWebDeviceSession() {
        return this._tag == Tag.WEB_DEVICE_SESSION;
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
