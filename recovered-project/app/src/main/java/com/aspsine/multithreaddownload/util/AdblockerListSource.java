package com.aspsine.multithreaddownload.util;

import i.d43;
import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AdblockerListSource {
    public static final String MANUAL_FILTER_SOURCE_UUID = "MFSU";

    @md2("b")
    @xh0
    private boolean enabled;
    private String fullFilterText;

    @md2("l")
    @xh0
    private String lastStatusText;
    private boolean localFileExists;

    @md2("j")
    @xh0
    private long localLastUpdated;

    @md2("h")
    @xh0
    private String localPath;

    @md2("i")
    @xh0
    private long localSize;

    @md2("c")
    @xh0
    private String name;

    @md2("m")
    @xh0
    private int orderId;
    private boolean programmaticChange;

    @md2("g")
    @xh0
    private long sourceLastModified;

    @md2("f")
    @xh0
    private long sourceSize;

    @md2("d")
    @xh0
    private int sourceType;

    @md2("e")
    @xh0
    private String sourceUrl;

    @md2("k")
    @xh0
    private int totalFilterCount;

    @md2("n")
    @xh0
    private boolean trusted;

    @md2("a")
    @xh0
    private String uuid;

    public AdblockerListSource() {
        this.orderId = 0;
        this.programmaticChange = false;
        this.localFileExists = false;
    }

    public AdblockerListSource(String str, int i2) {
        this.programmaticChange = false;
        this.localFileExists = false;
        this.uuid = str;
        this.orderId = i2;
    }

    public String getFullFilterText() {
        return this.fullFilterText;
    }

    public String getLastStatusText() {
        return this.lastStatusText;
    }

    public long getLocalLastUpdated() {
        return this.localLastUpdated;
    }

    public String getLocalPath(boolean z) {
        String str = this.localPath;
        return (str == null || !z) ? str : str.replace("{{internal}}", d43.m4642(d43.f4112, true)).replace("{{external}}", d43.m4642(d43.f4112, false));
    }

    public long getLocalSize() {
        return this.localSize;
    }

    public String getName() {
        return this.name;
    }

    public int getOrderId() {
        return this.orderId;
    }

    public long getSourceLastModified() {
        return this.sourceLastModified;
    }

    public long getSourceSize() {
        return this.sourceSize;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public String getSourceUrl() {
        return this.sourceUrl;
    }

    public int getTotalFilterCount() {
        return this.totalFilterCount;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isLocalFileExists() {
        return this.localFileExists;
    }

    public boolean isOneDMSource() {
        return d43.m4273(this.uuid, d43.f4098);
    }

    public boolean isProgrammaticChange() {
        return this.programmaticChange;
    }

    public boolean isTrusted() {
        return this.trusted;
    }

    public AdblockerListSource setEnabled(boolean z) {
        this.enabled = z;
        return this;
    }

    public void setFullFilterText(String str) {
        this.fullFilterText = str;
    }

    public AdblockerListSource setLastStatusText(String str) {
        this.lastStatusText = str;
        return this;
    }

    public AdblockerListSource setLocalFileExists(boolean z) {
        this.localFileExists = z;
        return this;
    }

    public AdblockerListSource setLocalLastUpdated(long j) {
        this.localLastUpdated = j;
        return this;
    }

    public AdblockerListSource setLocalPath(String str) {
        this.localPath = str;
        return this;
    }

    public AdblockerListSource setLocalSize(long j) {
        this.localSize = j;
        return this;
    }

    public AdblockerListSource setName(String str) {
        this.name = str;
        return this;
    }

    public AdblockerListSource setOrderId(int i2) {
        this.orderId = i2;
        return this;
    }

    public void setProgrammaticChange(boolean z) {
        this.programmaticChange = z;
    }

    public AdblockerListSource setSourceLastModified(long j) {
        this.sourceLastModified = j;
        return this;
    }

    public AdblockerListSource setSourceSize(long j) {
        this.sourceSize = j;
        return this;
    }

    public AdblockerListSource setSourceType(int i2) {
        this.sourceType = i2;
        return this;
    }

    public AdblockerListSource setSourceUrl(String str) {
        this.sourceUrl = str;
        return this;
    }

    public AdblockerListSource setTotalFilterCount(int i2) {
        this.totalFilterCount = i2;
        return this;
    }

    public AdblockerListSource setTrusted(boolean z) {
        this.trusted = z;
        return this;
    }

    public AdblockerListSource setUuidAndLocalPath(String str) {
        this.uuid = str;
        this.localPath = d43.m4567(d43.f4112).m7846(str);
        return this;
    }
}
