package com.aspsine.multithreaddownload;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.pdf.PdfRenderer;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import com.aspsine.multithreaddownload.util.Credential;
import com.aspsine.multithreaddownload.util.Resume;
import com.frostwire.jlibtorrent.Priority;
import com.turbr00t.idm.R;
import i.d43;
import i.lx0;
import i.mz;
import i.ox0;
import i.t2;
import i.t80;
import i.yv2;
import i.zi2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.zip.ZipFile;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DownloadInfo implements Parcelable {
    public static final Parcelable.Creator<DownloadInfo> CREATOR = new t2(5);
    private static final int DOWNLOAD_INFO_VERSION = 5;
    public static final int FLAG_FILE_TOO_LARGE = 2;
    public static final int FLAG_OVERWRITE_EXISTING = 1;
    public static final int LINK_TYPE_AUDIO_VIDEO = 3;
    public static final long NO_SYSTEM_DOWNLOAD_ID = -1;
    public static final int SPLIT_TYPE_AUDIO = 1;
    public static final int SPLIT_TYPE_VIDEO = 2;
    private boolean acceptRanges;
    private volatile long activeTime;
    private volatile long addedOn;
    private String additionalFields;
    private LinkedHashMap<CharSequence, CharSequence> additionalFileDetails;
    private String additionalHeaders;
    private boolean advanceDownloadMethod;
    private String audioUri;
    private volatile boolean avAudioAcceptRanges;
    private final AtomicLong avAudioFinished;
    private volatile long avAudioLength;
    private volatile boolean avVideoAcceptRanges;
    private final AtomicLong avVideoFinished;
    private volatile long avVideoLength;
    private volatile long completedOn;
    private boolean connectOk;
    private boolean connecting;
    private String contentEncoding;
    private String contentType;
    private boolean conversionNeeded;
    private String cookies;
    private volatile long created;
    private String dir;
    private boolean dirIsFolder;
    private volatile int downLimit;
    private int downLimitScheduler;
    private volatile long downloadInCurrentSession;
    private volatile String downloadPerSize;
    private volatile int error;
    private int expandDetails;
    private String extraMessage;
    private boolean fFmpegConcatRequired;
    private boolean fFmpegConcatRequiredForAudio;
    private boolean fFmpegConcatRequiredForVideo;
    private volatile boolean fileMissing;
    private final AtomicLong finished;
    private int flags;
    private boolean forceDownload;
    private volatile boolean forceStopped;
    private boolean fromScheduler;
    private boolean hasNoAudio;
    private volatile boolean hidden;
    private int id;
    private String identifier;
    private String initialUrl;
    private volatile boolean isDeleting;
    private volatile boolean isStream;
    private String jsonPath;
    private String key;
    private volatile long lastActiveTime;
    private final AtomicLong lastCompleted;
    private final AtomicLong left;
    private long length;
    private int linkType;
    private volatile boolean m3u8;
    private boolean m3u8DecryptionKeyRequired;
    private volatile boolean m3u8EncryptedStream;
    private volatile long m3u8Eta;
    private final AtomicInteger m3u8PartsStatus;
    private volatile int m3u8Threadnum;
    private Torrent mTorrent;
    private int maxRetries;
    private boolean moveFile;
    private boolean moved;
    private String name;
    private String nameOrig;
    private String nameTitle;
    private boolean oldM3u8Type;
    private boolean oldPartsType;
    private volatile int orderNum;
    private int originalState;
    private String pass;
    private volatile float percent;
    private TreeMap<Integer, Float> percents;
    private boolean proxy;
    private String rawUri;
    private String referer;
    private String refererOriginal;
    private Resume resume;
    private volatile boolean retriedInSession;
    private int retries;
    private boolean retry;
    private double runtime;
    private volatile boolean scheduled;
    private String scriptDownloadId;
    private String scriptId;
    private boolean secureUri;
    private int specialType;
    private volatile long speed;
    private boolean splitFileType;
    private volatile int state;
    private boolean systemDownload;
    private volatile long systemDownloadId;
    private long tempLength;
    private String[] tempTrackers;
    private String tempUri;
    private int threadCount;
    private int threadCountUser;
    private int threadnum;
    private volatile int totalPartsCount;
    private final AtomicInteger totalPartsFinished;
    private int type;
    private volatile int upLimit;
    private String uri;
    private volatile boolean useDBResume;
    private volatile int useReferer;
    private boolean useUuidForPartsName;
    private String user;
    private String userAgent;
    private int version;
    private boolean wifiOnly;
    private boolean wifiOnlyScheduler;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public class a extends yv2<Map<String, String>> {
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public class b extends yv2<Map<String, String>> {
    }

    public DownloadInfo() {
        this.finished = new AtomicLong(0L);
        this.left = new AtomicLong(0L);
        this.retries = 0;
        this.resume = Resume.NONE;
        this.scheduled = true;
        this.downLimit = 0;
        this.upLimit = 0;
        this.wifiOnly = true;
        this.proxy = false;
        this.retry = true;
        this.downloadInCurrentSession = 0L;
        this.lastCompleted = new AtomicLong(0L);
        this.wifiOnlyScheduler = true;
        this.fromScheduler = false;
        this.forceDownload = false;
        this.created = 0L;
        this.hidden = false;
        this.m3u8Threadnum = 0;
        this.orderNum = 0;
        this.isStream = false;
        this.isDeleting = false;
        this.useReferer = 1;
        this.useDBResume = false;
        this.cookies = "";
        this.fileMissing = false;
        this.retriedInSession = false;
        this.m3u8EncryptedStream = false;
        this.m3u8 = false;
        this.forceStopped = false;
        this.threadCountUser = 0;
        this.oldPartsType = false;
        this.splitFileType = false;
        this.oldM3u8Type = false;
        this.hasNoAudio = false;
        this.totalPartsCount = 0;
        this.totalPartsFinished = new AtomicInteger(0);
        this.percent = 0.0f;
        this.useUuidForPartsName = true;
        this.conversionNeeded = false;
        this.runtime = 0.0d;
        this.m3u8PartsStatus = new AtomicInteger(0);
        this.moveFile = false;
        this.moved = false;
        this.activeTime = 0L;
        this.lastActiveTime = 0L;
        this.m3u8Eta = 0L;
        this.fFmpegConcatRequired = false;
        this.version = 5;
        this.fFmpegConcatRequiredForAudio = false;
        this.fFmpegConcatRequiredForVideo = false;
        this.m3u8DecryptionKeyRequired = false;
        this.dirIsFolder = false;
        this.secureUri = false;
        this.tempLength = 0L;
        this.expandDetails = -1;
        this.downLimitScheduler = -1;
        this.systemDownload = false;
        this.systemDownloadId = -1L;
        this.avVideoLength = 0L;
        this.avAudioLength = 0L;
        this.avVideoAcceptRanges = true;
        this.avAudioAcceptRanges = true;
        this.avVideoFinished = new AtomicLong(0L);
        this.avAudioFinished = new AtomicLong(0L);
        try {
            this.advanceDownloadMethod = d43.m4567(d43.f4112).m7932();
        } catch (Throwable unused) {
        }
        try {
            this.moveFile = d43.m4567(d43.f4112).m7948(false);
        } catch (Throwable unused2) {
        }
        try {
            this.scheduled = d43.m4567(d43.f4112).f11254;
        } catch (Throwable unused3) {
        }
        try {
            ox0 m4567 = d43.m4567(d43.f4112);
            m4567.getClass();
            this.userAgent = m4567.m7905(d43.f4112, m4567.m7935(false, false));
        } catch (Throwable unused4) {
        }
    }

    public DownloadInfo(int i2, String str, String str2, String str3, String str4, String str5, String str6, long j, long j2, boolean z, Map<Integer, Float> map, int i3, String str7, String str8, int i4, int i5, long j3, long j4, int i6, int i7, Resume resume, String str9, long j5, long j6, boolean z2, int i8, int i9, boolean z3, boolean z4, boolean z5, String str10, String str11, String str12, long j7, boolean z6, boolean z7, long j8, boolean z8, boolean z9, int i10, int i11, int i12, Torrent torrent, String[] strArr, boolean z10, int i13, String str13, boolean z11, String str14, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, int i14, String str15, boolean z17, boolean z18, int i15, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, int i16, int i17, int i18, int i19, float f, boolean z24, boolean z25, double d, int i20, int i21, String str16, boolean z26, long j9, long j10, long j11, String str17, int i22, boolean z27, String str18, String str19, boolean z28, boolean z29, String str20, boolean z30, String str21, boolean z31, String str22, LinkedHashMap<CharSequence, CharSequence> linkedHashMap, int i23, boolean z32, boolean z33, String str23, String str24) {
        String str25 = str;
        AtomicLong atomicLong = new AtomicLong(0L);
        this.finished = atomicLong;
        AtomicLong atomicLong2 = new AtomicLong(0L);
        this.left = atomicLong2;
        this.retries = 0;
        this.resume = Resume.NONE;
        this.scheduled = true;
        this.downLimit = 0;
        this.upLimit = 0;
        this.wifiOnly = true;
        this.proxy = false;
        this.retry = true;
        this.downloadInCurrentSession = 0L;
        AtomicLong atomicLong3 = new AtomicLong(0L);
        this.lastCompleted = atomicLong3;
        this.wifiOnlyScheduler = true;
        this.fromScheduler = false;
        this.forceDownload = false;
        this.created = 0L;
        this.hidden = false;
        this.m3u8Threadnum = 0;
        this.orderNum = 0;
        this.isStream = false;
        this.isDeleting = false;
        this.useReferer = 1;
        this.useDBResume = false;
        this.cookies = "";
        this.fileMissing = false;
        this.retriedInSession = false;
        this.m3u8EncryptedStream = false;
        this.m3u8 = false;
        this.forceStopped = false;
        this.threadCountUser = 0;
        this.oldPartsType = false;
        this.splitFileType = false;
        this.oldM3u8Type = false;
        this.hasNoAudio = false;
        this.totalPartsCount = 0;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.totalPartsFinished = atomicInteger;
        this.percent = 0.0f;
        this.useUuidForPartsName = true;
        this.conversionNeeded = false;
        this.runtime = 0.0d;
        AtomicInteger atomicInteger2 = new AtomicInteger(0);
        this.m3u8PartsStatus = atomicInteger2;
        this.moveFile = false;
        this.moved = false;
        this.activeTime = 0L;
        this.lastActiveTime = 0L;
        this.m3u8Eta = 0L;
        this.fFmpegConcatRequired = false;
        this.version = 5;
        this.fFmpegConcatRequiredForAudio = false;
        this.fFmpegConcatRequiredForVideo = false;
        this.m3u8DecryptionKeyRequired = false;
        this.dirIsFolder = false;
        this.secureUri = false;
        this.tempLength = 0L;
        this.expandDetails = -1;
        this.downLimitScheduler = -1;
        this.systemDownload = false;
        this.systemDownloadId = -1L;
        this.avVideoLength = 0L;
        this.avAudioLength = 0L;
        this.avVideoAcceptRanges = true;
        this.avAudioAcceptRanges = true;
        this.avVideoFinished = new AtomicLong(0L);
        this.avAudioFinished = new AtomicLong(0L);
        this.id = i2;
        this.key = str25 != null ? str25.toUpperCase(Locale.ROOT) : str25;
        this.userAgent = str2;
        this.name = str3;
        this.nameTitle = getLength(str14) <= 230 ? str14 : "";
        this.nameOrig = str4;
        this.uri = str5;
        this.dir = str6;
        this.length = j;
        atomicLong.set(j2);
        this.acceptRanges = z;
        if (map == null) {
            this.percents = null;
        } else {
            TreeMap<Integer, Float> treeMap = this.percents;
            if (treeMap == null) {
                this.percents = new TreeMap<>();
            } else {
                treeMap.clear();
            }
            this.percents.putAll(map);
        }
        this.threadnum = i3;
        this.threadCount = i14;
        this.threadCountUser = i15;
        setCredentials(str7, str8);
        this.state = i4;
        this.error = i11;
        this.type = i5;
        this.speed = j3;
        atomicLong2.set(j4);
        this.retries = i6;
        this.maxRetries = i7;
        this.resume = resume;
        this.downloadPerSize = str9;
        this.addedOn = j5;
        this.completedOn = j6;
        this.scheduled = z2;
        this.downLimit = i8;
        this.upLimit = i9;
        this.wifiOnly = z3;
        this.proxy = z4;
        this.retry = z5;
        this.referer = str10;
        this.refererOriginal = str13;
        this.contentType = str11;
        this.extraMessage = str12;
        atomicLong3.set(j7);
        this.wifiOnlyScheduler = z6;
        this.fromScheduler = z7;
        this.forceDownload = z13;
        this.created = j8;
        this.hidden = z8;
        this.isStream = z9;
        this.isDeleting = z10;
        this.m3u8Threadnum = i10;
        this.orderNum = i12;
        this.useReferer = i13;
        this.useDBResume = z11;
        this.cookies = str15;
        this.retriedInSession = z14;
        this.m3u8 = z15;
        this.m3u8EncryptedStream = z16;
        this.splitFileType = z20;
        this.forceStopped = z18;
        this.fileMissing = z17;
        this.oldPartsType = z19;
        this.oldM3u8Type = z21;
        this.hasNoAudio = z22;
        this.advanceDownloadMethod = z23;
        this.linkType = i16;
        this.specialType = i17;
        this.totalPartsCount = i18;
        atomicInteger.set(i19);
        this.percent = f;
        this.useUuidForPartsName = z24;
        this.conversionNeeded = z25;
        this.runtime = d;
        this.originalState = i20;
        atomicInteger2.set(i21);
        this.contentEncoding = str16;
        this.moveFile = z26;
        this.activeTime = j9;
        this.lastActiveTime = j10;
        this.m3u8Eta = j11;
        this.audioUri = str17;
        this.version = i22;
        this.fFmpegConcatRequired = z27;
        if (torrent == null || !d43.f4106.get()) {
            this.mTorrent = null;
        } else {
            this.type = 8;
            Torrent torrent2 = this.mTorrent;
            if (torrent2 == null) {
                torrent2 = new Torrent();
                this.mTorrent = torrent2;
            }
            torrent2.copy(torrent, z12);
        }
        if (strArr == null) {
            this.tempTrackers = null;
        } else {
            this.tempTrackers = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        this.rawUri = str18;
        this.identifier = str19;
        this.fFmpegConcatRequiredForAudio = z28;
        this.fFmpegConcatRequiredForVideo = z29;
        this.additionalHeaders = str20;
        this.m3u8DecryptionKeyRequired = z30;
        this.initialUrl = str21;
        this.secureUri = z31;
        this.additionalFields = str22;
        this.additionalFileDetails = linkedHashMap;
        this.downLimitScheduler = i23;
        this.moved = z32;
        this.dirIsFolder = z33;
        this.scriptId = str23;
        this.scriptDownloadId = str24;
    }

    public DownloadInfo(Parcel parcel) {
        AtomicLong atomicLong = new AtomicLong(0L);
        this.finished = atomicLong;
        this.left = new AtomicLong(0L);
        this.retries = 0;
        this.resume = Resume.NONE;
        this.scheduled = true;
        this.downLimit = 0;
        this.upLimit = 0;
        this.wifiOnly = true;
        this.proxy = false;
        this.retry = true;
        this.downloadInCurrentSession = 0L;
        this.lastCompleted = new AtomicLong(0L);
        this.wifiOnlyScheduler = true;
        this.fromScheduler = false;
        this.forceDownload = false;
        this.created = 0L;
        this.hidden = false;
        this.m3u8Threadnum = 0;
        this.orderNum = 0;
        this.isStream = false;
        this.isDeleting = false;
        this.useReferer = 1;
        this.useDBResume = false;
        this.cookies = "";
        this.fileMissing = false;
        this.retriedInSession = false;
        this.m3u8EncryptedStream = false;
        this.m3u8 = false;
        this.forceStopped = false;
        this.threadCountUser = 0;
        this.oldPartsType = false;
        this.splitFileType = false;
        this.oldM3u8Type = false;
        this.hasNoAudio = false;
        this.totalPartsCount = 0;
        this.totalPartsFinished = new AtomicInteger(0);
        this.percent = 0.0f;
        this.useUuidForPartsName = true;
        this.conversionNeeded = false;
        this.runtime = 0.0d;
        this.m3u8PartsStatus = new AtomicInteger(0);
        this.moveFile = false;
        this.moved = false;
        this.activeTime = 0L;
        this.lastActiveTime = 0L;
        this.m3u8Eta = 0L;
        this.fFmpegConcatRequired = false;
        this.version = 5;
        this.fFmpegConcatRequiredForAudio = false;
        this.fFmpegConcatRequiredForVideo = false;
        this.m3u8DecryptionKeyRequired = false;
        this.dirIsFolder = false;
        this.secureUri = false;
        this.tempLength = 0L;
        this.expandDetails = -1;
        this.downLimitScheduler = -1;
        this.systemDownload = false;
        this.systemDownloadId = -1L;
        this.avVideoLength = 0L;
        this.avAudioLength = 0L;
        this.avVideoAcceptRanges = true;
        this.avAudioAcceptRanges = true;
        this.avVideoFinished = new AtomicLong(0L);
        this.avAudioFinished = new AtomicLong(0L);
        this.id = parcel.readInt();
        this.key = parcel.readString();
        this.userAgent = parcel.readString();
        this.name = parcel.readString();
        this.nameOrig = parcel.readString();
        this.nameTitle = parcel.readString();
        this.uri = parcel.readString();
        this.referer = parcel.readString();
        this.refererOriginal = parcel.readString();
        this.contentType = parcel.readString();
        this.dir = parcel.readString();
        this.dirIsFolder = parcel.readByte() != 0;
        this.length = parcel.readLong();
        atomicLong.set(parcel.readLong());
        this.acceptRanges = parcel.readByte() != 0;
        int readInt = parcel.readInt();
        if (readInt >= 0) {
            this.percents = new TreeMap<>();
            for (int i2 = 0; i2 < readInt; i2++) {
                this.percents.put((Integer) parcel.readValue(Integer.class.getClassLoader()), (Float) parcel.readValue(Float.class.getClassLoader()));
            }
        }
        this.threadnum = parcel.readInt();
        this.threadCount = parcel.readInt();
        this.user = parcel.readString();
        this.pass = parcel.readString();
        this.state = parcel.readInt();
        this.error = parcel.readInt();
        this.type = parcel.readInt();
        this.speed = parcel.readLong();
        this.left.set(parcel.readLong());
        this.retries = parcel.readInt();
        this.maxRetries = parcel.readInt();
        int readInt2 = parcel.readInt();
        this.resume = readInt2 == -1 ? null : Resume.values()[readInt2];
        this.downloadPerSize = parcel.readString();
        this.addedOn = parcel.readLong();
        this.completedOn = parcel.readLong();
        this.scheduled = parcel.readByte() != 0;
        this.downLimit = parcel.readInt();
        this.upLimit = parcel.readInt();
        this.wifiOnly = parcel.readByte() != 0;
        this.proxy = parcel.readByte() != 0;
        this.retry = parcel.readByte() != 0;
        this.connectOk = parcel.readByte() != 0;
        this.connecting = parcel.readByte() != 0;
        this.downloadInCurrentSession = parcel.readLong();
        this.extraMessage = parcel.readString();
        this.lastCompleted.set(parcel.readLong());
        this.wifiOnlyScheduler = parcel.readByte() != 0;
        this.fromScheduler = parcel.readByte() != 0;
        this.forceDownload = parcel.readByte() != 0;
        this.created = parcel.readLong();
        this.hidden = parcel.readByte() != 0;
        this.m3u8Threadnum = parcel.readInt();
        this.orderNum = parcel.readInt();
        this.isStream = parcel.readByte() != 0;
        this.isDeleting = parcel.readByte() != 0;
        this.useReferer = parcel.readInt();
        this.useDBResume = parcel.readByte() != 0;
        this.cookies = parcel.readString();
        this.fileMissing = parcel.readByte() != 0;
        this.retriedInSession = parcel.readByte() != 0;
        this.m3u8EncryptedStream = parcel.readByte() != 0;
        this.m3u8 = parcel.readByte() != 0;
        this.forceStopped = parcel.readByte() != 0;
        this.tempTrackers = parcel.createStringArray();
        this.mTorrent = (Torrent) parcel.readParcelable(Torrent.class.getClassLoader());
        this.threadCountUser = parcel.readInt();
        this.oldPartsType = parcel.readByte() != 0;
        this.splitFileType = parcel.readByte() != 0;
        this.oldM3u8Type = parcel.readByte() != 0;
        this.hasNoAudio = parcel.readByte() != 0;
        this.advanceDownloadMethod = parcel.readByte() != 0;
        this.linkType = parcel.readInt();
        this.specialType = parcel.readInt();
        this.totalPartsCount = parcel.readInt();
        this.totalPartsFinished.set(parcel.readInt());
        this.percent = parcel.readFloat();
        this.useUuidForPartsName = parcel.readByte() != 0;
        this.conversionNeeded = parcel.readByte() != 0;
        this.runtime = parcel.readDouble();
        this.originalState = parcel.readInt();
        this.m3u8PartsStatus.set(parcel.readInt());
        this.contentEncoding = parcel.readString();
        this.moveFile = parcel.readByte() != 0;
        this.activeTime = parcel.readLong();
        this.lastActiveTime = parcel.readLong();
        this.m3u8Eta = parcel.readLong();
        this.audioUri = parcel.readString();
        this.version = parcel.readInt();
        this.fFmpegConcatRequired = parcel.readByte() != 0;
        this.rawUri = parcel.readString();
        this.identifier = parcel.readString();
        this.fFmpegConcatRequiredForAudio = parcel.readByte() != 0;
        this.fFmpegConcatRequiredForVideo = parcel.readByte() != 0;
        this.additionalHeaders = parcel.readString();
        this.m3u8DecryptionKeyRequired = parcel.readByte() != 0;
        this.initialUrl = parcel.readString();
        this.secureUri = parcel.readByte() != 0;
        this.additionalFields = parcel.readString();
        this.expandDetails = parcel.readInt();
        this.downLimitScheduler = parcel.readInt();
        this.moved = parcel.readByte() != 0;
        this.scriptId = parcel.readString();
        this.scriptDownloadId = parcel.readString();
        this.systemDownload = parcel.readByte() != 0;
        this.systemDownloadId = parcel.readLong();
        this.flags = parcel.readInt();
        this.avVideoLength = parcel.readLong();
        this.avAudioLength = parcel.readLong();
        this.avVideoAcceptRanges = parcel.readByte() != 0;
        this.avAudioAcceptRanges = parcel.readByte() != 0;
        this.avVideoFinished.set(parcel.readLong());
        this.avAudioFinished.set(parcel.readLong());
    }

    public DownloadInfo(boolean z) {
        this.finished = new AtomicLong(0L);
        this.left = new AtomicLong(0L);
        this.retries = 0;
        this.resume = Resume.NONE;
        this.scheduled = true;
        this.downLimit = 0;
        this.upLimit = 0;
        this.wifiOnly = true;
        this.proxy = false;
        this.retry = true;
        this.downloadInCurrentSession = 0L;
        this.lastCompleted = new AtomicLong(0L);
        this.wifiOnlyScheduler = true;
        this.fromScheduler = false;
        this.forceDownload = false;
        this.created = 0L;
        this.hidden = false;
        this.m3u8Threadnum = 0;
        this.orderNum = 0;
        this.isStream = false;
        this.isDeleting = false;
        this.useReferer = 1;
        this.useDBResume = false;
        this.cookies = "";
        this.fileMissing = false;
        this.retriedInSession = false;
        this.m3u8EncryptedStream = false;
        this.m3u8 = false;
        this.forceStopped = false;
        this.threadCountUser = 0;
        this.oldPartsType = false;
        this.splitFileType = false;
        this.oldM3u8Type = false;
        this.hasNoAudio = false;
        this.totalPartsCount = 0;
        this.totalPartsFinished = new AtomicInteger(0);
        this.percent = 0.0f;
        this.useUuidForPartsName = true;
        this.conversionNeeded = false;
        this.runtime = 0.0d;
        this.m3u8PartsStatus = new AtomicInteger(0);
        this.moveFile = false;
        this.moved = false;
        this.activeTime = 0L;
        this.lastActiveTime = 0L;
        this.m3u8Eta = 0L;
        this.fFmpegConcatRequired = false;
        this.version = 5;
        this.fFmpegConcatRequiredForAudio = false;
        this.fFmpegConcatRequiredForVideo = false;
        this.m3u8DecryptionKeyRequired = false;
        this.dirIsFolder = false;
        this.secureUri = false;
        this.tempLength = 0L;
        this.expandDetails = -1;
        this.downLimitScheduler = -1;
        this.systemDownload = false;
        this.systemDownloadId = -1L;
        this.avVideoLength = 0L;
        this.avAudioLength = 0L;
        this.avVideoAcceptRanges = true;
        this.avAudioAcceptRanges = true;
        this.avVideoFinished = new AtomicLong(0L);
        this.avAudioFinished = new AtomicLong(0L);
        if (z) {
            createKey();
            this.addedOn = System.currentTimeMillis();
        }
        this.orderNum = d43.f4115.incrementAndGet();
        try {
            this.advanceDownloadMethod = d43.m4567(d43.f4112).m7932();
        } catch (Throwable unused) {
        }
        try {
            this.moveFile = d43.m4567(d43.f4112).m7948(false);
        } catch (Throwable unused2) {
        }
        try {
            this.scheduled = d43.m4567(d43.f4112).f11254;
        } catch (Throwable unused3) {
        }
        try {
            ox0 m4567 = d43.m4567(d43.f4112);
            m4567.getClass();
            this.userAgent = m4567.m7905(d43.f4112, m4567.m7935(false, false));
        } catch (Throwable unused4) {
        }
    }

    private DownloadInfo copyAvValues(DownloadInfo downloadInfo) {
        copyAvProgress(downloadInfo);
        this.avVideoAcceptRanges = downloadInfo.avVideoAcceptRanges;
        this.avAudioAcceptRanges = downloadInfo.avAudioAcceptRanges;
        return this;
    }

    private int getLength(String str) {
        if (str == null) {
            return 0;
        }
        return str.length();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private CharSequence getRetryText(Context context, boolean z) {
        int i2;
        CharSequence m4327;
        if (z) {
            return TextUtils.concat(context.getString(R.string.retrying), " (", String.valueOf(Math.max(this.retries, 1)), ")");
        }
        int i3 = this.error;
        if (i3 == 108) {
            i2 = R.string.download_error_1;
        } else if (i3 == 109) {
            i2 = R.string.connect_error;
        } else {
            if (i3 != 124) {
                switch (i3) {
                    case 128:
                        i2 = R.string.wifi_not_connected;
                        break;
                    case 129:
                        i2 = R.string.no_network_connection;
                        break;
                    case 130:
                        if (!d43.m4749(this.extraMessage)) {
                            m4327 = this.extraMessage;
                            break;
                        } else {
                            m4327 = "N/A";
                            break;
                        }
                    default:
                        m4327 = "";
                        break;
                }
                boolean m4747 = d43.m4747(m4327);
                int i4 = this.retries;
                return !m4747 ? i4 > 2 ? TextUtils.concat(context.getString(R.string.retrying), " (", String.valueOf(this.retries), ")\n", context.getText(R.string.if_download_doesnt_start_follow_this), " ", getTextForRefreshingLink(context)) : TextUtils.concat(context.getString(R.string.retrying), " (", String.valueOf(Math.max(this.retries, 1)), ")") : (i4 <= 2 || this.error == 129 || this.error == 128 || this.error == 124) ? TextUtils.concat(context.getString(R.string.retrying), " (", String.valueOf(Math.max(this.retries, 1)), ")\n", m4327) : TextUtils.concat(context.getString(R.string.retrying), " (", String.valueOf(this.retries), ")\n", m4327, "\n", context.getText(R.string.if_download_doesnt_start_follow_this), " ", getTextForRefreshingLink(context));
            }
            i2 = R.string.err_connect_proxy;
        }
        m4327 = d43.m4327(context.getString(i2));
        boolean m47472 = d43.m4747(m4327);
        int i42 = this.retries;
        if (!m47472) {
        }
    }

    private String getSeedingText(Context context) {
        return TextUtils.concat(context.getString(R.string.completed), " (", context.getString(R.string.seeding), ")").toString();
    }

    private CharSequence getTextForRefreshingLink(Context context) {
        return (this.secureUri || isMega()) ? context.getString(R.string.refresh_download_link) : d43.m4451(context, R.string.refresh_download_link_using_x_option, context.getString(R.string.refresh_link_browser), context.getString(R.string.refresh_link));
    }

    public void addAvTypeFinished(int i2, long j) {
        (i2 == 1 ? this.avAudioFinished : this.avVideoFinished).addAndGet(j);
    }

    public DownloadInfo addFinished(long j) {
        this.finished.addAndGet(j);
        return this;
    }

    public DownloadInfo clone(boolean z) {
        return new DownloadInfo(this.id, this.key, this.userAgent, this.name, this.nameOrig, this.uri, this.dir, this.length, this.finished.get(), this.acceptRanges, this.percents, this.threadnum, this.user, this.pass, this.state, this.type, this.speed, this.left.get(), this.retries, this.maxRetries, this.resume, this.downloadPerSize, this.addedOn, this.completedOn, this.scheduled, this.downLimit, this.upLimit, this.wifiOnly, this.proxy, this.retry, this.referer, this.contentType, this.extraMessage, this.lastCompleted.get(), this.wifiOnlyScheduler, this.fromScheduler, this.created, this.hidden, this.isStream, this.m3u8Threadnum, this.error, this.orderNum, this.mTorrent, this.tempTrackers, this.isDeleting, this.useReferer, this.refererOriginal, this.useDBResume, this.nameTitle, z, this.forceDownload, this.retriedInSession, this.m3u8, this.m3u8EncryptedStream, this.threadCount, this.cookies, this.fileMissing, this.forceStopped, this.threadCountUser, this.oldPartsType, this.splitFileType, this.oldM3u8Type, this.hasNoAudio, this.advanceDownloadMethod, this.linkType, this.specialType, this.totalPartsCount, this.totalPartsFinished.get(), this.percent, this.useUuidForPartsName, this.conversionNeeded, this.runtime, this.originalState, this.m3u8PartsStatus.get(), this.contentEncoding, this.moveFile, this.activeTime, this.lastActiveTime, this.m3u8Eta, this.audioUri, this.version, this.fFmpegConcatRequired, this.rawUri, this.identifier, this.fFmpegConcatRequiredForAudio, this.fFmpegConcatRequiredForVideo, this.additionalHeaders, this.m3u8DecryptionKeyRequired, this.initialUrl, this.secureUri, this.additionalFields, this.additionalFileDetails, this.downLimitScheduler, this.moved, this.dirIsFolder, this.scriptId, this.scriptDownloadId).setSystemDownload(this.systemDownload).setSystemDownloadId(this.systemDownloadId).setFlags(this.flags).copyAvValues(this);
    }

    public DownloadInfo copy(DownloadInfo downloadInfo, boolean z) {
        this.name = downloadInfo.getName();
        this.nameTitle = downloadInfo.getNameTitle();
        this.nameOrig = downloadInfo.getNameOrig();
        this.uri = downloadInfo.getUri();
        this.dir = downloadInfo.getDir();
        this.dirIsFolder = downloadInfo.dirIsFolder;
        this.length = downloadInfo.getLength();
        this.finished.set(downloadInfo.getFinished());
        this.acceptRanges = downloadInfo.acceptRanges;
        if (downloadInfo.getPercents() == null) {
            this.percents = null;
        } else {
            TreeMap<Integer, Float> treeMap = this.percents;
            if (treeMap == null) {
                this.percents = new TreeMap<>();
            } else {
                treeMap.clear();
            }
            this.percents.putAll(downloadInfo.getPercents());
        }
        this.threadnum = downloadInfo.threadnum;
        this.threadCount = downloadInfo.threadCount;
        this.threadCountUser = downloadInfo.threadCountUser;
        this.user = downloadInfo.getUser();
        this.pass = downloadInfo.getPass();
        this.userAgent = downloadInfo.getUserAgent();
        this.resume = downloadInfo.getResume();
        this.state = downloadInfo.getState();
        this.error = downloadInfo.error;
        this.speed = downloadInfo.speed;
        this.type = downloadInfo.getType();
        this.left.set(downloadInfo.left.get());
        this.retries = downloadInfo.retries;
        this.maxRetries = downloadInfo.maxRetries;
        this.downloadPerSize = downloadInfo.downloadPerSize;
        this.addedOn = downloadInfo.addedOn;
        this.completedOn = downloadInfo.completedOn;
        this.scheduled = downloadInfo.scheduled;
        this.downLimit = downloadInfo.downLimit;
        this.upLimit = downloadInfo.upLimit;
        this.wifiOnly = downloadInfo.wifiOnly;
        this.proxy = downloadInfo.proxy;
        this.retry = downloadInfo.retry;
        this.referer = downloadInfo.referer;
        this.refererOriginal = downloadInfo.refererOriginal;
        this.contentType = downloadInfo.contentType;
        this.extraMessage = downloadInfo.extraMessage;
        this.lastCompleted.set(downloadInfo.lastCompleted.get());
        this.wifiOnlyScheduler = downloadInfo.wifiOnlyScheduler;
        this.fromScheduler = downloadInfo.fromScheduler;
        this.forceDownload = downloadInfo.forceDownload;
        this.created = downloadInfo.getCreated();
        this.hidden = downloadInfo.isHidden();
        this.isStream = downloadInfo.isStream;
        this.isDeleting = downloadInfo.isDeleting;
        this.m3u8Threadnum = downloadInfo.m3u8Threadnum;
        this.useReferer = downloadInfo.useReferer;
        this.useDBResume = downloadInfo.useDBResume;
        this.cookies = downloadInfo.cookies;
        this.retriedInSession = downloadInfo.retriedInSession;
        this.m3u8 = downloadInfo.m3u8;
        this.m3u8EncryptedStream = downloadInfo.m3u8EncryptedStream;
        this.splitFileType = downloadInfo.splitFileType;
        this.forceStopped = downloadInfo.forceStopped;
        this.fileMissing = downloadInfo.fileMissing;
        this.oldPartsType = downloadInfo.oldPartsType;
        this.oldM3u8Type = downloadInfo.oldM3u8Type;
        this.hasNoAudio = downloadInfo.hasNoAudio;
        this.advanceDownloadMethod = downloadInfo.advanceDownloadMethod;
        this.linkType = downloadInfo.linkType;
        this.specialType = downloadInfo.specialType;
        this.totalPartsCount = downloadInfo.totalPartsCount;
        this.totalPartsFinished.set(downloadInfo.totalPartsFinished.get());
        this.percent = downloadInfo.percent;
        this.useUuidForPartsName = downloadInfo.useUuidForPartsName;
        this.conversionNeeded = downloadInfo.conversionNeeded;
        this.runtime = downloadInfo.runtime;
        this.originalState = downloadInfo.originalState;
        this.m3u8PartsStatus.set(downloadInfo.m3u8PartsStatus.get());
        this.contentEncoding = downloadInfo.getContentEncoding();
        this.moveFile = downloadInfo.moveFile;
        this.activeTime = downloadInfo.activeTime;
        this.lastActiveTime = downloadInfo.lastActiveTime;
        this.m3u8Eta = downloadInfo.m3u8Eta;
        this.audioUri = downloadInfo.audioUri;
        this.fFmpegConcatRequired = downloadInfo.fFmpegConcatRequired;
        this.version = downloadInfo.version;
        this.rawUri = downloadInfo.rawUri;
        this.identifier = downloadInfo.identifier;
        this.fFmpegConcatRequiredForAudio = downloadInfo.fFmpegConcatRequiredForAudio;
        this.fFmpegConcatRequiredForVideo = downloadInfo.fFmpegConcatRequiredForVideo;
        this.additionalHeaders = downloadInfo.additionalHeaders;
        this.m3u8DecryptionKeyRequired = downloadInfo.m3u8DecryptionKeyRequired;
        this.initialUrl = downloadInfo.initialUrl;
        this.secureUri = downloadInfo.secureUri;
        this.additionalFields = downloadInfo.additionalFields;
        this.downLimitScheduler = downloadInfo.downLimitScheduler;
        this.moved = downloadInfo.moved;
        this.systemDownload = downloadInfo.systemDownload;
        this.systemDownloadId = downloadInfo.systemDownloadId;
        this.flags = downloadInfo.flags;
        copyAvValues(downloadInfo);
        if (downloadInfo.mTorrent == null || !d43.f4106.get()) {
            this.mTorrent = null;
        } else {
            this.type = 8;
            Torrent torrent = this.mTorrent;
            if (torrent == null) {
                torrent = new Torrent();
                this.mTorrent = torrent;
            }
            torrent.copy(downloadInfo.mTorrent, z);
        }
        String[] strArr = downloadInfo.tempTrackers;
        if (strArr == null) {
            this.tempTrackers = null;
        } else {
            this.tempTrackers = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        this.scriptId = downloadInfo.getScriptId();
        this.scriptDownloadId = downloadInfo.getScriptDownloadId();
        return this;
    }

    public void copyAvProgress(DownloadInfo downloadInfo) {
        this.avVideoLength = downloadInfo.avVideoLength;
        this.avAudioLength = downloadInfo.avAudioLength;
        this.avVideoFinished.set(downloadInfo.avVideoFinished.get());
        this.avAudioFinished.set(downloadInfo.avAudioFinished.get());
    }

    public void copyTorrentSettings(DownloadInfo downloadInfo, boolean z) {
        if (this.mTorrent == null || downloadInfo == null || !downloadInfo.isTorrent()) {
            return;
        }
        this.mTorrent.setNewTrackers(downloadInfo.getTorrent().getNewTrackers());
        this.upLimit = downloadInfo.upLimit;
        this.downLimit = downloadInfo.downLimit;
        if (z) {
            this.mTorrent.setSequential(downloadInfo.getTorrent().isSequential());
            this.mTorrent.setPriorities(downloadInfo.getTorrent().getFiles());
        }
    }

    public DownloadInfo createKey() {
        this.key = (UUID.randomUUID().toString() + System.currentTimeMillis()).toUpperCase(Locale.ROOT);
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean fileExists(zi2 zi2Var, long j) {
        boolean z = false;
        if (!TextUtils.isEmpty(this.name)) {
            TreeMap m9277 = t80.m9252().m9277(this.dir);
            if (m9277.containsKey(this.name)) {
                zi2 zi2Var2 = (zi2) m9277.get(this.name);
                if (zi2Var2 != null) {
                    zi2Var.f17336 = zi2Var2.f17336;
                    zi2Var.f17335 = this.name;
                    zi2Var.f17337 = zi2Var2.f17337;
                }
                return true;
            }
            ArrayList m9276 = t80.m9252().m9276(this.name);
            if (m9276 != null && m9276.size() > 0) {
                zi2Var.f17335 = this.name;
                if (j > 0) {
                    Iterator it = m9276.iterator();
                    while (it.hasNext()) {
                        zi2 zi2Var3 = (zi2) it.next();
                        long j2 = zi2Var3.f17337;
                        if (j == j2) {
                            zi2Var.f17336 = zi2Var3.f17336;
                            zi2Var.f17337 = j2;
                            break;
                        }
                    }
                }
                zi2Var.f17336 = ((zi2) m9276.get(0)).f17336;
                zi2Var.f17337 = ((zi2) m9276.get(0)).f17337;
            }
            try {
                boolean m7014 = new lx0(this.dir, this.name).m7014();
                if (m7014) {
                    zi2Var.f17335 = this.name;
                }
                z = m7014;
            } catch (Exception unused) {
            }
        }
        return z;
    }

    public DownloadInfo finished() {
        this.originalState = 0;
        this.speed = 0L;
        this.left.set(0L);
        this.retries = 0;
        this.error = 0;
        this.downloadInCurrentSession = 0L;
        this.lastActiveTime = 0L;
        this.m3u8Eta = 0L;
        this.state = 105;
        this.finished.set(this.length);
        this.lastCompleted.set(0L);
        this.created = 0L;
        this.retriedInSession = false;
        if (isTorrent() && d43.f4106.get()) {
            this.mTorrent.setDownSpeed(0L);
            this.mTorrent.setUpSpeed(0L);
            this.mTorrent.setEta(0L);
            this.mTorrent.setConnectedSeeders(0L);
            this.mTorrent.setConnectedLeechers(0L);
            this.mTorrent.setPeers(null);
            this.mTorrent.resetTrackerState();
            try {
                if (!this.dirIsFolder) {
                    boolean isDirIsFolder = this.mTorrent.isDirIsFolder();
                    this.dirIsFolder = isDirIsFolder;
                    if (!isDirIsFolder) {
                        this.dirIsFolder = new lx0(this.dir, this.name).m7023();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return this;
    }

    public DownloadInfo generateSpeed(long j) {
        if (this.lastCompleted.get() > 0) {
            double d = j;
            if (!shouldLimitSpeed()) {
                d *= 0.9d;
            }
            long j2 = (long) (((this.finished.get() - this.lastCompleted.get()) * 1000) / d);
            if (this.speed < j2) {
                this.speed = (this.speed + j2) / 2;
            } else {
                this.speed = j2;
            }
        }
        this.lastCompleted.set(this.finished.get());
        return this;
    }

    public long getActiveTimeForDisplay() {
        Torrent torrent = this.mTorrent;
        return torrent != null ? Math.max(torrent.getActiveTime() * 1000, this.activeTime) : this.activeTime;
    }

    public long getActiveTimeForSave() {
        Torrent torrent = this.mTorrent;
        return torrent != null ? torrent.getActiveTime() * 1000 : this.activeTime;
    }

    public long getActiveTimeRaw() {
        return this.activeTime;
    }

    public long getAddedOn() {
        return this.addedOn;
    }

    public String getAdditionalFields() {
        return this.additionalFields;
    }

    public Map<String, String> getAdditionalFieldsMap() {
        return d43.m4458(this.additionalFields);
    }

    public Map<CharSequence, CharSequence> getAdditionalFileDetails() {
        return this.additionalFileDetails;
    }

    public String getAdditionalHeaders() {
        return this.additionalHeaders;
    }

    public Map<String, String> getAdditionalHeadersMap() {
        return d43.m4458(this.additionalHeaders);
    }

    public long getApproxLengthForM3u8(List<ThreadInfo> list) {
        if (list == null || list.size() <= 0) {
            return 0L;
        }
        ThreadInfo threadInfo = list.get(0);
        if (threadInfo.f1800 <= 0 && list.size() > 1) {
            threadInfo = list.get(1);
        }
        double d = this.runtime;
        if (d <= 0.0d) {
            return 0L;
        }
        double d2 = threadInfo.f1801;
        if (d2 <= 0.0d) {
            return 0L;
        }
        long j = threadInfo.f1800;
        if (j > 0) {
            return (long) (((d * j) * 1.1d) / d2);
        }
        return 0L;
    }

    public String getAudioUri() {
        return this.audioUri;
    }

    public lx0 getAvTempFile(int i2) {
        String str = getDir() + "/.tmp";
        StringBuilder sb = new StringBuilder();
        sb.append(getUUID());
        sb.append(i2 == 1 ? "_a.ts" : "_v.ts");
        return new lx0(str, sb.toString());
    }

    public long getAvTypeFinished(int i2) {
        return (i2 == 1 ? this.avAudioFinished : this.avVideoFinished).get();
    }

    public long getAvTypeLength(int i2) {
        return i2 == 1 ? this.avAudioLength : this.avVideoLength;
    }

    public double getAvailability() {
        if (this.mTorrent == null) {
            return 0.0d;
        }
        if (isFinished()) {
            return 1.0d;
        }
        return isDownloading() ? this.mTorrent.getAvailability() : getProgressFloat();
    }

    public CharSequence getAverageSpeed(String str) {
        long activeTimeForSave = getActiveTimeForSave();
        return activeTimeForSave > 0 ? d43.m4674((this.finished.get() * 1000) / activeTimeForSave, true).concat("/s") : str;
    }

    public String getBasicAuthorization() {
        return d43.m4455(this.user, this.pass);
    }

    public long getCompletedOn() {
        return this.completedOn;
    }

    public String getContentEncoding() {
        String str = this.contentEncoding;
        return str == null ? "" : str;
    }

    public String getContentType() {
        return this.contentType;
    }

    public String getCookies() {
        return this.cookies;
    }

    public long getCreated() {
        return this.created;
    }

    public String getDir() {
        return this.dir;
    }

    public int getDownLimit() {
        return d43.m4567(d43.f4112).f11055 ? d43.m4567(d43.f4112).f11086 : this.downLimit;
    }

    public int getDownLimitReal() {
        return this.downLimit;
    }

    public int getDownLimitScheduler() {
        int i2;
        return (!this.fromScheduler || (i2 = this.downLimitScheduler) <= 0) ? getDownLimit() : i2;
    }

    public long getDownloadInCurrentSession() {
        return this.downloadInCurrentSession;
    }

    public String getDownloadPerSize(Context context) {
        int i2;
        long j;
        long j2;
        int i3;
        CharSequence concat;
        String charSequence;
        if (isTorrent() && d43.f4106.get() && this.length <= 0) {
            return "0.0B";
        }
        int totalPartsFinishedUpToDate = getTotalPartsFinishedUpToDate();
        if (this.state == 131) {
            j = this.created;
            j2 = this.length;
            i2 = 2;
        } else {
            i2 = 1;
            if (this.m3u8 && this.totalPartsCount > 0 && this.state != 105 && !isMergeStateAny(true, true)) {
                if (totalPartsFinishedUpToDate > this.totalPartsCount) {
                    this.totalPartsCount = totalPartsFinishedUpToDate;
                }
                int i4 = d43.m4567(context).f11002;
                String valueOf = String.valueOf((totalPartsFinishedUpToDate * 100) / this.totalPartsCount);
                AtomicLong atomicLong = this.finished;
                if (i4 == 4) {
                    concat = TextUtils.concat(valueOf, "% | ", d43.m4705(atomicLong.get()), " - ", context.getString(R.string.part_x_of_y, Integer.valueOf(totalPartsFinishedUpToDate), Integer.valueOf(this.totalPartsCount)));
                } else if (i4 == 2) {
                    concat = TextUtils.concat(d43.m4705(atomicLong.get()), " - ", context.getString(R.string.part_x_of_y, Integer.valueOf(totalPartsFinishedUpToDate), Integer.valueOf(this.totalPartsCount)));
                } else {
                    long j3 = atomicLong.get();
                    concat = i4 == 1 ? TextUtils.concat(d43.m4673(j3, null, 2, false, false), " - ", context.getString(R.string.part_x_of_y, Integer.valueOf(totalPartsFinishedUpToDate), Integer.valueOf(this.totalPartsCount))) : TextUtils.concat(valueOf, "% | ", d43.m4673(j3, null, 2, false, false), " - ", context.getString(R.string.part_x_of_y, Integer.valueOf(totalPartsFinishedUpToDate), Integer.valueOf(this.totalPartsCount)));
                }
                charSequence = concat.toString();
                this.downloadPerSize = charSequence;
                return charSequence;
            }
            if (this.state == 102) {
                int i5 = this.linkType;
                if (((i5 > 0 && i5 != 3) || this.specialType > 0 || this.m3u8) && this.totalPartsCount <= 0) {
                    i3 = R.string.fetching_parts_list;
                } else if (this.length <= 0) {
                    i3 = R.string.fetching_file_details;
                }
                return context.getString(i3);
            }
            if (this.m3u8 && this.state == 105 && this.totalPartsCount != getTotalPartsFinished()) {
                j = this.length;
                j2 = j;
            } else {
                j = this.finished.get();
                j2 = this.length;
            }
        }
        charSequence = d43.m4501(context, j, j2, i2);
        this.downloadPerSize = charSequence;
        return charSequence;
    }

    public int getError() {
        return this.error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x003f, code lost:
    
        if (getTotalPartsFinishedUpToDate() < r10.totalPartsCount) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0065, code lost:
    
        if (r10.state == 104) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getEtaText(Context context) {
        String str;
        double d;
        if (this.state == 104) {
            if (this.mTorrent != null) {
                if (this.state == 104) {
                    d = this.mTorrent.getEta();
                    str = d43.m4252(d, false, false);
                }
            } else if (!isMergeStateAny(true, true) && !isDecryptStateAny()) {
                if (this.m3u8) {
                    if (this.state == 104) {
                        if (this.m3u8Eta != 0) {
                            if (this.m3u8Eta > 0) {
                                d = this.m3u8Eta / 1000.0d;
                                str = d43.m4252(d, false, false);
                            }
                        }
                        str = context.getString(R.string.unknown);
                    }
                } else if (this.left.get() > 0) {
                    if (this.length > 0) {
                        if (this.speed > 0) {
                            boolean shouldLimitSpeed = shouldLimitSpeed();
                            double d2 = this.left.get();
                            if (!shouldLimitSpeed) {
                                d2 *= 1.05d;
                            }
                            d = d2 / this.speed;
                            str = d43.m4252(d, false, false);
                        }
                    }
                    str = context.getString(R.string.unknown);
                }
            }
            if (d43.m4567(context).f11192) {
                return str;
            }
            double activeTimeForDisplay = getActiveTimeForDisplay() / 1000.0d;
            return TextUtils.isEmpty(str) ? d43.m4252(activeTimeForDisplay, false, true) : TextUtils.concat(d43.m4252(activeTimeForDisplay, false, true), "/", str).toString();
        }
        str = "";
        if (d43.m4567(context).f11192) {
        }
    }

    public int getExpandDetails() {
        return this.expandDetails;
    }

    public String getExtraMessage() {
        return this.extraMessage;
    }

    public String getFile() {
        return d43.m4519(this.dir, "/") + "/" + this.name;
    }

    public String getFileExtension() {
        String str = this.name;
        int lastIndexOf = str != null ? str.lastIndexOf(46) : -1;
        return lastIndexOf >= 0 ? this.name.substring(lastIndexOf) : "";
    }

    public long getFinished() {
        return this.finished.get();
    }

    public int getFlags() {
        return this.flags;
    }

    public String getHash() {
        Torrent torrent = this.mTorrent;
        return torrent != null ? torrent.getHash() : "";
    }

    public int getId() {
        return this.id;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public String getInitialUrl() {
        return this.initialUrl;
    }

    public String getJsonPath() {
        if (TextUtils.isEmpty(this.key)) {
            return null;
        }
        if (TextUtils.isEmpty(this.jsonPath)) {
            this.jsonPath = d43.f4112.getCacheDir().getAbsolutePath() + "/" + this.key;
        }
        return this.jsonPath;
    }

    public String getJsonPathRaw() {
        return this.jsonPath;
    }

    public long getLastActiveTime() {
        return this.lastActiveTime;
    }

    public long getLastCompleted() {
        return this.lastCompleted.get();
    }

    public long getLength() {
        return this.length;
    }

    public int getLinkType() {
        return this.linkType;
    }

    public long getM3u8Eta() {
        return this.m3u8Eta;
    }

    public int getM3u8PartsStatus() {
        return this.m3u8PartsStatus.get();
    }

    public int getM3u8Threadnum() {
        return this.m3u8Threadnum;
    }

    public int getMaxRetries() {
        return this.maxRetries;
    }

    public String getName() {
        return this.name;
    }

    public String getNameOrig() {
        return d43.m4749(this.nameOrig) ? getName() : this.nameOrig;
    }

    public String getNameTitle() {
        String str = this.nameTitle;
        return str == null ? "" : str;
    }

    public String getNameWithNewExtension(String str) {
        return d43.m4587(this.name, str);
    }

    public CharSequence getNotificationText(Context context) {
        StringBuilder sb;
        CharSequence statusText;
        if (this.state == 104) {
            if (!d43.m4749(getEtaText(context))) {
                sb = new StringBuilder();
                sb.append(getDownloadPerSize(context));
                sb.append(" | ");
                sb.append((Object) getSpeedText());
                sb.append(" | ");
                sb.append(getEtaText(context));
                return sb.toString();
            }
            sb = new StringBuilder();
            sb.append(getDownloadPerSize(context));
            sb.append(" | ");
            statusText = getSpeedText();
        } else if (this.mTorrent == null || this.state != 135) {
            sb = new StringBuilder();
            sb.append(getDownloadPerSize(context));
            sb.append(" | ");
            statusText = getStatusText(context, true, false);
        } else {
            sb = new StringBuilder();
            sb.append(getDownloadPerSize(context));
            sb.append(" | ");
            sb.append(getSeedingText(context));
            sb.append(" | ");
            statusText = this.mTorrent.getSpeedText(true);
        }
        sb.append((Object) statusText);
        return sb.toString();
    }

    public int getOrderNum() {
        return this.orderNum;
    }

    public int getOriginalState() {
        return this.originalState;
    }

    public String getPass() {
        return this.pass;
    }

    public float getPercent() {
        return this.percent;
    }

    public Map<Integer, Float> getPercents() {
        return this.percents;
    }

    public String getPercentsStr() {
        TreeMap<Integer, Float> treeMap;
        if (this.m3u8 || this.mTorrent != null || (treeMap = this.percents) == null) {
            return null;
        }
        return d43.m4300(treeMap.values());
    }

    public float getProgressFloat() {
        if (this.m3u8 && this.totalPartsCount > 0) {
            return Math.min(Math.max(this.totalPartsFinished.get(), this.m3u8PartsStatus.get() / 100.0f) / this.totalPartsCount, 1.0f);
        }
        long j = this.length;
        if (j <= 0) {
            return 0.0f;
        }
        if (j > this.finished.get()) {
            return (float) (this.finished.get() / this.length);
        }
        return 1.0f;
    }

    public int getProgressPercentage() {
        return (int) (getProgressFloat() * 100.0f);
    }

    public String getRawUri() {
        return d43.m4429(this.rawUri, this.uri);
    }

    public String getReferer() {
        return this.referer;
    }

    public String getRefererAny() {
        return !d43.m4749(this.referer) ? this.referer : this.refererOriginal;
    }

    public String getRefererAnyForRefresh() {
        return !d43.m4749(this.refererOriginal) ? this.refererOriginal : !d43.m4749(this.referer) ? this.referer : this.uri;
    }

    public String getRefererOriginal() {
        return this.refererOriginal;
    }

    public Resume getResume() {
        return this.resume;
    }

    public int getRetries() {
        return this.retries;
    }

    public double getRuntime() {
        return this.runtime;
    }

    public String getScriptDownloadId() {
        return this.scriptDownloadId;
    }

    public String getScriptId() {
        return this.scriptId;
    }

    public int getSpecialType() {
        return this.specialType;
    }

    public long getSpeed() {
        return this.speed;
    }

    public CharSequence getSpeedLimits() {
        String str;
        int downLimit = getDownLimit();
        int upLimit = getUpLimit();
        if ((downLimit < 8 || downLimit >= 10240) && (upLimit < 1 || upLimit >= 10240)) {
            str = "<big>∞↓</big> <big>∞↑</big>";
        } else if (downLimit < 8 || downLimit >= 10240) {
            str = "<big>∞↓</big> " + d43.m4674(upLimit << 10, true) + "/s<big>↑</big>";
        } else if (upLimit < 1 || upLimit >= 10240) {
            str = d43.m4674(downLimit << 10, true).concat("/s<big>↓</big> <big>∞↑</big>");
        } else {
            str = d43.m4674(downLimit << 10, true) + "/s<big>↓</big> " + d43.m4674(upLimit << 10, true) + "/s<big>↑</big>";
        }
        return Html.fromHtml(str);
    }

    public CharSequence getSpeedText() {
        if (isTorrent() && d43.f4106.get()) {
            return this.mTorrent.getSpeedText(this.state == 135);
        }
        return d43.m4674(this.speed, true).concat("/s");
    }

    public int getState() {
        return this.state;
    }

    public int getState(boolean z) {
        int i2 = this.state;
        if (!z) {
            return i2;
        }
        if (i2 == 135) {
            return 105;
        }
        return this.state;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0046. Please report as an issue. */
    public CharSequence getStatusText(Context context, boolean z, boolean z2) {
        int i2;
        int i3;
        int i4;
        int i5;
        StringBuilder sb;
        boolean z3 = this.resume == Resume.YES && this.finished.get() > 0;
        switch (this.state) {
            case 101:
                i2 = R.string.started;
                return context.getString(i2);
            case 102:
                i2 = R.string.connecting;
                return context.getString(i2);
            case 103:
                i3 = R.string.downloading;
                return context.getString(i3);
            case 104:
                if (!z2) {
                    return getSpeedText();
                }
                i3 = R.string.downloading;
                return context.getString(i3);
            case 105:
                i2 = R.string.completed;
                return context.getString(i2);
            case 106:
                i2 = R.string.paused;
                return context.getString(i2);
            case 107:
                i2 = R.string.deleted;
                return context.getString(i2);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSearchResultTitle /* 108 */:
                i2 = R.string.download_error_1;
                return context.getString(i2);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu /* 109 */:
                i2 = R.string.connect_error;
                return context.getString(i2);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textColorAlertDialogListItem /* 110 */:
                i2 = R.string.auth_failed;
                return context.getString(i2);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_textColorSearchUrl /* 111 */:
                return getRetryText(context, z);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarNavigationButtonStyle /* 112 */:
                i2 = R.string.pausing;
                return context.getString(i2);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_toolbarStyle /* 113 */:
                i2 = R.string.deleting;
                return context.getString(i2);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipForegroundColor /* 114 */:
                i4 = R.string.file_size_mismatch;
                if (z3) {
                    return TextUtils.concat(d43.m4519(context.getString(R.string.file_size_mismatch).trim(), ".").trim(), ". ", d43.m4750(this.referer, this.refererOriginal) ? context.getString(R.string.refresh_link_after_some_time) : getTextForRefreshingLink(context));
                }
                return context.getString(i4);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipFrameBackground /* 115 */:
                i4 = R.string.resume_not_supported;
                if (z3) {
                    return TextUtils.concat(d43.m4519(context.getString(R.string.resume_not_supported).trim(), ".").trim(), ". ", d43.m4750(this.referer, this.refererOriginal) ? context.getString(R.string.refresh_link_after_some_time) : getTextForRefreshingLink(context));
                }
                return context.getString(i4);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_viewInflaterClass /* 116 */:
                i2 = R.string.queued;
                return context.getString(i2);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBar /* 117 */:
                if (isForceMergeAllowed()) {
                    return TextUtils.concat(d43.m4519(context.getString(R.string.web_page_received).trim(), ".").trim(), ". ", d43.m4750(this.referer, this.refererOriginal) ? context.getString(R.string.refresh_link_after_some_time) : getTextForRefreshingLink(context), " ", context.getString(R.string.or).toLowerCase(context.getResources().getConfiguration().locale), " ", d43.m4451(context, R.string.use_force_file_merge_option, context.getString(R.string.force_file_merge)));
                }
                if (!isMega()) {
                    return TextUtils.concat(d43.m4519(context.getString(R.string.web_page_received).trim(), ".").trim(), ". ", d43.m4750(this.referer, this.refererOriginal) ? context.getString(R.string.login_drive_account_refresh_link, context.getString(R.string.app_name_browser)) : getTextForRefreshingLink(context));
                }
                i5 = R.string.unknown_error_try_later;
                return context.getString(i5);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBarOverlay /* 118 */:
                return context.getString(R.string.not_enough_space);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionModeOverlay /* 119 */:
                i2 = R.string.permission_denied;
                return context.getString(i2);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor /* 120 */:
                i2 = R.string.dir_not_found;
                return context.getString(i2);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMinor /* 121 */:
                boolean isForceMergeAllowed = isForceMergeAllowed();
                int i6 = R.string.file_parts_not_found_server;
                if (isForceMergeAllowed) {
                    return TextUtils.concat(d43.m4519(context.getString(R.string.file_parts_not_found_server).trim(), ".").trim(), ". ", d43.m4750(this.referer, this.refererOriginal) ? context.getString(R.string.refresh_link_after_some_time) : getTextForRefreshingLink(context), " ", context.getString(R.string.or).toLowerCase(context.getResources().getConfiguration().locale), " ", d43.m4451(context, R.string.use_force_file_merge_option, context.getString(R.string.force_file_merge)));
                }
                boolean z4 = this.m3u8;
                if (z3) {
                    if (!z4) {
                        i6 = R.string.file_not_found_server;
                    }
                    return TextUtils.concat(d43.m4519(context.getString(i6).trim(), ".").trim(), ". ", d43.m4750(this.referer, this.refererOriginal) ? context.getString(R.string.refresh_link_after_some_time) : getTextForRefreshingLink(context));
                }
                if (!z4) {
                    i6 = R.string.file_not_found_server;
                }
                return context.getString(i6);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMajor /* 122 */:
                if (isForceMergeAllowed()) {
                    return TextUtils.concat(d43.m4519(context.getString(R.string.access_forbidden_server).trim(), ".").trim(), ". ", d43.m4750(this.referer, this.refererOriginal) ? context.getString(R.string.refresh_link_after_some_time) : getTextForRefreshingLink(context), " ", context.getString(R.string.or).toLowerCase(context.getResources().getConfiguration().locale), " ", d43.m4451(context, R.string.use_force_file_merge_option, context.getString(R.string.force_file_merge)));
                }
                if (!isMega()) {
                    return TextUtils.concat(d43.m4519(context.getString(R.string.access_forbidden_server).trim(), ".").trim(), ". ", d43.m4750(this.referer, this.refererOriginal) ? context.getString(R.string.refresh_link_after_some_time) : getTextForRefreshingLink(context));
                }
                i5 = R.string.unknown_error_try_later;
                return context.getString(i5);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor /* 123 */:
                i2 = R.string.read_only_file_system;
                return context.getString(i2);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMajor /* 124 */:
                i2 = R.string.err_connect_proxy;
                return context.getString(i2);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowMinWidthMinor /* 125 */:
                i2 = R.string.proxy_requires_auth;
                return context.getString(i2);
            case me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowNoTitle /* 126 */:
                i2 = R.string.invalid_login_credentials_proxy;
                return context.getString(i2);
            case 127:
                if (isForceMergeAllowed()) {
                    return TextUtils.concat(d43.m4519(context.getString(R.string.download_link_expired).trim(), ".").trim(), ". ", d43.m4750(this.referer, this.refererOriginal) ? context.getString(R.string.refresh_link_after_some_time) : getTextForRefreshingLink(context), " ", context.getString(R.string.or).toLowerCase(context.getResources().getConfiguration().locale), " ", d43.m4451(context, R.string.use_force_file_merge_option, context.getString(R.string.force_file_merge)));
                }
                if (!isMega()) {
                    return TextUtils.concat(d43.m4519(context.getString(R.string.download_link_expired).trim(), ".").trim(), ". ", d43.m4750(this.referer, this.refererOriginal) ? context.getString(R.string.refresh_link_after_some_time) : getTextForRefreshingLink(context));
                }
                i5 = R.string.unknown_error_try_later;
                return context.getString(i5);
            case 128:
                i2 = R.string.wifi_not_connected;
                return context.getString(i2);
            case 129:
                i2 = R.string.no_network_connection;
                return context.getString(i2);
            case 130:
                return d43.m4749(this.extraMessage) ? "N/A" : this.extraMessage;
            case 131:
                i2 = R.string.creating_file;
                return context.getString(i2);
            case 132:
                if (this.length < 2147483648L || d43.m4271(context, this.dir)) {
                    boolean m4670 = d43.m4670(this.length, this.dir);
                    i3 = R.string.error_creating_file;
                    if (!m4670) {
                        return TextUtils.concat(context.getString(R.string.error_creating_file), ". ", context.getString(R.string.not_enough_space));
                    }
                    return context.getString(i3);
                }
                if (z) {
                    return context.getString(R.string.err_use_phone_storage, context.getString(R.string.phone_storage));
                }
                return Html.fromHtml(context.getString(R.string.err_use_phone_storage, "<b>" + context.getString(R.string.phone_storage) + "</b>"));
            case 133:
                boolean isTorrent = isTorrent();
                i4 = R.string.checking_files;
                if (isTorrent) {
                    sb = new StringBuilder();
                    sb.append(context.getString(R.string.checking_files));
                    sb.append(" (");
                    sb.append(d43.m4731(getTorrent().getCheckingProgress() * 100.0f));
                    sb.append("%)");
                    return sb.toString();
                }
                return context.getString(i4);
            case 134:
                i2 = R.string.downloading_metadata;
                return context.getString(i2);
            case 135:
                if (z2 || this.mTorrent == null) {
                    return getSeedingText(context);
                }
                sb = new StringBuilder();
                sb.append(getSeedingText(context));
                sb.append(" | ");
                sb.append((Object) this.mTorrent.getSpeedText(true));
                return sb.toString();
            case 136:
                i2 = R.string.allocating_space;
                return context.getString(i2);
            case 137:
                i2 = R.string.connecting_peers;
                return context.getString(i2);
            case 138:
                i2 = R.string.torrent_file_missing;
                return context.getString(i2);
            case 139:
            case 143:
            default:
                i2 = R.string.stopped;
                return context.getString(i2);
            case 140:
                i2 = R.string.torrent_already_downloading;
                return context.getString(i2);
            case 141:
                i2 = R.string.torrent_already_finished;
                return context.getString(i2);
            case 142:
                i2 = R.string.torrent_file_invalid;
                return context.getString(i2);
            case 144:
                return context.getString(R.string.merging_files_x, Float.valueOf(this.percent));
            case 145:
            case 154:
            case 155:
            case 156:
                boolean hasFlag = hasFlag(2);
                i5 = R.string.error_merging_file;
                if (hasFlag && d43.m4272(this.originalState, 145, 154, 155, 156)) {
                    return TextUtils.concat(context.getString(R.string.error_merging_file), ". ", context.getString(R.string.file_too_large_for_location));
                }
                int i7 = this.originalState;
                if ((i7 == 145 || i7 == 155) && this.length >= 2147483648L && !d43.m4271(context, this.dir)) {
                    return TextUtils.concat(context.getString(R.string.error_merging_file), ". ", d43.m4451(context, R.string.please_use_x_option_from_menu_item, context.getString(R.string.merge_file_on_x, context.getString(R.string.phone_storage))));
                }
                int i8 = this.originalState;
                if ((i8 == 154 || i8 == 145 || i8 == 155) && !d43.m4670(this.length, this.dir)) {
                    return TextUtils.concat(context.getString(R.string.error_merging_file), ". ", context.getString(R.string.not_enough_space));
                }
                return context.getString(i5);
            case 146:
                i2 = R.string.invalid_filename;
                return context.getString(i2);
            case 147:
                i2 = R.string.invalid_filetype_from_server;
                return context.getString(i2);
            case 148:
                return context.getString(R.string.download_stopped_battery_level_below_x, Integer.valueOf(d43.m4567(context).f11160));
            case 149:
                return context.getString(R.string.decrypting_files_x, Float.valueOf(this.percent));
            case 150:
            case 151:
                return context.getString(R.string.deleting_temp_files_x, Float.valueOf(this.percent));
            case 152:
                return context.getString(R.string.converting_file_x, Float.valueOf(this.percent));
            case 153:
            case 158:
                return context.getString(R.string.moving_file_x, Float.valueOf(this.percent));
            case 157:
                i2 = R.string.access_denied_resume_later;
                return context.getString(i2);
            case 159:
                return context.getString(R.string.error_moving_file, getFile());
            case 160:
                return context.getString(R.string.decompressing_file_x, Float.valueOf(this.percent));
            case 161:
                return d43.m4429(this.extraMessage, context.getString(R.string.server_error));
            case 162:
                i2 = R.string.data_usage_exceeded_current_session_disable_limit_reset_session_or_increase_limit;
                return context.getString(i2);
            case 163:
                i2 = R.string.decryption_key_required_16_byte_base64_format;
                return context.getString(i2);
            case 164:
                i2 = R.string.decryption_key_not_found;
                return context.getString(i2);
            case 165:
                i2 = R.string.decryption_key_invalid;
                return context.getString(i2);
            case 166:
                return d43.m4451(context, R.string.x_token_expired_login_try_again, isMega() ? "Mega" : d43.m4508(this.uri));
            case 167:
                return d43.m4451(context, R.string.x_account_suspended_login_new_try_again, isMega() ? "Mega" : d43.m4508(this.uri));
            case 168:
                return d43.m4451(context, R.string.bandwidth_transfer_quota_exceeded_upgrade_or_login_new_try_again, isMega() ? "Mega" : d43.m4750(this.referer, this.refererOriginal) ? "Google" : d43.m4508(this.uri));
            case 169:
                i5 = R.string.unknown_error_try_later;
                return context.getString(i5);
            case 170:
                return context.getString(R.string.decrypting_files_x, Float.valueOf(this.percent));
            case 171:
                boolean m46702 = d43.m4670(this.length, this.dir);
                i3 = R.string.error_decrypting_file;
                if (!m46702) {
                    return TextUtils.concat(context.getString(R.string.error_decrypting_file), ". ", context.getString(R.string.not_enough_space)).toString();
                }
                return context.getString(i3);
            case 172:
                i2 = R.string.file_deleted_resuming_will_corrupt;
                return context.getString(i2);
        }
    }

    public long getSystemDownloadId() {
        return this.systemDownloadId;
    }

    public long getTempLength() {
        return this.tempLength;
    }

    public String[] getTempTrackers() {
        return this.tempTrackers;
    }

    public String getTempUri() {
        return this.tempUri;
    }

    public int getThreadCount() {
        int i2 = this.threadCount;
        return i2 <= 0 ? this.threadnum : i2;
    }

    public int getThreadCountUser() {
        return this.threadCountUser;
    }

    public int getThreadnum() {
        return this.threadnum;
    }

    public Torrent getTorrent() {
        return this.mTorrent;
    }

    public String getTorrentDownloadedInfo() {
        StringBuilder sb;
        String m4674;
        long j = this.finished.get();
        long j2 = this.length;
        if (j > j2) {
            sb = new StringBuilder();
            sb.append(d43.m4674(this.length, false));
            sb.append("/");
            sb.append(d43.m4674(this.length, false));
            m4674 = " (100%)";
        } else {
            AtomicLong atomicLong = this.finished;
            if (j2 > 0) {
                sb = new StringBuilder();
                sb.append(d43.m4674(atomicLong.get(), false));
                sb.append("/");
                sb.append(d43.m4674(this.length, false));
                sb.append(" (");
                sb.append((this.finished.get() * 100) / this.length);
                m4674 = "%)";
            } else {
                sb = new StringBuilder();
                sb.append(d43.m4674(atomicLong.get(), false));
                sb.append("/");
                m4674 = d43.m4674(this.length, false);
            }
        }
        sb.append(m4674);
        return sb.toString();
    }

    public Priority getTorrentFilePriority(String str, Priority priority) {
        if (!isTorrent() || this.mTorrent.getFiles() == null) {
            return priority;
        }
        for (TorrentFile torrentFile : this.mTorrent.getFiles()) {
            if (torrentFile.getFullpath().equals(str)) {
                return torrentFile.getPriority();
            }
        }
        return priority;
    }

    public int getTotalPartsCount() {
        return this.totalPartsCount;
    }

    public int getTotalPartsCountOrThreadCountForSave() {
        return (this.m3u8 || this.totalPartsCount > 0) ? this.totalPartsCount : this.threadCount;
    }

    public int getTotalPartsFinished() {
        return this.totalPartsFinished.get();
    }

    public int getTotalPartsFinishedUpToDate() {
        return Math.max(this.totalPartsFinished.get(), getM3u8PartsStatus() / 100);
    }

    public int getType() {
        if (isTorrent() && d43.f4106.get()) {
            return 8;
        }
        return this.type;
    }

    public String getUUID() {
        return this.key;
    }

    public int getUpLimit() {
        return d43.m4567(d43.f4112).f11055 ? d43.m4567(d43.f4112).f11083 : this.upLimit;
    }

    public int getUpLimitReal() {
        return this.upLimit;
    }

    public String getUri() {
        return this.uri;
    }

    public int getUseReferer() {
        return this.useReferer;
    }

    public String getUser() {
        return this.user;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean hasFlag(int i2) {
        return (this.flags & i2) != 0;
    }

    public boolean hasStarted() {
        TreeMap<Integer, Float> treeMap = this.percents;
        if (treeMap == null || treeMap.size() == 0) {
            return false;
        }
        Iterator<Float> it = this.percents.values().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().floatValue() > 0.0f) {
                i2++;
            }
        }
        return i2 > 1;
    }

    public boolean hasValidReferer() {
        if (!d43.m4749(this.refererOriginal) && !this.uri.equalsIgnoreCase(this.refererOriginal)) {
            return true;
        }
        if (d43.m4749(this.referer)) {
            return false;
        }
        return true ^ this.uri.equalsIgnoreCase(this.referer);
    }

    public DownloadInfo incrementFinishedParts() {
        this.totalPartsFinished.incrementAndGet();
        return this;
    }

    public int incrementM3u8PartsStatusAndGet(int i2) {
        return this.m3u8PartsStatus.addAndGet(i2);
    }

    public int incrementRetries() {
        int i2 = this.retries + 1;
        this.retries = i2;
        return i2;
    }

    public boolean isAcceptRanges() {
        return this.acceptRanges;
    }

    public boolean isAdvanceDownloadMethod() {
        return this.advanceDownloadMethod;
    }

    public boolean isAudioVideo() {
        return this.linkType == 3;
    }

    public boolean isAvTypeAcceptRanges(int i2) {
        return i2 == 1 ? this.avAudioAcceptRanges : this.avVideoAcceptRanges;
    }

    public boolean isBlob() {
        return d43.m4238("blob:", this.uri);
    }

    public boolean isConnectOk() {
        return this.connectOk;
    }

    public boolean isConnecting() {
        return this.connecting;
    }

    public boolean isConnectingOrPausingOrCancelingOrQueuedOrDownloading() {
        return this.state == 101 || this.state == 112 || this.state == 113 || this.state == 102 || this.state == 116 || this.state == 104 || this.state == 131 || this.state == 133 || this.state == 134 || this.state == 135 || this.state == 136 || this.state == 137 || this.state == 149 || this.state == 150 || this.state == 144 || this.state == 151 || this.state == 152 || this.state == 153 || this.state == 158 || this.state == 170 || this.state == 160;
    }

    public boolean isConversionNeeded() {
        return this.conversionNeeded;
    }

    public boolean isDecryptStateAny() {
        return this.state == 171 || this.state == 170;
    }

    public boolean isDecryptionKeyUpdateAllowed() {
        return this.m3u8 && !((!this.m3u8DecryptionKeyRequired && this.m3u8EncryptedStream) || isFinished() || isMergeStateAny(true, true));
    }

    public boolean isDeleted() {
        return this.state == 107;
    }

    public boolean isDeleting() {
        return this.isDeleting;
    }

    public boolean isDeletingOrDeleted() {
        return this.state == 113 || this.state == 107;
    }

    public boolean isDirIsFolder() {
        return this.version < 4 ? this.mTorrent != null : this.dirIsFolder;
    }

    public boolean isDownloadInProgressOrConnectingOrQueued() {
        return this.state == 102 || this.state == 104 || this.state == 112 || this.state == 116 || this.state == 135 || this.state == 133 || this.state == 136 || this.state == 134 || this.state == 137;
    }

    public boolean isDownloading() {
        return this.state == 104;
    }

    public boolean isDownloadingOrCreatingFileMovingOrOtherTorrentProgress() {
        return this.state == 104 || this.state == 131 || this.state == 133 || this.state == 134 || this.state == 135 || this.state == 136 || this.state == 137 || this.state == 149 || this.state == 150 || this.state == 144 || this.state == 151 || this.state == 152 || this.state == 153 || this.state == 158 || this.state == 170 || this.state == 160;
    }

    public boolean isDownloadingOrSeeding() {
        return this.state == 104 || this.state == 135;
    }

    public boolean isError() {
        return d43.m4741(this.state);
    }

    public boolean isFinished() {
        return this.state == 105;
    }

    public boolean isForceDownload() {
        return this.forceDownload;
    }

    public boolean isForceMergeAllowed() {
        return this.m3u8 && this.totalPartsCount > 0 && getTotalPartsFinished() >= ((int) Math.max(((float) this.totalPartsCount) * 0.9f, (float) (this.totalPartsCount + (-50))));
    }

    public boolean isForceStopped() {
        return this.forceStopped;
    }

    public boolean isForeverStream() {
        return this.specialType == 1;
    }

    public boolean isFromScheduler() {
        return this.fromScheduler;
    }

    public boolean isHasNoAudio() {
        return this.hasNoAudio;
    }

    public boolean isHidden() {
        return this.hidden;
    }

    public boolean isInProgress() {
        return this.state == 101 || this.state == 104 || this.state == 116 || this.state == 103 || this.state == 102 || this.state == 111 || this.state == 131 || this.state == 133 || this.state == 134 || this.state == 135 || this.state == 136 || this.state == 137 || this.state == 149 || this.state == 150 || this.state == 144 || this.state == 151 || this.state == 152 || this.state == 153 || this.state == 158 || this.state == 170 || this.state == 160;
    }

    public boolean isInProgressTorrent() {
        return this.state == 101 || this.state == 104 || this.state == 116 || this.state == 103 || this.state == 102 || this.state == 111 || this.state == 131 || this.state == 133 || this.state == 134 || this.state == 135 || this.state == 136 || this.state == 137 || this.state == 112 || this.state == 113 || this.state == 149 || this.state == 150 || this.state == 144 || this.state == 151 || this.state == 152 || this.state == 153 || this.state == 158 || this.state == 170 || this.state == 160;
    }

    public boolean isInProgressTorrentWithoutQueued() {
        return this.state == 101 || this.state == 104 || this.state == 103 || this.state == 102 || this.state == 111 || this.state == 131 || this.state == 133 || this.state == 134 || this.state == 135 || this.state == 136 || this.state == 137 || this.state == 112 || this.state == 113 || this.state == 149 || this.state == 150 || this.state == 144 || this.state == 151 || this.state == 152 || this.state == 153 || this.state == 158 || this.state == 170 || this.state == 160;
    }

    public boolean isInProgressWithoutQueued() {
        return this.state == 101 || this.state == 104 || this.state == 103 || this.state == 131 || this.state == 102 || this.state == 111 || this.state == 133 || this.state == 134 || this.state == 135 || this.state == 136 || this.state == 137 || this.state == 149 || this.state == 150 || this.state == 144 || this.state == 151 || this.state == 152 || this.state == 153 || this.state == 158 || this.state == 170 || this.state == 160;
    }

    public boolean isM3u8() {
        return this.m3u8;
    }

    public boolean isM3u8DecryptionKeyRequired() {
        return this.m3u8DecryptionKeyRequired;
    }

    public boolean isM3u8EncryptedStream() {
        return this.m3u8EncryptedStream;
    }

    public boolean isMega() {
        return d43.m4263(this.uri, this.referer);
    }

    public boolean isMergeInitialState() {
        if (this.splitFileType || this.conversionNeeded) {
            int i2 = this.originalState;
            if (i2 == 149 || i2 == 154) {
                return true;
            }
        } else {
            int i3 = this.originalState;
            if (i3 == 144 || i3 == 145) {
                return true;
            }
        }
        return false;
    }

    public boolean isMergeStateAny(boolean z, boolean z2) {
        if (this.state == 149 || this.state == 150 || this.state == 144 || this.state == 151 || this.state == 152 || this.state == 153) {
            return true;
        }
        if (z && (this.state == 154 || this.state == 145 || this.state == 155 || this.state == 156)) {
            return true;
        }
        if (z2) {
            return isMergeStateOriginalAny(z);
        }
        return false;
    }

    public boolean isMergeStateOriginalAny(boolean z) {
        int i2 = this.originalState;
        if (i2 == 149 || i2 == 150 || i2 == 144 || i2 == 151 || i2 == 152 || i2 == 153) {
            return true;
        }
        return z && (i2 == 154 || i2 == 145 || i2 == 155 || i2 == 156);
    }

    public boolean isMissing() {
        return isFinished() && this.fileMissing;
    }

    public boolean isMoveFile() {
        return this.moveFile;
    }

    public boolean isMoved() {
        return this.moved;
    }

    public boolean isMovingOrDecrypting() {
        return this.state == 158 || this.state == 170;
    }

    public boolean isMovingOrDecryptingAny() {
        return this.state == 153 || this.state == 159 || this.state == 158 || this.state == 171 || this.state == 170;
    }

    public boolean isMpd() {
        return this.linkType == 2;
    }

    public boolean isNonFinishedNonTorrent() {
        return (isFinished() || isBlob() || isMergeStateAny(true, true) || isTorrent() || isDecryptStateAny()) ? false : true;
    }

    public boolean isNotDownloadingOnPhoneStorage(Context context) {
        if (!TextUtils.isEmpty(this.dir)) {
            String str = d43.m4567(context).f11082;
            if (!TextUtils.isEmpty(str)) {
                if (!this.dir.equals(str)) {
                    if (this.dir.startsWith(str + "/")) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    public boolean isOldM3u8Type() {
        return this.oldM3u8Type;
    }

    public boolean isOldPartsType() {
        return this.oldPartsType;
    }

    public boolean isPaused() {
        return this.state == 106;
    }

    public boolean isPausedOrFinished() {
        return this.state == 106 || this.state == 105;
    }

    public boolean isPausedOrPausing() {
        return this.state == 106 || this.state == 112 || this.state <= 0;
    }

    public boolean isPausedOrPausingOrDeletingOrDeleted() {
        return this.state == 106 || this.state == 112 || this.state == 113 || this.state == 107;
    }

    public boolean isPausedOrStopped() {
        return this.state == 106 || this.state <= 0;
    }

    public boolean isPausingOrCanceling() {
        return this.state == 112 || this.state == 113;
    }

    public boolean isPausingOrCancelingOrMergingNotCheckMoving() {
        return this.state == 112 || this.state == 113 || this.state == 149 || this.state == 150 || this.state == 144 || this.state == 151 || this.state == 152 || this.state == 153;
    }

    public boolean isPausingOrCancelingOrMergingOrMoving() {
        return this.state == 112 || this.state == 113 || this.state == 149 || this.state == 150 || this.state == 144 || this.state == 151 || this.state == 152 || this.state == 153 || this.state == 158 || this.state == 170 || this.state == 160;
    }

    public boolean isPausingOrCancelingOrPausedOrCanceled() {
        return this.state == 112 || this.state == 113 || this.state == 106 || this.state == 107;
    }

    public boolean isPausingOrDeletingOrDeleted() {
        return this.state == 112 || this.state == 113 || this.state == 107;
    }

    public boolean isProxy() {
        return this.proxy;
    }

    public boolean isQueued() {
        return this.state == 116;
    }

    public boolean isRetriedInSession() {
        return this.retriedInSession;
    }

    public boolean isRetry() {
        return this.retry;
    }

    public boolean isSchedulable(Context context) {
        if (!isBlob() && !isMergeStateAny(true, true) && !isDecryptStateAny()) {
            if (!isFinished()) {
                return true;
            }
            if (isTorrent() && d43.m4567(context).f11075) {
                return true;
            }
        }
        return false;
    }

    public boolean isScheduled() {
        return this.scheduled;
    }

    public boolean isSecureUri() {
        return this.secureUri;
    }

    public boolean isSeeding() {
        return this.state == 135;
    }

    public boolean isSplitFileType() {
        return this.splitFileType;
    }

    public boolean isStream() {
        return this.isStream;
    }

    public boolean isSystemDownload() {
        return this.systemDownload;
    }

    public boolean isTorrent() {
        return this.mTorrent != null;
    }

    public boolean isTorrentFileSelectionLocked() {
        if (isInProgressTorrent()) {
            return !(this.state == 104 || this.state == 137) || (getLength() > 0 && getFinished() >= getLength());
        }
        return false;
    }

    public boolean isUseDBResume() {
        return this.useDBResume;
    }

    public boolean isUseUuidForPartsName() {
        return this.useUuidForPartsName;
    }

    public boolean isValid() {
        return (d43.m4749(this.uri) || d43.m4749(this.name)) ? false : true;
    }

    public boolean isWifiOk(Context context) {
        if (!this.fromScheduler ? this.wifiOnly : this.wifiOnlyScheduler) {
            if (!this.forceDownload && !d43.m4288(context)) {
                return false;
            }
        }
        return true;
    }

    public boolean isWifiOnly() {
        return this.wifiOnly;
    }

    public boolean isWifiOnlySchedulerOrNotForced() {
        if (this.forceDownload) {
            return false;
        }
        return this.fromScheduler ? this.wifiOnlyScheduler : this.wifiOnly;
    }

    public boolean isfFmpegConcatRequired() {
        return this.fFmpegConcatRequired;
    }

    public boolean isfFmpegConcatRequiredForAudio() {
        return this.fFmpegConcatRequiredForAudio;
    }

    public boolean isfFmpegConcatRequiredForVideo() {
        return this.fFmpegConcatRequiredForVideo;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x031f A[Catch: all -> 0x04c2, TRY_LEAVE, TryCatch #15 {all -> 0x04c2, blocks: (B:283:0x0319, B:285:0x031f), top: B:282:0x0319, outer: #28 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x039f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x039a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void loadAdditionalFileDetails(Context context) {
        boolean z;
        ParcelFileDescriptor parcelFileDescriptor;
        long j;
        double d;
        MediaMetadataRetriever mediaMetadataRetriever;
        int i2;
        int i3;
        String str;
        int i4;
        ParcelFileDescriptor parcelFileDescriptor2;
        long j2;
        String str2;
        int i5;
        String str3;
        int i6;
        double d2;
        int i7;
        long j3;
        String str4;
        int i8;
        String str5;
        DownloadInfo m7385;
        ParcelFileDescriptor parcelFileDescriptor3;
        ParcelFileDescriptor parcelFileDescriptor4;
        int i9;
        int i10;
        String str6;
        ExifInterface exifInterface;
        ZipFile zipFile = null;
        Bitmap bitmap = null;
        r2 = null;
        PdfRenderer pdfRenderer = null;
        try {
            this.additionalFileDetails = null;
            int i11 = this.type;
            int i12 = 0;
            if (i11 == 3 || i11 == 4) {
                if (!isM3u8() || isFinished()) {
                    try {
                        z = true;
                    } catch (Throwable unused) {
                        z = true;
                    }
                    try {
                        parcelFileDescriptor = new lx0(this.dir, this.name).m7007();
                    } catch (Throwable unused2) {
                        parcelFileDescriptor = null;
                        j = 0;
                        d = 0.0d;
                        mediaMetadataRetriever = null;
                        i2 = 0;
                        i3 = 0;
                        str = null;
                        i4 = 0;
                        try {
                            if (isM3u8()) {
                            }
                            if (mediaMetadataRetriever != null) {
                            }
                            if (parcelFileDescriptor2 != null) {
                            }
                            str2 = null;
                            i6 = i2;
                            int i13 = i4;
                            d2 = d;
                            i7 = i13;
                            j3 = j;
                            str4 = str2;
                            i8 = i3;
                            if (this.type == 4) {
                            }
                        } catch (Throwable th) {
                            ParcelFileDescriptor parcelFileDescriptor5 = parcelFileDescriptor;
                            if (mediaMetadataRetriever != null) {
                                try {
                                    mediaMetadataRetriever.release();
                                } catch (Throwable unused3) {
                                }
                            }
                            if (parcelFileDescriptor5 == null) {
                                throw th;
                            }
                            try {
                                parcelFileDescriptor5.close();
                                throw th;
                            } catch (Throwable unused4) {
                                throw th;
                            }
                        }
                    }
                    try {
                        mediaMetadataRetriever = new MediaMetadataRetriever();
                        try {
                            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
                            i3 = d43.m4499(0, mediaMetadataRetriever.extractMetadata(18));
                        } catch (Throwable unused5) {
                            i3 = 0;
                        }
                        try {
                            i2 = d43.m4499(0, mediaMetadataRetriever.extractMetadata(19));
                        } catch (Throwable unused6) {
                            i2 = 0;
                            j = 0;
                            d = 0.0d;
                            str = null;
                            i4 = 0;
                            if (isM3u8()) {
                                j2 = 0;
                                double d3 = this.runtime;
                                if (!TextUtils.isEmpty(this.identifier)) {
                                    String str7 = this.identifier;
                                    if (str7.contains("`~>")) {
                                        str7 = this.identifier.split("\\Q`~>\\E")[0];
                                    }
                                    Map map = (Map) d43.f4186.O(str7, new yv2().getType());
                                    String str8 = (String) map.get("width");
                                    if (str8 != null) {
                                        Locale locale = Locale.ROOT;
                                        parcelFileDescriptor2 = parcelFileDescriptor;
                                        try {
                                        } catch (Throwable unused7) {
                                            d = d3;
                                            if (mediaMetadataRetriever != null) {
                                            }
                                            if (parcelFileDescriptor2 != null) {
                                            }
                                            str2 = null;
                                            i6 = i2;
                                            int i132 = i4;
                                            d2 = d;
                                            i7 = i132;
                                            j3 = j;
                                            str4 = str2;
                                            i8 = i3;
                                            if (this.type == 4) {
                                            }
                                        }
                                        if (str8.toLowerCase(locale).contains("x")) {
                                            String[] split = str8.toLowerCase(locale).split("x");
                                            i3 = d43.m4499(0, split[0]);
                                            str3 = split[z ? 1 : 0];
                                            i5 = 0;
                                            i2 = d43.m4499(i5, str3);
                                            d = d3;
                                        }
                                    } else {
                                        parcelFileDescriptor2 = parcelFileDescriptor;
                                    }
                                    i5 = 0;
                                    i3 = d43.m4499(0, (String) map.get("width"));
                                    str3 = (String) map.get("height");
                                    i2 = d43.m4499(i5, str3);
                                    d = d3;
                                }
                                parcelFileDescriptor2 = parcelFileDescriptor;
                                d = d3;
                            } else {
                                parcelFileDescriptor2 = parcelFileDescriptor;
                                j2 = 0;
                            }
                            if (mediaMetadataRetriever != null) {
                                try {
                                    mediaMetadataRetriever.release();
                                } catch (Throwable unused8) {
                                }
                            }
                            if (parcelFileDescriptor2 != null) {
                                try {
                                    parcelFileDescriptor2.close();
                                } catch (Throwable unused9) {
                                }
                            }
                            str2 = null;
                            i6 = i2;
                            int i1322 = i4;
                            d2 = d;
                            i7 = i1322;
                            j3 = j;
                            str4 = str2;
                            i8 = i3;
                            if (this.type == 4) {
                            }
                        }
                        try {
                            d = Math.ceil(d43.m4497(mediaMetadataRetriever.extractMetadata(9)) / 1000.0d);
                            try {
                                j = d43.m4247(mediaMetadataRetriever.extractMetadata(20), 0L);
                            } catch (Throwable unused10) {
                                j = 0;
                            }
                        } catch (Throwable unused11) {
                            j = 0;
                            d = 0.0d;
                            str = null;
                            i4 = 0;
                            if (isM3u8()) {
                            }
                            if (mediaMetadataRetriever != null) {
                            }
                            if (parcelFileDescriptor2 != null) {
                            }
                            str2 = null;
                            i6 = i2;
                            int i13222 = i4;
                            d2 = d;
                            i7 = i13222;
                            j3 = j;
                            str4 = str2;
                            i8 = i3;
                            if (this.type == 4) {
                            }
                        }
                    } catch (Throwable unused12) {
                        j = 0;
                        d = 0.0d;
                        mediaMetadataRetriever = null;
                        i2 = 0;
                        i3 = 0;
                        str = null;
                        i4 = 0;
                        if (isM3u8()) {
                        }
                        if (mediaMetadataRetriever != null) {
                        }
                        if (parcelFileDescriptor2 != null) {
                        }
                        str2 = null;
                        i6 = i2;
                        int i132222 = i4;
                        d2 = d;
                        i7 = i132222;
                        j3 = j;
                        str4 = str2;
                        i8 = i3;
                        if (this.type == 4) {
                        }
                    }
                    try {
                        if (this.type == 3) {
                            str = mediaMetadataRetriever.extractMetadata(2);
                            try {
                                i4 = d43.m4499(0, mediaMetadataRetriever.extractMetadata(8));
                            } catch (Throwable unused13) {
                                i4 = 0;
                                if (isM3u8()) {
                                }
                                if (mediaMetadataRetriever != null) {
                                }
                                if (parcelFileDescriptor2 != null) {
                                }
                                str2 = null;
                                i6 = i2;
                                int i1322222 = i4;
                                d2 = d;
                                i7 = i1322222;
                                j3 = j;
                                str4 = str2;
                                i8 = i3;
                                if (this.type == 4) {
                                }
                            }
                            try {
                                str5 = mediaMetadataRetriever.extractMetadata(7);
                            } catch (Throwable unused14) {
                                if (isM3u8()) {
                                }
                                if (mediaMetadataRetriever != null) {
                                }
                                if (parcelFileDescriptor2 != null) {
                                }
                                str2 = null;
                                i6 = i2;
                                int i13222222 = i4;
                                d2 = d;
                                i7 = i13222222;
                                j3 = j;
                                str4 = str2;
                                i8 = i3;
                                if (this.type == 4) {
                                }
                            }
                        } else {
                            str5 = null;
                            str = null;
                            i4 = 0;
                        }
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Throwable unused15) {
                        }
                        try {
                            parcelFileDescriptor.close();
                        } catch (Throwable unused16) {
                        }
                        str2 = str5;
                        j2 = 0;
                    } catch (Throwable unused17) {
                        str = null;
                        i4 = 0;
                        if (isM3u8()) {
                        }
                        if (mediaMetadataRetriever != null) {
                        }
                        if (parcelFileDescriptor2 != null) {
                        }
                        str2 = null;
                        i6 = i2;
                        int i132222222 = i4;
                        d2 = d;
                        i7 = i132222222;
                        j3 = j;
                        str4 = str2;
                        i8 = i3;
                        if (this.type == 4) {
                        }
                    }
                    i6 = i2;
                    int i1322222222 = i4;
                    d2 = d;
                    i7 = i1322222222;
                    j3 = j;
                    str4 = str2;
                    i8 = i3;
                } else {
                    if (isM3u8()) {
                        d2 = this.runtime;
                        try {
                            if (TextUtils.isEmpty(this.identifier)) {
                                i6 = 0;
                                i8 = 0;
                            } else {
                                String str9 = this.identifier;
                                if (str9.contains("`~>")) {
                                    str9 = this.identifier.split("\\Q`~>\\E")[0];
                                }
                                Map map2 = (Map) d43.f4186.O(str9, new yv2().getType());
                                String str10 = (String) map2.get("width");
                                if (str10 != null) {
                                    Locale locale2 = Locale.ROOT;
                                    if (str10.toLowerCase(locale2).contains("x")) {
                                        String[] split2 = str10.toLowerCase(locale2).split("x");
                                        i8 = d43.m4499(0, split2[0]);
                                        try {
                                            i6 = d43.m4499(0, split2[1]);
                                        } catch (Throwable unused18) {
                                            i6 = 0;
                                            j2 = 0;
                                            j3 = 0;
                                            z = true;
                                            i7 = 0;
                                            str4 = null;
                                            str = null;
                                            if (this.type == 4) {
                                            }
                                        }
                                    }
                                }
                                int m4499 = d43.m4499(0, (String) map2.get("width"));
                                try {
                                    int m44992 = d43.m4499(0, (String) map2.get("height"));
                                    i8 = m4499;
                                    i6 = m44992;
                                } catch (Throwable unused19) {
                                    i8 = m4499;
                                    i6 = 0;
                                    j2 = 0;
                                    j3 = 0;
                                    z = true;
                                    i7 = 0;
                                    str4 = null;
                                    str = null;
                                    if (this.type == 4) {
                                    }
                                }
                            }
                        } catch (Throwable unused20) {
                            i8 = 0;
                        }
                    } else {
                        i6 = 0;
                        i8 = 0;
                        d2 = 0.0d;
                    }
                    j2 = 0;
                    j3 = 0;
                    z = true;
                    i7 = 0;
                    str4 = null;
                    str = null;
                }
                if (this.type == 4) {
                    if (d2 > 0.0d || i8 > 0 || i6 > 0 || j3 > j2) {
                        LinkedHashMap<CharSequence, CharSequence> linkedHashMap = new LinkedHashMap<>(4);
                        this.additionalFileDetails = linkedHashMap;
                        if (j3 > j2) {
                            linkedHashMap.put(context.getString(R.string.bitrate), d43.m4673(j3, null, 1, false, true).toLowerCase(Locale.ROOT) + "/s");
                        }
                        if (d2 > 0.0d) {
                            this.additionalFileDetails.put(context.getString(R.string.duration), d43.m4252(d2, z, false));
                        }
                        if (i8 > 0) {
                            this.additionalFileDetails.put(context.getString(R.string.width), String.valueOf(i8));
                        }
                        if (i6 > 0) {
                            this.additionalFileDetails.put(context.getString(R.string.height), String.valueOf(i6));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (d2 > 0.0d || j3 > j2 || i7 > 0 || !TextUtils.isEmpty(str) || !TextUtils.isEmpty(str4)) {
                    LinkedHashMap<CharSequence, CharSequence> linkedHashMap2 = new LinkedHashMap<>(5);
                    this.additionalFileDetails = linkedHashMap2;
                    if (j3 > j2) {
                        linkedHashMap2.put(context.getString(R.string.bitrate), d43.m4673(j3, null, 1, false, true).toLowerCase(Locale.ROOT) + "/s");
                    }
                    if (d2 > 0.0d) {
                        this.additionalFileDetails.put(context.getString(R.string.duration), d43.m4252(d2, true, false));
                    }
                    if (!TextUtils.isEmpty(str)) {
                        this.additionalFileDetails.put(context.getString(R.string.artist), str);
                    }
                    if (i7 > 0) {
                        this.additionalFileDetails.put(context.getString(R.string.year), String.valueOf(i7));
                    }
                    if (TextUtils.isEmpty(str4)) {
                        return;
                    }
                    this.additionalFileDetails.put(context.getString(R.string.hint_title), str4);
                    return;
                }
                return;
            }
            try {
                if (i11 == 5) {
                    lx0 lx0Var = new lx0(this.dir, this.name);
                    try {
                        parcelFileDescriptor4 = lx0Var.m7007();
                    } catch (Throwable unused21) {
                        parcelFileDescriptor4 = null;
                    }
                    try {
                        exifInterface = new ExifInterface(parcelFileDescriptor4.getFileDescriptor());
                        i9 = exifInterface.getAttributeInt("ImageWidth", 0);
                        try {
                            i10 = exifInterface.getAttributeInt("ImageLength", 0);
                        } catch (Throwable unused22) {
                            i10 = 0;
                        }
                    } catch (Throwable unused23) {
                        i9 = 0;
                        i10 = 0;
                        if (parcelFileDescriptor4 != null) {
                            try {
                                parcelFileDescriptor4.close();
                            } catch (Throwable unused24) {
                            }
                        }
                        str6 = null;
                        if (i9 > 0) {
                        }
                        if (parcelFileDescriptor4 != null) {
                        }
                        try {
                            parcelFileDescriptor4 = lx0Var.m7007();
                            bitmap = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor4.getFileDescriptor());
                            i9 = bitmap.getWidth();
                            i10 = bitmap.getHeight();
                            try {
                                bitmap.recycle();
                            } catch (Throwable unused25) {
                            }
                            try {
                                parcelFileDescriptor4.close();
                            } catch (Throwable unused26) {
                            }
                            if (i9 <= 0) {
                                return;
                            } else {
                                return;
                            }
                        } finally {
                        }
                    }
                    try {
                        i12 = exifInterface.getAttributeInt("Orientation", 0);
                        str6 = exifInterface.getAttribute("Artist");
                        try {
                            parcelFileDescriptor4.close();
                        } catch (Throwable unused27) {
                        }
                    } catch (Throwable unused28) {
                        if (parcelFileDescriptor4 != null) {
                        }
                        str6 = null;
                        if (i9 > 0) {
                        }
                        if (parcelFileDescriptor4 != null) {
                        }
                        parcelFileDescriptor4 = lx0Var.m7007();
                        bitmap = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor4.getFileDescriptor());
                        i9 = bitmap.getWidth();
                        i10 = bitmap.getHeight();
                        bitmap.recycle();
                        parcelFileDescriptor4.close();
                        if (i9 <= 0) {
                        }
                    }
                    if (i9 > 0 || i10 <= 0) {
                        if (parcelFileDescriptor4 != null) {
                            try {
                                parcelFileDescriptor4.close();
                            } catch (Throwable unused29) {
                            }
                        }
                        parcelFileDescriptor4 = lx0Var.m7007();
                        bitmap = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor4.getFileDescriptor());
                        i9 = bitmap.getWidth();
                        i10 = bitmap.getHeight();
                        bitmap.recycle();
                        parcelFileDescriptor4.close();
                    }
                    if (i9 <= 0 || i10 <= 0) {
                        return;
                    }
                    LinkedHashMap<CharSequence, CharSequence> linkedHashMap3 = new LinkedHashMap<>(3);
                    this.additionalFileDetails = linkedHashMap3;
                    linkedHashMap3.put(context.getString(R.string.width), String.valueOf(i9));
                    this.additionalFileDetails.put(context.getString(R.string.height), String.valueOf(i10));
                    if (!TextUtils.isEmpty(str6)) {
                        this.additionalFileDetails.put(context.getString(R.string.artist), str6);
                    }
                    this.additionalFileDetails.put(context.getString(R.string.orientation), i12 + "°");
                    return;
                }
                if (i11 == 2) {
                    if (this.name.toLowerCase(Locale.ROOT).endsWith(".pdf")) {
                        try {
                            parcelFileDescriptor3 = new lx0(this.dir, this.name).m7007();
                            try {
                                PdfRenderer pdfRenderer2 = new PdfRenderer(parcelFileDescriptor3);
                                try {
                                    int pageCount = pdfRenderer2.getPageCount();
                                    if (pageCount > 0) {
                                        String string = context.getString(R.string.page_count);
                                        String valueOf = String.valueOf(pageCount);
                                        HashMap hashMap = d43.O;
                                        LinkedHashMap<CharSequence, CharSequence> linkedHashMap4 = new LinkedHashMap<>(1);
                                        linkedHashMap4.put(string, valueOf);
                                        this.additionalFileDetails = linkedHashMap4;
                                    }
                                    try {
                                        pdfRenderer2.close();
                                    } catch (Throwable unused30) {
                                    }
                                    if (parcelFileDescriptor3 == null) {
                                        return;
                                    }
                                } catch (Throwable unused31) {
                                    pdfRenderer = pdfRenderer2;
                                    if (pdfRenderer != null) {
                                        try {
                                            pdfRenderer.close();
                                        } catch (Throwable unused32) {
                                        }
                                    }
                                    if (parcelFileDescriptor3 == null) {
                                        return;
                                    }
                                    parcelFileDescriptor3.close();
                                    return;
                                }
                            } catch (Throwable unused33) {
                            }
                        } catch (Throwable unused34) {
                            parcelFileDescriptor3 = null;
                        }
                        parcelFileDescriptor3.close();
                        return;
                    }
                    return;
                }
                if (i11 != 1) {
                    if (!isTorrent() || (m7385 = mz.m7342(context).m7385(getUUID())) == null || !m7385.isTorrent() || m7385.getTorrent().getFiles() == null || m7385.getTorrent().getFiles().length <= 0) {
                        return;
                    }
                    TorrentFile[] files = m7385.getTorrent().getFiles();
                    int length = files.length;
                    int i14 = 0;
                    while (i12 < length) {
                        if (files[i12].getPriority() != Priority.IGNORE) {
                            i14++;
                        }
                        i12++;
                    }
                    String string2 = context.getString(R.string.number_of_files);
                    String valueOf2 = String.valueOf(m7385.getTorrent().getFiles().length);
                    String string3 = context.getString(R.string.selected_files);
                    String valueOf3 = String.valueOf(i14);
                    LinkedHashMap<CharSequence, CharSequence> linkedHashMap5 = new LinkedHashMap<>(2);
                    linkedHashMap5.put(string2, valueOf2);
                    linkedHashMap5.put(string3, valueOf3);
                    this.additionalFileDetails = linkedHashMap5;
                    return;
                }
                if (!this.name.toLowerCase(Locale.ROOT).endsWith(".zip")) {
                    return;
                }
                try {
                    ZipFile zipFile2 = new ZipFile(getFile());
                    try {
                        int size = zipFile2.size();
                        if (size > 0) {
                            String string4 = context.getString(R.string.entry_count);
                            String valueOf4 = String.valueOf(size);
                            HashMap hashMap2 = d43.O;
                            LinkedHashMap<CharSequence, CharSequence> linkedHashMap6 = new LinkedHashMap<>(1);
                            linkedHashMap6.put(string4, valueOf4);
                            this.additionalFileDetails = linkedHashMap6;
                        }
                        zipFile2.close();
                    } catch (Throwable unused35) {
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            zipFile.close();
                        }
                    }
                } catch (Throwable unused36) {
                }
            } catch (Throwable unused37) {
            }
        } catch (Throwable unused38) {
            this.additionalFileDetails = null;
        }
    }

    public DownloadInfo resetDynamicData(boolean z, boolean z2) {
        this.speed = 0L;
        if (z) {
            this.length = 0L;
            this.avVideoLength = 0L;
            this.avAudioLength = 0L;
        }
        this.finished.set(0L);
        this.avVideoFinished.set(0L);
        this.avAudioFinished.set(0L);
        this.lastCompleted.set(0L);
        this.percents = null;
        this.left.set(this.length);
        this.extraMessage = null;
        this.retries = 0;
        this.completedOn = 0L;
        this.addedOn = System.currentTimeMillis();
        this.created = 0L;
        this.state = 0;
        this.error = 0;
        this.downloadInCurrentSession = 0L;
        this.lastActiveTime = 0L;
        this.activeTime = 0L;
        this.m3u8Eta = 0L;
        this.isDeleting = false;
        this.retriedInSession = false;
        if (z2) {
            this.version = 5;
            this.totalPartsFinished.set(0);
            this.m3u8PartsStatus.set(0);
            this.systemDownloadId = -1L;
        }
        return this;
    }

    public DownloadInfo resetRetries() {
        this.retries = 0;
        return this;
    }

    public DownloadInfo setAcceptRanges(boolean z) {
        this.acceptRanges = z;
        return this;
    }

    public void setActiveTime(long j) {
        this.activeTime = j;
    }

    public DownloadInfo setAddedOn(long j) {
        this.addedOn = j;
        return this;
    }

    public DownloadInfo setAddedOn(String str) {
        try {
            this.addedOn = Long.parseLong(str);
        } catch (Exception unused) {
            this.addedOn = 0L;
        }
        return this;
    }

    public DownloadInfo setAdditionalFields(String str) {
        this.additionalFields = str;
        return this;
    }

    public DownloadInfo setAdditionalHeaders(String str) {
        this.additionalHeaders = str;
        return this;
    }

    public DownloadInfo setAdvanceDownloadMethod(boolean z) {
        this.advanceDownloadMethod = z;
        return this;
    }

    public DownloadInfo setAudioUri(String str) {
        this.audioUri = str;
        return this;
    }

    public DownloadInfo setAvTypeAcceptRanges(int i2, boolean z) {
        if (i2 == 1) {
            this.avAudioAcceptRanges = z;
        } else {
            this.avVideoAcceptRanges = z;
        }
        return this;
    }

    public void setAvTypeFinished(int i2, long j) {
        (i2 == 1 ? this.avAudioFinished : this.avVideoFinished).set(j);
    }

    public DownloadInfo setAvTypeLength(int i2, long j) {
        if (i2 == 1) {
            this.avAudioLength = j;
        } else {
            this.avVideoLength = j;
        }
        return this;
    }

    public DownloadInfo setCompletedOn(long j) {
        this.completedOn = j;
        return this;
    }

    public DownloadInfo setCompletedOn(String str) {
        try {
            this.completedOn = Long.parseLong(str);
        } catch (Exception unused) {
            this.completedOn = 0L;
        }
        return this;
    }

    public void setConnectOk(boolean z) {
        this.connectOk = z;
    }

    public void setConnecting(boolean z) {
        this.connecting = z;
    }

    public void setContentEncoding(String str) {
        this.contentEncoding = str;
    }

    public DownloadInfo setContentType(String str) {
        this.contentType = str;
        return this;
    }

    public DownloadInfo setConversionNeeded(boolean z) {
        this.conversionNeeded = z;
        return this;
    }

    public DownloadInfo setCookies(String str) {
        this.cookies = str;
        return this;
    }

    public DownloadInfo setCreated(long j) {
        this.created = j;
        return this;
    }

    public DownloadInfo setCredentials(String str, String str2) {
        Credential m4478;
        if (d43.m4749(this.uri) || (!(d43.m4749(str) || d43.m4749(str2)) || (m4478 = d43.m4478(this.uri)) == null)) {
            this.user = str;
            this.pass = str2;
        } else {
            this.user = m4478.getUsername();
            this.pass = m4478.getPassword();
        }
        return this;
    }

    public DownloadInfo setCredentialsForced(String str, String str2) {
        this.user = str;
        this.pass = str2;
        return this;
    }

    public DownloadInfo setDefaultLimits(Context context) {
        this.upLimit = d43.m4567(context).f11083;
        this.downLimit = d43.m4567(context).f11086;
        return this;
    }

    public DownloadInfo setDeleting(boolean z) {
        this.isDeleting = z;
        return this;
    }

    public DownloadInfo setDir(String str) {
        this.dir = d43.m4749(str) ? "" : str.trim();
        return this;
    }

    public DownloadInfo setDir(String str, String str2) {
        String str3;
        if (d43.m4749(str)) {
            str3 = "";
        } else {
            str3 = str.trim() + str2.trim();
        }
        this.dir = str3;
        return this;
    }

    public void setDirIsFolder(boolean z) {
        this.dirIsFolder = z;
    }

    public DownloadInfo setDownLimit(int i2) {
        this.downLimit = i2;
        return this;
    }

    public DownloadInfo setDownLimitScheduler(int i2) {
        this.downLimitScheduler = i2;
        return this;
    }

    public void setDownloadInCurrentSession(long j) {
        this.downloadInCurrentSession = j;
    }

    public DownloadInfo setError(int i2) {
        this.error = i2;
        return this;
    }

    public void setExpandDetails(int i2) {
        this.expandDetails = i2;
    }

    public DownloadInfo setExtraMessage(String str) {
        this.extraMessage = str;
        return this;
    }

    public DownloadInfo setFinished(long j) {
        AtomicLong atomicLong = this.finished;
        if (j < 0) {
            j = 0;
        }
        atomicLong.set(j);
        return this;
    }

    public DownloadInfo setFlag(int i2, boolean z) {
        int i3 = this.flags;
        this.flags = z ? i2 | i3 : (~i2) & i3;
        return this;
    }

    public DownloadInfo setFlags(int i2) {
        this.flags = i2;
        return this;
    }

    public DownloadInfo setForceDownload(boolean z) {
        this.forceDownload = z;
        return this;
    }

    public DownloadInfo setForceStopped(boolean z) {
        this.forceStopped = z;
        return this;
    }

    public DownloadInfo setFromScheduler(boolean z) {
        this.fromScheduler = z;
        return this;
    }

    public DownloadInfo setHasNoAudio(boolean z) {
        this.hasNoAudio = z;
        return this;
    }

    public DownloadInfo setHidden(boolean z) {
        this.hidden = z;
        return this;
    }

    public DownloadInfo setId(int i2) {
        this.id = i2;
        return this;
    }

    public DownloadInfo setIdentifier(String str) {
        this.identifier = str;
        return this;
    }

    public DownloadInfo setInitialUrl(String str) {
        this.initialUrl = str;
        return this;
    }

    public DownloadInfo setKey(String str) {
        if (str != null) {
            str = str.toUpperCase(Locale.ROOT);
        }
        this.key = str;
        return this;
    }

    public void setLastActiveTime(long j) {
        this.lastActiveTime = j;
    }

    public DownloadInfo setLastCompleted(long j) {
        this.lastCompleted.set(j);
        return this;
    }

    public DownloadInfo setLeft(long j) {
        this.left.set(j);
        return this;
    }

    public DownloadInfo setLength(long j) {
        this.length = j;
        return this;
    }

    public DownloadInfo setLinkType(int i2) {
        this.linkType = i2;
        return this;
    }

    public DownloadInfo setM3u8(boolean z) {
        this.m3u8 = z;
        return this;
    }

    public DownloadInfo setM3u8DecryptionKeyRequired(boolean z) {
        this.m3u8DecryptionKeyRequired = z;
        return this;
    }

    public DownloadInfo setM3u8EncryptedStream(boolean z) {
        this.m3u8EncryptedStream = z;
        return this;
    }

    public void setM3u8Eta(long j) {
        this.m3u8Eta = j;
    }

    public DownloadInfo setM3u8PartsStatus(int i2) {
        this.m3u8PartsStatus.set(i2);
        return this;
    }

    public DownloadInfo setM3u8Threadnum(int i2) {
        this.m3u8Threadnum = i2;
        return this;
    }

    public DownloadInfo setMaxRetries(int i2) {
        this.maxRetries = i2;
        return this;
    }

    public DownloadInfo setMissing(boolean z) {
        this.fileMissing = z;
        return this;
    }

    public DownloadInfo setMissingFileInd(boolean z) {
        boolean z2;
        if (z) {
            try {
                if (d43.m4567(d43.f4112).f11249) {
                    z2 = (d43.m4749(this.dir) || d43.m4749(this.name)) ? false : !new lx0(this.dir, this.name).m7014();
                }
                this.fileMissing = z2;
            } catch (Throwable unused) {
            }
        }
        return this;
    }

    public DownloadInfo setMoveFile(boolean z) {
        this.moveFile = z;
        return this;
    }

    public DownloadInfo setMoved(boolean z) {
        this.moved = z;
        return this;
    }

    public DownloadInfo setName(String str) {
        if (str != null) {
            str = str.replace("/", "-").trim();
        }
        this.name = str;
        return this;
    }

    public DownloadInfo setNameOrig(String str) {
        this.nameOrig = str;
        return this;
    }

    public DownloadInfo setNameTitle(String str) {
        if (getLength(str) <= 230) {
            this.nameTitle = str;
        }
        return this;
    }

    public DownloadInfo setOldM3u8Type(boolean z) {
        this.oldM3u8Type = z;
        return this;
    }

    public DownloadInfo setOldPartsType(boolean z) {
        this.oldPartsType = z;
        return this;
    }

    public DownloadInfo setOrderNum(int i2) {
        this.orderNum = i2;
        return this;
    }

    public void setOriginalState(int i2) {
        this.originalState = i2;
    }

    public DownloadInfo setPercent(float f) {
        this.percent = f;
        return this;
    }

    public DownloadInfo setPercents(TreeMap<Integer, Float> treeMap) {
        this.percents = treeMap;
        return this;
    }

    public DownloadInfo setProxy(boolean z) {
        this.proxy = z;
        return this;
    }

    public DownloadInfo setRawUri(String str) {
        this.rawUri = str;
        return this;
    }

    public DownloadInfo setReferer(String str) {
        this.referer = str;
        return this;
    }

    public DownloadInfo setRefererOriginal(String str) {
        this.refererOriginal = str;
        return this;
    }

    public DownloadInfo setResume(int i2) {
        this.resume = i2 != 1 ? i2 != 2 ? Resume.NONE : Resume.NO : Resume.YES;
        return this;
    }

    public DownloadInfo setResume(Resume resume) {
        this.resume = resume;
        return this;
    }

    public DownloadInfo setResume(boolean z) {
        this.resume = z ? Resume.YES : Resume.NO;
        return this;
    }

    public DownloadInfo setRetriedInSession(boolean z) {
        this.retriedInSession = z;
        return this;
    }

    public DownloadInfo setRetries(int i2) {
        this.retries = i2;
        return this;
    }

    public DownloadInfo setRetry(boolean z) {
        this.retry = z;
        return this;
    }

    public DownloadInfo setRuntime(double d) {
        this.runtime = d;
        return this;
    }

    public DownloadInfo setScheduled(boolean z) {
        this.scheduled = z;
        return this;
    }

    public DownloadInfo setScriptDownloadId(String str) {
        this.scriptDownloadId = str;
        return this;
    }

    public DownloadInfo setScriptId(String str) {
        this.scriptId = str;
        return this;
    }

    public DownloadInfo setSecureUri(boolean z) {
        this.secureUri = z;
        return this;
    }

    public DownloadInfo setSpecialType(int i2) {
        this.specialType = i2;
        return this;
    }

    public DownloadInfo setSpeed(long j) {
        this.speed = j;
        return this;
    }

    public DownloadInfo setSplitFileType(boolean z) {
        this.splitFileType = z;
        return this;
    }

    public DownloadInfo setState(int i2) {
        this.state = i2;
        return this;
    }

    public DownloadInfo setStream(boolean z) {
        this.isStream = z;
        return this;
    }

    public DownloadInfo setSystemDownload(boolean z) {
        this.systemDownload = z;
        return this;
    }

    public DownloadInfo setSystemDownloadId(long j) {
        this.systemDownloadId = j;
        return this;
    }

    public void setTempLength(long j) {
        this.tempLength = j;
    }

    public void setTempTrackers(String[] strArr) {
        this.tempTrackers = strArr;
    }

    public void setTempUri(String str) {
        this.tempUri = str;
    }

    public DownloadInfo setThreadCount(int i2) {
        this.threadCount = i2;
        return this;
    }

    public DownloadInfo setThreadCountUser(int i2) {
        this.threadCountUser = i2;
        return this;
    }

    public DownloadInfo setThreadnum(int i2, boolean z) {
        this.threadnum = i2;
        if (z) {
            this.m3u8Threadnum = i2;
        }
        return this;
    }

    public DownloadInfo setTorrent(Torrent torrent) {
        this.mTorrent = torrent;
        if (torrent != null && d43.f4106.get()) {
            this.type = 8;
        }
        try {
            this.moveFile = d43.m4567(d43.f4112).m7948(true);
        } catch (Throwable unused) {
        }
        return this;
    }

    public DownloadInfo setTotalPartsCount(int i2) {
        this.totalPartsCount = i2;
        return this;
    }

    public DownloadInfo setTotalPartsFinished(int i2) {
        this.totalPartsFinished.set(i2);
        return this;
    }

    public DownloadInfo setType(int i2) {
        if (isTorrent() && d43.f4106.get()) {
            i2 = 8;
        }
        this.type = i2;
        return this;
    }

    public DownloadInfo setUpLimit(int i2) {
        this.upLimit = i2;
        return this;
    }

    public DownloadInfo setUri(String str) {
        if (!d43.m4749(str)) {
            str = str.trim();
        }
        this.uri = str;
        setCredentials(this.user, this.pass);
        return this;
    }

    public DownloadInfo setUseDBResume(boolean z) {
        this.useDBResume = z;
        return this;
    }

    public DownloadInfo setUseReferer(int i2) {
        this.useReferer = i2;
        return this;
    }

    public void setUseUuidForPartsName(boolean z) {
        this.useUuidForPartsName = z;
    }

    public DownloadInfo setUserAgent(String str) {
        if (str == null) {
            str = "";
        }
        this.userAgent = str;
        return this;
    }

    public void setVersion(int i2) {
        this.version = i2;
    }

    public DownloadInfo setWifiOnly(boolean z) {
        this.wifiOnly = z;
        return this;
    }

    public DownloadInfo setWifiOnlyScheduler(boolean z) {
        this.wifiOnlyScheduler = z;
        return this;
    }

    public DownloadInfo setfFmpegConcatRequired(boolean z) {
        this.fFmpegConcatRequired = z;
        return this;
    }

    public DownloadInfo setfFmpegConcatRequiredForAudio(boolean z) {
        this.fFmpegConcatRequiredForAudio = z;
        return this;
    }

    public DownloadInfo setfFmpegConcatRequiredForVideo(boolean z) {
        this.fFmpegConcatRequiredForVideo = z;
        return this;
    }

    public boolean shouldLimitSpeed() {
        int downLimitScheduler = getDownLimitScheduler();
        return downLimitScheduler >= 8 && downLimitScheduler < 10240;
    }

    public boolean shouldRetry(int i2, int i3) {
        boolean z;
        int retryCount = this.fromScheduler ? d43.m4625(d43.f4112, false).getRetryCount() : -1;
        if (retryCount >= 0) {
            i3 = retryCount;
            z = retryCount > 0;
        } else {
            z = this.retry;
        }
        if (!z || !d43.m4305(i2) || d43.m4613(i2) || isPausingOrCancelingOrPausedOrCanceled()) {
            return false;
        }
        return i3 <= 0 || this.retries < i3;
    }

    public boolean shouldShowMenuOption() {
        if (isBlob()) {
            return true;
        }
        if (isTorrent()) {
            if (this.state == 105) {
                return true;
            }
        } else if (isError() || this.state == 105 || this.state == 159) {
            return true;
        }
        return false;
    }

    public DownloadInfo torrentPause() {
        this.speed = 0L;
        this.retries = 0;
        this.error = 0;
        this.downloadInCurrentSession = 0L;
        this.lastActiveTime = 0L;
        this.m3u8Eta = 0L;
        this.state = 106;
        this.lastCompleted.set(0L);
        this.retriedInSession = false;
        if (isTorrent() && d43.f4106.get()) {
            this.mTorrent.setDownSpeed(0L);
            this.mTorrent.setUpSpeed(0L);
            this.mTorrent.setEta(0L);
            this.mTorrent.setConnectedSeeders(0L);
            this.mTorrent.setConnectedLeechers(0L);
            this.mTorrent.setPeers(null);
            this.mTorrent.resetTrackerState();
        }
        return this;
    }

    public void updateStatusOnPause() {
        this.state = 106;
        this.originalState = 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.id);
        parcel.writeString(this.key);
        parcel.writeString(this.userAgent);
        parcel.writeString(this.name);
        parcel.writeString(this.nameOrig);
        parcel.writeString(this.nameTitle);
        parcel.writeString(this.uri);
        parcel.writeString(this.referer);
        parcel.writeString(this.refererOriginal);
        parcel.writeString(this.contentType);
        parcel.writeString(this.dir);
        parcel.writeByte(this.dirIsFolder ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.length);
        parcel.writeLong(this.finished.get());
        parcel.writeByte(this.acceptRanges ? (byte) 1 : (byte) 0);
        TreeMap<Integer, Float> treeMap = this.percents;
        if (treeMap == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(treeMap.size());
            for (Map.Entry<Integer, Float> entry : this.percents.entrySet()) {
                parcel.writeValue(entry.getKey());
                parcel.writeValue(entry.getValue());
            }
        }
        parcel.writeInt(this.threadnum);
        parcel.writeInt(this.threadCount);
        parcel.writeString(this.user);
        parcel.writeString(this.pass);
        parcel.writeInt(this.state);
        parcel.writeInt(this.error);
        parcel.writeInt(this.type);
        parcel.writeLong(this.speed);
        parcel.writeLong(this.left.get());
        parcel.writeInt(this.retries);
        parcel.writeInt(this.maxRetries);
        Resume resume = this.resume;
        parcel.writeInt(resume != null ? resume.ordinal() : -1);
        parcel.writeString(this.downloadPerSize);
        parcel.writeLong(this.addedOn);
        parcel.writeLong(this.completedOn);
        parcel.writeByte(this.scheduled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.downLimit);
        parcel.writeInt(this.upLimit);
        parcel.writeByte(this.wifiOnly ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.proxy ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.retry ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.connectOk ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.connecting ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.downloadInCurrentSession);
        parcel.writeString(this.extraMessage);
        parcel.writeLong(this.lastCompleted.get());
        parcel.writeByte(this.wifiOnlyScheduler ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.fromScheduler ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.forceDownload ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.created);
        parcel.writeByte(this.hidden ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.m3u8Threadnum);
        parcel.writeInt(this.orderNum);
        parcel.writeByte(this.isStream ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDeleting ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.useReferer);
        parcel.writeByte(this.useDBResume ? (byte) 1 : (byte) 0);
        parcel.writeString(this.cookies);
        parcel.writeByte(this.fileMissing ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.retriedInSession ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.m3u8EncryptedStream ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.m3u8 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.forceStopped ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.tempTrackers);
        parcel.writeParcelable(this.mTorrent, i2);
        parcel.writeInt(this.threadCountUser);
        parcel.writeByte(this.oldPartsType ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.splitFileType ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.oldM3u8Type ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasNoAudio ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.advanceDownloadMethod ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.linkType);
        parcel.writeInt(this.specialType);
        parcel.writeInt(this.totalPartsCount);
        parcel.writeInt(this.totalPartsFinished.get());
        parcel.writeFloat(this.percent);
        parcel.writeByte(this.useUuidForPartsName ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.conversionNeeded ? (byte) 1 : (byte) 0);
        parcel.writeDouble(this.runtime);
        parcel.writeInt(this.originalState);
        parcel.writeInt(this.m3u8PartsStatus.get());
        parcel.writeString(this.contentEncoding);
        parcel.writeByte(this.moveFile ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.activeTime);
        parcel.writeLong(this.lastActiveTime);
        parcel.writeLong(this.m3u8Eta);
        parcel.writeString(this.audioUri);
        parcel.writeInt(this.version);
        parcel.writeByte(this.fFmpegConcatRequired ? (byte) 1 : (byte) 0);
        parcel.writeString(this.rawUri);
        parcel.writeString(this.identifier);
        parcel.writeByte(this.fFmpegConcatRequiredForAudio ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.fFmpegConcatRequiredForVideo ? (byte) 1 : (byte) 0);
        parcel.writeString(this.additionalHeaders);
        parcel.writeByte(this.m3u8DecryptionKeyRequired ? (byte) 1 : (byte) 0);
        parcel.writeString(this.initialUrl);
        parcel.writeByte(this.secureUri ? (byte) 1 : (byte) 0);
        parcel.writeString(this.additionalFields);
        parcel.writeInt(this.expandDetails);
        parcel.writeInt(this.downLimitScheduler);
        parcel.writeByte(this.moved ? (byte) 1 : (byte) 0);
        parcel.writeString(this.scriptId);
        parcel.writeString(this.scriptDownloadId);
        parcel.writeByte(this.systemDownload ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.systemDownloadId);
        parcel.writeInt(this.flags);
        parcel.writeLong(this.avVideoLength);
        parcel.writeLong(this.avAudioLength);
        parcel.writeByte(this.avVideoAcceptRanges ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.avAudioAcceptRanges ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.avVideoFinished.get());
        parcel.writeLong(this.avAudioFinished.get());
    }
}
