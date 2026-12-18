package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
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
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListSharedLinksArg {
    protected final String cursor;
    protected final Boolean directOnly;
    protected final String path;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String path = null;
        protected String cursor = null;
        protected Boolean directOnly = null;

        public ListSharedLinksArg build() {
            return new ListSharedLinksArg(this.path, this.cursor, this.directOnly);
        }

        public Builder withCursor(String str) {
            this.cursor = str;
            return this;
        }

        public Builder withDirectOnly(Boolean bool) {
            this.directOnly = bool;
            return this;
        }

        public Builder withPath(String str) {
            if (str == null || Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", str)) {
                this.path = str;
                return this;
            }
            jk.m6316("String 'path' does not match pattern");
            return null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListSharedLinksArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListSharedLinksArg deserialize(f61 f61Var, boolean z) {
            String str;
            String str2 = null;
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
            String str3 = null;
            Boolean bool = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("path".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("cursor".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else if ("direct_only".equals(mo4081)) {
                    bool = (Boolean) zw1.m10456(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            ListSharedLinksArg listSharedLinksArg = new ListSharedLinksArg(str2, str3, bool);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(listSharedLinksArg, listSharedLinksArg.toStringMultiline());
            return listSharedLinksArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListSharedLinksArg listSharedLinksArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (listSharedLinksArg.path != null) {
                zw1.m10447("path", w51Var).serialize((StoneSerializer) listSharedLinksArg.path, w51Var);
            }
            if (listSharedLinksArg.cursor != null) {
                zw1.m10447("cursor", w51Var).serialize((StoneSerializer) listSharedLinksArg.cursor, w51Var);
            }
            if (listSharedLinksArg.directOnly != null) {
                zw1.m10453("direct_only", w51Var).serialize((StoneSerializer) listSharedLinksArg.directOnly, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListSharedLinksArg() {
        this(null, null, null);
    }

    public ListSharedLinksArg(String str, String str2, Boolean bool) {
        if (str != null && !Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        this.cursor = str2;
        this.directOnly = bool;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        ListSharedLinksArg listSharedLinksArg;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.path) == (str2 = (listSharedLinksArg = (ListSharedLinksArg) obj).path) || (str != null && str.equals(str2))) && ((str3 = this.cursor) == (str4 = listSharedLinksArg.cursor) || (str3 != null && str3.equals(str4))))) {
            Boolean bool = this.directOnly;
            Boolean bool2 = listSharedLinksArg.directOnly;
            if (bool == bool2) {
                return true;
            }
            if (bool != null && bool.equals(bool2)) {
                return true;
            }
        }
        return false;
    }

    public String getCursor() {
        return this.cursor;
    }

    public Boolean getDirectOnly() {
        return this.directOnly;
    }

    public String getPath() {
        return this.path;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.cursor, this.directOnly});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
