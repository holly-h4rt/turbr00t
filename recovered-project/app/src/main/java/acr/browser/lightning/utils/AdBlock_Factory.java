package acr.browser.lightning.utils;

import android.content.Context;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AdBlock_Factory implements rz1 {
    private final rz1 contextProvider;

    private AdBlock_Factory(rz1 rz1Var) {
        this.contextProvider = rz1Var;
    }

    public static AdBlock_Factory create(rz1 rz1Var) {
        return new AdBlock_Factory(rz1Var);
    }

    public static AdBlock newInstance(Context context) {
        return new AdBlock(context);
    }

    @Override // javax.inject.Provider
    public AdBlock get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
