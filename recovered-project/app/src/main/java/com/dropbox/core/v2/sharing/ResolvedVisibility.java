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
public enum ResolvedVisibility {
    PUBLIC,
    TEAM_ONLY,
    PASSWORD,
    TEAM_AND_PASSWORD,
    SHARED_FOLDER_ONLY,
    NO_ONE,
    ONLY_YOU,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.ResolvedVisibility$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$ResolvedVisibility;

        static {
            int[] iArr = new int[ResolvedVisibility.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$ResolvedVisibility = iArr;
            try {
                iArr[ResolvedVisibility.PUBLIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ResolvedVisibility[ResolvedVisibility.TEAM_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ResolvedVisibility[ResolvedVisibility.PASSWORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ResolvedVisibility[ResolvedVisibility.TEAM_AND_PASSWORD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ResolvedVisibility[ResolvedVisibility.SHARED_FOLDER_ONLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ResolvedVisibility[ResolvedVisibility.NO_ONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ResolvedVisibility[ResolvedVisibility.ONLY_YOU.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ResolvedVisibility> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ResolvedVisibility deserialize(f61 f61Var) {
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
            ResolvedVisibility resolvedVisibility = "public".equals(readTag) ? ResolvedVisibility.PUBLIC : "team_only".equals(readTag) ? ResolvedVisibility.TEAM_ONLY : "password".equals(readTag) ? ResolvedVisibility.PASSWORD : "team_and_password".equals(readTag) ? ResolvedVisibility.TEAM_AND_PASSWORD : "shared_folder_only".equals(readTag) ? ResolvedVisibility.SHARED_FOLDER_ONLY : "no_one".equals(readTag) ? ResolvedVisibility.NO_ONE : "only_you".equals(readTag) ? ResolvedVisibility.ONLY_YOU : ResolvedVisibility.OTHER;
            if (z) {
                return resolvedVisibility;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return resolvedVisibility;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ResolvedVisibility resolvedVisibility, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$ResolvedVisibility[resolvedVisibility.ordinal()]) {
                case 1:
                    str = "public";
                    break;
                case 2:
                    str = "team_only";
                    break;
                case 3:
                    str = "password";
                    break;
                case 4:
                    str = "team_and_password";
                    break;
                case 5:
                    str = "shared_folder_only";
                    break;
                case 6:
                    str = "no_one";
                    break;
                case 7:
                    str = "only_you";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
