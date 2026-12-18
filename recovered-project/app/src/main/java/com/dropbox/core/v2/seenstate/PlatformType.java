package com.dropbox.core.v2.seenstate;

import com.dropbox.core.oauth.DbxOAuthError;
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
public enum PlatformType {
    WEB,
    DESKTOP,
    MOBILE_IOS,
    MOBILE_ANDROID,
    API,
    UNKNOWN,
    MOBILE,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.seenstate.PlatformType$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$seenstate$PlatformType;

        static {
            int[] iArr = new int[PlatformType.values().length];
            $SwitchMap$com$dropbox$core$v2$seenstate$PlatformType = iArr;
            try {
                iArr[PlatformType.WEB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$seenstate$PlatformType[PlatformType.DESKTOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$seenstate$PlatformType[PlatformType.MOBILE_IOS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$seenstate$PlatformType[PlatformType.MOBILE_ANDROID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$seenstate$PlatformType[PlatformType.API.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$seenstate$PlatformType[PlatformType.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$seenstate$PlatformType[PlatformType.MOBILE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PlatformType> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PlatformType deserialize(f61 f61Var) {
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
            PlatformType platformType = "web".equals(readTag) ? PlatformType.WEB : "desktop".equals(readTag) ? PlatformType.DESKTOP : "mobile_ios".equals(readTag) ? PlatformType.MOBILE_IOS : "mobile_android".equals(readTag) ? PlatformType.MOBILE_ANDROID : "api".equals(readTag) ? PlatformType.API : DbxOAuthError.UNKNOWN.equals(readTag) ? PlatformType.UNKNOWN : "mobile".equals(readTag) ? PlatformType.MOBILE : PlatformType.OTHER;
            if (z) {
                return platformType;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return platformType;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PlatformType platformType, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$seenstate$PlatformType[platformType.ordinal()]) {
                case 1:
                    str = "web";
                    break;
                case 2:
                    str = "desktop";
                    break;
                case 3:
                    str = "mobile_ios";
                    break;
                case 4:
                    str = "mobile_android";
                    break;
                case 5:
                    str = "api";
                    break;
                case 6:
                    str = DbxOAuthError.UNKNOWN;
                    break;
                case 7:
                    str = "mobile";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
