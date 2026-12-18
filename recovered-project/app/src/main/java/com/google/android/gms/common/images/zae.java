package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.base.zai;
import i.m31;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class zae extends zag {
    private final WeakReference zac;

    public zae(ImageView imageView, int i2) {
        super(Uri.EMPTY, i2);
        Asserts.checkNotNull(imageView);
        this.zac = new WeakReference(imageView);
    }

    public zae(ImageView imageView, Uri uri) {
        super(uri, 0);
        Asserts.checkNotNull(imageView);
        this.zac = new WeakReference(imageView);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zae) {
            ImageView imageView = (ImageView) this.zac.get();
            ImageView imageView2 = (ImageView) ((zae) obj).zac.get();
            if (imageView2 != null && imageView != null && Objects.equal(imageView2, imageView)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // com.google.android.gms.common.images.zag
    public final void zaa(Drawable drawable, boolean z, boolean z2, boolean z3) {
        ImageView imageView = (ImageView) this.zac.get();
        if (imageView != null) {
            if (z2 || z3 || !(imageView instanceof zai)) {
                boolean z4 = (z2 || z) ? false : true;
                if (z4) {
                    Drawable drawable2 = imageView.getDrawable();
                    if (drawable2 == null) {
                        drawable2 = null;
                    } else if (drawable2 instanceof com.google.android.gms.internal.base.zah) {
                        drawable2 = ((com.google.android.gms.internal.base.zah) drawable2).zab();
                    }
                    drawable = new com.google.android.gms.internal.base.zah(drawable2, drawable);
                }
                imageView.setImageDrawable(drawable);
                if (!(imageView instanceof zai)) {
                    if (drawable == null || !z4) {
                        return;
                    }
                    ((com.google.android.gms.internal.base.zah) drawable).zac(m31.DEFAULT_SWIPE_ANIMATION_DURATION);
                    return;
                }
            }
            throw null;
        }
    }
}
