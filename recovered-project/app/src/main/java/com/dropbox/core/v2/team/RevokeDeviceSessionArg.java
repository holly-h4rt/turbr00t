package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.DeviceSessionArg;
import com.dropbox.core.v2.team.RevokeDesktopClientArg;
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
public final class RevokeDeviceSessionArg {
    private Tag _tag;
    private RevokeDesktopClientArg desktopClientValue;
    private DeviceSessionArg mobileClientValue;
    private DeviceSessionArg webSessionValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.RevokeDeviceSessionArg$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$RevokeDeviceSessionArg$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$RevokeDeviceSessionArg$Tag = iArr;
            try {
                iArr[Tag.WEB_SESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$RevokeDeviceSessionArg$Tag[Tag.DESKTOP_CLIENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$RevokeDeviceSessionArg$Tag[Tag.MOBILE_CLIENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RevokeDeviceSessionArg> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RevokeDeviceSessionArg deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            RevokeDeviceSessionArg mobileClient;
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
                if ("web_session".equals(readTag)) {
                    mobileClient = RevokeDeviceSessionArg.webSession(DeviceSessionArg.Serializer.INSTANCE.deserialize(f61Var, true));
                } else if ("desktop_client".equals(readTag)) {
                    mobileClient = RevokeDeviceSessionArg.desktopClient(RevokeDesktopClientArg.Serializer.INSTANCE.deserialize(f61Var, true));
                } else if ("mobile_client".equals(readTag)) {
                    mobileClient = RevokeDeviceSessionArg.mobileClient(DeviceSessionArg.Serializer.INSTANCE.deserialize(f61Var, true));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return mobileClient;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return mobileClient;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RevokeDeviceSessionArg revokeDeviceSessionArg, w51 w51Var) {
            DeviceSessionArg.Serializer serializer;
            DeviceSessionArg deviceSessionArg;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$RevokeDeviceSessionArg$Tag[revokeDeviceSessionArg.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("web_session", w51Var);
                serializer = DeviceSessionArg.Serializer.INSTANCE;
                deviceSessionArg = revokeDeviceSessionArg.webSessionValue;
            } else {
                if (i2 == 2) {
                    w51Var.mo5816();
                    writeTag("desktop_client", w51Var);
                    RevokeDesktopClientArg.Serializer.INSTANCE.serialize(revokeDeviceSessionArg.desktopClientValue, w51Var, true);
                    w51Var.mo5798();
                }
                if (i2 != 3) {
                    ab2.m3406(revokeDeviceSessionArg.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("mobile_client", w51Var);
                serializer = DeviceSessionArg.Serializer.INSTANCE;
                deviceSessionArg = revokeDeviceSessionArg.mobileClientValue;
            }
            serializer.serialize(deviceSessionArg, w51Var, true);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        WEB_SESSION,
        DESKTOP_CLIENT,
        MOBILE_CLIENT
    }

    private RevokeDeviceSessionArg() {
    }

    public static RevokeDeviceSessionArg desktopClient(RevokeDesktopClientArg revokeDesktopClientArg) {
        if (revokeDesktopClientArg != null) {
            return new RevokeDeviceSessionArg().withTagAndDesktopClient(Tag.DESKTOP_CLIENT, revokeDesktopClientArg);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RevokeDeviceSessionArg mobileClient(DeviceSessionArg deviceSessionArg) {
        if (deviceSessionArg != null) {
            return new RevokeDeviceSessionArg().withTagAndMobileClient(Tag.MOBILE_CLIENT, deviceSessionArg);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RevokeDeviceSessionArg webSession(DeviceSessionArg deviceSessionArg) {
        if (deviceSessionArg != null) {
            return new RevokeDeviceSessionArg().withTagAndWebSession(Tag.WEB_SESSION, deviceSessionArg);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RevokeDeviceSessionArg withTag(Tag tag) {
        RevokeDeviceSessionArg revokeDeviceSessionArg = new RevokeDeviceSessionArg();
        revokeDeviceSessionArg._tag = tag;
        return revokeDeviceSessionArg;
    }

    private RevokeDeviceSessionArg withTagAndDesktopClient(Tag tag, RevokeDesktopClientArg revokeDesktopClientArg) {
        RevokeDeviceSessionArg revokeDeviceSessionArg = new RevokeDeviceSessionArg();
        revokeDeviceSessionArg._tag = tag;
        revokeDeviceSessionArg.desktopClientValue = revokeDesktopClientArg;
        return revokeDeviceSessionArg;
    }

    private RevokeDeviceSessionArg withTagAndMobileClient(Tag tag, DeviceSessionArg deviceSessionArg) {
        RevokeDeviceSessionArg revokeDeviceSessionArg = new RevokeDeviceSessionArg();
        revokeDeviceSessionArg._tag = tag;
        revokeDeviceSessionArg.mobileClientValue = deviceSessionArg;
        return revokeDeviceSessionArg;
    }

    private RevokeDeviceSessionArg withTagAndWebSession(Tag tag, DeviceSessionArg deviceSessionArg) {
        RevokeDeviceSessionArg revokeDeviceSessionArg = new RevokeDeviceSessionArg();
        revokeDeviceSessionArg._tag = tag;
        revokeDeviceSessionArg.webSessionValue = deviceSessionArg;
        return revokeDeviceSessionArg;
    }

    public boolean equals(Object obj) {
        DeviceSessionArg deviceSessionArg;
        DeviceSessionArg deviceSessionArg2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RevokeDeviceSessionArg)) {
            RevokeDeviceSessionArg revokeDeviceSessionArg = (RevokeDeviceSessionArg) obj;
            Tag tag = this._tag;
            if (tag == revokeDeviceSessionArg._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$RevokeDeviceSessionArg$Tag[tag.ordinal()];
                if (i2 == 1) {
                    DeviceSessionArg deviceSessionArg3 = this.webSessionValue;
                    DeviceSessionArg deviceSessionArg4 = revokeDeviceSessionArg.webSessionValue;
                    if (deviceSessionArg3 == deviceSessionArg4 || deviceSessionArg3.equals(deviceSessionArg4)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    RevokeDesktopClientArg revokeDesktopClientArg = this.desktopClientValue;
                    RevokeDesktopClientArg revokeDesktopClientArg2 = revokeDeviceSessionArg.desktopClientValue;
                    if (revokeDesktopClientArg == revokeDesktopClientArg2 || revokeDesktopClientArg.equals(revokeDesktopClientArg2)) {
                        return true;
                    }
                } else if (i2 == 3 && ((deviceSessionArg = this.mobileClientValue) == (deviceSessionArg2 = revokeDeviceSessionArg.mobileClientValue) || deviceSessionArg.equals(deviceSessionArg2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public RevokeDesktopClientArg getDesktopClientValue() {
        Tag tag = this._tag;
        if (tag == Tag.DESKTOP_CLIENT) {
            return this.desktopClientValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.DESKTOP_CLIENT, but was Tag.");
        return null;
    }

    public DeviceSessionArg getMobileClientValue() {
        Tag tag = this._tag;
        if (tag == Tag.MOBILE_CLIENT) {
            return this.mobileClientValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.MOBILE_CLIENT, but was Tag.");
        return null;
    }

    public DeviceSessionArg getWebSessionValue() {
        Tag tag = this._tag;
        if (tag == Tag.WEB_SESSION) {
            return this.webSessionValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.WEB_SESSION, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.webSessionValue, this.desktopClientValue, this.mobileClientValue});
    }

    public boolean isDesktopClient() {
        return this._tag == Tag.DESKTOP_CLIENT;
    }

    public boolean isMobileClient() {
        return this._tag == Tag.MOBILE_CLIENT;
    }

    public boolean isWebSession() {
        return this._tag == Tag.WEB_SESSION;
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
