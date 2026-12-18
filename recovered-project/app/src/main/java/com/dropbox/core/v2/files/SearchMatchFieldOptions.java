package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchMatchFieldOptions {
    protected final boolean includeHighlights;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SearchMatchFieldOptions> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SearchMatchFieldOptions deserialize(f61 f61Var, boolean z) {
            String str;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            Boolean bool = Boolean.FALSE;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                if (zw1.m10458("include_highlights", f61Var)) {
                    bool = StoneSerializers.boolean_().deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            SearchMatchFieldOptions searchMatchFieldOptions = new SearchMatchFieldOptions(bool.booleanValue());
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(searchMatchFieldOptions, searchMatchFieldOptions.toStringMultiline());
            return searchMatchFieldOptions;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SearchMatchFieldOptions searchMatchFieldOptions, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("include_highlights");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(searchMatchFieldOptions.includeHighlights), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SearchMatchFieldOptions() {
        this(false);
    }

    public SearchMatchFieldOptions(boolean z) {
        this.includeHighlights = z;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && this.includeHighlights == ((SearchMatchFieldOptions) obj).includeHighlights;
        }
        return true;
    }

    public boolean getIncludeHighlights() {
        return this.includeHighlights;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.includeHighlights)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
