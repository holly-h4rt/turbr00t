package i;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class u6 extends l43 implements Animatable {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Context f14466;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public r6 f14465 = null;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public ArrayList f14462 = null;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final q6 f14463 = new q6(this);

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final s6 f14464 = new Drawable.ConstantState();

    /* JADX WARN: Type inference failed for: r1v1, types: [android.graphics.drawable.Drawable$ConstantState, i.s6] */
    public u6(Context context, int i2) {
        this.f14466 = context;
    }

    @Override // i.l43, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        s6 s6Var = this.f14464;
        s6Var.f13366.draw(canvas);
        if (s6Var.f13365.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.getAlpha() : this.f14464.f13366.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f14464.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.getColorFilter() : this.f14464.f13366.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f8804 != null) {
            return new t6(this.f8804.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f14464.f13366.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f14464.f13366.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.getOpacity() : this.f14464.f13366.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00b8, code lost:
    
        r8 = r3.f13365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ba, code lost:
    
        if (r8 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00bc, code lost:
    
        r8 = new android.animation.AnimatorSet();
        r3.f13365 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00c3, code lost:
    
        r8.playTogether(r3.f13367);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c8, code lost:
    
        return;
     */
    /* JADX WARN: Type inference failed for: r7v8, types: [i.df2, i.aa] */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray obtainAttributes;
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            s6 s6Var = this.f14464;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    obtainAttributes = uv2.m9577(resources, theme, attributeSet, ji.f7827);
                    int resourceId = obtainAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        u43 u43Var = new u43();
                        WeakHashMap weakHashMap = t52.f13826;
                        u43Var.f8804 = resources.getDrawable(resourceId, theme);
                        u43Var.f14436 = false;
                        u43Var.setCallback(this.f14463);
                        u43 u43Var2 = s6Var.f13366;
                        if (u43Var2 != null) {
                            u43Var2.setCallback(null);
                        }
                        s6Var.f13366 = u43Var;
                    }
                } else if ("target".equals(name)) {
                    obtainAttributes = resources.obtainAttributes(attributeSet, ji.f7828);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f14466;
                        if (context == null) {
                            obtainAttributes.recycle();
                            jk.m6318("Context can't be null when inflating animators");
                            return;
                        }
                        Animator loadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        loadAnimator.setTarget(s6Var.f13366.f14438.f13347.f12721.get(string));
                        if (s6Var.f13367 == null) {
                            s6Var.f13367 = new ArrayList();
                            s6Var.f13364 = new df2(0);
                        }
                        s6Var.f13367.add(loadAnimator);
                        s6Var.f13364.put(loadAnimator, string);
                    }
                } else {
                    continue;
                }
                obtainAttributes.recycle();
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.isAutoMirrored() : this.f14464.f13366.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f8804;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f14464.f13365.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.isStateful() : this.f14464.f13366.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f14464.f13366.setBounds(rect);
        }
    }

    @Override // i.l43, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i2) {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.setLevel(i2) : this.f14464.f13366.setLevel(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f8804;
        return drawable != null ? drawable.setState(iArr) : this.f14464.f13366.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else {
            this.f14464.f13366.setAlpha(i2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.f14464.f13366.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f14464.f13366.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i2) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setTint(i2);
        } else {
            this.f14464.f13366.setTint(i2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.f14464.f13366.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.f14464.f13366.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.f14464.f13366.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        s6 s6Var = this.f14464;
        if (s6Var.f13365.isStarted()) {
            return;
        }
        s6Var.f13365.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f8804;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f14464.f13365.end();
        }
    }
}
