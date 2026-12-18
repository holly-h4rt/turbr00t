package com.aspsine.multithreaddownload;

import acr.browser.lightning.view.BookmarksWriter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import i.d43;
import i.lx0;
import i.md2;
import i.xh0;
import java.io.File;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class WebArchive {
    private Bitmap iconBitmap;

    @md2("icon_path")
    @xh0
    private String icon_path;

    @md2("id")
    @xh0
    private int id;

    @md2("path")
    @xh0
    private String path;

    @md2("saved")
    @xh0
    private long saved;

    @md2(BookmarksWriter.TITLE)
    @xh0
    private String title;

    @md2("url")
    @xh0
    private String url;

    @md2("uuid")
    @xh0
    private String uuid;

    public WebArchive() {
        this.icon_path = "";
    }

    public WebArchive(String str, int i2, long j, String str2, String str3, String str4, String str5) {
        this.icon_path = "";
        this.uuid = str;
        this.id = i2;
        this.saved = j <= 0 ? System.currentTimeMillis() : j;
        this.url = str2;
        this.title = str3;
        this.path = str4;
        this.icon_path = str5;
        this.iconBitmap = null;
    }

    public WebArchive(String str, int i2, String str2, String str3, String str4, String str5) {
        this.icon_path = "";
        this.uuid = str;
        this.id = i2;
        this.saved = System.currentTimeMillis();
        this.url = str2;
        this.title = str3;
        this.path = str4;
        this.icon_path = str5;
        this.iconBitmap = null;
    }

    public WebArchive(String str, String str2, String str3, String str4, String str5) {
        this.icon_path = "";
        this.uuid = str;
        this.id = 0;
        this.saved = System.currentTimeMillis();
        this.url = str2;
        this.title = str3;
        this.path = str4;
        this.icon_path = str5;
        this.iconBitmap = null;
    }

    public void decodeIcon() {
        Bitmap bitmap;
        if (this.iconBitmap == null) {
            try {
                if (d43.m4749(this.icon_path)) {
                    return;
                }
                lx0 lx0Var = new lx0(this.icon_path);
                if (lx0Var.m7014()) {
                    File file = lx0Var.f9191;
                    if (file.exists()) {
                        bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
                        this.iconBitmap = bitmap;
                    }
                    bitmap = null;
                    this.iconBitmap = bitmap;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public String getDisplay() {
        return d43.m4749(this.title) ? this.url : this.title;
    }

    public Bitmap getIconBitmap() {
        return this.iconBitmap;
    }

    public String getIcon_path() {
        return this.icon_path;
    }

    public int getId() {
        return this.id;
    }

    public String getPath() {
        return this.path;
    }

    public long getSaved() {
        return this.saved;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setIcon_path(String str) {
        this.icon_path = str;
        this.iconBitmap = null;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setSaved(long j) {
        this.saved = j;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }
}
