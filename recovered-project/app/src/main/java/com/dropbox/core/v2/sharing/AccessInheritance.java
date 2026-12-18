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
public enum AccessInheritance {
    INHERIT,
    NO_INHERIT,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.AccessInheritance$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$AccessInheritance;

        static {
            int[] iArr = new int[AccessInheritance.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$AccessInheritance = iArr;
            try {
                iArr[AccessInheritance.INHERIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AccessInheritance[AccessInheritance.NO_INHERIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<AccessInheritance> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AccessInheritance deserialize(f61 f61Var) {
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
            AccessInheritance accessInheritance = "inherit".equals(readTag) ? AccessInheritance.INHERIT : "no_inherit".equals(readTag) ? AccessInheritance.NO_INHERIT : AccessInheritance.OTHER;
            if (z) {
                return accessInheritance;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return accessInheritance;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AccessInheritance accessInheritance, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$AccessInheritance[accessInheritance.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? "other" : "no_inherit" : "inherit");
        }
    }
}
