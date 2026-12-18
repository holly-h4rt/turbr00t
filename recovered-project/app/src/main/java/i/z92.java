package i;

import android.graphics.Picture;
import android.graphics.drawable.PictureDrawable;
import android.os.AsyncTask;
import com.caverock.androidsvg.SVGImageView;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class z92 extends AsyncTask {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ SVGImageView f17211;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f17212;

    public /* synthetic */ z92(SVGImageView sVGImageView, int i2) {
        this.f17212 = i2;
        this.f17211 = sVGImageView;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        InputStream inputStream;
        int i2 = this.f17212;
        SVGImageView sVGImageView = this.f17211;
        Picture picture = null;
        if (i2 == 0) {
            return p92.m8133(sVGImageView.getContext().getAssets(), ((String[]) objArr)[0]).m8136();
        }
        if (i2 == 1) {
            return p92.m8135(sVGImageView.getContext(), ((Integer[]) objArr)[0].intValue()).m8136();
        }
        InputStream[] inputStreamArr = (InputStream[]) objArr;
        try {
            picture = new ha2().m5788(inputStreamArr[0]).m8136();
            inputStream = inputStreamArr[0];
        } catch (aa2 unused) {
            inputStream = inputStreamArr[0];
        } catch (Throwable th) {
            try {
                inputStreamArr[0].close();
            } catch (IOException unused2) {
            }
            throw th;
        }
        inputStream.close();
        return picture;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        PictureDrawable pictureDrawable;
        int i2 = this.f17212;
        SVGImageView sVGImageView = this.f17211;
        Picture picture = (Picture) obj;
        if (i2 != 0) {
            if (i2 != 1) {
                if (picture == null) {
                    return;
                }
                Method method = SVGImageView.f1807;
                sVGImageView.m2668();
                pictureDrawable = new PictureDrawable(picture);
            } else {
                if (picture == null) {
                    return;
                }
                Method method2 = SVGImageView.f1807;
                sVGImageView.m2668();
                pictureDrawable = new PictureDrawable(picture);
            }
        } else {
            if (picture == null) {
                return;
            }
            Method method3 = SVGImageView.f1807;
            sVGImageView.m2668();
            pictureDrawable = new PictureDrawable(picture);
        }
        sVGImageView.setImageDrawable(pictureDrawable);
    }
}
