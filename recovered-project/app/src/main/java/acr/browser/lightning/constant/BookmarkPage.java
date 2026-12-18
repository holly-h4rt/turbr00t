package acr.browser.lightning.constant;

import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.utils.ThemeUtils;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.turbr00t.idm.R;
import i.d43;
import i.f30;
import i.rz0;
import i.vs1;
import i.xg0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class BookmarkPage extends xg0 {
    private static final int BOOKMARK_LABEL_WIDTH_OFFSET = 20;
    private static final int DEFAULT_AUTO_BOOKMARK_MIN_WIDTH = 136;
    private static final int DEFAULT_BOOKMARK_ITEM_WIDTH = 150;
    private static final String EMPTY_STATE_END = "</p></div>";
    private static final String EMPTY_STATE_START = "<div class=empty-state><p>";
    private static final String END = "</div></section></main></body></html>";
    public static final String FILENAME = "bookmarks.html";
    private static final String FOLDER_ICON = "folder.png";
    private static final String HEADING_1 = "<!DOCTYPE html><html xmlns=http://www.w3.org/1999/xhtml>\n<head>\n<meta content=en-us http-equiv=Content-Language />\n<meta content='text/html; charset=utf-8' http-equiv=Content-Type />\n<meta name=viewport content='width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no'>\n<title>";
    private static final String HEADING_2 = "</title>\n</head>\n<style>";
    private static final String HEADING_2_1 = ":root{";
    private static final String HEADING_4 = "}*{box-sizing:border-box}html{height:100%;overflow-x:hidden}body.bookmark-page{min-height:100%;min-height:100dvh;margin:0;padding:0;overflow-x:hidden;background:#fff;background:var(--page-bg,#fff);color:var(--text,#1c1b1b);font-family:system-ui,-apple-system,BlinkMacSystemFont,\"Segoe UI\",sans-serif;-webkit-text-size-adjust:100%;-webkit-tap-highlight-color:transparent}.bookmark-wrapper{width:100%;min-height:100%;min-height:100dvh;margin:0 auto;padding:16px 22px 26px;display:flex;align-items:flex-start;justify-content:center}.bookmark-stage{width:min(100%,var(--bookmark-stage-width));margin:0 auto}.bookmark-grid{width:100%;display:grid;grid-template-columns:repeat(auto-fill,var(--bookmark-column));justify-content:center;gap:8px;margin:0;padding:0}.box{-webkit-tap-highlight-color:transparent;position:relative;min-height:48px;width:100%;display:flex;align-items:center;margin:0;padding:7px 9px;background:var(--surface-high);border:1px solid var(--border);border-radius:13px;box-shadow:0 1px 2px rgba(0,0,0,.025),0 8px 18px rgba(0,0,0,.035);color:var(--text);overflow:hidden;transition:transform .14s ease,background .14s ease,border-color .14s ease,box-shadow .14s ease}.box:active{transform:translateY(1px) scale(.99);background:var(--hover-bg)}.box:hover,.box:focus-within{background:var(--surface-high);border-color:rgba(var(--accent-rgb),.24);box-shadow:0 2px 4px rgba(0,0,0,.035),0 10px 22px rgba(0,0,0,.045)}.box a.hit{position:absolute;inset:0;z-index:2}.box-content{display:flex;align-items:center;gap:8px;width:100%;min-width:0}.bookmark-icon{width:24px;height:24px;margin:0;border:0;object-fit:contain;flex:0 0 24px;opacity:.92;filter:saturate(.94)}.bookmark-initial{width:24px;height:24px;flex:0 0 24px;border-radius:999px;background:var(--tile-icon-bg);display:grid;place-items:center;color:var(--tile-icon-fg);font-size:15px;font-weight:760;line-height:1;text-transform:uppercase}.bookmark-text{min-width:0;max-width:min(100%,var(--bookmark-label-width));flex:1;display:flex;flex-direction:column;gap:2px;text-align:left}.box p.ellipses{min-width:0;width:auto;max-width:100%;font-size:13px;font-weight:650;line-height:1.16;white-space:nowrap;overflow:hidden;text-align:left;vertical-align:middle;margin:0;text-overflow:ellipsis;color:var(--text)}.bookmark-meta{display:block;min-width:0;max-width:100%;color:var(--muted);font-size:10.8px;font-weight:520;line-height:1.15;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.empty-state{grid-column:1/-1;min-height:calc(100vh - 42px);width:100%;display:flex;align-items:center;justify-content:center;text-align:center;padding:0}.empty-state p{position:relative;min-height:42px;margin:0;padding:10px 13px 10px 42px;display:flex;align-items:center;color:var(--muted);background:var(--surface);border:1px solid var(--border);border-radius:14px;box-shadow:0 8px 20px rgba(0,0,0,.035);font-size:13px;font-weight:620;line-height:1.24}.empty-state p:before{content:\"\";position:absolute;left:15px;top:50%;width:14px;height:18px;margin-top:-10px;border:1.6px solid var(--icon);border-radius:4px 4px 2px 2px;box-sizing:border-box;opacity:.78}.empty-state p:after{content:\"\";position:absolute;left:19px;top:50%;width:6px;height:6px;margin-top:0;border-left:1.6px solid var(--icon);border-bottom:1.6px solid var(--icon);transform:rotate(-45deg);opacity:.78}@media(max-width:520px){.bookmark-wrapper{padding:12px 18px 24px}.bookmark-grid{gap:7px}.box{min-height:48px;padding:7px 9px}.bookmark-icon,.bookmark-initial{width:24px;height:24px;flex-basis:24px}.box p.ellipses{font-size:13px}.bookmark-meta{font-size:10.7px}}@media(max-width:380px){.bookmark-wrapper{padding:10px 14px 22px}.bookmark-grid{gap:6px}.box{min-height:46px;padding:6px 8px;border-radius:13px}.bookmark-icon,.bookmark-initial{width:22px;height:22px;flex-basis:22px}.box p.ellipses{font-size:12.6px}.bookmark-meta{font-size:10.4px}.empty-state p{font-size:12.8px}}</style>\n<body class=bookmark-page><main id=content class=bookmark-wrapper><section class=bookmark-stage><div class=bookmark-grid>";
    private static final String IMAGE_END = "' alt='' loading=lazy decoding=async width=24 height=24 />";
    private static final String IMAGE_START = "<img class=bookmark-icon src='";
    private static final String INITIAL_END = "</span>";
    private static final String INITIAL_START = "<span class=bookmark-initial>";
    private static final int MIN_BOOKMARK_ITEM_WIDTH = 40;
    private static final String PART1 = "<article class=box><a class=hit href='";
    private static final String PART2 = "'></a>\n<div class=box-content>\n";
    private static final String PART4 = "<div class=bookmark-text><p class=ellipses>";
    private static final String PART4_1 = "</p><small class=bookmark-meta>";
    private static final String PART5 = "</small></div></div></article>";
    private final Application mApp;
    private final Map<File, Boolean> mBookmarkFaviconUsability = new HashMap();
    private final String mBookmarkletLabel;
    private File mCacheDir;
    private final String mEmptyMessage;
    private File mFilesDir;
    private final Bitmap mFolderIcon;
    private final String mFolderLabel;
    private final BookmarkManager mManager;
    private final boolean mReload;
    private final WeakReference<LightningView> mTabReference;
    private final String mTitle;

    public BookmarkPage(LightningView lightningView, Activity activity, BookmarkManager bookmarkManager, boolean z, Boolean bool) {
        boolean z2;
        this.mApp = BrowserApp.get(activity);
        this.mTitle = activity.getString(R.string.action_bookmarks);
        this.mEmptyMessage = activity.getString(R.string.no_bookmark_found);
        this.mFolderLabel = activity.getString(R.string.action_folder);
        this.mBookmarkletLabel = activity.getString(R.string.bookmarklet);
        this.mManager = bookmarkManager;
        this.mReload = z;
        this.mTabReference = new WeakReference<>(lightningView);
        if (bool == null) {
            try {
                if (lightningView.getWebView() != null && rz0.m9014("FORCE_DARK")) {
                    if (rz0.m8973(lightningView.getWebView().getSettings()) == 2) {
                        z2 = true;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            z2 = false;
        } else {
            z2 = bool.booleanValue();
        }
        this.mFolderIcon = ThemeUtils.getThemedBitmap(activity, R.drawable.ic_folder, z2, d43.m4567(activity.getApplicationContext()).m7856(null));
    }

    private static void appendBookmarkInitial(StringBuilder sb, String str) {
        sb.append(INITIAL_START);
        sb.append(encodeHtml(str));
        sb.append(INITIAL_END);
    }

    private void appendBookmarkInitialIcon(StringBuilder sb, String str, String str2) {
        appendBookmarkInitial(sb, getBookmarkInitial(str, str2));
    }

    private static void appendBookmarkSizing(StringBuilder sb, int i2) {
        String str;
        sb.append("--bookmark-width:");
        if (i2 >= 40) {
            sb.append(i2);
            sb.append("px;--bookmark-label-width:");
            sb.append(i2 - 20);
            str = "px;--bookmark-column:min(100%,var(--bookmark-width));--bookmark-stage-width:1120px";
        } else {
            sb.append(DEFAULT_BOOKMARK_ITEM_WIDTH);
            sb.append("px;--bookmark-label-width:100%;--bookmark-column:minmax(min(100%,");
            sb.append(DEFAULT_AUTO_BOOKMARK_MIN_WIDTH);
            str = "px),1fr);--bookmark-stage-width:1120px";
        }
        sb.append(str);
    }

    private static void appendIconImage(StringBuilder sb, String str) {
        vs1.m9756(sb, IMAGE_START, str, IMAGE_END);
    }

    private void appendNonFolderBookmarkIcon(StringBuilder sb, BookMarkItem bookMarkItem) {
        String bookmarkIconCachePath = getBookmarkIconCachePath(bookMarkItem.getUrl());
        if (TextUtils.isEmpty(bookmarkIconCachePath)) {
            appendBookmarkInitialIcon(sb, bookMarkItem.getTitle(), bookMarkItem.getUrl());
        } else {
            appendIconImage(sb, bookmarkIconCachePath);
        }
    }

    private void buildBookmarkPage(String str, BookmarkManager bookmarkManager) {
        File file;
        FileWriter fileWriter;
        List<BookMarkItem> list;
        int i2;
        int i3;
        String displayHost;
        List<BookMarkItem> bookmarksCopyFromFolder = bookmarkManager.getBookmarksCopyFromFolder(this.mApp.getApplicationContext(), str, true);
        if (str == null || str.isEmpty()) {
            file = new File(this.mFilesDir, FILENAME);
        } else {
            file = new File(this.mFilesDir, Base64.encodeToString(str.getBytes(), 2).replace("/", "@") + "-bookmarks.html");
        }
        StringBuilder sb = new StringBuilder(vs1.m9757(new StringBuilder(HEADING_1), this.mTitle, HEADING_2));
        sb.append(StartPageTheme.from(this.mApp).cssVariables());
        sb.append(HEADING_2_1);
        appendBookmarkSizing(sb, d43.m4567(this.mApp).f11330);
        sb.append(HEADING_4);
        String str2 = "file://" + this.mCacheDir + "/folder.png";
        if (bookmarksCopyFromFolder.isEmpty()) {
            sb.append(EMPTY_STATE_START);
            sb.append(this.mEmptyMessage);
            sb.append(EMPTY_STATE_END);
        }
        int size = bookmarksCopyFromFolder.size();
        int i4 = 0;
        while (i4 < size) {
            BookMarkItem bookMarkItem = bookmarksCopyFromFolder.get(i4);
            sb.append(PART1);
            if (bookMarkItem.isFolder()) {
                File file2 = this.mFilesDir;
                list = bookmarksCopyFromFolder;
                StringBuilder sb2 = new StringBuilder();
                i2 = size;
                i3 = i4;
                sb2.append(Base64.encodeToString(bookMarkItem.getTitle().getBytes(), 2).replace("/", "@"));
                sb2.append("-bookmarks.html");
                File file3 = new File(file2, sb2.toString());
                sb.append("file://");
                sb.append(file3);
                sb.append(PART2);
                appendIconImage(sb, str2);
                displayHost = this.mFolderLabel;
                buildBookmarkPage(bookMarkItem.getTitle(), bookmarkManager);
            } else {
                list = bookmarksCopyFromFolder;
                i2 = size;
                i3 = i4;
                if (bookMarkItem.isJavaScript()) {
                    sb.append("js://");
                    sb.append(Base64.encodeToString(bookMarkItem.getUrl().getBytes(), 2));
                    sb.append(PART2);
                    appendNonFolderBookmarkIcon(sb, bookMarkItem);
                    displayHost = this.mBookmarkletLabel;
                } else {
                    sb.append(bookMarkItem.getUrl());
                    sb.append(PART2);
                    displayHost = getDisplayHost(safeParseUri(bookMarkItem.getUrl()), bookMarkItem.getUrl());
                    appendNonFolderBookmarkIcon(sb, bookMarkItem);
                }
            }
            sb.append(PART4);
            sb.append(encodeHtml(bookMarkItem.getTitle()));
            sb.append(PART4_1);
            sb.append(encodeHtml(displayHost));
            sb.append(PART5);
            size = i2;
            i4 = i3 + 1;
            bookmarksCopyFromFolder = list;
        }
        sb.append(END);
        FileWriter fileWriter2 = null;
        try {
            try {
                fileWriter = new FileWriter(file, false);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            fileWriter = fileWriter2;
        }
        try {
            fileWriter.write(sb.toString());
            Utils.close(fileWriter);
        } catch (IOException e2) {
            e = e2;
            fileWriter2 = fileWriter;
            e.printStackTrace();
            Utils.close(fileWriter2);
        } catch (Throwable th2) {
            th = th2;
            Utils.close(fileWriter);
            throw th;
        }
    }

    private void cacheDefaultFolderIcon() {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(new File(this.mCacheDir, FOLDER_ICON));
            } catch (FileNotFoundException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            fileOutputStream = fileOutputStream2;
        }
        try {
            this.mFolderIcon.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            this.mFolderIcon.recycle();
            Utils.close(fileOutputStream);
        } catch (FileNotFoundException e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            Utils.close(fileOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            Utils.close(fileOutputStream);
            throw th;
        }
    }

    private static String encodeHtml(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        return TextUtils.htmlEncode(str);
    }

    private String getBookmarkIconCachePath(String str) {
        StringBuilder sb;
        Uri safeParseUri = safeParseUri(str);
        if (safeParseUri == null || TextUtils.isEmpty(safeParseUri.getHost()) || TextUtils.isEmpty(safeParseUri.getScheme()) || "file://".startsWith(safeParseUri.getScheme())) {
            return null;
        }
        File file = new File(this.mCacheDir, "b_" + str.hashCode() + ".png");
        if (isUsableBookmarkFavicon(file)) {
            sb = new StringBuilder("file://");
        } else {
            file = new File(this.mCacheDir, "b_" + safeParseUri.getHost().hashCode() + ".png");
            if (!isUsableBookmarkFavicon(file)) {
                return null;
            }
            sb = new StringBuilder("file://");
        }
        return f30.m5293(file, sb);
    }

    private static String getBookmarkInitial(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = getDisplayHost(safeParseUri(str2), str2);
        }
        if (TextUtils.isEmpty(str)) {
            return "?";
        }
        String trim = str.trim();
        return !trim.isEmpty() ? trim.substring(0, 1).toUpperCase(Locale.ROOT) : "?";
    }

    private static String getDisplayHost(Uri uri, String str) {
        if (uri != null) {
            String host = uri.getHost();
            if (!TextUtils.isEmpty(host)) {
                return host.startsWith("www.") ? host.substring(4) : host;
            }
        }
        return TextUtils.isEmpty(str) ? "" : str;
    }

    private boolean isUsableBookmarkFavicon(File file) {
        Boolean bool = this.mBookmarkFaviconUsability.get(file);
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = file.exists() && file.length() > 0;
        this.mBookmarkFaviconUsability.put(file, Boolean.valueOf(z));
        return z;
    }

    private static Uri safeParseUri(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Uri.parse(str);
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // i.xg0
    public Void doInBackground() {
        this.mCacheDir = this.mApp.getCacheDir();
        this.mFilesDir = this.mApp.getFilesDir();
        cacheDefaultFolderIcon();
        buildBookmarkPage(null, this.mManager);
        return null;
    }

    @Override // i.xg0
    public void onPostExecute(Void r4) {
        LightningView lightningView = this.mTabReference.get();
        if (lightningView != null) {
            File file = new File(this.mFilesDir, FILENAME);
            if (this.mReload) {
                lightningView.reload();
                return;
            }
            lightningView.loadUrl("file://" + file);
        }
    }
}
