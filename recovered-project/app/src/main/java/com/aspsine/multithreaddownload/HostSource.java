package com.aspsine.multithreaddownload;

import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class HostSource {

    @md2("id")
    @xh0
    private int id;

    @md2("selection")
    @xh0
    private boolean selection;

    @md2("url")
    @xh0
    private String url;

    public HostSource() {
    }

    public HostSource(int i2, String str, int i3) {
        this.id = i2;
        this.url = str;
        this.selection = i3 > 0;
    }

    public HostSource(int i2, String str, boolean z) {
        this.id = i2;
        this.url = str;
        this.selection = z;
    }

    public int getId() {
        return this.id;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isSelection() {
        return this.selection;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setSelection(boolean z) {
        this.selection = z;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void toggleSelection() {
        this.selection = !this.selection;
    }
}
