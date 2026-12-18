package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.LegalHoldHeldRevisionMetadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldsListHeldRevisionResult {
    protected final String cursor;
    protected final List<LegalHoldHeldRevisionMetadata> entries;
    protected final boolean hasMore;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LegalHoldsListHeldRevisionResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public LegalHoldsListHeldRevisionResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LegalHoldsListHeldRevisionResult legalHoldsListHeldRevisionResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                Boolean bool = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("entries".equals(mo4081)) {
                        list = (List) StoneSerializers.list(LegalHoldHeldRevisionMetadata.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("has_more".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("cursor".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"entries\" missing.";
                } else {
                    if (bool != null) {
                        legalHoldsListHeldRevisionResult = new LegalHoldsListHeldRevisionResult(list, bool.booleanValue(), str2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(legalHoldsListHeldRevisionResult, legalHoldsListHeldRevisionResult.toStringMultiline());
                        return legalHoldsListHeldRevisionResult;
                    }
                    m5288 = "Required field \"has_more\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return legalHoldsListHeldRevisionResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LegalHoldsListHeldRevisionResult legalHoldsListHeldRevisionResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("entries");
            vs1.m9739(StoneSerializers.list(LegalHoldHeldRevisionMetadata.Serializer.INSTANCE), legalHoldsListHeldRevisionResult.entries, w51Var, "has_more").serialize((StoneSerializer) Boolean.valueOf(legalHoldsListHeldRevisionResult.hasMore), w51Var);
            if (legalHoldsListHeldRevisionResult.cursor != null) {
                zw1.m10447("cursor", w51Var).serialize((StoneSerializer) legalHoldsListHeldRevisionResult.cursor, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LegalHoldsListHeldRevisionResult(List<LegalHoldHeldRevisionMetadata> list, boolean z) {
        this(list, z, null);
    }

    public LegalHoldsListHeldRevisionResult(List<LegalHoldHeldRevisionMetadata> list, boolean z, String str) {
        if (list == null) {
            jk.m6316("Required value for 'entries' is null");
            throw null;
        }
        Iterator<LegalHoldHeldRevisionMetadata> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'entries' is null");
                throw null;
            }
        }
        this.entries = list;
        if (str != null && str.length() < 1) {
            jk.m6316("String 'cursor' is shorter than 1");
            throw null;
        }
        this.cursor = str;
        this.hasMore = z;
    }

    public boolean equals(Object obj) {
        LegalHoldsListHeldRevisionResult legalHoldsListHeldRevisionResult;
        List<LegalHoldHeldRevisionMetadata> list;
        List<LegalHoldHeldRevisionMetadata> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((list = this.entries) == (list2 = (legalHoldsListHeldRevisionResult = (LegalHoldsListHeldRevisionResult) obj).entries) || list.equals(list2)) && this.hasMore == legalHoldsListHeldRevisionResult.hasMore)) {
            String str = this.cursor;
            String str2 = legalHoldsListHeldRevisionResult.cursor;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String getCursor() {
        return this.cursor;
    }

    public List<LegalHoldHeldRevisionMetadata> getEntries() {
        return this.entries;
    }

    public boolean getHasMore() {
        return this.hasMore;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.entries, this.cursor, Boolean.valueOf(this.hasMore)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
