package acr.browser.lightning.constant;

import acr.browser.lightning.utils.FileUtils;
import android.content.Context;
import android.text.TextUtils;
import android.util.AtomicFile;
import com.google.firebase.messaging.Constants;
import i.aq;
import i.rz0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class StartPageNewsStore {
    public static final String FEED_CACHE_PREFIX = "start_page_news_feed_cache_";
    private static final int MAX_CACHE_JSON_LENGTH = 1048576;
    private static final String TAG = "StartPageNewsStore";

    private StartPageNewsStore() {
    }

    public static void blockSource(Context context, String str) {
        rz0.m8951(context, Constants.ScionAnalytics.PARAM_SOURCE, str);
    }

    public static void blockTopic(Context context, String str) {
        rz0.m8951(context, "topic", str);
    }

    public static synchronized void clearFeedCache(Context context, String str, String str2, String str3) {
        synchronized (StartPageNewsStore.class) {
            File[] listFiles = context.getCacheDir().listFiles(new aq(1, getFeedCachePrefix(str, str2, str3)));
            if (listFiles != null) {
                for (File file : listFiles) {
                    if (!file.delete()) {
                        file.exists();
                    }
                }
            }
        }
    }

    public static String filterFeed(Context context, String str) {
        rz0.m9035(context);
        if (rz0.f13219.isEmpty()) {
            return str;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray optJSONArray = jSONObject.optJSONArray("items");
            if (optJSONArray == null || optJSONArray.length() == 0) {
                return str;
            }
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                if (optJSONObject == null || !rz0.m9010(optJSONObject.optString("id"), optJSONObject.optString(Constants.ScionAnalytics.PARAM_SOURCE), optJSONObject.optString("topic"))) {
                    jSONArray.put(optJSONArray.get(i2));
                }
            }
            if (jSONArray.length() == optJSONArray.length()) {
                return str;
            }
            jSONObject.put("items", jSONArray);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x005d, code lost:
    
        if (r4 != null) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized String getCachedFeed(Context context, String str, String str2, String str3, int i2, long j) {
        String str4;
        FileInputStream openRead;
        long lastModified;
        synchronized (StartPageNewsStore.class) {
            File feedCacheFile = getFeedCacheFile(context, str, str2, str3, i2);
            try {
                openRead = new AtomicFile(feedCacheFile).openRead();
                try {
                    lastModified = feedCacheFile.lastModified();
                } catch (Throwable th) {
                    if (openRead != null) {
                        try {
                            openRead.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException | IOException | JSONException unused) {
                str4 = "";
            }
            if (lastModified <= 0 || ((j > 0 && System.currentTimeMillis() - lastModified > j) || feedCacheFile.length() > 4194304)) {
                str4 = "";
            } else {
                String readStringFromFile = FileUtils.readStringFromFile(openRead, StandardCharsets.UTF_8.name());
                if (readStringFromFile.length() > MAX_CACHE_JSON_LENGTH) {
                    str4 = "";
                    if (openRead != null) {
                    }
                } else {
                    JSONObject jSONObject = new JSONObject(readStringFromFile);
                    jSONObject.put("cached", true);
                    str4 = jSONObject.toString();
                    if (openRead != null) {
                    }
                }
            }
            openRead.close();
        }
        return str4;
    }

    public static String getCachedFeed(Context context, String str, String str2, String str3, long j) {
        return getCachedFeed(context, str, str2, str3, 1, j);
    }

    private static File getFeedCacheFile(Context context, String str, String str2, String str3, int i2) {
        return new File(context.getCacheDir(), getFeedCachePrefix(str, str2, str3) + Math.max(1, i2) + ".json");
    }

    private static String getFeedCachePrefix(String str, String str2, String str3) {
        return FEED_CACHE_PREFIX + StartPageSettingsStore.normalizeNewsProvider(str) + "_" + StartPageSettingsStore.normalizeNewsLanguage(str2) + "_" + StartPageSettingsStore.normalizeNewsCountry(str3) + "_p";
    }

    public static void hideArticle(Context context, String str) {
        rz0.m8951(context, "hide", str);
    }

    public static /* synthetic */ boolean lambda$clearFeedCache$0(String str, File file, String str2) {
        return str2.startsWith(str);
    }

    public static synchronized void saveFeedCache(Context context, String str, String str2, String str3, int i2, String str4) {
        synchronized (StartPageNewsStore.class) {
            if (!TextUtils.isEmpty(str4) && str4.length() <= MAX_CACHE_JSON_LENGTH) {
                AtomicFile atomicFile = new AtomicFile(getFeedCacheFile(context, str, str2, str3, i2));
                FileOutputStream fileOutputStream = null;
                try {
                    new JSONObject(str4);
                    fileOutputStream = atomicFile.startWrite();
                    fileOutputStream.write(str4.getBytes(StandardCharsets.UTF_8));
                    atomicFile.finishWrite(fileOutputStream);
                } catch (IOException | JSONException unused) {
                    if (fileOutputStream != null) {
                        atomicFile.failWrite(fileOutputStream);
                    }
                } catch (Throwable th) {
                    if (fileOutputStream != null) {
                        atomicFile.failWrite(fileOutputStream);
                    }
                    throw th;
                }
            }
        }
    }

    public static void saveFeedCache(Context context, String str, String str2, String str3, String str4) {
        saveFeedCache(context, str, str2, str3, 1, str4);
    }
}
