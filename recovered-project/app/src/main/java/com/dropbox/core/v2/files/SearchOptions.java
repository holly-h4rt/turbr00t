package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.FileCategory;
import com.dropbox.core.v2.files.FileStatus;
import com.dropbox.core.v2.files.SearchOrderBy;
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
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchOptions {
    protected final String accountId;
    protected final List<FileCategory> fileCategories;
    protected final List<String> fileExtensions;
    protected final FileStatus fileStatus;
    protected final boolean filenameOnly;
    protected final long maxResults;
    protected final SearchOrderBy orderBy;
    protected final String path;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String path = null;
        protected long maxResults = 100;
        protected SearchOrderBy orderBy = null;
        protected FileStatus fileStatus = FileStatus.ACTIVE;
        protected boolean filenameOnly = false;
        protected List<String> fileExtensions = null;
        protected List<FileCategory> fileCategories = null;
        protected String accountId = null;

        public SearchOptions build() {
            return new SearchOptions(this.path, this.maxResults, this.orderBy, this.fileStatus, this.filenameOnly, this.fileExtensions, this.fileCategories, this.accountId);
        }

        public Builder withAccountId(String str) {
            String str2;
            if (str != null) {
                if (str.length() >= 40) {
                    str2 = str.length() > 40 ? "String 'accountId' is longer than 40" : "String 'accountId' is shorter than 40";
                }
                jk.m6316(str2);
                return null;
            }
            this.accountId = str;
            return this;
        }

        public Builder withFileCategories(List<FileCategory> list) {
            if (list != null) {
                Iterator<FileCategory> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'fileCategories' is null");
                        return null;
                    }
                }
            }
            this.fileCategories = list;
            return this;
        }

        public Builder withFileExtensions(List<String> list) {
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'fileExtensions' is null");
                        return null;
                    }
                }
            }
            this.fileExtensions = list;
            return this;
        }

        public Builder withFileStatus(FileStatus fileStatus) {
            if (fileStatus == null) {
                fileStatus = FileStatus.ACTIVE;
            }
            this.fileStatus = fileStatus;
            return this;
        }

        public Builder withFilenameOnly(Boolean bool) {
            this.filenameOnly = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withMaxResults(Long l) {
            String str;
            if (l.longValue() < 1) {
                str = "Number 'maxResults' is smaller than 1L";
            } else {
                if (l.longValue() <= 1000) {
                    this.maxResults = l.longValue();
                    return this;
                }
                str = "Number 'maxResults' is larger than 1000L";
            }
            jk.m6316(str);
            return null;
        }

        public Builder withOrderBy(SearchOrderBy searchOrderBy) {
            this.orderBy = searchOrderBy;
            return this;
        }

        public Builder withPath(String str) {
            if (str == null || Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", str)) {
                this.path = str;
                return this;
            }
            jk.m6316("String 'path' does not match pattern");
            return null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SearchOptions> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SearchOptions deserialize(f61 f61Var, boolean z) {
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
            Long l = 100L;
            FileStatus fileStatus = FileStatus.ACTIVE;
            Boolean bool = Boolean.FALSE;
            SearchOrderBy searchOrderBy = null;
            List list = null;
            List list2 = null;
            String str2 = null;
            FileStatus fileStatus2 = fileStatus;
            String str3 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("path".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else if ("max_results".equals(mo4081)) {
                    l = StoneSerializers.uInt64().deserialize(f61Var);
                } else if ("order_by".equals(mo4081)) {
                    searchOrderBy = (SearchOrderBy) StoneSerializers.nullable(SearchOrderBy.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("file_status".equals(mo4081)) {
                    fileStatus2 = FileStatus.Serializer.INSTANCE.deserialize(f61Var);
                } else if ("filename_only".equals(mo4081)) {
                    bool = StoneSerializers.boolean_().deserialize(f61Var);
                } else if ("file_extensions".equals(mo4081)) {
                    list = (List) zw1.m10452(f61Var);
                } else if ("file_categories".equals(mo4081)) {
                    list2 = (List) StoneSerializers.nullable(StoneSerializers.list(FileCategory.Serializer.INSTANCE)).deserialize(f61Var);
                } else if ("account_id".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            SearchOptions searchOptions = new SearchOptions(str3, l.longValue(), searchOrderBy, fileStatus2, bool.booleanValue(), list, list2, str2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(searchOptions, searchOptions.toStringMultiline());
            return searchOptions;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SearchOptions searchOptions, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (searchOptions.path != null) {
                zw1.m10447("path", w51Var).serialize((StoneSerializer) searchOptions.path, w51Var);
            }
            w51Var.mo5803("max_results");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(searchOptions.maxResults), w51Var);
            if (searchOptions.orderBy != null) {
                w51Var.mo5803("order_by");
                StoneSerializers.nullable(SearchOrderBy.Serializer.INSTANCE).serialize((StoneSerializer) searchOptions.orderBy, w51Var);
            }
            w51Var.mo5803("file_status");
            FileStatus.Serializer.INSTANCE.serialize(searchOptions.fileStatus, w51Var);
            w51Var.mo5803("filename_only");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(searchOptions.filenameOnly), w51Var);
            if (searchOptions.fileExtensions != null) {
                zw1.m10454("file_extensions", w51Var).serialize((StoneSerializer) searchOptions.fileExtensions, w51Var);
            }
            if (searchOptions.fileCategories != null) {
                w51Var.mo5803("file_categories");
                StoneSerializers.nullable(StoneSerializers.list(FileCategory.Serializer.INSTANCE)).serialize((StoneSerializer) searchOptions.fileCategories, w51Var);
            }
            if (searchOptions.accountId != null) {
                zw1.m10447("account_id", w51Var).serialize((StoneSerializer) searchOptions.accountId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SearchOptions() {
        this(null, 100L, null, FileStatus.ACTIVE, false, null, null, null);
    }

    public SearchOptions(String str, long j, SearchOrderBy searchOrderBy, FileStatus fileStatus, boolean z, List<String> list, List<FileCategory> list2, String str2) {
        if (str != null && !Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        if (j < 1) {
            jk.m6316("Number 'maxResults' is smaller than 1L");
            throw null;
        }
        if (j > 1000) {
            jk.m6316("Number 'maxResults' is larger than 1000L");
            throw null;
        }
        this.maxResults = j;
        this.orderBy = searchOrderBy;
        if (fileStatus == null) {
            jk.m6316("Required value for 'fileStatus' is null");
            throw null;
        }
        this.fileStatus = fileStatus;
        this.filenameOnly = z;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'fileExtensions' is null");
                    throw null;
                }
            }
        }
        this.fileExtensions = list;
        if (list2 != null) {
            Iterator<FileCategory> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    jk.m6316("An item in list 'fileCategories' is null");
                    throw null;
                }
            }
        }
        this.fileCategories = list2;
        if (str2 != null) {
            if (str2.length() < 40) {
                jk.m6316("String 'accountId' is shorter than 40");
                throw null;
            }
            if (str2.length() > 40) {
                jk.m6316("String 'accountId' is longer than 40");
                throw null;
            }
        }
        this.accountId = str2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        SearchOptions searchOptions;
        String str;
        String str2;
        SearchOrderBy searchOrderBy;
        SearchOrderBy searchOrderBy2;
        FileStatus fileStatus;
        FileStatus fileStatus2;
        List<String> list;
        List<String> list2;
        List<FileCategory> list3;
        List<FileCategory> list4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.path) == (str2 = (searchOptions = (SearchOptions) obj).path) || (str != null && str.equals(str2))) && this.maxResults == searchOptions.maxResults && (((searchOrderBy = this.orderBy) == (searchOrderBy2 = searchOptions.orderBy) || (searchOrderBy != null && searchOrderBy.equals(searchOrderBy2))) && (((fileStatus = this.fileStatus) == (fileStatus2 = searchOptions.fileStatus) || fileStatus.equals(fileStatus2)) && this.filenameOnly == searchOptions.filenameOnly && (((list = this.fileExtensions) == (list2 = searchOptions.fileExtensions) || (list != null && list.equals(list2))) && ((list3 = this.fileCategories) == (list4 = searchOptions.fileCategories) || (list3 != null && list3.equals(list4)))))))) {
            String str3 = this.accountId;
            String str4 = searchOptions.accountId;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public List<FileCategory> getFileCategories() {
        return this.fileCategories;
    }

    public List<String> getFileExtensions() {
        return this.fileExtensions;
    }

    public FileStatus getFileStatus() {
        return this.fileStatus;
    }

    public boolean getFilenameOnly() {
        return this.filenameOnly;
    }

    public long getMaxResults() {
        return this.maxResults;
    }

    public SearchOrderBy getOrderBy() {
        return this.orderBy;
    }

    public String getPath() {
        return this.path;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, Long.valueOf(this.maxResults), this.orderBy, this.fileStatus, Boolean.valueOf(this.filenameOnly), this.fileExtensions, this.fileCategories, this.accountId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
