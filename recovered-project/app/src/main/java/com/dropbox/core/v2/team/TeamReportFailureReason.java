package com.dropbox.core.v2.team;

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
public enum TeamReportFailureReason {
    TEMPORARY_ERROR,
    MANY_REPORTS_AT_ONCE,
    TOO_MUCH_DATA,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.TeamReportFailureReason$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$TeamReportFailureReason;

        static {
            int[] iArr = new int[TeamReportFailureReason.values().length];
            $SwitchMap$com$dropbox$core$v2$team$TeamReportFailureReason = iArr;
            try {
                iArr[TeamReportFailureReason.TEMPORARY_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamReportFailureReason[TeamReportFailureReason.MANY_REPORTS_AT_ONCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$TeamReportFailureReason[TeamReportFailureReason.TOO_MUCH_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<TeamReportFailureReason> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TeamReportFailureReason deserialize(f61 f61Var) {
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
            TeamReportFailureReason teamReportFailureReason = "temporary_error".equals(readTag) ? TeamReportFailureReason.TEMPORARY_ERROR : "many_reports_at_once".equals(readTag) ? TeamReportFailureReason.MANY_REPORTS_AT_ONCE : "too_much_data".equals(readTag) ? TeamReportFailureReason.TOO_MUCH_DATA : TeamReportFailureReason.OTHER;
            if (z) {
                return teamReportFailureReason;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return teamReportFailureReason;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TeamReportFailureReason teamReportFailureReason, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$TeamReportFailureReason[teamReportFailureReason.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? "other" : "too_much_data" : "many_reports_at_once" : "temporary_error");
        }
    }
}
