package acr.browser.lightning.constant;

import acr.browser.lightning.constant.StartPageClipboardImageProvider;
import android.content.ClipDescription;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import i.d43;
import i.jk;
import i.p7;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class StartPageClipboardImageProvider extends ContentProvider {
    private static final String AUTHORITY_SUFFIX = ".startpageclipboard";
    private static final String CACHE_DIR_NAME = "start_page_clipboard";
    private static final ConcurrentHashMap<String, Entry> ENTRIES = new ConcurrentHashMap<>();

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Entry {
        final File file;
        final String fileName;
        final String id;
        final String mimeType;
        final long size;

        public Entry(String str, String str2, String str3, File file) {
            this.id = str;
            this.fileName = str2;
            this.mimeType = str3;
            this.file = file;
            this.size = Math.max(0L, file.length());
        }
    }

    public static void cleanupCacheDirectory(Context context) {
        File[] listFiles = getCacheDirectory(context.getApplicationContext()).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (file != null && file.isFile()) {
                    d43.m4409(file);
                }
            }
        }
    }

    private static void cleanupEntryAsync(final Entry entry) {
        if (entry == null || entry.file == null) {
            return;
        }
        p7.m8078().m8121(new Runnable() { // from class: acr.browser.lightning.constant.a
            @Override // java.lang.Runnable
            public final void run() {
                StartPageClipboardImageProvider.cleanupEntryNow(StartPageClipboardImageProvider.Entry.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cleanupEntryNow(Entry entry) {
        File file = entry.file;
        if (file != null) {
            d43.m4409(file);
        }
    }

    public static void clear(Uri uri) {
        String id = getId(uri);
        if (TextUtils.isEmpty(id)) {
            return;
        }
        cleanupEntryAsync(ENTRIES.remove(id));
    }

    public static void clearAll() {
        ConcurrentHashMap<String, Entry> concurrentHashMap = ENTRIES;
        ArrayList arrayList = new ArrayList(concurrentHashMap.values());
        concurrentHashMap.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            cleanupEntryAsync((Entry) it.next());
        }
    }

    public static File createCacheFile(Context context, String str) {
        File cacheDirectory = getCacheDirectory(context.getApplicationContext());
        if (cacheDirectory.exists() || cacheDirectory.mkdirs()) {
            return new File(cacheDirectory, str);
        }
        return null;
    }

    private static File getCacheDirectory(Context context) {
        return new File(context.getCacheDir(), CACHE_DIR_NAME);
    }

    private static Entry getEntry(Uri uri) {
        String id = getId(uri);
        if (TextUtils.isEmpty(id)) {
            return null;
        }
        return ENTRIES.get(id);
    }

    private static Entry getEntryOrThrow(Uri uri) {
        Entry entry = getEntry(uri);
        if (entry != null) {
            return entry;
        }
        throw new FileNotFoundException("Clipboard image is no longer available");
    }

    private static String getId(Uri uri) {
        List<String> pathSegments;
        if (uri == null || (pathSegments = uri.getPathSegments()) == null || pathSegments.isEmpty()) {
            return null;
        }
        return pathSegments.get(0);
    }

    public static Uri stageImage(Context context, String str, String str2, File file) {
        if (!file.isFile()) {
            jk.m6316("file is not available");
            return null;
        }
        String uuid = UUID.randomUUID().toString();
        ENTRIES.put(uuid, new Entry(uuid, str, str2, file));
        return new Uri.Builder().scheme("content").authority(context.getPackageName() + AUTHORITY_SUFFIX).appendPath(uuid).appendPath(str).build();
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        String id = getId(uri);
        if (TextUtils.isEmpty(id)) {
            return 0;
        }
        Entry remove = ENTRIES.remove(id);
        cleanupEntryAsync(remove);
        return remove != null ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Entry entry = getEntry(uri);
        if (entry == null) {
            return null;
        }
        return entry.mimeType;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("Insert is not supported");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        if (!str.contains("r")) {
            throw new FileNotFoundException("Unsupported mode");
        }
        Entry entryOrThrow = getEntryOrThrow(uri);
        if (entryOrThrow.file.isFile()) {
            return ParcelFileDescriptor.open(entryOrThrow.file, 268435456);
        }
        throw new FileNotFoundException("Clipboard image file is unavailable");
    }

    @Override // android.content.ContentProvider
    public AssetFileDescriptor openTypedAssetFile(Uri uri, String str, Bundle bundle) {
        if (ClipDescription.compareMimeTypes(getEntryOrThrow(uri).mimeType, str)) {
            return new AssetFileDescriptor(openFile(uri, "r"), 0L, -1L);
        }
        throw new FileNotFoundException("Unsupported MIME type");
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Entry entry = getEntry(uri);
        if (entry == null) {
            return null;
        }
        if (strArr == null) {
            strArr = new String[]{"_display_name", "_size"};
        }
        int length = strArr.length;
        Object[] objArr = new Object[length];
        for (int i2 = 0; i2 < length; i2++) {
            if ("_display_name".equals(strArr[i2])) {
                objArr[i2] = entry.fileName;
            } else if ("_size".equals(strArr[i2])) {
                objArr[i2] = Long.valueOf(entry.size);
            }
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr, 1);
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("Update is not supported");
    }
}
