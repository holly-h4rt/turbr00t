package com.dropbox.core.v2.team;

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
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharingAllowlistListResponse {
    protected final String cursor;
    protected final List<String> domains;
    protected final List<String> emails;
    protected final boolean hasMore;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String cursor;
        protected final List<String> domains;
        protected final List<String> emails;
        protected boolean hasMore;

        public Builder(List<String> list, List<String> list2) {
            if (list == null) {
                jk.m6316("Required value for 'domains' is null");
                throw null;
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'domains' is null");
                    throw null;
                }
            }
            this.domains = list;
            if (list2 == null) {
                jk.m6316("Required value for 'emails' is null");
                throw null;
            }
            Iterator<String> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    jk.m6316("An item in list 'emails' is null");
                    throw null;
                }
            }
            this.emails = list2;
            this.cursor = "";
            this.hasMore = false;
        }

        public SharingAllowlistListResponse build() {
            return new SharingAllowlistListResponse(this.domains, this.emails, this.cursor, this.hasMore);
        }

        public Builder withCursor(String str) {
            if (str == null) {
                str = "";
            }
            this.cursor = str;
            return this;
        }

        public Builder withHasMore(Boolean bool) {
            this.hasMore = bool != null ? bool.booleanValue() : false;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SharingAllowlistListResponse> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharingAllowlistListResponse deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharingAllowlistListResponse sharingAllowlistListResponse = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                String str2 = "";
                List list = null;
                List list2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("domains".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else if ("emails".equals(mo4081)) {
                        list2 = (List) vs1.O(f61Var);
                    } else if ("cursor".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("has_more".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"domains\" missing.";
                } else {
                    if (list2 != null) {
                        sharingAllowlistListResponse = new SharingAllowlistListResponse(list, list2, str2, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(sharingAllowlistListResponse, sharingAllowlistListResponse.toStringMultiline());
                        return sharingAllowlistListResponse;
                    }
                    m5288 = "Required field \"emails\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharingAllowlistListResponse;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharingAllowlistListResponse sharingAllowlistListResponse, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("domains", w51Var).serialize((StoneSerializer) sharingAllowlistListResponse.domains, w51Var);
            w51Var.mo5803("emails");
            StoneSerializers.list(StoneSerializers.string()).serialize((StoneSerializer) sharingAllowlistListResponse.emails, w51Var);
            w51Var.mo5803("cursor");
            zw1.m10443(StoneSerializers.string(), sharingAllowlistListResponse.cursor, w51Var, "has_more").serialize((StoneSerializer) Boolean.valueOf(sharingAllowlistListResponse.hasMore), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharingAllowlistListResponse(List<String> list, List<String> list2) {
        this(list, list2, "", false);
    }

    public SharingAllowlistListResponse(List<String> list, List<String> list2, String str, boolean z) {
        if (list == null) {
            jk.m6316("Required value for 'domains' is null");
            throw null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'domains' is null");
                throw null;
            }
        }
        this.domains = list;
        if (list2 == null) {
            jk.m6316("Required value for 'emails' is null");
            throw null;
        }
        Iterator<String> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                jk.m6316("An item in list 'emails' is null");
                throw null;
            }
        }
        this.emails = list2;
        if (str == null) {
            jk.m6316("Required value for 'cursor' is null");
            throw null;
        }
        this.cursor = str;
        this.hasMore = z;
    }

    public static Builder newBuilder(List<String> list, List<String> list2) {
        return new Builder(list, list2);
    }

    public boolean equals(Object obj) {
        SharingAllowlistListResponse sharingAllowlistListResponse;
        List<String> list;
        List<String> list2;
        List<String> list3;
        List<String> list4;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.domains) == (list2 = (sharingAllowlistListResponse = (SharingAllowlistListResponse) obj).domains) || list.equals(list2)) && (((list3 = this.emails) == (list4 = sharingAllowlistListResponse.emails) || list3.equals(list4)) && (((str = this.cursor) == (str2 = sharingAllowlistListResponse.cursor) || str.equals(str2)) && this.hasMore == sharingAllowlistListResponse.hasMore));
        }
        return true;
    }

    public String getCursor() {
        return this.cursor;
    }

    public List<String> getDomains() {
        return this.domains;
    }

    public List<String> getEmails() {
        return this.emails;
    }

    public boolean getHasMore() {
        return this.hasMore;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.domains, this.emails, this.cursor, Boolean.valueOf(this.hasMore)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
