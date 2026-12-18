package acr.browser.lightning.constant;

import acr.browser.lightning.view.BookmarksWriter;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.net.Uri;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import i.d43;
import i.f30;
import i.jk;
import i.ox0;
import i.rz0;
import i.vk0;
import i.vs1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class StartPageShortcutStore {
    private static final int MAX_TILES = 40;
    private static final int MAX_TITLE_LENGTH = 48;
    private static final int MAX_URL_LENGTH = 2048;
    private static final String PREF_KEY = "start_page_shortcuts";
    private static final String TILE_ICON_DIRECTORY = "start_page_tile_icons";
    private static final String TILE_ICON_DRAFT_DIRECTORY = "tile_icon_drafts";
    private static final int TILE_ICON_SIZE_DP = 44;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Tile {
        private final String iconRevision;
        private final String id;
        private final String title;
        private final String url;

        public /* synthetic */ Tile(int i2, String str, String str2, String str3, String str4) {
            this(str, str2, str3, str4);
        }

        private Tile(String str, String str2, String str3, String str4) {
            this.id = str;
            this.title = str2;
            this.url = str3;
            this.iconRevision = str4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Tile withIconRevision(String str) {
            return new Tile(this.id, this.title, this.url, str);
        }

        public String getIconRevision() {
            return this.iconRevision;
        }

        public String getId() {
            return this.id;
        }

        public String getTitle() {
            return this.title;
        }

        public String getUrl() {
            return this.url;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class TileIconDraft {
        private final String circleIconUrl;
        private final String revision;
        private final String squareIconUrl;

        private TileIconDraft(String str, String str2, String str3) {
            this.revision = str;
            this.squareIconUrl = str2;
            this.circleIconUrl = str3;
        }

        public /* synthetic */ TileIconDraft(String str, String str2, String str3, int i2) {
            this(str, str2, str3);
        }

        public String getCircleIconUrl() {
            return this.circleIconUrl;
        }

        public String getRevision() {
            return this.revision;
        }

        public String getSquareIconUrl() {
            return this.squareIconUrl;
        }
    }

    private StartPageShortcutStore() {
    }

    public static synchronized void addTile(Context context, String str, String str2) {
        synchronized (StartPageShortcutStore.class) {
            Tile readTile = readTile("", str, str2, "");
            List<Tile> tiles = getTiles(context);
            String urlDuplicateKey = getUrlDuplicateKey(readTile.getUrl());
            Iterator<Tile> it = tiles.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (getUrlDuplicateKey(it.next().getUrl()).equals(urlDuplicateKey)) {
                        break;
                    }
                } else {
                    if (tiles.size() >= 40) {
                        throw new IllegalArgumentException(context.getString(R.string.start_page_shortcut_limit, 40));
                    }
                    tiles.add(readTile);
                    persistTiles(context, tiles);
                }
            }
        }
    }

    private static void addTileIfUnique(List<Tile> list, Set<String> set, Tile tile) {
        String urlDuplicateKey = getUrlDuplicateKey(tile.getUrl());
        if (TextUtils.isEmpty(urlDuplicateKey) || !set.add(urlDuplicateKey)) {
            return;
        }
        list.add(tile);
    }

    public static void cacheMissingFavicons(Context context, AtomicBoolean atomicBoolean) {
        try {
            File cacheDir = context.getCacheDir();
            for (Tile tile : getTiles(context)) {
                if (atomicBoolean.get() || Thread.currentThread().isInterrupted()) {
                    return;
                }
                String m4687 = d43.m4687(tile.getUrl(), false, false);
                if (!hasCustomIcon(getTileIconFile(context, tile))) {
                    if (!new File(cacheDir, "b_" + m4687.hashCode() + ".png").exists()) {
                        rz0.m8943(context, m4687, d43.m4567(context).m7973(), null);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void cleanupDraftCacheDirectory(Context context) {
        File[] listFiles = getTileIconDraftDirectory(context).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (file != null && file.isFile()) {
                    d43.m4409(file);
                }
            }
        }
    }

    private static void cleanupTileIconDrafts(Context context, String str, String str2) {
        File[] listFiles = getTileIconDraftDirectory(context).listFiles();
        if (listFiles != null) {
            String m9757 = vs1.m9757(new StringBuilder(), getTileIconDraftFilePrefix(str), "-");
            String m5296 = f30.m5296(m9757, str2, "-");
            int length = listFiles.length;
            for (int i2 = 0; i2 < length; i2++) {
                File file = listFiles[i2];
                String name = file == null ? "" : file.getName();
                if (file != null && file.isFile() && name.startsWith(m9757) && name.endsWith(".png") && !name.startsWith(m5296)) {
                    d43.m4409(file);
                }
            }
        }
    }

    public static void cleanupUnusedTileIcons(Context context) {
        String str = d43.m4567(context).f11167;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    if (optJSONObject == null || TextUtils.isEmpty(optJSONObject.optString("i", ""))) {
                        return;
                    }
                    arrayList.add(readStorageTile(optJSONObject));
                }
            } catch (IllegalArgumentException | JSONException unused) {
                return;
            }
        }
        cleanupUnusedTileIcons(context, arrayList);
    }

    private static void cleanupUnusedTileIcons(Context context, List<Tile> list) {
        File[] listFiles = ensureTileIconDirectory(context).listFiles();
        if (listFiles == null || (listFiles.length) == 0) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<Tile> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(getTileIconFileName(it.next().getUrl()));
        }
        for (File file : listFiles) {
            if (file != null && file.isFile() && !hashSet.contains(file.getName())) {
                d43.m4409(file);
            }
        }
    }

    private static void copyRequired(File file, File file2) {
        String str;
        if (!file.isFile() || file.length() <= 0) {
            str = "Tile icon source is missing";
        } else {
            try {
                d43.m4375(file, file2);
                if (file2.isFile() && file2.length() > 0) {
                    return;
                }
                d43.m4409(file2);
                str = "Copied tile icon is empty";
            } catch (Exception e) {
                d43.m4409(file2);
                throw new IOException("Unable to copy tile icon", e);
            }
        }
        vk0.m9708(str);
    }

    private static Bitmap createCircleIcon(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint(7);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
            float width = bitmap.getWidth() / 2.0f;
            canvas.drawCircle(width, width, width, paint);
            return createBitmap;
        } catch (RuntimeException e) {
            createBitmap.recycle();
            throw e;
        }
    }

    private static Bitmap createSquareCroppedIcon(Bitmap bitmap, int i2) {
        float min = i2 / Math.min(r0, r1);
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.max(i2, Math.round(bitmap.getWidth() * min)), Math.max(i2, Math.round(bitmap.getHeight() * min)), true);
        try {
            Bitmap createBitmap = Bitmap.createBitmap(createScaledBitmap, (createScaledBitmap.getWidth() - i2) / 2, (createScaledBitmap.getHeight() - i2) / 2, i2, i2);
            if (createScaledBitmap != bitmap && createScaledBitmap != createBitmap && !createScaledBitmap.isRecycled()) {
                createScaledBitmap.recycle();
            }
            return createBitmap;
        } catch (Throwable th) {
            if (createScaledBitmap != bitmap && createScaledBitmap != null && !createScaledBitmap.isRecycled()) {
                createScaledBitmap.recycle();
            }
            throw th;
        }
    }

    private static Bitmap decodeTileIcon(Context context, Uri uri, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        Bitmap bitmap = null;
        try {
            BitmapFactory.decodeStream(openInputStream, null, options);
            if (openInputStream != null) {
                openInputStream.close();
            }
            if (options.outWidth <= 0 || options.outHeight <= 0) {
                vk0.m9708("Invalid image");
            } else {
                options.inSampleSize = d43.m4368(options, i2, i2);
                options.inJustDecodeBounds = false;
                openInputStream = context.getContentResolver().openInputStream(uri);
                try {
                    bitmap = BitmapFactory.decodeStream(openInputStream, null, options);
                    if (bitmap == null) {
                        throw new IOException("Invalid image");
                    }
                    if (openInputStream != null) {
                        openInputStream.close();
                    }
                } finally {
                }
            }
            return bitmap;
        } finally {
        }
    }

    private static boolean deleteIfExists(File file) {
        return !file.exists() || file.delete();
    }

    private static void deleteRequired(File file) {
        if (file == null || !file.exists() || file.delete()) {
            return;
        }
        vk0.m9708("Unable to delete tile icon file");
    }

    public static void deleteTileIcon(Context context, String str) {
        Tile findTile;
        if (TextUtils.isEmpty(str) || (findTile = findTile(getTiles(context), str)) == null) {
            return;
        }
        d43.m4409(getTileIconFile(context, findTile));
    }

    public static boolean discardTileIconDraft(Context context, String str, String str2) {
        try {
            String normalizeIconRevision = normalizeIconRevision(str2, true);
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(normalizeIconRevision)) {
                boolean deleteIfExists = deleteIfExists(getTileIconDraftFile(context, str, normalizeIconRevision, false));
                boolean deleteIfExists2 = deleteIfExists(getTileIconDraftFile(context, str, normalizeIconRevision, true));
                if (deleteIfExists && deleteIfExists2) {
                    return true;
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        return false;
    }

    private static File ensureTileIconDirectory(Context context) {
        File publishedTileIconDirectory = getPublishedTileIconDirectory(context);
        if (!publishedTileIconDirectory.isDirectory()) {
            publishedTileIconDirectory.mkdirs();
        }
        return publishedTileIconDirectory;
    }

    private static File ensureTileIconDraftDirectory(Context context) {
        File tileIconDraftDirectory = getTileIconDraftDirectory(context);
        if (tileIconDraftDirectory.isDirectory() || tileIconDraftDirectory.mkdirs()) {
            return tileIconDraftDirectory;
        }
        vk0.m9708("Unable to create tile icon draft directory");
        return null;
    }

    private static Tile findTile(List<Tile> list, String str) {
        int findTileIndex = findTileIndex(list, str);
        if (findTileIndex >= 0) {
            return list.get(findTileIndex);
        }
        return null;
    }

    private static int findTileIndex(List<Tile> list, String str) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (str.equals(list.get(i2).getId())) {
                return i2;
            }
        }
        return -1;
    }

    public static String getDisplayTitleFromUrl(String str) {
        return trimTitle(d43.m4366(d43.m4221(getHostFromUrl(str))));
    }

    private static String getHostFromUrl(String str) {
        String trim = str == null ? "" : str.trim();
        if (TextUtils.isEmpty(trim)) {
            return "";
        }
        String host = Uri.parse(trim).getHost();
        if (TextUtils.isEmpty(host)) {
            host = Uri.parse(d43.m4687(trim, false, false)).getHost();
        }
        return !TextUtils.isEmpty(host) ? trimTitle(host.replaceFirst("(?i)^www\\.", "")) : "";
    }

    public static File getPublishedTileIconDirectory(Context context) {
        return new File(context.getFilesDir(), TILE_ICON_DIRECTORY);
    }

    private static String getTileFaviconUrl(Context context, String str) {
        Uri parse = Uri.parse(d43.m4687(str, false, false));
        String host = parse.getHost();
        if (TextUtils.isEmpty(host) || "file://".startsWith(d43.m4429(parse.getScheme()))) {
            return "";
        }
        File cacheDir = context.getCacheDir();
        String[] strArr = {"b_" + str.hashCode() + ".png", "b_" + parse.toString().hashCode() + ".png", "b_" + host.hashCode() + ".png", host.hashCode() + ".png"};
        for (int i2 = 0; i2 < 4; i2++) {
            File file = new File(cacheDir, strArr[i2]);
            if (file.isFile() && file.length() > 0) {
                return toFileUrl(file);
            }
        }
        return "";
    }

    private static File getTileIconDraftDirectory(Context context) {
        return new File(context.getCacheDir(), TILE_ICON_DRAFT_DIRECTORY);
    }

    private static File getTileIconDraftFile(Context context, String str, String str2, boolean z) {
        StringBuilder sb = new StringBuilder();
        vs1.m9756(sb, getTileIconDraftFilePrefix(str), "-", str2);
        sb.append(z ? "-circle.png" : "-square.png");
        return new File(getTileIconDraftDirectory(context), sb.toString());
    }

    private static String getTileIconDraftFilePrefix(String str) {
        return UUID.nameUUIDFromBytes(str.getBytes(StandardCharsets.UTF_8)).toString();
    }

    private static File getTileIconFile(Context context, Tile tile) {
        return getTileIconFile(context, tile.getUrl());
    }

    private static File getTileIconFile(Context context, String str) {
        return new File(ensureTileIconDirectory(context), getTileIconFileName(str));
    }

    private static String getTileIconFileName(String str) {
        return "tile_" + str.hashCode() + ".png";
    }

    private static String getTileIconUrl(Tile tile, File file, boolean z) {
        if (!z) {
            return "";
        }
        String fileUrl = toFileUrl(file);
        if (TextUtils.isEmpty(tile.getIconRevision())) {
            return fileUrl;
        }
        StringBuilder m5294 = f30.m5294(fileUrl, "?v=");
        m5294.append(tile.getIconRevision());
        return m5294.toString();
    }

    public static List<Tile> getTiles(Context context) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        String str = d43.m4567(context).f11167;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length() && arrayList.size() < 40; i2++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    if (optJSONObject != null) {
                        try {
                            addTileIfUnique(arrayList, hashSet, readStorageTile(optJSONObject));
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                }
            } catch (JSONException unused2) {
            }
        }
        return arrayList;
    }

    public static String getTilesJsonForScript(Context context) {
        return toScriptJson(context, getTiles(context)).replace("<", "\\u003C").replace(">", "\\u003E").replace("&", "\\u0026");
    }

    private static String getUrlDuplicateKey(String str) {
        return d43.m4519(d43.m4275(str), "/");
    }

    private static boolean hasCustomIcon(File file) {
        return file.exists() && file.length() > 0;
    }

    private static String normalizeIconRevision(String str, boolean z) {
        String trim = str == null ? "" : str.trim();
        if (TextUtils.isEmpty(trim)) {
            return "";
        }
        try {
            return UUID.fromString(trim).toString();
        } catch (IllegalArgumentException e) {
            if (z) {
                throw new IllegalArgumentException("Invalid tile icon revision", e);
            }
            return "";
        }
    }

    private static List<Tile> parseTiles(String str) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length() && arrayList.size() < 40; i2++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    addTileIfUnique(arrayList, hashSet, readScriptTile(optJSONObject));
                }
            }
        }
        return arrayList;
    }

    private static void persistTiles(Context context, List<Tile> list) {
        d43.m4567(context).m7955(list.isEmpty() ? null : toStorageJson(list));
    }

    private static void preserveExistingIconRevisions(List<Tile> list, List<Tile> list2) {
        Tile findTile;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Tile tile = list.get(i2);
            if (TextUtils.isEmpty(tile.getIconRevision()) && (findTile = findTile(list2, tile.getId())) != null && !TextUtils.isEmpty(findTile.getIconRevision())) {
                list.set(i2, tile.withIconRevision(findTile.getIconRevision()));
            }
        }
    }

    private static File publishFile(File file, File file2) {
        File file3;
        File file4 = new File(file2.getParentFile(), file2.getName() + ".tmp-" + UUID.randomUUID());
        try {
            copyRequired(file, file4);
            if (!file2.exists()) {
                file3 = null;
            } else {
                if (!file2.isFile()) {
                    throw new IOException("Tile icon target is invalid");
                }
                file3 = new File(file2.getParentFile(), file2.getName() + ".previous-" + UUID.randomUUID());
                if (!file2.renameTo(file3)) {
                    throw new IOException("Unable to preserve previous tile icon");
                }
            }
            if (file4.renameTo(file2)) {
                return file3;
            }
            IOException iOException = new IOException("Unable to publish tile icon");
            if (file3 == null) {
                throw iOException;
            }
            if (!file3.exists()) {
                throw iOException;
            }
            if (file3.renameTo(file2)) {
                throw iOException;
            }
            iOException.addSuppressed(new IOException("Unable to restore previous tile icon"));
            throw iOException;
        } finally {
            d43.m4409(file4);
        }
    }

    private static Tile readScriptTile(JSONObject jSONObject) {
        return readTile(jSONObject.optString("id", ""), jSONObject.optString(BookmarksWriter.TITLE, ""), jSONObject.optString("url", ""), normalizeIconRevision(jSONObject.optString("iconRevision", ""), true));
    }

    private static Tile readStorageTile(JSONObject jSONObject) {
        return readTile(jSONObject.optString("i", ""), jSONObject.optString("t", ""), jSONObject.optString("u", ""), normalizeIconRevision(jSONObject.optString("r", ""), false));
    }

    private static Tile readTile(String str, String str2, String str3, String str4) {
        String validateUrl = validateUrl(str3);
        String trimTitle = trimTitle(str2);
        if (TextUtils.isEmpty(str)) {
            str = UUID.randomUUID().toString();
        }
        return new Tile(0, str, trimTitle, validateUrl, str4);
    }

    private static void rollbackPublishedFile(File file, File file2) {
        deleteRequired(file);
        if (file2 == null || !file2.exists() || file2.renameTo(file)) {
            return;
        }
        vk0.m9708("Unable to restore previous tile icon");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d5 A[Catch: IOException | RuntimeException -> 0x0103, TryCatch #1 {IOException | RuntimeException -> 0x0103, blocks: (B:27:0x00d0, B:29:0x00d5, B:31:0x00db, B:33:0x00e0, B:35:0x00e6, B:38:0x00ed, B:40:0x00f3), top: B:26:0x00d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e0 A[Catch: IOException | RuntimeException -> 0x0103, TryCatch #1 {IOException | RuntimeException -> 0x0103, blocks: (B:27:0x00d0, B:29:0x00d5, B:31:0x00db, B:33:0x00e0, B:35:0x00e6, B:38:0x00ed, B:40:0x00f3), top: B:26:0x00d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00eb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object, java.io.File] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void saveTileEdit(Context context, String str, String str2, String str3, boolean z, boolean z2) {
        String str4;
        Throwable th;
        File file;
        File file2;
        File publishFile;
        File file3;
        File file4;
        File file5;
        File file6;
        if (TextUtils.isEmpty(str2)) {
            str4 = "Missing tile id";
        } else {
            boolean z3 = true;
            String normalizeIconRevision = normalizeIconRevision(str3, true);
            if (!z2 || TextUtils.isEmpty(normalizeIconRevision)) {
                List<Tile> tiles = getTiles(context);
                List<Tile> parseTiles = parseTiles(str);
                preserveExistingIconRevisions(parseTiles, tiles);
                ?? findTileIndex = findTileIndex(parseTiles, str2);
                if (findTileIndex >= 0) {
                    Tile findTile = findTile(tiles, str2);
                    Tile tile = parseTiles.get(findTileIndex);
                    ox0 m4567 = d43.m4567(context);
                    String str5 = m4567.f11167;
                    File file7 = null;
                    boolean z4 = false;
                    try {
                        try {
                            if (TextUtils.isEmpty(normalizeIconRevision)) {
                                if (z2) {
                                    parseTiles.set(findTileIndex, tile.withIconRevision(""));
                                    if (findTile != null) {
                                        file2 = getTileIconFile(context, findTile);
                                        file3 = null;
                                        file4 = file2;
                                        file5 = null;
                                        z3 = false;
                                        findTileIndex = file3;
                                    }
                                    file2 = null;
                                    file3 = null;
                                    file4 = file2;
                                    file5 = null;
                                    z3 = false;
                                    findTileIndex = file3;
                                } else {
                                    if (findTile != null && !TextUtils.isEmpty(findTile.getIconRevision())) {
                                        File tileIconFile = getTileIconFile(context, findTile);
                                        File tileIconFile2 = getTileIconFile(context, tile);
                                        if (tileIconFile.equals(tileIconFile2) || !tileIconFile.isFile()) {
                                            file2 = null;
                                            file3 = tileIconFile2;
                                            file4 = file2;
                                            file5 = null;
                                            z3 = false;
                                            findTileIndex = file3;
                                        } else {
                                            publishFile = publishFile(tileIconFile, tileIconFile2);
                                            file6 = tileIconFile;
                                            findTileIndex = tileIconFile2;
                                            file7 = publishFile;
                                            file4 = null;
                                            file5 = file6;
                                            findTileIndex = findTileIndex;
                                        }
                                    }
                                    file2 = null;
                                    file3 = null;
                                    file4 = file2;
                                    file5 = null;
                                    z3 = false;
                                    findTileIndex = file3;
                                }
                                persistTiles(context, parseTiles);
                                if (file7 != null) {
                                }
                                if (file5 != null) {
                                }
                                if (z2) {
                                }
                                cleanupUnusedTileIcons(context, parseTiles);
                                if (TextUtils.isEmpty(normalizeIconRevision)) {
                                }
                            } else {
                                File tileIconDraftFile = getTileIconDraftFile(context, str2, normalizeIconRevision, z);
                                if (!tileIconDraftFile.isFile() || tileIconDraftFile.length() <= 0) {
                                    throw new IOException("Tile icon draft is missing");
                                }
                                Tile withIconRevision = tile.withIconRevision(normalizeIconRevision);
                                parseTiles.set(findTileIndex, withIconRevision);
                                findTileIndex = getTileIconFile(context, withIconRevision);
                                publishFile = publishFile(tileIconDraftFile, findTileIndex);
                                if (findTile != null) {
                                    try {
                                        ?? tileIconFile3 = getTileIconFile(context, findTile);
                                        z4 = tileIconFile3.equals(findTileIndex);
                                        file6 = tileIconFile3;
                                        findTileIndex = findTileIndex;
                                        if (z4) {
                                            file6 = null;
                                            findTileIndex = findTileIndex;
                                        }
                                        file7 = publishFile;
                                        file4 = null;
                                        file5 = file6;
                                        findTileIndex = findTileIndex;
                                        try {
                                            persistTiles(context, parseTiles);
                                            if (file7 != null && file7.exists()) {
                                                deleteRequired(file7);
                                            }
                                            if (file5 != null && file5.isFile()) {
                                                deleteRequired(file5);
                                            }
                                            if (z2 && file4 != null && file4.isFile()) {
                                                deleteRequired(file4);
                                            }
                                            cleanupUnusedTileIcons(context, parseTiles);
                                            if (TextUtils.isEmpty(normalizeIconRevision)) {
                                                return;
                                            }
                                            discardTileIconDraft(context, str2, normalizeIconRevision);
                                            return;
                                        } catch (IOException | RuntimeException e) {
                                            e = e;
                                            th = e;
                                            z4 = z3;
                                            file = file7;
                                            file7 = findTileIndex;
                                            if (z4 && file7 != null) {
                                                try {
                                                    rollbackPublishedFile(file7, file);
                                                } catch (IOException e2) {
                                                    th.addSuppressed(e2);
                                                }
                                            }
                                            try {
                                                m4567.m7955(str5);
                                                throw th;
                                            } catch (RuntimeException e3) {
                                                th.addSuppressed(e3);
                                                throw th;
                                            }
                                        }
                                    } catch (IOException | RuntimeException e4) {
                                        e = e4;
                                        file7 = publishFile;
                                        th = e;
                                        z4 = z3;
                                        file = file7;
                                        file7 = findTileIndex;
                                        if (z4) {
                                            rollbackPublishedFile(file7, file);
                                        }
                                        m4567.m7955(str5);
                                        throw th;
                                    }
                                }
                                file5 = null;
                                file7 = publishFile;
                                file4 = null;
                                findTileIndex = findTileIndex;
                                persistTiles(context, parseTiles);
                                if (file7 != null) {
                                    deleteRequired(file7);
                                }
                                if (file5 != null) {
                                    deleteRequired(file5);
                                }
                                if (z2) {
                                    deleteRequired(file4);
                                }
                                cleanupUnusedTileIcons(context, parseTiles);
                                if (TextUtils.isEmpty(normalizeIconRevision)) {
                                }
                            }
                        } catch (IOException | RuntimeException e5) {
                            e = e5;
                            z3 = z4;
                        }
                    } catch (IOException | RuntimeException e6) {
                        th = e6;
                        file = null;
                    }
                } else {
                    str4 = "Edited tile is missing";
                }
            } else {
                str4 = "Conflicting tile icon edit";
            }
        }
        jk.m6316(str4);
    }

    public static void saveTiles(Context context, String str) {
        List<Tile> parseTiles = parseTiles(str);
        preserveExistingIconRevisions(parseTiles, getTiles(context));
        persistTiles(context, parseTiles);
        cleanupUnusedTileIcons(context, parseTiles);
    }

    public static TileIconDraft stageTileIcon(Context context, String str, Uri uri) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4 = null;
        if (TextUtils.isEmpty(str)) {
            vk0.m9708("Missing tile id");
            return null;
        }
        ensureTileIconDraftDirectory(context);
        String uuid = UUID.randomUUID().toString();
        int i2 = 0;
        File tileIconDraftFile = getTileIconDraftFile(context, str, uuid, false);
        File tileIconDraftFile2 = getTileIconDraftFile(context, str, uuid, true);
        try {
            int max = Math.max(1, d43.m4435(44.0f));
            bitmap = decodeTileIcon(context, uri, max);
            try {
                bitmap2 = createSquareCroppedIcon(bitmap, max);
            } catch (IOException | RuntimeException e) {
                e = e;
                bitmap2 = null;
            } catch (Throwable th) {
                th = th;
                bitmap2 = null;
            }
            try {
                bitmap4 = createCircleIcon(bitmap2);
                writeTileIcon(tileIconDraftFile, bitmap2);
                writeTileIcon(tileIconDraftFile2, bitmap4);
                cleanupTileIconDrafts(context, str, uuid);
                TileIconDraft tileIconDraft = new TileIconDraft(uuid, toFileUrl(tileIconDraftFile), toFileUrl(tileIconDraftFile2), i2);
                if (bitmap4 != null && !bitmap4.isRecycled()) {
                    bitmap4.recycle();
                }
                if (bitmap2 != null && bitmap2 != bitmap && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return tileIconDraft;
            } catch (IOException | RuntimeException e2) {
                e = e2;
                bitmap3 = bitmap4;
                bitmap4 = bitmap;
                try {
                    d43.m4409(tileIconDraftFile);
                    d43.m4409(tileIconDraftFile2);
                    if (e instanceof RuntimeException) {
                        throw new IOException(e);
                    }
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    bitmap = bitmap4;
                    bitmap4 = bitmap3;
                    if (bitmap4 != null && !bitmap4.isRecycled()) {
                        bitmap4.recycle();
                    }
                    if (bitmap2 != null && bitmap2 != bitmap && !bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (bitmap4 != null) {
                    bitmap4.recycle();
                }
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
                throw th;
            }
        } catch (IOException | RuntimeException e3) {
            e = e3;
            bitmap3 = null;
            bitmap2 = null;
        } catch (Throwable th4) {
            th = th4;
            bitmap = null;
            bitmap2 = null;
        }
    }

    private static String toFileUrl(File file) {
        return f30.m5293(file, new StringBuilder("file://"));
    }

    private static String toScriptJson(Context context, List<Tile> list) {
        JSONArray jSONArray = new JSONArray();
        for (Tile tile : list) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", tile.getId());
                jSONObject.put(BookmarksWriter.TITLE, tile.getTitle());
                jSONObject.put("url", tile.getUrl());
                jSONObject.put("iconRevision", tile.getIconRevision());
                File tileIconFile = getTileIconFile(context, tile);
                boolean hasCustomIcon = hasCustomIcon(tileIconFile);
                jSONObject.put("hasCustomIcon", hasCustomIcon);
                jSONObject.put("iconUrl", getTileIconUrl(tile, tileIconFile, hasCustomIcon));
                jSONObject.put("faviconUrl", getTileFaviconUrl(context, tile.getUrl()));
                jSONArray.put(jSONObject);
            } catch (JSONException unused) {
            }
        }
        return jSONArray.toString();
    }

    private static String toStorageJson(List<Tile> list) {
        JSONArray jSONArray = new JSONArray();
        for (Tile tile : list) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("i", tile.getId());
                jSONObject.put("t", tile.getTitle());
                jSONObject.put("u", tile.getUrl());
                if (!TextUtils.isEmpty(tile.getIconRevision())) {
                    jSONObject.put("r", tile.getIconRevision());
                }
                jSONArray.put(jSONObject);
            } catch (JSONException unused) {
            }
        }
        return jSONArray.toString();
    }

    private static String trimTitle(String str) {
        if (str == null) {
            return "";
        }
        String replaceAll = str.trim().replaceAll("\\s+", " ");
        return replaceAll.length() > 48 ? replaceAll.substring(0, 48).trim() : replaceAll;
    }

    private static String validateUrl(String str) {
        String trim = str == null ? "" : str.trim();
        if (!TextUtils.isEmpty(trim) && trim.length() <= 2048 && d43.m4277(trim)) {
            return trim;
        }
        jk.m6316("invalid url");
        return null;
    }

    private static void writeTileIcon(File file, Bitmap bitmap) {
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th) {
            th = th;
            fileOutputStream = null;
        }
        try {
            if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                throw new IOException("Unable to save tile icon");
            }
            fileOutputStream.flush();
            d43.m4387(fileOutputStream);
        } catch (Throwable th2) {
            th = th2;
            d43.m4387(fileOutputStream);
            throw th;
        }
    }
}
