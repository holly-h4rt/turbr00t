package com.aspsine.multithreaddownload.core;

import android.text.TextUtils;
import i.d43;
import i.md2;
import i.xh0;
import java.util.Set;
import java.util.TreeSet;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SnifferFilterInfo {

    @md2("a")
    @xh0
    private boolean audio;

    @md2("c")
    @xh0
    private boolean custom;

    @md2("ext")
    @xh0
    private Set<String> extensions;
    private boolean ignore;

    @md2("i")
    @xh0
    private boolean image;

    @md2("max")
    @xh0
    private double maxSize;

    @md2("maxu")
    @xh0
    private String maxSizeUnit;

    @md2("maxt")
    @xh0
    private double maxTime;

    @md2("maxtu")
    @xh0
    private String maxTimeUnit;

    @md2("min")
    @xh0
    private double minSize;

    @md2("minu")
    @xh0
    private String minSizeUnit;

    @md2("mint")
    @xh0
    private double minTime;

    @md2("mintu")
    @xh0
    private String minTimeUnit;
    private boolean saveSettings;
    private String search;

    @md2("e")
    @xh0
    private boolean showExperimental;

    @md2("vn")
    @xh0
    private boolean showVideoWithNoAudio;

    @md2("s")
    @xh0
    private boolean subtitle;

    @md2("v")
    @xh0
    private boolean video;

    public SnifferFilterInfo() {
        this.showExperimental = true;
        this.showVideoWithNoAudio = true;
        this.saveSettings = true;
        this.ignore = false;
    }

    public SnifferFilterInfo(boolean z) {
        this.showExperimental = true;
        this.showVideoWithNoAudio = true;
        this.saveSettings = true;
        this.ignore = z;
    }

    public Set<String> getExtensions() {
        return this.extensions;
    }

    public String getExtensionsStr() {
        Set<String> set = this.extensions;
        return set == null ? "" : TextUtils.join(", ", set);
    }

    public double getMaxSize() {
        return this.maxSize;
    }

    public String getMaxSizeUnit() {
        return this.maxSizeUnit;
    }

    public double getMaxTime() {
        return this.maxTime;
    }

    public String getMaxTimeUnit() {
        return this.maxTimeUnit;
    }

    public double getMinSize() {
        return this.minSize;
    }

    public String getMinSizeUnit() {
        return this.minSizeUnit;
    }

    public double getMinTime() {
        return this.minTime;
    }

    public String getMinTimeUnit() {
        return this.minTimeUnit;
    }

    public String getSearch() {
        return this.search;
    }

    public boolean isAudio() {
        return this.audio;
    }

    public boolean isCustom() {
        return this.custom;
    }

    public boolean isIgnore() {
        return this.ignore;
    }

    public boolean isImage() {
        return this.image;
    }

    public boolean isSaveSettings() {
        return this.saveSettings;
    }

    public boolean isShowExperimental() {
        return this.showExperimental;
    }

    public boolean isShowVideoWithNoAudio() {
        return this.showVideoWithNoAudio;
    }

    public boolean isSubtitle() {
        return this.subtitle;
    }

    public boolean isVideo() {
        return this.video;
    }

    public void setAudio(boolean z) {
        this.audio = z;
    }

    public void setCustom(boolean z) {
        this.custom = z;
    }

    public void setExtensions(String str) {
        if (this.extensions == null) {
            this.extensions = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        }
        d43.m4207(str, this.extensions);
    }

    public void setIgnore(boolean z) {
        this.ignore = z;
    }

    public void setImage(boolean z) {
        this.image = z;
    }

    public void setMaxSize(double d) {
        this.maxSize = d;
    }

    public void setMaxSizeUnit(String str) {
        this.maxSizeUnit = str;
    }

    public void setMaxTime(double d) {
        this.maxTime = d;
    }

    public void setMaxTimeUnit(String str) {
        this.maxTimeUnit = str;
    }

    public void setMinSize(double d) {
        this.minSize = d;
    }

    public void setMinSizeUnit(String str) {
        this.minSizeUnit = str;
    }

    public void setMinTime(double d) {
        this.minTime = d;
    }

    public void setMinTimeUnit(String str) {
        this.minTimeUnit = str;
    }

    public void setSaveSettings(boolean z) {
        this.saveSettings = z;
    }

    public void setSearch(String str) {
        this.search = str;
    }

    public void setShowExperimental(boolean z) {
        this.showExperimental = z;
    }

    public void setShowVideoWithNoAudio(boolean z) {
        this.showVideoWithNoAudio = z;
    }

    public void setSubtitle(boolean z) {
        this.subtitle = z;
    }

    public void setVideo(boolean z) {
        this.video = z;
    }
}
