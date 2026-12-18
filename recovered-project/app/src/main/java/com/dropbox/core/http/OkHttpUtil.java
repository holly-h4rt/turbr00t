package com.dropbox.core.http;

import i.jk;
import i.jl;
import i.lt2;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes.dex */
final class OkHttpUtil {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PipedStream implements Closeable {
        private static final int BUFFER_SIZE = 5242880;
        private final PipedInputStream in;
        private final PipedOutputStream out;

        public PipedStream() {
            PipedInputStream pipedInputStream = new PipedInputStream(BUFFER_SIZE);
            this.in = pipedInputStream;
            try {
                this.out = new PipedOutputStream(pipedInputStream);
            } catch (IOException unused) {
                jk.m6318("Unable to create piped stream for async upload request.");
                throw null;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            try {
                this.out.close();
            } catch (IOException unused) {
            }
            try {
                this.in.close();
            } catch (IOException unused2) {
            }
        }

        public OutputStream getOutputStream() {
            return this.out;
        }

        public void writeTo(jl jlVar) {
            jlVar.mo3320(lt2.m6904(this.in));
        }
    }

    public static void assertNotSameThreadExecutor(ExecutorService executorService) {
        Thread currentThread = Thread.currentThread();
        try {
            if (currentThread.equals((Thread) executorService.submit(new Callable<Thread>() { // from class: com.dropbox.core.http.OkHttpUtil.1
                @Override // java.util.concurrent.Callable
                public Thread call() {
                    return Thread.currentThread();
                }
            }).get(2L, TimeUnit.MINUTES))) {
                jk.m6316("OkHttp dispatcher uses same-thread executor. This is not supported by the SDK and may result in dead-locks. Please configure your Dispatcher to use an ExecutorService that runs tasks on separate threads.");
            }
        } catch (InterruptedException e) {
            currentThread.interrupt();
            throw new IllegalArgumentException("Unable to verify OkHttp dispatcher executor.", e);
        } catch (Exception e2) {
            throw new IllegalArgumentException("Unable to verify OkHttp dispatcher executor.", e2);
        }
    }
}
