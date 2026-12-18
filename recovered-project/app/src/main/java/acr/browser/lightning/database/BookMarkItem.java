package acr.browser.lightning.database;

import acr.browser.lightning.utils.DrawableUtils;
import acr.browser.lightning.utils.Preconditions;
import acr.browser.lightning.utils.ThemeUtils;
import acr.browser.lightning.utils.Utils;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import i.d43;
import i.k01;
import i.md2;
import i.n01;
import i.rz0;
import i.vs1;
import i.xh0;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BookMarkItem implements Comparable<BookMarkItem>, k01, n01 {
    final AlphanumComparator alphanumComparator;
    private boolean fetchingIcon;
    private Bitmap mBitmap;
    private volatile FallbackIcon mFallbackIcon;

    @md2("mFolder")
    @xh0
    private String mFolder;

    @md2("mFolderOrder")
    @xh0
    private int mFolderOrder;
    private long mId;
    private int mImageId;
    private boolean mIsFolder;

    @md2("mJavascript")
    @xh0
    private boolean mJavascript;

    @md2("mOrder")
    @xh0
    private int mOrder;

    @md2("mTitle")
    @xh0
    private String mTitle;

    @md2("mUrl")
    @xh0
    private String mUrl;

    @md2("modifiedDate")
    @xh0
    private long modifiedDate;

    @md2("selected")
    @xh0
    private boolean selected;

    @md2("uuid")
    @xh0
    private String uuid;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class FallbackIcon {
        final int backgroundColor;
        final Bitmap bitmap;
        final String initial;
        final int textSize;
        final int width;

        public FallbackIcon(String str, int i2, int i3, int i4, Bitmap bitmap) {
            this.initial = str;
            this.width = i2;
            this.textSize = i3;
            this.backgroundColor = i4;
            this.bitmap = bitmap;
        }
    }

    public BookMarkItem() {
        this.uuid = "";
        this.mUrl = "";
        this.mTitle = "";
        this.mFolder = "";
        this.mJavascript = false;
        this.mBitmap = null;
        this.mImageId = 0;
        this.mOrder = -1;
        this.mFolderOrder = -1;
        this.mIsFolder = false;
        this.selected = true;
        this.modifiedDate = 0L;
        this.alphanumComparator = new AlphanumComparator();
    }

    public BookMarkItem(BookMarkItem bookMarkItem) {
        this.uuid = "";
        this.mUrl = "";
        this.mTitle = "";
        this.mFolder = "";
        this.mJavascript = false;
        this.mBitmap = null;
        this.mImageId = 0;
        this.mOrder = -1;
        this.mFolderOrder = -1;
        this.mIsFolder = false;
        this.selected = true;
        this.modifiedDate = 0L;
        this.alphanumComparator = new AlphanumComparator();
        this.uuid = bookMarkItem.uuid;
        this.mId = bookMarkItem.mId;
        this.mUrl = bookMarkItem.mUrl;
        this.mJavascript = bookMarkItem.isJavaScriptInternal();
        this.mTitle = bookMarkItem.mTitle;
        this.mFolder = bookMarkItem.mFolder;
        this.mOrder = bookMarkItem.mOrder;
        this.mFolderOrder = bookMarkItem.mFolderOrder;
        this.mIsFolder = bookMarkItem.mIsFolder;
        this.modifiedDate = bookMarkItem.modifiedDate;
        this.mImageId = bookMarkItem.mImageId;
        this.mBitmap = bookMarkItem.mBitmap;
        this.mFallbackIcon = bookMarkItem.mFallbackIcon;
        this.selected = bookMarkItem.selected;
        this.fetchingIcon = bookMarkItem.fetchingIcon;
    }

    public BookMarkItem(String str, String str2, String str3) {
        this.uuid = "";
        this.mUrl = "";
        this.mTitle = "";
        this.mFolder = "";
        this.mJavascript = false;
        this.mBitmap = null;
        this.mImageId = 0;
        this.mOrder = -1;
        this.mFolderOrder = -1;
        this.mIsFolder = false;
        this.selected = true;
        this.modifiedDate = 0L;
        this.alphanumComparator = new AlphanumComparator();
        Preconditions.checkNonNull(str2);
        Preconditions.checkNonNull(str3);
        this.uuid = str;
        this.mUrl = str2;
        this.mJavascript = isJavaScriptInternal();
        this.mTitle = str3;
        this.mBitmap = null;
    }

    public BookMarkItem(String str, String str2, String str3, int i2) {
        this.uuid = "";
        this.mUrl = "";
        this.mTitle = "";
        this.mFolder = "";
        this.mJavascript = false;
        this.mBitmap = null;
        this.mImageId = 0;
        this.mOrder = -1;
        this.mFolderOrder = -1;
        this.mIsFolder = false;
        this.selected = true;
        this.modifiedDate = 0L;
        this.alphanumComparator = new AlphanumComparator();
        Preconditions.checkNonNull(str2);
        Preconditions.checkNonNull(str3);
        this.uuid = str;
        this.mUrl = str2;
        this.mJavascript = isJavaScriptInternal();
        this.mTitle = str3;
        this.mBitmap = null;
        this.mImageId = i2;
    }

    private static String getDisplayHost(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String host = Uri.parse(str).getHost();
                if (!TextUtils.isEmpty(host)) {
                    return host.startsWith("www.") ? host.substring(4) : host;
                }
            } catch (RuntimeException unused) {
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        return str;
    }

    private boolean isJavaScriptInternal() {
        return (d43.m4402(this.mUrl) || Patterns.WEB_URL.matcher(this.mUrl).matches()) ? false : true;
    }

    @Override // java.lang.Comparable
    public int compareTo(BookMarkItem bookMarkItem) {
        int compare = this.alphanumComparator.compare(this.mTitle, bookMarkItem.mTitle);
        return compare == 0 ? this.alphanumComparator.compare(this.mUrl, bookMarkItem.mUrl) : compare;
    }

    public BookMarkItem copy() {
        return new BookMarkItem(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof BookMarkItem)) {
            BookMarkItem bookMarkItem = (BookMarkItem) obj;
            if (this.mImageId == bookMarkItem.mImageId && this.mTitle.equals(bookMarkItem.mTitle) && this.mUrl.equals(bookMarkItem.mUrl) && this.mFolder.equals(bookMarkItem.mFolder)) {
                return true;
            }
        }
        return false;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public String getFolder() {
        return this.mFolder;
    }

    public int getFolderOrder() {
        return this.mFolderOrder;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004d  */
    @Override // i.k01, i.n01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap getIconBitmap() {
        File cacheDir;
        Uri parse;
        Bitmap m8939;
        Bitmap padFavicon;
        if (this.mBitmap == null) {
            String str = this.mUrl;
            LinkedHashMap linkedHashMap = rz0.O;
            Context context = d43.f4112;
            if (str != null) {
                try {
                    cacheDir = context.getCacheDir();
                    parse = Uri.parse(str);
                } catch (Throwable unused) {
                }
                if (parse.getHost() != null && parse.getScheme() != null && !"file://".startsWith(parse.getScheme())) {
                    m8939 = rz0.m8939(rz0.m8977(cacheDir, str));
                    if (m8939 == null) {
                        try {
                            m8939 = rz0.m8939(rz0.m8977(cacheDir, parse.getHost()));
                        } catch (Throwable unused2) {
                        }
                    }
                    padFavicon = Utils.padFavicon(m8939);
                    this.mBitmap = padFavicon;
                    if (padFavicon == null) {
                        Context context2 = d43.f4112;
                        int intValue = d43.m4567(context2).m7844(Integer.valueOf(ThemeUtils.getAccentColor(context2))).intValue();
                        String iconInitial = getIconInitial();
                        int dpToPx = Utils.dpToPx(24.0f);
                        int dpToPx2 = Utils.dpToPx(14.0f);
                        FallbackIcon fallbackIcon = this.mFallbackIcon;
                        if (fallbackIcon == null || fallbackIcon.bitmap.isRecycled() || !fallbackIcon.initial.equals(iconInitial) || fallbackIcon.width != dpToPx || fallbackIcon.textSize != dpToPx2 || fallbackIcon.backgroundColor != intValue) {
                            fallbackIcon = new FallbackIcon(iconInitial, dpToPx, dpToPx2, intValue, DrawableUtils.getCachedCircularTextImage(iconInitial, dpToPx, dpToPx2, intValue, d43.m4712(intValue, false) ? -1 : -16777216));
                            this.mFallbackIcon = fallbackIcon;
                        }
                        return fallbackIcon.bitmap;
                    }
                }
            }
            m8939 = null;
            padFavicon = Utils.padFavicon(m8939);
            this.mBitmap = padFavicon;
            if (padFavicon == null) {
            }
        }
        this.mFallbackIcon = null;
        return this.mBitmap;
    }

    @Override // i.n01
    public Drawable getIconDrawable() {
        return null;
    }

    public String getIconInitial() {
        String displayHost = TextUtils.isEmpty(this.mTitle) ? getDisplayHost(this.mUrl) : this.mTitle;
        if (TextUtils.isEmpty(displayHost)) {
            return "?";
        }
        String trim = displayHost.trim();
        return !trim.isEmpty() ? trim.substring(0, 1).toUpperCase(Locale.ROOT) : "?";
    }

    @Override // i.k01
    public /* bridge */ /* synthetic */ String getIconKey() {
        return null;
    }

    @Override // i.k01
    public /* bridge */ /* synthetic */ int getIconResDark() {
        return 0;
    }

    @Override // i.k01
    public /* bridge */ /* synthetic */ int getIconResLight() {
        return 0;
    }

    public long getId() {
        return this.mId;
    }

    public int getImageId() {
        return this.mImageId;
    }

    public long getModifiedDate() {
        return this.modifiedDate;
    }

    @Override // i.n01
    public CharSequence getName() {
        return this.mTitle;
    }

    @Override // i.k01
    public CharSequence getName(Context context) {
        return d43.m4429(this.mTitle, this.mUrl);
    }

    public int getOrder() {
        return this.mOrder;
    }

    public int getOrderId() {
        return this.mIsFolder ? this.mFolderOrder : this.mOrder;
    }

    @Override // i.n01
    public CharSequence getSubName() {
        return this.mUrl;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return vs1.m9747(vs1.m9747(((this.mUrl.hashCode() * 31) + this.mImageId) * 31, 32, this.mTitle), 31, this.mFolder) + this.mImageId;
    }

    @Override // i.k01
    public boolean isDisabled() {
        return false;
    }

    public boolean isFetchingIcon() {
        return this.fetchingIcon;
    }

    public boolean isFolder() {
        return this.mIsFolder;
    }

    public boolean isJavaScript() {
        return this.mJavascript;
    }

    @Override // i.n01
    public boolean isMatch(Pattern pattern) {
        if (pattern == null) {
            return true;
        }
        if (!TextUtils.isEmpty(this.mTitle) && pattern.matcher(this.mTitle).find()) {
            return true;
        }
        if (TextUtils.isEmpty(this.mFolder) || !pattern.matcher(this.mFolder).find()) {
            return !TextUtils.isEmpty(this.mUrl) && pattern.matcher(this.mUrl).find();
        }
        return true;
    }

    @Override // i.k01, i.n01
    public boolean isSelected() {
        return this.selected;
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
        this.mFallbackIcon = null;
    }

    public void setFetchingIcon(boolean z) {
        this.fetchingIcon = z;
    }

    public void setFolder(String str) {
        if (str == null) {
            str = "";
        }
        this.mFolder = str;
    }

    public void setFolderOrder(int i2) {
        this.mFolderOrder = i2;
    }

    @Override // i.k01
    public k01 setIconBitmap(Bitmap bitmap) {
        return this;
    }

    public void setId(long j) {
        this.mId = j;
    }

    public void setImageId(int i2) {
        this.mImageId = i2;
    }

    public void setIsFolder(boolean z) {
        this.mIsFolder = z;
    }

    public void setModifiedDate(long j) {
        this.modifiedDate = j;
    }

    public void setOrder(int i2) {
        this.mOrder = i2;
    }

    @Override // i.k01
    public void setOrderId(int i2) {
        if (this.mIsFolder) {
            this.mFolderOrder = i2;
        } else {
            this.mOrder = i2;
        }
    }

    @Override // i.k01, i.n01
    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setTitle(String str) {
        if (str == null) {
            str = "";
        }
        this.mTitle = str;
    }

    public void setUrl(String str) {
        if (str == null) {
            str = "";
        }
        this.mUrl = str;
        this.mJavascript = isJavaScriptInternal();
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public String toString() {
        return this.mTitle;
    }
}
