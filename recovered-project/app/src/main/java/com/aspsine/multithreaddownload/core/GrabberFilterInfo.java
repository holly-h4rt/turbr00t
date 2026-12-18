package com.aspsine.multithreaddownload.core;

import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GrabberFilterInfo {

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

    @md2("sort")
    @xh0
    private int sort;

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

    public int getSort() {
        return this.sort;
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

    public void setSort(int i2) {
        this.sort = i2;
    }
}
