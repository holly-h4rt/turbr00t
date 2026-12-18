package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public enum PlacementRestriction {
    AUSTRALIA_ONLY,
    EUROPE_ONLY,
    JAPAN_ONLY,
    NONE,
    UK_ONLY,
    US_S3_ONLY,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.PlacementRestriction$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$PlacementRestriction;

        static {
            int[] iArr = new int[PlacementRestriction.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$PlacementRestriction = iArr;
            try {
                iArr[PlacementRestriction.AUSTRALIA_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$PlacementRestriction[PlacementRestriction.EUROPE_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$PlacementRestriction[PlacementRestriction.JAPAN_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$PlacementRestriction[PlacementRestriction.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$PlacementRestriction[PlacementRestriction.UK_ONLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$PlacementRestriction[PlacementRestriction.US_S3_ONLY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<PlacementRestriction> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PlacementRestriction deserialize(f61 f61Var) {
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
            PlacementRestriction placementRestriction = "australia_only".equals(readTag) ? PlacementRestriction.AUSTRALIA_ONLY : "europe_only".equals(readTag) ? PlacementRestriction.EUROPE_ONLY : "japan_only".equals(readTag) ? PlacementRestriction.JAPAN_ONLY : "none".equals(readTag) ? PlacementRestriction.NONE : "uk_only".equals(readTag) ? PlacementRestriction.UK_ONLY : "us_s3_only".equals(readTag) ? PlacementRestriction.US_S3_ONLY : PlacementRestriction.OTHER;
            if (z) {
                return placementRestriction;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return placementRestriction;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PlacementRestriction placementRestriction, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$PlacementRestriction[placementRestriction.ordinal()]) {
                case 1:
                    str = "australia_only";
                    break;
                case 2:
                    str = "europe_only";
                    break;
                case 3:
                    str = "japan_only";
                    break;
                case 4:
                    str = "none";
                    break;
                case 5:
                    str = "uk_only";
                    break;
                case 6:
                    str = "us_s3_only";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
