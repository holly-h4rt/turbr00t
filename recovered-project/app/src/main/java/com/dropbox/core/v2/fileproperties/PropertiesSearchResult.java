package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.fileproperties.PropertiesSearchMatch;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PropertiesSearchResult {
    protected final String cursor;
    protected final List<PropertiesSearchMatch> matches;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PropertiesSearchResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PropertiesSearchResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PropertiesSearchResult propertiesSearchResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("matches".equals(mo4081)) {
                        list = (List) StoneSerializers.list(PropertiesSearchMatch.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("cursor".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    propertiesSearchResult = new PropertiesSearchResult(list, str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(propertiesSearchResult, propertiesSearchResult.toStringMultiline());
                    return propertiesSearchResult;
                }
                m5288 = "Required field \"matches\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return propertiesSearchResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PropertiesSearchResult propertiesSearchResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("matches");
            StoneSerializers.list(PropertiesSearchMatch.Serializer.INSTANCE).serialize((StoneSerializer) propertiesSearchResult.matches, w51Var);
            if (propertiesSearchResult.cursor != null) {
                zw1.m10447("cursor", w51Var).serialize((StoneSerializer) propertiesSearchResult.cursor, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PropertiesSearchResult(List<PropertiesSearchMatch> list) {
        this(list, null);
    }

    public PropertiesSearchResult(List<PropertiesSearchMatch> list, String str) {
        if (list == null) {
            jk.m6316("Required value for 'matches' is null");
            throw null;
        }
        Iterator<PropertiesSearchMatch> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'matches' is null");
                throw null;
            }
        }
        this.matches = list;
        if (str == null || str.length() >= 1) {
            this.cursor = str;
        } else {
            jk.m6316("String 'cursor' is shorter than 1");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PropertiesSearchResult propertiesSearchResult;
        List<PropertiesSearchMatch> list;
        List<PropertiesSearchMatch> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((list = this.matches) == (list2 = (propertiesSearchResult = (PropertiesSearchResult) obj).matches) || list.equals(list2))) {
            String str = this.cursor;
            String str2 = propertiesSearchResult.cursor;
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

    public List<PropertiesSearchMatch> getMatches() {
        return this.matches;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.matches, this.cursor});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
