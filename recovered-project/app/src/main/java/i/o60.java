package i;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import com.turbr00t.idm.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o60 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Bitmap f10561;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public IOException f10562;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Bitmap f10563;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public volatile boolean f10565;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f10568;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final CountDownLatch f10567 = new CountDownLatch(1);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f10566 = new ArrayList();

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f10564 = 1;

    public o60(Activity activity) {
        this.f10568 = activity.getString(R.string.feedback_screenshot_capture_failed);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m7627(Activity activity, View view) {
        try {
            try {
                if (!this.f10565) {
                    Window window = activity.getWindow();
                    View rootView = window != null ? window.getDecorView().getRootView() : null;
                    if (idm.internet.download.manager.a.m10879(activity) || rootView == null || rootView.getWidth() <= 0 || rootView.getHeight() <= 0) {
                        throw new IOException(this.f10568);
                    }
                    int width = rootView.getWidth();
                    int height = rootView.getHeight();
                    float min = Math.min(1.0f, 1280.0f / Math.max(width, height));
                    this.f10563 = Bitmap.createBitmap(Math.max(1, Math.round(width * min)), Math.max(1, Math.round(height * min)), Bitmap.Config.ARGB_8888);
                    Handler handler = new Handler(Looper.getMainLooper());
                    this.f10564++;
                    try {
                        PixelCopy.request(window, new Rect(0, 0, width, height), this.f10563, new n60(this, 0), handler);
                        ArrayList arrayList = new ArrayList();
                        idm.internet.download.manager.a.m10849(rootView, arrayList);
                        int[] iArr = new int[2];
                        rootView.getLocationOnScreen(iArr);
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                SurfaceView surfaceView = (SurfaceView) it.next();
                                if (this.f10565) {
                                    break;
                                } else {
                                    m7628(surfaceView, iArr, min, handler);
                                }
                            } else if (!this.f10565 && view != null && view.isShown() && view.getWidth() > 0 && view.getHeight() > 0) {
                                Bitmap createBitmap = Bitmap.createBitmap(this.f10563.getWidth(), this.f10563.getHeight(), Bitmap.Config.ARGB_8888);
                                this.f10561 = createBitmap;
                                idm.internet.download.manager.a.m10859(rootView, view, createBitmap, min);
                            }
                        }
                    } catch (IllegalArgumentException e) {
                        m7629(1);
                        throw e;
                    }
                }
            } finally {
                m7629(0);
            }
        } catch (IOException | RuntimeException e2) {
            this.f10562 = e2 instanceof IOException ? (IOException) e2 : new IOException(this.f10568, e2);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7628(SurfaceView surfaceView, int[] iArr, float f, Handler handler) {
        int[] iArr2 = new int[2];
        surfaceView.getLocationOnScreen(iArr2);
        Rect rect = new Rect();
        if (!surfaceView.getGlobalVisibleRect(rect) || rect.isEmpty()) {
            return;
        }
        Rect rect2 = new Rect(rect);
        rect2.offset(-iArr2[0], -iArr2[1]);
        Rect rect3 = new Rect(Math.round((rect.left - iArr[0]) * f), Math.round((rect.top - iArr[1]) * f), Math.round((rect.right - iArr[0]) * f), Math.round((rect.bottom - iArr[1]) * f));
        if (rect3.isEmpty()) {
            return;
        }
        Rect surfaceFrame = surfaceView.getHolder().getSurfaceFrame();
        float width = surfaceFrame.width() / surfaceView.getWidth();
        float height = surfaceFrame.height() / surfaceView.getHeight();
        rect2.set(Math.max(0, (int) Math.floor(rect2.left * width)), Math.max(0, (int) Math.floor(rect2.top * height)), Math.min(surfaceFrame.width(), (int) Math.ceil(rect2.right * width)), Math.min(surfaceFrame.height(), (int) Math.ceil(rect2.bottom * height)));
        if (rect2.isEmpty()) {
            vk0.m9708(this.f10568);
            return;
        }
        Bitmap createBitmap = Bitmap.createBitmap(rect3.width(), rect3.height(), Bitmap.Config.ARGB_8888);
        this.f10566.add(new p60(createBitmap, null, rect3));
        this.f10564++;
        try {
            PixelCopy.request(surfaceView, rect2, createBitmap, new n60(this, 1), handler);
        } catch (IllegalArgumentException e) {
            m7629(1);
            throw e;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7629(int i2) {
        if (i2 != 0 && this.f10562 == null) {
            this.f10562 = new IOException(this.f10568);
        }
        int i3 = this.f10564 - 1;
        this.f10564 = i3;
        if (i3 == 0) {
            if (this.f10565) {
                m7630();
            }
            this.f10567.countDown();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7630() {
        idm.internet.download.manager.a.O(this.f10563);
        this.f10563 = null;
        idm.internet.download.manager.a.O(this.f10561);
        this.f10561 = null;
        ArrayList arrayList = this.f10566;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            idm.internet.download.manager.a.O(((p60) it.next()).f11532);
        }
        arrayList.clear();
    }
}
