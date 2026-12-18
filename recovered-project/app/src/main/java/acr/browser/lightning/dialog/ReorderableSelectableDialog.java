package acr.browser.lightning.dialog;

import acr.browser.lightning.view.DismissListener;
import acr.browser.lightning.view.ReorderableSelectableAdapter;
import acr.browser.lightning.view.SimpleItemTouchHelperCallback;
import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.d43;
import i.ei1;
import i.gk0;
import i.he0;
import i.k;
import i.k01;
import i.le1;
import i.m30;
import i.ma1;
import i.mi1;
import i.q31;
import i.x12;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ReorderableSelectableDialog<T extends k01> {
    private final WeakReference<Activity> activityWeakReference;
    private final Callback<T> callback;
    private final boolean darkTheme;
    private final boolean enableReset;
    private final boolean enableSearch;
    private final boolean enableSelection;
    private final Drawable icon;
    private final String iconFolderName;
    private final IconType iconType;
    private final CharSequence title;
    private final List<T> valuesCopy;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.ReorderableSelectableDialog$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements TextWatcher {
        final /* synthetic */ ReorderableSelectableAdapter val$adapter;
        final /* synthetic */ MaterialEditText val$search;

        public AnonymousClass1(MaterialEditText materialEditText, ReorderableSelectableAdapter reorderableSelectableAdapter) {
            r2 = materialEditText;
            r3 = reorderableSelectableAdapter;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (r2.isProgrammaticChange()) {
                return;
            }
            r3.search(r2.getContext(), editable.toString().trim());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.ReorderableSelectableDialog$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends DismissListener {
        final /* synthetic */ ReorderableSelectableAdapter val$adapter;

        public AnonymousClass2(ReorderableSelectableAdapter reorderableSelectableAdapter) {
            r2 = reorderableSelectableAdapter;
        }

        @Override // acr.browser.lightning.view.DismissListener
        public void onDialogDismiss(DialogInterface dialogInterface) {
            r2.destroy();
            if (ReorderableSelectableDialog.this.activityWeakReference != null) {
                ReorderableSelectableDialog.this.activityWeakReference.clear();
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface Callback<T extends k01> {
        void onCancel();

        void onSave(List<T> list);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum IconType {
        NONE,
        VIEWABLE,
        EDITABLE
    }

    public ReorderableSelectableDialog(Activity activity, List<T> list, boolean z, boolean z2, boolean z3, boolean z4, IconType iconType, String str, Drawable drawable, CharSequence charSequence, Callback<T> callback) {
        this.activityWeakReference = new WeakReference<>(activity);
        this.darkTheme = z;
        this.icon = drawable;
        this.title = charSequence;
        this.callback = callback;
        this.valuesCopy = list;
        this.enableSelection = z2;
        this.enableSearch = z3;
        this.enableReset = z4;
        this.iconType = iconType;
        this.iconFolderName = str;
    }

    public ReorderableSelectableDialog(Activity activity, List<T> list, boolean z, boolean z2, boolean z3, boolean z4, IconType iconType, String str, CharSequence charSequence, Callback<T> callback) {
        this(activity, list, z, z2, z3, z4, iconType, str, null, charSequence, callback);
    }

    public ReorderableSelectableDialog(Activity activity, List<T> list, boolean z, boolean z2, boolean z3, boolean z4, CharSequence charSequence, Callback<T> callback) {
        this(activity, list, z, z2, z3, z4, IconType.NONE, null, null, charSequence, callback);
    }

    public /* synthetic */ void lambda$show$0(MaterialEditText materialEditText, ReorderableSelectableAdapter reorderableSelectableAdapter, mi1 mi1Var, m30 m30Var) {
        if (materialEditText != null) {
            materialEditText.setTextProgrammatically(null);
        }
        reorderableSelectableAdapter.reset(getActivity());
    }

    public /* synthetic */ void lambda$show$1(mi1 mi1Var, m30 m30Var) {
        Callback<T> callback = this.callback;
        if (callback != null) {
            callback.onCancel();
        }
        mi1Var.dismiss();
    }

    public void lambda$show$2(ReorderableSelectableAdapter reorderableSelectableAdapter, mi1 mi1Var, m30 m30Var) {
        try {
            if (!this.enableReset && !reorderableSelectableAdapter.hasSelection()) {
                he0.m5796(mi1Var.f9645, getActivity().getString(R.string.select_an_option), -1).show();
                return;
            }
            reorderableSelectableAdapter.setOrder();
            Callback<T> callback = this.callback;
            if (callback != null) {
                callback.onSave(reorderableSelectableAdapter.getItemsForSave());
            }
            mi1Var.dismiss();
        } catch (Throwable th) {
            he0.m5796(mi1Var.f9645, d43.m4429(th.getMessage(), getActivity().getString(R.string.some_error_occurred)), -1).show();
        }
    }

    public /* synthetic */ void lambda$show$3(DialogInterface dialogInterface) {
        Callback<T> callback = this.callback;
        if (callback != null) {
            callback.onCancel();
        }
    }

    public /* synthetic */ void lambda$show$4(ReorderableSelectableAdapter reorderableSelectableAdapter, RecyclerView recyclerView, DialogInterface dialogInterface) {
        new q31(new SimpleItemTouchHelperCallback(reorderableSelectableAdapter)).m8345(recyclerView);
        reorderableSelectableAdapter.initIconPicker(dialogInterface, this.iconFolderName);
    }

    public Activity getActivity() {
        WeakReference<Activity> weakReference = this.activityWeakReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void show() {
        show(getActivity().getString(R.string.action_save), -1);
    }

    public void show(int i2) {
        show(getActivity().getString(R.string.action_save), i2);
    }

    public void show(CharSequence charSequence) {
        show(charSequence, -1);
    }

    public void show(CharSequence charSequence, int i2) {
        MaterialEditText materialEditText;
        View inflate = getActivity().getLayoutInflater().inflate(this.enableSearch ? R.layout.dialog_item_selection : R.layout.dialog_menu_selection, (ViewGroup) null);
        Activity activity = getActivity();
        List<T> list = this.valuesCopy;
        boolean z = this.darkTheme;
        boolean z2 = this.enableSelection;
        boolean z3 = this.enableSearch;
        ReorderableSelectableAdapter reorderableSelectableAdapter = new ReorderableSelectableAdapter(activity, list, z, z2, z3, this.iconType, z3 ? (TextView) inflate.findViewById(R.id.noRecord) : null, i2);
        if (this.enableSearch) {
            materialEditText = (MaterialEditText) inflate.findViewById(R.id.search);
            materialEditText.addTextChangedListener(new TextWatcher() { // from class: acr.browser.lightning.dialog.ReorderableSelectableDialog.1
                final /* synthetic */ ReorderableSelectableAdapter val$adapter;
                final /* synthetic */ MaterialEditText val$search;

                public AnonymousClass1(MaterialEditText materialEditText2, ReorderableSelectableAdapter reorderableSelectableAdapter2) {
                    r2 = materialEditText2;
                    r3 = reorderableSelectableAdapter2;
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    if (r2.isProgrammaticChange()) {
                        return;
                    }
                    r3.search(r2.getContext(), editable.toString().trim());
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence2, int i22, int i3, int i4) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence2, int i22, int i3, int i4) {
                }
            });
        } else {
            materialEditText2 = null;
        }
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.list);
        recyclerView.setItemAnimator(null);
        getActivity();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(reorderableSelectableAdapter2);
        new ei1(getActivity()).autoDismiss(false).disableAnimation(this.iconType == IconType.EDITABLE).canceledOnTouchOutside(false).title(this.title).icon(this.icon).customView(inflate, false).neutralText(getActivity().getString(R.string.reset), !this.enableReset).positiveText(charSequence).negativeText(R.string.action_cancel).onNeutral(new ma1(this, materialEditText2, reorderableSelectableAdapter2, 17)).onNegative(new le1(this, 11)).onPositive(new x12(1, this, reorderableSelectableAdapter2)).cancelListener(new gk0(this, 6)).dismissListener(new DismissListener() { // from class: acr.browser.lightning.dialog.ReorderableSelectableDialog.2
            final /* synthetic */ ReorderableSelectableAdapter val$adapter;

            public AnonymousClass2(ReorderableSelectableAdapter reorderableSelectableAdapter2) {
                r2 = reorderableSelectableAdapter2;
            }

            @Override // acr.browser.lightning.view.DismissListener
            public void onDialogDismiss(DialogInterface dialogInterface) {
                r2.destroy();
                if (ReorderableSelectableDialog.this.activityWeakReference != null) {
                    ReorderableSelectableDialog.this.activityWeakReference.clear();
                }
            }
        }).showListener(new k(this, reorderableSelectableAdapter2, recyclerView, 2)).show();
    }
}
