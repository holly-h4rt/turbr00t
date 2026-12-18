package i;

import android.app.Activity;
import android.app.Dialog;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.google.android.material.snackbar.Snackbar;
import com.turbr00t.idm.R;
import java.lang.ref.WeakReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class bb1 extends xg0 {
    private final boolean closeOnError;
    private final String defError;
    private WeakReference<View> loadingViewWeakReference;
    private final boolean showSnackBarError;
    private final WeakReference<c01> subjectWeakReference;

    public bb1(c01 c01Var) {
        this(c01Var, true, false);
    }

    public bb1(c01 c01Var, boolean z) {
        this(c01Var, !z, z);
    }

    public bb1(c01 c01Var, boolean z, boolean z2) {
        this.showSnackBarError = z;
        this.closeOnError = z2;
        this.subjectWeakReference = new WeakReference<>(c01Var);
        this.defError = c01Var.getActivity2().getString(R.string.some_error_occurred);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m3729(Window window) {
        IBinder windowToken;
        if (window != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) window.getContext().getSystemService("input_method");
                if (inputMethodManager == null || (windowToken = window.getDecorView().getWindowToken()) == null) {
                    return;
                }
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            } catch (Throwable unused) {
            }
        }
    }

    public void execute(CharSequence charSequence, String str, String str2, String str3) {
        ei1 negativeText = new ei1(getActivity2()).title(str).content(charSequence).positiveText(str2).negativeText(str3);
        final int i2 = 0;
        ei1 onPositive = negativeText.onPositive(new li1(this) { // from class: i.ab1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ bb1 f2633;

            {
                this.f2633 = this;
            }

            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                int i3 = i2;
                bb1 bb1Var = this.f2633;
                if (i3 != 0) {
                    bb1Var.m3730();
                } else {
                    bb1Var.execute();
                }
            }
        });
        final int i3 = 1;
        onPositive.onNegative(new li1(this) { // from class: i.ab1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ bb1 f2633;

            {
                this.f2633 = this;
            }

            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                int i32 = i3;
                bb1 bb1Var = this.f2633;
                if (i32 != 0) {
                    bb1Var.m3730();
                } else {
                    bb1Var.execute();
                }
            }
        }).show();
    }

    public View findViewById(int i2) {
        try {
            WeakReference<View> weakReference = this.loadingViewWeakReference;
            if (weakReference != null && weakReference.get() != null) {
                return this.loadingViewWeakReference.get().findViewById(i2);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public Activity getActivity2() {
        WeakReference<c01> weakReference = this.subjectWeakReference;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.subjectWeakReference.get().getActivity2();
    }

    public Fragment getFragment() {
        WeakReference<c01> weakReference = this.subjectWeakReference;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.subjectWeakReference.get().getFragment();
    }

    @Override // i.xg0
    public void onCleanup() {
        cancel();
        m3730();
    }

    @Override // i.xg0
    public final void onError(Throwable th) {
        if (this.subjectWeakReference.get() == null || this.subjectWeakReference.get().getActivity2() == null || this.subjectWeakReference.get().isActivityDestroyed()) {
            return;
        }
        this.subjectWeakReference.get().setDisableBackPress(false);
        WeakReference<View> weakReference = this.loadingViewWeakReference;
        if (weakReference != null && weakReference.get() != null) {
            ((ViewGroup) this.subjectWeakReference.get().getDecorView()).removeView(this.loadingViewWeakReference.get());
        }
        onError2(th);
    }

    public void onError2(Throwable th) {
        View anchorView;
        CharSequence m4429 = th instanceof ig2 ? ((ig2) th).f7254 : d43.m4429(th.getMessage(), this.defError);
        if ((this.closeOnError && !(this.subjectWeakReference.get() instanceof Activity)) || !this.showSnackBarError || this.subjectWeakReference.get() == null || (anchorView = this.subjectWeakReference.get().getAnchorView()) == null) {
            d43.m4315(this.subjectWeakReference.get() == null ? d43.f4112 : this.subjectWeakReference.get().getActivity2(), m4429, 1);
            if (!this.closeOnError || (this.subjectWeakReference.get() instanceof Activity)) {
                return;
            }
            this.subjectWeakReference.get().close();
            return;
        }
        View elevatedAnchorView = this.subjectWeakReference.get().getElevatedAnchorView();
        Snackbar m5796 = he0.m5796(anchorView, m4429, 5000);
        if (elevatedAnchorView != null) {
            View view = m5796.getView();
            u53 u53Var = i63.f7043;
            z53.m10318(view, z53.m10321(elevatedAnchorView) + 1.0f);
        }
        m5796.show();
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        if (this.subjectWeakReference.get() == null || this.subjectWeakReference.get().getActivity2() == null || this.subjectWeakReference.get().isActivityDestroyed()) {
            return;
        }
        this.subjectWeakReference.get().setDisableBackPress(false);
        WeakReference<View> weakReference = this.loadingViewWeakReference;
        if (weakReference != null && weakReference.get() != null) {
            ((ViewGroup) this.subjectWeakReference.get().getDecorView()).removeView(this.loadingViewWeakReference.get());
        }
        try {
            onSuccess2(obj);
        } catch (Throwable th) {
            onError2(th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002c, code lost:
    
        if (r0 != null) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPreExecute() {
        Activity activity2;
        Window window;
        this.subjectWeakReference.get().setDisableBackPress(true);
        c01 c01Var = this.subjectWeakReference.get();
        if (c01Var != 0) {
            try {
                if (c01Var instanceof Activity) {
                    activity2 = (Activity) c01Var;
                } else if (c01Var instanceof Dialog) {
                    window = ((Dialog) c01Var).getWindow();
                    m3729(window);
                } else {
                    activity2 = c01Var.getActivity2();
                }
                window = activity2.getWindow();
                m3729(window);
            } catch (Throwable unused) {
            }
        }
        if (this.subjectWeakReference.get().getDecorView() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) this.subjectWeakReference.get().getDecorView();
            View inflate = this.subjectWeakReference.get().getActivity2().getLayoutInflater().inflate(R.layout.loading_overlay, viewGroup, false);
            this.loadingViewWeakReference = new WeakReference<>(inflate);
            viewGroup.addView(inflate, viewGroup.getChildCount());
        }
        onPreExecute2();
    }

    public void onPreExecute2() {
    }

    public abstract void onSuccess2(Object obj);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m3730() {
        this.subjectWeakReference.clear();
        WeakReference<View> weakReference = this.loadingViewWeakReference;
        if (weakReference != null) {
            weakReference.clear();
        }
    }
}
