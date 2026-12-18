package acr.browser.lightning.constant;

import acr.browser.lightning.constant.StartPageHelper;
import acr.browser.lightning.view.LightningView;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import i.ab2;
import i.bt1;
import i.d43;
import i.n9;
import i.ox0;
import i.p7;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class StartPageHelper {
    private static final String INCOGNITO_START_PAGE_DIRECTORY = "incognito_start_page";
    public static final int REVERSE_IMAGE_UPLOAD_BING = 1;
    public static final int REVERSE_IMAGE_UPLOAD_GOOGLE = 0;
    public static final int REVERSE_IMAGE_UPLOAD_SAUCENAO = 3;
    public static final int REVERSE_IMAGE_UPLOAD_SOGOU = 4;
    public static final int REVERSE_IMAGE_UPLOAD_TINEYE = 5;
    public static final int REVERSE_IMAGE_UPLOAD_YANDEX = 2;

    public static File createStartPageFile(Context context, boolean z) {
        File startPageFile = getStartPageFile(context, z);
        File parentFile = startPageFile.getParentFile();
        if (parentFile != null && !parentFile.isDirectory()) {
            parentFile.mkdirs();
        }
        return startPageFile;
    }

    public static void execute(final LightningView lightningView, final Application application, final boolean z) {
        if (d43.m4567(application).f11172) {
            new StartPage2(lightningView, application, z).execute();
            return;
        }
        Integer num = d43.f4201;
        n9 n9Var = new n9() { // from class: i.mh2
            @Override // i.n9
            /* renamed from: ۦۖ۫ */
            public final void mo1159(Object obj) {
                StartPageHelper.lambda$execute$0(LightningView.this, application, z, (Integer) obj);
            }
        };
        if (num != null) {
            n9Var.mo1159(num);
        } else {
            AtomicInteger atomicInteger = new AtomicInteger(0);
            p7.m8078().m8116(new bt1(11, atomicInteger, application), new bt1(12, n9Var, atomicInteger));
        }
    }

    private static String getDirectReverseImageUploadAccept(int i2) {
        return i2 == 1 ? "image/gif,image/jpeg,image/png,image/webp" : "image/*";
    }

    private static String getDirectReverseImageUploadAction(int i2) {
        return i2 != 1 ? i2 != 3 ? "https://lens.google.com/upload" : "https://saucenao.com/search.php" : "https://www.bing.com/images/search?view=detailv2&iss=sbiupload&FORM=SBICAM&sbisrc=ImgPicker&idpbck=1";
    }

    public static String getDirectReverseImageUploadAction(Context context, boolean z) {
        return getDirectReverseImageUploadAction(getReverseImageUploadType(context, z));
    }

    private static String getDirectReverseImageUploadEncoding(int i2) {
        return isNativeReverseImageUploadSupported(i2) ? "native" : i2 == 1 ? "base64" : "file";
    }

    private static String getDirectReverseImageUploadField(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? "encoded_image" : "image" : "pic_path" : "file" : "upfile" : "imageBin";
    }

    public static String getDirectReverseImageUploadField(Context context, boolean z) {
        return getDirectReverseImageUploadField(getReverseImageUploadType(context, z));
    }

    private static JSONObject getDirectReverseImageUploadFields(int i2) {
        JSONObject jSONObject = new JSONObject();
        if (i2 == 1) {
            jSONObject.put("cbir", "sbi");
        }
        return jSONObject;
    }

    private static String getDirectReverseImageUploadMode(int i2) {
        return isNativeReverseImageUploadSupported(i2) ? "native" : "form";
    }

    public static String getReverseImageUploadJsonForScript(Context context, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            int reverseImageUploadType = getReverseImageUploadType(context, z);
            boolean isDirectReverseImageUploadSupported = isDirectReverseImageUploadSupported(reverseImageUploadType);
            jSONObject.put("direct", isDirectReverseImageUploadSupported);
            jSONObject.put("mode", isDirectReverseImageUploadSupported ? getDirectReverseImageUploadMode(reverseImageUploadType) : "form");
            jSONObject.put("action", (!isDirectReverseImageUploadSupported || isNativeReverseImageUploadSupported(reverseImageUploadType)) ? "" : getDirectReverseImageUploadAction(reverseImageUploadType));
            jSONObject.put("field", isDirectReverseImageUploadSupported ? getDirectReverseImageUploadField(reverseImageUploadType) : "");
            jSONObject.put("encoding", isDirectReverseImageUploadSupported ? getDirectReverseImageUploadEncoding(reverseImageUploadType) : "file");
            jSONObject.put("accept", isDirectReverseImageUploadSupported ? getDirectReverseImageUploadAccept(reverseImageUploadType) : "image/*");
            jSONObject.put("fields", (!isDirectReverseImageUploadSupported || isNativeReverseImageUploadSupported(reverseImageUploadType)) ? new JSONObject() : getDirectReverseImageUploadFields(reverseImageUploadType));
            jSONObject.put("fallbackUrl", getReverseImageUploadPage(context, z));
            return jSONObject.toString().replace("<", "\\u003C").replace(">", "\\u003E").replace("&", "\\u0026");
        } catch (JSONException e) {
            ab2.m3400("Unable to build reverse image upload config", e);
            return null;
        }
    }

    public static String getReverseImageUploadPage(Context context, boolean z) {
        int reverseImageUploadType = getReverseImageUploadType(context, z);
        return reverseImageUploadType != 1 ? reverseImageUploadType != 2 ? reverseImageUploadType != 3 ? reverseImageUploadType != 4 ? reverseImageUploadType != 5 ? "https://lens.google.com/upload" : "https://tineye.com/" : "https://pic.sogou.com/" : "https://saucenao.com/" : "https://yandex.com/images/search?rpt=imageview" : "https://www.bing.com/camera";
    }

    public static int getReverseImageUploadType(Context context, boolean z) {
        ox0 m4567 = d43.m4567(context);
        return z ? m4567.f11397 : m4567.f11308;
    }

    public static File getStartPageFile(Context context, boolean z) {
        return new File(z ? new File(context.getFilesDir(), INCOGNITO_START_PAGE_DIRECTORY) : context.getFilesDir(), "homepage.html");
    }

    private static boolean isDirectReverseImageUploadSupported(int i2) {
        return i2 == 0 || i2 == 1 || i2 == 3 || isNativeReverseImageUploadSupported(i2);
    }

    public static boolean isDirectReverseImageUploadSupported(Context context, boolean z) {
        return isDirectReverseImageUploadSupported(getReverseImageUploadType(context, z));
    }

    public static boolean isNativeReverseImageUpload(Context context, boolean z) {
        return isNativeReverseImageUploadSupported(getReverseImageUploadType(context, z));
    }

    public static boolean isNativeReverseImageUploadSupported(int i2) {
        return i2 == 2 || i2 == 4 || i2 == 5;
    }

    public static boolean isReverseImageUploadNavigationUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return lowerCase.startsWith("https://lens.google.com/") || lowerCase.startsWith("https://www.google.com/search") || lowerCase.startsWith("https://www.bing.com/images/search") || lowerCase.startsWith("https://saucenao.com/search.php") || lowerCase.startsWith("https://yandex.com/images/search") || lowerCase.startsWith("https://pic.sogou.com/") || lowerCase.startsWith("https://ris.sogou.com/ris") || lowerCase.startsWith("https://tineye.com/search/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$execute$0(LightningView lightningView, Application application, boolean z, Integer num) {
        ((num == null || num.intValue() < 103) ? new StartPage2(lightningView, application, z) : new StartPage(lightningView, application, z)).execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$execute$1(AtomicInteger atomicInteger, Application application) {
        atomicInteger.set(d43.m4671(application));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$execute$2(n9 n9Var, AtomicInteger atomicInteger) {
        n9Var.mo1159(Integer.valueOf(atomicInteger.get()));
    }
}
