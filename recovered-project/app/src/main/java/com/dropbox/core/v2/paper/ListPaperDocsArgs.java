package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.ListPaperDocsFilterBy;
import com.dropbox.core.v2.paper.ListPaperDocsSortBy;
import com.dropbox.core.v2.paper.ListPaperDocsSortOrder;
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
public class ListPaperDocsArgs {
    protected final ListPaperDocsFilterBy filterBy;
    protected final int limit;
    protected final ListPaperDocsSortBy sortBy;
    protected final ListPaperDocsSortOrder sortOrder;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected ListPaperDocsFilterBy filterBy = ListPaperDocsFilterBy.DOCS_ACCESSED;
        protected ListPaperDocsSortBy sortBy = ListPaperDocsSortBy.ACCESSED;
        protected ListPaperDocsSortOrder sortOrder = ListPaperDocsSortOrder.ASCENDING;
        protected int limit = 1000;

        public ListPaperDocsArgs build() {
            return new ListPaperDocsArgs(this.filterBy, this.sortBy, this.sortOrder, this.limit);
        }

        public Builder withFilterBy(ListPaperDocsFilterBy listPaperDocsFilterBy) {
            if (listPaperDocsFilterBy == null) {
                listPaperDocsFilterBy = ListPaperDocsFilterBy.DOCS_ACCESSED;
            }
            this.filterBy = listPaperDocsFilterBy;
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

        public Builder withSortBy(ListPaperDocsSortBy listPaperDocsSortBy) {
            if (listPaperDocsSortBy == null) {
                listPaperDocsSortBy = ListPaperDocsSortBy.ACCESSED;
            }
            this.sortBy = listPaperDocsSortBy;
            return this;
        }

        public Builder withSortOrder(ListPaperDocsSortOrder listPaperDocsSortOrder) {
            if (listPaperDocsSortOrder == null) {
                listPaperDocsSortOrder = ListPaperDocsSortOrder.ASCENDING;
            }
            this.sortOrder = listPaperDocsSortOrder;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListPaperDocsArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListPaperDocsArgs deserialize(f61 f61Var, boolean z) {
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
            ListPaperDocsFilterBy listPaperDocsFilterBy = ListPaperDocsFilterBy.DOCS_ACCESSED;
            ListPaperDocsSortBy listPaperDocsSortBy = ListPaperDocsSortBy.ACCESSED;
            ListPaperDocsSortOrder listPaperDocsSortOrder = ListPaperDocsSortOrder.ASCENDING;
            Integer num = 1000;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("filter_by".equals(mo4081)) {
                    listPaperDocsFilterBy = ListPaperDocsFilterBy.Serializer.INSTANCE.deserialize(f61Var);
                } else if ("sort_by".equals(mo4081)) {
                    listPaperDocsSortBy = ListPaperDocsSortBy.Serializer.INSTANCE.deserialize(f61Var);
                } else if ("sort_order".equals(mo4081)) {
                    listPaperDocsSortOrder = ListPaperDocsSortOrder.Serializer.INSTANCE.deserialize(f61Var);
                } else if ("limit".equals(mo4081)) {
                    num = StoneSerializers.int32().deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            ListPaperDocsArgs listPaperDocsArgs = new ListPaperDocsArgs(listPaperDocsFilterBy, listPaperDocsSortBy, listPaperDocsSortOrder, num.intValue());
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(listPaperDocsArgs, listPaperDocsArgs.toStringMultiline());
            return listPaperDocsArgs;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListPaperDocsArgs listPaperDocsArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("filter_by");
            ListPaperDocsFilterBy.Serializer.INSTANCE.serialize(listPaperDocsArgs.filterBy, w51Var);
            w51Var.mo5803("sort_by");
            ListPaperDocsSortBy.Serializer.INSTANCE.serialize(listPaperDocsArgs.sortBy, w51Var);
            w51Var.mo5803("sort_order");
            ListPaperDocsSortOrder.Serializer.INSTANCE.serialize(listPaperDocsArgs.sortOrder, w51Var);
            w51Var.mo5803("limit");
            StoneSerializers.int32().serialize((StoneSerializer<Integer>) Integer.valueOf(listPaperDocsArgs.limit), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListPaperDocsArgs() {
        this(ListPaperDocsFilterBy.DOCS_ACCESSED, ListPaperDocsSortBy.ACCESSED, ListPaperDocsSortOrder.ASCENDING, 1000);
    }

    public ListPaperDocsArgs(ListPaperDocsFilterBy listPaperDocsFilterBy, ListPaperDocsSortBy listPaperDocsSortBy, ListPaperDocsSortOrder listPaperDocsSortOrder, int i2) {
        if (listPaperDocsFilterBy == null) {
            jk.m6316("Required value for 'filterBy' is null");
            throw null;
        }
        this.filterBy = listPaperDocsFilterBy;
        if (listPaperDocsSortBy == null) {
            jk.m6316("Required value for 'sortBy' is null");
            throw null;
        }
        this.sortBy = listPaperDocsSortBy;
        if (listPaperDocsSortOrder == null) {
            jk.m6316("Required value for 'sortOrder' is null");
            throw null;
        }
        this.sortOrder = listPaperDocsSortOrder;
        if (i2 < 1) {
            jk.m6316("Number 'limit' is smaller than 1");
            throw null;
        }
        if (i2 <= 1000) {
            this.limit = i2;
        } else {
            jk.m6316("Number 'limit' is larger than 1000");
            throw null;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        ListPaperDocsArgs listPaperDocsArgs;
        ListPaperDocsFilterBy listPaperDocsFilterBy;
        ListPaperDocsFilterBy listPaperDocsFilterBy2;
        ListPaperDocsSortBy listPaperDocsSortBy;
        ListPaperDocsSortBy listPaperDocsSortBy2;
        ListPaperDocsSortOrder listPaperDocsSortOrder;
        ListPaperDocsSortOrder listPaperDocsSortOrder2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((listPaperDocsFilterBy = this.filterBy) == (listPaperDocsFilterBy2 = (listPaperDocsArgs = (ListPaperDocsArgs) obj).filterBy) || listPaperDocsFilterBy.equals(listPaperDocsFilterBy2)) && (((listPaperDocsSortBy = this.sortBy) == (listPaperDocsSortBy2 = listPaperDocsArgs.sortBy) || listPaperDocsSortBy.equals(listPaperDocsSortBy2)) && (((listPaperDocsSortOrder = this.sortOrder) == (listPaperDocsSortOrder2 = listPaperDocsArgs.sortOrder) || listPaperDocsSortOrder.equals(listPaperDocsSortOrder2)) && this.limit == listPaperDocsArgs.limit));
        }
        return true;
    }

    public ListPaperDocsFilterBy getFilterBy() {
        return this.filterBy;
    }

    public int getLimit() {
        return this.limit;
    }

    public ListPaperDocsSortBy getSortBy() {
        return this.sortBy;
    }

    public ListPaperDocsSortOrder getSortOrder() {
        return this.sortOrder;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.filterBy, this.sortBy, this.sortOrder, Integer.valueOf(this.limit)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
