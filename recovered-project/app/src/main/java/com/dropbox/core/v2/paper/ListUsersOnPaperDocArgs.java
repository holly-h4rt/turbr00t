package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.UserOnPaperDocFilter;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListUsersOnPaperDocArgs extends RefPaperDoc {
    protected final UserOnPaperDocFilter filterBy;
    protected final int limit;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected final String docId;
        protected UserOnPaperDocFilter filterBy;
        protected int limit;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'docId' is null");
                throw null;
            }
            this.docId = str;
            this.limit = 1000;
            this.filterBy = UserOnPaperDocFilter.SHARED;
        }

        public ListUsersOnPaperDocArgs build() {
            return new ListUsersOnPaperDocArgs(this.docId, this.limit, this.filterBy);
        }

        public Builder withFilterBy(UserOnPaperDocFilter userOnPaperDocFilter) {
            if (userOnPaperDocFilter == null) {
                userOnPaperDocFilter = UserOnPaperDocFilter.SHARED;
            }
            this.filterBy = userOnPaperDocFilter;
            return this;
        }

        public Builder withLimit(Integer num) {
            String str;
            if (num.intValue() < 1) {
                str = "Number 'limit' is smaller than 1";
            } else {
                if (num.intValue() <= 1000) {
                    this.limit = num.intValue();
                    return this;
                }
                str = "Number 'limit' is larger than 1000";
            }
            jk.m6316(str);
            return null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListUsersOnPaperDocArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListUsersOnPaperDocArgs deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListUsersOnPaperDocArgs listUsersOnPaperDocArgs = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Integer num = 1000;
                UserOnPaperDocFilter userOnPaperDocFilter = UserOnPaperDocFilter.SHARED;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("doc_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("limit".equals(mo4081)) {
                        num = StoneSerializers.int32().deserialize(f61Var);
                    } else if ("filter_by".equals(mo4081)) {
                        userOnPaperDocFilter = UserOnPaperDocFilter.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    listUsersOnPaperDocArgs = new ListUsersOnPaperDocArgs(str2, num.intValue(), userOnPaperDocFilter);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(listUsersOnPaperDocArgs, listUsersOnPaperDocArgs.toStringMultiline());
                    return listUsersOnPaperDocArgs;
                }
                m5288 = "Required field \"doc_id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listUsersOnPaperDocArgs;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListUsersOnPaperDocArgs listUsersOnPaperDocArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("doc_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) listUsersOnPaperDocArgs.docId, w51Var);
            w51Var.mo5803("limit");
            StoneSerializers.int32().serialize((StoneSerializer<Integer>) Integer.valueOf(listUsersOnPaperDocArgs.limit), w51Var);
            w51Var.mo5803("filter_by");
            UserOnPaperDocFilter.Serializer.INSTANCE.serialize(listUsersOnPaperDocArgs.filterBy, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListUsersOnPaperDocArgs(String str) {
        this(str, 1000, UserOnPaperDocFilter.SHARED);
    }

    public ListUsersOnPaperDocArgs(String str, int i2, UserOnPaperDocFilter userOnPaperDocFilter) {
        super(str);
        if (i2 < 1) {
            jk.m6316("Number 'limit' is smaller than 1");
            throw null;
        }
        if (i2 > 1000) {
            jk.m6316("Number 'limit' is larger than 1000");
            throw null;
        }
        this.limit = i2;
        if (userOnPaperDocFilter != null) {
            this.filterBy = userOnPaperDocFilter;
        } else {
            jk.m6316("Required value for 'filterBy' is null");
            throw null;
        }
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public boolean equals(Object obj) {
        ListUsersOnPaperDocArgs listUsersOnPaperDocArgs;
        String str;
        String str2;
        UserOnPaperDocFilter userOnPaperDocFilter;
        UserOnPaperDocFilter userOnPaperDocFilter2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.docId) == (str2 = (listUsersOnPaperDocArgs = (ListUsersOnPaperDocArgs) obj).docId) || str.equals(str2)) && this.limit == listUsersOnPaperDocArgs.limit && ((userOnPaperDocFilter = this.filterBy) == (userOnPaperDocFilter2 = listUsersOnPaperDocArgs.filterBy) || userOnPaperDocFilter.equals(userOnPaperDocFilter2));
        }
        return true;
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String getDocId() {
        return this.docId;
    }

    public UserOnPaperDocFilter getFilterBy() {
        return this.filterBy;
    }

    public int getLimit() {
        return this.limit;
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{Integer.valueOf(this.limit), this.filterBy});
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
