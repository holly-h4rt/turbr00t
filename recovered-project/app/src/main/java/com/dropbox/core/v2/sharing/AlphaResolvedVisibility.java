package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.vk0;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public enum AlphaResolvedVisibility {
    PUBLIC,
    TEAM_ONLY,
    PASSWORD,
    TEAM_AND_PASSWORD,
    SHARED_FOLDER_ONLY,
    NO_ONE,
    ONLY_YOU,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.AlphaResolvedVisibility$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$AlphaResolvedVisibility;

        static {
            int[] iArr = new int[AlphaResolvedVisibility.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$AlphaResolvedVisibility = iArr;
            try {
                iArr[AlphaResolvedVisibility.PUBLIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AlphaResolvedVisibility[AlphaResolvedVisibility.TEAM_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AlphaResolvedVisibility[AlphaResolvedVisibility.PASSWORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AlphaResolvedVisibility[AlphaResolvedVisibility.TEAM_AND_PASSWORD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AlphaResolvedVisibility[AlphaResolvedVisibility.SHARED_FOLDER_ONLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AlphaResolvedVisibility[AlphaResolvedVisibility.NO_ONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AlphaResolvedVisibility[AlphaResolvedVisibility.ONLY_YOU.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AlphaResolvedVisibility[AlphaResolvedVisibility.OTHER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<AlphaResolvedVisibility> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AlphaResolvedVisibility deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            AlphaResolvedVisibility alphaResolvedVisibility;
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
                if ("public".equals(readTag)) {
                    alphaResolvedVisibility = AlphaResolvedVisibility.PUBLIC;
                } else if ("team_only".equals(readTag)) {
                    alphaResolvedVisibility = AlphaResolvedVisibility.TEAM_ONLY;
                } else if ("password".equals(readTag)) {
                    alphaResolvedVisibility = AlphaResolvedVisibility.PASSWORD;
                } else if ("team_and_password".equals(readTag)) {
                    alphaResolvedVisibility = AlphaResolvedVisibility.TEAM_AND_PASSWORD;
                } else if ("shared_folder_only".equals(readTag)) {
                    alphaResolvedVisibility = AlphaResolvedVisibility.SHARED_FOLDER_ONLY;
                } else if ("no_one".equals(readTag)) {
                    alphaResolvedVisibility = AlphaResolvedVisibility.NO_ONE;
                } else if ("only_you".equals(readTag)) {
                    alphaResolvedVisibility = AlphaResolvedVisibility.ONLY_YOU;
                } else if ("other".equals(readTag)) {
                    alphaResolvedVisibility = AlphaResolvedVisibility.OTHER;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return alphaResolvedVisibility;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return alphaResolvedVisibility;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AlphaResolvedVisibility alphaResolvedVisibility, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$AlphaResolvedVisibility[alphaResolvedVisibility.ordinal()]) {
                case 1:
                    str = "public";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "team_only";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "password";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "team_and_password";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "shared_folder_only";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "no_one";
                    w51Var.mo5811(str);
                    return;
                case 7:
                    str = "only_you";
                    w51Var.mo5811(str);
                    return;
                case 8:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(alphaResolvedVisibility, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
