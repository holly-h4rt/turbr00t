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
public enum AddSecondaryEmailsError {
    SECONDARY_EMAILS_DISABLED,
    TOO_MANY_EMAILS,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.AddSecondaryEmailsError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailsError;

        static {
            int[] iArr = new int[AddSecondaryEmailsError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailsError = iArr;
            try {
                iArr[AddSecondaryEmailsError.SECONDARY_EMAILS_DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailsError[AddSecondaryEmailsError.TOO_MANY_EMAILS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<AddSecondaryEmailsError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AddSecondaryEmailsError deserialize(f61 f61Var) {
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
            AddSecondaryEmailsError addSecondaryEmailsError = "secondary_emails_disabled".equals(readTag) ? AddSecondaryEmailsError.SECONDARY_EMAILS_DISABLED : "too_many_emails".equals(readTag) ? AddSecondaryEmailsError.TOO_MANY_EMAILS : AddSecondaryEmailsError.OTHER;
            if (z) {
                return addSecondaryEmailsError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return addSecondaryEmailsError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AddSecondaryEmailsError addSecondaryEmailsError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailsError[addSecondaryEmailsError.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? "other" : "too_many_emails" : "secondary_emails_disabled");
        }
    }
}
