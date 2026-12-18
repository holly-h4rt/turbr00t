package acr.browser.lightning.search;

import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.utils.FileUtils;
import acr.browser.lightning.utils.Utils;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import i.d43;
import i.w52;
import i.z42;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.helper.HttpConnection;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class BaseSuggestionsTask {
    private static final String DEFAULT_LANGUAGE = "en";
    static final int MAX_RESULTS = 6;
    private static final String TAG = "BaseSuggestionsTask";
    protected static final String UTF8 = "UTF-8";
    private static String sLanguage;
    private final Application mApplication;
    private String mQuery;
    protected final String mSearchSubtitle;
    private static final Pattern charsetPattern = Pattern.compile("charset *= *(.+?)( |\n|\t|,|;|$)");
    private static final long INTERVAL_DAY = 86400000;

    public BaseSuggestionsTask(String str, Application application, String str2) {
        this.mQuery = str;
        this.mApplication = application;
        this.mSearchSubtitle = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private File downloadSuggestionsForQuery(String str, String str2, boolean z, Application application) {
        InputStream inputStream;
        w52 w52Var;
        String queryUrl = getQueryUrl(str, str2);
        File file = new File(application.getCacheDir(), queryUrl.hashCode() + ".sgg");
        if (System.currentTimeMillis() - INTERVAL_DAY >= file.lastModified() && isNetworkConnected(application)) {
            InputStream inputStream2 = null;
            try {
                URL url = new URL(queryUrl);
                z42 z42Var = new z42();
                z42Var.f17139 = url;
                z42Var.m10306("Accept-Encoding", "gzip");
                String m4525 = d43.m4525(this.mApplication);
                if (!d43.m4323(m4525)) {
                    z42Var.m10306("User-agent", m4525);
                }
                z42Var.m10306("Accept-Charset", getEncoding());
                w52Var = d43.m4589(z).mo8060(z42Var.m10313()).execute();
                try {
                    if (w52Var.mo8313() >= 300 || w52Var.mo8313() < 200) {
                        w52Var.mo8313();
                    } else {
                        String str3 = "";
                        try {
                            String header = w52Var.header(HttpConnection.CONTENT_TYPE);
                            if (!d43.m4749(header)) {
                                Matcher matcher = charsetPattern.matcher(header.toLowerCase(Locale.ROOT));
                                if (matcher.find()) {
                                    str3 = matcher.group(1).trim();
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        InputStream mo8306 = w52Var.body().mo8306();
                        if (mo8306 != null) {
                            try {
                                String readStringFromFile = FileUtils.readStringFromFile(mo8306, getEncoding(str3));
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                try {
                                    fileOutputStream.write(readStringFromFile.getBytes(UTF8));
                                    fileOutputStream.flush();
                                    inputStream2 = fileOutputStream;
                                } catch (Throwable unused2) {
                                    inputStream2 = fileOutputStream;
                                    inputStream = inputStream2;
                                    inputStream2 = mo8306;
                                    d43.m4387(inputStream2);
                                    d43.m4387(inputStream);
                                    d43.m4387(w52Var);
                                    return file;
                                }
                            } catch (Throwable unused3) {
                            }
                        }
                        file.setLastModified(System.currentTimeMillis());
                        d43.m4387(mo8306);
                        d43.m4387(inputStream2);
                    }
                } catch (Throwable unused4) {
                    inputStream = inputStream2;
                }
            } catch (Throwable unused5) {
                inputStream = null;
                w52Var = null;
            }
            d43.m4387(w52Var);
        }
        return file;
    }

    private static NetworkInfo getActiveNetworkInfo(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    private static synchronized String getLanguage() {
        String str;
        synchronized (BaseSuggestionsTask.class) {
            String str2 = sLanguage;
            if (str2 == null) {
                str2 = Locale.getDefault().getLanguage();
                sLanguage = str2;
            }
            if (TextUtils.isEmpty(str2)) {
                sLanguage = DEFAULT_LANGUAGE;
            }
            str = sLanguage;
        }
        return str;
    }

    private static boolean isNetworkConnected(Context context) {
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo(context);
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public abstract String getEncoding();

    public String getEncoding(String str) {
        if (!d43.m4749(str)) {
            try {
                return Charset.forName(str) == null ? getEncoding() : str;
            } catch (Throwable unused) {
            }
        }
        return getEncoding();
    }

    public abstract String getQueryUrl(String str, String str2);

    public abstract void parseResults(FileInputStream fileInputStream, List<BookMarkItem> list);

    public List<BookMarkItem> run(boolean z) {
        FileInputStream fileInputStream;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(6);
        try {
            try {
                this.mQuery = URLEncoder.encode(this.mQuery, UTF8);
            } catch (Throwable unused) {
                return arrayList2;
            }
        } catch (UnsupportedEncodingException unused2) {
        }
        File downloadSuggestionsForQuery = downloadSuggestionsForQuery(this.mQuery, getLanguage(), z, this.mApplication);
        if (downloadSuggestionsForQuery.exists()) {
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    fileInputStream = new FileInputStream(downloadSuggestionsForQuery);
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = null;
                }
            } catch (Exception unused3) {
            }
            try {
                parseResults(fileInputStream, arrayList2);
                Utils.close(fileInputStream);
                return arrayList2;
            } catch (Exception unused4) {
                fileInputStream2 = fileInputStream;
                arrayList = new ArrayList(0);
                Utils.close(fileInputStream2);
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                Utils.close(fileInputStream);
                throw th;
            }
        }
        arrayList = new ArrayList(0);
        return arrayList;
    }
}
