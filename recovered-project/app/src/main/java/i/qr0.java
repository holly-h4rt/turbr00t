package i;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Method;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class qr0 implements nr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static boolean f12447;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static Method f12448;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static boolean f12449;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static Class f12450;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static Method f12451;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static boolean f12452;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final View f12453;

    @Override // i.nr0
    public void setVisibility(int i2) {
        this.f12453.setVisibility(i2);
    }

    /* renamed from: ۦۖۨ */
    public void mo4831() {
        View view = this.f12453;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // i.nr0
    /* renamed from: ۦۖ۫ */
    public void mo7567(ViewGroup viewGroup, View view) {
    }

    /* renamed from: ۦۖ۬ */
    public void mo4832() {
        View view;
        View view2 = this.f12453;
        if (view2 != null) {
            if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
                view2.requestFocus();
                view = view2;
            } else {
                view = view2.getRootView().findFocus();
            }
            if (view == null) {
                view = view2.getRootView().findViewById(R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new ei(2, view));
        }
    }
}
