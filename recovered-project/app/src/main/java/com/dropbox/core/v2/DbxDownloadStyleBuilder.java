package com.dropbox.core.v2;

import com.dropbox.core.DbxDownloader;
import com.dropbox.core.http.HttpRequestor;
import i.jk;
import i.zw1;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class DbxDownloadStyleBuilder<R> {
    private Long start = null;
    private Long length = null;

    public R download(OutputStream outputStream) {
        return start().download(outputStream);
    }

    public List<HttpRequestor.Header> getHeaders() {
        if (this.start == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Long l = this.start;
        l.getClass();
        String format = String.format("bytes=%d-", l);
        if (this.length != null) {
            StringBuilder m10436 = zw1.m10436(format);
            m10436.append(Long.toString((this.length.longValue() + this.start.longValue()) - 1));
            format = m10436.toString();
        }
        arrayList.add(new HttpRequestor.Header("Range", format));
        return arrayList;
    }

    public DbxDownloadStyleBuilder<R> range(long j) {
        if (j < 0) {
            jk.m6316("start must be non-negative");
            return null;
        }
        this.start = Long.valueOf(j);
        this.length = null;
        return this;
    }

    public DbxDownloadStyleBuilder<R> range(long j, long j2) {
        String str;
        if (j < 0) {
            str = "start must be non-negative";
        } else {
            if (j2 >= 1) {
                this.start = Long.valueOf(j);
                this.length = Long.valueOf(j2);
                return this;
            }
            str = "length must be positive";
        }
        jk.m6316(str);
        return null;
    }

    public abstract DbxDownloader<R> start();
}
