package acr.browser.lightning.utils;

import android.text.TextUtils;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import i.d43;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RemoteFile {
    private String additionalHeaders;
    private boolean ajax;
    private long approxAudioSize;
    private long approxVideoSize;
    private String audioUri;
    private String contentType;
    private boolean conversionNeeded;
    private boolean conversionNeededForce;
    private boolean conversionNeededOriginal;
    private String cookies;
    private boolean downloaded;
    private boolean encryptedStream;
    private String extension;
    private String fileName;
    private String fileNameRaw;
    private String fileNameTitle;
    private int fileType;
    private String firstChunkUrl;
    private Boolean hasNoAudio;
    private boolean hasSplitAudioVideo;
    private int id;
    private String identifier;
    private String initialUrl;
    private long initiatedTime;
    private boolean isStream;
    private String language;
    private boolean lazyEncryptionResolution;
    private long length;
    private int linkType;
    private boolean m3u8DecryptionKeyRequired;
    private boolean m3u8DecryptionKeySetManually;
    private boolean match;
    private int order;
    private String pageTitle;
    private String referer1;
    private String referer2;
    private int requestId;
    private String resolution;
    private boolean resume;
    private double runtime;
    private boolean selected;
    private int specialType;
    private List<ThreadInfo> threadInfos;
    private Type type;
    private String url;
    private String userAgent;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Type {
        NONE,
        AUDIO,
        VIDEO,
        IMAGE,
        SUBTITLE
    }

    public RemoteFile() {
        this.selected = false;
        this.order = -1;
        this.hasNoAudio = null;
        this.hasSplitAudioVideo = false;
        this.linkType = 0;
        this.specialType = 0;
        this.lazyEncryptionResolution = false;
        this.conversionNeeded = false;
        this.conversionNeededOriginal = false;
        this.runtime = 0.0d;
        this.approxAudioSize = 0L;
        this.approxVideoSize = 0L;
        this.conversionNeededForce = false;
        this.encryptedStream = false;
        this.m3u8DecryptionKeyRequired = false;
        this.m3u8DecryptionKeySetManually = false;
    }

    public RemoteFile(String str, String str2, String str3, String str4, String str5, String str6, long j, boolean z, String str7, String str8, List<ThreadInfo> list, boolean z2, String str9, boolean z3, boolean z4, int i2, int i3, int i4, boolean z5, String str10, boolean z6, boolean z7, double d, long j2, long j3, boolean z8, boolean z9, String str11, String str12, String str13, String str14, boolean z10, String str15, String str16) {
        this.selected = false;
        this.order = -1;
        this.hasNoAudio = null;
        this.hasSplitAudioVideo = false;
        this.linkType = 0;
        this.specialType = 0;
        this.lazyEncryptionResolution = false;
        this.conversionNeeded = false;
        this.conversionNeededOriginal = false;
        this.runtime = 0.0d;
        this.approxAudioSize = 0L;
        this.approxVideoSize = 0L;
        this.conversionNeededForce = false;
        this.encryptedStream = false;
        this.m3u8DecryptionKeyRequired = false;
        this.m3u8DecryptionKeySetManually = false;
        this.id = d43.f4099.incrementAndGet();
        this.url = str;
        this.audioUri = str2;
        this.userAgent = str3;
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str11)) {
            sb.append(str11);
            sb.append("-");
        }
        if (!TextUtils.isEmpty(str12)) {
            sb.append(str12);
            sb.append("-");
        }
        sb.append(str4);
        this.fileNameRaw = str4;
        this.fileName = d43.m4354(sb.toString());
        this.fileNameTitle = d43.m4354(str5);
        this.contentType = str6;
        this.length = j;
        this.type = d43.m4284(str4, str6) ? Type.SUBTITLE : str6.contains("audio/") ? Type.AUDIO : str6.contains("video/") ? Type.VIDEO : str6.contains("image/") ? Type.IMAGE : Type.NONE;
        this.resume = z;
        this.match = false;
        this.referer1 = str7;
        this.referer2 = str8;
        this.downloaded = false;
        this.threadInfos = list;
        this.isStream = z2;
        this.cookies = str9;
        this.hasSplitAudioVideo = z3;
        this.hasNoAudio = Boolean.valueOf(z4);
        this.order = i2;
        this.linkType = i3;
        this.specialType = i4;
        this.lazyEncryptionResolution = z5;
        this.firstChunkUrl = str10;
        this.conversionNeeded = z6;
        this.conversionNeededOriginal = z7;
        this.runtime = d;
        this.approxAudioSize = j2;
        this.approxVideoSize = j3;
        this.conversionNeededForce = z8;
        this.encryptedStream = z9;
        this.resolution = str11;
        this.language = str12;
        this.identifier = str13;
        this.additionalHeaders = str14;
        this.m3u8DecryptionKeyRequired = z10;
        this.initialUrl = str15;
        this.pageTitle = str16;
    }

    public boolean filterNameOrLanguageOrResolution(String str) {
        Pattern compile;
        if (!TextUtils.isEmpty(str)) {
            try {
                compile = Pattern.compile(str, 2);
            } catch (PatternSyntaxException unused) {
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                if ((TextUtils.isEmpty(this.fileName) || !this.fileName.toLowerCase(locale).contains(lowerCase)) && ((TextUtils.isEmpty(this.fileNameRaw) || !this.fileNameRaw.toLowerCase(locale).contains(lowerCase)) && ((TextUtils.isEmpty(this.language) || !this.language.toLowerCase(locale).contains(lowerCase)) && (TextUtils.isEmpty(this.resolution) || !this.resolution.toLowerCase(locale).contains(lowerCase))))) {
                }
            }
            if ((TextUtils.isEmpty(this.fileName) || !compile.matcher(this.fileName).find()) && ((TextUtils.isEmpty(this.fileNameRaw) || !compile.matcher(this.fileNameRaw).find()) && (TextUtils.isEmpty(this.language) || !compile.matcher(this.language).find()))) {
                if (!TextUtils.isEmpty(this.resolution)) {
                    if (compile.matcher(this.resolution).find()) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    public boolean filterNameOrUrlOrLanguageOrResolution(String str) {
        Pattern compile;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            compile = Pattern.compile(str, 2);
        } catch (PatternSyntaxException unused) {
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            if (!TextUtils.isEmpty(this.fileName) && this.fileName.toLowerCase(locale).contains(lowerCase)) {
                return true;
            }
            if (!TextUtils.isEmpty(this.fileNameRaw) && this.fileNameRaw.toLowerCase(locale).contains(lowerCase)) {
                return true;
            }
            if (!TextUtils.isEmpty(this.url) && this.url.toLowerCase(locale).contains(lowerCase)) {
                return true;
            }
            if (!TextUtils.isEmpty(this.audioUri) && this.audioUri.toLowerCase(locale).contains(lowerCase)) {
                return true;
            }
            if (!TextUtils.isEmpty(this.language) && this.language.toLowerCase(locale).contains(lowerCase)) {
                return true;
            }
            if (!TextUtils.isEmpty(this.resolution) && this.resolution.toLowerCase(locale).contains(lowerCase)) {
                return true;
            }
        }
        if (!TextUtils.isEmpty(this.fileName) && compile.matcher(this.fileName).find()) {
            return true;
        }
        if (!TextUtils.isEmpty(this.fileNameRaw) && compile.matcher(this.fileNameRaw).find()) {
            return true;
        }
        if (!TextUtils.isEmpty(this.url) && compile.matcher(this.url).find()) {
            return true;
        }
        if (!TextUtils.isEmpty(this.audioUri) && compile.matcher(this.audioUri).find()) {
            return true;
        }
        if (!TextUtils.isEmpty(this.language) && compile.matcher(this.language).find()) {
            return true;
        }
        if (!TextUtils.isEmpty(this.resolution)) {
            if (compile.matcher(this.resolution).find()) {
                return true;
            }
        }
        return false;
    }

    public String getAdditionalHeaders() {
        return this.additionalHeaders;
    }

    public Map<String, String> getAdditionalHeadersMap() {
        return d43.m4458(this.additionalHeaders);
    }

    public long getApproxAudioSize() {
        return this.approxAudioSize;
    }

    public long getApproxLengthFromThreadInfo() {
        double size;
        Type type;
        if (this.hasSplitAudioVideo) {
            return this.approxVideoSize + this.approxAudioSize;
        }
        List<ThreadInfo> list = this.threadInfos;
        if (list != null && list.size() > 0) {
            ThreadInfo threadInfo = this.threadInfos.get(0);
            if (threadInfo.f1800 <= 0 && this.threadInfos.size() > 1) {
                threadInfo = this.threadInfos.get(1);
            }
            long j = threadInfo.f1800;
            double d = threadInfo.f1801;
            if (d > 0.0d) {
                double d2 = this.runtime;
                if (d2 > 0.0d && j > 0) {
                    size = ((j * d2) * 1.1d) / d;
                    return (long) size;
                }
            }
            if (j > 10240 || ((type = this.type) != null && type == Type.SUBTITLE)) {
                size = this.threadInfos.size() * j * 1.1d;
                return (long) size;
            }
        }
        return 0L;
    }

    public long getApproxVideoSize() {
        return this.approxVideoSize;
    }

    public String getAudioUri(boolean z) {
        if (z && this.hasSplitAudioVideo && !TextUtils.isEmpty(this.audioUri)) {
            int i2 = -1;
            int length = this.audioUri.length() - 1;
            int i3 = -1;
            while (true) {
                if (length < 0) {
                    i2 = i3;
                    break;
                }
                char charAt = this.audioUri.charAt(length);
                if (Character.isDigit(charAt)) {
                    i3 = length;
                    length--;
                } else if (charAt == '&' || charAt == '?') {
                    i2 = length;
                }
            }
            if (i2 > 0) {
                return this.audioUri.substring(0, i2);
            }
        }
        return this.audioUri;
    }

    public String getContentType() {
        return this.contentType;
    }

    public String getCookies() {
        return this.cookies;
    }

    public String getExtension() {
        return this.extension;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getFileNameRaw() {
        return this.fileNameRaw;
    }

    public String getFileNameTitle() {
        return this.fileNameTitle;
    }

    public int getFileType() {
        Type type = this.type;
        if (type == Type.AUDIO) {
            return 3;
        }
        if (type == Type.VIDEO) {
            return 4;
        }
        if (type == Type.IMAGE) {
            return 5;
        }
        if (type == Type.SUBTITLE) {
            return 9;
        }
        return this.fileType;
    }

    public String getFirstChunkUrl() {
        return this.firstChunkUrl;
    }

    public int getIDMFileCategory() {
        Type type = this.type;
        if (type == Type.AUDIO) {
            return 3;
        }
        if (type == Type.VIDEO) {
            return 4;
        }
        if (type == Type.IMAGE) {
            return 5;
        }
        return type == Type.SUBTITLE ? 9 : 7;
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

    public long getInitiatedTime() {
        return this.initiatedTime;
    }

    public String getLanguage() {
        return this.language;
    }

    public long getLength() {
        return this.length;
    }

    public long getLengthOrApproxLength() {
        if (this.hasSplitAudioVideo) {
            long j = this.approxVideoSize + this.approxAudioSize;
            if (j > this.length) {
                return j;
            }
        }
        long j2 = this.length;
        return j2 <= 0 ? getApproxLengthFromThreadInfo() : j2;
    }

    public int getLinkType() {
        return this.linkType;
    }

    public int getOrder() {
        return this.order;
    }

    public String getPageTitle() {
        return this.pageTitle;
    }

    public int getPartCount() {
        List<ThreadInfo> list = this.threadInfos;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public String getReferer1() {
        return this.referer1;
    }

    public String getReferer2() {
        return this.referer2;
    }

    public int getRequestId() {
        return this.requestId;
    }

    public String getResolution() {
        return this.resolution;
    }

    public double getRuntime() {
        return this.runtime;
    }

    public int getSpecialType() {
        return this.specialType;
    }

    public List<ThreadInfo> getThreadInfos() {
        return this.threadInfos;
    }

    public Type getType() {
        return this.type;
    }

    public int getTypeForSorting() {
        int i2 = this.fileType;
        int i3 = 4;
        if (i2 == 4) {
            return 1;
        }
        int i4 = 3;
        if (i2 == 3) {
            return 2;
        }
        if (i2 != 5) {
            i4 = 9;
            if (i2 != 9) {
                if (i2 == 2) {
                    return 5;
                }
                i3 = 6;
                if (i2 != 1) {
                    if (i2 == 6) {
                        return 7;
                    }
                    if (i2 == 8) {
                        return 8;
                    }
                }
            }
            return i3;
        }
        return i4;
    }

    public String getUrl(boolean z) {
        if (z && this.hasSplitAudioVideo && !TextUtils.isEmpty(this.url)) {
            int i2 = -1;
            int length = this.url.length() - 1;
            int i3 = -1;
            while (true) {
                if (length < 0) {
                    i2 = i3;
                    break;
                }
                char charAt = this.url.charAt(length);
                if (Character.isDigit(charAt)) {
                    i3 = length;
                    length--;
                } else if (charAt == '&' || charAt == '?') {
                    i2 = length;
                }
            }
            if (i2 > 0) {
                return this.url.substring(0, i2);
            }
        }
        return this.url;
    }

    public String getUrlForPreviewAndStreaming() {
        if (!TextUtils.isEmpty(this.firstChunkUrl)) {
            return this.firstChunkUrl;
        }
        List<ThreadInfo> list = this.threadInfos;
        return (list == null || list.size() <= 0 || this.type != Type.SUBTITLE) ? getUrl(true) : this.threadInfos.get(0).m2646();
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public boolean isAjax() {
        return this.ajax;
    }

    public boolean isAudio() {
        return this.type == Type.AUDIO || this.fileType == 3;
    }

    public boolean isConversionNeeded() {
        return this.conversionNeededForce || this.conversionNeeded;
    }

    public boolean isConversionNeededForce() {
        return this.conversionNeededForce;
    }

    public boolean isConversionNeededOriginal() {
        return this.conversionNeededForce || this.conversionNeededOriginal;
    }

    public boolean isDownloaded() {
        return this.downloaded;
    }

    public boolean isEncryptedStream() {
        return this.encryptedStream || this.lazyEncryptionResolution;
    }

    public boolean isHasNoAudio() {
        return Boolean.TRUE.equals(this.hasNoAudio);
    }

    public boolean isHasNoAudioUnInitialized() {
        return this.hasNoAudio == null;
    }

    public boolean isHasSplitAudioVideo() {
        return this.hasSplitAudioVideo;
    }

    public boolean isLazyEncryptionResolution() {
        return this.lazyEncryptionResolution;
    }

    public boolean isM3u8() {
        if (this.isStream || this.lazyEncryptionResolution || this.linkType == 1) {
            return true;
        }
        List<ThreadInfo> list = this.threadInfos;
        return list != null && list.size() > 0;
    }

    public boolean isM3u8DecryptionKeyRequired() {
        return this.m3u8DecryptionKeyRequired;
    }

    public boolean isMatch() {
        return this.match;
    }

    public boolean isMpd() {
        return this.linkType == 2;
    }

    public boolean isResume() {
        return this.resume;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public boolean isStream() {
        return this.isStream;
    }

    public boolean isVideo() {
        return this.type == Type.VIDEO || this.fileType == 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c1, code lost:
    
        if (r9 == r8.f1788) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f6, code lost:
    
        if (r8 <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0114, code lost:
    
        if (i.d43.m4431(r7.contentType, i.d43.m4473(r7.fileType, r13)) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00fe, code lost:
    
        if (i.d43.m4441(r7.fileName, r13) != false) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean matchIt(String str, String str2, String str3, String str4, String str5, String str6, long j, boolean z, List<ThreadInfo> list, String str7) {
        List<ThreadInfo> list2;
        this.match = false;
        if (isM3u8()) {
            if (isMpd()) {
                this.match = d43.m4321(str7, this.identifier);
            } else if (this.linkType != 1 && !d43.m4749(str) && ((d43.m4430(str, str2) || d43.m4430(str, str3) || d43.m4430(str, str4)) && (list2 = this.threadInfos) != null && list2.size() > 0 && list != null && list.size() > 0 && this.threadInfos.size() == list.size())) {
                if (z && !this.lazyEncryptionResolution) {
                    for (int i2 = 0; i2 < this.threadInfos.size(); i2++) {
                        if (!d43.m4681(list.get(i2).m2653(), this.threadInfos.get(i2).m2653())) {
                            break;
                        }
                    }
                }
                ThreadInfo threadInfo = list.get(0);
                ThreadInfo threadInfo2 = this.threadInfos.get(0);
                if (threadInfo2.f1800 <= 0 && this.threadInfos.size() > 1) {
                    threadInfo2 = this.threadInfos.get(1);
                    threadInfo = list.get(1);
                }
                long j2 = threadInfo2.f1800;
                if (j2 > 0) {
                }
            }
        } else if (!d43.m4749(str) && !d43.m4749(this.contentType) && !d43.m4749(str6) && (d43.m4430(str, str2) || d43.m4430(str, str3) || d43.m4430(str, str4))) {
            if (j > 0) {
                long j3 = this.length;
                if (j3 != j) {
                }
                if (!d43.m4431(this.contentType, str5)) {
                }
                this.match = true;
            }
        }
        return this.match;
    }

    public RemoteFile resetM3u8DecryptionKeyIfManuallySet() {
        if (this.m3u8DecryptionKeySetManually) {
            this.m3u8DecryptionKeySetManually = false;
            this.m3u8DecryptionKeyRequired = true;
            List<ThreadInfo> list = this.threadInfos;
            if (list != null) {
                Iterator<ThreadInfo> it = list.iterator();
                while (it.hasNext()) {
                    it.next().f1797 = "";
                }
            }
        }
        return this;
    }

    public void setAdditionalHeaders(String str) {
        this.additionalHeaders = str;
    }

    public RemoteFile setAjax(boolean z) {
        this.ajax = z;
        return this;
    }

    public void setApproxAudioSize(long j) {
        this.approxAudioSize = j;
    }

    public void setApproxVideoSize(long j) {
        this.approxVideoSize = j;
    }

    public void setAudioUri(String str) {
        this.audioUri = str;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public void setConversionNeeded(boolean z) {
        this.conversionNeeded = z;
    }

    public void setConversionNeededForce(boolean z) {
        this.conversionNeededForce = z;
    }

    public void setConversionNeededOriginal(boolean z) {
        this.conversionNeededOriginal = z;
    }

    public void setCookies(String str) {
        this.cookies = str;
    }

    public RemoteFile setDownloaded(boolean z) {
        this.downloaded = z;
        return this;
    }

    public void setEncryptedStream(boolean z) {
        this.encryptedStream = z;
    }

    public RemoteFile setExtension(String str) {
        this.extension = str;
        return this;
    }

    public void setFileNameOnExtensionChange(String str, String str2) {
        this.fileName = str;
        this.fileNameRaw = str2;
    }

    public void setFileNameTitle(String str) {
        this.fileNameTitle = str;
    }

    public RemoteFile setFileType(int i2) {
        Type type;
        this.fileType = i2;
        if (this.type == Type.NONE) {
            if (i2 == 3) {
                type = Type.AUDIO;
            } else if (i2 == 4) {
                type = Type.VIDEO;
            } else if (i2 == 5) {
                type = Type.IMAGE;
            } else if (i2 == 9) {
                type = Type.SUBTITLE;
            }
            this.type = type;
        }
        return this;
    }

    public void setFirstChunkUrl(String str) {
        this.firstChunkUrl = str;
    }

    public void setHasNoAudio(boolean z) {
        this.hasNoAudio = Boolean.valueOf(z);
    }

    public void setHasSplitAudioVideo(boolean z) {
        this.hasSplitAudioVideo = z;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setIdentifier(String str) {
        this.identifier = str;
    }

    public void setInitialUrl(String str) {
        this.initialUrl = str;
    }

    public RemoteFile setInitiatedTime(long j) {
        this.initiatedTime = j;
        return this;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setLazyEncryptionResolution(boolean z) {
        this.lazyEncryptionResolution = z;
    }

    public void setLength(long j) {
        this.length = j;
    }

    public void setM3u8DecryptionKey(String str) {
        List<ThreadInfo> list = this.threadInfos;
        if (list != null) {
            this.m3u8DecryptionKeySetManually = true;
            this.m3u8DecryptionKeyRequired = false;
            Iterator<ThreadInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().f1797 = str;
            }
        }
    }

    public void setM3u8DecryptionKeyRequired(boolean z) {
        this.m3u8DecryptionKeyRequired = z;
    }

    public void setMatch(boolean z) {
        this.match = z;
    }

    public void setReferer1(String str) {
        this.referer1 = str;
    }

    public void setReferer2(String str) {
        this.referer2 = str;
    }

    public void setRequestId(int i2) {
        this.requestId = i2;
    }

    public void setResolution(String str) {
        this.resolution = str;
    }

    public void setResume(boolean z) {
        this.resume = z;
    }

    public void setRuntime(double d) {
        this.runtime = d;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setSpecialType(int i2) {
        this.specialType = i2;
    }

    public void setStream(boolean z) {
        this.isStream = z;
    }

    public void setThreadInfos(List<ThreadInfo> list) {
        this.threadInfos = list;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUserAgent(String str) {
        this.userAgent = str;
    }
}
