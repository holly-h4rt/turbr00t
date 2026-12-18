package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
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
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.turbr00t.idm.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wm1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ma f15818;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f15819;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public float f15820;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f15821;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f15822;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public int f15823;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public MotionEvent f15824;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f15825;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public mz f15826;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final vm1 f15827;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ArrayList f15828;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList f15829;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final SparseIntArray f15830;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f15831;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final SparseArray f15832;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final HashMap f15833;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final gb f15834;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final MotionLayout f15835;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public vm1 f15836;

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x005e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public wm1(Context context, MotionLayout motionLayout, int i2) {
        int eventType;
        vm1 vm1Var;
        int i3;
        le2 le2Var;
        me2 me2Var;
        this.f15834 = null;
        this.f15836 = null;
        ArrayList arrayList = new ArrayList();
        this.f15829 = arrayList;
        this.f15827 = null;
        this.f15828 = new ArrayList();
        this.f15832 = new SparseArray();
        this.f15833 = new HashMap();
        this.f15830 = new SparseIntArray();
        this.f15831 = 400;
        this.f15823 = 0;
        this.f15821 = false;
        this.f15822 = false;
        this.f15835 = motionLayout;
        this.f15818 = new ma(motionLayout);
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            vm1Var = null;
        } catch (IOException | XmlPullParserException unused) {
        }
        for (eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
            if (eventType == 2) {
                String name = xml.getName();
                switch (name.hashCode()) {
                    case -1349929691:
                        if (name.equals("ConstraintSet")) {
                            m9818(context, xml);
                            break;
                        } else {
                            break;
                        }
                    case -1239391468:
                        if (name.equals("KeyFrameSet")) {
                            e71 e71Var = new e71(context, xml);
                            if (vm1Var != null) {
                                vm1Var.f15355.add(e71Var);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case -687739768:
                        if (!name.equals("Include")) {
                            break;
                        }
                        m9812(context, xml);
                        break;
                    case 61998586:
                        if (name.equals("ViewTransition")) {
                            w83 w83Var = new w83(context, xml);
                            ma maVar = this.f15818;
                            ((ArrayList) maVar.f9497).add(w83Var);
                            maVar.f9496 = null;
                            int i4 = w83Var.f15626;
                            if (i4 == 4) {
                                me2 sharedValues = ConstraintLayout.getSharedValues();
                                i3 = w83Var.f15630;
                                me2Var = sharedValues;
                                le2Var = new Object();
                            } else if (i4 != 5) {
                                break;
                            } else {
                                me2 sharedValues2 = ConstraintLayout.getSharedValues();
                                i3 = w83Var.f15630;
                                me2Var = sharedValues2;
                                le2Var = new Object();
                            }
                            me2Var.m7214(i3, le2Var);
                            break;
                        } else {
                            break;
                        }
                    case 269306229:
                        if (name.equals("Transition")) {
                            vm1Var = new vm1(this, context, xml);
                            boolean z = vm1Var.f15366;
                            arrayList.add(vm1Var);
                            if (this.f15836 == null && !z) {
                                this.f15836 = vm1Var;
                                fs2 fs2Var = vm1Var.f15356;
                                if (fs2Var != null) {
                                    fs2Var.m5443(this.f15825);
                                }
                            }
                            if (z) {
                                if (vm1Var.f15368 == -1) {
                                    this.f15827 = vm1Var;
                                } else {
                                    this.f15828.add(vm1Var);
                                }
                                arrayList.remove(vm1Var);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case 312750793:
                        if (name.equals("OnClick") && vm1Var != null && !motionLayout.isInEditMode()) {
                            vm1Var.f15353.add(new um1(context, vm1Var, xml));
                            break;
                        }
                        break;
                    case 327855227:
                        if (name.equals("OnSwipe")) {
                            if (vm1Var == null) {
                                context.getResources().getResourceEntryName(i2);
                                xml.getLineNumber();
                                break;
                            } else {
                                vm1Var.f15356 = new fs2(context, motionLayout, xml);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 793277014:
                        if (name.equals("MotionScene")) {
                            m9813(context, xml);
                            break;
                        } else {
                            break;
                        }
                    case 1382829617:
                        if (name.equals("StateSet")) {
                            this.f15834 = new gb(context, xml);
                            break;
                        } else {
                            break;
                        }
                    case 1942574248:
                        if (name.equals("include")) {
                            m9812(context, xml);
                            break;
                        } else {
                            break;
                        }
                }
                this.f15832.put(R.id.motion_base, new androidx.constraintlayout.widget.e());
                this.f15833.put("motion_base", Integer.valueOf(R.id.motion_base));
            }
        }
        this.f15832.put(R.id.motion_base, new androidx.constraintlayout.widget.e());
        this.f15833.put("motion_base", Integer.valueOf(R.id.motion_base));
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static int m9809(Context context, String str) {
        int identifier = str.contains("/") ? context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName()) : -1;
        return (identifier != -1 || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m9810(int i2, MotionLayout motionLayout) {
        SparseArray sparseArray = this.f15832;
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) sparseArray.get(i2);
        String str = eVar.f994;
        HashMap hashMap = eVar.f992;
        eVar.f993 = str;
        int i3 = this.f15830.get(i2);
        if (i3 > 0) {
            m9810(i3, motionLayout);
            androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) sparseArray.get(i3);
            if (eVar2 == null) {
                qe3.O(this.f15835.getContext(), i3);
                return;
            }
            HashMap hashMap2 = eVar2.f992;
            eVar.f993 += "/" + eVar2.f993;
            for (Integer num : hashMap2.keySet()) {
                num.getClass();
                androidx.constraintlayout.widget.d dVar = (androidx.constraintlayout.widget.d) hashMap2.get(num);
                if (!hashMap.containsKey(num)) {
                    hashMap.put(num, new androidx.constraintlayout.widget.d());
                }
                androidx.constraintlayout.widget.d dVar2 = (androidx.constraintlayout.widget.d) hashMap.get(num);
                if (dVar2 != null) {
                    kv kvVar = dVar2.f978;
                    if (!kvVar.f8634) {
                        kvVar.m6637(dVar.f978);
                    }
                    mv mvVar = dVar2.f985;
                    if (!mvVar.f9858) {
                        mv mvVar2 = dVar.f985;
                        mvVar.f9858 = mvVar2.f9858;
                        mvVar.f9857 = mvVar2.f9857;
                        mvVar.f9856 = mvVar2.f9856;
                        mvVar.f9855 = mvVar2.f9855;
                        mvVar.f9859 = mvVar2.f9859;
                    }
                    nv nvVar = dVar2.f979;
                    if (!nvVar.f10392) {
                        nvVar.m7576(dVar.f979);
                    }
                    lv lvVar = dVar2.f980;
                    if (!lvVar.f9166) {
                        lvVar.m6917(dVar.f980);
                    }
                    for (String str2 : dVar.f981.keySet()) {
                        if (!dVar2.f981.containsKey(str2)) {
                            dVar2.f981.put(str2, (ev) dVar.f981.get(str2));
                        }
                    }
                }
            }
        } else {
            eVar.f993 = vs1.m9757(new StringBuilder(), eVar.f993, "  layout");
            int childCount = motionLayout.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = motionLayout.getChildAt(i4);
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                int id = childAt.getId();
                if (eVar.f990 && id == -1) {
                    jw0.m6363("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (!hashMap.containsKey(Integer.valueOf(id))) {
                    hashMap.put(Integer.valueOf(id), new androidx.constraintlayout.widget.d());
                }
                androidx.constraintlayout.widget.d dVar3 = (androidx.constraintlayout.widget.d) hashMap.get(Integer.valueOf(id));
                if (dVar3 != null) {
                    mv mvVar3 = dVar3.f985;
                    kv kvVar2 = dVar3.f978;
                    nv nvVar2 = dVar3.f979;
                    if (!kvVar2.f8634) {
                        dVar3.m2210(id, layoutParams);
                        if (childAt instanceof ConstraintHelper) {
                            kvVar2.f8681 = ((ConstraintHelper) childAt).getReferencedIds();
                            if (childAt instanceof Barrier) {
                                Barrier barrier = (Barrier) childAt;
                                kvVar2.f8677 = barrier.getAllowsGoneWidget();
                                kvVar2.f8679 = barrier.getType();
                                kvVar2.f8680 = barrier.getMargin();
                            }
                        }
                        kvVar2.f8634 = true;
                    }
                    if (!mvVar3.f9858) {
                        mvVar3.f9857 = childAt.getVisibility();
                        mvVar3.f9856 = childAt.getAlpha();
                        mvVar3.f9858 = true;
                    }
                    if (!nvVar2.f10392) {
                        nvVar2.f10392 = true;
                        nvVar2.f10391 = childAt.getRotation();
                        nvVar2.f10393 = childAt.getRotationX();
                        nvVar2.f10386 = childAt.getRotationY();
                        nvVar2.f10384 = childAt.getScaleX();
                        nvVar2.f10385 = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (pivotX != 0.0d || pivotY != 0.0d) {
                            nvVar2.f10389 = pivotX;
                            nvVar2.f10390 = pivotY;
                        }
                        nvVar2.f10388 = childAt.getTranslationX();
                        nvVar2.f10382 = childAt.getTranslationY();
                        nvVar2.f10383 = childAt.getTranslationZ();
                        if (nvVar2.f10380) {
                            nvVar2.f10381 = childAt.getElevation();
                        }
                    }
                }
            }
        }
        for (androidx.constraintlayout.widget.d dVar4 : hashMap.values()) {
            if (dVar4.f982 != null) {
                if (dVar4.f983 == null) {
                    dVar4.f982.m6351(eVar.m2220(dVar4.f984));
                } else {
                    Iterator it = hashMap.keySet().iterator();
                    while (it.hasNext()) {
                        androidx.constraintlayout.widget.d m2220 = eVar.m2220(((Integer) it.next()).intValue());
                        String str3 = m2220.f978.f8673;
                        if (str3 != null && dVar4.f983.matches(str3)) {
                            dVar4.f982.m6351(m2220);
                            m2220.f981.putAll((HashMap) dVar4.f981.clone());
                        }
                    }
                }
            }
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m9811(MotionLayout motionLayout) {
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f15832;
            if (i2 >= sparseArray.size()) {
                return;
            }
            int keyAt = sparseArray.keyAt(i2);
            SparseIntArray sparseIntArray = this.f15830;
            int i3 = sparseIntArray.get(keyAt);
            int size = sparseIntArray.size();
            while (i3 > 0) {
                if (i3 == keyAt) {
                    return;
                }
                int i4 = size - 1;
                if (size < 0) {
                    return;
                }
                i3 = sparseIntArray.get(i3);
                size = i4;
            }
            m9810(keyAt, motionLayout);
            i2++;
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m9812(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m02.f9306);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                m9819(context, obtainStyledAttributes.getResourceId(index, -1));
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m9813(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), m02.f9307);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                int i3 = obtainStyledAttributes.getInt(index, this.f15831);
                this.f15831 = i3;
                if (i3 < 8) {
                    this.f15831 = 8;
                }
            } else if (index == 1) {
                this.f15823 = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final boolean m9814() {
        Iterator it = this.f15829.iterator();
        while (it.hasNext()) {
            if (((vm1) it.next()).f15356 != null) {
                return true;
            }
        }
        vm1 vm1Var = this.f15836;
        return (vm1Var == null || vm1Var.f15356 == null) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r0 != (-1)) goto L12;
     */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9815(int i2, int i3) {
        int i4;
        int i5;
        gb gbVar = this.f15834;
        if (gbVar != null) {
            i4 = gbVar.m5517(i2);
            if (i4 == -1) {
                i4 = i2;
            }
            i5 = gbVar.m5517(i3);
        } else {
            i4 = i2;
        }
        i5 = i3;
        vm1 vm1Var = this.f15836;
        if (vm1Var != null && vm1Var.f15368 == i3 && vm1Var.f15361 == i2) {
            return;
        }
        ArrayList arrayList = this.f15829;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vm1 vm1Var2 = (vm1) it.next();
            int i6 = vm1Var2.f15368;
            if ((i6 == i5 && vm1Var2.f15361 == i4) || (i6 == i3 && vm1Var2.f15361 == i2)) {
                this.f15836 = vm1Var2;
                fs2 fs2Var = vm1Var2.f15356;
                if (fs2Var != null) {
                    fs2Var.m5443(this.f15825);
                    return;
                }
                return;
            }
        }
        Iterator it2 = this.f15828.iterator();
        vm1 vm1Var3 = this.f15827;
        while (it2.hasNext()) {
            vm1 vm1Var4 = (vm1) it2.next();
            if (vm1Var4.f15368 == i3) {
                vm1Var3 = vm1Var4;
            }
        }
        vm1 vm1Var5 = new vm1(this, vm1Var3);
        vm1Var5.f15361 = i4;
        vm1Var5.f15368 = i5;
        if (i4 != -1) {
            arrayList.add(vm1Var5);
        }
        this.f15836 = vm1Var5;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Interpolator m9816() {
        vm1 vm1Var = this.f15836;
        int i2 = vm1Var.f15359;
        if (i2 == -2) {
            return AnimationUtils.loadInterpolator(this.f15835.getContext(), this.f15836.f15364);
        }
        if (i2 == -1) {
            return new im1(ne0.m7539(vm1Var.f15360), 1);
        }
        if (i2 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i2 == 1) {
            return new AccelerateInterpolator();
        }
        if (i2 == 2) {
            return new DecelerateInterpolator();
        }
        if (i2 == 4) {
            return new BounceInterpolator();
        }
        if (i2 == 5) {
            return new OvershootInterpolator();
        }
        if (i2 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m9817(jm1 jm1Var) {
        vm1 vm1Var = this.f15836;
        if (vm1Var != null) {
            Iterator it = vm1Var.f15355.iterator();
            while (it.hasNext()) {
                ((e71) it.next()).m5085(jm1Var);
            }
        } else {
            vm1 vm1Var2 = this.f15827;
            if (vm1Var2 != null) {
                Iterator it2 = vm1Var2.f15355.iterator();
                while (it2.hasNext()) {
                    ((e71) it2.next()).m5085(jm1Var);
                }
            }
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int m9818(Context context, XmlResourceParser xmlResourceParser) {
        boolean z;
        boolean z2;
        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
        eVar.f990 = false;
        int attributeCount = xmlResourceParser.getAttributeCount();
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < attributeCount; i4++) {
            String attributeName = xmlResourceParser.getAttributeName(i4);
            String attributeValue = xmlResourceParser.getAttributeValue(i4);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -1496482599:
                    if (attributeName.equals("deriveConstraintsFrom")) {
                        z = false;
                        break;
                    }
                    break;
                case -1153153640:
                    if (attributeName.equals("constraintRotate")) {
                        z = true;
                        break;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        z = 2;
                        break;
                    }
                    break;
                case 973381616:
                    if (attributeName.equals("stateLabels")) {
                        z = 3;
                        break;
                    }
                    break;
            }
            z = -1;
            switch (z) {
                case false:
                    i3 = m9809(context, attributeValue);
                    break;
                case true:
                    try {
                        eVar.f991 = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue.hashCode()) {
                            case -768416914:
                                if (attributeValue.equals("x_left")) {
                                    z2 = false;
                                    break;
                                }
                                break;
                            case 3317767:
                                if (attributeValue.equals("left")) {
                                    z2 = true;
                                    break;
                                }
                                break;
                            case 3387192:
                                if (attributeValue.equals("none")) {
                                    z2 = 2;
                                    break;
                                }
                                break;
                            case 108511772:
                                if (attributeValue.equals("right")) {
                                    z2 = 3;
                                    break;
                                }
                                break;
                            case 1954540437:
                                if (attributeValue.equals("x_right")) {
                                    z2 = 4;
                                    break;
                                }
                                break;
                        }
                        z2 = -1;
                        switch (z2) {
                            case false:
                                eVar.f991 = 4;
                                break;
                            case true:
                                eVar.f991 = 2;
                                break;
                            case true:
                                eVar.f991 = 0;
                                break;
                            case true:
                                eVar.f991 = 1;
                                break;
                            case true:
                                eVar.f991 = 3;
                                break;
                        }
                    }
                    break;
                case true:
                    i2 = m9809(context, attributeValue);
                    int indexOf = attributeValue.indexOf(47);
                    if (indexOf >= 0) {
                        attributeValue = attributeValue.substring(indexOf + 1);
                    }
                    this.f15833.put(attributeValue, Integer.valueOf(i2));
                    eVar.f994 = qe3.O(context, i2);
                    break;
                case true:
                    eVar.f995 = attributeValue.split(",");
                    int i5 = 0;
                    while (true) {
                        String[] strArr = eVar.f995;
                        if (i5 < strArr.length) {
                            strArr[i5] = strArr[i5].trim();
                            i5++;
                        }
                    }
                    break;
            }
        }
        if (i2 != -1) {
            int i6 = this.f15835.f716;
            eVar.m2218(context, xmlResourceParser);
            if (i3 != -1) {
                this.f15830.put(i2, i3);
            }
            this.f15832.put(i2, eVar);
        }
        return i2;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int m9819(Context context, int i2) {
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return m9818(context, xml);
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
        return -1;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final float m9820() {
        fs2 fs2Var;
        vm1 vm1Var = this.f15836;
        if (vm1Var == null || (fs2Var = vm1Var.f15356) == null) {
            return 0.0f;
        }
        return fs2Var.f5767;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int m9821() {
        vm1 vm1Var = this.f15836;
        if (vm1Var == null) {
            return -1;
        }
        return vm1Var.f15361;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final androidx.constraintlayout.widget.e m9822(int i2) {
        Object obj;
        int m5517;
        gb gbVar = this.f15834;
        if (gbVar != null && (m5517 = gbVar.m5517(i2)) != -1) {
            i2 = m5517;
        }
        SparseArray sparseArray = this.f15832;
        if (sparseArray.get(i2) == null) {
            qe3.O(this.f15835.getContext(), i2);
            obj = sparseArray.get(sparseArray.keyAt(0));
        } else {
            obj = sparseArray.get(i2);
        }
        return (androidx.constraintlayout.widget.e) obj;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m9823(int i2, MotionLayout motionLayout) {
        vm1 vm1Var;
        if (this.f15826 == null) {
            Iterator it = this.f15829.iterator();
            while (it.hasNext()) {
                vm1 vm1Var2 = (vm1) it.next();
                int i3 = vm1Var2.f15354;
                if (i3 != 0 && ((vm1Var = this.f15836) != vm1Var2 || (vm1Var.f15352 & 2) == 0)) {
                    int i4 = vm1Var2.f15361;
                    sm1 sm1Var = sm1.f13540;
                    sm1 sm1Var2 = sm1.f13541;
                    sm1 sm1Var3 = sm1.f13539;
                    if (i2 == i4 && (i3 == 4 || i3 == 2)) {
                        motionLayout.setState(sm1Var);
                        motionLayout.setTransition(vm1Var2);
                        if (vm1Var2.f15354 == 4) {
                            motionLayout.m2174();
                            motionLayout.setState(sm1Var3);
                            motionLayout.setState(sm1Var2);
                            return true;
                        }
                        motionLayout.setProgress(1.0f);
                        motionLayout.m2170(true);
                        motionLayout.setState(sm1Var3);
                        motionLayout.setState(sm1Var2);
                        motionLayout.setState(sm1Var);
                        motionLayout.m2160();
                        return true;
                    }
                    if (i2 == vm1Var2.f15368 && (i3 == 3 || i3 == 1)) {
                        motionLayout.setState(sm1Var);
                        motionLayout.setTransition(vm1Var2);
                        if (vm1Var2.f15354 == 3) {
                            motionLayout.m2171(0.0f);
                            motionLayout.setState(sm1Var3);
                            motionLayout.setState(sm1Var2);
                            return true;
                        }
                        motionLayout.setProgress(0.0f);
                        motionLayout.m2170(true);
                        motionLayout.setState(sm1Var3);
                        motionLayout.setState(sm1Var2);
                        motionLayout.setState(sm1Var);
                        motionLayout.m2160();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m9824() {
        vm1 vm1Var = this.f15836;
        return vm1Var != null ? vm1Var.f15365 : this.f15831;
    }
}
