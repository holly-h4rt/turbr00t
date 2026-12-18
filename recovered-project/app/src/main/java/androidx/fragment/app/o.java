package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import i.oo0;
import i.q02;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class o implements LayoutInflater.Factory2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final FragmentManager f1166;

    public o(FragmentManager fragmentManager) {
        this.f1166 = fragmentManager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cb, code lost:
    
        if (androidx.fragment.app.FragmentManager.isLoggingEnabled(2) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f4, code lost:
    
        r11 = (android.view.ViewGroup) r11;
        r14 = i.kp0.f8494;
        i.kp0.m6566(new i.h93(r2, "Attempting to use <fragment> tag to add fragment " + r2 + " to container " + r11));
        i.kp0.m6567(r2).getClass();
        r2.mContainer = r11;
        r13.m2327();
        r13.m2330();
        r11 = r2.mView;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0127, code lost:
    
        if (r11 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0129, code lost:
    
        if (r6 == 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x012b, code lost:
    
        r11.setId(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0134, code lost:
    
        if (r2.mView.getTag() != null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0136, code lost:
    
        r2.mView.setTag(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x013b, code lost:
    
        r2.mView.addOnAttachStateChangeListener(new androidx.fragment.app.n(r10, r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return r2.mView;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0148, code lost:
    
        i.jk.m6318(i.f30.m5288("Fragment ", r12, " did not create a view."));
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f1, code lost:
    
        r2.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ef, code lost:
    
        if (androidx.fragment.app.FragmentManager.isLoggingEnabled(2) != false) goto L46;
     */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        v createOrGetFragmentStateManager;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        FragmentManager fragmentManager = this.f1166;
        if (equals) {
            return new FragmentContainerView(context, attributeSet, fragmentManager);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q02.f11929);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = Fragment.class.isAssignableFrom(oo0.m7741(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    Fragment findFragmentById = resourceId != -1 ? fragmentManager.findFragmentById(resourceId) : null;
                    if (findFragmentById == null && string != null) {
                        findFragmentById = fragmentManager.findFragmentByTag(string);
                    }
                    if (findFragmentById == null && id != -1) {
                        findFragmentById = fragmentManager.findFragmentById(id);
                    }
                    if (findFragmentById == null) {
                        oo0 fragmentFactory = fragmentManager.getFragmentFactory();
                        context.getClassLoader();
                        findFragmentById = fragmentFactory.mo7743(attributeValue);
                        findFragmentById.mFromLayout = true;
                        findFragmentById.mFragmentId = resourceId != 0 ? resourceId : id;
                        findFragmentById.mContainerId = id;
                        findFragmentById.mTag = string;
                        findFragmentById.mInLayout = true;
                        findFragmentById.mFragmentManager = fragmentManager;
                        findFragmentById.mHost = fragmentManager.getHost();
                        findFragmentById.onInflate((Context) fragmentManager.getHost().f11767, attributeSet, findFragmentById.mSavedFragmentState);
                        createOrGetFragmentStateManager = fragmentManager.addFragment(findFragmentById);
                    } else {
                        if (findFragmentById.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        findFragmentById.mInLayout = true;
                        findFragmentById.mFragmentManager = fragmentManager;
                        findFragmentById.mHost = fragmentManager.getHost();
                        findFragmentById.onInflate((Context) fragmentManager.getHost().f11767, attributeSet, findFragmentById.mSavedFragmentState);
                        createOrGetFragmentStateManager = fragmentManager.createOrGetFragmentStateManager(findFragmentById);
                    }
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
