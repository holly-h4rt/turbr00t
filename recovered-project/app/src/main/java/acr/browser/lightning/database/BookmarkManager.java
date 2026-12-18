package acr.browser.lightning.database;

import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.BookmarkSort;
import acr.browser.lightning.view.BookmarksMap;
import acr.browser.lightning.view.BookmarksWriter;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.turbr00t.idm.R;
import i.bi;
import i.cu2;
import i.d43;
import i.e5;
import i.k1;
import i.lx0;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

/* compiled from: RBMods */
@Singleton
/* loaded from: classes.dex */
public class BookmarkManager {
    private static final String BOOKMARK_EXPORT_HTML_PREFIX = "<!DOCTYPE NETSCAPE-Bookmark-file-1>\n<META HTTP-EQUIV=\"Content-Type\" CONTENT=\"text/html; charset=UTF-8\">\n<TITLE>Bookmarks</TITLE>\n<H1>Bookmarks</H1>\n<DL><p>";
    private static final String BOOKMARK_EXPORT_HTML_SUFFIX = "\n</DL><p>";
    private static final String TAG = "BookmarkManager";
    private ExecutorService mBookmarkSaveExecutor;
    private final BookmarksMap mBookmarksMap = new BookmarksMap();
    private String mCurrentFolder = "";
    private File mFilesDir;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class BookmarkInitializer implements Runnable {
        private final Context mContext;

        public BookmarkInitializer(Context context) {
            this.mContext = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (BookmarkManager.this) {
                BookmarkManager.this.mFilesDir = this.mContext.getFilesDir();
                BookmarksMap bookmarksMap = new BookmarksMap();
                BookmarkManager bookmarkManager = BookmarkManager.this;
                if (bookmarkManager.readBookmarks(bookmarkManager.mFilesDir, bookmarksMap)) {
                    new BookmarksWriter(new LinkedList(bookmarksMap.values()), BookmarkManager.this.mFilesDir).run();
                    bookmarksMap.clear();
                    BookmarkManager bookmarkManager2 = BookmarkManager.this;
                    bookmarkManager2.readBookmarks(bookmarkManager2.mFilesDir, bookmarksMap);
                }
                BookmarkManager.this.mBookmarksMap.clear();
                BookmarkManager.this.mBookmarksMap.putAll(bookmarksMap);
            }
        }
    }

    @Inject
    public BookmarkManager(Context context) {
        getBookmarkSaveExecutor().execute(new BookmarkInitializer(context.getApplicationContext()));
    }

    private static void awaitBookmarkWrite(Future<?> future) {
        try {
            future.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw e;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof JSONException) {
                throw ((JSONException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (!(cause instanceof Error)) {
                throw new IOException("Unable to persist restored bookmarks", cause);
            }
            throw ((Error) cause);
        }
    }

    private ExecutorService getBookmarkSaveExecutor() {
        ExecutorService executorService = this.mBookmarkSaveExecutor;
        if (executorService == null || executorService.isShutdown() || this.mBookmarkSaveExecutor.isTerminated()) {
            this.mBookmarkSaveExecutor = Executors.newSingleThreadExecutor();
        }
        return this.mBookmarkSaveExecutor;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        r3 = r3.getElementsByTag("h3");
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        if (r3.size() <= 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        r3 = (org.jsoup.nodes.Element) r3.get(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r3.hasAttr("personal_toolbar_folder") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (r3.attr("personal_toolbar_folder").equalsIgnoreCase("true") != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r3.text();
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        r3 = r3.parent();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r3 == null) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String getFolderName(Element element) {
        while (true) {
            try {
                element = element.parent();
                if (element == null) {
                    break;
                }
                if (element.tagName().equalsIgnoreCase("dl")) {
                    break;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private synchronized List<BookMarkItem> getFolders(Context context, boolean z) {
        ArrayList arrayList;
        BookmarksMap bookmarksMap = this.mBookmarksMap;
        if (bookmarksMap == null || bookmarksMap.size() == 0) {
            arrayList = new ArrayList();
        } else {
            BookmarksMap bookmarksMap2 = new BookmarksMap();
            for (BookMarkItem bookMarkItem : this.mBookmarksMap.values()) {
                String folder = bookMarkItem.getFolder();
                if (!folder.isEmpty() && !bookmarksMap2.containsKey(folder)) {
                    BookMarkItem bookMarkItem2 = new BookMarkItem();
                    bookMarkItem2.setUuid(UUID.randomUUID().toString());
                    bookMarkItem2.setIsFolder(true);
                    bookMarkItem2.setFolderOrder(bookMarkItem.getFolderOrder());
                    bookMarkItem2.setTitle(folder);
                    bookMarkItem2.setImageId(R.drawable.ic_folder);
                    bookMarkItem2.setUrl("folder://" + folder);
                    bookmarksMap2.put(folder, bookMarkItem2);
                }
            }
            arrayList = new ArrayList(bookmarksMap2.values());
            if (z) {
                BookmarkSort.sort(context, arrayList);
            }
        }
        return arrayList;
    }

    private static String getTimeForBookmarkExportHtml(long j) {
        if (j <= 0) {
            j = System.currentTimeMillis();
        } else {
            String valueOf = String.valueOf(j);
            if (valueOf.length() < 12) {
                return valueOf;
            }
        }
        return String.valueOf(j / 1000);
    }

    public static /* synthetic */ void lambda$restoreBookmarks$0() {
    }

    public static /* synthetic */ Object lambda$restoreBookmarks$1(Context context, List list, File file) {
        BookmarkSort.sort(context, list);
        new BookmarksWriter(list, file).writeOrThrow();
        return null;
    }

    public boolean readBookmarks(File file, BookmarksMap bookmarksMap) {
        Throwable th;
        FileInputStream fileInputStream;
        File file2 = new File(file, BookmarksWriter.FILE_BOOKMARKS);
        boolean z = false;
        BufferedReader bufferedReader = null;
        try {
            fileInputStream = (file2.exists() && file2.isFile()) ? new FileInputStream(file2) : null;
            if (fileInputStream != null) {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream));
                    boolean z2 = false;
                    long j = 0;
                    while (true) {
                        try {
                            String readLine = bufferedReader2.readLine();
                            if (readLine == null) {
                                break;
                            }
                            try {
                                JSONObject jSONObject = new JSONObject(readLine);
                                BookMarkItem bookMarkItem = new BookMarkItem();
                                bookMarkItem.setTitle(jSONObject.getString(BookmarksWriter.TITLE));
                                String string = jSONObject.getString("url");
                                String optString = jSONObject.optString(BookmarksWriter.KEY_UUID);
                                if (TextUtils.isEmpty(optString)) {
                                    z2 = true;
                                }
                                bookMarkItem.setUuid(d43.m4429(optString, UUID.randomUUID().toString()));
                                bookMarkItem.setUrl(string);
                                bookMarkItem.setFolder(jSONObject.getString(BookmarksWriter.FOLDER));
                                bookMarkItem.setOrder(jSONObject.getInt(BookmarksWriter.ORDER));
                                bookMarkItem.setFolderOrder(jSONObject.optInt(BookmarksWriter.FOLDER_ORDER));
                                bookMarkItem.setModifiedDate(jSONObject.optLong(BookmarksWriter.MOD_DATE));
                                bookMarkItem.setImageId(R.drawable.ic_bookmark);
                                if (bookMarkItem.getModifiedDate() <= 0) {
                                    bookMarkItem.setModifiedDate(j <= 0 ? System.currentTimeMillis() : 1 + j);
                                }
                                j = bookMarkItem.getModifiedDate();
                                bookmarksMap.put(string, bookMarkItem);
                            } catch (JSONException unused) {
                            }
                        } catch (IOException unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = bufferedReader2;
                            Utils.close(bufferedReader);
                            Utils.close(fileInputStream);
                            throw th;
                        }
                    }
                    z = z2;
                    bufferedReader = bufferedReader2;
                } catch (IOException unused3) {
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (IOException unused4) {
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
        Utils.close(bufferedReader);
        Utils.close(fileInputStream);
        return z;
    }

    /* renamed from: ۦۖ۫ */
    public static /* synthetic */ void m1346() {
        lambda$restoreBookmarks$0();
    }

    public synchronized boolean addBookmark(BookMarkItem bookMarkItem) {
        String url = bookMarkItem.getUrl();
        if (this.mBookmarksMap.containsKey(url)) {
            return false;
        }
        bookMarkItem.setImageId(R.drawable.ic_bookmark);
        this.mBookmarksMap.put(url, bookMarkItem);
        getBookmarkSaveExecutor().execute(new BookmarksWriter(new LinkedList(this.mBookmarksMap.values()), this.mFilesDir));
        return true;
    }

    public synchronized void addBookmarkList(List<BookMarkItem> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                for (BookMarkItem bookMarkItem : list) {
                    String url = bookMarkItem.getUrl();
                    if (!this.mBookmarksMap.containsKey(url)) {
                        bookMarkItem.setImageId(R.drawable.ic_bookmark);
                        this.mBookmarksMap.put(url, bookMarkItem);
                    }
                }
                getBookmarkSaveExecutor().execute(new BookmarksWriter(new LinkedList(this.mBookmarksMap.values()), this.mFilesDir));
            }
        }
    }

    public synchronized void deleteAllBookmarks() {
        this.mBookmarksMap.clear();
        getBookmarkSaveExecutor().execute(new BookmarksWriter(new LinkedList(this.mBookmarksMap.values()), this.mFilesDir));
    }

    public synchronized boolean deleteBookmark(BookMarkItem bookMarkItem) {
        if (bookMarkItem != null) {
            if (!bookMarkItem.isFolder()) {
                this.mBookmarksMap.remove((Object) bookMarkItem.getUrl());
                getBookmarkSaveExecutor().execute(new BookmarksWriter(new LinkedList(this.mBookmarksMap.values()), this.mFilesDir));
                return true;
            }
        }
        return false;
    }

    public synchronized void deleteFolder(String str, boolean z) {
        BookmarksMap bookmarksMap = new BookmarksMap();
        for (BookMarkItem bookMarkItem : this.mBookmarksMap.values()) {
            String url = bookMarkItem.getUrl();
            if (!bookMarkItem.isFolder()) {
                if (bookMarkItem.getFolder().equals(str)) {
                    if (!z) {
                        bookMarkItem.setFolder("");
                    }
                }
                bookmarksMap.put(url, bookMarkItem);
            } else if (!bookMarkItem.getTitle().equals(str)) {
                bookmarksMap.put(url, bookMarkItem);
            }
        }
        this.mBookmarksMap.clear();
        this.mBookmarksMap.putAll(bookmarksMap);
        getBookmarkSaveExecutor().execute(new BookmarksWriter(new LinkedList(this.mBookmarksMap.values()), this.mFilesDir));
    }

    public synchronized void editBookmark(BookMarkItem bookMarkItem, BookMarkItem bookMarkItem2, Activity activity) {
        if (bookMarkItem != null && bookMarkItem2 != null) {
            if (!bookMarkItem.isFolder()) {
                if (bookMarkItem2.getUrl().isEmpty()) {
                    deleteBookmark(bookMarkItem);
                } else {
                    if (bookMarkItem2.getTitle().isEmpty()) {
                        bookMarkItem2.setTitle(activity.getString(R.string.untitled));
                    }
                    String url = bookMarkItem.getUrl();
                    String url2 = bookMarkItem2.getUrl();
                    if (!url.equals(url2)) {
                        this.mBookmarksMap.remove((Object) url);
                    }
                    bookMarkItem2.setImageId(R.drawable.ic_bookmark);
                    this.mBookmarksMap.put(url2, bookMarkItem2);
                    getBookmarkSaveExecutor().execute(new BookmarksWriter(new LinkedList(this.mBookmarksMap.values()), this.mFilesDir));
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [i.cu2, java.lang.Object] */
    public synchronized String exportBookmarks(Activity activity, String str, boolean z, boolean z2) {
        String absolutePath;
        ArrayList arrayList;
        List<BookMarkItem> allBookmarks = getAllBookmarks(activity, true);
        String str2 = z ? ".html" : ".txt";
        lx0 lx0Var = new lx0(str, "BookmarksExport".concat(str2));
        int i2 = 0;
        while (lx0Var.m7014()) {
            i2++;
            lx0Var = new lx0(str, "BookmarksExport-" + i2 + str2);
        }
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(lx0Var.m7025(null)));
            try {
                if (z) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (BookMarkItem bookMarkItem : allBookmarks) {
                        if (!bookMarkItem.isFolder() && (z2 || !bookMarkItem.isJavaScript())) {
                            cu2 cu2Var = (cu2) linkedHashMap.get(bookMarkItem.getFolder());
                            if (cu2Var == null) {
                                String folder = bookMarkItem.getFolder();
                                Long valueOf = Long.valueOf(bookMarkItem.getModifiedDate());
                                Long valueOf2 = Long.valueOf(bookMarkItem.getModifiedDate());
                                ArrayList arrayList2 = new ArrayList();
                                ?? obj = new Object();
                                obj.f3890 = valueOf;
                                obj.f3889 = valueOf2;
                                obj.f3891 = arrayList2;
                                linkedHashMap.put(folder, obj);
                                cu2Var = obj;
                            }
                            if (cu2Var.f3890.longValue() > bookMarkItem.getModifiedDate()) {
                                cu2Var.f3890 = Long.valueOf(bookMarkItem.getModifiedDate());
                            }
                            if (cu2Var.f3889.longValue() < bookMarkItem.getModifiedDate()) {
                                cu2Var.f3889 = Long.valueOf(bookMarkItem.getModifiedDate());
                            }
                            cu2Var.f3891.add(bookMarkItem);
                        }
                    }
                    bufferedWriter2.write(BOOKMARK_EXPORT_HTML_PREFIX);
                    cu2 cu2Var2 = (cu2) linkedHashMap.remove("");
                    if (cu2Var2 != null && (arrayList = cu2Var2.f3891) != null && arrayList.size() > 0) {
                        linkedHashMap.put("", cu2Var2);
                    }
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        if (((String) entry.getKey()).length() > 0) {
                            bufferedWriter2.newLine();
                            bufferedWriter2.write("\t<DT><H3 ADD_DATE=\"");
                            bufferedWriter2.write(getTimeForBookmarkExportHtml(((cu2) entry.getValue()).f3890.longValue()));
                            bufferedWriter2.write("\" LAST_MODIFIED=\"");
                            bufferedWriter2.write(getTimeForBookmarkExportHtml(((cu2) entry.getValue()).f3889.longValue()));
                            bufferedWriter2.write("\">");
                            bufferedWriter2.write(((String) entry.getKey()).replace("<", "&lt;").replace(">", "&gt;"));
                            bufferedWriter2.write("</H3>");
                            bufferedWriter2.newLine();
                            bufferedWriter2.write("\t<DL><p>");
                        }
                        String str3 = ((String) entry.getKey()).length() > 0 ? "\t\t" : "\t";
                        for (BookMarkItem bookMarkItem2 : ((cu2) entry.getValue()).f3891) {
                            bufferedWriter2.newLine();
                            bufferedWriter2.write(str3);
                            bufferedWriter2.write("<DT><A HREF=\"");
                            bufferedWriter2.write(bookMarkItem2.getUrl().replace("\"", "&quot;"));
                            bufferedWriter2.write("\" ADD_DATE=\"");
                            bufferedWriter2.write(getTimeForBookmarkExportHtml(bookMarkItem2.getModifiedDate()));
                            bufferedWriter2.write("\">");
                            bufferedWriter2.write(bookMarkItem2.getTitle().replace("<", "&lt;").replace(">", "&gt;"));
                            bufferedWriter2.write("</A>");
                        }
                        if (((String) entry.getKey()).length() > 0) {
                            bufferedWriter2.newLine();
                            bufferedWriter2.write("\t</DL><p>");
                        }
                    }
                    bufferedWriter2.write(BOOKMARK_EXPORT_HTML_SUFFIX);
                } else {
                    JSONObject jSONObject = new JSONObject();
                    for (BookMarkItem bookMarkItem3 : allBookmarks) {
                        jSONObject.put(BookmarksWriter.KEY_UUID, d43.m4429(bookMarkItem3.getUuid(), UUID.randomUUID().toString()));
                        jSONObject.put(BookmarksWriter.TITLE, bookMarkItem3.getTitle());
                        jSONObject.put("url", bookMarkItem3.getUrl());
                        jSONObject.put(BookmarksWriter.FOLDER, bookMarkItem3.getFolder());
                        jSONObject.put(BookmarksWriter.ORDER, bookMarkItem3.getOrder());
                        jSONObject.put(BookmarksWriter.FOLDER_ORDER, bookMarkItem3.getFolderOrder());
                        jSONObject.put(BookmarksWriter.MOD_DATE, bookMarkItem3.getModifiedDate());
                        bufferedWriter2.write(jSONObject.toString());
                        bufferedWriter2.newLine();
                    }
                }
                absolutePath = lx0Var.f9191.getAbsolutePath();
                d43.m4387(bufferedWriter2);
            } catch (Throwable th) {
                th = th;
                bufferedWriter = bufferedWriter2;
                d43.m4387(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return absolutePath;
    }

    public BookMarkItem findBookmarkForUrl(String str) {
        return this.mBookmarksMap.get((Object) str);
    }

    public synchronized List<BookMarkItem> getAllBookmarks(Context context, boolean z) {
        ArrayList arrayList;
        BookmarksMap bookmarksMap = this.mBookmarksMap;
        if (bookmarksMap == null || bookmarksMap.size() == 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(this.mBookmarksMap.values());
            if (z) {
                BookmarkSort.sort(context, arrayList);
            }
        }
        return arrayList;
    }

    public synchronized List<BookMarkItem> getAllBookmarksForOpeningInBrowser(Context context, String str, boolean z) {
        ArrayList arrayList;
        BookmarksMap bookmarksMap = this.mBookmarksMap;
        if (bookmarksMap == null || bookmarksMap.size() == 0) {
            arrayList = new ArrayList();
        } else {
            if (TextUtils.isEmpty(str)) {
                arrayList = new ArrayList(this.mBookmarksMap.values());
            } else {
                ArrayList arrayList2 = new ArrayList(this.mBookmarksMap.size());
                for (BookMarkItem bookMarkItem : this.mBookmarksMap.values()) {
                    if (bookMarkItem.getFolder().equals(str)) {
                        arrayList2.add(bookMarkItem);
                    }
                }
                arrayList = arrayList2;
            }
            if (z) {
                BookmarkSort.sort(context, arrayList);
            }
        }
        return arrayList;
    }

    public List<BookMarkItem> getAllJavascriptBookmarks(Context context, boolean z) {
        BookmarksMap bookmarksMap = this.mBookmarksMap;
        if (bookmarksMap == null || bookmarksMap.size() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(this.mBookmarksMap.size());
        for (BookMarkItem bookMarkItem : this.mBookmarksMap.values()) {
            if (bookMarkItem.isJavaScript()) {
                arrayList.add(bookMarkItem);
            }
        }
        if (!z) {
            return arrayList;
        }
        BookmarkSort.sort(context, arrayList);
        return arrayList;
    }

    public BookMarkItem getBookmarkByUuid(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                for (BookMarkItem bookMarkItem : this.mBookmarksMap.values()) {
                    if (str.equals(bookMarkItem.getUuid())) {
                        return bookMarkItem;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    public synchronized List<BookMarkItem> getBookmarksCopyFromFolder(Context context, String str, boolean z) {
        ArrayList arrayList;
        arrayList = new ArrayList(1);
        if (str == null || str.isEmpty()) {
            arrayList.addAll(getFolders(context, z));
            str = "";
        }
        for (BookMarkItem bookMarkItem : this.mBookmarksMap.values()) {
            if (bookMarkItem.getFolder().equals(str)) {
                arrayList.add(bookMarkItem);
            }
        }
        if (z) {
            BookmarkSort.sort(context, arrayList);
        }
        return arrayList;
    }

    public synchronized List<BookMarkItem> getBookmarksFromFolder(Context context, String str, boolean z) {
        ArrayList arrayList;
        arrayList = new ArrayList(1);
        if (str == null || str.isEmpty()) {
            arrayList.addAll(getFolders(context, z));
            str = "";
        }
        this.mCurrentFolder = str;
        for (BookMarkItem bookMarkItem : this.mBookmarksMap.values()) {
            if (bookMarkItem.getFolder().equals(str)) {
                arrayList.add(bookMarkItem);
            }
        }
        if (z) {
            BookmarkSort.sort(context, arrayList);
        }
        return arrayList;
    }

    public String getCurrentFolder() {
        return this.mCurrentFolder;
    }

    public synchronized List<String> getFolderTitles() {
        ArrayList arrayList;
        HashSet hashSet = new HashSet();
        Iterator<BookMarkItem> it = this.mBookmarksMap.values().iterator();
        while (it.hasNext()) {
            String folder = it.next().getFolder();
            if (!folder.isEmpty()) {
                hashSet.add(folder);
            }
        }
        arrayList = new ArrayList(hashSet);
        Collections.sort(arrayList, new AlphanumComparator());
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c0 A[Catch: all -> 0x0155, TryCatch #1 {all -> 0x0155, blocks: (B:39:0x00ba, B:41:0x00c0, B:42:0x00ca, B:44:0x00d0, B:46:0x00e6, B:48:0x00ec, B:50:0x00f4, B:52:0x012f, B:55:0x013f, B:56:0x0146, B:59:0x0134, B:64:0x014e, B:66:0x0154), top: B:38:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0154 A[Catch: all -> 0x0155, TRY_LEAVE, TryCatch #1 {all -> 0x0155, blocks: (B:39:0x00ba, B:41:0x00c0, B:42:0x00ca, B:44:0x00d0, B:46:0x00e6, B:48:0x00ec, B:50:0x00f4, B:52:0x012f, B:55:0x013f, B:56:0x0146, B:59:0x0134, B:64:0x014e, B:66:0x0154), top: B:38:0x00ba }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void importBookmarksFromFile(lx0 lx0Var, Activity activity) {
        int i2;
        long j;
        int i3;
        long j2;
        int i4;
        Document parse;
        if (lx0Var != null) {
            ArrayList arrayList = new ArrayList();
            try {
                String m4582 = d43.m4582(lx0Var);
                if (d43.m4749(m4582)) {
                    throw new IOException();
                }
                String[] split = m4582.split("\r?\n");
                long j3 = 0;
                try {
                    long j4 = 0;
                    for (String str : split) {
                        j = 1;
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            BookMarkItem bookMarkItem = new BookMarkItem();
                            i2 = 0;
                            try {
                                i3 = 1;
                                try {
                                    bookMarkItem.setUuid(d43.m4429(jSONObject.optString(BookmarksWriter.KEY_UUID), UUID.randomUUID().toString()));
                                    bookMarkItem.setTitle(jSONObject.getString(BookmarksWriter.TITLE));
                                    bookMarkItem.setUrl(jSONObject.getString("url"));
                                    bookMarkItem.setFolder(jSONObject.getString(BookmarksWriter.FOLDER));
                                    bookMarkItem.setOrder(jSONObject.getInt(BookmarksWriter.ORDER));
                                    bookMarkItem.setFolderOrder(jSONObject.optInt(BookmarksWriter.FOLDER_ORDER));
                                    bookMarkItem.setModifiedDate(jSONObject.optLong(BookmarksWriter.MOD_DATE));
                                    if (bookMarkItem.getModifiedDate() <= 0) {
                                        bookMarkItem.setModifiedDate(j4 <= 0 ? System.currentTimeMillis() : j4 + 1);
                                    }
                                    arrayList.add(bookMarkItem);
                                    j4 = bookMarkItem.getModifiedDate();
                                } catch (JSONException e) {
                                    e = e;
                                    arrayList.clear();
                                    try {
                                        parse = Jsoup.parse(m4582);
                                        if (parse != null) {
                                            Iterator<T> it = parse.getElementsByTag("a").iterator();
                                            while (it.hasNext()) {
                                                Element element = (Element) it.next();
                                                String attr = element.attr("href");
                                                String text = element.text();
                                                if (!d43.m4749(attr) && !d43.m4749(text) && !attr.startsWith("place:")) {
                                                    String folderName = getFolderName(element);
                                                    BookMarkItem bookMarkItem2 = new BookMarkItem();
                                                    bookMarkItem2.setUuid(UUID.randomUUID().toString());
                                                    bookMarkItem2.setUrl(attr);
                                                    bookMarkItem2.setTitle(text);
                                                    bookMarkItem2.setFolder(folderName);
                                                    String attr2 = element.attr("last_modified");
                                                    String attr3 = element.attr("add_date");
                                                    CharSequence[] charSequenceArr = new CharSequence[2];
                                                    charSequenceArr[i2] = attr2;
                                                    charSequenceArr[i3] = attr3;
                                                    String m4429 = d43.m4429(charSequenceArr);
                                                    long m4247 = m4429.length() >= 12 ? d43.m4247(m4429, 0L) : d43.m4247(m4429, 0L) * 1000;
                                                    if (m4247 <= 0) {
                                                        bookMarkItem2.setModifiedDate(System.currentTimeMillis());
                                                    }
                                                    bookMarkItem2.setModifiedDate(m4247);
                                                    arrayList.add(bookMarkItem2);
                                                }
                                            }
                                        }
                                        if (arrayList.size() == 0) {
                                            throw e;
                                        }
                                    } catch (Throwable unused) {
                                        arrayList.clear();
                                        TreeSet treeSet = new TreeSet(new k1(9));
                                        int length = split.length;
                                        int i5 = i2;
                                        long j5 = 0;
                                        while (i5 < length) {
                                            String[] split2 = split[i5].split("\t", -1);
                                            String trim = split2[i2].trim();
                                            if (!d43.m4277(trim) || treeSet.contains(trim)) {
                                                j2 = j3;
                                                i4 = i3;
                                            } else {
                                                treeSet.add(trim);
                                                BookMarkItem bookMarkItem3 = new BookMarkItem();
                                                bookMarkItem3.setUuid(UUID.randomUUID().toString());
                                                j2 = j3;
                                                i4 = i3;
                                                bookMarkItem3.setTitle(split2.length > i4 ? split2[i4].trim() : "");
                                                bookMarkItem3.setUrl(trim);
                                                bookMarkItem3.setFolder(split2.length > 2 ? split2[2].trim() : "");
                                                bookMarkItem3.setModifiedDate(j5 <= j2 ? System.currentTimeMillis() : j5 + j);
                                                arrayList.add(bookMarkItem3);
                                                j5 = bookMarkItem3.getModifiedDate();
                                            }
                                            i5++;
                                            i3 = i4;
                                            j3 = j2;
                                        }
                                    }
                                    addBookmarkList(arrayList);
                                    Utils.showSnackbar(activity, arrayList.size() + " " + activity.getString(R.string.message_import));
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                i3 = 1;
                                arrayList.clear();
                                parse = Jsoup.parse(m4582);
                                if (parse != null) {
                                }
                                if (arrayList.size() == 0) {
                                }
                                addBookmarkList(arrayList);
                                Utils.showSnackbar(activity, arrayList.size() + " " + activity.getString(R.string.message_import));
                            }
                        } catch (JSONException e3) {
                            e = e3;
                            i2 = 0;
                        }
                    }
                } catch (JSONException e4) {
                    e = e4;
                    i2 = 0;
                    j = 1;
                }
                addBookmarkList(arrayList);
                Utils.showSnackbar(activity, arrayList.size() + " " + activity.getString(R.string.message_import));
            } catch (Throwable th) {
                th.printStackTrace();
                Utils.createInformativeDialog(activity, R.string.title_error, R.string.import_bookmark_error);
            }
        }
    }

    public boolean isBookmark(String str) {
        return this.mBookmarksMap.containsKey(str);
    }

    public boolean isRootFolder() {
        return TextUtils.isEmpty(this.mCurrentFolder);
    }

    public synchronized void renameFolder(String str, String str2) {
        if (!str2.isEmpty()) {
            for (BookMarkItem bookMarkItem : this.mBookmarksMap.values()) {
                if (bookMarkItem.getFolder().equals(str)) {
                    bookMarkItem.setFolder(str2);
                } else if (bookMarkItem.isFolder() && bookMarkItem.getTitle().equals(str)) {
                    bookMarkItem.setTitle(str2);
                    bookMarkItem.setUrl("folder://" + str2);
                }
            }
            getBookmarkSaveExecutor().execute(new BookmarksWriter(new LinkedList(this.mBookmarksMap.values()), this.mFilesDir));
        }
    }

    public void restoreBookmarks(Context context, List<BookMarkItem> list) {
        ExecutorService bookmarkSaveExecutor;
        Future<?> submit;
        Future submit2;
        synchronized (this) {
            bookmarkSaveExecutor = getBookmarkSaveExecutor();
            submit = bookmarkSaveExecutor.submit(new e5(2));
        }
        awaitBookmarkWrite(submit);
        synchronized (this) {
            for (BookMarkItem bookMarkItem : list) {
                if (!this.mBookmarksMap.containsKey(bookMarkItem.getUrl())) {
                    bookMarkItem.setImageId(R.drawable.ic_bookmark);
                    this.mBookmarksMap.put(bookMarkItem.getUrl(), bookMarkItem);
                }
            }
            ArrayList arrayList = new ArrayList(this.mBookmarksMap.size());
            Iterator<BookMarkItem> it = this.mBookmarksMap.values().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().copy());
            }
            submit2 = bookmarkSaveExecutor.submit(new bi(context, arrayList, this.mFilesDir, 0));
        }
        awaitBookmarkWrite(submit2);
    }

    public synchronized void updateOrder(List<BookMarkItem> list) {
        boolean z = false;
        for (BookMarkItem bookMarkItem : list) {
            if (!bookMarkItem.isFolder()) {
                BookMarkItem bookMarkItem2 = this.mBookmarksMap.get((Object) bookMarkItem.getUrl());
                if (bookMarkItem2 != null && bookMarkItem2.getOrderId() != bookMarkItem.getOrderId()) {
                    bookMarkItem2.setOrderId(bookMarkItem.getOrderId());
                    z = true;
                }
            } else if (!TextUtils.isEmpty(bookMarkItem.getTitle())) {
                for (BookMarkItem bookMarkItem3 : this.mBookmarksMap.values()) {
                    if (d43.m4273(bookMarkItem3.getFolder(), bookMarkItem.getTitle()) && bookMarkItem3.getFolderOrder() != bookMarkItem.getFolderOrder()) {
                        bookMarkItem3.setFolderOrder(bookMarkItem.getFolderOrder());
                        z = true;
                    }
                }
            }
        }
        if (z) {
            getBookmarkSaveExecutor().execute(new BookmarksWriter(new LinkedList(this.mBookmarksMap.values()), this.mFilesDir));
        }
    }
}
