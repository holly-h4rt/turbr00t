package acr.browser.lightning.utils;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.IncognitoActivity;
import acr.browser.lightning.activity.MainActivity;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.download.DownloadHandler;
import acr.browser.lightning.utils.Utils;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.webkit.WebResourceResponse;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.d43;
import i.ei1;
import i.fv1;
import i.he0;
import i.li1;
import i.m30;
import i.m31;
import i.mi1;
import i.r4;
import i.rh1;
import i.t80;
import java.io.Closeable;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class Utils {
    private static volatile ShortcutMenuStrip SHORTCUT_MENU_STRIP = null;
    private static final String TAG = "Utils";
    private static final AtomicInteger tabIdCount = new AtomicInteger(0);
    private static final AtomicBoolean refreshToolbarShortcutsNormal = new AtomicBoolean(false);
    private static final AtomicBoolean refreshToolbarShortcutsIncognito = new AtomicBoolean(false);

    public static void close(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static File createImageFile() {
        return File.createTempFile("JPEG_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + '_', ".jpg", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
    }

    public static void createInformativeDialog(Activity activity, int i2, int i3) {
        ei1 ei1Var = new ei1(activity);
        ei1Var.title(i2);
        ei1Var.content(i3).cancelable(true).positiveText(activity.getString(R.string.action_ok)).onPositive(new li1() { // from class: acr.browser.lightning.utils.Utils.2
            @Override // i.li1
            public void onClick(mi1 mi1Var, m30 m30Var) {
            }
        });
        ei1Var.show();
    }

    public static void createShortcut(Activity activity, BookMarkItem bookMarkItem) {
        try {
            if (TextUtils.isEmpty(bookMarkItem.getUrl())) {
                return;
            }
            bookMarkItem.getTitle();
            bookMarkItem.getUrl();
            Intent intent = new Intent(activity, (Class<?>) MainActivity.class);
            intent.setData(Uri.parse(bookMarkItem.getUrl()));
            String string = TextUtils.isEmpty(bookMarkItem.getTitle()) ? activity.getString(R.string.untitled) : bookMarkItem.getTitle();
            Intent intent2 = new Intent();
            intent2.putExtra("android.intent.extra.shortcut.INTENT", intent);
            intent2.putExtra("android.intent.extra.shortcut.NAME", string);
            intent2.putExtra("android.intent.extra.shortcut.ICON", bookMarkItem.getBitmap());
            intent2.setAction("com.android.launcher.action.INSTALL_SHORTCUT");
            activity.sendBroadcast(intent2);
            showSnackbar(activity, R.string.message_added_to_homescreen);
        } catch (Exception e) {
            showSnackbar(activity, e.getMessage());
        }
    }

    private static boolean deleteDir(File file, File file2, boolean z) {
        String[] list;
        if (z && file2 != null && file2.isFile() && file.equals(file2.getParentFile())) {
            String name = file2.getName();
            if (name.startsWith("b_") && name.endsWith(".png")) {
                return true;
            }
        }
        if (file2 != null && file2.isDirectory() && (list = file2.list()) != null) {
            for (String str : list) {
                if (!deleteDir(file, new File(file2, str), z)) {
                    break;
                }
            }
        }
        if (file2 != null && file2.delete()) {
            return true;
        }
        return false;
    }

    public static boolean doesSupportHeaders() {
        return true;
    }

    public static void downloadFile(final Activity activity, final String str, final String str2, final String str3) {
        t80.m9254().m9263(activity, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, new fv1() { // from class: acr.browser.lightning.utils.Utils.1
            @Override // i.fv1
            public void onDenied(String str4) {
            }

            @Override // i.fv1
            public void onGranted() {
                URLUtil.guessFileName(str, null, null);
                DownloadHandler.onDownloadStart(activity, str, str2, str3, null);
            }
        });
    }

    public static int dpToPx(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static void drawTrapezoid(Canvas canvas, int i2, boolean z) {
        Paint paint = new Paint();
        paint.setColor(i2);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setDither(true);
        if (z) {
            paint.setShader(new LinearGradient(0.0f, canvas.getHeight() * 0.9f, 0.0f, canvas.getHeight(), i2, mixTwoColors(-16777216, i2, 0.5f), Shader.TileMode.CLAMP));
        } else {
            paint.setShader(null);
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        int i3 = (int) (height / 1.7320508075688767d);
        Path path = new Path();
        path.reset();
        float f = height;
        path.moveTo(0.0f, f);
        path.lineTo(width, f);
        path.lineTo(width - i3, 0.0f);
        path.lineTo(i3, 0.0f);
        path.close();
        canvas.drawPath(path, paint);
    }

    public static WebResourceResponse getCorsWebResourceResponse(WebResourceResponse webResourceResponse, boolean z) {
        if (webResourceResponse != null) {
            if (z) {
                webResourceResponse.setStatusCodeAndReasonPhrase(m31.DEFAULT_DRAG_ANIMATION_DURATION, "OK");
            }
            webResourceResponse.setResponseHeaders(d43.m4576("Access-Control-Allow-Origin", "Access-Control-Allow-Headers", "*", "*"));
        }
        return webResourceResponse;
    }

    public static String getDomainName(String str) {
        String str2;
        if (str == null || str.isEmpty()) {
            return "";
        }
        boolean startsWith = str.startsWith("https://");
        int indexOf = str.indexOf(47, 8);
        if (indexOf != -1) {
            str = str.substring(0, indexOf);
        }
        try {
            str2 = new URI(str).getHost();
        } catch (URISyntaxException e) {
            e.printStackTrace();
            str2 = null;
        }
        return (str2 == null || str2.isEmpty()) ? str : startsWith ? "https://".concat(str2) : str2.toLowerCase(Locale.ROOT).startsWith("www.") ? str2.substring(4) : str2;
    }

    public static int getNextTabId() {
        return tabIdCount.incrementAndGet();
    }

    public static ShortcutMenuStrip getShortcutMenuStrip() {
        if (SHORTCUT_MENU_STRIP == null) {
            SHORTCUT_MENU_STRIP = ShortcutMenuStrip.newInstance(d43.m4567(d43.f4112).f11353);
        }
        return SHORTCUT_MENU_STRIP;
    }

    public static boolean isColorTooDark(int i2) {
        int i3 = ((((int) (((i2 >> 16) & 255) * 0.3f)) & 255) + (((int) (((i2 >> 8) & 255) * 0.59d)) & 255) + (((int) ((i2 & 255) * 0.11d)) & 255)) & 255;
        return ((i3 << 8) + i3) + (i3 << 16) < 7500402;
    }

    public static boolean isFlashInstalled(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo("com.adobe.flashplayer", 0) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean isRefreshToolbarShortcuts(BrowserActivity browserActivity) {
        return (browserActivity instanceof IncognitoActivity ? refreshToolbarShortcutsIncognito : refreshToolbarShortcutsNormal).get();
    }

    public static boolean isShortcutMenuStripEnabled() {
        ShortcutMenuStrip shortcutMenuStrip = SHORTCUT_MENU_STRIP;
        return shortcutMenuStrip != null && shortcutMenuStrip.isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$showSubtitlePreView$0(AtomicBoolean atomicBoolean, ETextView eTextView, byte[] bArr, ArrayAdapter arrayAdapter, Activity activity, AdapterView adapterView, View view, int i2, long j) {
        String str;
        if (i2 == 0) {
            try {
                if (!atomicBoolean.get()) {
                    str = new String(bArr);
                    eTextView.setText(str);
                }
            } catch (Throwable th) {
                d43.m4315(activity, th.getMessage(), 1);
                return;
            }
        }
        str = new String(bArr, (String) arrayAdapter.getItem(i2));
        eTextView.setText(str);
    }

    public static int mixTwoColors(int i2, int i3, float f) {
        float f2 = 1.0f - f;
        return (((int) (((i3 & 255) * f2) + ((i2 & 255) * f))) & 255) | ((((int) ((((i3 >> 16) & 255) * f2) + (((i2 >> 16) & 255) * f))) & 255) << 16) | (-16777216) | ((((int) ((((i3 >> 8) & 255) * f2) + (((i2 >> 8) & 255) * f))) & 255) << 8);
    }

    public static Intent newEmailIntent(String str, String str2, String str3, String str4) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{str});
        intent.putExtra("android.intent.extra.TEXT", str3);
        intent.putExtra("android.intent.extra.SUBJECT", str2);
        intent.putExtra("android.intent.extra.CC", str4);
        intent.setType("message/rfc822");
        return intent;
    }

    public static Bitmap padFavicon(Bitmap bitmap) {
        return bitmap;
    }

    public static Pattern searchPattern(String str) {
        try {
            return Pattern.compile(str, 2);
        } catch (PatternSyntaxException unused) {
            return Pattern.compile(Pattern.quote(str), 2);
        }
    }

    public static void setNextTabIdIfGreater(int i2) {
        AtomicInteger atomicInteger = tabIdCount;
        if (i2 > atomicInteger.get()) {
            atomicInteger.set(i2);
        }
    }

    public static void setRefreshToolbarShortcuts(BrowserActivity browserActivity, boolean z) {
        AtomicBoolean atomicBoolean;
        if (browserActivity == null) {
            refreshToolbarShortcutsNormal.set(z);
        } else if (!(browserActivity instanceof IncognitoActivity)) {
            atomicBoolean = refreshToolbarShortcutsNormal;
            atomicBoolean.set(z);
        }
        atomicBoolean = refreshToolbarShortcutsIncognito;
        atomicBoolean.set(z);
    }

    public static void setShortcutMenuStrip(ShortcutMenuStrip shortcutMenuStrip) {
        SHORTCUT_MENU_STRIP = shortcutMenuStrip;
    }

    public static void showSnackbar(Activity activity, int i2) {
        View findViewById = activity.findViewById(android.R.id.content);
        if (findViewById == null) {
            return;
        }
        he0.m5796(findViewById, findViewById.getContext().getString(i2), -1).show();
    }

    public static void showSnackbar(Activity activity, String str) {
        View findViewById = activity.findViewById(android.R.id.content);
        if (findViewById == null) {
            return;
        }
        he0.m5796(findViewById, str, -1).show();
    }

    public static void showSubtitlePreView(final Activity activity, final byte[] bArr, Runnable runnable) {
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_byte_preview, (ViewGroup) null);
        MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) inflate.findViewById(R.id.encoding);
        Integer m7854 = d43.m4567(activity).m7854(null);
        final ETextView eTextView = (ETextView) inflate.findViewById(R.id.text);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        try {
            eTextView.setText(new String(bArr, "UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            atomicBoolean.set(false);
            eTextView.setText(new String(bArr));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(atomicBoolean.get() ? "UTF-8" : activity.getString(R.string.agent_default));
        arrayList.addAll(Arrays.asList("ISO-8859-1", "ISO-8859-9", "US-ASCII", "UTF-16", "Cp1254", "GBK", "Big5", "ISO-2022-JP", "EUC-JP", "EUC-KR"));
        final rh1 rh1Var = new rh1(activity, m7854, arrayList, 1);
        materialBetterSpinner.setAdapter(rh1Var);
        materialBetterSpinner.setText((CharSequence) rh1Var.getItem(0));
        materialBetterSpinner.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: i.e43
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                Utils.lambda$showSubtitlePreView$0(atomicBoolean, eTextView, bArr, rh1Var, activity, adapterView, view, i2, j);
            }
        });
        new ei1(activity).title(R.string.preview).canceledOnTouchOutside(false).customView(inflate, true).positiveText(R.string.close).neutralText(R.string.action_download).onNeutral(new r4(runnable, 5)).show();
    }

    public static void trimCache(Context context, boolean z) {
        try {
            File cacheDir = context.getCacheDir();
            if (cacheDir == null || !cacheDir.isDirectory()) {
                return;
            }
            deleteDir(cacheDir, cacheDir, z);
        } catch (Exception unused) {
        }
    }
}
