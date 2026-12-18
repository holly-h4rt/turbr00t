package i;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class c80 extends androidx.recyclerview.widget.o {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final int[] f3599 = {R.attr.listDivider};

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f3600;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Drawable f3601;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Rect f3602 = new Rect();

    public c80(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f3599);
        this.f3601 = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        this.f3600 = 1;
    }

    @Override // androidx.recyclerview.widget.o
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, r32 r32Var) {
        Drawable drawable = this.f3601;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f3600 == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.o
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, r32 r32Var) {
        int height;
        int i2;
        int width;
        int i3;
        if (recyclerView.getLayoutManager() == null || this.f3601 == null) {
            return;
        }
        int i4 = this.f3600;
        Rect rect = this.f3602;
        canvas.save();
        int i5 = 0;
        if (i4 == 1) {
            if (recyclerView.getClipToPadding()) {
                i3 = recyclerView.getPaddingLeft();
                width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                canvas.clipRect(i3, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
            } else {
                width = recyclerView.getWidth();
                i3 = 0;
            }
            int childCount = recyclerView.getChildCount();
            while (i5 < childCount) {
                View childAt = recyclerView.getChildAt(i5);
                recyclerView.getDecoratedBoundsWithMargins(childAt, rect);
                int round = Math.round(childAt.getTranslationY()) + rect.bottom;
                this.f3601.setBounds(i3, round - this.f3601.getIntrinsicHeight(), width, round);
                this.f3601.draw(canvas);
                i5++;
            }
        } else {
            if (recyclerView.getClipToPadding()) {
                i2 = recyclerView.getPaddingTop();
                height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
                canvas.clipRect(recyclerView.getPaddingLeft(), i2, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
            } else {
                height = recyclerView.getHeight();
                i2 = 0;
            }
            int childCount2 = recyclerView.getChildCount();
            while (i5 < childCount2) {
                View childAt2 = recyclerView.getChildAt(i5);
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt2, rect);
                int round2 = Math.round(childAt2.getTranslationX()) + rect.right;
                this.f3601.setBounds(round2 - this.f3601.getIntrinsicWidth(), i2, round2, height);
                this.f3601.draw(canvas);
                i5++;
            }
        }
        canvas.restore();
    }
}
