package acr.browser.lightning.view;

import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import acr.browser.lightning.view.ReorderableSelectableAdapter;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import i.bb1;
import i.c01;
import i.d43;
import i.k01;
import i.lx0;
import i.ma1;
import i.r60;
import i.vw0;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ReorderableSelectableAdapter<T extends k01> extends androidx.recyclerview.widget.m implements ItemTouchHelperAdapter {
    private static final int VIEW_TYPE_ICON_EDITABLE = 1;
    private static final int VIEW_TYPE_ICON_EDITABLE_SELECTABLE = 2;
    private static final int VIEW_TYPE_ICON_NONE = 5;
    private static final int VIEW_TYPE_ICON_NONE_SELECTABLE = 6;
    private static final int VIEW_TYPE_ICON_VIEWABLE = 3;
    private static final int VIEW_TYPE_ICON_VIEWABLE_SELECTABLE = 4;
    private final WeakReference<Activity> activityWeakReference;
    private final Integer customIconColor;
    private final boolean darkTheme;
    private final boolean enableSelection;
    private final int fixTopNRecords;
    private final ReorderableSelectableDialog.IconType iconType;
    private final List<T> mOriginalValues;
    private final List<T> mValues;
    private final TextView noRecord;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.ReorderableSelectableAdapter$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends bb1 {
        lx0 file = null;
        final /* synthetic */ Intent val$data;
        final /* synthetic */ String val$iconFolderName;
        final /* synthetic */ k01 val$record;
        final /* synthetic */ int val$requestCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c01 c01Var, String str, k01 k01Var, Intent intent, int i2) {
            super(c01Var);
            r3 = str;
            r4 = k01Var;
            r5 = intent;
            r6 = i2;
            this.file = null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
        @Override // i.xg0
        public Void doInBackground() {
            Bitmap m4436;
            FileOutputStream m7025;
            FileOutputStream fileOutputStream = null;
            try {
                Activity activity = ReorderableSelectableAdapter.this.getActivity();
                ?? r3 = d43.f4112;
                if (activity == null) {
                    activity = r3;
                }
                lx0 lx0Var = new lx0(activity.getFilesDir(), r3);
                lx0Var.m7027();
                this.file = new lx0(r4.getIconKey() + ".png", lx0Var);
                int m4435 = d43.m4435(24.0f);
                m4436 = d43.m4436(MediaStore.Images.Media.getBitmap(ReorderableSelectableAdapter.this.getActivity().getContentResolver(), r5.getData()), m4435, m4435);
                m7025 = this.file.m7025(null);
            } catch (Throwable th) {
                th = th;
            }
            try {
                m4436.compress(Bitmap.CompressFormat.PNG, 100, m7025);
                r4.setIconBitmap(m4436);
                d43.m4387(m7025);
                return null;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = m7025;
                try {
                    d43.m4387(fileOutputStream);
                    d43.m4408(this.file);
                    throw th;
                } catch (Throwable th3) {
                    d43.m4387(fileOutputStream);
                    throw th3;
                }
            }
        }

        @Override // i.xg0
        public void onCancelled(Void r1, Throwable th) {
            d43.m4408(this.file);
        }

        @Override // i.bb1
        public void onSuccess2(Void r1) {
            ReorderableSelectableAdapter.this.notifyItemChanged(r6);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class IconEditableViewHolder extends IconViewHolder {
        public ImageView icon;

        public IconEditableViewHolder(View view, boolean z) {
            super(view, z);
            this.icon = (ImageView) view.findViewById(R.id.icon);
            final int i2 = 0;
            view.findViewById(R.id.action_edit).setOnClickListener(new View.OnClickListener(this) { // from class: i.q42

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ ReorderableSelectableAdapter.IconEditableViewHolder f12020;

                {
                    this.f12020 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i3 = i2;
                    ReorderableSelectableAdapter.IconEditableViewHolder iconEditableViewHolder = this.f12020;
                    if (i3 != 0) {
                        iconEditableViewHolder.lambda$new$1(view2);
                    } else {
                        iconEditableViewHolder.lambda$new$0(view2);
                    }
                }
            });
            final int i3 = 1;
            view.findViewById(R.id.action_reset).setOnClickListener(new View.OnClickListener(this) { // from class: i.q42

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ ReorderableSelectableAdapter.IconEditableViewHolder f12020;

                {
                    this.f12020 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i32 = i3;
                    ReorderableSelectableAdapter.IconEditableViewHolder iconEditableViewHolder = this.f12020;
                    if (i32 != 0) {
                        iconEditableViewHolder.lambda$new$1(view2);
                    } else {
                        iconEditableViewHolder.lambda$new$0(view2);
                    }
                }
            });
        }

        public /* synthetic */ void lambda$new$0(View view) {
            int adapterPosition;
            Activity activity = ReorderableSelectableAdapter.this.getActivity();
            if (activity == null || (adapterPosition = getAdapterPosition()) < 0) {
                return;
            }
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            activity.startActivityForResult(Intent.createChooser(intent, view.getContext().getString(R.string.select_image)), adapterPosition);
        }

        public /* synthetic */ void lambda$new$1(View view) {
            int adapterPosition = getAdapterPosition();
            if (adapterPosition >= 0) {
                ((k01) ReorderableSelectableAdapter.this.mValues.get(adapterPosition)).setIconBitmap(null);
                ReorderableSelectableAdapter.this.notifyItemChanged(adapterPosition);
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class IconViewHolder extends ViewHolder {
        public ImageView icon;

        public IconViewHolder(View view, boolean z) {
            super(view, z);
            this.icon = (ImageView) view.findViewById(R.id.icon);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class SelectableIconEditableViewHolder extends SelectableIconViewHolder {
        public ImageView icon;

        public SelectableIconEditableViewHolder(View view, boolean z) {
            super(view, z);
            this.icon = (ImageView) view.findViewById(R.id.icon);
            this.title = (TextView) view.findViewById(R.id.title);
            final int i2 = 0;
            view.findViewById(R.id.action_edit).setOnClickListener(new View.OnClickListener(this) { // from class: i.r42

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ ReorderableSelectableAdapter.SelectableIconEditableViewHolder f12715;

                {
                    this.f12715 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i3 = i2;
                    ReorderableSelectableAdapter.SelectableIconEditableViewHolder selectableIconEditableViewHolder = this.f12715;
                    if (i3 != 0) {
                        selectableIconEditableViewHolder.lambda$new$1(view2);
                    } else {
                        selectableIconEditableViewHolder.lambda$new$0(view2);
                    }
                }
            });
            final int i3 = 1;
            view.findViewById(R.id.action_reset).setOnClickListener(new View.OnClickListener(this) { // from class: i.r42

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ ReorderableSelectableAdapter.SelectableIconEditableViewHolder f12715;

                {
                    this.f12715 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i32 = i3;
                    ReorderableSelectableAdapter.SelectableIconEditableViewHolder selectableIconEditableViewHolder = this.f12715;
                    if (i32 != 0) {
                        selectableIconEditableViewHolder.lambda$new$1(view2);
                    } else {
                        selectableIconEditableViewHolder.lambda$new$0(view2);
                    }
                }
            });
        }

        public /* synthetic */ void lambda$new$0(View view) {
            int adapterPosition;
            Activity activity = ReorderableSelectableAdapter.this.getActivity();
            if (activity == null || (adapterPosition = getAdapterPosition()) < 0) {
                return;
            }
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            activity.startActivityForResult(Intent.createChooser(intent, view.getContext().getString(R.string.select_image)), adapterPosition);
        }

        public /* synthetic */ void lambda$new$1(View view) {
            int adapterPosition = getAdapterPosition();
            if (adapterPosition >= 0) {
                ((k01) ReorderableSelectableAdapter.this.mValues.get(adapterPosition)).setIconBitmap(null);
                ReorderableSelectableAdapter.this.notifyItemChanged(adapterPosition);
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SelectableIconViewHolder extends SelectableViewHolder {
        public ImageView icon;
        public TextView title;

        public SelectableIconViewHolder(View view, boolean z) {
            super(view, z);
            this.icon = (ImageView) view.findViewById(R.id.icon);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SelectableViewHolder extends androidx.recyclerview.widget.y implements ItemTouchHelperViewHolder {
        public CardView contentView;
        private boolean darkTheme;
        public CheckBox selection;

        public SelectableViewHolder(View view, boolean z) {
            super(view);
            this.darkTheme = z;
            this.contentView = (CardView) view.findViewById(R.id.contentView);
            this.selection = (CheckBox) view.findViewById(R.id.selection);
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperViewHolder
        public void onItemClear() {
            this.contentView.setForeground(null);
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperViewHolder
        public void onItemSelected() {
            CardView cardView = this.contentView;
            cardView.setForeground(ContextCompat.getDrawable(cardView.getContext(), this.darkTheme ? R.color.selection_overlay_dark : R.color.selection_overlay_light));
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class ViewHolder extends androidx.recyclerview.widget.y implements ItemTouchHelperViewHolder {
        public CardView contentView;
        private boolean darkTheme;
        public ETextView selection;

        public ViewHolder(View view, boolean z) {
            super(view);
            this.darkTheme = z;
            this.contentView = (CardView) view.findViewById(R.id.contentView);
            this.selection = (ETextView) view.findViewById(R.id.selection);
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperViewHolder
        public void onItemClear() {
            this.contentView.setForeground(null);
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperViewHolder
        public void onItemSelected() {
            CardView cardView = this.contentView;
            cardView.setForeground(ContextCompat.getDrawable(cardView.getContext(), this.darkTheme ? R.color.selection_overlay_dark : R.color.selection_overlay_light));
        }
    }

    public ReorderableSelectableAdapter(Activity activity, List<T> list, boolean z, boolean z2, boolean z3, ReorderableSelectableDialog.IconType iconType, TextView textView, int i2) {
        this.activityWeakReference = new WeakReference<>(activity);
        this.mValues = z3 ? new ArrayList<>(list) : list;
        this.darkTheme = z;
        this.enableSelection = z2;
        this.mOriginalValues = z3 ? list : null;
        this.noRecord = textView;
        this.iconType = iconType;
        if (textView != null) {
            textView.setTextColor(d43.m4483(d43.f4112));
        }
        setVisibility(textView, list.size() == 0 ? 0 : 8);
        this.customIconColor = d43.m4567(activity).m7861(null);
        this.fixTopNRecords = i2;
    }

    public boolean lambda$initIconPicker$0(c01 c01Var, String str, int i2, int i3, Intent intent) {
        ReorderableSelectableAdapter<T> reorderableSelectableAdapter;
        if (intent != null) {
            try {
                if (intent.getData() != null && i2 >= 0 && i2 < this.mValues.size()) {
                    reorderableSelectableAdapter = this;
                    try {
                        new bb1(c01Var) { // from class: acr.browser.lightning.view.ReorderableSelectableAdapter.1
                            lx0 file = null;
                            final /* synthetic */ Intent val$data;
                            final /* synthetic */ String val$iconFolderName;
                            final /* synthetic */ k01 val$record;
                            final /* synthetic */ int val$requestCode;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(c01 c01Var2, String str2, k01 k01Var, Intent intent2, int i22) {
                                super(c01Var2);
                                r3 = str2;
                                r4 = k01Var;
                                r5 = intent2;
                                r6 = i22;
                                this.file = null;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
                            @Override // i.xg0
                            public Void doInBackground() {
                                Bitmap m4436;
                                FileOutputStream m7025;
                                FileOutputStream fileOutputStream = null;
                                try {
                                    Activity activity = ReorderableSelectableAdapter.this.getActivity();
                                    ?? r3 = d43.f4112;
                                    if (activity == null) {
                                        activity = r3;
                                    }
                                    lx0 lx0Var = new lx0(activity.getFilesDir(), r3);
                                    lx0Var.m7027();
                                    this.file = new lx0(r4.getIconKey() + ".png", lx0Var);
                                    int m4435 = d43.m4435(24.0f);
                                    m4436 = d43.m4436(MediaStore.Images.Media.getBitmap(ReorderableSelectableAdapter.this.getActivity().getContentResolver(), r5.getData()), m4435, m4435);
                                    m7025 = this.file.m7025(null);
                                } catch (Throwable th) {
                                    th = th;
                                }
                                try {
                                    m4436.compress(Bitmap.CompressFormat.PNG, 100, m7025);
                                    r4.setIconBitmap(m4436);
                                    d43.m4387(m7025);
                                    return null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = m7025;
                                    try {
                                        d43.m4387(fileOutputStream);
                                        d43.m4408(this.file);
                                        throw th;
                                    } catch (Throwable th3) {
                                        d43.m4387(fileOutputStream);
                                        throw th3;
                                    }
                                }
                            }

                            @Override // i.xg0
                            public void onCancelled(Void r1, Throwable th) {
                                d43.m4408(this.file);
                            }

                            @Override // i.bb1
                            public void onSuccess2(Void r1) {
                                ReorderableSelectableAdapter.this.notifyItemChanged(r6);
                            }
                        }.execute();
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        d43.m4315(reorderableSelectableAdapter.getActivity(), th2.getMessage(), 1);
                        th2.printStackTrace();
                        return true;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                reorderableSelectableAdapter = this;
            }
        }
        return true;
    }

    public /* synthetic */ void lambda$onCreateViewHolder$1(androidx.recyclerview.widget.y yVar, View view) {
        int adapterPosition = yVar.getAdapterPosition();
        if (adapterPosition >= 0) {
            T t = this.mValues.get(adapterPosition);
            if (t.isDisabled()) {
                return;
            }
            t.setSelected(!t.isSelected());
            notifyItemChanged(adapterPosition);
        }
    }

    public static boolean setVisibility(View view, int i2) {
        if (view == null || view.getVisibility() == i2) {
            return false;
        }
        view.setVisibility(i2);
        return true;
    }

    /* renamed from: ۦۖ۫ */
    public static /* synthetic */ boolean m2049(ReorderableSelectableAdapter reorderableSelectableAdapter, c01 c01Var, String str, int i2, int i3, Intent intent) {
        return reorderableSelectableAdapter.lambda$initIconPicker$0(c01Var, str, i2, i3, intent);
    }

    public void destroy() {
        ComponentCallbacks2 activity = getActivity();
        if (this.iconType == ReorderableSelectableDialog.IconType.EDITABLE && (activity instanceof vw0)) {
            ((vw0) activity).setActivityResultListener(null);
        }
        this.activityWeakReference.clear();
    }

    public Activity getActivity() {
        WeakReference<Activity> weakReference = this.activityWeakReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.m
    public int getItemCount() {
        return this.mValues.size();
    }

    @Override // androidx.recyclerview.widget.m
    public int getItemViewType(int i2) {
        ReorderableSelectableDialog.IconType iconType = this.iconType;
        if (iconType == ReorderableSelectableDialog.IconType.EDITABLE) {
            return this.enableSelection ? 2 : 1;
        }
        ReorderableSelectableDialog.IconType iconType2 = ReorderableSelectableDialog.IconType.VIEWABLE;
        boolean z = this.enableSelection;
        return iconType == iconType2 ? z ? 4 : 3 : z ? 6 : 5;
    }

    public List<T> getItemsForSave() {
        List<T> list = this.mOriginalValues;
        List<T> list2 = this.mValues;
        HashMap hashMap = d43.O;
        return list == null ? list2 : list;
    }

    public boolean hasSelection() {
        if (!this.enableSelection) {
            return true;
        }
        List<T> list = this.mOriginalValues;
        if (list == null) {
            list = this.mValues;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isSelected()) {
                return true;
            }
        }
        return false;
    }

    public void initIconPicker(DialogInterface dialogInterface, String str) {
        c01 c01Var;
        ComponentCallbacks2 activity = getActivity();
        if (dialogInterface instanceof c01) {
            c01Var = (c01) dialogInterface;
        } else if (!(activity instanceof c01)) {
            return;
        } else {
            c01Var = (c01) activity;
        }
        if (this.iconType == ReorderableSelectableDialog.IconType.EDITABLE && (activity instanceof vw0)) {
            ((vw0) activity).setActivityResultListener(new ma1(this, c01Var, str, 16));
        }
    }

    @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
    public boolean isLongPressDragEnabled() {
        return true;
    }

    @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
    public boolean isMovable(int i2) {
        int i3 = this.fixTopNRecords;
        if (i3 <= 0 || i2 >= i3) {
            return this.mOriginalValues == null || this.mValues.size() == this.mOriginalValues.size();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (r3.darkTheme != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00a3, code lost:
    
        r3 = r5.getIconResLight();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x009e, code lost:
    
        r3 = r5.getIconResDark();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009c, code lost:
    
        if (r3.darkTheme != false) goto L72;
     */
    @Override // androidx.recyclerview.widget.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        TextView textView;
        Bitmap iconBitmap;
        ImageView imageView;
        ImageView imageView2;
        int iconResDark;
        T t = this.mValues.get(i2);
        if (yVar instanceof IconViewHolder) {
            IconViewHolder iconViewHolder = (IconViewHolder) yVar;
            ETextView eTextView = iconViewHolder.selection;
            eTextView.setText(t.getName(eTextView.getContext()));
            iconBitmap = t.getIconBitmap();
            Integer num = this.customIconColor;
            if (iconBitmap != null) {
                if (num != null) {
                    iconViewHolder.icon.clearColorFilter();
                }
                imageView2 = iconViewHolder.icon;
                imageView2.setImageBitmap(iconBitmap);
                return;
            }
            if (num != null) {
                iconViewHolder.icon.setColorFilter(num.intValue());
            }
            imageView = iconViewHolder.icon;
        } else {
            if (!(yVar instanceof SelectableIconViewHolder)) {
                if (yVar instanceof SelectableViewHolder) {
                    SelectableViewHolder selectableViewHolder = (SelectableViewHolder) yVar;
                    selectableViewHolder.selection.setChecked(t.isSelected());
                    selectableViewHolder.selection.setEnabled(!t.isDisabled());
                    selectableViewHolder.itemView.setEnabled(!t.isDisabled());
                    textView = selectableViewHolder.selection;
                } else if (!(yVar instanceof ViewHolder)) {
                    return;
                } else {
                    textView = ((ViewHolder) yVar).selection;
                }
                textView.setText(t.getName(textView.getContext()));
                return;
            }
            SelectableIconViewHolder selectableIconViewHolder = (SelectableIconViewHolder) yVar;
            selectableIconViewHolder.selection.setChecked(t.isSelected());
            selectableIconViewHolder.selection.setEnabled(!t.isDisabled());
            selectableIconViewHolder.itemView.setEnabled(!t.isDisabled());
            TextView textView2 = selectableIconViewHolder.title;
            CheckBox checkBox = selectableIconViewHolder.selection;
            HashMap hashMap = d43.O;
            if (textView2 == null) {
                textView2 = checkBox;
            }
            textView2.setText(t.getName(checkBox.getContext()));
            iconBitmap = t.getIconBitmap();
            Integer num2 = this.customIconColor;
            if (iconBitmap != null) {
                if (num2 != null) {
                    selectableIconViewHolder.icon.clearColorFilter();
                }
                imageView2 = selectableIconViewHolder.icon;
                imageView2.setImageBitmap(iconBitmap);
                return;
            }
            if (num2 != null) {
                selectableIconViewHolder.icon.setColorFilter(num2.intValue());
            }
            imageView = selectableIconViewHolder.icon;
        }
        imageView.setImageResource(iconResDark);
    }

    @Override // androidx.recyclerview.widget.m
    public androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        androidx.recyclerview.widget.y selectableIconEditableViewHolder = i2 == 2 ? new SelectableIconEditableViewHolder(from.inflate(R.layout.row_settings_selection_icon_editable, viewGroup, false), this.darkTheme) : i2 == 4 ? new SelectableIconViewHolder(from.inflate(R.layout.row_settings_selection_icon, viewGroup, false), this.darkTheme) : i2 == 6 ? new SelectableViewHolder(from.inflate(R.layout.row_settings_selection, viewGroup, false), this.darkTheme) : i2 == 1 ? new IconEditableViewHolder(from.inflate(R.layout.row_settings_no_selection_icon_editable, viewGroup, false), this.darkTheme) : i2 == 3 ? new IconViewHolder(from.inflate(R.layout.row_settings_no_selection_icon, viewGroup, false), this.darkTheme) : new ViewHolder(from.inflate(R.layout.row_settings_no_selection, viewGroup, false), this.darkTheme);
        selectableIconEditableViewHolder.itemView.setOnClickListener(new r60(26, this, selectableIconEditableViewHolder));
        return selectableIconEditableViewHolder;
    }

    @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
    public void onItemDismiss(int i2) {
        T remove = this.mValues.remove(i2);
        List<T> list = this.mOriginalValues;
        if (list != null) {
            list.remove(remove);
        }
        notifyItemRemoved(i2);
    }

    @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
    public void onItemIdle() {
    }

    @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
    public boolean onItemMove(int i2, int i3) {
        int i4 = this.fixTopNRecords;
        if (i4 > 0 && i3 < i4) {
            return false;
        }
        List<T> list = this.mOriginalValues;
        if (list != null) {
            Collections.swap(list, i2, i3);
        }
        Collections.swap(this.mValues, i2, i3);
        notifyItemMoved(i2, i3);
        return true;
    }

    public void reset(Context context) {
        List<T> list = this.mOriginalValues;
        if (list == null) {
            list = this.mValues;
        }
        for (T t : list) {
            t.setSelected(t.isDisabled() && t.isSelected());
        }
        List<T> list2 = this.mOriginalValues;
        if (list2 == null || list2.size() == this.mValues.size()) {
            notifyDataSetChanged();
        } else {
            search(context, null);
        }
    }

    public void search(Context context, String str) {
        if (this.mOriginalValues != null) {
            int size = this.mValues.size();
            this.mValues.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (TextUtils.isEmpty(str)) {
                this.mValues.addAll(this.mOriginalValues);
            } else {
                String lowerCase = str.toLowerCase(context.getResources().getConfiguration().locale);
                ArrayList arrayList = new ArrayList(this.mOriginalValues.size());
                for (T t : this.mOriginalValues) {
                    CharSequence name = t.getName(context);
                    if (name != null && name.toString().toLowerCase(context.getResources().getConfiguration().locale).contains(lowerCase)) {
                        arrayList.add(t);
                    }
                }
                this.mValues.addAll(arrayList);
                arrayList.clear();
            }
            if (this.mValues.size() > 0) {
                notifyItemRangeInserted(0, this.mValues.size());
            }
            setVisibility(this.noRecord, this.mValues.size() != 0 ? 8 : 0);
        }
    }

    public void setOrder() {
        List<T> list = this.mOriginalValues;
        if (list == null) {
            list = this.mValues;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            list.get(i2).setOrderId(i2);
        }
    }
}
