package acr.browser.lightning.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.MaxScreenWidthLinearLayout;
import com.rengwuxian.materialedittext.PImageView;
import com.rengwuxian.materialedittext.PTextView;
import com.turbr00t.idm.R;
import i.d43;
import i.mx0;
import i.n2;
import i.zw1;
import java.util.HashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class IDMMenu extends PopupWindow implements PopupWindow.OnDismissListener {
    private static final int VIEW_TYPE_CHECKBOX = 1;
    private static final int VIEW_TYPE_CHECKBOX_ICON = 2;
    private static final int VIEW_TYPE_ICON = 3;
    private final Adapter adapter;
    private final View anchor;
    private final boolean bottomMenu;
    private final Callback callback;
    private final boolean darkTheme;
    private final boolean keyboardOpen;
    private final int maxHeight;
    private final int parentWidth;
    private final int yOffset;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Adapter extends ArrayAdapter<IDMMenuItem> {
        private final boolean enableIcon;

        public Adapter(Context context, List<IDMMenuItem> list, boolean z) {
            super(context, 0, list);
            this.enableIcon = z;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i2) {
            IDMMenuItem iDMMenuItem = (IDMMenuItem) getItem(i2);
            if (iDMMenuItem != null && iDMMenuItem.isCheckable()) {
                return this.enableIcon ? 2 : 1;
            }
            if (this.enableIcon) {
                return 3;
            }
            return super.getItemViewType(i2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0098, code lost:
        
            if (r5 != null) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0040, code lost:
        
            if (r5 != null) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x00a2, code lost:
        
            r3.setImageResource(r2.getIcon());
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x009a, code lost:
        
            r3.setImageBitmap(r2.getIconBitmap());
         */
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public View getView(int i2, View view, ViewGroup viewGroup) {
            ViewHolder viewHolder;
            PTextView pTextView;
            IconViewHolder iconViewHolder;
            PImageView pImageView;
            CheckableViewHolder checkableViewHolder;
            CheckableIconViewHolder checkableIconViewHolder;
            int itemViewType = getItemViewType(i2);
            IDMMenuItem iDMMenuItem = (IDMMenuItem) getItem(i2);
            if (itemViewType == 2) {
                if (view == null) {
                    view = zw1.m10442(viewGroup, R.layout.checkbox_icon_row_popup_menu, viewGroup, false);
                    checkableIconViewHolder = new CheckableIconViewHolder(view);
                    view.setTag(checkableIconViewHolder);
                } else {
                    checkableIconViewHolder = (CheckableIconViewHolder) view.getTag();
                }
                if (iDMMenuItem != null) {
                    checkableIconViewHolder.selection.setChecked(iDMMenuItem.isChecked());
                    checkableIconViewHolder.text.setText(iDMMenuItem.getTitle());
                    Bitmap iconBitmap = iDMMenuItem.getIconBitmap();
                    pImageView = checkableIconViewHolder.icon;
                }
            } else if (itemViewType == 1) {
                if (view == null) {
                    view = zw1.m10442(viewGroup, R.layout.checkbox_row_popup_menu, viewGroup, false);
                    checkableViewHolder = new CheckableViewHolder(view);
                    view.setTag(checkableViewHolder);
                } else {
                    checkableViewHolder = (CheckableViewHolder) view.getTag();
                }
                if (iDMMenuItem != null) {
                    checkableViewHolder.selection.setChecked(iDMMenuItem.isChecked());
                    pTextView = checkableViewHolder.text;
                    pTextView.setText(iDMMenuItem.getTitle());
                }
            } else if (itemViewType == 3) {
                if (view == null) {
                    view = zw1.m10442(viewGroup, R.layout.row_icon_popup_menu, viewGroup, false);
                    iconViewHolder = new IconViewHolder(view);
                    view.setTag(iconViewHolder);
                } else {
                    iconViewHolder = (IconViewHolder) view.getTag();
                }
                if (iDMMenuItem != null) {
                    iconViewHolder.text.setText(iDMMenuItem.getTitle());
                    Bitmap iconBitmap2 = iDMMenuItem.getIconBitmap();
                    pImageView = iconViewHolder.icon;
                }
            } else {
                if (view == null) {
                    view = zw1.m10442(viewGroup, R.layout.row_popup_menu, viewGroup, false);
                    viewHolder = new ViewHolder(view);
                    view.setTag(viewHolder);
                } else {
                    viewHolder = (ViewHolder) view.getTag();
                }
                if (iDMMenuItem != null) {
                    pTextView = viewHolder.text;
                    pTextView.setText(iDMMenuItem.getTitle());
                }
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 4;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface Callback {
        void onDismiss(IDMMenu iDMMenu);

        void onItemClick(IDMMenuItem iDMMenuItem);

        void setHeaderListeners(View view);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class CheckableIconViewHolder extends CheckableViewHolder {
        public PImageView icon;

        public CheckableIconViewHolder(View view) {
            super(view);
            this.icon = (PImageView) view.findViewById(R.id.icon);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class CheckableViewHolder extends androidx.recyclerview.widget.y {
        public CheckBox selection;
        public PTextView text;

        public CheckableViewHolder(View view) {
            super(view);
            this.text = (PTextView) view.findViewById(R.id.text);
            this.selection = (CheckBox) view.findViewById(R.id.selection);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class IconViewHolder extends ViewHolder {
        public PImageView icon;

        public IconViewHolder(View view) {
            super(view);
            this.icon = (PImageView) view.findViewById(R.id.icon);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class ViewHolder extends androidx.recyclerview.widget.y {
        public PTextView text;

        public ViewHolder(View view) {
            super(view);
            this.text = (PTextView) view.findViewById(R.id.text);
        }
    }

    public IDMMenu(Context context, boolean z, int i2, int i3, int i4, View view, boolean z2, boolean z3, int i5, List<IDMMenuItem> list, Callback callback) {
        this(context, z, i2, i3, i4, view, z2, z3, i5, list, false, callback);
    }

    public IDMMenu(Context context, boolean z, int i2, int i3, int i4, View view, boolean z2, boolean z3, int i5, List<IDMMenuItem> list, boolean z4, Callback callback) {
        super(context);
        setAnimationStyle(isRTL(context) ? z2 ? R.style.MenuBottomAnimationRtl : R.style.MenuTopAnimationRtl : z2 ? R.style.MenuBottomAnimation : R.style.MenuTopAnimation);
        this.darkTheme = z;
        this.parentWidth = i3;
        this.maxHeight = i4;
        this.anchor = view;
        this.bottomMenu = z2;
        this.keyboardOpen = z4;
        this.yOffset = i5;
        this.callback = callback;
        this.adapter = new Adapter(context, list, z3);
        initList(context, i2);
    }

    private int getAnchorTopInRootWindow() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        this.anchor.getLocationInWindow(iArr);
        View findViewById = this.anchor.getRootView().findViewById(android.R.id.content);
        if (findViewById == null) {
            findViewById = this.anchor.getRootView();
        }
        if (findViewById != null) {
            findViewById.getLocationInWindow(iArr2);
        }
        return iArr[1] - iArr2[1];
    }

    private LayerDrawable getLayerBackground(Context context, int i2) {
        HashMap hashMap = d43.O;
        float applyDimension = TypedValue.applyDimension(1, 12.0f, Resources.getSystem().getDisplayMetrics());
        GradientDrawable gradientDrawable = new GradientDrawable();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(this.darkTheme ? "#80323232" : "#80bebebe"));
        gradientDrawable2.setColor(i2);
        gradientDrawable.setCornerRadius(applyDimension);
        gradientDrawable2.setCornerRadius(applyDimension);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
        int i3 = 1 << (this.bottomMenu ? 1 : 0);
        layerDrawable.setLayerInset(1, i3, i3, i3, i3);
        return layerDrawable;
    }

    private void initList(Context context, int i2) {
        int parseColor;
        Drawable layerBackground;
        int parseColor2;
        MaxScreenWidthLinearLayout maxScreenWidthLinearLayout = (MaxScreenWidthLinearLayout) LayoutInflater.from(context).inflate(this.bottomMenu ? R.layout.menu_option_bottom : R.layout.menu_option, (ViewGroup) null);
        if (this.parentWidth > 0) {
            maxScreenWidthLinearLayout.setMinWidth(0.0f);
            maxScreenWidthLinearLayout.setWidthPercent(0.0f);
            setWidth((int) Math.min(this.parentWidth * 0.7f, d43.m4435(30.0f) + context.getResources().getDimensionPixelSize(R.dimen.menu_min_width)));
        } else {
            setWidth(-2);
        }
        Integer m7860 = d43.m4567(context).m7860(null);
        if (this.bottomMenu) {
            setHeight(-1);
            maxScreenWidthLinearLayout.findViewById(R.id.filler).setOnClickListener(new n2(this, 6));
            MaxScreenWidthLinearLayout maxScreenWidthLinearLayout2 = (MaxScreenWidthLinearLayout) maxScreenWidthLinearLayout.findViewById(R.id.popup_layout);
            if (m7860 != null) {
                parseColor2 = m7860.intValue();
            } else {
                parseColor2 = Color.parseColor(this.darkTheme ? "#ff303030" : "#ffffff");
            }
            maxScreenWidthLinearLayout2.setBackgroundDrawable(getLayerBackground(context, parseColor2));
            int i3 = this.maxHeight;
            if (i3 > 0) {
                maxScreenWidthLinearLayout2.setMaxHeight(i3);
            }
            layerBackground = ContextCompat.getDrawable(context, R.color.transparent);
        } else {
            int i4 = this.maxHeight;
            if (i4 > 0) {
                maxScreenWidthLinearLayout.setMaxHeight(i4);
            }
            setHeight(-2);
            if (m7860 != null) {
                parseColor = m7860.intValue();
            } else {
                parseColor = Color.parseColor(this.darkTheme ? "#ff303030" : "#ffffff");
            }
            layerBackground = getLayerBackground(context, parseColor);
        }
        setBackgroundDrawable(layerBackground);
        int i5 = 0;
        if (this.keyboardOpen) {
            setFocusable(false);
            setOutsideTouchable(true);
        } else {
            setFocusable(true);
        }
        setOnDismissListener(this);
        ViewStub viewStub = (ViewStub) maxScreenWidthLinearLayout.findViewById(R.id.header_viewstub);
        if (i2 != 0) {
            viewStub.setLayoutResource(i2);
            View inflate = viewStub.inflate();
            Callback callback = this.callback;
            if (callback != null) {
                callback.setHeaderListeners(inflate);
            }
        } else {
            viewStub.setVisibility(8);
        }
        ListView listView = (ListView) maxScreenWidthLinearLayout.findViewById(R.id.list);
        listView.setStackFromBottom(this.bottomMenu);
        listView.setOnItemClickListener(new mx0(this, i5));
        listView.setAdapter((ListAdapter) this.adapter);
        setElevation(d43.m4435(30.0f));
        setContentView(maxScreenWidthLinearLayout);
    }

    private boolean isKeyboardAnchoredBottomMenu() {
        return this.bottomMenu && this.keyboardOpen;
    }

    private boolean isRTL(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public /* synthetic */ void lambda$initList$0(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initList$1(AdapterView adapterView, View view, int i2, long j) {
        Callback callback = this.callback;
        if (callback != null) {
            callback.onItemClick((IDMMenuItem) this.adapter.getItem(i2));
        }
        dismiss();
    }

    /* renamed from: ۦۖۨ */
    public static /* synthetic */ void m1863(IDMMenu iDMMenu, View view) {
        iDMMenu.lambda$initList$0(view);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        Callback callback = this.callback;
        if (callback != null) {
            callback.onDismiss(this);
        }
    }

    public void show(Context context) {
        View view;
        int i2;
        if (this.bottomMenu) {
            if (isKeyboardAnchoredBottomMenu()) {
                int anchorTopInRootWindow = getAnchorTopInRootWindow();
                if (anchorTopInRootWindow > 0) {
                    setHeight(anchorTopInRootWindow);
                }
                view = this.anchor;
                i2 = (isRTL(context) ? 8388611 : 8388613) | 48;
            } else {
                view = this.anchor;
                i2 = (isRTL(context) ? 8388611 : 8388613) | 80;
            }
            super.showAtLocation(view, i2, 0, 0);
            return;
        }
        if (this.yOffset != 0) {
            try {
                boolean isRTL = isRTL(context);
                View view2 = this.anchor;
                if (isRTL) {
                    super.showAsDropDown(view2, 0, this.yOffset, 8388661);
                    return;
                } else {
                    super.showAsDropDown(view2, isRTL(context) ? 0 : this.anchor.getContext().getResources().getDisplayMetrics().widthPixels, this.yOffset);
                    return;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        super.showAsDropDown(this.anchor);
    }
}
