package acr.browser.lightning.view;

import acr.browser.lightning.database.BookMarkItem;
import android.system.ErrnoException;
import android.system.Os;
import i.d43;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BookmarksWriter implements Runnable {
    public static final String FILE_BOOKMARKS = "bookmarks.dat";
    public static final String FOLDER = "folder";
    public static final String FOLDER_ORDER = "f_order";
    public static final String KEY_UUID = "k_uuid";
    public static final String MOD_DATE = "mod_date";
    public static final String ORDER = "order";
    public static final String TITLE = "title";
    public static final String URL = "url";
    private final List<BookMarkItem> mBookmarks;
    private File mFilesDir;

    public BookmarksWriter(List<BookMarkItem> list, File file) {
        this.mBookmarks = list;
        this.mFilesDir = file;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            writeOrThrow();
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }

    public void writeOrThrow() {
        File createTempFile = File.createTempFile("bm_", ".dat", this.mFilesDir);
        File file = new File(this.mFilesDir, FILE_BOOKMARKS);
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(createTempFile, false));
            try {
                JSONObject jSONObject = new JSONObject();
                for (BookMarkItem bookMarkItem : this.mBookmarks) {
                    jSONObject.put(KEY_UUID, d43.m4429(bookMarkItem.getUuid(), UUID.randomUUID().toString()));
                    jSONObject.put(TITLE, bookMarkItem.getTitle());
                    jSONObject.put("url", bookMarkItem.getUrl());
                    jSONObject.put(FOLDER, bookMarkItem.getFolder());
                    jSONObject.put(ORDER, bookMarkItem.getOrder());
                    jSONObject.put(FOLDER_ORDER, bookMarkItem.getFolderOrder());
                    jSONObject.put(MOD_DATE, bookMarkItem.getModifiedDate());
                    bufferedWriter.write(jSONObject.toString());
                    bufferedWriter.newLine();
                }
                bufferedWriter.close();
                try {
                    Os.rename(createTempFile.getAbsolutePath(), file.getAbsolutePath());
                } catch (ErrnoException e) {
                    throw new IOException("Unable to replace bookmark file", e);
                }
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | Error | RuntimeException | JSONException e2) {
            if (createTempFile.exists() && !createTempFile.delete()) {
                e2.addSuppressed(new IOException("Unable to remove temporary bookmark file"));
            }
            throw e2;
        }
    }
}
