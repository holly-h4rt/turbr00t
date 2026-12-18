package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.core.widget.ContentLoadingProgressBar;
import i.vw;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ int f1042 = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final vw f1043;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final vw f1044;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [i.vw] */
    /* JADX WARN: Type inference failed for: r2v2, types: [i.vw] */
    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        final int i2 = 0;
        this.f1043 = new Runnable(this) { // from class: i.vw

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ContentLoadingProgressBar f15455;

            {
                this.f15455 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3;
                int i4 = i2;
                ContentLoadingProgressBar contentLoadingProgressBar = this.f15455;
                if (i4 != 0) {
                    int i5 = ContentLoadingProgressBar.f1042;
                    System.currentTimeMillis();
                    i3 = 0;
                } else {
                    int i6 = ContentLoadingProgressBar.f1042;
                    i3 = 8;
                }
                contentLoadingProgressBar.setVisibility(i3);
            }
        };
        final int i3 = 1;
        this.f1044 = new Runnable(this) { // from class: i.vw

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ContentLoadingProgressBar f15455;

            {
                this.f15455 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i32;
                int i4 = i3;
                ContentLoadingProgressBar contentLoadingProgressBar = this.f15455;
                if (i4 != 0) {
                    int i5 = ContentLoadingProgressBar.f1042;
                    System.currentTimeMillis();
                    i32 = 0;
                } else {
                    int i6 = ContentLoadingProgressBar.f1042;
                    i32 = 8;
                }
                contentLoadingProgressBar.setVisibility(i32);
            }
        };
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.f1043);
        removeCallbacks(this.f1044);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1043);
        removeCallbacks(this.f1044);
    }
}
