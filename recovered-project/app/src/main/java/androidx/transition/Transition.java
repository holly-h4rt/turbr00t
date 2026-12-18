package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import i.aa;
import i.at2;
import i.bd3;
import i.df2;
import i.f30;
import i.ft2;
import i.gt2;
import i.i63;
import i.ji;
import i.jk;
import i.jw0;
import i.m93;
import i.qe3;
import i.qs2;
import i.r6;
import i.rb1;
import i.rs2;
import i.ss2;
import i.ts2;
import i.u53;
import i.us2;
import i.uv2;
import i.vs2;
import i.y21;
import i.z53;
import i.zs2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {
    static final boolean DBG = false;
    private static final String LOG_TAG = "Transition";
    private static final int MATCH_FIRST = 1;
    public static final int MATCH_ID = 3;
    private static final String MATCH_ID_STR = "id";
    public static final int MATCH_INSTANCE = 1;
    private static final String MATCH_INSTANCE_STR = "instance";
    public static final int MATCH_ITEM_ID = 4;
    private static final String MATCH_ITEM_ID_STR = "itemId";
    private static final int MATCH_LAST = 4;
    public static final int MATCH_NAME = 2;
    private static final String MATCH_NAME_STR = "name";
    private ArrayList<ft2> mEndValuesList;
    private rs2 mEpicenterCallback;
    private us2[] mListenersCache;
    private aa mNameOverrides;
    zs2 mPropagation;
    ts2 mSeekController;
    long mSeekOffsetInParent;
    private ArrayList<ft2> mStartValuesList;
    long mTotalDuration;
    private static final Animator[] EMPTY_ANIMATOR_ARRAY = new Animator[0];
    private static final int[] DEFAULT_MATCH_ORDER = {2, 1, 3, 4};
    private static final PathMotion STRAIGHT_PATH_MOTION = new Object();
    private static ThreadLocal<aa> sRunningAnimators = new ThreadLocal<>();
    private String mName = getClass().getName();
    private long mStartDelay = -1;
    long mDuration = -1;
    private TimeInterpolator mInterpolator = null;
    ArrayList<Integer> mTargetIds = new ArrayList<>();
    ArrayList<View> mTargets = new ArrayList<>();
    private ArrayList<String> mTargetNames = null;
    private ArrayList<Class<?>> mTargetTypes = null;
    private ArrayList<Integer> mTargetIdExcludes = null;
    private ArrayList<View> mTargetExcludes = null;
    private ArrayList<Class<?>> mTargetTypeExcludes = null;
    private ArrayList<String> mTargetNameExcludes = null;
    private ArrayList<Integer> mTargetIdChildExcludes = null;
    private ArrayList<View> mTargetChildExcludes = null;
    private ArrayList<Class<?>> mTargetTypeChildExcludes = null;
    private gt2 mStartValues = new gt2();
    private gt2 mEndValues = new gt2();
    TransitionSet mParent = null;
    private int[] mMatchOrder = DEFAULT_MATCH_ORDER;
    boolean mCanRemoveViews = false;
    ArrayList<Animator> mCurrentAnimators = new ArrayList<>();
    private Animator[] mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
    int mNumInstances = 0;
    private boolean mPaused = false;
    boolean mEnded = false;
    private Transition mCloneParent = null;
    private ArrayList<us2> mListeners = null;
    ArrayList<Animator> mAnimators = new ArrayList<>();
    private PathMotion mPathMotion = STRAIGHT_PATH_MOTION;

    public Transition() {
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bd3.f3222);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long m9579 = uv2.m9579(obtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (m9579 >= 0) {
            setDuration(m9579);
        }
        long j = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startDelay") != null ? obtainStyledAttributes.getInt(2, -1) : -1;
        if (j > 0) {
            setStartDelay(j);
        }
        int resourceId = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "interpolator") != null ? obtainStyledAttributes.getResourceId(0, 0) : 0;
        if (resourceId > 0) {
            setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
        }
        String string = uv2.m9581(xmlResourceParser, "matchOrder") ? obtainStyledAttributes.getString(3) : null;
        if (string != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
            int[] iArr = new int[stringTokenizer.countTokens()];
            int i2 = 0;
            while (stringTokenizer.hasMoreTokens()) {
                String trim = stringTokenizer.nextToken().trim();
                if (MATCH_ID_STR.equalsIgnoreCase(trim)) {
                    iArr[i2] = 3;
                } else if (MATCH_INSTANCE_STR.equalsIgnoreCase(trim)) {
                    iArr[i2] = 1;
                } else if (MATCH_NAME_STR.equalsIgnoreCase(trim)) {
                    iArr[i2] = 2;
                } else if (MATCH_ITEM_ID_STR.equalsIgnoreCase(trim)) {
                    iArr[i2] = 4;
                } else {
                    if (!trim.isEmpty()) {
                        throw new InflateException(f30.m5288("Unknown match type in matchOrder: '", trim, "'"));
                    }
                    int[] iArr2 = new int[iArr.length - 1];
                    System.arraycopy(iArr, 0, iArr2, 0, i2);
                    i2--;
                    iArr = iArr2;
                }
                i2++;
            }
            setMatchOrder(iArr);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static boolean m2577(ft2 ft2Var, ft2 ft2Var2, String str) {
        Object obj = ft2Var.f5773.get(str);
        Object obj2 = ft2Var2.f5773.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m2578(gt2 gt2Var, View view, ft2 ft2Var) {
        aa aaVar = gt2Var.f6304;
        aa aaVar2 = gt2Var.f6302;
        SparseArray sparseArray = gt2Var.f6303;
        rb1 rb1Var = gt2Var.f6305;
        aaVar.put(view, ft2Var);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        u53 u53Var = i63.f7043;
        String m10322 = z53.m10322(view);
        if (m10322 != null) {
            if (aaVar2.containsKey(m10322)) {
                aaVar2.put(m10322, null);
            } else {
                aaVar2.put(m10322, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (rb1Var.f12847) {
                    int i2 = rb1Var.f12849;
                    long[] jArr = rb1Var.f12848;
                    Object[] objArr = rb1Var.f12850;
                    int i3 = 0;
                    for (int i4 = 0; i4 < i2; i4++) {
                        Object obj = objArr[i4];
                        if (obj != ji.f7830) {
                            if (i4 != i3) {
                                jArr[i3] = jArr[i4];
                                objArr[i3] = obj;
                                objArr[i4] = null;
                            }
                            i3++;
                        }
                    }
                    rb1Var.f12847 = false;
                    rb1Var.f12849 = i3;
                }
                if (qe3.m8493(rb1Var.f12848, rb1Var.f12849, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    rb1Var.m8800(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) rb1Var.m8798(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    rb1Var.m8800(itemIdAtPosition, null);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [i.df2, i.aa, java.lang.Object] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static aa m2579() {
        aa aaVar = sRunningAnimators.get();
        if (aaVar != null) {
            return aaVar;
        }
        ?? df2Var = new df2(0);
        sRunningAnimators.set(df2Var);
        return df2Var;
    }

    public Transition addListener(us2 us2Var) {
        ArrayList<us2> arrayList = this.mListeners;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.mListeners = arrayList;
        }
        arrayList.add(us2Var);
        return this;
    }

    public Transition addTarget(int i2) {
        if (i2 != 0) {
            this.mTargetIds.add(Integer.valueOf(i2));
        }
        return this;
    }

    public Transition addTarget(View view) {
        this.mTargets.add(view);
        return this;
    }

    public Transition addTarget(Class<?> cls) {
        ArrayList<Class<?>> arrayList = this.mTargetTypes;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.mTargetTypes = arrayList;
        }
        arrayList.add(cls);
        return this;
    }

    public Transition addTarget(String str) {
        ArrayList<String> arrayList = this.mTargetNames;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.mTargetNames = arrayList;
        }
        arrayList.add(str);
        return this;
    }

    public void animate(Animator animator) {
        if (animator == null) {
            end();
            return;
        }
        if (getDuration() >= 0) {
            animator.setDuration(getDuration());
        }
        if (getStartDelay() >= 0) {
            animator.setStartDelay(animator.getStartDelay() + getStartDelay());
        }
        if (getInterpolator() != null) {
            animator.setInterpolator(getInterpolator());
        }
        animator.addListener(new r6(this, 2));
        animator.start();
    }

    public void cancel() {
        int size = this.mCurrentAnimators.size();
        Animator[] animatorArr = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            animator.cancel();
        }
        this.mAnimatorCache = animatorArr;
        notifyListeners(vs2.f15426, false);
    }

    public abstract void captureEndValues(ft2 ft2Var);

    public void capturePropagationValues(ft2 ft2Var) {
        if (this.mPropagation != null) {
            HashMap hashMap = ft2Var.f5773;
            if (hashMap.isEmpty()) {
                return;
            }
            this.mPropagation.getClass();
            for (int i2 = 0; i2 < 2; i2++) {
                if (!hashMap.containsKey(m93.f9490[i2])) {
                    ((m93) this.mPropagation).getClass();
                    View view = ft2Var.f5772;
                    Integer num = (Integer) hashMap.get("android:visibility:visibility");
                    if (num == null) {
                        num = Integer.valueOf(view.getVisibility());
                    }
                    hashMap.put("android:visibilityPropagation:visibility", num);
                    view.getLocationOnScreen(r6);
                    int round = Math.round(view.getTranslationX()) + r6[0];
                    int[] iArr = {round};
                    iArr[0] = (view.getWidth() / 2) + round;
                    int round2 = Math.round(view.getTranslationY()) + iArr[1];
                    iArr[1] = round2;
                    iArr[1] = (view.getHeight() / 2) + round2;
                    hashMap.put("android:visibilityPropagation:center", iArr);
                    return;
                }
            }
        }
    }

    public abstract void captureStartValues(ft2 ft2Var);

    public void captureValues(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        aa aaVar;
        clearValues(z);
        if ((this.mTargetIds.size() > 0 || this.mTargets.size() > 0) && (((arrayList = this.mTargetNames) == null || arrayList.isEmpty()) && ((arrayList2 = this.mTargetTypes) == null || arrayList2.isEmpty()))) {
            for (int i2 = 0; i2 < this.mTargetIds.size(); i2++) {
                View findViewById = viewGroup.findViewById(this.mTargetIds.get(i2).intValue());
                if (findViewById != null) {
                    ft2 ft2Var = new ft2(findViewById);
                    if (z) {
                        captureStartValues(ft2Var);
                    } else {
                        captureEndValues(ft2Var);
                    }
                    ft2Var.f5774.add(this);
                    capturePropagationValues(ft2Var);
                    m2578(z ? this.mStartValues : this.mEndValues, findViewById, ft2Var);
                }
            }
            for (int i3 = 0; i3 < this.mTargets.size(); i3++) {
                View view = this.mTargets.get(i3);
                ft2 ft2Var2 = new ft2(view);
                if (z) {
                    captureStartValues(ft2Var2);
                } else {
                    captureEndValues(ft2Var2);
                }
                ft2Var2.f5774.add(this);
                capturePropagationValues(ft2Var2);
                m2578(z ? this.mStartValues : this.mEndValues, view, ft2Var2);
            }
        } else {
            m2581(viewGroup, z);
        }
        if (z || (aaVar = this.mNameOverrides) == null) {
            return;
        }
        int i4 = aaVar.f4431;
        ArrayList arrayList3 = new ArrayList(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            arrayList3.add((View) this.mStartValues.f6302.remove((String) this.mNameOverrides.m4823(i5)));
        }
        for (int i6 = 0; i6 < i4; i6++) {
            View view2 = (View) arrayList3.get(i6);
            if (view2 != null) {
                this.mStartValues.f6302.put((String) this.mNameOverrides.m4825(i6), view2);
            }
        }
    }

    public void clearValues(boolean z) {
        gt2 gt2Var;
        if (z) {
            this.mStartValues.f6304.clear();
            this.mStartValues.f6303.clear();
            gt2Var = this.mStartValues;
        } else {
            this.mEndValues.f6304.clear();
            this.mEndValues.f6303.clear();
            gt2Var = this.mEndValues;
        }
        gt2Var.f6305.m8802();
    }

    @Override // 
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Transition mo2582clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.mAnimators = new ArrayList<>();
            transition.mStartValues = new gt2();
            transition.mEndValues = new gt2();
            transition.mStartValuesList = null;
            transition.mEndValuesList = null;
            transition.mSeekController = null;
            transition.mCloneParent = this;
            transition.mListeners = null;
            return transition;
        } catch (CloneNotSupportedException e) {
            jw0.m6359(e);
            return null;
        }
    }

    public Animator createAnimator(ViewGroup viewGroup, ft2 ft2Var, ft2 ft2Var2) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [i.qs2, java.lang.Object] */
    public void createAnimators(ViewGroup viewGroup, gt2 gt2Var, gt2 gt2Var2, ArrayList<ft2> arrayList, ArrayList<ft2> arrayList2) {
        int i2;
        boolean z;
        int i3;
        View view;
        ft2 ft2Var;
        Animator animator;
        ft2 ft2Var2;
        int i4;
        aa m2579 = m2579();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z2 = getRootTransition().mSeekController != null;
        long j = Long.MAX_VALUE;
        int i5 = 0;
        while (i5 < size) {
            ft2 ft2Var3 = arrayList.get(i5);
            ft2 ft2Var4 = arrayList2.get(i5);
            if (ft2Var3 != null && !ft2Var3.f5774.contains(this)) {
                ft2Var3 = null;
            }
            if (ft2Var4 != null && !ft2Var4.f5774.contains(this)) {
                ft2Var4 = null;
            }
            if (ft2Var3 != null ? ft2Var4 == null || isTransitionRequired(ft2Var3, ft2Var4) : ft2Var4 != null) {
                Animator createAnimator = createAnimator(viewGroup, ft2Var3, ft2Var4);
                if (createAnimator != null) {
                    if (ft2Var4 != null) {
                        view = ft2Var4.f5772;
                        String[] transitionProperties = getTransitionProperties();
                        i2 = size;
                        if (transitionProperties != null) {
                            int length = transitionProperties.length;
                            z = z2;
                            if (length > 0) {
                                ft2Var2 = new ft2(view);
                                i3 = i5;
                                ft2 ft2Var5 = (ft2) gt2Var2.f6304.get(view);
                                if (ft2Var5 != null) {
                                    int i6 = 0;
                                    while (i6 < length) {
                                        int i7 = length;
                                        String str = transitionProperties[i6];
                                        ft2Var2.f5773.put(str, ft2Var5.f5773.get(str));
                                        i6++;
                                        length = i7;
                                        ft2Var5 = ft2Var5;
                                    }
                                }
                                int i8 = m2579.f4431;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= i8) {
                                        animator = createAnimator;
                                        break;
                                    }
                                    qs2 qs2Var = (qs2) m2579.get((Animator) m2579.m4823(i9));
                                    if (qs2Var.f12503 != null && qs2Var.f12502 == view) {
                                        i4 = i8;
                                        if (qs2Var.f12501.equals(getName()) && qs2Var.f12503.equals(ft2Var2)) {
                                            animator = null;
                                            break;
                                        }
                                    } else {
                                        i4 = i8;
                                    }
                                    i9++;
                                    i8 = i4;
                                }
                                createAnimator = animator;
                                ft2Var = ft2Var2;
                            }
                        } else {
                            z = z2;
                        }
                        i3 = i5;
                        animator = createAnimator;
                        ft2Var2 = null;
                        createAnimator = animator;
                        ft2Var = ft2Var2;
                    } else {
                        i2 = size;
                        z = z2;
                        i3 = i5;
                        view = ft2Var3.f5772;
                        ft2Var = null;
                    }
                    if (createAnimator != null) {
                        zs2 zs2Var = this.mPropagation;
                        if (zs2Var != null) {
                            long mo3472 = zs2Var.mo3472(viewGroup, this, ft2Var3, ft2Var4);
                            sparseIntArray.put(this.mAnimators.size(), (int) mo3472);
                            j = Math.min(mo3472, j);
                        }
                        String name = getName();
                        WindowId windowId = viewGroup.getWindowId();
                        ?? obj = new Object();
                        obj.f12502 = view;
                        obj.f12501 = name;
                        obj.f12503 = ft2Var;
                        obj.f12500 = windowId;
                        obj.f12498 = this;
                        obj.f12499 = createAnimator;
                        if (z) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(createAnimator);
                            createAnimator = animatorSet;
                        }
                        m2579.put(createAnimator, obj);
                        this.mAnimators.add(createAnimator);
                    }
                    i5 = i3 + 1;
                    size = i2;
                    z2 = z;
                }
            }
            i2 = size;
            z = z2;
            i3 = i5;
            i5 = i3 + 1;
            size = i2;
            z2 = z;
        }
        if (sparseIntArray.size() != 0) {
            for (int i10 = 0; i10 < sparseIntArray.size(); i10++) {
                qs2 qs2Var2 = (qs2) m2579.get(this.mAnimators.get(sparseIntArray.keyAt(i10)));
                qs2Var2.f12499.setStartDelay(qs2Var2.f12499.getStartDelay() + (sparseIntArray.valueAt(i10) - j));
            }
        }
    }

    public at2 createSeekController() {
        ts2 ts2Var = new ts2(this);
        this.mSeekController = ts2Var;
        addListener(ts2Var);
        return this.mSeekController;
    }

    public void end() {
        int i2 = this.mNumInstances - 1;
        this.mNumInstances = i2;
        if (i2 == 0) {
            notifyListeners(vs2.f15425, false);
            for (int i3 = 0; i3 < this.mStartValues.f6305.m8801(); i3++) {
                View view = (View) this.mStartValues.f6305.m8799(i3);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i4 = 0; i4 < this.mEndValues.f6305.m8801(); i4++) {
                View view2 = (View) this.mEndValues.f6305.m8799(i4);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.mEnded = true;
        }
    }

    public Transition excludeChildren(int i2, boolean z) {
        ArrayList<Integer> arrayList = this.mTargetIdChildExcludes;
        if (i2 > 0) {
            Integer valueOf = Integer.valueOf(i2);
            arrayList = z ? y21.m9979(valueOf, arrayList) : y21.m10012(valueOf, arrayList);
        }
        this.mTargetIdChildExcludes = arrayList;
        return this;
    }

    public Transition excludeChildren(View view, boolean z) {
        ArrayList<View> arrayList = this.mTargetChildExcludes;
        if (view != null) {
            arrayList = z ? y21.m9979(view, arrayList) : y21.m10012(view, arrayList);
        }
        this.mTargetChildExcludes = arrayList;
        return this;
    }

    public Transition excludeChildren(Class<?> cls, boolean z) {
        ArrayList<Class<?>> arrayList = this.mTargetTypeChildExcludes;
        if (cls != null) {
            arrayList = z ? y21.m9979(cls, arrayList) : y21.m10012(cls, arrayList);
        }
        this.mTargetTypeChildExcludes = arrayList;
        return this;
    }

    public Transition excludeTarget(int i2, boolean z) {
        ArrayList<Integer> arrayList = this.mTargetIdExcludes;
        if (i2 > 0) {
            Integer valueOf = Integer.valueOf(i2);
            arrayList = z ? y21.m9979(valueOf, arrayList) : y21.m10012(valueOf, arrayList);
        }
        this.mTargetIdExcludes = arrayList;
        return this;
    }

    public Transition excludeTarget(View view, boolean z) {
        ArrayList<View> arrayList = this.mTargetExcludes;
        if (view != null) {
            arrayList = z ? y21.m9979(view, arrayList) : y21.m10012(view, arrayList);
        }
        this.mTargetExcludes = arrayList;
        return this;
    }

    public Transition excludeTarget(Class<?> cls, boolean z) {
        ArrayList<Class<?>> arrayList = this.mTargetTypeExcludes;
        if (cls != null) {
            arrayList = z ? y21.m9979(cls, arrayList) : y21.m10012(cls, arrayList);
        }
        this.mTargetTypeExcludes = arrayList;
        return this;
    }

    public Transition excludeTarget(String str, boolean z) {
        ArrayList<String> arrayList = this.mTargetNameExcludes;
        if (str != null) {
            arrayList = z ? y21.m9979(str, arrayList) : y21.m10012(str, arrayList);
        }
        this.mTargetNameExcludes = arrayList;
        return this;
    }

    public void forceToEnd(ViewGroup viewGroup) {
        aa m2579 = m2579();
        int i2 = m2579.f4431;
        if (viewGroup == null || i2 == 0) {
            return;
        }
        WindowId windowId = viewGroup.getWindowId();
        aa aaVar = new aa(m2579);
        m2579.clear();
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            qs2 qs2Var = (qs2) aaVar.m4825(i3);
            if (qs2Var.f12502 != null && windowId.equals(qs2Var.f12500)) {
                ((Animator) aaVar.m4823(i3)).end();
            }
        }
    }

    public long getDuration() {
        return this.mDuration;
    }

    public Rect getEpicenter() {
        rs2 rs2Var = this.mEpicenterCallback;
        if (rs2Var == null) {
            return null;
        }
        return rs2Var.mo8898();
    }

    public rs2 getEpicenterCallback() {
        return this.mEpicenterCallback;
    }

    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }

    public ft2 getMatchedTransitionValues(View view, boolean z) {
        TransitionSet transitionSet = this.mParent;
        if (transitionSet != null) {
            return transitionSet.getMatchedTransitionValues(view, z);
        }
        ArrayList<ft2> arrayList = z ? this.mStartValuesList : this.mEndValuesList;
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    ft2 ft2Var = arrayList.get(i2);
                    if (ft2Var != null) {
                        if (ft2Var.f5772 == view) {
                            break;
                        }
                        i2++;
                    } else {
                        break;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                return (z ? this.mEndValuesList : this.mStartValuesList).get(i2);
            }
        }
        return null;
    }

    public String getName() {
        return this.mName;
    }

    public PathMotion getPathMotion() {
        return this.mPathMotion;
    }

    public zs2 getPropagation() {
        return this.mPropagation;
    }

    public final Transition getRootTransition() {
        TransitionSet transitionSet = this.mParent;
        return transitionSet != null ? transitionSet.getRootTransition() : this;
    }

    public long getStartDelay() {
        return this.mStartDelay;
    }

    public List<Integer> getTargetIds() {
        return this.mTargetIds;
    }

    public List<String> getTargetNames() {
        return this.mTargetNames;
    }

    public List<Class<?>> getTargetTypes() {
        return this.mTargetTypes;
    }

    public List<View> getTargets() {
        return this.mTargets;
    }

    public final long getTotalDurationMillis() {
        return this.mTotalDuration;
    }

    public String[] getTransitionProperties() {
        return null;
    }

    public ft2 getTransitionValues(View view, boolean z) {
        TransitionSet transitionSet = this.mParent;
        if (transitionSet != null) {
            return transitionSet.getTransitionValues(view, z);
        }
        return (ft2) (z ? this.mStartValues : this.mEndValues).f6304.get(view);
    }

    public boolean hasAnimators() {
        return !this.mCurrentAnimators.isEmpty();
    }

    public boolean isSeekingSupported() {
        return false;
    }

    public boolean isTransitionRequired(ft2 ft2Var, ft2 ft2Var2) {
        if (ft2Var == null || ft2Var2 == null) {
            return false;
        }
        String[] transitionProperties = getTransitionProperties();
        if (transitionProperties == null) {
            Iterator it = ft2Var.f5773.keySet().iterator();
            while (it.hasNext()) {
                if (m2577(ft2Var, ft2Var2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : transitionProperties) {
            if (!m2577(ft2Var, ft2Var2, str)) {
            }
        }
        return false;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0098, code lost:
    
        if (r0.contains(i.z53.m10322(r6)) == false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isValidTarget(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.mTargetIdExcludes;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.mTargetExcludes;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.mTargetTypeExcludes;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (this.mTargetTypeExcludes.get(i2).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.mTargetNameExcludes != null) {
            u53 u53Var = i63.f7043;
            if (z53.m10322(view) != null && this.mTargetNameExcludes.contains(z53.m10322(view))) {
                return false;
            }
        }
        if ((this.mTargetIds.size() != 0 || this.mTargets.size() != 0 || (((arrayList = this.mTargetTypes) != null && !arrayList.isEmpty()) || ((arrayList2 = this.mTargetNames) != null && !arrayList2.isEmpty()))) && !this.mTargetIds.contains(Integer.valueOf(id)) && !this.mTargets.contains(view)) {
            ArrayList<String> arrayList6 = this.mTargetNames;
            if (arrayList6 != null) {
                u53 u53Var2 = i63.f7043;
            }
            if (this.mTargetTypes == null) {
                return false;
            }
            for (int i3 = 0; i3 < this.mTargetTypes.size(); i3++) {
                if (!this.mTargetTypes.get(i3).isInstance(view)) {
                }
            }
            return false;
        }
        return true;
    }

    public void notifyListeners(vs2 vs2Var, boolean z) {
        m2580(this, vs2Var, z);
    }

    public void pause(View view) {
        if (this.mEnded) {
            return;
        }
        int size = this.mCurrentAnimators.size();
        Animator[] animatorArr = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            animator.pause();
        }
        this.mAnimatorCache = animatorArr;
        notifyListeners(vs2.f15423, false);
        this.mPaused = true;
    }

    public void playTransition(ViewGroup viewGroup) {
        qs2 qs2Var;
        ft2 ft2Var;
        View view;
        View view2;
        View view3;
        this.mStartValuesList = new ArrayList<>();
        this.mEndValuesList = new ArrayList<>();
        gt2 gt2Var = this.mStartValues;
        gt2 gt2Var2 = this.mEndValues;
        aa aaVar = new aa(gt2Var.f6304);
        aa aaVar2 = new aa(gt2Var2.f6304);
        int i2 = 0;
        while (true) {
            int[] iArr = this.mMatchOrder;
            if (i2 >= iArr.length) {
                break;
            }
            int i3 = iArr[i2];
            if (i3 == 1) {
                for (int i4 = aaVar.f4431 - 1; i4 >= 0; i4--) {
                    View view4 = (View) aaVar.m4823(i4);
                    if (view4 != null && isValidTarget(view4) && (ft2Var = (ft2) aaVar2.remove(view4)) != null && isValidTarget(ft2Var.f5772)) {
                        this.mStartValuesList.add((ft2) aaVar.m4826(i4));
                        this.mEndValuesList.add(ft2Var);
                    }
                }
            } else if (i3 == 2) {
                aa aaVar3 = gt2Var.f6302;
                aa aaVar4 = gt2Var2.f6302;
                int i5 = aaVar3.f4431;
                for (int i6 = 0; i6 < i5; i6++) {
                    View view5 = (View) aaVar3.m4825(i6);
                    if (view5 != null && isValidTarget(view5) && (view = (View) aaVar4.get(aaVar3.m4823(i6))) != null && isValidTarget(view)) {
                        ft2 ft2Var2 = (ft2) aaVar.get(view5);
                        ft2 ft2Var3 = (ft2) aaVar2.get(view);
                        if (ft2Var2 != null && ft2Var3 != null) {
                            this.mStartValuesList.add(ft2Var2);
                            this.mEndValuesList.add(ft2Var3);
                            aaVar.remove(view5);
                            aaVar2.remove(view);
                        }
                    }
                }
            } else if (i3 == 3) {
                SparseArray sparseArray = gt2Var.f6303;
                SparseArray sparseArray2 = gt2Var2.f6303;
                int size = sparseArray.size();
                for (int i7 = 0; i7 < size; i7++) {
                    View view6 = (View) sparseArray.valueAt(i7);
                    if (view6 != null && isValidTarget(view6) && (view2 = (View) sparseArray2.get(sparseArray.keyAt(i7))) != null && isValidTarget(view2)) {
                        ft2 ft2Var4 = (ft2) aaVar.get(view6);
                        ft2 ft2Var5 = (ft2) aaVar2.get(view2);
                        if (ft2Var4 != null && ft2Var5 != null) {
                            this.mStartValuesList.add(ft2Var4);
                            this.mEndValuesList.add(ft2Var5);
                            aaVar.remove(view6);
                            aaVar2.remove(view2);
                        }
                    }
                }
            } else if (i3 == 4) {
                rb1 rb1Var = gt2Var.f6305;
                rb1 rb1Var2 = gt2Var2.f6305;
                int m8801 = rb1Var.m8801();
                for (int i8 = 0; i8 < m8801; i8++) {
                    View view7 = (View) rb1Var.m8799(i8);
                    if (view7 != null && isValidTarget(view7) && (view3 = (View) rb1Var2.m8798(rb1Var.m8797(i8))) != null && isValidTarget(view3)) {
                        ft2 ft2Var6 = (ft2) aaVar.get(view7);
                        ft2 ft2Var7 = (ft2) aaVar2.get(view3);
                        if (ft2Var6 != null && ft2Var7 != null) {
                            this.mStartValuesList.add(ft2Var6);
                            this.mEndValuesList.add(ft2Var7);
                            aaVar.remove(view7);
                            aaVar2.remove(view3);
                        }
                    }
                }
            }
            i2++;
        }
        for (int i9 = 0; i9 < aaVar.f4431; i9++) {
            ft2 ft2Var8 = (ft2) aaVar.m4825(i9);
            if (isValidTarget(ft2Var8.f5772)) {
                this.mStartValuesList.add(ft2Var8);
                this.mEndValuesList.add(null);
            }
        }
        for (int i10 = 0; i10 < aaVar2.f4431; i10++) {
            ft2 ft2Var9 = (ft2) aaVar2.m4825(i10);
            if (isValidTarget(ft2Var9.f5772)) {
                this.mEndValuesList.add(ft2Var9);
                this.mStartValuesList.add(null);
            }
        }
        aa m2579 = m2579();
        int i11 = m2579.f4431;
        WindowId windowId = viewGroup.getWindowId();
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            Animator animator = (Animator) m2579.m4823(i12);
            if (animator != null && (qs2Var = (qs2) m2579.get(animator)) != null) {
                Transition transition = qs2Var.f12498;
                View view8 = qs2Var.f12502;
                if (view8 != null && windowId.equals(qs2Var.f12500)) {
                    ft2 ft2Var10 = qs2Var.f12503;
                    ft2 transitionValues = getTransitionValues(view8, true);
                    ft2 matchedTransitionValues = getMatchedTransitionValues(view8, true);
                    if (transitionValues == null && matchedTransitionValues == null) {
                        matchedTransitionValues = (ft2) this.mEndValues.f6304.get(view8);
                    }
                    if ((transitionValues != null || matchedTransitionValues != null) && transition.isTransitionRequired(ft2Var10, matchedTransitionValues)) {
                        if (transition.getRootTransition().mSeekController != null) {
                            animator.cancel();
                            transition.mCurrentAnimators.remove(animator);
                            m2579.remove(animator);
                            if (transition.mCurrentAnimators.size() == 0) {
                                transition.notifyListeners(vs2.f15426, false);
                                if (!transition.mEnded) {
                                    transition.mEnded = true;
                                    transition.notifyListeners(vs2.f15425, false);
                                }
                            }
                        } else if (animator.isRunning() || animator.isStarted()) {
                            animator.cancel();
                        } else {
                            m2579.remove(animator);
                        }
                    }
                }
            }
        }
        createAnimators(viewGroup, this.mStartValues, this.mEndValues, this.mStartValuesList, this.mEndValuesList);
        if (this.mSeekController == null) {
            runAnimators();
            return;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            prepareAnimatorsForSeeking();
            ts2 ts2Var = this.mSeekController;
            Transition transition2 = ts2Var.f14240;
            long j = transition2.getTotalDurationMillis() == 0 ? 1L : 0L;
            transition2.setCurrentPlayTimeMillis(j, ts2Var.f14241);
            ts2Var.f14241 = j;
            this.mSeekController.getClass();
        }
    }

    public void prepareAnimatorsForSeeking() {
        aa m2579 = m2579();
        this.mTotalDuration = 0L;
        int i2 = 0;
        while (true) {
            int size = this.mAnimators.size();
            ArrayList<Animator> arrayList = this.mAnimators;
            if (i2 >= size) {
                arrayList.clear();
                return;
            }
            Animator animator = arrayList.get(i2);
            qs2 qs2Var = (qs2) m2579.get(animator);
            if (animator != null && qs2Var != null) {
                Animator animator2 = qs2Var.f12499;
                if (getDuration() >= 0) {
                    animator2.setDuration(getDuration());
                }
                if (getStartDelay() >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + getStartDelay());
                }
                if (getInterpolator() != null) {
                    animator2.setInterpolator(getInterpolator());
                }
                this.mCurrentAnimators.add(animator);
                this.mTotalDuration = Math.max(this.mTotalDuration, ss2.m9190(animator));
            }
            i2++;
        }
    }

    public Transition removeListener(us2 us2Var) {
        Transition transition;
        ArrayList<us2> arrayList = this.mListeners;
        if (arrayList != null) {
            if (!arrayList.remove(us2Var) && (transition = this.mCloneParent) != null) {
                transition.removeListener(us2Var);
            }
            if (this.mListeners.size() == 0) {
                this.mListeners = null;
            }
        }
        return this;
    }

    public Transition removeTarget(int i2) {
        if (i2 != 0) {
            this.mTargetIds.remove(Integer.valueOf(i2));
        }
        return this;
    }

    public Transition removeTarget(View view) {
        this.mTargets.remove(view);
        return this;
    }

    public Transition removeTarget(Class<?> cls) {
        ArrayList<Class<?>> arrayList = this.mTargetTypes;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    public Transition removeTarget(String str) {
        ArrayList<String> arrayList = this.mTargetNames;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    public void resume(View view) {
        if (this.mPaused) {
            if (!this.mEnded) {
                int size = this.mCurrentAnimators.size();
                Animator[] animatorArr = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
                this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
                for (int i2 = size - 1; i2 >= 0; i2--) {
                    Animator animator = animatorArr[i2];
                    animatorArr[i2] = null;
                    animator.resume();
                }
                this.mAnimatorCache = animatorArr;
                notifyListeners(vs2.f15424, false);
            }
            this.mPaused = false;
        }
    }

    public void runAnimators() {
        start();
        aa m2579 = m2579();
        Iterator<Animator> it = this.mAnimators.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (m2579.containsKey(next)) {
                start();
                if (next != null) {
                    next.addListener(new a(this, m2579));
                    animate(next);
                }
            }
        }
        this.mAnimators.clear();
        end();
    }

    public void setCanRemoveViews(boolean z) {
        this.mCanRemoveViews = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [int, boolean] */
    public void setCurrentPlayTimeMillis(long j, long j2) {
        long totalDurationMillis = getTotalDurationMillis();
        ?? r5 = (j > j2 ? 1 : (j == j2 ? 0 : -1)) >>> 31;
        int i2 = 0;
        if ((j2 < 0 && j >= 0) || (j2 > totalDurationMillis && j <= totalDurationMillis)) {
            this.mEnded = false;
            notifyListeners(vs2.f15427, r5);
        }
        int size = this.mCurrentAnimators.size();
        Animator[] animatorArr = (Animator[]) this.mCurrentAnimators.toArray(this.mAnimatorCache);
        this.mAnimatorCache = EMPTY_ANIMATOR_ARRAY;
        while (i2 < size) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            ss2.m9189(animator, Math.min(Math.max(0L, j), ss2.m9190(animator)));
            i2++;
            totalDurationMillis = totalDurationMillis;
        }
        long j3 = totalDurationMillis;
        this.mAnimatorCache = animatorArr;
        if ((j <= j3 || j2 > j3) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j3) {
            this.mEnded = true;
        }
        notifyListeners(vs2.f15425, r5);
    }

    public Transition setDuration(long j) {
        this.mDuration = j;
        return this;
    }

    public void setEpicenterCallback(rs2 rs2Var) {
        this.mEpicenterCallback = rs2Var;
    }

    public Transition setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
        return this;
    }

    public void setMatchOrder(int... iArr) {
        int length;
        String str;
        if (iArr == null || (length = iArr.length) == 0) {
            this.mMatchOrder = DEFAULT_MATCH_ORDER;
            return;
        }
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = iArr[i2];
            if (i3 < 1 || i3 > 4) {
                str = "matches contains invalid value";
            } else {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (iArr[i4] == i3) {
                        str = "matches contains a duplicate value";
                    }
                }
            }
            jk.m6316(str);
            return;
        }
        this.mMatchOrder = (int[]) iArr.clone();
    }

    public void setPathMotion(PathMotion pathMotion) {
        if (pathMotion == null) {
            pathMotion = STRAIGHT_PATH_MOTION;
        }
        this.mPathMotion = pathMotion;
    }

    public void setPropagation(zs2 zs2Var) {
        this.mPropagation = zs2Var;
    }

    public Transition setStartDelay(long j) {
        this.mStartDelay = j;
        return this;
    }

    public void start() {
        if (this.mNumInstances == 0) {
            notifyListeners(vs2.f15427, false);
            this.mEnded = false;
        }
        this.mNumInstances++;
    }

    public String toString() {
        return toString("");
    }

    public String toString(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.mDuration != -1) {
            sb.append("dur(");
            sb.append(this.mDuration);
            sb.append(") ");
        }
        if (this.mStartDelay != -1) {
            sb.append("dly(");
            sb.append(this.mStartDelay);
            sb.append(") ");
        }
        if (this.mInterpolator != null) {
            sb.append("interp(");
            sb.append(this.mInterpolator);
            sb.append(") ");
        }
        if (this.mTargetIds.size() > 0 || this.mTargets.size() > 0) {
            sb.append("tgts(");
            if (this.mTargetIds.size() > 0) {
                for (int i2 = 0; i2 < this.mTargetIds.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.mTargetIds.get(i2));
                }
            }
            if (this.mTargets.size() > 0) {
                for (int i3 = 0; i3 < this.mTargets.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.mTargets.get(i3));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m2580(Transition transition, vs2 vs2Var, boolean z) {
        Transition transition2 = this.mCloneParent;
        if (transition2 != null) {
            transition2.m2580(transition, vs2Var, z);
        }
        ArrayList<us2> arrayList = this.mListeners;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.mListeners.size();
        us2[] us2VarArr = this.mListenersCache;
        if (us2VarArr == null) {
            us2VarArr = new us2[size];
        }
        this.mListenersCache = null;
        us2[] us2VarArr2 = (us2[]) this.mListeners.toArray(us2VarArr);
        for (int i2 = 0; i2 < size; i2++) {
            vs2Var.mo3411(us2VarArr2[i2], transition, z);
            us2VarArr2[i2] = null;
        }
        this.mListenersCache = us2VarArr2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2581(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.mTargetIdExcludes;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.mTargetExcludes;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class<?>> arrayList3 = this.mTargetTypeExcludes;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            if (this.mTargetTypeExcludes.get(i2).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        ft2 ft2Var = new ft2(view);
                        if (z) {
                            captureStartValues(ft2Var);
                        } else {
                            captureEndValues(ft2Var);
                        }
                        ft2Var.f5774.add(this);
                        capturePropagationValues(ft2Var);
                        m2578(z ? this.mStartValues : this.mEndValues, view, ft2Var);
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.mTargetIdChildExcludes;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.mTargetChildExcludes;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class<?>> arrayList6 = this.mTargetTypeChildExcludes;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i3 = 0; i3 < size2; i3++) {
                                        if (this.mTargetTypeChildExcludes.get(i3).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                                    m2581(viewGroup.getChildAt(i4), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
