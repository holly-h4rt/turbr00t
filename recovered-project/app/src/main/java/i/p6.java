package i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.ResourceManagerInternal;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p6 extends Drawable implements Drawable.Callback {

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final /* synthetic */ int f11512 = 0;
    public bd3 O;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f11514;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public m6 f11516;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Rect f11517;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Drawable f11518;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Drawable f11519;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public boolean f11521;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public long f11522;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public q6 f11523;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public long f11524;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public m6 f11525;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public m6 f11527;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean f11528;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f11529;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public zh1 f11530;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f11513 = 255;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f11515 = -1;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f11526 = -1;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f11520 = -1;

    public p6(m6 m6Var, Resources resources) {
        m8066(new m6(m6Var, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01f8, code lost:
    
        r16 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0239, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r25.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0252, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r25.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x025b, code lost:
    
        r5.onStateChange(r5.getState());
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0262, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f4, code lost:
    
        if (r6 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f6, code lost:
    
        r6 = r25.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fb, code lost:
    
        if (r6 != 4) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ff, code lost:
    
        if (r6 != 2) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010b, code lost:
    
        if (r25.getName().equals("vector") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010d, code lost:
    
        r6 = new i.u43();
        r6.inflate(r24, r25, r26, r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0116, code lost:
    
        r6 = android.graphics.drawable.Drawable.createFromXmlInner(r24, r25, r26, r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0133, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r25.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0134, code lost:
    
        if (r6 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0136, code lost:
    
        r9 = r5.f11525;
        r6 = r9.m7171(r6);
        r9.f9432[r6] = r8;
        r9.f9427.m7268(r6, java.lang.Integer.valueOf(r15));
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0163, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r25.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x019a, code lost:
    
        if (r12 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x019c, code lost:
    
        r12 = r25.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01a1, code lost:
    
        if (r12 != 4) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a5, code lost:
    
        if (r12 != 2) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b1, code lost:
    
        if (r25.getName().equals("animated-vector") == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01b3, code lost:
    
        r12 = new i.u6(r0, r10);
        r12.inflate(r24, r25, r26, r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bc, code lost:
    
        r12 = android.graphics.drawable.Drawable.createFromXmlInner(r24, r25, r26, r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01d9, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r25.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01da, code lost:
    
        if (r12 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01dc, code lost:
    
        if (r8 == (-1)) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01de, code lost:
    
        if (r11 == (-1)) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01e0, code lost:
    
        r6 = r5.f11525;
        r9 = r6.m7171(r12);
        r13 = r8;
        r11 = r11;
        r10 = (r13 << 32) | r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01f0, code lost:
    
        if (r15 == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01f2, code lost:
    
        r16 = 8589934592L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01fa, code lost:
    
        r8 = r9;
        r6.f9433.m8803(r10, java.lang.Long.valueOf(r8 | r16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0208, code lost:
    
        if (r15 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x020a, code lost:
    
        r6.f9433.m8803((r11 << 32) | r13, java.lang.Long.valueOf((r8 | 4294967296L) | r16));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static p6 m8062(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        Context context2 = context;
        String name = xmlPullParser.getName();
        if (!name.equals("animated-selector")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
        }
        p6 p6Var = new p6(null, null);
        TypedArray m9577 = uv2.m9577(resources, theme, attributeSet, i02.f6950);
        int i2 = 1;
        p6Var.setVisible(m9577.getBoolean(1, true), true);
        m6 m6Var = p6Var.f11525;
        m6Var.f9419 |= m9577.getChangingConfigurations();
        int i3 = 2;
        m6Var.f9420 = m9577.getBoolean(2, m6Var.f9420);
        int i4 = 3;
        m6Var.f9414 = m9577.getBoolean(3, m6Var.f9414);
        m6Var.f9439 = m9577.getInt(4, m6Var.f9439);
        m6Var.f9440 = m9577.getInt(5, m6Var.f9440);
        ?? r10 = 0;
        p6Var.setDither(m9577.getBoolean(0, m6Var.f9434));
        m6 m6Var2 = p6Var.f11516;
        if (resources != null) {
            m6Var2.f9424 = resources;
            int i5 = resources.getDisplayMetrics().densityDpi;
            if (i5 == 0) {
                i5 = 160;
            }
            int i6 = m6Var2.f9426;
            m6Var2.f9426 = i5;
            if (i6 != i5) {
                m6Var2.f9411 = false;
                m6Var2.f9421 = false;
            }
        } else {
            m6Var2.getClass();
        }
        m9577.recycle();
        int depth2 = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i2 || ((depth = xmlPullParser.getDepth()) < depth2 && next == i4)) {
                break;
            }
            if (next == i3 && depth <= depth2) {
                if (xmlPullParser.getName().equals("item")) {
                    TypedArray m95772 = uv2.m9577(resources, theme, attributeSet, i02.f6949);
                    int resourceId = m95772.getResourceId(r10, r10);
                    int resourceId2 = m95772.getResourceId(i2, -1);
                    Drawable drawable = resourceId2 > 0 ? ResourceManagerInternal.get().getDrawable(context2, resourceId2) : null;
                    m95772.recycle();
                    int attributeCount = attributeSet.getAttributeCount();
                    int[] iArr = new int[attributeCount];
                    int i7 = r10;
                    for (int i8 = i7; i8 < attributeCount; i8++) {
                        int attributeNameResource = attributeSet.getAttributeNameResource(i8);
                        if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                            int i9 = i7 + 1;
                            if (!attributeSet.getAttributeBooleanValue(i8, r10)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr[i7] = attributeNameResource;
                            i7 = i9;
                        }
                    }
                    int[] trimStateSet = StateSet.trimStateSet(iArr, i7);
                } else if (xmlPullParser.getName().equals("transition")) {
                    TypedArray m95773 = uv2.m9577(resources, theme, attributeSet, i02.f6951);
                    int resourceId3 = m95773.getResourceId(2, -1);
                    int resourceId4 = m95773.getResourceId(1, -1);
                    int resourceId5 = m95773.getResourceId(r10, -1);
                    Drawable drawable2 = resourceId5 > 0 ? ResourceManagerInternal.get().getDrawable(context2, resourceId5) : null;
                    boolean z = m95773.getBoolean(3, r10);
                    m95773.recycle();
                } else {
                    continue;
                }
            }
            i2 = 1;
            r10 = 0;
            i3 = 2;
            i4 = 3;
            context2 = context;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        m8070(theme);
        onStateChange(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return this.f11516.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f11519;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f11518;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f11513;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        return this.f11516.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        boolean z;
        m6 m6Var = this.f11516;
        if (!m6Var.f9442) {
            m6Var.m7172();
            m6Var.f9442 = true;
            int i2 = m6Var.f9423;
            Drawable[] drawableArr = m6Var.f9422;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    m6Var.f9436 = true;
                    z = true;
                    break;
                }
                if (drawableArr[i3].getConstantState() == null) {
                    m6Var.f9436 = false;
                    z = false;
                    break;
                }
                i3++;
            }
        } else {
            z = m6Var.f9436;
        }
        if (!z) {
            return null;
        }
        this.f11516.f9419 = getChangingConfigurations();
        return this.f11516;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f11519;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f11517;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        m6 m6Var = this.f11516;
        if (m6Var.f9414) {
            if (!m6Var.f9411) {
                m6Var.m7170();
            }
            return m6Var.f9416;
        }
        Drawable drawable = this.f11519;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        m6 m6Var = this.f11516;
        if (m6Var.f9414) {
            if (!m6Var.f9411) {
                m6Var.m7170();
            }
            return m6Var.f9412;
        }
        Drawable drawable = this.f11519;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        m6 m6Var = this.f11516;
        if (m6Var.f9414) {
            if (!m6Var.f9411) {
                m6Var.m7170();
            }
            return m6Var.f9408;
        }
        Drawable drawable = this.f11519;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        m6 m6Var = this.f11516;
        if (m6Var.f9414) {
            if (!m6Var.f9411) {
                m6Var.m7170();
            }
            return m6Var.f9415;
        }
        Drawable drawable = this.f11519;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f11519;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        m6 m6Var = this.f11516;
        if (m6Var.f9409) {
            return m6Var.f9410;
        }
        m6Var.m7172();
        int i2 = m6Var.f9423;
        Drawable[] drawableArr = m6Var.f9422;
        int opacity = i2 > 0 ? drawableArr[0].getOpacity() : -2;
        for (int i3 = 1; i3 < i2; i3++) {
            opacity = Drawable.resolveOpacity(opacity, drawableArr[i3].getOpacity());
        }
        m6Var.f9410 = opacity;
        m6Var.f9409 = true;
        return opacity;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Drawable drawable = this.f11519;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        m6 m6Var = this.f11516;
        Rect rect2 = null;
        boolean z = false;
        if (!m6Var.f9420) {
            Rect rect3 = m6Var.f9413;
            if (rect3 != null || m6Var.f9421) {
                rect2 = rect3;
            } else {
                m6Var.m7172();
                Rect rect4 = new Rect();
                int i2 = m6Var.f9423;
                Drawable[] drawableArr = m6Var.f9422;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (drawableArr[i3].getPadding(rect4)) {
                        if (rect2 == null) {
                            rect2 = new Rect(0, 0, 0, 0);
                        }
                        int i4 = rect4.left;
                        if (i4 > rect2.left) {
                            rect2.left = i4;
                        }
                        int i5 = rect4.top;
                        if (i5 > rect2.top) {
                            rect2.top = i5;
                        }
                        int i6 = rect4.right;
                        if (i6 > rect2.right) {
                            rect2.right = i6;
                        }
                        int i7 = rect4.bottom;
                        if (i7 > rect2.bottom) {
                            rect2.bottom = i7;
                        }
                    }
                }
                m6Var.f9421 = true;
                m6Var.f9413 = rect2;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            if ((rect2.left | rect2.top | rect2.bottom | rect2.right) != 0) {
                z = true;
            }
        } else {
            Drawable drawable = this.f11519;
            z = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (this.f11516.f9437 && getLayoutDirection() == 1) {
            int i8 = rect.left;
            rect.left = rect.right;
            rect.right = i8;
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        m6 m6Var = this.f11516;
        if (m6Var != null) {
            m6Var.f9409 = false;
            m6Var.f9441 = false;
        }
        if (drawable != this.f11519 || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f11516.f9437;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        m8063();
        bd3 bd3Var = this.O;
        if (bd3Var != null) {
            bd3Var.mo3783();
            this.O = null;
            m8069(this.f11526);
            this.f11526 = -1;
            this.f11520 = -1;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f11521) {
            m8064();
            m6 m6Var = this.f11525;
            m6Var.f9433 = m6Var.f9433.clone();
            m6Var.f9427 = m6Var.f9427.clone();
            this.f11521 = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f11518;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f11519;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i2) {
        m6 m6Var = this.f11516;
        int i3 = this.f11515;
        int i4 = m6Var.f9423;
        Drawable[] drawableArr = m6Var.f9422;
        boolean z = false;
        for (int i5 = 0; i5 < i4; i5++) {
            Drawable drawable = drawableArr[i5];
            if (drawable != null) {
                boolean layoutDirection = drawable.setLayoutDirection(i2);
                if (i5 == i3) {
                    z = layoutDirection;
                }
            }
        }
        m6Var.f9435 = i2;
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i2) {
        Drawable drawable = this.f11518;
        if (drawable != null) {
            return drawable.setLevel(i2);
        }
        Drawable drawable2 = this.f11519;
        if (drawable2 != null) {
            return drawable2.setLevel(i2);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c9, code lost:
    
        if (m8069(r1) != false) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onStateChange(int[] iArr) {
        bd3 l6Var;
        m6 m6Var = this.f11525;
        int m7168 = m6Var.m7168(iArr);
        if (m7168 < 0) {
            m7168 = m6Var.m7168(StateSet.WILD_CARD);
        }
        int i2 = this.f11515;
        boolean z = false;
        z = false;
        if (m7168 != i2) {
            bd3 bd3Var = this.O;
            int i3 = 1;
            if (bd3Var != null) {
                if (m7168 != this.f11526) {
                    if (m7168 == this.f11520 && bd3Var.mo3781()) {
                        bd3Var.mo3784();
                        this.f11526 = this.f11520;
                        this.f11520 = m7168;
                    } else {
                        i2 = this.f11526;
                        bd3Var.mo3783();
                    }
                }
                z = true;
            }
            this.O = null;
            this.f11520 = -1;
            this.f11526 = -1;
            m6 m6Var2 = this.f11525;
            int m7167 = m6Var2.m7167(i2);
            int m71672 = m6Var2.m7167(m7168);
            if (m71672 != 0 && m7167 != 0) {
                long j = m71672 | (m7167 << 32);
                int longValue = (int) ((Long) m6Var2.f9433.m8796(j)).longValue();
                if (longValue >= 0) {
                    boolean z2 = (((Long) m6Var2.f9433.m8796(j)).longValue() & 8589934592L) != 0;
                    m8069(longValue);
                    Drawable drawable = this.f11519;
                    if (drawable instanceof AnimationDrawable) {
                        l6Var = new n6((AnimationDrawable) drawable, (((Long) m6Var2.f9433.m8796(j)).longValue() & 4294967296L) != 0, z2);
                    } else if (drawable instanceof u6) {
                        l6Var = new l6((u6) drawable, i3);
                    } else if (drawable instanceof Animatable) {
                        l6Var = new l6((Animatable) drawable, z ? 1 : 0);
                    }
                    l6Var.mo3782();
                    this.O = l6Var;
                    this.f11520 = i2;
                    this.f11526 = m7168;
                    z = true;
                }
            }
        }
        Drawable drawable2 = this.f11519;
        return drawable2 != null ? z | (drawable2.setState(iArr) ? 1 : 0) : z;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable != this.f11519 || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        if (this.f11514 && this.f11513 == i2) {
            return;
        }
        this.f11514 = true;
        this.f11513 = i2;
        Drawable drawable = this.f11519;
        if (drawable != null) {
            if (this.f11524 == 0) {
                drawable.setAlpha(i2);
            } else {
                m8071(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        m6 m6Var = this.f11516;
        if (m6Var.f9437 != z) {
            m6Var.f9437 = z;
            Drawable drawable = this.f11519;
            if (drawable != null) {
                drawable.setAutoMirrored(z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        m6 m6Var = this.f11516;
        m6Var.f9438 = true;
        if (m6Var.O != colorFilter) {
            m6Var.O = colorFilter;
            Drawable drawable = this.f11519;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z) {
        m6 m6Var = this.f11516;
        if (m6Var.f9434 != z) {
            m6Var.f9434 = z;
            Drawable drawable = this.f11519;
            if (drawable != null) {
                drawable.setDither(z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f2) {
        Drawable drawable = this.f11519;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i2, int i3, int i4, int i5) {
        Rect rect = this.f11517;
        if (rect == null) {
            this.f11517 = new Rect(i2, i3, i4, i5);
        } else {
            rect.set(i2, i3, i4, i5);
        }
        Drawable drawable = this.f11519;
        if (drawable != null) {
            drawable.setHotspotBounds(i2, i3, i4, i5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i2) {
        setTintList(ColorStateList.valueOf(i2));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        m6 m6Var = this.f11516;
        m6Var.f9428 = true;
        if (m6Var.f9430 != colorStateList) {
            m6Var.f9430 = colorStateList;
            this.f11519.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        m6 m6Var = this.f11516;
        m6Var.f9429 = true;
        if (m6Var.f9431 != mode) {
            m6Var.f9431 = mode;
            this.f11519.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean m8067 = m8067(z, z2);
        bd3 bd3Var = this.O;
        if (bd3Var != null && (m8067 || z2)) {
            if (z) {
                bd3Var.mo3782();
            } else {
                jumpToCurrentState();
            }
        }
        return m8067;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f11519 || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m8063() {
        boolean z;
        Drawable drawable = this.f11518;
        boolean z2 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f11518 = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.f11519;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f11514) {
                this.f11519.setAlpha(this.f11513);
            }
        }
        if (this.f11522 != 0) {
            this.f11522 = 0L;
            z = true;
        }
        if (this.f11524 != 0) {
            this.f11524 = 0L;
        } else {
            z2 = z;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Drawable m8064() {
        if (!this.f11528) {
            m8068();
            m6 m6Var = this.f11527;
            m6Var.f9433 = m6Var.f9433.clone();
            m6Var.f9427 = m6Var.f9427.clone();
            this.f11528 = true;
        }
        return this;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m8065(Drawable drawable) {
        q6 q6Var = this.f11523;
        if (q6Var == null) {
            q6Var = new q6();
            this.f11523 = q6Var;
        }
        q6Var.f12050 = drawable.getCallback();
        drawable.setCallback(q6Var);
        try {
            if (this.f11516.f9439 <= 0 && this.f11514) {
                drawable.setAlpha(this.f11513);
            }
            m6 m6Var = this.f11516;
            if (m6Var.f9438) {
                drawable.setColorFilter(m6Var.O);
            } else {
                if (m6Var.f9428) {
                    drawable.setTintList(m6Var.f9430);
                }
                m6 m6Var2 = this.f11516;
                if (m6Var2.f9429) {
                    drawable.setTintMode(m6Var2.f9431);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f11516.f9434);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            drawable.setLayoutDirection(getLayoutDirection());
            drawable.setAutoMirrored(this.f11516.f9437);
            Rect rect = this.f11517;
            if (rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            q6 q6Var2 = this.f11523;
            Drawable.Callback callback = (Drawable.Callback) q6Var2.f12050;
            q6Var2.f12050 = null;
            drawable.setCallback(callback);
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m8066(m6 m6Var) {
        this.f11516 = m6Var;
        int i2 = this.f11515;
        if (i2 >= 0) {
            Drawable m7169 = m6Var.m7169(i2);
            this.f11519 = m7169;
            if (m7169 != null) {
                m8065(m7169);
            }
        }
        this.f11518 = null;
        this.f11527 = m6Var;
        this.f11525 = m6Var;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final boolean m8067(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f11518;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.f11519;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Drawable m8068() {
        if (!this.f11529 && super.mutate() == this) {
            m6 m6Var = new m6(this.f11525, this, null);
            m6Var.f9433 = m6Var.f9433.clone();
            m6Var.f9427 = m6Var.f9427.clone();
            m8066(m6Var);
            this.f11529 = true;
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m8069(int i2) {
        zh1 zh1Var;
        boolean z = false;
        if (i2 != this.f11515) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (this.f11516.f9440 > 0) {
                Drawable drawable = this.f11518;
                if (drawable != null) {
                    drawable.setVisible(false, false);
                }
                Drawable drawable2 = this.f11519;
                if (drawable2 != null) {
                    this.f11518 = drawable2;
                    this.f11522 = this.f11516.f9440 + uptimeMillis;
                } else {
                    this.f11518 = null;
                    this.f11522 = 0L;
                }
            } else {
                Drawable drawable3 = this.f11519;
                if (drawable3 != null) {
                    drawable3.setVisible(false, false);
                }
            }
            if (i2 >= 0) {
                m6 m6Var = this.f11516;
                if (i2 < m6Var.f9423) {
                    Drawable m7169 = m6Var.m7169(i2);
                    this.f11519 = m7169;
                    this.f11515 = i2;
                    if (m7169 != null) {
                        int i3 = this.f11516.f9439;
                        if (i3 > 0) {
                            this.f11524 = uptimeMillis + i3;
                        }
                        m8065(m7169);
                    }
                    z = true;
                    if (this.f11524 == 0 || this.f11522 != 0) {
                        zh1Var = this.f11530;
                        if (zh1Var != null) {
                            this.f11530 = new zh1(this, 7);
                        } else {
                            unscheduleSelf(zh1Var);
                        }
                        m8071(true);
                    }
                    invalidateSelf();
                }
            }
            this.f11519 = null;
            this.f11515 = -1;
            z = true;
            if (this.f11524 == 0) {
            }
            zh1Var = this.f11530;
            if (zh1Var != null) {
            }
            m8071(true);
            invalidateSelf();
        }
        return z;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8070(Resources.Theme theme) {
        m6 m6Var = this.f11516;
        if (theme == null) {
            m6Var.getClass();
            return;
        }
        m6Var.m7172();
        int i2 = m6Var.f9423;
        Drawable[] drawableArr = m6Var.f9422;
        for (int i3 = 0; i3 < i2; i3++) {
            Drawable drawable = drawableArr[i3];
            if (drawable != null && drawable.canApplyTheme()) {
                drawableArr[i3].applyTheme(theme);
                m6Var.f9417 |= drawableArr[i3].getChangingConfigurations();
            }
        }
        Resources resources = theme.getResources();
        if (resources != null) {
            m6Var.f9424 = resources;
            int i4 = resources.getDisplayMetrics().densityDpi;
            if (i4 == 0) {
                i4 = 160;
            }
            int i5 = m6Var.f9426;
            m6Var.f9426 = i4;
            if (i5 != i4) {
                m6Var.f9411 = false;
                m6Var.f9421 = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8071(boolean z) {
        boolean z2;
        Drawable drawable;
        boolean z3 = true;
        this.f11514 = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f11519;
        if (drawable2 != null) {
            long j = this.f11524;
            if (j != 0) {
                if (j <= uptimeMillis) {
                    drawable2.setAlpha(this.f11513);
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j - uptimeMillis) * 255)) / this.f11516.f9439)) * this.f11513) / 255);
                    z2 = true;
                    drawable = this.f11518;
                    if (drawable != null) {
                        long j2 = this.f11522;
                        if (j2 != 0) {
                            if (j2 > uptimeMillis) {
                                drawable.setAlpha(((((int) ((j2 - uptimeMillis) * 255)) / this.f11516.f9440) * this.f11513) / 255);
                                if (z && z3) {
                                    scheduleSelf(this.f11530, uptimeMillis + 16);
                                    return;
                                }
                                return;
                            }
                            drawable.setVisible(false, false);
                            this.f11518 = null;
                        }
                        z3 = z2;
                        if (z) {
                            return;
                        } else {
                            return;
                        }
                    }
                    this.f11522 = 0L;
                    z3 = z2;
                    if (z) {
                    }
                }
            }
            z2 = false;
            drawable = this.f11518;
            if (drawable != null) {
            }
            this.f11522 = 0L;
            z3 = z2;
            if (z) {
            }
        }
        this.f11524 = 0L;
        z2 = false;
        drawable = this.f11518;
        if (drawable != null) {
        }
        this.f11522 = 0L;
        z3 = z2;
        if (z) {
        }
    }
}
