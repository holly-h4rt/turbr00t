package com.dropbox.core.v1;

import com.dropbox.core.BadRequestException;
import com.dropbox.core.BadResponseException;
import com.dropbox.core.DbxException;
import com.dropbox.core.DbxHost;
import com.dropbox.core.DbxRequestConfig;
import com.dropbox.core.DbxRequestUtil;
import com.dropbox.core.DbxStreamWriter;
import com.dropbox.core.NetworkIOException;
import com.dropbox.core.NoThrowOutputStream;
import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.json.JsonArrayReader;
import com.dropbox.core.json.JsonDateReader;
import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.util.Collector;
import com.dropbox.core.util.CountingOutputStream;
import com.dropbox.core.util.DumpWriter;
import com.dropbox.core.util.Dumpable;
import com.dropbox.core.util.IOUtil;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.util.Maybe;
import com.dropbox.core.util.StringUtil;
import com.dropbox.core.v1.DbxDelta;
import com.dropbox.core.v1.DbxDeltaC;
import com.dropbox.core.v1.DbxEntry;
import com.google.android.gms.actions.SearchIntents;
import i.cu1;
import i.f30;
import i.f61;
import i.jk;
import i.mw;
import i.o61;
import i.z51;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.jsoup.helper.HttpConnection;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class DbxClientV1 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ChunkedUploadChunkSize = 4194304;
    private static final long ChunkedUploadThreshold = 8388608;
    private static JsonReader<String> LatestCursorReader = new JsonReader<String>() { // from class: com.dropbox.core.v1.DbxClientV1.11
        @Override // com.dropbox.core.json.JsonReader
        public String read(f61 f61Var) {
            z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
            String str = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                try {
                    if (mo4081.equals("cursor")) {
                        str = JsonReader.StringReader.readField(f61Var, mo4081, str);
                    } else {
                        JsonReader.skipValue(f61Var);
                    }
                } catch (JsonReadException e) {
                    throw e.addFieldContext(mo4081);
                }
            }
            JsonReader.expectObjectEnd(f61Var);
            if (str != null) {
                return str;
            }
            mw.m7329("missing field \"cursor\"", expectObjectStart);
            return null;
        }
    };
    public static final String USER_AGENT_ID = "Dropbox-Java-SDK";
    private final String accessToken;
    private final DbxHost host;
    private final DbxRequestConfig requestConfig;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class ChunkedUploadOutputStream extends OutputStream {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final byte[] chunk;
        private int chunkPos;
        private String uploadId;
        private long uploadOffset;

        private ChunkedUploadOutputStream(int i2) {
            this.chunkPos = 0;
            this.chunk = new byte[i2];
            this.chunkPos = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void finishChunk() {
            long j;
            if (this.chunkPos != 0) {
                final String str = this.uploadId;
                if (str == null) {
                    this.uploadId = (String) DbxRequestUtil.runAndRetry(3, new DbxRequestUtil.RequestMaker<String, RuntimeException>() { // from class: com.dropbox.core.v1.DbxClientV1.ChunkedUploadOutputStream.1
                        @Override // com.dropbox.core.DbxRequestUtil.RequestMaker
                        public String run() {
                            ChunkedUploadOutputStream chunkedUploadOutputStream = ChunkedUploadOutputStream.this;
                            return DbxClientV1.this.chunkedUploadFirst(chunkedUploadOutputStream.chunk, 0, ChunkedUploadOutputStream.this.chunkPos);
                        }
                    });
                    this.uploadOffset = this.chunkPos;
                } else {
                    final int i2 = 0;
                    while (true) {
                        long longValue = ((Long) DbxRequestUtil.runAndRetry(3, new DbxRequestUtil.RequestMaker<Long, RuntimeException>() { // from class: com.dropbox.core.v1.DbxClientV1.ChunkedUploadOutputStream.2
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // com.dropbox.core.DbxRequestUtil.RequestMaker
                            public Long run() {
                                ChunkedUploadOutputStream chunkedUploadOutputStream = ChunkedUploadOutputStream.this;
                                return Long.valueOf(DbxClientV1.this.chunkedUploadAppend(str, chunkedUploadOutputStream.uploadOffset, ChunkedUploadOutputStream.this.chunk, i2, ChunkedUploadOutputStream.this.chunkPos - i2));
                            }
                        })).longValue();
                        long j2 = this.uploadOffset;
                        j = this.chunkPos + j2;
                        if (longValue == -1) {
                            break;
                        } else {
                            i2 += (int) (longValue - j2);
                        }
                    }
                    this.uploadOffset = j;
                }
                this.chunkPos = 0;
            }
        }

        private void finishChunkIfNecessary() {
            if (this.chunkPos == this.chunk.length) {
                finishChunk();
            }
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream
        public void write(int i2) {
            byte[] bArr = this.chunk;
            int i3 = this.chunkPos;
            this.chunkPos = i3 + 1;
            bArr[i3] = (byte) i2;
            try {
                finishChunkIfNecessary();
            } catch (DbxException e) {
                throw new IODbxException(e);
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i2, int i3) {
            int i4 = i3 + i2;
            while (i2 < i4) {
                int min = Math.min(i4 - i2, this.chunk.length - this.chunkPos);
                System.arraycopy(bArr, i2, this.chunk, this.chunkPos, min);
                this.chunkPos += min;
                i2 += min;
                try {
                    finishChunkIfNecessary();
                } catch (DbxException e) {
                    throw new IODbxException(e);
                }
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ChunkedUploadState extends Dumpable {
        public static final JsonReader<ChunkedUploadState> Reader = new JsonReader<ChunkedUploadState>() { // from class: com.dropbox.core.v1.DbxClientV1.ChunkedUploadState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.json.JsonReader
            public ChunkedUploadState read(f61 f61Var) {
                String str;
                z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
                String str2 = null;
                long j = -1;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    try {
                        if (mo4081.equals("upload_id")) {
                            str2 = JsonReader.StringReader.readField(f61Var, mo4081, str2);
                        } else if (mo4081.equals("offset")) {
                            j = JsonReader.readUnsignedLongField(f61Var, mo4081, j);
                        } else {
                            JsonReader.skipValue(f61Var);
                        }
                    } catch (JsonReadException e) {
                        throw e.addFieldContext(mo4081);
                    }
                }
                JsonReader.expectObjectEnd(f61Var);
                if (str2 == null) {
                    str = "missing field \"upload_id\"";
                } else {
                    if (j != -1) {
                        return new ChunkedUploadState(str2, j);
                    }
                    str = "missing field \"offset\"";
                }
                mw.m7329(str, expectObjectStart);
                return null;
            }
        };
        public final long offset;
        public final String uploadId;

        public ChunkedUploadState(String str, long j) {
            if (str == null) {
                jk.m6316("'uploadId' can't be null");
                throw null;
            }
            if (str.length() == 0) {
                jk.m6316("'uploadId' can't be empty");
                throw null;
            }
            if (j < 0) {
                jk.m6316("'offset' can't be negative");
                throw null;
            }
            this.uploadId = str;
            this.offset = j;
        }

        @Override // com.dropbox.core.util.Dumpable
        public void dumpFields(DumpWriter dumpWriter) {
            dumpWriter.f("uploadId").v(this.uploadId);
            dumpWriter.f("offset").v(this.offset);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class ChunkedUploader extends Uploader {
        private final ChunkedUploadOutputStream body;
        private final long numBytes;
        private final String targetPath;
        private final DbxWriteMode writeMode;

        private ChunkedUploader(String str, DbxWriteMode dbxWriteMode, long j, ChunkedUploadOutputStream chunkedUploadOutputStream) {
            this.targetPath = str;
            this.writeMode = dbxWriteMode;
            this.numBytes = j;
            this.body = chunkedUploadOutputStream;
        }

        @Override // com.dropbox.core.v1.DbxClientV1.Uploader
        public void abort() {
        }

        @Override // com.dropbox.core.v1.DbxClientV1.Uploader
        public void close() {
        }

        @Override // com.dropbox.core.v1.DbxClientV1.Uploader
        public DbxEntry.File finish() {
            if (this.body.uploadId == null) {
                return DbxClientV1.this.uploadFileSingle(this.targetPath, this.writeMode, this.body.chunkPos, new DbxStreamWriter.ByteArrayCopier(this.body.chunk, 0, this.body.chunkPos));
            }
            final String str = this.body.uploadId;
            this.body.finishChunk();
            long j = this.numBytes;
            if (j == -1 || j == this.body.uploadOffset) {
                return (DbxEntry.File) DbxRequestUtil.runAndRetry(3, new DbxRequestUtil.RequestMaker<DbxEntry.File, RuntimeException>() { // from class: com.dropbox.core.v1.DbxClientV1.ChunkedUploader.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.dropbox.core.DbxRequestUtil.RequestMaker
                    public DbxEntry.File run() {
                        ChunkedUploader chunkedUploader = ChunkedUploader.this;
                        return DbxClientV1.this.chunkedUploadFinish(chunkedUploader.targetPath, ChunkedUploader.this.writeMode, str);
                    }
                });
            }
            throw new IllegalStateException("'numBytes' is " + this.numBytes + " but you wrote " + this.body.uploadOffset + " bytes");
        }

        @Override // com.dropbox.core.v1.DbxClientV1.Uploader
        public OutputStream getBody() {
            return this.body;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class CopyRef {
        public static final JsonReader<CopyRef> Reader = new JsonReader<CopyRef>() { // from class: com.dropbox.core.v1.DbxClientV1.CopyRef.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.json.JsonReader
            public CopyRef read(f61 f61Var) {
                String str;
                z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
                String str2 = null;
                Date date = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    try {
                        if (mo4081.equals("copy_ref")) {
                            str2 = JsonReader.StringReader.readField(f61Var, mo4081, str2);
                        } else if (mo4081.equals("expires")) {
                            date = JsonDateReader.Dropbox.readField(f61Var, mo4081, date);
                        } else {
                            JsonReader.skipValue(f61Var);
                        }
                    } catch (JsonReadException e) {
                        throw e.addFieldContext(mo4081);
                    }
                }
                JsonReader.expectObjectEnd(f61Var);
                if (str2 == null) {
                    str = "missing field \"copy_ref\"";
                } else {
                    if (date != null) {
                        return new CopyRef(str2, date);
                    }
                    str = "missing field \"expires\"";
                }
                mw.m7329(str, expectObjectStart);
                return null;
            }
        };
        public final Date expires;
        public final String id;

        private CopyRef(String str, Date date) {
            this.id = str;
            this.expires = date;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Downloader {
        public final InputStream body;
        public final DbxEntry.File metadata;

        public Downloader(DbxEntry.File file, InputStream inputStream) {
            this.metadata = file;
            this.body = inputStream;
        }

        public void close() {
            IOUtil.closeInput(this.body);
        }

        public DbxEntry.File copyBodyAndClose(OutputStream outputStream) {
            try {
                try {
                    IOUtil.copyStreamToStream(this.body, outputStream);
                    close();
                    return this.metadata;
                } catch (IOUtil.ReadException e) {
                    throw new NetworkIOException(e.getCause());
                } catch (IOUtil.WriteException e2) {
                    throw e2.getCause();
                }
            } catch (Throwable th) {
                close();
                throw th;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class IODbxException extends IOException {
        private static final long serialVersionUID = 0;
        public final DbxException underlying;

        public IODbxException(DbxException dbxException) {
            super(dbxException);
            this.underlying = dbxException;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class SingleUploader extends Uploader {
        private final CountingOutputStream body;
        private final long claimedBytes;
        private HttpRequestor.Uploader httpUploader;

        public SingleUploader(HttpRequestor.Uploader uploader, long j) {
            if (j < 0) {
                jk.m6316("'numBytes' must be greater than or equal to 0");
                throw null;
            }
            this.httpUploader = uploader;
            this.claimedBytes = j;
            this.body = new CountingOutputStream(uploader.getBody());
        }

        @Override // com.dropbox.core.v1.DbxClientV1.Uploader
        public void abort() {
            HttpRequestor.Uploader uploader = this.httpUploader;
            if (uploader == null) {
                jk.m6318("already called 'finish', 'abort', or 'close'");
            } else {
                this.httpUploader = null;
                uploader.abort();
            }
        }

        @Override // com.dropbox.core.v1.DbxClientV1.Uploader
        public void close() {
            if (this.httpUploader != null) {
                abort();
            }
        }

        @Override // com.dropbox.core.v1.DbxClientV1.Uploader
        public DbxEntry.File finish() {
            HttpRequestor.Uploader uploader = this.httpUploader;
            if (uploader == null) {
                jk.m6318("already called 'finish', 'abort', or 'close'");
                return null;
            }
            this.httpUploader = null;
            try {
                try {
                    final long bytesWritten = this.body.getBytesWritten();
                    if (this.claimedBytes == bytesWritten) {
                        HttpRequestor.Response finish = uploader.finish();
                        uploader.close();
                        return (DbxEntry.File) DbxRequestUtil.finishResponse(finish, new DbxRequestUtil.ResponseHandler<DbxEntry.File>() { // from class: com.dropbox.core.v1.DbxClientV1.SingleUploader.1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
                            public DbxEntry.File handle(HttpRequestor.Response response) {
                                if (response.getStatusCode() != 200) {
                                    throw DbxRequestUtil.unexpectedStatus(response);
                                }
                                DbxEntry.File file = (DbxEntry.File) DbxRequestUtil.readJsonFromResponse(DbxEntry.File.Reader, response);
                                if (file.numBytes == bytesWritten) {
                                    return file;
                                }
                                throw new BadResponseException(DbxRequestUtil.getRequestId(response), "we uploaded " + bytesWritten + ", but server returned metadata entry with file size " + file.numBytes);
                            }
                        });
                    }
                    uploader.abort();
                    throw new IllegalStateException("You said you were going to upload " + this.claimedBytes + " bytes, but you wrote " + bytesWritten + " bytes to the Uploader's 'body' stream.");
                } catch (IOException e) {
                    throw new NetworkIOException(e);
                }
            } catch (Throwable th) {
                uploader.close();
                throw th;
            }
        }

        @Override // com.dropbox.core.v1.DbxClientV1.Uploader
        public OutputStream getBody() {
            return this.body;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static abstract class Uploader {
        public abstract void abort();

        public abstract void close();

        public abstract DbxEntry.File finish();

        public abstract OutputStream getBody();
    }

    public DbxClientV1(DbxRequestConfig dbxRequestConfig, String str) {
        this(dbxRequestConfig, str, DbxHost.DEFAULT);
    }

    public DbxClientV1(DbxRequestConfig dbxRequestConfig, String str, DbxHost dbxHost) {
        if (dbxRequestConfig == null) {
            jk.m6316("'requestConfig' is null");
            throw null;
        }
        if (str == null) {
            jk.m6316("'accessToken' is null");
            throw null;
        }
        if (dbxHost == null) {
            jk.m6316("'host' is null");
            throw null;
        }
        this.requestConfig = dbxRequestConfig;
        this.accessToken = str;
        this.host = dbxHost;
    }

    private DbxDelta<DbxEntry> _getDelta(String str, String str2, boolean z) {
        return (DbxDelta) doPost(this.host.getApi(), "1/delta", new String[]{"cursor", str, "path_prefix", str2, "include_media_info", z ? "true" : null}, null, new DbxRequestUtil.ResponseHandler<DbxDelta<DbxEntry>>() { // from class: com.dropbox.core.v1.DbxClientV1.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public DbxDelta<DbxEntry> handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 200) {
                    return (DbxDelta) DbxRequestUtil.readJsonFromResponse(new DbxDelta.Reader(DbxEntry.Reader), response);
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    private <C> DbxDeltaC<C> _getDeltaC(final Collector<DbxDeltaC.Entry<DbxEntry>, C> collector, String str, String str2, boolean z) {
        return (DbxDeltaC) doPost(this.host.getApi(), "1/delta", new String[]{"cursor", str, "path_prefix", str2, "include_media_info", z ? "true" : null}, null, new DbxRequestUtil.ResponseHandler<DbxDeltaC<C>>() { // from class: com.dropbox.core.v1.DbxClientV1.9
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public DbxDeltaC<C> handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 200) {
                    return (DbxDeltaC) DbxRequestUtil.readJsonFromResponse(new DbxDeltaC.Reader(DbxEntry.Reader, collector), response);
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    private String _getDeltaLatestCursor(String str, boolean z) {
        return (String) doPost(this.host.getApi(), "1/delta/latest_cursor", new String[]{"path_prefix", str, "include_media_info", z ? "true" : null}, null, new DbxRequestUtil.ResponseHandler<String>() { // from class: com.dropbox.core.v1.DbxClientV1.10
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public String handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 200) {
                    return (String) DbxRequestUtil.readJsonFromResponse(DbxClientV1.LatestCursorReader, response);
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    private ChunkedUploadState chunkedUploadCheckForOffsetCorrection(HttpRequestor.Response response) {
        if (response.getStatusCode() != 400) {
            return null;
        }
        byte[] loadErrorBody = DbxRequestUtil.loadErrorBody(response);
        try {
            return ChunkedUploadState.Reader.readFully(loadErrorBody);
        } catch (JsonReadException unused) {
            String requestId = DbxRequestUtil.getRequestId(response);
            throw new BadRequestException(requestId, DbxRequestUtil.parseErrorBody(requestId, 400, loadErrorBody));
        }
    }

    private <E extends Throwable> HttpRequestor.Response chunkedUploadCommon(String[] strArr, long j, DbxStreamWriter<E> dbxStreamWriter) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpRequestor.Header(HttpConnection.CONTENT_TYPE, "application/octet-stream"));
        arrayList.add(new HttpRequestor.Header("Content-Length", Long.toString(j)));
        HttpRequestor.Uploader startPut = DbxRequestUtil.startPut(this.requestConfig, this.accessToken, USER_AGENT_ID, this.host.getContent(), "1/chunked_upload", strArr, arrayList);
        try {
            NoThrowOutputStream noThrowOutputStream = new NoThrowOutputStream(startPut.getBody());
            try {
                dbxStreamWriter.write(noThrowOutputStream);
                long bytesWritten = noThrowOutputStream.getBytesWritten();
                if (bytesWritten == j) {
                    try {
                        return startPut.finish();
                    } catch (IOException e) {
                        throw new NetworkIOException(e);
                    }
                }
                throw new IllegalStateException("'chunkSize' is " + j + ", but 'writer' only wrote " + bytesWritten + " bytes");
            } catch (NoThrowOutputStream.HiddenException e2) {
                if (e2.owner == noThrowOutputStream) {
                    throw new NetworkIOException(e2.getCause());
                }
                throw e2;
            }
        } finally {
            startPut.close();
        }
    }

    private ChunkedUploadState chunkedUploadParse200(HttpRequestor.Response response) {
        return (ChunkedUploadState) DbxRequestUtil.readJsonFromResponse(ChunkedUploadState.Reader, response);
    }

    private <T> T doGet(String str, String str2, String[] strArr, ArrayList<HttpRequestor.Header> arrayList, DbxRequestUtil.ResponseHandler<T> responseHandler) {
        return (T) DbxRequestUtil.doGet(this.requestConfig, this.accessToken, USER_AGENT_ID, str, str2, strArr, arrayList, responseHandler);
    }

    private <T> T getMetadataWithChildrenBase(String str, boolean z, final JsonReader<? extends T> jsonReader) {
        DbxPathV1.checkArg("path", str);
        return (T) doGet(this.host.getApi(), f30.m5292("1/metadata/auto", str), new String[]{"list", "true", "file_limit", "25000", "include_media_info", z ? "true" : null}, null, new DbxRequestUtil.ResponseHandler<T>() { // from class: com.dropbox.core.v1.DbxClientV1.2
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public T handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 404) {
                    return null;
                }
                if (response.getStatusCode() == 200) {
                    return (T) DbxRequestUtil.readJsonFromResponse(jsonReader, response);
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    private <T> Maybe<T> getMetadataWithChildrenIfChangedBase(String str, boolean z, String str2, final JsonReader<T> jsonReader) {
        String str3;
        if (str2 == null) {
            str3 = "'previousFolderHash' must not be null";
        } else {
            if (str2.length() != 0) {
                DbxPathV1.checkArg("path", str);
                return (Maybe) doGet(this.host.getApi(), f30.m5292("1/metadata/auto", str), new String[]{"list", "true", "file_limit", "25000", "hash", str2, "include_media_info", z ? "true" : null}, null, new DbxRequestUtil.ResponseHandler<Maybe<T>>() { // from class: com.dropbox.core.v1.DbxClientV1.3
                    @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
                    public Maybe<T> handle(HttpRequestor.Response response) {
                        Object readJsonFromResponse;
                        if (response.getStatusCode() == 404) {
                            readJsonFromResponse = null;
                        } else {
                            if (response.getStatusCode() == 304) {
                                return Maybe.Nothing();
                            }
                            if (response.getStatusCode() != 200) {
                                throw DbxRequestUtil.unexpectedStatus(response);
                            }
                            readJsonFromResponse = DbxRequestUtil.readJsonFromResponse(jsonReader, response);
                        }
                        return Maybe.Just(readJsonFromResponse);
                    }
                });
            }
            str3 = "'previousFolderHash' must not be empty";
        }
        jk.m6316(str3);
        return null;
    }

    private Downloader startGetSomething(final String str, final String[] strArr) {
        final String content = this.host.getContent();
        return (Downloader) DbxRequestUtil.runAndRetry(this.requestConfig.getMaxRetries(), new DbxRequestUtil.RequestMaker<Downloader, DbxException>() { // from class: com.dropbox.core.v1.DbxClientV1.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.DbxRequestUtil.RequestMaker
            public Downloader run() {
                HttpRequestor.Response startGet = DbxRequestUtil.startGet(DbxClientV1.this.requestConfig, DbxClientV1.this.accessToken, DbxClientV1.USER_AGENT_ID, content, str, strArr, null);
                try {
                    if (startGet.getStatusCode() == 404) {
                        return null;
                    }
                    if (startGet.getStatusCode() != 200) {
                        throw DbxRequestUtil.unexpectedStatus(startGet);
                    }
                    try {
                        return new Downloader(DbxEntry.File.Reader.readFully(DbxRequestUtil.getFirstHeader(startGet, "x-dropbox-metadata")), startGet.getBody());
                    } catch (JsonReadException e) {
                        throw new BadResponseException(DbxRequestUtil.getRequestId(startGet), "Bad JSON in X-Dropbox-Metadata header: " + e.getMessage(), e);
                    }
                } finally {
                    try {
                        startGet.getBody().close();
                    } catch (IOException unused) {
                    }
                }
            }
        });
    }

    public <E extends Throwable> long chunkedUploadAppend(String str, long j, long j2, DbxStreamWriter<E> dbxStreamWriter) {
        String str2;
        if (str == null) {
            str2 = "'uploadId' can't be null";
        } else if (str.length() == 0) {
            str2 = "'uploadId' can't be empty";
        } else {
            if (j >= 0) {
                HttpRequestor.Response chunkedUploadCommon = chunkedUploadCommon(new String[]{"upload_id", str, "offset", Long.toString(j)}, j2, dbxStreamWriter);
                String requestId = DbxRequestUtil.getRequestId(chunkedUploadCommon);
                try {
                    ChunkedUploadState chunkedUploadCheckForOffsetCorrection = chunkedUploadCheckForOffsetCorrection(chunkedUploadCommon);
                    long j3 = j2 + j;
                    if (chunkedUploadCheckForOffsetCorrection == null) {
                        if (chunkedUploadCommon.getStatusCode() != 200) {
                            throw DbxRequestUtil.unexpectedStatus(chunkedUploadCommon);
                        }
                        ChunkedUploadState chunkedUploadParse200 = chunkedUploadParse200(chunkedUploadCommon);
                        if (chunkedUploadParse200.offset == j3) {
                            IOUtil.closeInput(chunkedUploadCommon.getBody());
                            return -1L;
                        }
                        throw new BadResponseException(requestId, "Expected offset " + j3 + " bytes, but returned offset is " + chunkedUploadParse200.offset);
                    }
                    if (!chunkedUploadCheckForOffsetCorrection.uploadId.equals(str)) {
                        throw new BadResponseException(requestId, "uploadId mismatch: us=" + StringUtil.jq(str) + ", server=" + StringUtil.jq(chunkedUploadCheckForOffsetCorrection.uploadId));
                    }
                    long j4 = chunkedUploadCheckForOffsetCorrection.offset;
                    if (j4 == j) {
                        throw new BadResponseException(requestId, "Corrected offset is same as given: " + j);
                    }
                    if (j4 < j) {
                        throw new BadResponseException(requestId, "we were at offset " + j + ", server said " + chunkedUploadCheckForOffsetCorrection.offset);
                    }
                    if (j4 <= j3) {
                        return j4;
                    }
                    throw new BadResponseException(requestId, "we were at offset " + j + ", server said " + chunkedUploadCheckForOffsetCorrection.offset);
                } finally {
                    IOUtil.closeInput(chunkedUploadCommon.getBody());
                }
            }
            str2 = "'offset' can't be negative";
        }
        jk.m6316(str2);
        return 0L;
    }

    public long chunkedUploadAppend(String str, long j, byte[] bArr) {
        return chunkedUploadAppend(str, j, bArr, 0, bArr.length);
    }

    public long chunkedUploadAppend(String str, long j, byte[] bArr, int i2, int i3) {
        return chunkedUploadAppend(str, j, i3, new DbxStreamWriter.ByteArrayCopier(bArr, i2, i3));
    }

    public DbxEntry.File chunkedUploadFinish(String str, DbxWriteMode dbxWriteMode, String str2) {
        DbxPathV1.checkArgNonRoot("targetPath", str);
        return (DbxEntry.File) doPost(this.host.getContent(), "1/commit_chunked_upload/auto" + str, (String[]) LangUtil.arrayConcat(new String[]{"upload_id", str2}, dbxWriteMode.params), null, new DbxRequestUtil.ResponseHandler<DbxEntry.File>() { // from class: com.dropbox.core.v1.DbxClientV1.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public DbxEntry.File handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 200) {
                    return (DbxEntry.File) DbxRequestUtil.readJsonFromResponse(DbxEntry.File.Reader, response);
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    public <E extends Throwable> String chunkedUploadFirst(int i2, DbxStreamWriter<E> dbxStreamWriter) {
        long j = i2;
        HttpRequestor.Response chunkedUploadCommon = chunkedUploadCommon(new String[0], j, dbxStreamWriter);
        try {
            if (chunkedUploadCheckForOffsetCorrection(chunkedUploadCommon) != null) {
                throw new BadResponseException(DbxRequestUtil.getRequestId(chunkedUploadCommon), "Got offset correction response on first chunk.");
            }
            if (chunkedUploadCommon.getStatusCode() == 404) {
                throw new BadResponseException(DbxRequestUtil.getRequestId(chunkedUploadCommon), "Got a 404, but we didn't send an upload_id");
            }
            if (chunkedUploadCommon.getStatusCode() != 200) {
                throw DbxRequestUtil.unexpectedStatus(chunkedUploadCommon);
            }
            ChunkedUploadState chunkedUploadParse200 = chunkedUploadParse200(chunkedUploadCommon);
            if (chunkedUploadParse200.offset == j) {
                return chunkedUploadParse200.uploadId;
            }
            throw new BadResponseException(DbxRequestUtil.getRequestId(chunkedUploadCommon), "Sent " + i2 + " bytes, but returned offset is " + chunkedUploadParse200.offset);
        } finally {
            IOUtil.closeInput(chunkedUploadCommon.getBody());
        }
    }

    public String chunkedUploadFirst(byte[] bArr) {
        return chunkedUploadFirst(bArr, 0, bArr.length);
    }

    public String chunkedUploadFirst(byte[] bArr, int i2, int i3) {
        return chunkedUploadFirst(i3, new DbxStreamWriter.ByteArrayCopier(bArr, i2, i3));
    }

    public DbxEntry copy(String str, String str2) {
        DbxPathV1.checkArg("fromPath", str);
        DbxPathV1.checkArgNonRoot("toPath", str2);
        return (DbxEntry) doPost(this.host.getApi(), "1/fileops/copy", new String[]{"root", "auto", "from_path", str, "to_path", str2}, null, new DbxRequestUtil.ResponseHandler<DbxEntry>() { // from class: com.dropbox.core.v1.DbxClientV1.19
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public DbxEntry handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 403) {
                    return null;
                }
                if (response.getStatusCode() != 200) {
                    throw DbxRequestUtil.unexpectedStatus(response);
                }
                DbxEntry.WithChildren withChildren = (DbxEntry.WithChildren) DbxRequestUtil.readJsonFromResponse(DbxEntry.WithChildren.Reader, response);
                if (withChildren != null) {
                    return withChildren.entry;
                }
                return null;
            }
        });
    }

    public DbxEntry copyFromCopyRef(String str, String str2) {
        String str3;
        if (str == null) {
            str3 = "'copyRef' can't be null";
        } else {
            if (str.length() != 0) {
                DbxPathV1.checkArgNonRoot("toPath", str2);
                return (DbxEntry) doPost(this.host.getApi(), "1/fileops/copy", new String[]{"root", "auto", "from_copy_ref", str, "to_path", str2}, null, new DbxRequestUtil.ResponseHandler<DbxEntry>() { // from class: com.dropbox.core.v1.DbxClientV1.20
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
                    public DbxEntry handle(HttpRequestor.Response response) {
                        if (response.getStatusCode() != 200) {
                            throw DbxRequestUtil.unexpectedStatus(response);
                        }
                        DbxEntry.WithChildren withChildren = (DbxEntry.WithChildren) DbxRequestUtil.readJsonFromResponse(DbxEntry.WithChildren.Reader, response);
                        if (withChildren == null) {
                            return null;
                        }
                        return withChildren.entry;
                    }
                });
            }
            str3 = "'copyRef' can't be empty";
        }
        jk.m6316(str3);
        return null;
    }

    public String createCopyRef(String str) {
        DbxPathV1.checkArgNonRoot("path", str);
        return (String) doPost(this.host.getApi(), "1/copy_ref/auto" + str, null, null, new DbxRequestUtil.ResponseHandler<String>() { // from class: com.dropbox.core.v1.DbxClientV1.18
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public String handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 404) {
                    return null;
                }
                if (response.getStatusCode() == 200) {
                    return ((CopyRef) DbxRequestUtil.readJsonFromResponse(CopyRef.Reader, response)).id;
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    public DbxEntry.Folder createFolder(String str) {
        DbxPathV1.checkArgNonRoot("path", str);
        return (DbxEntry.Folder) doPost(this.host.getApi(), "1/fileops/create_folder", new String[]{"root", "auto", "path", str}, null, new DbxRequestUtil.ResponseHandler<DbxEntry.Folder>() { // from class: com.dropbox.core.v1.DbxClientV1.21
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public DbxEntry.Folder handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 403) {
                    return null;
                }
                if (response.getStatusCode() == 200) {
                    return (DbxEntry.Folder) DbxRequestUtil.readJsonFromResponse(DbxEntry.Folder.Reader, response);
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    public String createShareableUrl(String str) {
        DbxPathV1.checkArg("path", str);
        return (String) doPost(this.host.getApi(), "1/shares/auto" + str, new String[]{"short_url", "false"}, null, new DbxRequestUtil.ResponseHandler<String>() { // from class: com.dropbox.core.v1.DbxClientV1.16
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public String handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 404) {
                    return null;
                }
                if (response.getStatusCode() == 200) {
                    return ((DbxUrlWithExpiration) DbxRequestUtil.readJsonFromResponse(DbxUrlWithExpiration.Reader, response)).url;
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    public DbxUrlWithExpiration createTemporaryDirectUrl(String str) {
        DbxPathV1.checkArgNonRoot("path", str);
        return (DbxUrlWithExpiration) doPost(this.host.getApi(), "1/media/auto" + str, null, null, new DbxRequestUtil.ResponseHandler<DbxUrlWithExpiration>() { // from class: com.dropbox.core.v1.DbxClientV1.17
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public DbxUrlWithExpiration handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 404) {
                    return null;
                }
                if (response.getStatusCode() == 200) {
                    return (DbxUrlWithExpiration) DbxRequestUtil.readJsonFromResponse(DbxUrlWithExpiration.Reader, response);
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    public void delete(String str) {
        DbxPathV1.checkArgNonRoot("path", str);
        doPost(this.host.getApi(), "1/fileops/delete", new String[]{"root", "auto", "path", str}, null, new DbxRequestUtil.ResponseHandler<Void>() { // from class: com.dropbox.core.v1.DbxClientV1.22
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public Void handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 200) {
                    return null;
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    public void disableAccessToken() {
        doPost(this.host.getApi(), "1/disable_access_token", null, null, new DbxRequestUtil.ResponseHandler<Void>() { // from class: com.dropbox.core.v1.DbxClientV1.5
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public Void handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 200) {
                    return null;
                }
                throw new BadResponseException(DbxRequestUtil.getRequestId(response), "unexpected response code: " + response.getStatusCode());
            }
        });
    }

    public <T> T doPost(String str, String str2, String[] strArr, ArrayList<HttpRequestor.Header> arrayList, DbxRequestUtil.ResponseHandler<T> responseHandler) {
        return (T) DbxRequestUtil.doPost(this.requestConfig, this.accessToken, USER_AGENT_ID, str, str2, strArr, arrayList, responseHandler);
    }

    public <E extends Throwable> DbxEntry.File finishUploadFile(Uploader uploader, DbxStreamWriter<E> dbxStreamWriter) {
        NoThrowOutputStream noThrowOutputStream = new NoThrowOutputStream(uploader.getBody());
        try {
            try {
                dbxStreamWriter.write(noThrowOutputStream);
                return uploader.finish();
            } catch (NoThrowOutputStream.HiddenException e) {
                if (e.owner == noThrowOutputStream) {
                    throw new NetworkIOException(e.getCause());
                }
                throw e;
            }
        } finally {
            uploader.close();
        }
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public DbxAccountInfo getAccountInfo() {
        return (DbxAccountInfo) doGet(this.host.getApi(), "1/account/info", null, null, new DbxRequestUtil.ResponseHandler<DbxAccountInfo>() { // from class: com.dropbox.core.v1.DbxClientV1.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public DbxAccountInfo handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 200) {
                    return (DbxAccountInfo) DbxRequestUtil.readJsonFromResponse(DbxAccountInfo.Reader, response);
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    public DbxDelta<DbxEntry> getDelta(String str) {
        return getDelta(str, false);
    }

    public DbxDelta<DbxEntry> getDelta(String str, boolean z) {
        return _getDelta(str, null, z);
    }

    public <C> DbxDeltaC<C> getDeltaC(Collector<DbxDeltaC.Entry<DbxEntry>, C> collector, String str) {
        return getDeltaC(collector, str, false);
    }

    public <C> DbxDeltaC<C> getDeltaC(Collector<DbxDeltaC.Entry<DbxEntry>, C> collector, String str, boolean z) {
        return _getDeltaC(collector, str, null, z);
    }

    public <C> DbxDeltaC<C> getDeltaCWithPathPrefix(Collector<DbxDeltaC.Entry<DbxEntry>, C> collector, String str, String str2) {
        return getDeltaCWithPathPrefix(collector, str, str2, false);
    }

    public <C> DbxDeltaC<C> getDeltaCWithPathPrefix(Collector<DbxDeltaC.Entry<DbxEntry>, C> collector, String str, String str2, boolean z) {
        DbxPathV1.checkArg("path", str2);
        return _getDeltaC(collector, str, str2, z);
    }

    public String getDeltaLatestCursor() {
        return _getDeltaLatestCursor(null, false);
    }

    public String getDeltaLatestCursor(boolean z) {
        return _getDeltaLatestCursor(null, z);
    }

    public String getDeltaLatestCursorWithPathPrefix(String str) {
        return getDeltaLatestCursorWithPathPrefix(str, false);
    }

    public String getDeltaLatestCursorWithPathPrefix(String str, boolean z) {
        DbxPathV1.checkArg("path", str);
        return _getDeltaLatestCursor(str, z);
    }

    public DbxDelta<DbxEntry> getDeltaWithPathPrefix(String str, String str2) {
        DbxPathV1.checkArg("path", str2);
        return _getDelta(str, str2, false);
    }

    public DbxDelta<DbxEntry> getDeltaWithPathPrefix(String str, String str2, boolean z) {
        DbxPathV1.checkArg("path", str2);
        return _getDelta(str, str2, z);
    }

    public DbxEntry.File getFile(String str, String str2, OutputStream outputStream) {
        Downloader startGetFile = startGetFile(str, str2);
        if (startGetFile == null) {
            return null;
        }
        return startGetFile.copyBodyAndClose(outputStream);
    }

    public DbxHost getHost() {
        return this.host;
    }

    public DbxLongpollDeltaResult getLongpollDelta(String str, int i2) {
        String str2;
        if (str == null) {
            str2 = "'cursor' can't be null";
        } else {
            if (i2 >= 30 && i2 <= 480) {
                return (DbxLongpollDeltaResult) DbxRequestUtil.doGet(getRequestConfig(), getAccessToken(), USER_AGENT_ID, this.host.getNotify(), "1/longpoll_delta", new String[]{"cursor", str, "timeout", Integer.toString(i2)}, null, new DbxRequestUtil.ResponseHandler<DbxLongpollDeltaResult>() { // from class: com.dropbox.core.v1.DbxClientV1.12
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
                    public DbxLongpollDeltaResult handle(HttpRequestor.Response response) {
                        if (response.getStatusCode() == 200) {
                            return (DbxLongpollDeltaResult) DbxRequestUtil.readJsonFromResponse(DbxLongpollDeltaResult.Reader, response);
                        }
                        throw DbxRequestUtil.unexpectedStatus(response);
                    }
                });
            }
            str2 = "'timeout' must be >=30 and <= 480";
        }
        jk.m6316(str2);
        return null;
    }

    public DbxEntry getMetadata(String str) {
        return getMetadata(str, false);
    }

    public DbxEntry getMetadata(String str, boolean z) {
        DbxPathV1.checkArg("path", str);
        return (DbxEntry) doGet(this.host.getApi(), f30.m5292("1/metadata/auto", str), new String[]{"list", "false", "include_media_info", z ? "true" : null}, null, new DbxRequestUtil.ResponseHandler<DbxEntry>() { // from class: com.dropbox.core.v1.DbxClientV1.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public DbxEntry handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 404) {
                    return null;
                }
                if (response.getStatusCode() == 200) {
                    return (DbxEntry) DbxRequestUtil.readJsonFromResponse(DbxEntry.ReaderMaybeDeleted, response);
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    public DbxEntry.WithChildren getMetadataWithChildren(String str) {
        return getMetadataWithChildren(str, false);
    }

    public DbxEntry.WithChildren getMetadataWithChildren(String str, boolean z) {
        return (DbxEntry.WithChildren) getMetadataWithChildrenBase(str, z, DbxEntry.WithChildren.ReaderMaybeDeleted);
    }

    public <C> DbxEntry.WithChildrenC<C> getMetadataWithChildrenC(String str, Collector<DbxEntry, ? extends C> collector) {
        return getMetadataWithChildrenC(str, false, collector);
    }

    public <C> DbxEntry.WithChildrenC<C> getMetadataWithChildrenC(String str, boolean z, Collector<DbxEntry, ? extends C> collector) {
        return (DbxEntry.WithChildrenC) getMetadataWithChildrenBase(str, z, new DbxEntry.WithChildrenC.ReaderMaybeDeleted(collector));
    }

    public Maybe<DbxEntry.WithChildren> getMetadataWithChildrenIfChanged(String str, String str2) {
        return getMetadataWithChildrenIfChanged(str, false, str2);
    }

    public Maybe<DbxEntry.WithChildren> getMetadataWithChildrenIfChanged(String str, boolean z, String str2) {
        return getMetadataWithChildrenIfChangedBase(str, z, str2, DbxEntry.WithChildren.ReaderMaybeDeleted);
    }

    public <C> Maybe<DbxEntry.WithChildrenC<C>> getMetadataWithChildrenIfChangedC(String str, String str2, Collector<DbxEntry, ? extends C> collector) {
        return getMetadataWithChildrenIfChangedC(str, false, str2, collector);
    }

    public <C> Maybe<DbxEntry.WithChildrenC<C>> getMetadataWithChildrenIfChangedC(String str, boolean z, String str2, Collector<DbxEntry, ? extends C> collector) {
        return getMetadataWithChildrenIfChangedBase(str, z, str2, new DbxEntry.WithChildrenC.ReaderMaybeDeleted(collector));
    }

    public DbxRequestConfig getRequestConfig() {
        return this.requestConfig;
    }

    public List<DbxEntry.File> getRevisions(String str) {
        DbxPathV1.checkArgNonRoot("path", str);
        return (List) doGet(this.host.getApi(), "1/revisions/auto" + str, null, null, new DbxRequestUtil.ResponseHandler<List<DbxEntry.File>>() { // from class: com.dropbox.core.v1.DbxClientV1.13
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public List<DbxEntry.File> handle(HttpRequestor.Response response) {
                if (response.getStatusCode() != 200) {
                    throw DbxRequestUtil.unexpectedStatus(response);
                }
                return (List) DbxRequestUtil.readJsonFromResponse(JsonArrayReader.mk(DbxEntry.File.ReaderMaybeDeleted, Collector.NullSkipper.mk(new Collector.ArrayListCollector())), response);
            }
        });
    }

    public DbxEntry.File getThumbnail(DbxThumbnailSize dbxThumbnailSize, DbxThumbnailFormat dbxThumbnailFormat, String str, String str2, OutputStream outputStream) {
        if (outputStream == null) {
            jk.m6316("'target' can't be null");
            return null;
        }
        Downloader startGetThumbnail = startGetThumbnail(dbxThumbnailSize, dbxThumbnailFormat, str, str2);
        if (startGetThumbnail != null) {
            return startGetThumbnail.copyBodyAndClose(outputStream);
        }
        return null;
    }

    public DbxEntry move(String str, String str2) {
        DbxPathV1.checkArgNonRoot("fromPath", str);
        DbxPathV1.checkArgNonRoot("toPath", str2);
        return (DbxEntry) doPost(this.host.getApi(), "1/fileops/move", new String[]{"root", "auto", "from_path", str, "to_path", str2}, null, new DbxRequestUtil.ResponseHandler<DbxEntry>() { // from class: com.dropbox.core.v1.DbxClientV1.23
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public DbxEntry handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 403) {
                    return null;
                }
                if (response.getStatusCode() != 200) {
                    throw DbxRequestUtil.unexpectedStatus(response);
                }
                DbxEntry.WithChildren withChildren = (DbxEntry.WithChildren) DbxRequestUtil.readJsonFromResponse(DbxEntry.WithChildren.Reader, response);
                if (withChildren != null) {
                    return withChildren.entry;
                }
                return null;
            }
        });
    }

    public DbxEntry.File restoreFile(String str, String str2) {
        String str3;
        DbxPathV1.checkArgNonRoot("path", str);
        if (str2 == null) {
            str3 = "'rev' can't be null";
        } else {
            if (str2.length() != 0) {
                return (DbxEntry.File) doGet(this.host.getApi(), f30.m5292("1/restore/auto", str), new String[]{"rev", str2}, null, new DbxRequestUtil.ResponseHandler<DbxEntry.File>() { // from class: com.dropbox.core.v1.DbxClientV1.14
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
                    public DbxEntry.File handle(HttpRequestor.Response response) {
                        if (response.getStatusCode() == 404) {
                            return null;
                        }
                        if (response.getStatusCode() == 200) {
                            return (DbxEntry.File) DbxRequestUtil.readJsonFromResponse(DbxEntry.File.Reader, response);
                        }
                        throw DbxRequestUtil.unexpectedStatus(response);
                    }
                });
            }
            str3 = "'rev' can't be empty";
        }
        jk.m6316(str3);
        return null;
    }

    public List<DbxEntry> searchFileAndFolderNames(String str, String str2) {
        String str3;
        DbxPathV1.checkArg("basePath", str);
        if (str2 == null) {
            str3 = "'query' can't be null";
        } else {
            if (str2.length() != 0) {
                return (List) doPost(this.host.getApi(), f30.m5292("1/search/auto", str), new String[]{SearchIntents.EXTRA_QUERY, str2}, null, new DbxRequestUtil.ResponseHandler<List<DbxEntry>>() { // from class: com.dropbox.core.v1.DbxClientV1.15
                    @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
                    public List<DbxEntry> handle(HttpRequestor.Response response) {
                        if (response.getStatusCode() == 200) {
                            return (List) DbxRequestUtil.readJsonFromResponse(JsonArrayReader.mk(DbxEntry.Reader), response);
                        }
                        throw DbxRequestUtil.unexpectedStatus(response);
                    }
                });
            }
            str3 = "'query' can't be empty";
        }
        jk.m6316(str3);
        return null;
    }

    public Downloader startGetFile(String str, String str2) {
        DbxPathV1.checkArgNonRoot("path", str);
        return startGetSomething("1/files/auto" + str, new String[]{"rev", str2});
    }

    public Downloader startGetThumbnail(DbxThumbnailSize dbxThumbnailSize, DbxThumbnailFormat dbxThumbnailFormat, String str, String str2) {
        String str3;
        DbxPathV1.checkArgNonRoot("path", str);
        if (dbxThumbnailSize == null) {
            str3 = "'size' can't be null";
        } else {
            if (dbxThumbnailFormat != null) {
                return startGetSomething(f30.m5292("1/thumbnails/auto", str), new String[]{"size", dbxThumbnailSize.ident, "format", dbxThumbnailFormat.ident, "rev", str2});
            }
            str3 = "'format' can't be null";
        }
        jk.m6316(str3);
        return null;
    }

    public Uploader startUploadFile(String str, DbxWriteMode dbxWriteMode, long j) {
        if (j < 0) {
            if (j != -1) {
                jk.m6316(f30.m5270(j, "numBytes must be -1 or greater; given "));
                return null;
            }
        } else if (j <= ChunkedUploadThreshold) {
            return startUploadFileSingle(str, dbxWriteMode, j);
        }
        return startUploadFileChunked(str, dbxWriteMode, j);
    }

    public Uploader startUploadFileChunked(int i2, String str, DbxWriteMode dbxWriteMode, long j) {
        DbxPathV1.checkArg("targetPath", str);
        if (dbxWriteMode != null) {
            return new ChunkedUploader(str, dbxWriteMode, j, new ChunkedUploadOutputStream(i2));
        }
        jk.m6316("'writeMode' can't be null");
        return null;
    }

    public Uploader startUploadFileChunked(String str, DbxWriteMode dbxWriteMode, long j) {
        return startUploadFileChunked(ChunkedUploadChunkSize, str, dbxWriteMode, j);
    }

    public Uploader startUploadFileSingle(String str, DbxWriteMode dbxWriteMode, long j) {
        DbxPathV1.checkArg("targetPath", str);
        if (j < 0) {
            jk.m6316("numBytes must be zero or greater");
            return null;
        }
        String content = this.host.getContent();
        String m5292 = f30.m5292("1/files_put/auto", str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpRequestor.Header(HttpConnection.CONTENT_TYPE, "application/octet-stream"));
        arrayList.add(new HttpRequestor.Header("Content-Length", Long.toString(j)));
        return new SingleUploader(DbxRequestUtil.startPut(this.requestConfig, this.accessToken, USER_AGENT_ID, content, m5292, dbxWriteMode.params, arrayList), j);
    }

    public <E extends Throwable> DbxEntry.File uploadFile(String str, DbxWriteMode dbxWriteMode, long j, DbxStreamWriter<E> dbxStreamWriter) {
        return finishUploadFile(startUploadFile(str, dbxWriteMode, j), dbxStreamWriter);
    }

    public DbxEntry.File uploadFile(String str, DbxWriteMode dbxWriteMode, long j, InputStream inputStream) {
        return uploadFile(str, dbxWriteMode, j, new DbxStreamWriter.InputStreamCopier(inputStream));
    }

    public <E extends Throwable> DbxEntry.File uploadFileChunked(int i2, String str, DbxWriteMode dbxWriteMode, long j, DbxStreamWriter<E> dbxStreamWriter) {
        return finishUploadFile(startUploadFileChunked(i2, str, dbxWriteMode, j), dbxStreamWriter);
    }

    public <E extends Throwable> DbxEntry.File uploadFileChunked(String str, DbxWriteMode dbxWriteMode, long j, DbxStreamWriter<E> dbxStreamWriter) {
        return finishUploadFile(startUploadFileChunked(str, dbxWriteMode, j), dbxStreamWriter);
    }

    public <E extends Throwable> DbxEntry.File uploadFileSingle(String str, DbxWriteMode dbxWriteMode, long j, DbxStreamWriter<E> dbxStreamWriter) {
        return finishUploadFile(startUploadFileSingle(str, dbxWriteMode, j), dbxStreamWriter);
    }
}
