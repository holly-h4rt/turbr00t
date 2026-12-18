package acr.browser.lightning.download;

import acr.browser.lightning.activity.MainActivity;
import acr.browser.lightning.utils.Utils;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import com.turbr00t.idm.R;
import i.d43;
import i.ei1;
import i.vs1;
import java.io.File;
import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DownloadHandler {
    private static final String COOKIE_REQUEST_HEADER = "Cookie";
    public static final String DEFAULT_DOWNLOAD_PATH = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
    private static final String TAG = "DownloadHandler";
    private static final String sFileExtension = ".txt";
    private static final String sFileName = "test";

    public static String addNecessarySlashes(String str) {
        if (str == null || str.length() == 0) {
            return "/";
        }
        if (str.charAt(str.length() - 1) != '/') {
            str = str.concat("/");
        }
        return str.charAt(0) != '/' ? "/".concat(str) : str;
    }

    private static String encodePath(String str) {
        char[] charArray = str.toCharArray();
        for (char c : charArray) {
            if (c == '[' || c == ']' || c == '|') {
                StringBuilder sb = new StringBuilder("");
                for (char c2 : charArray) {
                    if (c2 == '[' || c2 == ']' || c2 == '|') {
                        sb.append('%');
                        sb.append(Integer.toHexString(c2));
                    } else {
                        sb.append(c2);
                    }
                }
                return sb.toString();
            }
        }
        return str;
    }

    private static String getFirstRealParentDirectory(String str) {
        String substring;
        int lastIndexOf;
        while (str != null && !str.isEmpty()) {
            String addNecessarySlashes = addNecessarySlashes(str);
            if (new File(addNecessarySlashes).isDirectory()) {
                return addNecessarySlashes;
            }
            int lastIndexOf2 = addNecessarySlashes.lastIndexOf(47);
            if (lastIndexOf2 <= 0 || (lastIndexOf = (substring = addNecessarySlashes.substring(0, lastIndexOf2)).lastIndexOf(47)) <= 0) {
                return "/";
            }
            str = substring.substring(0, lastIndexOf);
        }
        return "/";
    }

    public static String guessFileExtension(String str) {
        int lastIndexOf = str.lastIndexOf(46) + 1;
        if (lastIndexOf <= 0 || str.length() <= lastIndexOf) {
            return null;
        }
        return str.substring(lastIndexOf, str.length());
    }

    private static boolean isWriteAccessAvailable(Uri uri) {
        File file = new File(uri.getPath());
        try {
            if (file.createNewFile()) {
                file.delete();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean isWriteAccessAvailable(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        String firstRealParentDirectory = getFirstRealParentDirectory(addNecessarySlashes(str));
        File file = new File(vs1.m9737(firstRealParentDirectory, "test.txt"));
        for (int i2 = 0; i2 < 100; i2++) {
            if (!file.exists()) {
                try {
                    if (file.createNewFile()) {
                        file.delete();
                    }
                    return true;
                } catch (IOException unused) {
                    return false;
                }
            }
            file = new File(firstRealParentDirectory + "test-" + i2 + sFileExtension);
        }
        return file.canWrite();
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x000e, code lost:
    
        if (r0.regionMatches(true, 0, "attachment", 0, 10) == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void onDownloadStart(Activity activity, String str, String str2, String str3, String str4) {
        String str5;
        if (str3 != null) {
            str5 = str3;
        } else {
            str5 = str3;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(Uri.parse(str), str4);
        intent.addFlags(268435456);
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setComponent(null);
        intent.setSelector(null);
        ResolveInfo resolveActivity = activity.getPackageManager().resolveActivity(intent, 65536);
        if (resolveActivity != null && ("com.turbr00t.idm".equals(resolveActivity.activityInfo.packageName) || MainActivity.class.getName().equals(resolveActivity.activityInfo.name))) {
            try {
                activity.startActivity(intent);
                return;
            } catch (ActivityNotFoundException unused) {
            }
        }
        onDownloadStartNoStream(activity, str, str2, str5, str4);
    }

    private static void onDownloadStartNoStream(Activity activity, String str, String str2, String str3, String str4) {
        String string;
        int i2;
        String guessFileName = URLUtil.guessFileName(str, str3, str4);
        String externalStorageState = Environment.getExternalStorageState();
        if (!externalStorageState.equals("mounted")) {
            if (externalStorageState.equals("shared")) {
                string = activity.getString(R.string.download_sdcard_busy_dlg_msg);
                i2 = R.string.download_sdcard_busy_dlg_title;
            } else {
                string = activity.getString(R.string.download_no_sdcard_dlg_msg);
                i2 = R.string.download_no_sdcard_dlg_title;
            }
            new ei1(activity).title(i2).icon(activity.getResources().getDrawable(android.R.drawable.ic_dialog_alert)).content(string).positiveText(R.string.action_ok).show();
            return;
        }
        try {
            WebAddress webAddress = new WebAddress(str);
            webAddress.setPath(encodePath(webAddress.getPath()));
            String webAddress2 = webAddress.toString();
            try {
                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(webAddress2));
                d43.m4567(activity).getClass();
                String addNecessarySlashes = addNecessarySlashes(d43.m4601());
                Uri parse = Uri.parse(addNecessarySlashes);
                File file = new File(parse.getPath());
                if ((!file.isDirectory() && !file.mkdirs()) || !isWriteAccessAvailable(parse)) {
                    Utils.showSnackbar(activity, R.string.problem_location_download);
                    return;
                }
                request.setMimeType(MimeTypeMap.getSingleton().getMimeTypeFromExtension(guessFileExtension(guessFileName)));
                request.setDestinationUri(Uri.parse("file://" + addNecessarySlashes + guessFileName));
                request.setVisibleInDownloadsUi(true);
                request.allowScanningByMediaScanner();
                request.setDescription(webAddress.getHost());
                String m4480 = d43.m4480(str);
                request.addRequestHeader(COOKIE_REQUEST_HEADER, m4480);
                request.setNotificationVisibility(1);
                if (str4 == null) {
                    if (TextUtils.isEmpty(webAddress2)) {
                        return;
                    }
                    new FetchUrlMimeType(activity, request, webAddress2, m4480, str2, d43.m4567(activity).f11258).start();
                    return;
                }
                try {
                    ((DownloadManager) activity.getSystemService("download")).enqueue(request);
                } catch (IllegalArgumentException unused) {
                    Utils.showSnackbar(activity, R.string.cannot_download);
                } catch (SecurityException unused2) {
                    Utils.showSnackbar(activity, R.string.problem_location_download);
                }
                Utils.showSnackbar(activity, activity.getString(R.string.download_pending) + ' ' + guessFileName);
            } catch (IllegalArgumentException unused3) {
                Utils.showSnackbar(activity, R.string.cannot_download);
            }
        } catch (Exception unused4) {
            Utils.showSnackbar(activity, R.string.problem_download);
        }
    }
}
