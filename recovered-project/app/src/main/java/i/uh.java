package i;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class uh {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f14690;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public FragmentManager f14691;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static wh m9489(Fragment fragment, boolean z) {
        Fragment activity = z ? fragment.getActivity() : null;
        if (activity == null) {
            activity = fragment.getParentFragment();
        }
        if (activity == null) {
            jk.m6318("view model not found");
            return null;
        }
        y63 viewModelStore = activity.getViewModelStore();
        w63 defaultViewModelProviderFactory = activity.getDefaultViewModelProviderFactory();
        jy m9995 = y21.m9995(activity);
        viewModelStore.getClass();
        defaultViewModelProviderFactory.getClass();
        m9995.getClass();
        p7 p7Var = new p7(viewModelStore, defaultViewModelProviderFactory, m9995);
        KClass orCreateKotlinClass = a42.f2510.getOrCreateKotlinClass(wh.class);
        orCreateKotlinClass.getClass();
        String qualifiedName = orCreateKotlinClass.getQualifiedName();
        if (qualifiedName != null) {
            return (wh) p7Var.m8105(orCreateKotlinClass, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        }
        jk.m6316("Local and anonymous classes can not be ViewModels");
        return null;
    }
}
