package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import i.hb1;
import i.ja0;
import i.vk0;
import java.io.Closeable;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class ImageDownload implements Closeable {
    private static final int MAX_IMAGE_SIZE_BYTES = 1048576;
    private volatile Future<?> future;
    private Task<Bitmap> task;
    private final URL url;

    private ImageDownload(URL url) {
        this.url = url;
    }

    private byte[] blockingDownloadBytes() {
        String str;
        URLConnection openConnection = this.url.openConnection();
        if (openConnection.getContentLength() <= MAX_IMAGE_SIZE_BYTES) {
            InputStream inputStream = openConnection.getInputStream();
            try {
                byte[] byteArray = ByteStreams.toByteArray(ByteStreams.limit(inputStream, 1048577L));
                if (inputStream != null) {
                    inputStream.close();
                }
                if (Log.isLoggable(Constants.TAG, 2)) {
                    int length = byteArray.length;
                    Objects.toString(this.url);
                }
                if (byteArray.length <= MAX_IMAGE_SIZE_BYTES) {
                    return byteArray;
                }
                str = "Image exceeds max size of 1048576";
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } else {
            str = "Content-Length exceeds max size of 1048576";
        }
        vk0.m9708(str);
        return null;
    }

    public static ImageDownload create(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new ImageDownload(new URL(str));
            } catch (MalformedURLException unused) {
            }
        }
        return null;
    }

    public /* synthetic */ void lambda$start$0(TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.setResult(blockingDownload());
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    /* renamed from: ۦۖۢ */
    public static /* synthetic */ void m3213(ImageDownload imageDownload, TaskCompletionSource taskCompletionSource) {
        imageDownload.lambda$start$0(taskCompletionSource);
    }

    public Bitmap blockingDownload() {
        if (Log.isLoggable(Constants.TAG, 4)) {
            Objects.toString(this.url);
        }
        byte[] blockingDownloadBytes = blockingDownloadBytes();
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(blockingDownloadBytes, 0, blockingDownloadBytes.length);
        if (decodeByteArray == null) {
            hb1.m5790(this.url, "Failed to decode image: ");
            return null;
        }
        if (!Log.isLoggable(Constants.TAG, 3)) {
            return decodeByteArray;
        }
        Objects.toString(this.url);
        return decodeByteArray;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.future.cancel(true);
    }

    public Task<Bitmap> getTask() {
        return (Task) Preconditions.checkNotNull(this.task);
    }

    public void start(ExecutorService executorService) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.future = executorService.submit(new ja0(14, this, taskCompletionSource));
        this.task = taskCompletionSource.getTask();
    }
}
