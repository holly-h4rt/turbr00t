package com.dropbox.core.v2.filerequests;

import acr.browser.lightning.view.BookmarksWriter;
import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.filerequests.FileRequestDeadline;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Date;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FileRequest {
    protected final Date created;
    protected final FileRequestDeadline deadline;
    protected final String description;
    protected final String destination;
    protected final long fileCount;
    protected final String id;
    protected final boolean isOpen;
    protected final String title;
    protected final String url;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected final Date created;
        protected FileRequestDeadline deadline;
        protected String description;
        protected String destination;
        protected final long fileCount;
        protected final String id;
        protected final boolean isOpen;
        protected final String title;
        protected final String url;

        public Builder(String str, String str2, String str3, Date date, boolean z, long j) {
            if (str == null) {
                jk.m6316("Required value for 'id' is null");
                throw null;
            }
            if (str.length() < 1) {
                jk.m6316("String 'id' is shorter than 1");
                throw null;
            }
            if (!Pattern.matches("[-_0-9a-zA-Z]+", str)) {
                jk.m6316("String 'id' does not match pattern");
                throw null;
            }
            this.id = str;
            if (str2 == null) {
                jk.m6316("Required value for 'url' is null");
                throw null;
            }
            if (str2.length() < 1) {
                jk.m6316("String 'url' is shorter than 1");
                throw null;
            }
            this.url = str2;
            if (str3 == null) {
                jk.m6316("Required value for 'title' is null");
                throw null;
            }
            if (str3.length() < 1) {
                jk.m6316("String 'title' is shorter than 1");
                throw null;
            }
            this.title = str3;
            if (date == null) {
                jk.m6316("Required value for 'created' is null");
                throw null;
            }
            this.created = LangUtil.truncateMillis(date);
            this.isOpen = z;
            this.fileCount = j;
            this.destination = null;
            this.deadline = null;
            this.description = null;
        }

        public FileRequest build() {
            return new FileRequest(this.id, this.url, this.title, this.created, this.isOpen, this.fileCount, this.destination, this.deadline, this.description);
        }

        public Builder withDeadline(FileRequestDeadline fileRequestDeadline) {
            this.deadline = fileRequestDeadline;
            return this;
        }

        public Builder withDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder withDestination(String str) {
            if (str == null || Pattern.matches("/(.|[\\r\\n])*", str)) {
                this.destination = str;
                return this;
            }
            jk.m6316("String 'destination' does not match pattern");
            return null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<FileRequest> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileRequest deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                Date date = null;
                Long l = null;
                String str5 = null;
                FileRequestDeadline fileRequestDeadline = null;
                String str6 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("url".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if (BookmarksWriter.TITLE.equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("created".equals(mo4081)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
                    } else if ("is_open".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("file_count".equals(mo4081)) {
                        l = StoneSerializers.int64().deserialize(f61Var);
                    } else if ("destination".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("deadline".equals(mo4081)) {
                        fileRequestDeadline = (FileRequestDeadline) StoneSerializers.nullableStruct(FileRequestDeadline.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("description".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"url\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"title\" missing.";
                } else if (date == null) {
                    m5288 = "Required field \"created\" missing.";
                } else if (bool == null) {
                    m5288 = "Required field \"is_open\" missing.";
                } else {
                    if (l != null) {
                        FileRequest fileRequest = new FileRequest(str2, str3, str4, date, bool.booleanValue(), l.longValue(), str5, fileRequestDeadline, str6);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(fileRequest, fileRequest.toStringMultiline());
                        return fileRequest;
                    }
                    m5288 = "Required field \"file_count\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileRequest fileRequest, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("id");
            zw1.m10459(zw1.m10459(StoneSerializers.string(), fileRequest.id, w51Var, "url"), fileRequest.url, w51Var, BookmarksWriter.TITLE).serialize((StoneSerializer) fileRequest.title, w51Var);
            w51Var.mo5803("created");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) fileRequest.created, w51Var);
            w51Var.mo5803("is_open");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(fileRequest.isOpen), w51Var);
            w51Var.mo5803("file_count");
            StoneSerializers.int64().serialize((StoneSerializer<Long>) Long.valueOf(fileRequest.fileCount), w51Var);
            if (fileRequest.destination != null) {
                zw1.m10447("destination", w51Var).serialize((StoneSerializer) fileRequest.destination, w51Var);
            }
            if (fileRequest.deadline != null) {
                w51Var.mo5803("deadline");
                StoneSerializers.nullableStruct(FileRequestDeadline.Serializer.INSTANCE).serialize((StructSerializer) fileRequest.deadline, w51Var);
            }
            if (fileRequest.description != null) {
                zw1.m10447("description", w51Var).serialize((StoneSerializer) fileRequest.description, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileRequest(String str, String str2, String str3, Date date, boolean z, long j) {
        this(str, str2, str3, date, z, j, null, null, null);
    }

    public FileRequest(String str, String str2, String str3, Date date, boolean z, long j, String str4, FileRequestDeadline fileRequestDeadline, String str5) {
        if (str == null) {
            jk.m6316("Required value for 'id' is null");
            throw null;
        }
        if (str.length() < 1) {
            jk.m6316("String 'id' is shorter than 1");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z]+", str)) {
            jk.m6316("String 'id' does not match pattern");
            throw null;
        }
        this.id = str;
        if (str2 == null) {
            jk.m6316("Required value for 'url' is null");
            throw null;
        }
        if (str2.length() < 1) {
            jk.m6316("String 'url' is shorter than 1");
            throw null;
        }
        this.url = str2;
        if (str3 == null) {
            jk.m6316("Required value for 'title' is null");
            throw null;
        }
        if (str3.length() < 1) {
            jk.m6316("String 'title' is shorter than 1");
            throw null;
        }
        this.title = str3;
        if (str4 != null && !Pattern.matches("/(.|[\\r\\n])*", str4)) {
            jk.m6316("String 'destination' does not match pattern");
            throw null;
        }
        this.destination = str4;
        if (date == null) {
            jk.m6316("Required value for 'created' is null");
            throw null;
        }
        this.created = LangUtil.truncateMillis(date);
        this.deadline = fileRequestDeadline;
        this.isOpen = z;
        this.fileCount = j;
        this.description = str5;
    }

    public static Builder newBuilder(String str, String str2, String str3, Date date, boolean z, long j) {
        return new Builder(str, str2, str3, date, z, j);
    }

    public boolean equals(Object obj) {
        FileRequest fileRequest;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Date date;
        Date date2;
        String str7;
        String str8;
        FileRequestDeadline fileRequestDeadline;
        FileRequestDeadline fileRequestDeadline2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.id) == (str2 = (fileRequest = (FileRequest) obj).id) || str.equals(str2)) && (((str3 = this.url) == (str4 = fileRequest.url) || str3.equals(str4)) && (((str5 = this.title) == (str6 = fileRequest.title) || str5.equals(str6)) && (((date = this.created) == (date2 = fileRequest.created) || date.equals(date2)) && this.isOpen == fileRequest.isOpen && this.fileCount == fileRequest.fileCount && (((str7 = this.destination) == (str8 = fileRequest.destination) || (str7 != null && str7.equals(str8))) && ((fileRequestDeadline = this.deadline) == (fileRequestDeadline2 = fileRequest.deadline) || (fileRequestDeadline != null && fileRequestDeadline.equals(fileRequestDeadline2))))))))) {
            String str9 = this.description;
            String str10 = fileRequest.description;
            if (str9 == str10) {
                return true;
            }
            if (str9 != null && str9.equals(str10)) {
                return true;
            }
        }
        return false;
    }

    public Date getCreated() {
        return this.created;
    }

    public FileRequestDeadline getDeadline() {
        return this.deadline;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDestination() {
        return this.destination;
    }

    public long getFileCount() {
        return this.fileCount;
    }

    public String getId() {
        return this.id;
    }

    public boolean getIsOpen() {
        return this.isOpen;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.url, this.title, this.destination, this.created, this.deadline, Boolean.valueOf(this.isOpen), Long.valueOf(this.fileCount), this.description});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
