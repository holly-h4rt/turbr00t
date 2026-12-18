package i;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class l63 {

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final l31 f8822 = new l31(3);

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f8823;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final OverScroller f8824;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final k63 f8825;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final float f8826;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f8827;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f8828;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public VelocityTracker f8829;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f8830;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f8831;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float[] f8832;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public float[] f8833;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float[] f8834;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int[] f8835;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int[] f8836;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float[] f8837;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int[] f8838;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f8839;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f8840;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public Interpolator f8842;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final ViewGroup f8844;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public View f8845;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f8846;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f8841 = -1;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final zh1 f8843 = new zh1(this, 24);

    public l63(Context context, ViewGroup viewGroup, k63 k63Var) {
        if (viewGroup == null) {
            jk.m6313("Parent view may not be null");
            throw null;
        }
        if (k63Var == null) {
            jk.m6313("Callback may not be null");
            throw null;
        }
        this.f8844 = viewGroup;
        this.f8825 = k63Var;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i2 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f8830 = i2;
        this.f8831 = i2;
        this.f8839 = viewConfiguration.getScaledTouchSlop();
        this.f8826 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f8827 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f8842 = f8822;
        this.f8824 = new OverScroller(context, new im1(this, 3));
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static boolean m6685(View view, int i2, int i3) {
        return view != null && i2 >= view.getLeft() && i2 < view.getRight() && i3 >= view.getTop() && i3 < view.getBottom();
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static l63 m6686(ViewGroup viewGroup, float f, k63 k63Var) {
        l63 l63Var = new l63(viewGroup.getContext(), viewGroup, k63Var);
        l63Var.f8839 = (int) ((1.0f / f) * l63Var.f8839);
        return l63Var;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m6687(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i2 = 0; i2 < pointerCount; i2++) {
            int pointerId = motionEvent.getPointerId(i2);
            if ((this.f8828 & (1 << pointerId)) != 0) {
                float x = motionEvent.getX(i2);
                float y = motionEvent.getY(i2);
                this.f8833[pointerId] = x;
                this.f8837[pointerId] = y;
            }
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m6688(int i2) {
        this.f8844.removeCallbacks(this.f8843);
        if (this.f8840 != i2) {
            this.f8840 = i2;
            this.f8825.onViewDragStateChanged(i2);
            if (this.f8840 == 0) {
                this.f8845 = null;
            }
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final boolean m6689(int i2, int i3) {
        if (this.f8846) {
            return m6692(i2, i3, (int) this.f8829.getXVelocity(this.f8841), (int) this.f8829.getYVelocity(this.f8841));
        }
        jk.m6318("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
        return false;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m6690(MotionEvent motionEvent) {
        int findPointerIndex;
        int i2;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m6701();
        }
        VelocityTracker velocityTracker = this.f8829;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            this.f8829 = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        k63 k63Var = this.f8825;
        int i3 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View m6698 = m6698((int) x, (int) y);
            m6693(x, y, pointerId);
            m6704(pointerId, m6698);
            int i4 = this.f8823 & this.f8838[pointerId];
            if (i4 != 0) {
                k63Var.onEdgeTouched(i4, pointerId);
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.f8840 == 1) {
                    int i5 = this.f8841;
                    if ((this.f8828 & (1 << i5)) == 0 || (findPointerIndex = motionEvent.findPointerIndex(i5)) == -1) {
                        return;
                    }
                    float x2 = motionEvent.getX(findPointerIndex);
                    float y2 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f8833;
                    int i6 = this.f8841;
                    int i7 = (int) (x2 - fArr[i6]);
                    int i8 = (int) (y2 - this.f8837[i6]);
                    int left = this.f8845.getLeft() + i7;
                    int top = this.f8845.getTop() + i8;
                    int left2 = this.f8845.getLeft();
                    int top2 = this.f8845.getTop();
                    if (i7 != 0) {
                        left = k63Var.clampViewPositionHorizontal(this.f8845, left, i7);
                        u53 u53Var = i63.f7043;
                        this.f8845.offsetLeftAndRight(left - left2);
                    }
                    int i9 = left;
                    if (i8 != 0) {
                        top = k63Var.clampViewPositionVertical(this.f8845, top, i8);
                        u53 u53Var2 = i63.f7043;
                        this.f8845.offsetTopAndBottom(top - top2);
                    }
                    int i10 = top;
                    if (i7 != 0 || i8 != 0) {
                        this.f8825.onViewPositionChanged(this.f8845, i9, i10, i9 - left2, i10 - top2);
                    }
                } else {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i3 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i3);
                        if ((this.f8828 & (1 << pointerId2)) != 0) {
                            float x3 = motionEvent.getX(i3);
                            float y3 = motionEvent.getY(i3);
                            float f = x3 - this.f8834[pointerId2];
                            float f2 = y3 - this.f8832[pointerId2];
                            m6694(f, f2, pointerId2);
                            if (this.f8840 == 1) {
                                break;
                            }
                            View m66982 = m6698((int) x3, (int) y3);
                            if (m6695(f, f2, m66982) && m6704(pointerId2, m66982)) {
                                break;
                            }
                        }
                        i3++;
                    }
                }
                m6687(motionEvent);
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId3 = motionEvent.getPointerId(actionIndex);
                    float x4 = motionEvent.getX(actionIndex);
                    float y4 = motionEvent.getY(actionIndex);
                    m6693(x4, y4, pointerId3);
                    if (this.f8840 != 0) {
                        if (m6685(this.f8845, (int) x4, (int) y4)) {
                            m6704(pointerId3, this.f8845);
                            return;
                        }
                        return;
                    } else {
                        m6704(pointerId3, m6698((int) x4, (int) y4));
                        int i11 = this.f8823 & this.f8838[pointerId3];
                        if (i11 != 0) {
                            k63Var.onEdgeTouched(i11, pointerId3);
                            return;
                        }
                        return;
                    }
                }
                if (actionMasked == 6) {
                    int pointerId4 = motionEvent.getPointerId(actionIndex);
                    if (this.f8840 == 1 && pointerId4 == this.f8841) {
                        int pointerCount2 = motionEvent.getPointerCount();
                        while (true) {
                            if (i3 >= pointerCount2) {
                                i2 = -1;
                                break;
                            }
                            int pointerId5 = motionEvent.getPointerId(i3);
                            if (pointerId5 != this.f8841) {
                                View m66983 = m6698((int) motionEvent.getX(i3), (int) motionEvent.getY(i3));
                                View view = this.f8845;
                                if (m66983 == view && m6704(pointerId5, view)) {
                                    i2 = this.f8841;
                                    break;
                                }
                            }
                            i3++;
                        }
                        if (i2 == -1) {
                            m6691();
                        }
                    }
                    m6696(pointerId4);
                    return;
                }
                return;
            }
            if (this.f8840 == 1) {
                this.f8846 = true;
                k63Var.onViewReleased(this.f8845, 0.0f, 0.0f);
                this.f8846 = false;
                if (this.f8840 == 1) {
                    m6688(0);
                }
            }
        } else if (this.f8840 == 1) {
            m6691();
        }
        m6701();
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m6691() {
        VelocityTracker velocityTracker = this.f8829;
        float f = this.f8826;
        velocityTracker.computeCurrentVelocity(1000, f);
        float xVelocity = this.f8829.getXVelocity(this.f8841);
        float f2 = this.f8827;
        float abs = Math.abs(xVelocity);
        if (abs < f2) {
            xVelocity = 0.0f;
        } else if (abs > f) {
            xVelocity = xVelocity > 0.0f ? f : -f;
        }
        float yVelocity = this.f8829.getYVelocity(this.f8841);
        float f3 = this.f8827;
        float abs2 = Math.abs(yVelocity);
        if (abs2 < f3) {
            f = 0.0f;
        } else if (abs2 <= f) {
            f = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f = -f;
        }
        this.f8846 = true;
        this.f8825.onViewReleased(this.f8845, xVelocity, f);
        this.f8846 = false;
        if (this.f8840 == 1) {
            m6688(0);
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final boolean m6692(int i2, int i3, int i4, int i5) {
        float f;
        float f2;
        float f3;
        float f4;
        int left = this.f8845.getLeft();
        int top = this.f8845.getTop();
        int i6 = i2 - left;
        int i7 = i3 - top;
        OverScroller overScroller = this.f8824;
        if (i6 == 0 && i7 == 0) {
            overScroller.abortAnimation();
            m6688(0);
            return false;
        }
        View view = this.f8845;
        int i8 = (int) this.f8827;
        int i9 = (int) this.f8826;
        int abs = Math.abs(i4);
        if (abs < i8) {
            i4 = 0;
        } else if (abs > i9) {
            i4 = i4 > 0 ? i9 : -i9;
        }
        int i10 = (int) this.f8827;
        int abs2 = Math.abs(i5);
        if (abs2 < i10) {
            i5 = 0;
        } else if (abs2 > i9) {
            i5 = i5 > 0 ? i9 : -i9;
        }
        int abs3 = Math.abs(i6);
        int abs4 = Math.abs(i7);
        int abs5 = Math.abs(i4);
        int abs6 = Math.abs(i5);
        int i11 = abs5 + abs6;
        int i12 = abs3 + abs4;
        if (i4 != 0) {
            f = abs5;
            f2 = i11;
        } else {
            f = abs3;
            f2 = i12;
        }
        float f5 = f / f2;
        if (i5 != 0) {
            f3 = abs6;
            f4 = i11;
        } else {
            f3 = abs4;
            f4 = i12;
        }
        float f6 = f3 / f4;
        k63 k63Var = this.f8825;
        this.f8842 = f8822;
        overScroller.startScroll(left, top, i6, i7, (int) ((m6699(i7, i5, k63Var.getViewVerticalDragRange(view)) * f6) + (m6699(i6, i4, k63Var.getViewHorizontalDragRange(view)) * f5)));
        m6688(2);
        return true;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m6693(float f, float f2, int i2) {
        float[] fArr = this.f8834;
        if (fArr == null || fArr.length <= i2) {
            int i3 = i2 + 1;
            float[] fArr2 = new float[i3];
            float[] fArr3 = new float[i3];
            float[] fArr4 = new float[i3];
            float[] fArr5 = new float[i3];
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f8832;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f8833;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f8837;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f8838;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f8835;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f8836;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f8834 = fArr2;
            this.f8832 = fArr3;
            this.f8833 = fArr4;
            this.f8837 = fArr5;
            this.f8838 = iArr;
            this.f8835 = iArr2;
            this.f8836 = iArr3;
            fArr = fArr2;
        }
        this.f8833[i2] = f;
        fArr[i2] = f;
        float[] fArr9 = this.f8832;
        this.f8837[i2] = f2;
        fArr9[i2] = f2;
        int[] iArr7 = this.f8838;
        int i4 = (int) f;
        int i5 = (int) f2;
        ViewGroup viewGroup = this.f8844;
        int i6 = i4 < viewGroup.getLeft() + this.f8831 ? 1 : 0;
        if (i5 < viewGroup.getTop() + this.f8831) {
            i6 |= 4;
        }
        if (i4 > viewGroup.getRight() - this.f8831) {
            i6 |= 2;
        }
        if (i5 > viewGroup.getBottom() - this.f8831) {
            i6 |= 8;
        }
        iArr7[i2] = i6;
        this.f8828 |= 1 << i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v1, types: [i.k63] */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m6694(float f, float f2, int i2) {
        boolean m6697 = m6697(f, f2, i2, 1);
        boolean z = m6697;
        if (m6697(f2, f, i2, 4)) {
            z = (m6697 ? 1 : 0) | 4;
        }
        boolean z2 = z;
        if (m6697(f, f2, i2, 2)) {
            z2 = (z ? 1 : 0) | 2;
        }
        ?? r0 = z2;
        if (m6697(f2, f, i2, 8)) {
            r0 = (z2 ? 1 : 0) | 8;
        }
        if (r0 != 0) {
            int[] iArr = this.f8835;
            iArr[i2] = iArr[i2] | r0;
            this.f8825.onEdgeDragStarted(r0, i2);
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m6695(float f, float f2, View view) {
        if (view == null) {
            return false;
        }
        k63 k63Var = this.f8825;
        boolean z = k63Var.getViewHorizontalDragRange(view) > 0;
        boolean z2 = k63Var.getViewVerticalDragRange(view) > 0;
        if (z) {
            int i2 = this.f8839;
            if (z2) {
                if ((f2 * f2) + (f * f) <= i2 * i2) {
                    return false;
                }
            } else if (Math.abs(f) <= i2) {
                return false;
            }
        } else if (!z2 || Math.abs(f2) <= this.f8839) {
            return false;
        }
        return true;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m6696(int i2) {
        float[] fArr = this.f8834;
        if (fArr != null) {
            int i3 = this.f8828;
            int i4 = 1 << i2;
            if ((i3 & i4) != 0) {
                fArr[i2] = 0.0f;
                this.f8832[i2] = 0.0f;
                this.f8833[i2] = 0.0f;
                this.f8837[i2] = 0.0f;
                this.f8838[i2] = 0;
                this.f8835[i2] = 0;
                this.f8836[i2] = 0;
                this.f8828 = (~i4) & i3;
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m6697(float f, float f2, int i2, int i3) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.f8838[i2] & i3) != i3 || (this.f8823 & i3) == 0 || (this.f8836[i2] & i3) == i3 || (this.f8835[i2] & i3) == i3) {
            return false;
        }
        float f3 = this.f8839;
        if (abs <= f3 && abs2 <= f3) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f8825.onEdgeLock(i3)) {
            return (this.f8835[i2] & i3) == 0 && abs > ((float) this.f8839);
        }
        int[] iArr = this.f8836;
        iArr[i2] = iArr[i2] | i3;
        return false;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final View m6698(int i2, int i3) {
        ViewGroup viewGroup = this.f8844;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(this.f8825.getOrderedChildIndex(childCount));
            if (i2 >= childAt.getLeft() && i2 < childAt.getRight() && i3 >= childAt.getTop() && i3 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final int m6699(int i2, int i3, int i4) {
        if (i2 == 0) {
            return 0;
        }
        float width = this.f8844.getWidth() / 2;
        float sin = (((float) Math.sin((Math.min(1.0f, Math.abs(i2) / r3) - 0.5f) * 0.47123894f)) * width) + width;
        int abs = Math.abs(i3);
        return Math.min(abs > 0 ? Math.round(Math.abs(sin / abs) * 1000.0f) << 2 : (int) (((Math.abs(i2) / i4) + 1.0f) * 256.0f), 600);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean m6700() {
        if (this.f8840 == 2) {
            OverScroller overScroller = this.f8824;
            boolean computeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f8845.getLeft();
            int top = currY - this.f8845.getTop();
            if (left != 0) {
                View view = this.f8845;
                u53 u53Var = i63.f7043;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f8845;
                u53 u53Var2 = i63.f7043;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f8825.onViewPositionChanged(this.f8845, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                this.f8844.post(this.f8843);
            }
        }
        return this.f8840 == 2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m6701() {
        this.f8841 = -1;
        float[] fArr = this.f8834;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f8832, 0.0f);
            Arrays.fill(this.f8833, 0.0f);
            Arrays.fill(this.f8837, 0.0f);
            Arrays.fill(this.f8838, 0);
            Arrays.fill(this.f8835, 0);
            Arrays.fill(this.f8836, 0);
            this.f8828 = 0;
        }
        VelocityTracker velocityTracker = this.f8829;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8829 = null;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6702() {
        m6701();
        if (this.f8840 == 2) {
            OverScroller overScroller = this.f8824;
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            overScroller.abortAnimation();
            int currX2 = overScroller.getCurrX();
            int currY2 = overScroller.getCurrY();
            this.f8825.onViewPositionChanged(this.f8845, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        this.f8842 = f8822;
        m6688(0);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m6703(int i2, View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f8844;
        if (parent != viewGroup) {
            jw0.m6366(viewGroup, "captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (", ")");
            return;
        }
        this.f8845 = view;
        this.f8841 = i2;
        this.f8825.onViewCaptured(view, i2);
        m6688(1);
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final boolean m6704(int i2, View view) {
        if (view == this.f8845 && this.f8841 == i2) {
            return true;
        }
        if (view == null || !this.f8825.tryCaptureView(view, i2)) {
            return false;
        }
        this.f8841 = i2;
        m6703(i2, view);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c8, code lost:
    
        if (r13 != r12) goto L45;
     */
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m6705(MotionEvent motionEvent) {
        boolean z;
        View m6698;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m6701();
        }
        VelocityTracker velocityTracker = this.f8829;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            this.f8829 = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        k63 k63Var = this.f8825;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            float x = motionEvent.getX(actionIndex);
                            float y = motionEvent.getY(actionIndex);
                            m6693(x, y, pointerId);
                            int i2 = this.f8840;
                            if (i2 == 0) {
                                int i3 = this.f8838[pointerId] & this.f8823;
                                if (i3 != 0) {
                                    k63Var.onEdgeTouched(i3, pointerId);
                                }
                            } else if (i2 == 2 && (m6698 = m6698((int) x, (int) y)) == this.f8845) {
                                m6704(pointerId, m6698);
                            }
                        } else if (actionMasked == 6) {
                            m6696(motionEvent.getPointerId(actionIndex));
                        }
                    }
                } else if (this.f8834 != null && this.f8832 != null) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i4 = 0; i4 < pointerCount; i4++) {
                        int pointerId2 = motionEvent.getPointerId(i4);
                        if ((this.f8828 & (1 << pointerId2)) != 0) {
                            float x2 = motionEvent.getX(i4);
                            float y2 = motionEvent.getY(i4);
                            float f = x2 - this.f8834[pointerId2];
                            float f2 = y2 - this.f8832[pointerId2];
                            View m66982 = m6698((int) x2, (int) y2);
                            boolean m6695 = m6695(f, f2, m66982);
                            if (m6695) {
                                int left = m66982.getLeft();
                                int i5 = (int) f;
                                int clampViewPositionHorizontal = k63Var.clampViewPositionHorizontal(m66982, left + i5, i5);
                                int top = m66982.getTop();
                                int i6 = (int) f2;
                                int clampViewPositionVertical = k63Var.clampViewPositionVertical(m66982, top + i6, i6);
                                int viewHorizontalDragRange = k63Var.getViewHorizontalDragRange(m66982);
                                int viewVerticalDragRange = k63Var.getViewVerticalDragRange(m66982);
                                if (viewHorizontalDragRange != 0) {
                                    if (viewHorizontalDragRange > 0) {
                                    }
                                }
                                if (viewVerticalDragRange == 0) {
                                    break;
                                }
                                if (viewVerticalDragRange > 0 && clampViewPositionVertical == top) {
                                    break;
                                }
                            }
                            m6694(f, f2, pointerId2);
                            if (this.f8840 == 1) {
                                break;
                            }
                            if (m6695 && m6704(pointerId2, m66982)) {
                                break;
                            }
                        }
                    }
                    m6687(motionEvent);
                }
                z = false;
            }
            m6701();
            z = false;
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            z = false;
            int pointerId3 = motionEvent.getPointerId(0);
            m6693(x3, y3, pointerId3);
            View m66983 = m6698((int) x3, (int) y3);
            if (m66983 == this.f8845 && this.f8840 == 2) {
                m6704(pointerId3, m66983);
            }
            int i7 = this.f8838[pointerId3] & this.f8823;
            if (i7 != 0) {
                k63Var.onEdgeTouched(i7, pointerId3);
            }
        }
        if (this.f8840 != 1) {
            return z;
        }
        return true;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final boolean m6706(View view, int i2, int i3) {
        this.f8845 = view;
        this.f8841 = -1;
        boolean m6692 = m6692(i2, i3, 0, 0);
        if (!m6692 && this.f8840 == 0 && this.f8845 != null) {
            this.f8845 = null;
        }
        return m6692;
    }
}
