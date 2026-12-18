package com.aspsine.multithreaddownload.util;

import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AdblockerSettingsInfo {

    @md2("a")
    @xh0
    private boolean enableAutoUpdate = false;

    @md2("b")
    @xh0
    private boolean cacheIFrameUrls = true;

    @md2("c")
    @xh0
    private boolean saveRawFilterLines = true;

    @md2("d")
    @xh0
    private boolean useHostEntriesToBlockWebsites = true;

    @md2("e")
    @xh0
    private boolean useCosmeticFilters = true;

    @md2("f")
    @xh0
    private int filterAutoUpdateIntervalInDays = 7;

    @md2("g")
    @xh0
    private int numberOfPartsForDownload = 4;

    @md2("h")
    @xh0
    private boolean useGenericCosmeticFilters = true;

    public int getFilterAutoUpdateIntervalInDays() {
        return this.filterAutoUpdateIntervalInDays;
    }

    public int getNumberOfPartsForDownload() {
        return this.numberOfPartsForDownload;
    }

    public boolean isCacheIFrameUrls() {
        return this.cacheIFrameUrls;
    }

    public boolean isEnableAutoUpdate() {
        return this.enableAutoUpdate;
    }

    public boolean isSaveRawFilterLines() {
        return this.saveRawFilterLines;
    }

    public boolean isUseCosmeticFilters() {
        return this.useCosmeticFilters;
    }

    public boolean isUseGenericCosmeticFilters() {
        return this.useGenericCosmeticFilters;
    }

    public boolean isUseHostEntriesToBlockWebsites() {
        return this.useHostEntriesToBlockWebsites;
    }

    public void setCacheIFrameUrls(boolean z) {
        this.cacheIFrameUrls = z;
    }

    public void setEnableAutoUpdate(boolean z) {
        this.enableAutoUpdate = z;
    }

    public void setFilterAutoUpdateIntervalInDays(int i2) {
        this.filterAutoUpdateIntervalInDays = i2;
    }

    public void setNumberOfPartsForDownload(int i2) {
        this.numberOfPartsForDownload = i2;
    }

    public void setSaveRawFilterLines(boolean z) {
        this.saveRawFilterLines = z;
    }

    public void setUseCosmeticFilters(boolean z) {
        this.useCosmeticFilters = z;
    }

    public void setUseGenericCosmeticFilters(boolean z) {
        this.useGenericCosmeticFilters = z;
    }

    public void setUseHostEntriesToBlockWebsites(boolean z) {
        this.useHostEntriesToBlockWebsites = z;
    }
}
