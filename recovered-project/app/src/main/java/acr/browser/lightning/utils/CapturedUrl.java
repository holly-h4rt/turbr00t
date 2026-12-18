package acr.browser.lightning.utils;

import acr.browser.lightning.utils.RemoteFile;
import android.net.Uri;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import i.d43;
import i.i6;
import i.pu;
import i.qk0;
import i.vb1;
import i.xm;
import i.xn;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CapturedUrl {
    private final ConcurrentSkipListMap<Long, Set<String>> ajaxDownloadLinksByInitiatedTime;
    private volatile long captureGeneration;
    private final ConcurrentHashMap<String, RemoteFile> downloadLinks;
    private final ConcurrentSkipListMap<Long, Set<String>> downloadLinksByInitiatedTime;
    private final boolean grabber;
    private boolean hasM3u8Links;
    private boolean mHasSplitAudioVideo;
    private final ConcurrentHashMap<String, String> mPotentialM3u8Keys;
    private final ConcurrentHashMap<Integer, pu> mQueue;
    private final ConcurrentHashMap<String, String> objectUrlMatches;
    private final ConcurrentHashMap<String, Long> objectUrls;
    private String pageUrl;
    private final ConcurrentHashMap<String, PendingM3u8> pendingM3u8;
    private final Set<String> processedLinksForGrabber;
    private final ConcurrentHashMap<String, Long> resourceInitiatedTimes;
    private final ConcurrentHashMap<String, Map<String, Map<String, LinkedHashSet<String>>>> resourceLinks;
    private final Set<String> skippedUrls;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PendingM3u8 {
        public final AtomicReference<xm> call;
        public final AtomicBoolean cancelled;
        private final long generation;
        private String lastUrl;
        private String nextUrl;
        private final CapturedUrl owner;
        private final Map<String, String> partUrls;
        public final vb1 playlist;
        private boolean running;
        private final PendingM3u8Worker worker;

        private PendingM3u8(CapturedUrl capturedUrl, vb1 vb1Var, PendingM3u8Worker pendingM3u8Worker) {
            this.cancelled = new AtomicBoolean();
            this.call = new AtomicReference<>();
            this.partUrls = new HashMap();
            this.owner = capturedUrl;
            this.generation = capturedUrl.captureGeneration;
            this.playlist = vb1Var;
            Iterator it = vb1Var.f15139.iterator();
            while (it.hasNext()) {
                ThreadInfo threadInfo = (ThreadInfo) it.next();
                this.partUrls.put(qk0.m8570(threadInfo.m2646()), threadInfo.m2646());
            }
            this.worker = pendingM3u8Worker;
        }

        public /* synthetic */ PendingM3u8(CapturedUrl capturedUrl, vb1 vb1Var, PendingM3u8Worker pendingM3u8Worker, int i2) {
            this(capturedUrl, vb1Var, pendingM3u8Worker);
        }

        public void offer(String str) {
            synchronized (this) {
                if (isActive() && !str.equals(this.lastUrl) && !str.equals(this.nextUrl)) {
                    this.nextUrl = str;
                    if (!this.running) {
                        this.running = true;
                        this.worker.schedule(this);
                    }
                }
            }
        }

        public void cancel() {
            this.cancelled.set(true);
            d43.m4364(this.call);
        }

        public boolean isActive() {
            return !this.cancelled.get() && this.generation == this.owner.captureGeneration;
        }

        public synchronized String takeNextUrl() {
            String str;
            str = isActive() ? this.nextUrl : null;
            this.nextUrl = null;
            if (str == null) {
                this.running = false;
            } else {
                this.lastUrl = str;
            }
            return str;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface PendingM3u8Worker {
        void schedule(PendingM3u8 pendingM3u8);
    }

    public CapturedUrl(Map<String, Map<String, Map<String, LinkedHashSet<String>>>> map, Map<String, RemoteFile> map2, Set<String> set, boolean z, String str, boolean z2, boolean z3, Map<String, Long> map3, Map<String, Long> map4, Map<String, String> map5) {
        this.processedLinksForGrabber = new ConcurrentSkipListSet();
        ConcurrentHashMap<String, Map<String, Map<String, LinkedHashSet<String>>>> concurrentHashMap = new ConcurrentHashMap<>();
        this.resourceLinks = concurrentHashMap;
        ConcurrentHashMap<String, RemoteFile> concurrentHashMap2 = new ConcurrentHashMap<>();
        this.downloadLinks = concurrentHashMap2;
        ConcurrentHashMap<String, Long> concurrentHashMap3 = new ConcurrentHashMap<>();
        this.resourceInitiatedTimes = concurrentHashMap3;
        ConcurrentHashMap<String, Long> concurrentHashMap4 = new ConcurrentHashMap<>();
        this.objectUrls = concurrentHashMap4;
        ConcurrentHashMap<String, String> concurrentHashMap5 = new ConcurrentHashMap<>();
        this.objectUrlMatches = concurrentHashMap5;
        this.downloadLinksByInitiatedTime = new ConcurrentSkipListMap<>();
        this.ajaxDownloadLinksByInitiatedTime = new ConcurrentSkipListMap<>();
        ConcurrentSkipListSet concurrentSkipListSet = new ConcurrentSkipListSet();
        this.skippedUrls = concurrentSkipListSet;
        this.mHasSplitAudioVideo = false;
        this.hasM3u8Links = false;
        this.mQueue = new ConcurrentHashMap<>();
        this.mPotentialM3u8Keys = new ConcurrentHashMap<>();
        this.pendingM3u8 = new ConcurrentHashMap<>();
        this.grabber = z;
        this.pageUrl = str;
        concurrentHashMap.putAll(map);
        concurrentHashMap2.putAll(map2);
        concurrentSkipListSet.addAll(set);
        this.mHasSplitAudioVideo = z2;
        this.hasM3u8Links = z3;
        if (map3 != null) {
            concurrentHashMap3.putAll(map3);
        }
        if (map4 != null) {
            concurrentHashMap4.putAll(map4);
        }
        if (map5 != null) {
            concurrentHashMap5.putAll(map5);
        }
        for (Map.Entry<String, RemoteFile> entry : concurrentHashMap2.entrySet()) {
            indexDownloadLink(entry.getKey(), entry.getValue());
        }
    }

    public CapturedUrl(boolean z, String str) {
        this.processedLinksForGrabber = new ConcurrentSkipListSet();
        this.resourceLinks = new ConcurrentHashMap<>();
        this.downloadLinks = new ConcurrentHashMap<>();
        this.resourceInitiatedTimes = new ConcurrentHashMap<>();
        this.objectUrls = new ConcurrentHashMap<>();
        this.objectUrlMatches = new ConcurrentHashMap<>();
        this.downloadLinksByInitiatedTime = new ConcurrentSkipListMap<>();
        this.ajaxDownloadLinksByInitiatedTime = new ConcurrentSkipListMap<>();
        this.skippedUrls = new ConcurrentSkipListSet();
        this.mHasSplitAudioVideo = false;
        this.hasM3u8Links = false;
        this.mQueue = new ConcurrentHashMap<>();
        this.mPotentialM3u8Keys = new ConcurrentHashMap<>();
        this.pendingM3u8 = new ConcurrentHashMap<>();
        this.grabber = z;
        this.pageUrl = str;
    }

    private void applyInitiatedTime(RemoteFile remoteFile, String str) {
        if (remoteFile != null) {
            long resourceInitiatedTime = getResourceInitiatedTime(str);
            if (resourceInitiatedTime <= 0 && !TextUtils.isEmpty(remoteFile.getInitialUrl())) {
                resourceInitiatedTime = getResourceInitiatedTime(remoteFile.getInitialUrl());
            }
            if (resourceInitiatedTime > 0) {
                remoteFile.setInitiatedTime(resourceInitiatedTime);
            }
        }
    }

    private Set<String> getInitiatedTimeIndexSet(ConcurrentSkipListMap<Long, Set<String>> concurrentSkipListMap, long j) {
        Set<String> set = concurrentSkipListMap.get(Long.valueOf(j));
        if (set != null) {
            return set;
        }
        Set<String> newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Set<String> putIfAbsent = concurrentSkipListMap.putIfAbsent(Long.valueOf(j), newSetFromMap);
        return putIfAbsent != null ? putIfAbsent : newSetFromMap;
    }

    private RemoteFile getProbableUrlForObjectUrl(long j, boolean z) {
        RemoteFile remoteFile = null;
        long j2 = Long.MAX_VALUE;
        for (Map.Entry<Long, Set<String>> entry : (z ? this.ajaxDownloadLinksByInitiatedTime : this.downloadLinksByInitiatedTime).subMap((boolean) Long.valueOf(j - 1000), true, (boolean) Long.valueOf(3000 + j), true).entrySet()) {
            long abs = Math.abs(entry.getKey().longValue() - j);
            if (remoteFile == null || abs < j2) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    RemoteFile remoteFile2 = this.downloadLinks.get(it.next());
                    if (remoteFile2 != null && remoteFile2.getInitiatedTime() == entry.getKey().longValue() && (!z || remoteFile2.isAjax())) {
                        j2 = abs;
                        remoteFile = remoteFile2;
                        break;
                    }
                }
            }
        }
        return remoteFile;
    }

    private long getResourceInitiatedTime(String str) {
        Long l = !TextUtils.isEmpty(str) ? this.resourceInitiatedTimes.get(str) : null;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    private void indexDownloadLink(String str, RemoteFile remoteFile) {
        if (TextUtils.isEmpty(str) || remoteFile == null) {
            return;
        }
        long initiatedTime = remoteFile.getInitiatedTime();
        if (initiatedTime > 0) {
            getInitiatedTimeIndexSet(this.downloadLinksByInitiatedTime, initiatedTime).add(str);
            if (remoteFile.isAjax()) {
                getInitiatedTimeIndexSet(this.ajaxDownloadLinksByInitiatedTime, initiatedTime).add(str);
            }
        }
    }

    private boolean isUrlMatches(String str, String str2) {
        boolean contains;
        boolean contains2;
        boolean equalsIgnoreCase = str.equalsIgnoreCase(str2);
        if (equalsIgnoreCase) {
            return true;
        }
        if (str2 == null || (contains = str.contains(" ")) == (contains2 = str2.contains(" "))) {
            return equalsIgnoreCase;
        }
        if (contains) {
            str = str.replace(" ", "%20");
        }
        if (contains2) {
            str2 = str2.replace(" ", "%20");
        }
        return str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean lambda$removeDownloadLink$0(String str, Map.Entry entry) {
        return str.equals(entry.getValue());
    }

    private void observePendingM3u8(String str) {
        if (this.pendingM3u8.isEmpty()) {
            return;
        }
        String m8570 = qk0.m8570(str);
        if (m8570.isEmpty()) {
            return;
        }
        for (PendingM3u8 pendingM3u8 : this.pendingM3u8.values()) {
            String str2 = (String) pendingM3u8.partUrls.get(m8570);
            if (str2 != null && !str.equals(str2)) {
                pendingM3u8.offer(str);
            }
        }
    }

    private void putDownloadLink(String str, RemoteFile remoteFile) {
        PendingM3u8 remove;
        RemoteFile put;
        synchronized (this.pendingM3u8) {
            remove = this.pendingM3u8.remove(str);
            put = this.downloadLinks.put(str, remoteFile);
        }
        if (remove != null) {
            remove.cancel();
        }
        if (put != remoteFile) {
            removeDownloadLinkIndex(str, put);
        }
        indexDownloadLink(str, remoteFile);
    }

    private void removeDownloadLinkIndex(String str, RemoteFile remoteFile) {
        if (TextUtils.isEmpty(str) || remoteFile == null) {
            return;
        }
        long initiatedTime = remoteFile.getInitiatedTime();
        if (initiatedTime > 0) {
            removeDownloadLinkIndex(this.downloadLinksByInitiatedTime, initiatedTime, str);
            removeDownloadLinkIndex(this.ajaxDownloadLinksByInitiatedTime, initiatedTime, str);
        }
    }

    private void removeDownloadLinkIndex(ConcurrentSkipListMap<Long, Set<String>> concurrentSkipListMap, long j, String str) {
        Set<String> set = concurrentSkipListMap.get(Long.valueOf(j));
        if (set != null) {
            set.remove(str);
            if (set.isEmpty()) {
                concurrentSkipListMap.remove(Long.valueOf(j), set);
            }
        }
    }

    public void addDownloadLink(RemoteFile remoteFile) {
        String url = remoteFile.getUrl(false);
        applyInitiatedTime(remoteFile, url);
        putDownloadLink(url, remoteFile);
        if (remoteFile.isM3u8()) {
            this.hasM3u8Links = true;
        }
        if (remoteFile.isHasSplitAudioVideo()) {
            this.mHasSplitAudioVideo = true;
        }
        this.resourceLinks.put(url, new HashMap(0));
    }

    public boolean addDownloadLink(String str, String str2, String str3, String str4, String str5, String str6, long j, boolean z, String str7, String str8, List<ThreadInfo> list, boolean z2, String str9, int i2, boolean z3, boolean z4, int i3, int i4, int i5, boolean z5, String str10, boolean z6, boolean z7, double d, long j2, long j3, boolean z8, boolean z9, boolean z10, boolean z11, String str11, String str12, String str13, String str14, boolean z12, String str15, String str16, boolean z13) {
        boolean z14;
        boolean z15;
        RemoteFile remoteFile;
        int i6;
        String str17;
        String str18;
        String str19;
        String str20;
        boolean z16;
        String str21;
        String str22;
        List<ThreadInfo> list2;
        boolean z17;
        String str23;
        boolean z18;
        boolean z19;
        int i7;
        int i8;
        boolean z20;
        String str24;
        boolean z21;
        boolean z22;
        double d2;
        long j4;
        long j5;
        boolean z23;
        boolean z24;
        String str25;
        String str26;
        String str27;
        String str28;
        boolean z25;
        String str29;
        String str30;
        RemoteFile remoteFile2;
        char c;
        String str31;
        boolean z26;
        String str32;
        String str33;
        RemoteFile remoteFile3;
        if (!d43.m4749(str) && !this.skippedUrls.contains(str)) {
            RemoteFile remoteFile4 = this.downloadLinks.get(str);
            if (remoteFile4 == null) {
                Iterator<RemoteFile> it = this.downloadLinks.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str32 = str4;
                        str33 = str6;
                        remoteFile3 = null;
                        break;
                    }
                    remoteFile3 = it.next();
                    if (!remoteFile3.isM3u8()) {
                        if (isUrlMatches(str, remoteFile3.getUrl(false))) {
                            str32 = str4;
                            str33 = str6;
                            break;
                        }
                        String url = remoteFile3.getUrl(false);
                        if (!d43.m4749(url) && url.contains("?")) {
                            url = url.substring(0, url.indexOf(63));
                        }
                        if (d43.m4310(str, url)) {
                            str32 = str4;
                            if (d43.m4431(remoteFile3.getFileName(), str32)) {
                                str33 = str6;
                                if (d43.m4431(remoteFile3.getContentType(), str33) && remoteFile3.getLength() == j) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                if (remoteFile3 == null) {
                    try {
                        try {
                            RemoteFile ajax = new RemoteFile(str, str2, str3, str32, str5, str33, j, z, str7, str8, list, z2, str9, z3, z4, i3, z11 ? 2 : i4, i5, z5, str10, z6, z7, d, j2, j3, z9, z10, str11, str12, str13, str14, z12, str15, str16).setFileType(i2).setAjax(z13);
                            applyInitiatedTime(ajax, str);
                            if (ajax.isM3u8()) {
                                z26 = true;
                            } else {
                                String contentType = ajax.getContentType();
                                z26 = true;
                                try {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[0] = "video/webm";
                                    if (d43.m4273(contentType, charSequenceArr) && ajax.isHasNoAudioUnInitialized()) {
                                        ajax.setHasNoAudio(true);
                                    }
                                } catch (Exception unused) {
                                    z14 = false;
                                }
                            }
                            if (this.mHasSplitAudioVideo) {
                                if (!ajax.isStream() && ajax.isM3u8() && ajax.getType() == RemoteFile.Type.VIDEO && ajax.isHasNoAudioUnInitialized()) {
                                    ajax.setHasNoAudio(z26);
                                }
                            } else if (z2 && z3) {
                                this.mHasSplitAudioVideo = z26;
                                for (RemoteFile remoteFile5 : this.downloadLinks.values()) {
                                    if (!remoteFile5.isStream() && remoteFile5.isM3u8() && remoteFile5.getType() == RemoteFile.Type.VIDEO && !remoteFile5.isHasNoAudio() && !remoteFile5.isHasSplitAudioVideo() && remoteFile5.isHasNoAudioUnInitialized()) {
                                        remoteFile5.setHasNoAudio(z26);
                                    }
                                }
                            }
                            if (ajax.isM3u8()) {
                                this.hasM3u8Links = z26;
                            }
                            putDownloadLink(str, ajax);
                        } catch (Exception unused2) {
                            z15 = false;
                        }
                    } catch (Exception unused3) {
                        z14 = false;
                    }
                } else {
                    z15 = false;
                    if (z13) {
                        remoteFile3.setAjax(true);
                        indexDownloadLink(remoteFile3.getUrl(false), remoteFile3);
                        return false;
                    }
                }
                z14 = z15;
                return z14;
            }
            if (!z8) {
                z14 = false;
                if (z13) {
                    remoteFile = remoteFile4;
                    remoteFile.setAjax(true);
                    indexDownloadLink(str, remoteFile);
                } else {
                    remoteFile = remoteFile4;
                }
                if (remoteFile.getInitiatedTime() <= 0) {
                    applyInitiatedTime(remoteFile, str);
                    indexDownloadLink(str, remoteFile);
                }
                if (TextUtils.isEmpty(remoteFile.getAdditionalHeaders())) {
                    remoteFile.setAdditionalHeaders(str14);
                }
                return z14;
            }
            if (z11) {
                i6 = 2;
                str17 = str3;
                str19 = str5;
                str20 = str6;
                z16 = z;
                str21 = str7;
                str22 = str8;
                list2 = list;
                z17 = z2;
                str23 = str9;
                z18 = z3;
                z19 = z4;
                i7 = i3;
                i8 = i5;
                z20 = z5;
                str24 = str10;
                z21 = z6;
                z22 = z7;
                d2 = d;
                j4 = j2;
                j5 = j3;
                z23 = z9;
                z24 = z10;
                str25 = str11;
                str26 = str12;
                str27 = str13;
                str28 = str14;
                z25 = z12;
                str29 = str15;
                str30 = str16;
                remoteFile2 = remoteFile4;
                c = 0;
                str31 = str2;
                str18 = str4;
            } else {
                i6 = i4;
                str17 = str3;
                str18 = str4;
                str19 = str5;
                str20 = str6;
                z16 = z;
                str21 = str7;
                str22 = str8;
                list2 = list;
                z17 = z2;
                str23 = str9;
                z18 = z3;
                z19 = z4;
                i7 = i3;
                i8 = i5;
                z20 = z5;
                str24 = str10;
                z21 = z6;
                z22 = z7;
                d2 = d;
                j4 = j2;
                j5 = j3;
                z23 = z9;
                z24 = z10;
                str25 = str11;
                str26 = str12;
                str27 = str13;
                str28 = str14;
                z25 = z12;
                str29 = str15;
                str30 = str16;
                remoteFile2 = remoteFile4;
                c = 0;
                str31 = str2;
            }
            RemoteFile ajax2 = new RemoteFile(str, str31, str17, str18, str19, str20, j, z16, str21, str22, list2, z17, str23, z18, z19, i7, i6, i8, z20, str24, z21, z22, d2, j4, j5, z23, z24, str25, str26, str27, str28, z25, str29, str30).setFileType(i2).setAjax(z13);
            applyInitiatedTime(ajax2, str);
            if (ajax2.isM3u8()) {
                z26 = true;
            } else {
                String contentType2 = ajax2.getContentType();
                z26 = true;
                CharSequence[] charSequenceArr2 = new CharSequence[1];
                charSequenceArr2[c] = "video/webm";
                if (d43.m4273(contentType2, charSequenceArr2) && ajax2.isHasNoAudioUnInitialized()) {
                    ajax2.setHasNoAudio(true);
                }
            }
            ajax2.setId(remoteFile2.getId());
            if (TextUtils.isEmpty(ajax2.getAdditionalHeaders())) {
                ajax2.setAdditionalHeaders(remoteFile2.getAdditionalHeaders());
            }
            if (this.mHasSplitAudioVideo) {
                if (!ajax2.isStream() && ajax2.isM3u8() && ajax2.getType() == RemoteFile.Type.VIDEO && ajax2.isHasNoAudioUnInitialized()) {
                    ajax2.setHasNoAudio(z26);
                }
            } else if (z2 && z3) {
                this.mHasSplitAudioVideo = z26;
                for (RemoteFile remoteFile6 : this.downloadLinks.values()) {
                    if (!remoteFile6.isStream() && remoteFile6.isM3u8() && remoteFile6.getType() == RemoteFile.Type.VIDEO && !remoteFile6.isHasNoAudio() && !remoteFile6.isHasSplitAudioVideo() && remoteFile6.isHasNoAudioUnInitialized()) {
                        remoteFile6.setHasNoAudio(z26);
                    }
                }
            }
            if (ajax2.isM3u8()) {
                this.hasM3u8Links = z26;
            }
            putDownloadLink(str, ajax2);
            return z26;
        }
        z14 = false;
        return z14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x030b, code lost:
    
        if (r0.isM3u8() != false) goto L305;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RemoteFile addDownloadLink2(String str, String str2, String str3, String str4, String str5, String str6, long j, boolean z, String str7, String str8, List<ThreadInfo> list, boolean z2, String str9, boolean z3, boolean z4, int i2, int i3, int i4, boolean z5, String str10, boolean z6, boolean z7, double d, long j2, long j3, boolean z8, AtomicBoolean atomicBoolean, boolean z9, boolean z10, boolean z11, String str11, String str12, String str13, String str14, boolean z12, String str15, String str16, boolean z13) {
        RemoteFile remoteFile;
        int i5;
        String str17;
        String str18;
        String str19;
        long j4;
        boolean z14;
        String str20;
        String str21;
        List<ThreadInfo> list2;
        boolean z15;
        String str22;
        boolean z16;
        boolean z17;
        int i6;
        int i7;
        boolean z18;
        String str23;
        boolean z19;
        boolean z20;
        double d2;
        long j5;
        long j6;
        boolean z21;
        boolean z22;
        String str24;
        String str25;
        String str26;
        String str27;
        boolean z23;
        String str28;
        String str29;
        RemoteFile remoteFile2;
        char c;
        String str30;
        RemoteFile ajax;
        CapturedUrl capturedUrl;
        boolean z24;
        String str31;
        String str32;
        RemoteFile remoteFile3;
        int i8;
        String str33;
        String str34;
        String str35;
        boolean z25;
        String str36;
        String str37;
        List<ThreadInfo> list3;
        boolean z26;
        String str38;
        boolean z27;
        boolean z28;
        int i9;
        int i10;
        boolean z29;
        String str39;
        boolean z30;
        boolean z31;
        double d3;
        long j7;
        long j8;
        boolean z32;
        boolean z33;
        String str40;
        String str41;
        String str42;
        String str43;
        boolean z34;
        String str44;
        String str45;
        boolean z35;
        String str46;
        String str47;
        try {
            if (d43.m4749(str) || this.skippedUrls.contains(str)) {
                return null;
            }
            RemoteFile remoteFile4 = this.downloadLinks.get(str);
            if (remoteFile4 == null) {
                Iterator<RemoteFile> it = this.downloadLinks.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str31 = str4;
                        str32 = str6;
                        remoteFile3 = null;
                        break;
                    }
                    remoteFile3 = it.next();
                    if (!remoteFile3.isM3u8()) {
                        if (isUrlMatches(str, remoteFile3.getUrl(false))) {
                            str31 = str4;
                            str32 = str6;
                            break;
                        }
                        String url = remoteFile3.getUrl(false);
                        if (!d43.m4749(url) && url.contains("?")) {
                            url = url.substring(0, url.indexOf(63));
                        }
                        if (d43.m4310(str, url)) {
                            str31 = str4;
                            if (d43.m4431(remoteFile3.getFileName(), str31)) {
                                str32 = str6;
                                if (d43.m4431(remoteFile3.getContentType(), str32) && remoteFile3.getLength() == j) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                if (remoteFile3 != null) {
                    if (!z13) {
                        return null;
                    }
                    remoteFile3.setAjax(true);
                    indexDownloadLink(remoteFile3.getUrl(false), remoteFile3);
                    return null;
                }
                if (z11) {
                    i8 = 2;
                    str33 = str2;
                    str34 = str3;
                    z25 = z;
                    str36 = str7;
                    str37 = str8;
                    list3 = list;
                    z26 = z2;
                    str38 = str9;
                    z27 = z3;
                    z28 = z4;
                    i9 = i2;
                    i10 = i4;
                    z29 = z5;
                    str39 = str10;
                    z30 = z6;
                    z31 = z7;
                    d3 = d;
                    j7 = j2;
                    j8 = j3;
                    z32 = z9;
                    z33 = z10;
                    str40 = str11;
                    str41 = str12;
                    str42 = str13;
                    str43 = str14;
                    z34 = z12;
                    str44 = str15;
                    str45 = str16;
                    z35 = z13;
                    str46 = str31;
                    str47 = str32;
                    str35 = str5;
                } else {
                    i8 = i3;
                    str33 = str2;
                    str34 = str3;
                    str35 = str5;
                    z25 = z;
                    str36 = str7;
                    str37 = str8;
                    list3 = list;
                    z26 = z2;
                    str38 = str9;
                    z27 = z3;
                    z28 = z4;
                    i9 = i2;
                    i10 = i4;
                    z29 = z5;
                    str39 = str10;
                    z30 = z6;
                    z31 = z7;
                    d3 = d;
                    j7 = j2;
                    j8 = j3;
                    z32 = z9;
                    z33 = z10;
                    str40 = str11;
                    str41 = str12;
                    str42 = str13;
                    str43 = str14;
                    z34 = z12;
                    str44 = str15;
                    str45 = str16;
                    z35 = z13;
                    str46 = str31;
                    str47 = str32;
                }
                ajax = new RemoteFile(str, str33, str34, str46, str35, str47, j, z25, str36, str37, list3, z26, str38, z27, z28, i9, i8, i10, z29, str39, z30, z31, d3, j7, j8, z32, z33, str40, str41, str42, str43, z34, str44, str45).setAjax(z35);
                capturedUrl = this;
                capturedUrl.applyInitiatedTime(ajax, str);
                if (ajax.isM3u8()) {
                    z24 = true;
                } else {
                    z24 = true;
                    if (d43.m4273(ajax.getContentType(), "video/webm") && ajax.isHasNoAudioUnInitialized()) {
                        ajax.setHasNoAudio(true);
                    }
                }
                if (capturedUrl.mHasSplitAudioVideo) {
                    if (!ajax.isStream() && ajax.isM3u8() && ajax.getType() == RemoteFile.Type.VIDEO && ajax.isHasNoAudioUnInitialized()) {
                        ajax.setHasNoAudio(z24);
                    }
                } else if (z2 && z3) {
                    for (RemoteFile remoteFile5 : capturedUrl.downloadLinks.values()) {
                        if (!remoteFile5.isStream() && remoteFile5.isM3u8() && remoteFile5.getType() == RemoteFile.Type.VIDEO && !remoteFile5.isHasNoAudio() && remoteFile5.isHasNoAudioUnInitialized()) {
                            remoteFile5.setHasNoAudio(z24);
                        }
                    }
                }
                if (ajax.isM3u8()) {
                    capturedUrl.hasM3u8Links = z24;
                }
                capturedUrl.putDownloadLink(str, ajax);
                return ajax;
            }
            if (!z8) {
                if (z13) {
                    remoteFile = remoteFile4;
                    remoteFile.setAjax(true);
                    indexDownloadLink(str, remoteFile);
                } else {
                    remoteFile = remoteFile4;
                }
                if (remoteFile.getInitiatedTime() <= 0) {
                    applyInitiatedTime(remoteFile, str);
                    indexDownloadLink(str, remoteFile);
                }
                if (!TextUtils.isEmpty(remoteFile.getAdditionalHeaders())) {
                    return null;
                }
                remoteFile.setAdditionalHeaders(str14);
                return null;
            }
            if (atomicBoolean != null) {
                atomicBoolean.set(true);
            }
            if (z11) {
                i5 = 2;
                str17 = str3;
                str18 = str4;
                j4 = j;
                z14 = z;
                str20 = str7;
                str21 = str8;
                list2 = list;
                z15 = z2;
                str22 = str9;
                z16 = z3;
                z17 = z4;
                i6 = i2;
                i7 = i4;
                z18 = z5;
                str23 = str10;
                z19 = z6;
                z20 = z7;
                d2 = d;
                j5 = j2;
                j6 = j3;
                z21 = z9;
                z22 = z10;
                str24 = str11;
                str25 = str12;
                str26 = str13;
                str27 = str14;
                z23 = z12;
                str28 = str15;
                str29 = str16;
                remoteFile2 = remoteFile4;
                c = 0;
                str30 = str2;
                str19 = str5;
            } else {
                i5 = i3;
                str17 = str3;
                str18 = str4;
                str19 = str5;
                j4 = j;
                z14 = z;
                str20 = str7;
                str21 = str8;
                list2 = list;
                z15 = z2;
                str22 = str9;
                z16 = z3;
                z17 = z4;
                i6 = i2;
                i7 = i4;
                z18 = z5;
                str23 = str10;
                z19 = z6;
                z20 = z7;
                d2 = d;
                j5 = j2;
                j6 = j3;
                z21 = z9;
                z22 = z10;
                str24 = str11;
                str25 = str12;
                str26 = str13;
                str27 = str14;
                z23 = z12;
                str28 = str15;
                str29 = str16;
                remoteFile2 = remoteFile4;
                c = 0;
                str30 = str2;
            }
            ajax = new RemoteFile(str, str30, str17, str18, str19, str6, j4, z14, str20, str21, list2, z15, str22, z16, z17, i6, i5, i7, z18, str23, z19, z20, d2, j5, j6, z21, z22, str24, str25, str26, str27, z23, str28, str29).setAjax(z13);
            capturedUrl = this;
            capturedUrl.applyInitiatedTime(ajax, str);
            if (ajax.isM3u8()) {
                z24 = true;
            } else {
                String contentType = ajax.getContentType();
                z24 = true;
                CharSequence[] charSequenceArr = new CharSequence[1];
                charSequenceArr[c] = "video/webm";
                if (d43.m4273(contentType, charSequenceArr) && ajax.isHasNoAudioUnInitialized()) {
                    ajax.setHasNoAudio(true);
                }
            }
            ajax.setId(remoteFile2.getId());
            if (TextUtils.isEmpty(ajax.getAdditionalHeaders())) {
                ajax.setAdditionalHeaders(remoteFile2.getAdditionalHeaders());
            }
            if (capturedUrl.mHasSplitAudioVideo) {
                if (!ajax.isStream() && ajax.isM3u8() && ajax.getType() == RemoteFile.Type.VIDEO && ajax.isHasNoAudioUnInitialized()) {
                    ajax.setHasNoAudio(z24);
                }
            } else if (z2 && z3) {
                for (RemoteFile remoteFile6 : capturedUrl.downloadLinks.values()) {
                    if (!remoteFile6.isStream() && remoteFile6.isM3u8() && remoteFile6.getType() == RemoteFile.Type.VIDEO && !remoteFile6.isHasNoAudio() && remoteFile6.isHasNoAudioUnInitialized()) {
                        remoteFile6.setHasNoAudio(z24);
                    }
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public void addObjectUrl(String str, long j) {
        if (TextUtils.isEmpty(str) || !d43.m4238("blob:", str)) {
            return;
        }
        ConcurrentHashMap<String, Long> concurrentHashMap = this.objectUrls;
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        concurrentHashMap.put(str, Long.valueOf(j));
        this.objectUrlMatches.remove(str);
    }

    public void addPendingM3u8(vb1 vb1Var, PendingM3u8Worker pendingM3u8Worker) {
        if (!vb1Var.O || vb1Var.f15139.isEmpty()) {
            return;
        }
        PendingM3u8 pendingM3u8 = new PendingM3u8(this, vb1Var, pendingM3u8Worker, 0);
        String str = vb1Var.f15131;
        synchronized (this.pendingM3u8) {
            if (!pendingM3u8.isActive() || this.pendingM3u8.containsKey(str) || this.downloadLinks.containsKey(str) || this.skippedUrls.contains(str)) {
                return;
            }
            String str2 = null;
            PendingM3u8 remove = this.pendingM3u8.size() >= 32 ? this.pendingM3u8.remove(this.pendingM3u8.keys().nextElement()) : null;
            this.pendingM3u8.put(str, pendingM3u8);
            if (remove != null) {
                remove.cancel();
            }
            long j = Long.MIN_VALUE;
            for (Map.Entry<String, Long> entry : this.resourceInitiatedTimes.entrySet()) {
                String str3 = (String) pendingM3u8.partUrls.get(qk0.m8570(entry.getKey()));
                if (entry.getValue().longValue() >= j && str3 != null && !entry.getKey().equals(str3)) {
                    str2 = entry.getKey();
                    j = entry.getValue().longValue();
                }
            }
            if (str2 != null) {
                pendingM3u8.offer(str2);
            }
        }
    }

    public void addPotentialM3u8Key(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.mPotentialM3u8Keys.put(str, str2);
    }

    public void addRequestToQueue(int i2, pu puVar) {
        try {
            this.mQueue.put(Integer.valueOf(i2), puVar);
        } catch (Throwable unused) {
        }
    }

    public boolean addResource(String str) {
        return addResource(str, 0L);
    }

    public boolean addResource(String str, long j) {
        try {
            if (!d43.m4749(str)) {
                if (j > 0) {
                    this.resourceInitiatedTimes.put(str, Long.valueOf(j));
                    observePendingM3u8(str);
                    RemoteFile remoteFile = this.downloadLinks.get(str);
                    if (remoteFile != null && remoteFile.getInitiatedTime() <= 0) {
                        remoteFile.setInitiatedTime(j);
                        indexDownloadLink(str, remoteFile);
                    }
                }
                if (this.grabber) {
                    this.processedLinksForGrabber.add(str);
                    Uri parse = Uri.parse(str);
                    if (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("magnet")) {
                        if (!this.resourceLinks.containsKey(str)) {
                            HashMap hashMap = new HashMap();
                            hashMap.put(str, new HashMap());
                            this.resourceLinks.put(str, hashMap);
                            return true;
                        }
                    }
                }
                StringBuilder sb = new StringBuilder(str);
                HashMap m4241 = d43.m4241(str, sb);
                if (!this.resourceLinks.containsKey(sb.toString())) {
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put(str, m4241);
                    this.resourceLinks.put(sb.toString(), hashMap2);
                } else if (!d43.m4334(this.resourceLinks.get(sb.toString()).values(), m4241)) {
                    this.resourceLinks.get(sb.toString()).put(str, m4241);
                }
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public void addResourceRaw(String str) {
        if (d43.m4749(str)) {
            return;
        }
        this.resourceLinks.put(str, new HashMap(0));
    }

    public void addSkippedUrl(String str) {
        PendingM3u8 remove;
        try {
            synchronized (this.pendingM3u8) {
                remove = this.pendingM3u8.remove(str);
                this.skippedUrls.add(str);
            }
            if (remove != null) {
                remove.cancel();
            }
        } catch (Throwable unused) {
        }
    }

    public void clear() {
        ArrayList arrayList;
        synchronized (this.pendingM3u8) {
            this.captureGeneration++;
            arrayList = new ArrayList(this.pendingM3u8.values());
            this.pendingM3u8.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PendingM3u8) it.next()).cancel();
        }
        try {
            Iterator<pu> it2 = this.mQueue.values().iterator();
            while (it2.hasNext()) {
                it2.next().m8258();
            }
            this.mQueue.clear();
        } catch (Throwable unused) {
        }
        this.hasM3u8Links = false;
        this.mHasSplitAudioVideo = false;
        this.processedLinksForGrabber.clear();
        this.mPotentialM3u8Keys.clear();
        this.resourceInitiatedTimes.clear();
        this.objectUrls.clear();
        this.objectUrlMatches.clear();
        this.downloadLinksByInitiatedTime.clear();
        this.ajaxDownloadLinksByInitiatedTime.clear();
        try {
            for (Map.Entry<String, Map<String, Map<String, LinkedHashSet<String>>>> entry : this.resourceLinks.entrySet()) {
                for (Map.Entry<String, Map<String, LinkedHashSet<String>>> entry2 : entry.getValue().entrySet()) {
                    Iterator<Map.Entry<String, LinkedHashSet<String>>> it3 = entry2.getValue().entrySet().iterator();
                    while (it3.hasNext()) {
                        it3.next().getValue().clear();
                    }
                    entry2.getValue().clear();
                }
                entry.getValue().clear();
            }
            this.resourceLinks.clear();
        } catch (Exception unused2) {
        }
        try {
            this.downloadLinks.clear();
        } catch (Exception unused3) {
        }
        try {
            this.skippedUrls.clear();
        } catch (Exception unused4) {
        }
    }

    public CapturedUrl copy() {
        return new CapturedUrl(this.resourceLinks, this.downloadLinks, this.skippedUrls, this.grabber, this.pageUrl, this.mHasSplitAudioVideo, this.hasM3u8Links, this.resourceInitiatedTimes, this.objectUrls, this.objectUrlMatches);
    }

    public boolean finishPendingM3u8(PendingM3u8 pendingM3u8) {
        boolean z;
        synchronized (this.pendingM3u8) {
            z = pendingM3u8.isActive() && this.pendingM3u8.remove(pendingM3u8.playlist.f15131, pendingM3u8);
        }
        return z;
    }

    public int getDownloadLinkCount() {
        Iterator<RemoteFile> it = this.downloadLinks.values().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (!it.next().isDownloaded()) {
                i2++;
            }
        }
        return i2;
    }

    public List<RemoteFile> getDownloadLinks(AtomicInteger atomicInteger) {
        if (this.downloadLinks.size() == 0) {
            return new ArrayList();
        }
        atomicInteger.set(this.downloadLinks.size());
        ArrayList arrayList = new ArrayList();
        for (RemoteFile remoteFile : this.downloadLinks.values()) {
            if (!remoteFile.isDownloaded()) {
                remoteFile.setSelected(false);
                arrayList.add(remoteFile);
            }
        }
        try {
            Collections.sort(arrayList, new i6(5));
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public Collection<RemoteFile> getDownloadLinksRaw() {
        return this.downloadLinks.values();
    }

    public Collection<RemoteFile> getDownloads() {
        return this.downloadLinks.values();
    }

    public Long getObjectUrlCreatedTime(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.objectUrls.get(str);
    }

    public String getPageUrl() {
        return this.pageUrl;
    }

    public Map<String, String> getPotentialM3u8AesKeys() {
        return new HashMap(this.mPotentialM3u8Keys);
    }

    public RemoteFile getProbableUrlForObjectUrl(String str) {
        Long objectUrlCreatedTime;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        RemoteFile remoteFile = this.downloadLinks.get(str);
        if (remoteFile == null) {
            if (this.hasM3u8Links || !d43.m4238("blob:", str) || (objectUrlCreatedTime = getObjectUrlCreatedTime(str)) == null) {
                return null;
            }
            String str2 = this.objectUrlMatches.get(str);
            if (!TextUtils.isEmpty(str2)) {
                RemoteFile remoteFile2 = this.downloadLinks.get(str2);
                if (remoteFile2 == null) {
                    this.objectUrlMatches.remove(str);
                } else if (remoteFile2.isAjax()) {
                    return remoteFile2;
                }
            }
            long longValue = objectUrlCreatedTime.longValue();
            if (longValue <= 0) {
                return null;
            }
            remoteFile = getProbableUrlForObjectUrl(longValue, true);
            if (remoteFile == null) {
                remoteFile = getProbableUrlForObjectUrl(longValue, false);
            }
            if (remoteFile == null) {
                return null;
            }
            String url = remoteFile.getUrl(false);
            if (!TextUtils.isEmpty(url)) {
                this.objectUrlMatches.put(str, url);
            }
        }
        return remoteFile;
    }

    public int getProcessedLinkCountForGrabber() {
        return this.processedLinksForGrabber.size();
    }

    public Set<String> getProcessedLinksForGrabber() {
        return this.processedLinksForGrabber;
    }

    public boolean hasDownload(String str) {
        try {
            if (!d43.m4749(str)) {
                return this.downloadLinks.containsKey(str);
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public boolean hasDownloads() {
        return this.downloadLinks.size() > 0;
    }

    public boolean hasResource(String str) {
        try {
            if (!d43.m4749(str)) {
                StringBuilder sb = new StringBuilder(str);
                HashMap m4241 = d43.m4241(str, sb);
                if (this.resourceLinks.containsKey(sb.toString())) {
                    if (d43.m4334(this.resourceLinks.get(sb.toString()).values(), m4241)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public boolean hasSomething() {
        return this.downloadLinks.size() > 0 || this.resourceLinks.size() > 0 || this.skippedUrls.size() > 0;
    }

    public boolean isHasM3u8Links() {
        return this.hasM3u8Links;
    }

    public void markDownloadLinkComplete(String str) {
        if (this.downloadLinks.containsKey(str)) {
            this.downloadLinks.get(str).setDownloaded(true);
        }
    }

    public void removeCapturedLinksExcept(Set<String> set) {
        HashSet hashSet = new HashSet();
        try {
            for (String str : this.downloadLinks.keySet()) {
                if (!set.contains(str)) {
                    hashSet.add(str);
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                removeDownloadLinkIndex(str2, this.downloadLinks.remove(str2));
            }
            hashSet.clear();
        } catch (Throwable unused) {
        }
        try {
            for (String str3 : this.resourceLinks.keySet()) {
                if (!set.contains(str3)) {
                    hashSet.add(str3);
                }
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                this.resourceLinks.remove((String) it2.next());
            }
            hashSet.clear();
        } catch (Throwable unused2) {
        }
        try {
            for (String str4 : this.resourceInitiatedTimes.keySet()) {
                if (!set.contains(str4)) {
                    hashSet.add(str4);
                }
            }
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                this.resourceInitiatedTimes.remove((String) it3.next());
            }
            hashSet.clear();
        } catch (Throwable unused3) {
        }
        try {
            for (Map.Entry<String, String> entry : this.objectUrlMatches.entrySet()) {
                if (!set.contains(entry.getValue())) {
                    hashSet.add(entry.getKey());
                }
            }
            Iterator it4 = hashSet.iterator();
            while (it4.hasNext()) {
                this.objectUrlMatches.remove((String) it4.next());
            }
            hashSet.clear();
        } catch (Throwable unused4) {
        }
    }

    public void removeDownloadLink(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            removeDownloadLinkIndex(str, this.downloadLinks.remove(str));
            this.resourceInitiatedTimes.remove(str);
            this.objectUrlMatches.entrySet().removeIf(new xn(str, 0));
        } catch (Throwable unused) {
        }
    }

    public void removeRequestFromQueue(int i2) {
        if (i2 > 0) {
            try {
                this.mQueue.remove(Integer.valueOf(i2));
            } catch (Throwable unused) {
            }
        }
    }

    public void removeResource(String str) {
        Uri parse;
        try {
            if (d43.m4749(str)) {
                return;
            }
            try {
                if (this.grabber && (parse = Uri.parse(str)) != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("magnet")) {
                    this.resourceLinks.remove(str);
                    return;
                }
            } catch (Throwable unused) {
            }
            StringBuilder sb = new StringBuilder(str);
            HashMap m4241 = d43.m4241(str, sb);
            if (this.resourceLinks.containsKey(sb.toString()) && d43.m4334(this.resourceLinks.get(sb.toString()).values(), m4241)) {
                this.resourceLinks.get(sb.toString()).remove(str);
                this.resourceInitiatedTimes.remove(str);
                if (this.resourceLinks.get(sb.toString()).size() == 0) {
                    this.resourceLinks.remove(sb.toString());
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public void removeResources() {
        this.resourceLinks.clear();
        this.resourceInitiatedTimes.clear();
        this.objectUrlMatches.clear();
    }

    public void resetDownloadedFlag() {
        Iterator<RemoteFile> it = this.downloadLinks.values().iterator();
        while (it.hasNext()) {
            it.next().setDownloaded(false).resetM3u8DecryptionKeyIfManuallySet().setSelected(false);
        }
    }

    public void setHasSplitAudioVideo(boolean z) {
        if (this.mHasSplitAudioVideo != z) {
            this.mHasSplitAudioVideo = z;
            for (RemoteFile remoteFile : this.downloadLinks.values()) {
                if (!remoteFile.isStream() && remoteFile.isM3u8() && remoteFile.getType() == RemoteFile.Type.VIDEO && !remoteFile.isHasNoAudio() && !remoteFile.isHasSplitAudioVideo() && remoteFile.isHasNoAudioUnInitialized()) {
                    remoteFile.setHasNoAudio(true);
                }
            }
        }
    }

    public void setPageUrl(String str) {
        this.pageUrl = str;
    }
}
