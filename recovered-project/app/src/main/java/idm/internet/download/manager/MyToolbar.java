package idm.internet.download.manager;

import acr.browser.lightning.view.OnSwipeListener;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.appcompat.widget.Toolbar;
import com.turbr00t.idm.R;
import i.d43;
import i.j02;
import i.mz;
import i.t52;
import java.lang.reflect.Field;
import java.util.WeakHashMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MyToolbar extends Toolbar implements GestureDetector.OnGestureListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public OnSwipeListener f17967;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public mz f17968;

    public MyToolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m10824(context, attributeSet, R.attr.toolbarStyle);
    }

    public MyToolbar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m10824(context, attributeSet, i2);
    }

    public OnSwipeListener getSwipeListener() {
        return this.f17967;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0069 -> B:13:0x006a). Please report as a decompilation issue!!! */
    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        float y;
        float x;
        try {
            y = motionEvent2.getY() - motionEvent.getY();
            x = motionEvent2.getX() - motionEvent.getX();
        } catch (Throwable unused) {
        }
        if (Math.abs(x) > Math.abs(y)) {
            if (Math.abs(x) > 100.0f && Math.abs(f) > 100.0f) {
                OnSwipeListener onSwipeListener = this.f17967;
                if (x > 0.0f) {
                    if (onSwipeListener != null) {
                        z = onSwipeListener.onSwipeRight(this);
                    }
                } else if (onSwipeListener != null) {
                    z = onSwipeListener.onSwipeLeft(this);
                }
            }
            z = false;
        } else {
            if (Math.abs(y) > 100.0f && Math.abs(f2) > 100.0f) {
                OnSwipeListener onSwipeListener2 = this.f17967;
                if (y > 0.0f) {
                    if (onSwipeListener2 != null) {
                        z = onSwipeListener2.onSwipeBottom(this);
                    }
                } else if (onSwipeListener2 != null) {
                    z = onSwipeListener2.onSwipeTop(this);
                }
            }
            z = false;
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        mz mzVar = this.f17968;
        if (mzVar == null || !((GestureDetector) mzVar.f9939).onTouchEvent(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        Integer m7873 = d43.m4567(getContext()).m7873(null);
        if (drawable != null && m7873 != null) {
            drawable.mutate().setColorFilter(m7873.intValue(), PorterDuff.Mode.SRC_IN);
        }
        super.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setOverflowIcon(Drawable drawable) {
        Integer m7873 = d43.m4567(getContext()).m7873(null);
        if (drawable != null && m7873 != null) {
            drawable.mutate().setColorFilter(m7873.intValue(), PorterDuff.Mode.SRC_IN);
        }
        super.setOverflowIcon(drawable);
    }

    public void setOverflowIconColor(int i2) {
        Drawable overflowIcon = getOverflowIcon();
        if (overflowIcon != null) {
            overflowIcon.mutate().setColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setSwipeListener(OnSwipeListener onSwipeListener) {
        mz mzVar;
        this.f17967 = onSwipeListener;
        if (onSwipeListener == null) {
            mzVar = null;
        } else if (this.f17968 != null) {
            return;
        } else {
            mzVar = new mz(getContext(), this);
        }
        this.f17968 = mzVar;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10824(Context context, AttributeSet attributeSet, int i2) {
        context.obtainStyledAttributes(attributeSet, j02.f7487, i2, 0).recycle();
        try {
            Integer m7872 = d43.m4567(context).m7872(null);
            Integer m7873 = d43.m4567(context).m7873(null);
            if (m7872 != null) {
                setBackgroundColor(m7872.intValue());
            }
            if (m7873 == null) {
                if (d43.m4716(context)) {
                    Resources resources = context.getResources();
                    WeakHashMap weakHashMap = t52.f13826;
                    setOverflowIcon(resources.getDrawable(R.drawable.abc_ic_menu_overflow, null));
                    return;
                }
                return;
            }
            setTitleTextColor(m7873.intValue());
            try {
                Field declaredField = Toolbar.class.getDeclaredField("mCollapseIcon");
                declaredField.setAccessible(true);
                Drawable mutate = context.getResources().getDrawable(R.drawable.ic_action_back_arrow).mutate();
                mutate.setColorFilter(m7873.intValue(), PorterDuff.Mode.SRC_IN);
                declaredField.set(this, mutate);
            } catch (Throwable unused) {
            }
            Resources resources2 = context.getResources();
            WeakHashMap weakHashMap2 = t52.f13826;
            Drawable drawable = resources2.getDrawable(R.drawable.abc_ic_menu_overflow, null);
            if (drawable != null) {
                drawable.mutate().setColorFilter(m7873.intValue(), PorterDuff.Mode.SRC_IN);
                super.setOverflowIcon(drawable);
            }
        } catch (Throwable unused2) {
        }
    }
}
