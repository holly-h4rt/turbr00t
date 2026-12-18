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
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class HighlightSpan {
    protected final String highlightStr;
    protected final boolean isHighlighted;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<HighlightSpan> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public HighlightSpan deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            HighlightSpan highlightSpan = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("highlight_str".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("is_highlighted".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"highlight_str\" missing.";
                } else {
                    if (bool != null) {
                        highlightSpan = new HighlightSpan(str2, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(highlightSpan, highlightSpan.toStringMultiline());
                        return highlightSpan;
                    }
                    m5288 = "Required field \"is_highlighted\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return highlightSpan;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(HighlightSpan highlightSpan, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("highlight_str");
            zw1.m10443(StoneSerializers.string(), highlightSpan.highlightStr, w51Var, "is_highlighted").serialize((StoneSerializer) Boolean.valueOf(highlightSpan.isHighlighted), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public HighlightSpan(String str, boolean z) {
        if (str == null) {
            jk.m6316("Required value for 'highlightStr' is null");
            throw null;
        }
        this.highlightStr = str;
        this.isHighlighted = z;
    }

    public boolean equals(Object obj) {
        HighlightSpan highlightSpan;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.highlightStr) == (str2 = (highlightSpan = (HighlightSpan) obj).highlightStr) || str.equals(str2)) && this.isHighlighted == highlightSpan.isHighlighted;
        }
        return true;
    }

    public String getHighlightStr() {
        return this.highlightStr;
    }

    public boolean getIsHighlighted() {
        return this.isHighlighted;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.highlightStr, Boolean.valueOf(this.isHighlighted)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
