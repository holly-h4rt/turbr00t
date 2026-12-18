package acr.browser.lightning.dialog;

import acr.browser.lightning.dialog.ReorderableSelectableMenuDialog;
import acr.browser.lightning.view.DismissListener;
import acr.browser.lightning.view.IDMMenuItem;
import acr.browser.lightning.view.ReorderableSelectableMenuAdapter;
import acr.browser.lightning.view.SimpleItemTouchHelperCallback;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.turbr00t.idm.R;
import i.d43;
import i.ei1;
import i.gk0;
import i.he0;
import i.li1;
import i.m30;
import i.mi1;
import i.nx0;
import i.p7;
import i.q31;
import i.t42;
import i.u4;
import i.x12;
import i.y92;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ReorderableSelectableMenuDialog {
    private final WeakReference<Activity> activityWeakReference;
    private Callback callback;
    private boolean darkTheme;
    private List<IDMMenuItem> defValues;
    private String preferenceKey;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface Callback {
        void onCancel();

        void onSave();
    }

    public ReorderableSelectableMenuDialog(Activity activity, boolean z, String str, List<IDMMenuItem> list, Callback callback) {
        this.activityWeakReference = new WeakReference<>(activity);
        this.preferenceKey = str;
        this.darkTheme = z;
        this.callback = callback;
        this.defValues = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$0(mi1 mi1Var, m30 m30Var) {
        Callback callback = this.callback;
        if (callback != null) {
            callback.onCancel();
        }
        mi1Var.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$show$1(IDMMenuItem iDMMenuItem, IDMMenuItem iDMMenuItem2) {
        return Double.compare(iDMMenuItem.getIndex(), iDMMenuItem2.getIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$2(mi1 mi1Var, m30 m30Var) {
        try {
            d43.m4566(getActivity()).m7609(this.preferenceKey);
            for (IDMMenuItem iDMMenuItem : this.defValues) {
                iDMMenuItem.setIndex(iDMMenuItem.getDefIndex());
                iDMMenuItem.setSelected(true);
            }
            Collections.sort(this.defValues, new t42(0));
            Callback callback = this.callback;
            if (callback != null) {
                callback.onSave();
            }
            mi1Var.dismiss();
        } catch (Throwable th) {
            he0.m5796(mi1Var.f9645, th.getMessage(), -1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$show$3(ReorderableSelectableMenuAdapter reorderableSelectableMenuAdapter, mi1 mi1Var, m30 m30Var) {
        try {
            if (!reorderableSelectableMenuAdapter.hasSelection()) {
                he0.m5796(mi1Var.f9645, getActivity().getString(R.string.select_an_option), -1).show();
                return;
            }
            reorderableSelectableMenuAdapter.setOrder();
            nx0 m4566 = d43.m4566(getActivity());
            String str = this.preferenceKey;
            p7 m8078 = p7.m8078();
            m4566.m7590(str, ((y92) m8078.f11545).m10100(reorderableSelectableMenuAdapter.getItems()));
            this.defValues.clear();
            this.defValues.addAll(reorderableSelectableMenuAdapter.getItems());
            Callback callback = this.callback;
            if (callback != null) {
                callback.onSave();
            }
            mi1Var.dismiss();
        } catch (Throwable th) {
            he0.m5796(mi1Var.f9645, th.getMessage(), -1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$4(DialogInterface dialogInterface) {
        Callback callback = this.callback;
        if (callback != null) {
            callback.onCancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$5(ReorderableSelectableMenuAdapter reorderableSelectableMenuAdapter, RecyclerView recyclerView, DialogInterface dialogInterface) {
        new q31(new SimpleItemTouchHelperCallback(reorderableSelectableMenuAdapter)).m8345(recyclerView);
    }

    public Activity getActivity() {
        return this.activityWeakReference.get();
    }

    public void show() {
        ReorderableSelectableMenuAdapter reorderableSelectableMenuAdapter = new ReorderableSelectableMenuAdapter(this.defValues, this.darkTheme);
        View inflate = getActivity().getLayoutInflater().inflate(R.layout.dialog_menu_selection, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.list);
        recyclerView.setItemAnimator(null);
        getActivity();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(reorderableSelectableMenuAdapter);
        final int i2 = 0;
        ei1 onNegative = new ei1(getActivity()).autoDismiss(false).title(R.string.select_reorder_menu_items).customView(inflate, false).positiveText(R.string.action_save).negativeText(R.string.action_cancel).neutralText(R.string.reset).onNegative(new li1(this) { // from class: i.s42

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ReorderableSelectableMenuDialog f13337;

            {
                this.f13337 = this;
            }

            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                int i3 = i2;
                ReorderableSelectableMenuDialog reorderableSelectableMenuDialog = this.f13337;
                if (i3 != 0) {
                    reorderableSelectableMenuDialog.lambda$show$2(mi1Var, m30Var);
                } else {
                    reorderableSelectableMenuDialog.lambda$show$0(mi1Var, m30Var);
                }
            }
        });
        final int i3 = 1;
        onNegative.onNeutral(new li1(this) { // from class: i.s42

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ReorderableSelectableMenuDialog f13337;

            {
                this.f13337 = this;
            }

            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                int i32 = i3;
                ReorderableSelectableMenuDialog reorderableSelectableMenuDialog = this.f13337;
                if (i32 != 0) {
                    reorderableSelectableMenuDialog.lambda$show$2(mi1Var, m30Var);
                } else {
                    reorderableSelectableMenuDialog.lambda$show$0(mi1Var, m30Var);
                }
            }
        }).onPositive(new x12(2, this, reorderableSelectableMenuAdapter)).cancelListener(new gk0(this, 7)).dismissListener(new DismissListener() { // from class: acr.browser.lightning.dialog.ReorderableSelectableMenuDialog.1
            @Override // acr.browser.lightning.view.DismissListener
            public void onDialogDismiss(DialogInterface dialogInterface) {
                ReorderableSelectableMenuDialog.this.activityWeakReference.clear();
            }
        }).showListener(new u4(6, reorderableSelectableMenuAdapter, recyclerView)).show();
    }
}
