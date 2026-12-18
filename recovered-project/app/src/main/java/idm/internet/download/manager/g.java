package idm.internet.download.manager;

import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import i.rz0;
import idm.internet.download.manager.IDMSettingsActivity;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g implements ReorderableSelectableDialog.Callback {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ IDMSettingsActivity.AdvancePreferenceFragment f18173;

    public g(IDMSettingsActivity.AdvancePreferenceFragment advancePreferenceFragment) {
        this.f18173 = advancePreferenceFragment;
    }

    @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
    public final void onCancel() {
    }

    @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
    public final void onSave(List list) {
        rz0.m9053(this.f18173.getActivity().getApplicationContext());
    }
}
