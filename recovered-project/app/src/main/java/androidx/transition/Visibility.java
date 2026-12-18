package androidx.transition;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.turbr00t.idm.R;
import i.bd3;
import i.ct2;
import i.e93;
import i.et2;
import i.ft2;
import i.j93;
import i.jk;
import i.k93;
import i.l93;
import i.uv2;
import i.z83;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class Visibility extends Transition {
    public static final int MODE_IN = 1;
    public static final int MODE_OUT = 2;
    private static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
    private int mMode;
    static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
    private static final String PROPNAME_PARENT = "android:visibility:parent";
    private static final String[] sTransitionProperties = {PROPNAME_VISIBILITY, PROPNAME_PARENT};

    public Visibility() {
        this.mMode = 3;
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMode = 3;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bd3.f3216);
        int m9579 = uv2.m9579(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        obtainStyledAttributes.recycle();
        if (m9579 != 0) {
            setMode(m9579);
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m2588(ft2 ft2Var) {
        int visibility = ft2Var.f5772.getVisibility();
        HashMap hashMap = ft2Var.f5773;
        hashMap.put(PROPNAME_VISIBILITY, Integer.valueOf(visibility));
        hashMap.put(PROPNAME_PARENT, ft2Var.f5772.getParent());
        int[] iArr = new int[2];
        ft2Var.f5772.getLocationOnScreen(iArr);
        hashMap.put(PROPNAME_SCREEN_LOCATION, iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
    
        if (r8 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0071, code lost:
    
        r0.f8891 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        if (r9 == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
    
        if (r0.f8893 == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (r0.f8890 == 0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, i.l93] */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static l93 m2589(ft2 ft2Var, ft2 ft2Var2) {
        ?? obj = new Object();
        obj.f8892 = false;
        obj.f8891 = false;
        ViewGroup viewGroup = null;
        if (ft2Var != null) {
            HashMap hashMap = ft2Var.f5773;
            if (hashMap.containsKey(PROPNAME_VISIBILITY)) {
                obj.f8893 = ((Integer) hashMap.get(PROPNAME_VISIBILITY)).intValue();
                obj.f8888 = (ViewGroup) hashMap.get(PROPNAME_PARENT);
                if (ft2Var2 != null) {
                    HashMap hashMap2 = ft2Var2.f5773;
                    if (hashMap2.containsKey(PROPNAME_VISIBILITY)) {
                        obj.f8890 = ((Integer) hashMap2.get(PROPNAME_VISIBILITY)).intValue();
                        viewGroup = (ViewGroup) hashMap2.get(PROPNAME_PARENT);
                        obj.f8889 = viewGroup;
                        if (ft2Var != null) {
                            if (ft2Var2 != null) {
                                int i2 = obj.f8893;
                                int i3 = obj.f8890;
                                if (i2 == i3) {
                                    ViewGroup viewGroup2 = obj.f8888;
                                    if (viewGroup2 != viewGroup) {
                                        if (viewGroup != null) {
                                        }
                                        obj.f8891 = false;
                                    }
                                } else {
                                    if (i2 != 0) {
                                    }
                                    obj.f8891 = false;
                                }
                                obj.f8892 = true;
                            }
                            if (ft2Var2 == null) {
                            }
                        }
                        return obj;
                    }
                }
                obj.f8890 = -1;
                obj.f8889 = viewGroup;
                if (ft2Var != null) {
                }
                return obj;
            }
        }
        obj.f8893 = -1;
        obj.f8888 = null;
        if (ft2Var2 != null) {
        }
        obj.f8890 = -1;
        obj.f8889 = viewGroup;
        if (ft2Var != null) {
        }
        return obj;
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(ft2 ft2Var) {
        m2588(ft2Var);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(ft2 ft2Var) {
        m2588(ft2Var);
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, ft2 ft2Var, ft2 ft2Var2) {
        l93 m2589 = m2589(ft2Var, ft2Var2);
        if (!m2589.f8892 || (m2589.f8888 == null && m2589.f8889 == null)) {
            return null;
        }
        boolean z = m2589.f8891;
        int i2 = m2589.f8893;
        int i3 = m2589.f8890;
        return z ? onAppear(viewGroup, ft2Var, i2, ft2Var2, i3) : onDisappear(viewGroup, ft2Var, i2, ft2Var2, i3);
    }

    public int getMode() {
        return this.mMode;
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    @Override // androidx.transition.Transition
    public boolean isTransitionRequired(ft2 ft2Var, ft2 ft2Var2) {
        if (ft2Var != null ? ft2Var2 == null || ft2Var2.f5773.containsKey(PROPNAME_VISIBILITY) == ft2Var.f5773.containsKey(PROPNAME_VISIBILITY) : ft2Var2 != null) {
            l93 m2589 = m2589(ft2Var, ft2Var2);
            if (m2589.f8892 && (m2589.f8893 == 0 || m2589.f8890 == 0)) {
                return true;
            }
        }
        return false;
    }

    public boolean isVisible(ft2 ft2Var) {
        if (ft2Var != null) {
            HashMap hashMap = ft2Var.f5773;
            int intValue = ((Integer) hashMap.get(PROPNAME_VISIBILITY)).intValue();
            View view = (View) hashMap.get(PROPNAME_PARENT);
            if (intValue == 0 && view != null) {
                return true;
            }
        }
        return false;
    }

    public Animator onAppear(ViewGroup viewGroup, View view, ft2 ft2Var, ft2 ft2Var2) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (m2589(getMatchedTransitionValues(r4, false), getTransitionValues(r4, false)).f8892 == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator onAppear(ViewGroup viewGroup, ft2 ft2Var, int i2, ft2 ft2Var2, int i3) {
        if ((this.mMode & 1) == 1 && ft2Var2 != null) {
            if (ft2Var == null) {
                View view = (View) ft2Var2.f5772.getParent();
            }
            return onAppear(viewGroup, ft2Var2.f5772, ft2Var, ft2Var2);
        }
        return null;
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, ft2 ft2Var, ft2 ft2Var2) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x01b1, code lost:
    
        if (r21.mCanRemoveViews != false) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator onDisappear(ViewGroup viewGroup, ft2 ft2Var, int i2, ft2 ft2Var2, int i3) {
        boolean z;
        View view;
        char c;
        int i4;
        View view2;
        int i5;
        ViewGroup viewGroup2;
        Bitmap bitmap;
        if ((this.mMode & 2) == 2 && ft2Var != null) {
            View view3 = ft2Var.f5772;
            View view4 = ft2Var2 != null ? ft2Var2.f5772 : null;
            View view5 = (View) view3.getTag(R.id.save_overlay_view);
            int i6 = 1;
            if (view5 != null) {
                c = 1;
                view2 = null;
                i4 = 0;
            } else {
                if (view4 != null) {
                    if (view4.getParent() == null) {
                        view5 = view4;
                        view4 = null;
                    } else if (i3 == 4 || view3 == view4) {
                        view5 = null;
                    }
                    z = false;
                    if (z) {
                        if (view3.getParent() == null) {
                            view = view4;
                            c = 1;
                            i4 = 0;
                        } else if (view3.getParent() instanceof View) {
                            View view6 = (View) view3.getParent();
                            if (m2589(getTransitionValues(view6, true), getMatchedTransitionValues(view6, true)).f8892) {
                                view = view4;
                                c = 1;
                                i4 = 0;
                                int id = view6.getId();
                                if (view6.getParent() == null) {
                                    if (id != -1) {
                                        if (viewGroup.findViewById(id) != null) {
                                        }
                                    }
                                }
                            } else {
                                Matrix matrix = new Matrix();
                                matrix.setTranslate(-view6.getScrollX(), -view6.getScrollY());
                                e93 e93Var = z83.f17189;
                                e93Var.mo5102(view3, matrix);
                                e93Var.mo5100(viewGroup, matrix);
                                RectF rectF = new RectF(0.0f, 0.0f, view3.getWidth(), view3.getHeight());
                                matrix.mapRect(rectF);
                                int round = Math.round(rectF.left);
                                int round2 = Math.round(rectF.top);
                                int round3 = Math.round(rectF.right);
                                c = 1;
                                int round4 = Math.round(rectF.bottom);
                                i4 = 0;
                                ImageView imageView = new ImageView(view3.getContext());
                                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                boolean isAttachedToWindow = view3.isAttachedToWindow();
                                boolean z2 = viewGroup != null && viewGroup.isAttachedToWindow();
                                if (isAttachedToWindow) {
                                    view = view4;
                                    i5 = 0;
                                    viewGroup2 = null;
                                } else if (z2) {
                                    ViewGroup viewGroup3 = (ViewGroup) view3.getParent();
                                    int indexOfChild = viewGroup3.indexOfChild(view3);
                                    viewGroup.getOverlay().add(view3);
                                    view = view4;
                                    i5 = indexOfChild;
                                    viewGroup2 = viewGroup3;
                                } else {
                                    view = view4;
                                    bitmap = null;
                                    if (bitmap != null) {
                                        imageView.setImageBitmap(bitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
                                    imageView.layout(round, round2, round3, round4);
                                    view5 = imageView;
                                }
                                int round5 = Math.round(rectF.width());
                                int round6 = Math.round(rectF.height());
                                if (round5 <= 0 || round6 <= 0) {
                                    bitmap = null;
                                } else {
                                    float min = Math.min(1.0f, 1048576.0f / (round5 * round6));
                                    int round7 = Math.round(round5 * min);
                                    int round8 = Math.round(round6 * min);
                                    matrix.postTranslate(-rectF.left, -rectF.top);
                                    matrix.postScale(min, min);
                                    if (et2.f5207) {
                                        Picture picture = new Picture();
                                        Canvas beginRecording = picture.beginRecording(round7, round8);
                                        beginRecording.concat(matrix);
                                        view3.draw(beginRecording);
                                        picture.endRecording();
                                        bitmap = ct2.m4074(picture);
                                    } else {
                                        bitmap = Bitmap.createBitmap(round7, round8, Bitmap.Config.ARGB_8888);
                                        Canvas canvas = new Canvas(bitmap);
                                        canvas.concat(matrix);
                                        view3.draw(canvas);
                                    }
                                }
                                if (!isAttachedToWindow) {
                                    viewGroup.getOverlay().remove(view3);
                                    viewGroup2.addView(view3, i5);
                                }
                                if (bitmap != null) {
                                }
                                imageView.measure(View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
                                imageView.layout(round, round2, round3, round4);
                                view5 = imageView;
                            }
                            i6 = i4;
                            view2 = view;
                        }
                        view5 = view3;
                        i6 = i4;
                        view2 = view;
                    }
                    view = view4;
                    c = 1;
                    i4 = 0;
                    i6 = i4;
                    view2 = view;
                }
                z = true;
                view4 = null;
                view5 = null;
                if (z) {
                }
                view = view4;
                c = 1;
                i4 = 0;
                i6 = i4;
                view2 = view;
            }
            if (view5 != null) {
                if (i6 == 0) {
                    int[] iArr = (int[]) ft2Var.f5773.get(PROPNAME_SCREEN_LOCATION);
                    int i7 = iArr[i4];
                    int i8 = iArr[c];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr2);
                    view5.offsetLeftAndRight((i7 - iArr2[i4]) - view5.getLeft());
                    view5.offsetTopAndBottom((i8 - iArr2[c]) - view5.getTop());
                    viewGroup.getOverlay().add(view5);
                }
                Animator onDisappear = onDisappear(viewGroup, view5, ft2Var, ft2Var2);
                if (i6 != 0) {
                    return onDisappear;
                }
                if (onDisappear == null) {
                    viewGroup.getOverlay().remove(view5);
                    return onDisappear;
                }
                view3.setTag(R.id.save_overlay_view, view5);
                k93 k93Var = new k93(this, viewGroup, view5, view3);
                onDisappear.addListener(k93Var);
                onDisappear.addPauseListener(k93Var);
                getRootTransition().addListener(k93Var);
                return onDisappear;
            }
            if (view2 != null) {
                int visibility = view2.getVisibility();
                z83.m10339(view2, i4);
                Animator onDisappear2 = onDisappear(viewGroup, view2, ft2Var, ft2Var2);
                if (onDisappear2 == null) {
                    z83.m10339(view2, visibility);
                    return onDisappear2;
                }
                j93 j93Var = new j93(i3, view2);
                onDisappear2.addListener(j93Var);
                getRootTransition().addListener(j93Var);
                return onDisappear2;
            }
        }
        return null;
    }

    public void setMode(int i2) {
        if ((i2 & (-4)) == 0) {
            this.mMode = i2;
        } else {
            jk.m6316("Only MODE_IN and MODE_OUT flags are allowed");
        }
    }
}
