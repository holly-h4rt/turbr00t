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
public enum GetTeamEventsError {
    ACCOUNT_ID_NOT_FOUND,
    INVALID_TIME_RANGE,
    INVALID_FILTERS,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.GetTeamEventsError$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$GetTeamEventsError;

        static {
            int[] iArr = new int[GetTeamEventsError.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$GetTeamEventsError = iArr;
            try {
                iArr[GetTeamEventsError.ACCOUNT_ID_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$GetTeamEventsError[GetTeamEventsError.INVALID_TIME_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$GetTeamEventsError[GetTeamEventsError.INVALID_FILTERS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<GetTeamEventsError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GetTeamEventsError deserialize(f61 f61Var) {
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
            GetTeamEventsError getTeamEventsError = "account_id_not_found".equals(readTag) ? GetTeamEventsError.ACCOUNT_ID_NOT_FOUND : "invalid_time_range".equals(readTag) ? GetTeamEventsError.INVALID_TIME_RANGE : "invalid_filters".equals(readTag) ? GetTeamEventsError.INVALID_FILTERS : GetTeamEventsError.OTHER;
            if (z) {
                return getTeamEventsError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return getTeamEventsError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GetTeamEventsError getTeamEventsError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$GetTeamEventsError[getTeamEventsError.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? "other" : "invalid_filters" : "invalid_time_range" : "account_id_not_found");
        }
    }
}
