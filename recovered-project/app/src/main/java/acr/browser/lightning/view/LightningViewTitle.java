package acr.browser.lightning.view;

import acr.browser.lightning.utils.ThemeUtils;
import acr.browser.lightning.utils.Utils;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import i.ay2;
import i.d43;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LightningViewTitle {
    private static Bitmap BOOKMARK_PAGE_ICON;
    private static Bitmap DEFAULT_DARK_ICON;
    private static Bitmap DEFAULT_LIGHT_ICON;
    private static Bitmap START_PAGE_ICON;
    private final Activity mContext;
    private Bitmap mFavicon = null;
    private String mTitle;

    public LightningViewTitle(Activity activity) {
        this.mContext = activity;
        this.mTitle = activity.getString(R.string.action_new_tab);
    }

    public LightningViewTitle(Activity activity, String str) {
        this.mContext = activity;
        this.mTitle = TextUtils.isEmpty(str) ? activity.getString(R.string.action_new_tab) : str;
    }

    private static Bitmap getCachedBookmarkPageIcon(Context context) {
        Bitmap bitmap = BOOKMARK_PAGE_ICON;
        if (bitmap == null || bitmap.isRecycled()) {
            BOOKMARK_PAGE_ICON = getCachedFaviconDrawableBitmap(context, R.drawable.ic_favicon_bookmark_page);
        }
        return BOOKMARK_PAGE_ICON;
    }

    private static Bitmap getCachedFaviconDrawableBitmap(Context context, int i2) {
        Drawable vectorDrawable = ThemeUtils.getVectorDrawable(context, i2);
        Bitmap createBitmap = Bitmap.createBitmap(Math.max(vectorDrawable.getIntrinsicWidth(), Utils.dpToPx(24.0f)), Math.max(vectorDrawable.getIntrinsicHeight(), Utils.dpToPx(24.0f)), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawable.draw(canvas);
        return createBitmap;
    }

    private static Bitmap getCachedStartPageIcon(Context context) {
        Bitmap bitmap = START_PAGE_ICON;
        if (bitmap == null || bitmap.isRecycled()) {
            START_PAGE_ICON = getCachedFaviconDrawableBitmap(context, R.drawable.ic_favicon_start_page);
        }
        return START_PAGE_ICON;
    }

    private static Bitmap getDefaultIcon(Context context, boolean z) {
        Integer m7856 = d43.m4567(context).m7856(null);
        if (z) {
            Bitmap bitmap = DEFAULT_DARK_ICON;
            if (bitmap != null) {
                return bitmap;
            }
            Bitmap themedBitmap = ThemeUtils.getThemedBitmap(context, R.drawable.ic_webpage, true, m7856);
            DEFAULT_DARK_ICON = themedBitmap;
            return themedBitmap;
        }
        Bitmap bitmap2 = DEFAULT_LIGHT_ICON;
        if (bitmap2 != null) {
            return bitmap2;
        }
        Bitmap themedBitmap2 = ThemeUtils.getThemedBitmap(context, R.drawable.ic_webpage, false, m7856);
        DEFAULT_LIGHT_ICON = themedBitmap2;
        return themedBitmap2;
    }

    private static Bitmap getSpecialPageIcon(Context context, String str) {
        if (ay2.m3568(str)) {
            return getCachedStartPageIcon(context);
        }
        if (ay2.m3570(str)) {
            return getCachedBookmarkPageIcon(context);
        }
        return null;
    }

    private static boolean isSpecialPageUrl(String str) {
        return ay2.m3568(str) || ay2.m3570(str);
    }

    public Bitmap getFavicon(boolean z, String str) {
        Bitmap specialPageIcon = getSpecialPageIcon(this.mContext, str);
        if (specialPageIcon != null) {
            return specialPageIcon;
        }
        Bitmap bitmap = this.mFavicon;
        return bitmap == null ? getDefaultIcon(this.mContext, z) : bitmap;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public boolean hasFavicon(String str) {
        return this.mFavicon != null || isSpecialPageUrl(str);
    }

    public void setFavicon(Bitmap bitmap) {
        this.mFavicon = Utils.padFavicon(bitmap);
    }

    public void setTitle(String str) {
        if (str == null) {
            str = "";
        }
        this.mTitle = str;
    }
}
