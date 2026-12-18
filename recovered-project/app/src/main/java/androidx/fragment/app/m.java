package androidx.fragment.app;

import android.view.View;
import android.view.Window;
import i.ds1;
import i.e3;
import i.e81;
import i.es1;
import i.f3;
import i.fp0;
import i.gs1;
import i.il1;
import i.ks1;
import i.lb2;
import i.ls1;
import i.ob2;
import i.os1;
import i.ow;
import i.po0;
import i.vk1;
import i.y63;
import i.z63;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m extends po0 implements gs1, os1, ks1, ls1, z63, es1, f3, ob2, fp0, vk1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ FragmentActivity f1163;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f1163 = fragmentActivity;
    }

    @Override // i.vk1
    public final void addMenuProvider(il1 il1Var) {
        this.f1163.addMenuProvider(il1Var);
    }

    @Override // i.gs1
    public final void addOnConfigurationChangedListener(ow owVar) {
        this.f1163.addOnConfigurationChangedListener(owVar);
    }

    @Override // i.ks1
    public final void addOnMultiWindowModeChangedListener(ow owVar) {
        this.f1163.addOnMultiWindowModeChangedListener(owVar);
    }

    @Override // i.ls1
    public final void addOnPictureInPictureModeChangedListener(ow owVar) {
        this.f1163.addOnPictureInPictureModeChangedListener(owVar);
    }

    @Override // i.os1
    public final void addOnTrimMemoryListener(ow owVar) {
        this.f1163.addOnTrimMemoryListener(owVar);
    }

    @Override // i.f3
    public final e3 getActivityResultRegistry() {
        return this.f1163.getActivityResultRegistry();
    }

    @Override // i.k81
    public final e81 getLifecycle() {
        return this.f1163.mFragmentLifecycleRegistry;
    }

    @Override // i.es1
    public final ds1 getOnBackPressedDispatcher() {
        return this.f1163.getOnBackPressedDispatcher();
    }

    @Override // i.ob2
    public final lb2 getSavedStateRegistry() {
        return this.f1163.getSavedStateRegistry();
    }

    @Override // i.z63
    public final y63 getViewModelStore() {
        return this.f1163.getViewModelStore();
    }

    @Override // i.vk1
    public final void removeMenuProvider(il1 il1Var) {
        this.f1163.removeMenuProvider(il1Var);
    }

    @Override // i.gs1
    public final void removeOnConfigurationChangedListener(ow owVar) {
        this.f1163.removeOnConfigurationChangedListener(owVar);
    }

    @Override // i.ks1
    public final void removeOnMultiWindowModeChangedListener(ow owVar) {
        this.f1163.removeOnMultiWindowModeChangedListener(owVar);
    }

    @Override // i.ls1
    public final void removeOnPictureInPictureModeChangedListener(ow owVar) {
        this.f1163.removeOnPictureInPictureModeChangedListener(owVar);
    }

    @Override // i.os1
    public final void removeOnTrimMemoryListener(ow owVar) {
        this.f1163.removeOnTrimMemoryListener(owVar);
    }

    @Override // i.mo0
    /* renamed from: ۦۖۨ */
    public final View mo2311(int i2) {
        return this.f1163.findViewById(i2);
    }

    @Override // i.fp0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo2313(Fragment fragment) {
        this.f1163.onAttachFragment(fragment);
    }

    @Override // i.mo0
    /* renamed from: ۦۖ۬ */
    public final boolean mo2312() {
        Window window = this.f1163.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }
}
