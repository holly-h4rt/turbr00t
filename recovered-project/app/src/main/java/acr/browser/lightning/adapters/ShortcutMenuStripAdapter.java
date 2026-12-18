package acr.browser.lightning.adapters;

import acr.browser.lightning.utils.MenuStripCallback;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.y;
import com.aspsine.multithreaddownload.core.MenuStripInfo;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.turbr00t.idm.R;
import i.c4;
import i.d43;
import i.n2;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ShortcutMenuStripAdapter extends m {
    private static final int VIEW_TYPE_FILL = 2;
    private static final int VIEW_TYPE_FIT = 3;
    private static final int VIEW_TYPE_LABEL = 1;
    private static final int VIEW_TYPE_LABEL_FILL = 4;
    private static final int VIEW_TYPE_LABEL_FIT = 5;
    private final MenuStripCallback callback;
    private final boolean dakTheme;
    private final int defMinItemWidthHeight;
    private final int defMinItemWidthHeightNoLabel;
    private final boolean enableLabel;
    private final int gravity;
    private final boolean horizontal;
    private final int iconColor;
    private final boolean incognito;
    private final int minItemHeightOrWidth;
    private final RecyclerView recyclerView;
    private final int textColor;
    private final List<MenuStripInfo> values;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class FillLabelViewHolder extends LabelViewHolder {
        public FillLabelViewHolder(View view) {
            super(view);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class FillViewHolder extends ViewHolder {
        public FillViewHolder(View view) {
            super(view);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class FitLabelViewHolder extends LabelViewHolder {
        public FitLabelViewHolder(View view) {
            super(view);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class FitViewHolder extends ViewHolder {
        public FitViewHolder(View view) {
            super(view);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class LabelViewHolder extends ViewHolder {
        public int defLabelColor;
        public TextView label;

        public LabelViewHolder(View view) {
            super(view);
            this.defLabelColor = 0;
            TextView textView = (TextView) view.findViewById(R.id.label);
            this.label = textView;
            if (textView != null && textView.getTextColors() != null) {
                this.defLabelColor = this.label.getTextColors().getDefaultColor();
            }
            if (ShortcutMenuStripAdapter.this.minItemHeightOrWidth <= 0) {
                this.minThickness = ShortcutMenuStripAdapter.this.defMinItemWidthHeight;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class ViewHolder extends y {
        public ImageView icon;
        public int minThickness;

        public ViewHolder(View view) {
            super(view);
            this.minThickness = 0;
            this.icon = (ImageView) view.findViewById(R.id.icon);
            if (ShortcutMenuStripAdapter.this.minItemHeightOrWidth > 0) {
                this.minThickness = ShortcutMenuStripAdapter.this.minItemHeightOrWidth;
                boolean z = ShortcutMenuStripAdapter.this.horizontal;
                int i2 = ShortcutMenuStripAdapter.this.minItemHeightOrWidth;
                if (z) {
                    view.setMinimumWidth(i2);
                } else {
                    view.setMinimumHeight(i2);
                }
            } else {
                this.minThickness = ShortcutMenuStripAdapter.this.defMinItemWidthHeightNoLabel;
            }
            view.setOnClickListener(new n2(this, 24));
            view.setOnLongClickListener(new c4(this, 12));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            int adapterPosition = getAdapterPosition();
            MenuStripCallback menuStripCallback = ShortcutMenuStripAdapter.this.callback;
            ShortcutMenuStripAdapter shortcutMenuStripAdapter = ShortcutMenuStripAdapter.this;
            menuStripCallback.onClick(shortcutMenuStripAdapter, this.icon, adapterPosition, (MenuStripInfo) shortcutMenuStripAdapter.values.get(adapterPosition));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$new$1(View view) {
            int adapterPosition = getAdapterPosition();
            MenuStripCallback menuStripCallback = ShortcutMenuStripAdapter.this.callback;
            ShortcutMenuStripAdapter shortcutMenuStripAdapter = ShortcutMenuStripAdapter.this;
            return menuStripCallback.onLongClick(shortcutMenuStripAdapter, this.icon, adapterPosition, (MenuStripInfo) shortcutMenuStripAdapter.values.get(adapterPosition));
        }

        public void setMinThickness(int i2) {
            if (this.minThickness != i2) {
                this.minThickness = i2;
                boolean z = ShortcutMenuStripAdapter.this.horizontal;
                View view = this.itemView;
                if (z) {
                    view.setMinimumWidth(i2);
                } else {
                    view.setMinimumHeight(i2);
                }
            }
        }
    }

    public ShortcutMenuStripAdapter(boolean z, RecyclerView recyclerView, List<MenuStripInfo> list, MenuStripCallback menuStripCallback, boolean z2, int i2, int i3, boolean z3, boolean z4, int i4, int i5) {
        this.incognito = z;
        this.values = list;
        this.callback = menuStripCallback;
        this.horizontal = z2;
        this.textColor = i3;
        this.iconColor = i2;
        this.dakTheme = z3;
        this.enableLabel = z4;
        this.gravity = i4;
        this.minItemHeightOrWidth = i5;
        this.recyclerView = recyclerView;
        this.defMinItemWidthHeight = d43.m4435(recyclerView.getContext().getResources().getInteger(R.integer.menustrip_label_min_width));
        this.defMinItemWidthHeightNoLabel = d43.m4435(recyclerView.getContext().getResources().getInteger(R.integer.menustrip_no_label_min_width));
    }

    public void clear() {
        int size = this.values.size();
        if (size > 0) {
            this.values.clear();
            notifyItemRangeRemoved(0, size);
        }
        this.recyclerView.getRecycledViewPool().m7459();
    }

    @Override // androidx.recyclerview.widget.m
    public int getItemCount() {
        return this.values.size();
    }

    @Override // androidx.recyclerview.widget.m
    public int getItemViewType(int i2) {
        int i3 = this.gravity;
        boolean z = this.enableLabel;
        if (i3 == 5) {
            return z ? 4 : 2;
        }
        if (i3 == 6) {
            return !z ? 3 : 5;
        }
        if (z) {
            return 1;
        }
        return super.getItemViewType(i2);
    }

    public boolean hasAction(int i2, String str) {
        for (int i3 = 0; i3 < this.values.size(); i3++) {
            MenuStripInfo menuStripInfo = this.values.get(i3);
            if (menuStripInfo.getActionId() == i2 && ((TextUtils.isEmpty(str) && TextUtils.isEmpty(menuStripInfo.getData())) || d43.m4273(menuStripInfo.getData(), str))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0077, code lost:
    
        if (r5.enableLabel != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0097, code lost:
    
        r0 = r5.defMinItemWidthHeightNoLabel;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0094, code lost:
    
        r0 = r5.defMinItemWidthHeight;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0083, code lost:
    
        if (r0 > 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0092, code lost:
    
        if (r5.enableLabel != false) goto L41;
     */
    @Override // androidx.recyclerview.widget.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBindViewHolder(ViewHolder viewHolder, int i2) {
        int i3;
        int iconResLight;
        int iconResDark;
        LabelViewHolder labelViewHolder;
        TextView textView;
        MenuStripInfo menuStripInfo = this.values.get(i2);
        if ((viewHolder instanceof FillViewHolder) || (viewHolder instanceof FillLabelViewHolder)) {
            if (viewHolder.itemView.getLayoutParams() instanceof FlexboxLayoutManager.LayoutParams) {
                boolean z = this.horizontal;
                RecyclerView recyclerView = this.recyclerView;
                int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
                FlexboxLayoutManager.LayoutParams layoutParams = (FlexboxLayoutManager.LayoutParams) viewHolder.itemView.getLayoutParams();
                if (width > 0) {
                    int i4 = this.minItemHeightOrWidth;
                    if (i4 <= 0) {
                        i4 = this.enableLabel ? this.defMinItemWidthHeight : this.defMinItemWidthHeightNoLabel;
                    }
                    if (getItemCount() * i4 < width) {
                        layoutParams.setFlexGrow(1.0f);
                        layoutParams.setFlexShrink(1.0f);
                        if (this.minItemHeightOrWidth > 0) {
                        }
                    } else {
                        layoutParams.setFlexGrow(0.0f);
                        layoutParams.setFlexShrink(1.0f);
                        i3 = this.minItemHeightOrWidth;
                    }
                } else {
                    layoutParams.setFlexGrow(1.0f);
                    layoutParams.setFlexShrink(1.0f);
                    if (this.minItemHeightOrWidth > 0) {
                    }
                }
                viewHolder.setMinThickness(i3);
            }
        } else if (((viewHolder instanceof FitViewHolder) || (viewHolder instanceof FitLabelViewHolder)) && (viewHolder.itemView.getLayoutParams() instanceof FlexboxLayoutManager.LayoutParams)) {
            FlexboxLayoutManager.LayoutParams layoutParams2 = (FlexboxLayoutManager.LayoutParams) viewHolder.itemView.getLayoutParams();
            layoutParams2.setFlexGrow(1.0f);
            layoutParams2.setFlexShrink(1.0f);
        }
        if (menuStripInfo.getIconBitmap() != null) {
            boolean isApplyIconColor = menuStripInfo.isApplyIconColor();
            int i5 = this.iconColor;
            if (isApplyIconColor) {
                if (i5 != 0) {
                    viewHolder.icon.setColorFilter(i5);
                }
            } else if (i5 != 0) {
                viewHolder.icon.clearColorFilter();
            }
            viewHolder.icon.setImageBitmap(menuStripInfo.getIconBitmap());
        } else {
            if (menuStripInfo.getActionId() == 4 && this.incognito) {
                iconResLight = R.drawable.ic_action_browser_small_light;
                iconResDark = R.drawable.ic_action_browser_small_dark;
            } else {
                iconResLight = menuStripInfo.getIconResLight();
                iconResDark = menuStripInfo.getIconResDark();
            }
            int i6 = this.iconColor;
            if (i6 != 0) {
                viewHolder.icon.setColorFilter(i6);
                viewHolder.icon.setImageResource(iconResDark);
            } else {
                ImageView imageView = viewHolder.icon;
                if (this.dakTheme) {
                    iconResLight = iconResDark;
                }
                imageView.setImageResource(iconResLight);
            }
        }
        viewHolder.icon.setAlpha(menuStripInfo.isDisabled() ? 0.5f : 1.0f);
        if ((viewHolder instanceof LabelViewHolder) && (textView = (labelViewHolder = (LabelViewHolder) viewHolder).label) != null) {
            int i7 = this.textColor;
            if (i7 != 0 || (i7 = labelViewHolder.defLabelColor) != 0) {
                textView.setTextColor(i7);
            }
            setTextWithVisibility(labelViewHolder.label, menuStripInfo.getLabel());
            labelViewHolder.label.setAlpha(menuStripInfo.isDisabled() ? 0.5f : 1.0f);
        }
        viewHolder.itemView.setEnabled(!menuStripInfo.isDisabled());
    }

    @Override // androidx.recyclerview.widget.m
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        ViewHolder viewHolder;
        int i3 = R.layout.row_menu_strip_vertical;
        if (i2 == 4) {
            LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
            if (this.horizontal) {
                i3 = R.layout.row_menu_strip_horizontal;
            }
            return new FillLabelViewHolder(from.inflate(i3, viewGroup, false));
        }
        if (i2 == 5) {
            LayoutInflater from2 = LayoutInflater.from(viewGroup.getContext());
            if (this.horizontal) {
                i3 = R.layout.row_menu_strip_horizontal;
            }
            viewHolder = new FitLabelViewHolder(from2.inflate(i3, viewGroup, false));
        } else if (i2 == 1) {
            LayoutInflater from3 = LayoutInflater.from(viewGroup.getContext());
            if (this.horizontal) {
                i3 = R.layout.row_menu_strip_horizontal;
            }
            viewHolder = new LabelViewHolder(from3.inflate(i3, viewGroup, false));
        } else {
            int i4 = R.layout.row_menu_strip_vertical_no_label;
            if (i2 == 2) {
                LayoutInflater from4 = LayoutInflater.from(viewGroup.getContext());
                if (this.horizontal) {
                    i4 = R.layout.row_menu_strip_horizontal_no_label;
                }
                viewHolder = new FillViewHolder(from4.inflate(i4, viewGroup, false));
            } else if (i2 == 3) {
                LayoutInflater from5 = LayoutInflater.from(viewGroup.getContext());
                if (this.horizontal) {
                    i4 = R.layout.row_menu_strip_horizontal_no_label;
                }
                viewHolder = new FitViewHolder(from5.inflate(i4, viewGroup, false));
            } else {
                LayoutInflater from6 = LayoutInflater.from(viewGroup.getContext());
                if (this.horizontal) {
                    i4 = R.layout.row_menu_strip_horizontal_no_label;
                }
                viewHolder = new ViewHolder(from6.inflate(i4, viewGroup, false));
            }
        }
        return viewHolder;
    }

    public void replaceAndNotify(List<MenuStripInfo> list) {
        int size = this.values.size();
        if (size > 0) {
            this.values.clear();
            notifyItemRangeRemoved(0, size);
        }
        if (list.size() > 0) {
            this.values.addAll(list);
            notifyItemRangeInserted(0, this.values.size());
        }
    }

    public void setTextWithVisibility(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        if (textView.getVisibility() != i2) {
            textView.setVisibility(i2);
        }
    }

    public void toggleMenuItemStateAndNotify(int i2, String str, boolean z) {
        for (int i3 = 0; i3 < this.values.size(); i3++) {
            MenuStripInfo menuStripInfo = this.values.get(i3);
            if (menuStripInfo.getActionId() == i2 && ((TextUtils.isEmpty(str) && TextUtils.isEmpty(menuStripInfo.getData())) || d43.m4273(menuStripInfo.getData(), str))) {
                if (z != menuStripInfo.isDisabled()) {
                    menuStripInfo.setDisabled(z);
                    notifyItemChanged(i3);
                    return;
                }
                return;
            }
        }
    }
}
