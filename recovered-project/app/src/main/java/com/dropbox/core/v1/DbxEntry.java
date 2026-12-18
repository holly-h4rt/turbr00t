package com.dropbox.core.v1;

import com.dropbox.core.json.JsonArrayReader;
import com.dropbox.core.json.JsonDateReader;
import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.util.Collector;
import com.dropbox.core.util.DumpWriter;
import com.dropbox.core.util.Dumpable;
import com.dropbox.core.util.LangUtil;
import i.cu1;
import i.f61;
import i.mw;
import i.o61;
import i.vs1;
import i.z51;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class DbxEntry extends Dumpable implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final JsonReader.FieldMapping FM;
    private static final int FM_bytes = 1;
    private static final int FM_client_mtime = 9;
    private static final int FM_contents = 11;
    private static final int FM_hash = 10;
    private static final int FM_icon = 7;
    private static final int FM_is_deleted = 4;
    private static final int FM_is_dir = 3;
    private static final int FM_modified = 8;
    private static final int FM_path = 2;
    private static final int FM_photo_info = 12;
    private static final int FM_rev = 5;
    private static final int FM_size = 0;
    private static final int FM_thumb_exists = 6;
    private static final int FM_video_info = 13;
    public static final JsonReader<DbxEntry> Reader = new JsonReader<DbxEntry>() { // from class: com.dropbox.core.v1.DbxEntry.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public final DbxEntry read(f61 f61Var) {
            return DbxEntry.read(f61Var, null).entry;
        }
    };
    public static final JsonReader<DbxEntry> ReaderMaybeDeleted = new JsonReader<DbxEntry>() { // from class: com.dropbox.core.v1.DbxEntry.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public final DbxEntry read(f61 f61Var) {
            WithChildrenC readMaybeDeleted = DbxEntry.readMaybeDeleted(f61Var, null);
            if (readMaybeDeleted != null) {
                return readMaybeDeleted.entry;
            }
            return null;
        }
    };
    public static final long serialVersionUID = 0;
    public final String iconName;
    public final boolean mightHaveThumbnail;
    public final String name;
    public final String path;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class File extends DbxEntry {
        public static final JsonReader<File> Reader = new JsonReader<File>() { // from class: com.dropbox.core.v1.DbxEntry.File.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.json.JsonReader
            public final File read(f61 f61Var) {
                z51 mo5311 = f61Var.mo5311();
                DbxEntry dbxEntry = DbxEntry.read(f61Var, null).entry;
                if (dbxEntry instanceof File) {
                    return (File) dbxEntry;
                }
                mw.m7329("Expecting a file entry, got a folder entry", mo5311);
                return null;
            }
        };
        public static final JsonReader<File> ReaderMaybeDeleted = new JsonReader<File>() { // from class: com.dropbox.core.v1.DbxEntry.File.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.json.JsonReader
            public final File read(f61 f61Var) {
                z51 mo5311 = f61Var.mo5311();
                WithChildrenC _read = DbxEntry._read(f61Var, null, true);
                if (_read == null) {
                    return null;
                }
                DbxEntry dbxEntry = _read.entry;
                if (dbxEntry instanceof File) {
                    return (File) dbxEntry;
                }
                mw.m7329("Expecting a file entry, got a folder entry", mo5311);
                return null;
            }
        };
        public static final long serialVersionUID = 0;
        public final Date clientMtime;
        public final String humanSize;
        public final Date lastModified;
        public final long numBytes;
        public final PhotoInfo photoInfo;
        public final String rev;
        public final VideoInfo videoInfo;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static class Location extends Dumpable {
            public static JsonReader<Location> Reader = new JsonReader<Location>() { // from class: com.dropbox.core.v1.DbxEntry.File.Location.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.dropbox.core.json.JsonReader
                public Location read(f61 f61Var) {
                    if (!JsonReader.isArrayStart(f61Var)) {
                        JsonReader.skipValue(f61Var);
                        return null;
                    }
                    JsonReader.expectArrayStart(f61Var);
                    Location location = new Location(JsonReader.readDouble(f61Var), JsonReader.readDouble(f61Var));
                    JsonReader.expectArrayEnd(f61Var);
                    return location;
                }
            };
            public final double latitude;
            public final double longitude;

            public Location(double d, double d2) {
                this.latitude = d;
                this.longitude = d2;
            }

            @Override // com.dropbox.core.util.Dumpable
            public void dumpFields(DumpWriter dumpWriter) {
                dumpWriter.f("latitude").v(this.latitude);
                dumpWriter.f("longitude").v(this.longitude);
            }

            public boolean equals(Location location) {
                return this.latitude == location.latitude && this.longitude == location.longitude;
            }

            public boolean equals(Object obj) {
                return obj != null && getClass().equals(obj.getClass()) && equals((Location) obj);
            }

            public int hashCode() {
                long doubleToLongBits = Double.doubleToLongBits(this.latitude);
                long doubleToLongBits2 = Double.doubleToLongBits(this.longitude);
                return ((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 527) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static final class PhotoInfo extends Dumpable {
            public final Location location;
            public final Date timeTaken;
            public static JsonReader<PhotoInfo> Reader = new JsonReader<PhotoInfo>() { // from class: com.dropbox.core.v1.DbxEntry.File.PhotoInfo.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.dropbox.core.json.JsonReader
                public PhotoInfo read(f61 f61Var) {
                    JsonReader.expectObjectStart(f61Var);
                    Date date = null;
                    Location location = null;
                    while (((cu1) f61Var).f3865 == o61.f10578) {
                        String mo4081 = f61Var.mo4081();
                        JsonReader.nextToken(f61Var);
                        if (mo4081.equals("lat_long")) {
                            location = Location.Reader.read(f61Var);
                        } else if (mo4081.equals("time_taken")) {
                            date = JsonDateReader.Dropbox.readOptional(f61Var);
                        } else {
                            JsonReader.skipValue(f61Var);
                        }
                    }
                    JsonReader.expectObjectEnd(f61Var);
                    return new PhotoInfo(date, location);
                }
            };
            public static final PhotoInfo PENDING = new PhotoInfo(null, null);

            public PhotoInfo(Date date, Location location) {
                this.timeTaken = date;
                this.location = location;
            }

            @Override // com.dropbox.core.util.Dumpable
            public void dumpFields(DumpWriter dumpWriter) {
                dumpWriter.f("timeTaken").v(this.timeTaken);
                dumpWriter.f("location").v(this.location);
            }

            public boolean equals(PhotoInfo photoInfo) {
                PhotoInfo photoInfo2 = PENDING;
                if (photoInfo == photoInfo2 || this == photoInfo2) {
                    if (photoInfo == this) {
                        return true;
                    }
                } else if (LangUtil.nullableEquals(this.timeTaken, photoInfo.timeTaken) && LangUtil.nullableEquals(this.location, photoInfo.location)) {
                    return true;
                }
                return false;
            }

            public boolean equals(Object obj) {
                return obj != null && PhotoInfo.class.equals(obj.getClass()) && equals((PhotoInfo) obj);
            }

            public int hashCode() {
                return LangUtil.nullableHashCode(this.location) + (LangUtil.nullableHashCode(this.timeTaken) * 31);
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static final class VideoInfo extends Dumpable {
            public final Long duration;
            public final Location location;
            public final Date timeTaken;
            public static JsonReader<VideoInfo> Reader = new JsonReader<VideoInfo>() { // from class: com.dropbox.core.v1.DbxEntry.File.VideoInfo.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.dropbox.core.json.JsonReader
                public VideoInfo read(f61 f61Var) {
                    JsonReader.expectObjectStart(f61Var);
                    Date date = null;
                    Location location = null;
                    Long l = null;
                    while (((cu1) f61Var).f3865 == o61.f10578) {
                        String mo4081 = f61Var.mo4081();
                        JsonReader.nextToken(f61Var);
                        if (mo4081.equals("lat_long")) {
                            location = Location.Reader.read(f61Var);
                        } else if (mo4081.equals("time_taken")) {
                            date = JsonDateReader.Dropbox.readOptional(f61Var);
                        } else if (mo4081.equals("duration")) {
                            l = JsonReader.UnsignedLongReader.readOptional(f61Var);
                        } else {
                            JsonReader.skipValue(f61Var);
                        }
                    }
                    JsonReader.expectObjectEnd(f61Var);
                    return new VideoInfo(date, location, l);
                }
            };
            public static final VideoInfo PENDING = new VideoInfo(null, null, null);

            public VideoInfo(Date date, Location location, Long l) {
                this.timeTaken = date;
                this.location = location;
                this.duration = l;
            }

            @Override // com.dropbox.core.util.Dumpable
            public void dumpFields(DumpWriter dumpWriter) {
                dumpWriter.f("timeTaken").v(this.timeTaken);
                dumpWriter.f("location").v(this.location);
                dumpWriter.f("duration").v(this.duration);
            }

            public boolean equals(VideoInfo videoInfo) {
                VideoInfo videoInfo2 = PENDING;
                if (videoInfo == videoInfo2 || this == videoInfo2) {
                    if (videoInfo == this) {
                        return true;
                    }
                } else if (LangUtil.nullableEquals(this.timeTaken, videoInfo.timeTaken) && LangUtil.nullableEquals(this.location, videoInfo.location) && LangUtil.nullableEquals(this.duration, videoInfo.duration)) {
                    return true;
                }
                return false;
            }

            public boolean equals(Object obj) {
                return obj != null && VideoInfo.class.equals(obj.getClass()) && equals((VideoInfo) obj);
            }

            public int hashCode() {
                return LangUtil.nullableHashCode(this.duration) + ((LangUtil.nullableHashCode(this.location) + (LangUtil.nullableHashCode(this.timeTaken) * 31)) * 31);
            }
        }

        public File(String str, String str2, boolean z, long j, String str3, Date date, Date date2, String str4) {
            this(str, str2, z, j, str3, date, date2, str4, null, null);
        }

        public File(String str, String str2, boolean z, long j, String str3, Date date, Date date2, String str4, PhotoInfo photoInfo, VideoInfo videoInfo) {
            super(str, str2, z);
            this.numBytes = j;
            this.humanSize = str3;
            this.lastModified = date;
            this.clientMtime = date2;
            this.rev = str4;
            this.photoInfo = photoInfo;
            this.videoInfo = videoInfo;
        }

        private static <T extends Dumpable> void nullablePendingField(DumpWriter dumpWriter, String str, T t, T t2) {
            if (t != null) {
                dumpWriter.f(str);
                if (t == t2) {
                    dumpWriter.verbatim("pending");
                } else {
                    dumpWriter.v(t);
                }
            }
        }

        @Override // com.dropbox.core.v1.DbxEntry
        public File asFile() {
            return this;
        }

        @Override // com.dropbox.core.v1.DbxEntry
        public Folder asFolder() {
            throw new RuntimeException("not a folder");
        }

        @Override // com.dropbox.core.v1.DbxEntry, com.dropbox.core.util.Dumpable
        public void dumpFields(DumpWriter dumpWriter) {
            super.dumpFields(dumpWriter);
            dumpWriter.f("numBytes").v(this.numBytes);
            dumpWriter.f("humanSize").v(this.humanSize);
            dumpWriter.f("lastModified").v(this.lastModified);
            dumpWriter.f("clientMtime").v(this.clientMtime);
            dumpWriter.f("rev").v(this.rev);
            nullablePendingField(dumpWriter, "photoInfo", this.photoInfo, PhotoInfo.PENDING);
            nullablePendingField(dumpWriter, "videoInfo", this.videoInfo, VideoInfo.PENDING);
        }

        public boolean equals(File file) {
            return partialEquals(file) && this.numBytes == file.numBytes && this.humanSize.equals(file.humanSize) && this.lastModified.equals(file.lastModified) && this.clientMtime.equals(file.clientMtime) && this.rev.equals(file.rev) && LangUtil.nullableEquals(this.photoInfo, file.photoInfo) && LangUtil.nullableEquals(this.videoInfo, file.videoInfo);
        }

        public boolean equals(Object obj) {
            return obj != null && File.class.equals(obj.getClass()) && equals((File) obj);
        }

        @Override // com.dropbox.core.util.Dumpable
        public String getTypeName() {
            return "File";
        }

        public int hashCode() {
            return LangUtil.nullableHashCode(this.videoInfo) + ((LangUtil.nullableHashCode(this.photoInfo) + vs1.m9747((this.clientMtime.hashCode() + ((this.lastModified.hashCode() + (((partialHashCode() * 31) + ((int) this.numBytes)) * 31)) * 31)) * 31, 31, this.rev)) * 31);
        }

        @Override // com.dropbox.core.v1.DbxEntry
        public boolean isFile() {
            return true;
        }

        @Override // com.dropbox.core.v1.DbxEntry
        public boolean isFolder() {
            return false;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Folder extends DbxEntry {
        public static final JsonReader<Folder> Reader = new JsonReader<Folder>() { // from class: com.dropbox.core.v1.DbxEntry.Folder.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.json.JsonReader
            public final Folder read(f61 f61Var) {
                z51 mo5311 = f61Var.mo5311();
                DbxEntry dbxEntry = DbxEntry.read(f61Var, null).entry;
                if (dbxEntry instanceof Folder) {
                    return (Folder) dbxEntry;
                }
                mw.m7329("Expecting a file entry, got a folder entry", mo5311);
                return null;
            }
        };
        public static final long serialVersionUID = 0;

        public Folder(String str, String str2, boolean z) {
            super(str, str2, z);
        }

        @Override // com.dropbox.core.v1.DbxEntry
        public File asFile() {
            throw new RuntimeException("not a file");
        }

        @Override // com.dropbox.core.v1.DbxEntry
        public Folder asFolder() {
            return this;
        }

        public boolean equals(Folder folder) {
            return partialEquals(folder);
        }

        public boolean equals(Object obj) {
            return obj != null && Folder.class.equals(obj.getClass()) && equals((Folder) obj);
        }

        @Override // com.dropbox.core.util.Dumpable
        public String getTypeName() {
            return "Folder";
        }

        public int hashCode() {
            return partialHashCode();
        }

        @Override // com.dropbox.core.v1.DbxEntry
        public boolean isFile() {
            return false;
        }

        @Override // com.dropbox.core.v1.DbxEntry
        public boolean isFolder() {
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PendingReader<T> extends JsonReader<T> {
        private final T pendingValue;
        private final JsonReader<T> reader;

        public PendingReader(JsonReader<T> jsonReader, T t) {
            this.reader = jsonReader;
            this.pendingValue = t;
        }

        public static <T> PendingReader<T> mk(JsonReader<T> jsonReader, T t) {
            return new PendingReader<>(jsonReader, t);
        }

        @Override // com.dropbox.core.json.JsonReader
        public T read(f61 f61Var) {
            if (((cu1) f61Var).f3865 != o61.f10576) {
                return this.reader.read(f61Var);
            }
            if (!f61Var.mo5314().equals("pending")) {
                throw new JsonReadException("got a string, but the value wasn't \"pending\"", f61Var.mo5317());
            }
            f61Var.mo5318();
            return this.pendingValue;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class WithChildren extends Dumpable implements Serializable {
        public static final JsonReader<WithChildren> Reader = new JsonReader<WithChildren>() { // from class: com.dropbox.core.v1.DbxEntry.WithChildren.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.json.JsonReader
            public final WithChildren read(f61 f61Var) {
                WithChildrenC read = DbxEntry.read(f61Var, new Collector.ArrayListCollector());
                return new WithChildren(read.entry, read.hash, (List) read.children);
            }
        };
        public static final JsonReader<WithChildren> ReaderMaybeDeleted = new JsonReader<WithChildren>() { // from class: com.dropbox.core.v1.DbxEntry.WithChildren.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.json.JsonReader
            public final WithChildren read(f61 f61Var) {
                WithChildrenC readMaybeDeleted = DbxEntry.readMaybeDeleted(f61Var, new Collector.ArrayListCollector());
                if (readMaybeDeleted == null) {
                    return null;
                }
                return new WithChildren(readMaybeDeleted.entry, readMaybeDeleted.hash, (List) readMaybeDeleted.children);
            }
        };
        public static final long serialVersionUID = 0;
        public final List<DbxEntry> children;
        public final DbxEntry entry;
        public final String hash;

        public WithChildren(DbxEntry dbxEntry, String str, List<DbxEntry> list) {
            this.entry = dbxEntry;
            this.hash = str;
            this.children = list;
        }

        @Override // com.dropbox.core.util.Dumpable
        public void dumpFields(DumpWriter dumpWriter) {
            dumpWriter.v(this.entry);
            dumpWriter.f("hash").v(this.hash);
            dumpWriter.f("children").v(this.children);
        }

        public boolean equals(WithChildren withChildren) {
            List<DbxEntry> list = this.children;
            if (list != null) {
                if (!list.equals(withChildren.children)) {
                    return false;
                }
            } else if (withChildren.children != null) {
                return false;
            }
            if (!this.entry.equals(withChildren.entry)) {
                return false;
            }
            String str = this.hash;
            String str2 = withChildren.hash;
            if (str != null) {
                if (!str.equals(str2)) {
                    return false;
                }
            } else if (str2 != null) {
                return false;
            }
            return true;
        }

        public boolean equals(Object obj) {
            return obj != null && WithChildren.class.equals(obj.getClass()) && equals((WithChildren) obj);
        }

        public int hashCode() {
            int hashCode = this.entry.hashCode() * 31;
            String str = this.hash;
            int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
            List<DbxEntry> list = this.children;
            return hashCode2 + (list != null ? list.hashCode() : 0);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class WithChildrenC<C> extends Dumpable implements Serializable {
        public static final long serialVersionUID = 0;
        public final C children;
        public final DbxEntry entry;
        public final String hash;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static class Reader<C> extends JsonReader<WithChildrenC<C>> {
            private final Collector<DbxEntry, ? extends C> collector;

            public Reader(Collector<DbxEntry, ? extends C> collector) {
                this.collector = collector;
            }

            @Override // com.dropbox.core.json.JsonReader
            public final WithChildrenC<C> read(f61 f61Var) {
                return DbxEntry.read(f61Var, this.collector);
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static class ReaderMaybeDeleted<C> extends JsonReader<WithChildrenC<C>> {
            private final Collector<DbxEntry, ? extends C> collector;

            public ReaderMaybeDeleted(Collector<DbxEntry, ? extends C> collector) {
                this.collector = collector;
            }

            @Override // com.dropbox.core.json.JsonReader
            public final WithChildrenC<C> read(f61 f61Var) {
                return DbxEntry.readMaybeDeleted(f61Var, this.collector);
            }
        }

        public WithChildrenC(DbxEntry dbxEntry, String str, C c) {
            this.entry = dbxEntry;
            this.hash = str;
            this.children = c;
        }

        @Override // com.dropbox.core.util.Dumpable
        public void dumpFields(DumpWriter dumpWriter) {
            dumpWriter.v(this.entry);
            dumpWriter.f("hash").v(this.hash);
            if (this.children != null) {
                dumpWriter.f("children").verbatim(this.children.toString());
            }
        }

        public boolean equals(WithChildrenC<?> withChildrenC) {
            C c = this.children;
            if (c != null) {
                if (!c.equals(withChildrenC.children)) {
                    return false;
                }
            } else if (withChildrenC.children != null) {
                return false;
            }
            if (!this.entry.equals(withChildrenC.entry)) {
                return false;
            }
            String str = this.hash;
            String str2 = withChildrenC.hash;
            if (str != null) {
                if (!str.equals(str2)) {
                    return false;
                }
            } else if (str2 != null) {
                return false;
            }
            return true;
        }

        public boolean equals(Object obj) {
            return obj != null && WithChildrenC.class.equals(obj.getClass()) && equals((WithChildrenC<?>) obj);
        }

        public int hashCode() {
            int hashCode = this.entry.hashCode() * 31;
            String str = this.hash;
            int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
            C c = this.children;
            return hashCode2 + (c != null ? c.hashCode() : 0);
        }
    }

    static {
        JsonReader.FieldMapping.Builder builder = new JsonReader.FieldMapping.Builder();
        builder.add("size", 0);
        builder.add("bytes", 1);
        builder.add("path", 2);
        builder.add("is_dir", 3);
        builder.add("is_deleted", 4);
        builder.add("rev", 5);
        builder.add("thumb_exists", 6);
        builder.add("icon", 7);
        builder.add("modified", 8);
        builder.add("client_mtime", 9);
        builder.add("hash", 10);
        builder.add("contents", 11);
        builder.add("photo_info", 12);
        builder.add("video_info", 13);
        FM = builder.build();
    }

    private DbxEntry(String str, String str2, boolean z) {
        this.name = DbxPathV1.getName(str);
        this.path = str;
        this.iconName = str2;
        this.mightHaveThumbnail = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0032. Please report as an issue. */
    public static <C> WithChildrenC<C> _read(f61 f61Var, Collector<DbxEntry, ? extends C> collector, boolean z) {
        String str;
        DbxEntry file;
        String str2;
        String str3;
        long j;
        Date date;
        Date date2;
        String str4;
        Collector<DbxEntry, ? extends C> collector2 = collector;
        z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
        Object obj = null;
        Date date3 = null;
        Date date4 = null;
        String str5 = null;
        File.PhotoInfo photoInfo = null;
        String str6 = null;
        String str7 = null;
        Boolean bool = null;
        File.VideoInfo videoInfo = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        String str8 = null;
        String str9 = null;
        long j2 = -1;
        while (((cu1) f61Var).f3865 == o61.f10578) {
            String mo4081 = f61Var.mo4081();
            JsonReader.nextToken(f61Var);
            int i2 = FM.get(mo4081);
            switch (i2) {
                case -1:
                    str3 = str6;
                    j = j2;
                    date = date3;
                    date2 = date4;
                    String str10 = str9;
                    JsonReader.skipValue(f61Var);
                    str4 = str10;
                    str9 = str4;
                    date3 = date;
                    str6 = str3;
                    date4 = date2;
                    j2 = j;
                    collector2 = collector;
                case 0:
                    str3 = str6;
                    date = date3;
                    long j3 = j2;
                    date2 = date4;
                    j = j3;
                    str4 = JsonReader.StringReader.readField(f61Var, mo4081, str9);
                    str9 = str4;
                    date3 = date;
                    str6 = str3;
                    date4 = date2;
                    j2 = j;
                    collector2 = collector;
                case 1:
                    str3 = str6;
                    date = date3;
                    long j4 = j2;
                    date2 = date4;
                    j = JsonReader.readUnsignedLongField(f61Var, mo4081, j4);
                    str4 = str9;
                    str9 = str4;
                    date3 = date;
                    str6 = str3;
                    date4 = date2;
                    j2 = j;
                    collector2 = collector;
                case 2:
                    str6 = JsonReader.StringReader.readField(f61Var, mo4081, str6);
                    collector2 = collector;
                case 3:
                    str2 = str6;
                    bool2 = JsonReader.BooleanReader.readField(f61Var, mo4081, bool2);
                    str6 = str2;
                    collector2 = collector;
                case 4:
                    str2 = str6;
                    bool = JsonReader.BooleanReader.readField(f61Var, mo4081, bool);
                    str6 = str2;
                    collector2 = collector;
                case 5:
                    str2 = str6;
                    str8 = JsonReader.StringReader.readField(f61Var, mo4081, str8);
                    str6 = str2;
                    collector2 = collector;
                case 6:
                    str2 = str6;
                    bool3 = JsonReader.BooleanReader.readField(f61Var, mo4081, bool3);
                    str6 = str2;
                    collector2 = collector;
                case 7:
                    str2 = str6;
                    str7 = JsonReader.StringReader.readField(f61Var, mo4081, str7);
                    str6 = str2;
                    collector2 = collector;
                case 8:
                    str2 = str6;
                    date3 = JsonDateReader.Dropbox.readField(f61Var, mo4081, date3);
                    str6 = str2;
                    collector2 = collector;
                case 9:
                    str2 = str6;
                    date4 = JsonDateReader.Dropbox.readField(f61Var, mo4081, date4);
                    str6 = str2;
                    collector2 = collector;
                case 10:
                    str2 = str6;
                    if (collector2 == null) {
                        throw new JsonReadException("not expecting \"hash\" field, since we didn't ask for children", f61Var.mo5311());
                    }
                    str5 = JsonReader.StringReader.readField(f61Var, mo4081, str5);
                    str6 = str2;
                    collector2 = collector;
                case 11:
                    str2 = str6;
                    if (collector2 == null) {
                        throw new JsonReadException("not expecting \"contents\" field, since we didn't ask for children", f61Var.mo5311());
                    }
                    obj = JsonArrayReader.mk(Reader, collector2).readField(f61Var, mo4081, obj);
                    str6 = str2;
                    collector2 = collector;
                case 12:
                    str2 = str6;
                    photoInfo = (File.PhotoInfo) PendingReader.mk(File.PhotoInfo.Reader, File.PhotoInfo.PENDING).readField(f61Var, mo4081, photoInfo);
                    str6 = str2;
                    collector2 = collector;
                case 13:
                    try {
                        str2 = str6;
                        videoInfo = (File.VideoInfo) PendingReader.mk(File.VideoInfo.Reader, File.VideoInfo.PENDING).readField(f61Var, mo4081, videoInfo);
                        str6 = str2;
                        collector2 = collector;
                    } catch (JsonReadException e) {
                        throw e.addFieldContext(mo4081);
                    }
                default:
                    throw new AssertionError("bad index: " + i2 + ", field = \"" + mo4081 + "\"");
            }
        }
        String str11 = str6;
        long j5 = j2;
        Date date5 = date3;
        Date date6 = date4;
        String str12 = str9;
        JsonReader.expectObjectEnd(f61Var);
        if (str11 == null) {
            str = "missing field \"path\"";
        } else {
            if (str7 != null) {
                if (bool == null) {
                    bool = Boolean.FALSE;
                }
                Boolean bool4 = bool;
                if (bool2 == null) {
                    bool2 = Boolean.FALSE;
                }
                if (bool3 == null) {
                    bool3 = Boolean.FALSE;
                }
                if (bool2.booleanValue() && (obj != null || str5 != null)) {
                    if (str5 == null) {
                        str = "missing \"hash\", when we asked for children";
                    } else if (obj == null) {
                        str = "missing \"contents\", when we asked for children";
                    }
                }
                if (bool2.booleanValue()) {
                    file = new Folder(str11, str7, bool3.booleanValue());
                } else if (str12 == null) {
                    str = "missing \"size\" for a file entry";
                } else if (j5 == -1) {
                    str = "missing \"bytes\" for a file entry";
                } else if (date5 == null) {
                    str = "missing \"modified\" for a file entry";
                } else if (date6 == null) {
                    str = "missing \"client_mtime\" for a file entry";
                } else if (str8 != null) {
                    file = new File(str11, str7, bool3.booleanValue(), j5, str12, date5, date6, str8, photoInfo, videoInfo);
                } else {
                    str = "missing \"rev\" for a file entry";
                }
                if (!bool4.booleanValue()) {
                    return new WithChildrenC<>(file, str5, obj);
                }
                if (!z) {
                    str = "not expecting \"is_deleted\" entry here";
                }
                return null;
            }
            str = "missing field \"icon\"";
        }
        mw.m7329(str, expectObjectStart);
        return null;
    }

    public static <C> WithChildrenC<C> read(f61 f61Var, Collector<DbxEntry, ? extends C> collector) {
        return _read(f61Var, collector, false);
    }

    public static <C> WithChildrenC<C> readMaybeDeleted(f61 f61Var, Collector<DbxEntry, ? extends C> collector) {
        return _read(f61Var, collector, true);
    }

    public abstract File asFile();

    public abstract Folder asFolder();

    @Override // com.dropbox.core.util.Dumpable
    public void dumpFields(DumpWriter dumpWriter) {
        dumpWriter.v(this.path);
        dumpWriter.f("iconName").v(this.iconName);
        dumpWriter.f("mightHaveThumbnail").v(this.mightHaveThumbnail);
    }

    public abstract boolean isFile();

    public abstract boolean isFolder();

    public boolean partialEquals(DbxEntry dbxEntry) {
        return this.name.equals(dbxEntry.name) && this.path.equals(dbxEntry.path) && this.iconName.equals(dbxEntry.iconName) && this.mightHaveThumbnail == dbxEntry.mightHaveThumbnail;
    }

    public int partialHashCode() {
        return vs1.m9747(vs1.m9747(vs1.m9747(this.name.hashCode() * 31, 31, this.path), 31, this.iconName), 31, this.path) + (this.mightHaveThumbnail ? 1 : 0);
    }
}
