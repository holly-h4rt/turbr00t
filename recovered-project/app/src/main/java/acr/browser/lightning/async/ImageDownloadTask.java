package acr.browser.lightning.async;

import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.utils.Utils;
import android.app.Application;
import android.graphics.Bitmap;
import android.widget.ArrayAdapter;
import i.e10;
import i.ja0;
import i.om2;
import i.rz0;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ImageDownloadTask implements Runnable {
    private static final String TAG = "ImageDownloadTask";
    private final WeakReference<ArrayAdapter<BookMarkItem>> adapterReference;
    private final Application mContext;
    private final Bitmap mDefaultBitmap;
    private final String mUrl;
    private final BookMarkItem mWeb;
    private boolean useProxy;

    public ImageDownloadTask(ArrayAdapter<BookMarkItem> arrayAdapter, BookMarkItem bookMarkItem, Bitmap bitmap, Application application, boolean z) {
        this.adapterReference = new WeakReference<>(arrayAdapter);
        this.mWeb = bookMarkItem;
        this.mUrl = bookMarkItem.getUrl();
        this.mDefaultBitmap = bitmap;
        this.mContext = application;
        this.useProxy = z;
    }

    private Bitmap getIcon2() {
        return rz0.m8943(this.mContext, this.mUrl, this.useProxy, this.mDefaultBitmap);
    }

    public /* synthetic */ void lambda$run$0(Bitmap bitmap) {
        try {
            this.mWeb.setBitmap(Utils.padFavicon(bitmap));
            ArrayAdapter<BookMarkItem> arrayAdapter = this.adapterReference.get();
            if (arrayAdapter != null) {
                arrayAdapter.notifyDataSetChanged();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖ۫ */
    public static /* synthetic */ void m1183(ImageDownloadTask imageDownloadTask, Bitmap bitmap) {
        imageDownloadTask.lambda$run$0(bitmap);
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap icon2 = getIcon2();
        if (icon2 != null) {
            ((om2) e10.m5045()).execute(new ja0(15, this, icon2));
        }
    }
}
