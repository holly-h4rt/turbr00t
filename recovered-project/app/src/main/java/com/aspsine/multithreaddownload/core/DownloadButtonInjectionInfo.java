package com.aspsine.multithreaddownload.core;

import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DownloadButtonInjectionInfo {

    @md2("disable_def_av_capture")
    @xh0
    private int disableDefaultAVCapture;

    @md2("domain")
    @xh0
    private String domain;

    @md2("match_condition")
    @xh0
    private String matchCondition;

    @md2("script")
    @xh0
    private String script;

    @md2("script_id")
    @xh0
    private int scriptId;

    @md2("url")
    @xh0
    private String url;

    public int getDisableDefaultAVCapture() {
        return this.disableDefaultAVCapture;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getMatchCondition() {
        return this.matchCondition;
    }

    public String getScript() {
        return this.script;
    }

    public int getScriptId() {
        return this.scriptId;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isDisableDefaultAVCapture() {
        return this.disableDefaultAVCapture == 1;
    }

    public void setDisableDefaultAVCapture(int i2) {
        this.disableDefaultAVCapture = i2;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setMatchCondition(String str) {
        this.matchCondition = str;
    }

    public void setScript(String str) {
        this.script = str;
    }

    public void setScriptId(int i2) {
        this.scriptId = i2;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
