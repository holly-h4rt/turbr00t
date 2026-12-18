package acr.browser.lightning.bottomsheets;

import acr.browser.lightning.utils.AdBlock;
import i.ol;
import i.pk1;
import i.rz1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PopupBottomSheet_MembersInjector implements pk1 {
    private final rz1 mAdBlockProvider;
    private final rz1 mEventBusProvider;

    private PopupBottomSheet_MembersInjector(rz1 rz1Var, rz1 rz1Var2) {
        this.mAdBlockProvider = rz1Var;
        this.mEventBusProvider = rz1Var2;
    }

    public static pk1 create(rz1 rz1Var, rz1 rz1Var2) {
        return new PopupBottomSheet_MembersInjector(rz1Var, rz1Var2);
    }

    public static void injectMAdBlock(PopupBottomSheet popupBottomSheet, AdBlock adBlock) {
        popupBottomSheet.mAdBlock = adBlock;
    }

    public static void injectMEventBus(PopupBottomSheet popupBottomSheet, ol olVar) {
        popupBottomSheet.mEventBus = olVar;
    }

    public void injectMembers(PopupBottomSheet popupBottomSheet) {
        injectMAdBlock(popupBottomSheet, (AdBlock) this.mAdBlockProvider.get());
        injectMEventBus(popupBottomSheet, (ol) this.mEventBusProvider.get());
    }
}
