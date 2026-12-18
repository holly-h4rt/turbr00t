package acr.browser.lightning.view;

import i.u02;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import java.util.function.BooleanSupplier;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class DocumentResourceHints {
    private static final long HINT_POLL_NANOS = 20000000;
    static final int MAX_BATCH = 32;
    static final int MAX_URLS = 4096;
    static final int MAX_URL_LENGTH = 4096;
    static final long RESOURCE_HINT_WAIT_MS = 200;
    private final AtomicReference<Document> current = new AtomicReference<>(new Document(-1));

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Document {
        final int generation;
        final Set<Integer> scriptUrls = Collections.newSetFromMap(new ConcurrentHashMap());
        final Set<Integer> stylesheetUrls = Collections.newSetFromMap(new ConcurrentHashMap());
        final AtomicInteger count = new AtomicInteger();

        public Document(int i2) {
            this.generation = i2;
        }
    }

    private static int hashUrl(String str) {
        int indexOf = str.indexOf(35);
        if (indexOf < 0) {
            return str.hashCode();
        }
        int i2 = 0;
        for (int i3 = 0; i3 < indexOf; i3++) {
            i2 = (i2 * 31) + str.charAt(i3);
        }
        return i2;
    }

    private static boolean isHttpUrl(String str) {
        return str != null && str.length() <= 4096 && (str.startsWith("https://") || str.startsWith("http://"));
    }

    public boolean add(int i2, String[] strArr, boolean z) {
        Document document;
        if (i2 < 0 || strArr == null || (strArr.length) > 32) {
            return false;
        }
        loop0: while (true) {
            document = this.current.get();
            int i3 = document.generation;
            if (i2 < i3) {
                return false;
            }
            if (i2 == i3) {
                break;
            }
            Document document2 = new Document(i2);
            AtomicReference<Document> atomicReference = this.current;
            while (!atomicReference.compareAndSet(document, document2)) {
                if (atomicReference.get() != document) {
                    break;
                }
            }
            document = document2;
            break loop0;
        }
        Set<Integer> set = z ? document.stylesheetUrls : document.scriptUrls;
        for (String str : strArr) {
            if (isHttpUrl(str)) {
                int hashUrl = hashUrl(str);
                if (set.contains(Integer.valueOf(hashUrl))) {
                    continue;
                } else {
                    if (document.count.incrementAndGet() > 4096) {
                        document.count.decrementAndGet();
                        return false;
                    }
                    if (!set.add(Integer.valueOf(hashUrl))) {
                        document.count.decrementAndGet();
                    }
                }
            }
        }
        return this.current.get().generation == i2;
    }

    public u02 await(int i2, String str, BooleanSupplier booleanSupplier) {
        if (i2 < 0 || !isHttpUrl(str)) {
            return null;
        }
        long nanoTime = System.nanoTime() + 200000000;
        while (!Thread.currentThread().isInterrupted() && booleanSupplier.getAsBoolean()) {
            u02 u02Var = get(i2, str);
            if (u02Var != null) {
                if (booleanSupplier.getAsBoolean()) {
                    return u02Var;
                }
                return null;
            }
            long nanoTime2 = nanoTime - System.nanoTime();
            if (nanoTime2 <= 0) {
                return null;
            }
            LockSupport.parkNanos(Math.min(nanoTime2, HINT_POLL_NANOS));
        }
        return null;
    }

    public void clear() {
        while (true) {
            Document document = this.current.get();
            AtomicReference<Document> atomicReference = this.current;
            Document document2 = new Document(document.generation);
            while (!atomicReference.compareAndSet(document, document2)) {
                if (atomicReference.get() != document) {
                    break;
                }
            }
            return;
        }
    }

    public u02 get(int i2, String str) {
        Document document = this.current.get();
        if (i2 != document.generation || !isHttpUrl(str)) {
            return null;
        }
        int hashUrl = hashUrl(str);
        boolean contains = document.scriptUrls.contains(Integer.valueOf(hashUrl));
        if (contains == document.stylesheetUrls.contains(Integer.valueOf(hashUrl)) || this.current.get() != document) {
            return null;
        }
        return contains ? u02.script : u02.stylesheet;
    }
}
