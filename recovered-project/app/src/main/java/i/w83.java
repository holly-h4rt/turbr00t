package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.turbr00t.idm.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w83 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public String f15615;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Context f15618;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f15619;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final e71 f15620;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f15623;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final androidx.constraintlayout.widget.d f15624;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f15627;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f15626 = -1;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f15628 = false;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f15621 = 0;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f15625 = -1;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f15622 = -1;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f15616 = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f15613 = null;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f15614 = -1;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f15617 = -1;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f15610 = -1;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f15611 = -1;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public int f15612 = -1;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f15629 = -1;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f15630 = -1;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
    
        if (r0.equals("CustomMethod") != false) goto L21;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0046. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w83(Context context, XmlResourceParser xmlResourceParser) {
        this.f15618 = context;
        try {
            int eventType = xmlResourceParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (name.equals("ConstraintOverride")) {
                                this.f15624 = androidx.constraintlayout.widget.e.m2216(context, xmlResourceParser);
                                break;
                            }
                            qe3.m8517();
                            xmlResourceParser.getLineNumber();
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                this.f15620 = new e71(context, xmlResourceParser);
                                break;
                            }
                            qe3.m8517();
                            xmlResourceParser.getLineNumber();
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                m9777(context, xmlResourceParser);
                                break;
                            }
                            qe3.m8517();
                            xmlResourceParser.getLineNumber();
                            break;
                        case 366511058:
                            break;
                        case 1791837707:
                            if (name.equals("CustomAttribute")) {
                                ev.m5207(context, xmlResourceParser, this.f15624.f981);
                                break;
                            }
                            qe3.m8517();
                            xmlResourceParser.getLineNumber();
                            break;
                        default:
                            qe3.m8517();
                            xmlResourceParser.getLineNumber();
                            break;
                    }
                } else if (eventType != 3) {
                    continue;
                } else if ("ViewTransition".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public final String toString() {
        return "ViewTransition(" + qe3.O(this.f15618, this.f15627) + ")";
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m9777(Context context, XmlResourceParser xmlResourceParser) {
        int integer;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m02.f9303);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                this.f15627 = obtainStyledAttributes.getResourceId(index, this.f15627);
            } else if (index == 8) {
                if (MotionLayout.f704) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, this.f15623);
                    this.f15623 = resourceId;
                    if (resourceId != -1) {
                    }
                    this.f15615 = obtainStyledAttributes.getString(index);
                } else {
                    if (obtainStyledAttributes.peekValue(index).type != 3) {
                        this.f15623 = obtainStyledAttributes.getResourceId(index, this.f15623);
                    }
                    this.f15615 = obtainStyledAttributes.getString(index);
                }
            } else if (index == 9) {
                this.f15626 = obtainStyledAttributes.getInt(index, this.f15626);
            } else if (index == 12) {
                this.f15628 = obtainStyledAttributes.getBoolean(index, this.f15628);
            } else if (index == 10) {
                this.f15621 = obtainStyledAttributes.getInt(index, this.f15621);
            } else if (index == 4) {
                this.f15625 = obtainStyledAttributes.getInt(index, this.f15625);
            } else if (index == 13) {
                this.f15622 = obtainStyledAttributes.getInt(index, this.f15622);
            } else if (index == 14) {
                this.f15619 = obtainStyledAttributes.getInt(index, this.f15619);
            } else if (index == 7) {
                int i3 = obtainStyledAttributes.peekValue(index).type;
                if (i3 == 1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                    this.f15614 = resourceId2;
                    if (resourceId2 == -1) {
                    }
                    integer = -2;
                } else if (i3 == 3) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f15613 = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f15616 = -1;
                    } else {
                        this.f15614 = obtainStyledAttributes.getResourceId(index, -1);
                        integer = -2;
                    }
                } else {
                    integer = obtainStyledAttributes.getInteger(index, this.f15616);
                }
                this.f15616 = integer;
            } else if (index == 11) {
                this.f15617 = obtainStyledAttributes.getResourceId(index, this.f15617);
            } else if (index == 3) {
                this.f15610 = obtainStyledAttributes.getResourceId(index, this.f15610);
            } else if (index == 6) {
                this.f15611 = obtainStyledAttributes.getResourceId(index, this.f15611);
            } else if (index == 5) {
                this.f15612 = obtainStyledAttributes.getResourceId(index, this.f15612);
            } else if (index == 2) {
                this.f15630 = obtainStyledAttributes.getResourceId(index, this.f15630);
            } else if (index == 1) {
                this.f15629 = obtainStyledAttributes.getInteger(index, this.f15629);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m9778(View view) {
        int i2 = this.f15611;
        boolean z = i2 == -1 || view.getTag(i2) != null;
        int i3 = this.f15612;
        return z && (i3 == -1 || view.getTag(i3) == null);
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [i.e71, java.lang.Object] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9779(ma maVar, MotionLayout motionLayout, int i2, androidx.constraintlayout.widget.e eVar, View... viewArr) {
        Interpolator loadInterpolator;
        Interpolator interpolator;
        Interpolator interpolator2;
        if (this.f15628) {
            return;
        }
        int i3 = this.f15619;
        e71 e71Var = this.f15620;
        int i4 = 0;
        if (i3 != 2) {
            androidx.constraintlayout.widget.d dVar = this.f15624;
            if (i3 == 1) {
                int[] constraintSetIds = motionLayout.getConstraintSetIds();
                int i5 = 0;
                while (i5 < constraintSetIds.length) {
                    int i6 = constraintSetIds[i5];
                    if (i6 != i2) {
                        wm1 wm1Var = motionLayout.f708;
                        androidx.constraintlayout.widget.e m9822 = wm1Var == null ? null : wm1Var.m9822(i6);
                        int length = viewArr.length;
                        for (int i7 = i4; i7 < length; i7++) {
                            androidx.constraintlayout.widget.d m2220 = m9822.m2220(viewArr[i7].getId());
                            if (dVar != null) {
                                jv jvVar = dVar.f982;
                                if (jvVar != null) {
                                    jvVar.m6351(m2220);
                                }
                                m2220.f981.putAll(dVar.f981);
                            }
                        }
                    }
                    i5++;
                    i4 = 0;
                }
            }
            androidx.constraintlayout.widget.e eVar2 = new androidx.constraintlayout.widget.e();
            HashMap hashMap = eVar2.f992;
            hashMap.clear();
            for (Integer num : eVar.f992.keySet()) {
                androidx.constraintlayout.widget.d dVar2 = (androidx.constraintlayout.widget.d) eVar.f992.get(num);
                if (dVar2 != null) {
                    hashMap.put(num, dVar2.clone());
                }
            }
            for (View view : viewArr) {
                androidx.constraintlayout.widget.d m22202 = eVar2.m2220(view.getId());
                if (dVar != null) {
                    jv jvVar2 = dVar.f982;
                    if (jvVar2 != null) {
                        jvVar2.m6351(m22202);
                    }
                    m22202.f981.putAll(dVar.f981);
                }
            }
            motionLayout.m2172(i2, eVar2);
            motionLayout.m2172(R.id.view_transition, eVar);
            motionLayout.setState(R.id.view_transition, -1, -1);
            vm1 vm1Var = new vm1(motionLayout.f708, i2);
            for (View view2 : viewArr) {
                int i8 = this.f15625;
                if (i8 != -1) {
                    vm1Var.f15365 = Math.max(i8, 8);
                }
                vm1Var.f15357 = this.f15621;
                int i9 = this.f15616;
                String str = this.f15613;
                int i10 = this.f15614;
                vm1Var.f15359 = i9;
                vm1Var.f15360 = str;
                vm1Var.f15364 = i10;
                int id = view2.getId();
                if (e71Var != null) {
                    ArrayList arrayList = (ArrayList) e71Var.f4900.get(-1);
                    ?? obj = new Object();
                    obj.f4900 = new HashMap();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        w61 clone = ((w61) it.next()).clone();
                        clone.f15583 = id;
                        obj.m5084(clone);
                    }
                    vm1Var.f15355.add(obj);
                }
            }
            motionLayout.setTransition(vm1Var);
            bt1 bt1Var = new bt1(25, this, viewArr);
            motionLayout.m2171(1.0f);
            motionLayout.f758 = bt1Var;
            return;
        }
        View view3 = viewArr[0];
        jm1 jm1Var = new jm1(view3);
        tm1 tm1Var = jm1Var.f7896;
        tm1Var.f14185 = 0.0f;
        tm1Var.f14184 = 0.0f;
        jm1Var.f7909 = true;
        tm1Var.m9356(view3.getX(), view3.getY(), view3.getWidth(), view3.getHeight());
        jm1Var.f7900.m9356(view3.getX(), view3.getY(), view3.getWidth(), view3.getHeight());
        hm1 hm1Var = jm1Var.f7901;
        hm1Var.getClass();
        view3.getX();
        view3.getY();
        view3.getWidth();
        view3.getHeight();
        hm1Var.f6739 = view3.getVisibility();
        hm1Var.f6733 = view3.getVisibility() != 0 ? 0.0f : view3.getAlpha();
        hm1Var.f6734 = view3.getElevation();
        hm1Var.f6735 = view3.getRotation();
        hm1Var.f6747 = view3.getRotationX();
        hm1Var.f6736 = view3.getRotationY();
        hm1Var.f6748 = view3.getScaleX();
        hm1Var.f6742 = view3.getScaleY();
        hm1Var.f6740 = view3.getPivotX();
        hm1Var.f6741 = view3.getPivotY();
        hm1Var.f6745 = view3.getTranslationX();
        hm1Var.f6746 = view3.getTranslationY();
        hm1Var.f6743 = view3.getTranslationZ();
        hm1 hm1Var2 = jm1Var.f7898;
        hm1Var2.getClass();
        view3.getX();
        view3.getY();
        view3.getWidth();
        view3.getHeight();
        hm1Var2.f6739 = view3.getVisibility();
        hm1Var2.f6733 = view3.getVisibility() == 0 ? view3.getAlpha() : 0.0f;
        hm1Var2.f6734 = view3.getElevation();
        hm1Var2.f6735 = view3.getRotation();
        hm1Var2.f6747 = view3.getRotationX();
        hm1Var2.f6736 = view3.getRotationY();
        hm1Var2.f6748 = view3.getScaleX();
        hm1Var2.f6742 = view3.getScaleY();
        hm1Var2.f6740 = view3.getPivotX();
        hm1Var2.f6741 = view3.getPivotY();
        hm1Var2.f6745 = view3.getTranslationX();
        hm1Var2.f6746 = view3.getTranslationY();
        hm1Var2.f6743 = view3.getTranslationZ();
        ArrayList arrayList2 = (ArrayList) e71Var.f4900.get(-1);
        if (arrayList2 != null) {
            jm1Var.f7910.addAll(arrayList2);
        }
        jm1Var.m6338(motionLayout.getWidth(), motionLayout.getHeight(), System.nanoTime());
        int i11 = this.f15625;
        int i12 = this.f15622;
        int i13 = this.f15626;
        Context context = motionLayout.getContext();
        int i14 = this.f15616;
        if (i14 == -2) {
            loadInterpolator = AnimationUtils.loadInterpolator(context, this.f15614);
        } else if (i14 == -1) {
            interpolator = new im1(ne0.m7539(this.f15613), 2);
            interpolator2 = interpolator;
            new v83(maVar, jm1Var, i11, i12, i13, interpolator2, this.f15617, this.f15610);
        } else if (i14 == 0) {
            loadInterpolator = new AccelerateDecelerateInterpolator();
        } else if (i14 == 1) {
            loadInterpolator = new AccelerateInterpolator();
        } else if (i14 == 2) {
            loadInterpolator = new DecelerateInterpolator();
        } else if (i14 == 4) {
            loadInterpolator = new BounceInterpolator();
        } else if (i14 == 5) {
            loadInterpolator = new OvershootInterpolator();
        } else {
            if (i14 != 6) {
                interpolator2 = null;
                new v83(maVar, jm1Var, i11, i12, i13, interpolator2, this.f15617, this.f15610);
            }
            loadInterpolator = new AnticipateInterpolator();
        }
        interpolator = loadInterpolator;
        interpolator2 = interpolator;
        new v83(maVar, jm1Var, i11, i12, i13, interpolator2, this.f15617, this.f15610);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m9780(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if (!(this.f15623 == -1 && this.f15615 == null) && m9778(view)) {
            return view.getId() == this.f15623 || (this.f15615 != null && (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (str = ((ConstraintLayout.LayoutParams) view.getLayoutParams()).f923) != null && str.matches(this.f15615));
        }
        return false;
    }
}
