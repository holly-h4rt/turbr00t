package com.aspsine.multithreaddownload.core;

import android.text.TextUtils;
import i.d43;
import i.md2;
import i.ox0;
import i.v00;
import i.xh0;
import i.yv2;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DataUsageInfo {
    public static final String BOTH = "B";
    public static final String DAY = "D";
    public static final String HOUR = "H";
    public static final String MOBILE = "M";
    public static final String WEEK = "W";
    public static final String WIFI = "W";

    @md2("enabled")
    @xh0
    private volatile boolean enabled;

    @md2("inc_upload")
    @xh0
    private volatile boolean includeUpload;

    @md2("interval")
    @xh0
    private int interval;

    @md2("intervalType")
    @xh0
    private String intervalType;

    @md2("limit_mb")
    @xh0
    private long limitMB;

    @md2("type")
    @xh0
    private String type;
    private final AtomicBoolean discarded = new AtomicBoolean(false);
    private final AtomicLong sessionDownloadUsageOffset = new AtomicLong(-1);
    private final AtomicLong sessionDownloadUsage = new AtomicLong(0);
    private final AtomicLong sessionUploadUsageOffset = new AtomicLong(-1);
    private final AtomicLong sessionUploadUsage = new AtomicLong(0);
    private final AtomicLong sessionDownloadUsageOffset2 = new AtomicLong(-1);
    private final AtomicLong sessionDownloadUsage2 = new AtomicLong(0);
    private final AtomicLong sessionUploadUsageOffset2 = new AtomicLong(-1);
    private final AtomicLong sessionUploadUsage2 = new AtomicLong(0);
    private final AtomicLong sessionStartTime = new AtomicLong(0);
    private final AtomicLong sessionEndTime = new AtomicLong(-1);

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public class a extends yv2<Map<String, Long>> {
    }

    private static long calculateStartTimeForNewSession(long j, long j2, String str, int i2) {
        char c;
        if (j2 <= 0 || !d43.m4273(str, HOUR, DAY, "W")) {
            return 0L;
        }
        Calendar m4493 = d43.m4493(j2);
        m4493.set(12, 0);
        m4493.set(13, 0);
        m4493.set(14, 0);
        long j3 = j2;
        while (true) {
            str.getClass();
            int hashCode = str.hashCode();
            if (hashCode == 68) {
                if (str.equals(DAY)) {
                    c = 0;
                }
                c = 65535;
            } else if (hashCode != 72) {
                if (hashCode == 87 && str.equals("W")) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (str.equals(HOUR)) {
                    c = 1;
                }
                c = 65535;
            }
            if (c == 0) {
                m4493.set(11, 0);
                m4493.add(6, i2);
            } else if (c == 1) {
                m4493.add(11, i2);
            } else if (c == 2) {
                m4493.set(7, 0);
                m4493.set(11, 0);
                m4493.add(6, i2 * 7);
            }
            if (m4493.getTimeInMillis() > System.currentTimeMillis()) {
                return Math.max(j3 + 1, j);
            }
            j3 = m4493.getTimeInMillis();
        }
    }

    private Long getOrDefault(Map<String, Long> map, String str, Long l) {
        Long l2 = map.get(str);
        return l2 != null ? l2 : l;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setSessionTimePeriod(long j) {
        AtomicLong atomicLong;
        long j2;
        char c;
        this.sessionStartTime.set(j);
        if (j <= 0 || this.intervalType == null) {
            atomicLong = this.sessionEndTime;
            j2 = -1;
        } else {
            Calendar m4493 = d43.m4493(j);
            m4493.set(12, 0);
            m4493.set(13, 0);
            m4493.set(14, 0);
            String str = this.intervalType;
            str.getClass();
            int hashCode = str.hashCode();
            if (hashCode == 68) {
                if (str.equals(DAY)) {
                    c = 0;
                    if (c != 0) {
                    }
                    atomicLong = this.sessionEndTime;
                    j2 = m4493.getTimeInMillis();
                }
                c = 65535;
                if (c != 0) {
                }
                atomicLong = this.sessionEndTime;
                j2 = m4493.getTimeInMillis();
            } else if (hashCode != 72) {
                if (hashCode == 87 && str.equals("W")) {
                    c = 2;
                    if (c != 0) {
                        m4493.set(11, 0);
                        m4493.add(6, this.interval);
                    } else if (c == 1) {
                        m4493.add(11, this.interval);
                    } else if (c == 2) {
                        m4493.set(7, 0);
                        m4493.set(11, 0);
                        m4493.add(6, this.interval * 7);
                    }
                    atomicLong = this.sessionEndTime;
                    j2 = m4493.getTimeInMillis();
                }
                c = 65535;
                if (c != 0) {
                }
                atomicLong = this.sessionEndTime;
                j2 = m4493.getTimeInMillis();
            } else {
                if (str.equals(HOUR)) {
                    c = 1;
                    if (c != 0) {
                    }
                    atomicLong = this.sessionEndTime;
                    j2 = m4493.getTimeInMillis();
                }
                c = 65535;
                if (c != 0) {
                }
                atomicLong = this.sessionEndTime;
                j2 = m4493.getTimeInMillis();
            }
        }
        atomicLong.set(j2);
    }

    private boolean shouldReset() {
        return this.sessionStartTime.get() <= 0 ? this.enabled : System.currentTimeMillis() >= this.sessionEndTime.get();
    }

    public void copySessionDetails(DataUsageInfo dataUsageInfo) {
        if (dataUsageInfo != null) {
            this.sessionStartTime.set(dataUsageInfo.sessionStartTime.get());
            this.sessionEndTime.set(dataUsageInfo.sessionEndTime.get());
            this.sessionDownloadUsageOffset.set(dataUsageInfo.sessionDownloadUsageOffset.get());
            this.sessionUploadUsageOffset.set(dataUsageInfo.sessionUploadUsageOffset.get());
            this.sessionDownloadUsage.set(dataUsageInfo.sessionDownloadUsage.get());
            this.sessionUploadUsage.set(dataUsageInfo.sessionUploadUsage.get());
            this.sessionDownloadUsageOffset2.set(dataUsageInfo.sessionDownloadUsageOffset2.get());
            this.sessionUploadUsageOffset2.set(dataUsageInfo.sessionUploadUsageOffset2.get());
            this.sessionDownloadUsage2.set(dataUsageInfo.sessionDownloadUsage2.get());
            this.sessionUploadUsage2.set(dataUsageInfo.sessionUploadUsage2.get());
        }
    }

    public int getInterval() {
        return this.interval;
    }

    public String getIntervalType() {
        return this.intervalType;
    }

    public long getLimitMB() {
        return this.limitMB;
    }

    public long getSessionDataUsage() {
        long j;
        long j2;
        long max;
        long j3;
        AtomicLong atomicLong;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        boolean equals = BOTH.equals(this.type);
        boolean z = this.includeUpload;
        AtomicLong atomicLong2 = this.sessionDownloadUsage;
        if (!equals) {
            if (!z) {
                if (atomicLong2.get() > 0) {
                    j = this.sessionDownloadUsage.get() - (this.sessionDownloadUsageOffset.get() > 0 ? this.sessionDownloadUsageOffset.get() : 0L);
                } else {
                    j = 0;
                }
                return Math.max(j, 0L);
            }
            if (atomicLong2.get() > 0) {
                j2 = this.sessionDownloadUsage.get() - (this.sessionDownloadUsageOffset.get() > 0 ? this.sessionDownloadUsageOffset.get() : 0L);
            } else {
                j2 = 0;
            }
            max = Math.max(j2, 0L);
            if (this.sessionUploadUsage.get() > 0) {
                j3 = this.sessionUploadUsage.get();
                if (this.sessionUploadUsageOffset.get() > 0) {
                    atomicLong = this.sessionUploadUsageOffset;
                    j5 = atomicLong.get();
                    j4 = j3 - j5;
                    return Math.max(j4, 0L) + max;
                }
                j5 = 0;
                j4 = j3 - j5;
                return Math.max(j4, 0L) + max;
            }
            j4 = 0;
            return Math.max(j4, 0L) + max;
        }
        if (!z) {
            if (atomicLong2.get() > 0) {
                j6 = this.sessionDownloadUsage.get() - (this.sessionDownloadUsageOffset.get() > 0 ? this.sessionDownloadUsageOffset.get() : 0L);
            } else {
                j6 = 0;
            }
            max = Math.max(j6, 0L);
            if (this.sessionDownloadUsage2.get() > 0) {
                j3 = this.sessionDownloadUsage2.get();
                if (this.sessionDownloadUsageOffset2.get() > 0) {
                    atomicLong = this.sessionDownloadUsageOffset2;
                    j5 = atomicLong.get();
                    j4 = j3 - j5;
                    return Math.max(j4, 0L) + max;
                }
                j5 = 0;
                j4 = j3 - j5;
                return Math.max(j4, 0L) + max;
            }
            j4 = 0;
            return Math.max(j4, 0L) + max;
        }
        if (atomicLong2.get() > 0) {
            j7 = this.sessionDownloadUsage.get() - (this.sessionDownloadUsageOffset.get() > 0 ? this.sessionDownloadUsageOffset.get() : 0L);
        } else {
            j7 = 0;
        }
        long max2 = Math.max(j7, 0L);
        if (this.sessionDownloadUsage2.get() > 0) {
            j8 = this.sessionDownloadUsage2.get() - (this.sessionDownloadUsageOffset2.get() > 0 ? this.sessionDownloadUsageOffset2.get() : 0L);
        } else {
            j8 = 0;
        }
        long max3 = Math.max(j8, 0L) + max2;
        if (this.sessionUploadUsage.get() > 0) {
            j9 = this.sessionUploadUsage.get() - (this.sessionUploadUsageOffset.get() > 0 ? this.sessionUploadUsageOffset.get() : 0L);
        } else {
            j9 = 0;
        }
        max = Math.max(j9, 0L) + max3;
        if (this.sessionUploadUsage2.get() > 0) {
            j3 = this.sessionUploadUsage2.get();
            if (this.sessionUploadUsageOffset2.get() > 0) {
                atomicLong = this.sessionUploadUsageOffset2;
                j5 = atomicLong.get();
                j4 = j3 - j5;
                return Math.max(j4, 0L) + max;
            }
            j5 = 0;
            j4 = j3 - j5;
            return Math.max(j4, 0L) + max;
        }
        j4 = 0;
        return Math.max(j4, 0L) + max;
    }

    public synchronized String getSessionDataUsageToJson() {
        HashMap hashMap;
        hashMap = new HashMap(10);
        hashMap.put("a", Long.valueOf(this.sessionStartTime.get()));
        hashMap.put("b", Long.valueOf(this.sessionEndTime.get()));
        hashMap.put("c", Long.valueOf(this.sessionDownloadUsageOffset.get()));
        hashMap.put("d", Long.valueOf(this.sessionDownloadUsage.get()));
        hashMap.put("e", Long.valueOf(this.sessionUploadUsageOffset.get()));
        hashMap.put("f", Long.valueOf(this.sessionUploadUsage.get()));
        if (BOTH.equals(this.type)) {
            hashMap.put("g", Long.valueOf(this.sessionDownloadUsageOffset2.get()));
            hashMap.put("h", Long.valueOf(this.sessionDownloadUsage2.get()));
            hashMap.put("i", Long.valueOf(this.sessionUploadUsageOffset2.get()));
            hashMap.put("j", Long.valueOf(this.sessionUploadUsage2.get()));
        }
        return d43.f4186.m10100(hashMap);
    }

    public long getSessionEndTime() {
        return this.sessionEndTime.get();
    }

    public long getSessionStartTime() {
        return this.sessionStartTime.get();
    }

    public String getType() {
        return this.type;
    }

    public boolean isAllowedToDownload() {
        return !this.enabled || getSessionDataUsage() < (this.limitMB << 20);
    }

    public boolean isDiscarded() {
        return this.discarded.get();
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isIncludeUpload() {
        return this.includeUpload;
    }

    public synchronized void process(boolean z) {
        boolean m4583;
        try {
            if (!this.discarded.get() && (z || this.enabled)) {
                if (shouldReset()) {
                    resetSessionDataUsage();
                    long calculateStartTimeForNewSession = calculateStartTimeForNewSession(getSessionStartTime(), getSessionEndTime(), this.intervalType, this.interval);
                    if (calculateStartTimeForNewSession <= 0) {
                        calculateStartTimeForNewSession = System.currentTimeMillis();
                    }
                    setSessionTimePeriod(calculateStartTimeForNewSession);
                }
                if (this.sessionStartTime.get() > 0) {
                    boolean z2 = true;
                    boolean z3 = this.sessionDownloadUsageOffset.get() == -1;
                    boolean z4 = this.sessionDownloadUsageOffset2.get() == -1;
                    if (MOBILE.equals(this.type)) {
                        m4583 = d43.m4583(0, null, this.sessionStartTime.get(), z3 ? this.sessionDownloadUsageOffset : this.sessionDownloadUsage, z3 ? this.sessionUploadUsageOffset : this.sessionUploadUsage);
                    } else {
                        boolean equals = "W".equals(this.type);
                        AtomicLong atomicLong = this.sessionStartTime;
                        if (equals) {
                            m4583 = d43.m4583(1, null, atomicLong.get(), z3 ? this.sessionDownloadUsageOffset : this.sessionDownloadUsage, z3 ? this.sessionUploadUsageOffset : this.sessionUploadUsage);
                        } else {
                            m4583 = d43.m4583(0, null, atomicLong.get(), z3 ? this.sessionDownloadUsageOffset : this.sessionDownloadUsage, z3 ? this.sessionUploadUsageOffset : this.sessionUploadUsage);
                            z2 = d43.m4583(1, null, this.sessionStartTime.get(), z4 ? this.sessionDownloadUsageOffset2 : this.sessionDownloadUsage2, z4 ? this.sessionUploadUsageOffset2 : this.sessionUploadUsage2);
                        }
                    }
                    if (z3 && !m4583) {
                        resetSessionDataUsage1();
                    }
                    if (z4 && !z2) {
                        resetSessionDataUsage2();
                    }
                    if (!this.discarded.get()) {
                        if (MOBILE.equals(this.type)) {
                            ox0 m4567 = d43.m4567(d43.f4112);
                            v00 v00Var = v00.f14938;
                            m4567.getClass();
                            ox0.m7832(this, v00Var);
                        } else if ("W".equals(this.type)) {
                            ox0 m45672 = d43.m4567(d43.f4112);
                            v00 v00Var2 = v00.f14938;
                            m45672.getClass();
                            ox0.m7833(this, v00Var2);
                        } else {
                            ox0 m45673 = d43.m4567(d43.f4112);
                            v00 v00Var3 = v00.f14938;
                            m45673.getClass();
                            ox0.m7834(this, v00Var3);
                        }
                    }
                } else {
                    resetSessionDataUsage();
                }
            }
        } finally {
        }
    }

    public void resetSession() {
        resetSessionDataUsage();
        setSessionTimePeriod(0L);
    }

    public void resetSessionDataUsage() {
        resetSessionDataUsage1();
        resetSessionDataUsage2();
    }

    public void resetSessionDataUsage1() {
        this.sessionDownloadUsageOffset.set(-1L);
        this.sessionUploadUsageOffset.set(-1L);
        this.sessionDownloadUsage.set(0L);
        this.sessionUploadUsage.set(0L);
    }

    public void resetSessionDataUsage2() {
        this.sessionDownloadUsageOffset2.set(-1L);
        this.sessionUploadUsageOffset2.set(-1L);
        this.sessionDownloadUsage2.set(0L);
        this.sessionUploadUsage2.set(0L);
    }

    public void setDiscarded(boolean z) {
        this.discarded.set(z);
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setIncludeUpload(boolean z) {
        this.includeUpload = z;
    }

    public void setInterval(int i2) {
        this.interval = i2;
    }

    public void setIntervalType(String str) {
        this.intervalType = str;
    }

    public void setLimitMB(long j) {
        this.limitMB = j;
    }

    public synchronized void setSessionDataUsageFromJson(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Map<String, Long> map = (Map) d43.f4186.O(str, new yv2().getType());
                this.sessionStartTime.set(getOrDefault(map, "a", 0L).longValue());
                this.sessionEndTime.set(getOrDefault(map, "b", -1L).longValue());
                this.sessionDownloadUsageOffset.set(getOrDefault(map, "c", -1L).longValue());
                this.sessionDownloadUsage.set(getOrDefault(map, "d", 0L).longValue());
                this.sessionUploadUsageOffset.set(getOrDefault(map, "e", -1L).longValue());
                this.sessionUploadUsage.set(getOrDefault(map, "f", 0L).longValue());
                if (BOTH.equals(this.type)) {
                    this.sessionDownloadUsageOffset2.set(getOrDefault(map, "g", -1L).longValue());
                    this.sessionDownloadUsage2.set(getOrDefault(map, "h", 0L).longValue());
                    this.sessionUploadUsageOffset2.set(getOrDefault(map, "i", -1L).longValue());
                    this.sessionUploadUsage2.set(getOrDefault(map, "j", 0L).longValue());
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void setType(String str) {
        this.type = str;
    }
}
