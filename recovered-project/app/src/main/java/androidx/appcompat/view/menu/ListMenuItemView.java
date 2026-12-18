package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.TintTypedArray;
import com.turbr00t.idm.R;
import i.jl1;
import i.t02;
import i.tk1;
import i.zk1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ListMenuItemView extends LinearLayout implements jl1, AbsListView.SelectionBoundsAdjuster {
    public LayoutInflater O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public CheckBox f605;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public TextView f606;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public ImageView f607;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public zk1 f608;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ImageView f609;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public TextView f610;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public RadioButton f611;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int f612;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final Context f613;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final Drawable f614;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final boolean f615;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f616;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public boolean f617;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final Drawable f618;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public ImageView f619;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public LinearLayout f620;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(getContext(), attributeSet, t02.f13763, i2, 0);
        this.f614 = obtainStyledAttributes.getDrawable(5);
        this.f612 = obtainStyledAttributes.getResourceId(1, -1);
        this.f617 = obtainStyledAttributes.getBoolean(7, false);
        this.f613 = context;
        this.f618 = obtainStyledAttributes.getDrawable(8);
        TypedArray obtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f615 = obtainStyledAttributes2.hasValue(0);
        obtainStyledAttributes.recycle();
        obtainStyledAttributes2.recycle();
    }

    private LayoutInflater getInflater() {
        LayoutInflater layoutInflater = this.O;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater from = LayoutInflater.from(getContext());
        this.O = from;
        return from;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f607;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f619;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f619.getLayoutParams();
        rect.top = this.f619.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // i.jl1
    public zk1 getItemData() {
        return this.f608;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if ((r0.isQwertyMode() ? r11.f17372 : r11.f17374) == 0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010d  */
    @Override // i.jl1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void initialize(zk1 zk1Var, int i2) {
        boolean z;
        int i3;
        String sb;
        this.f608 = zk1Var;
        boolean isVisible = zk1Var.isVisible();
        tk1 tk1Var = zk1Var.f17363;
        int i4 = 0;
        setVisibility(isVisible ? 0 : 8);
        setTitle(zk1Var.f17368);
        setCheckable(zk1Var.isCheckable());
        if (tk1Var.isShortcutsVisible()) {
            if ((tk1Var.isQwertyMode() ? zk1Var.f17372 : zk1Var.f17374) != 0) {
                z = true;
                tk1Var.isQwertyMode();
                if (z) {
                    zk1 zk1Var2 = this.f608;
                    tk1 tk1Var2 = zk1Var2.f17363;
                    if (tk1Var2.isShortcutsVisible()) {
                    }
                }
                i4 = 8;
                if (i4 == 0) {
                    TextView textView = this.f606;
                    zk1 zk1Var3 = this.f608;
                    tk1 tk1Var3 = zk1Var3.f17363;
                    char c = tk1Var3.isQwertyMode() ? zk1Var3.f17372 : zk1Var3.f17374;
                    if (c == 0) {
                        sb = "";
                    } else {
                        Resources resources = tk1Var3.getContext().getResources();
                        StringBuilder sb2 = new StringBuilder();
                        if (ViewConfiguration.get(tk1Var3.getContext()).hasPermanentMenuKey()) {
                            sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                        }
                        int i5 = tk1Var3.isQwertyMode() ? zk1Var3.f17364 : zk1Var3.f17371;
                        zk1.m10416(i5, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb2);
                        zk1.m10416(i5, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb2);
                        zk1.m10416(i5, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb2);
                        zk1.m10416(i5, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb2);
                        zk1.m10416(i5, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb2);
                        zk1.m10416(i5, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb2);
                        if (c == '\b') {
                            i3 = R.string.abc_menu_delete_shortcut_label;
                        } else if (c == '\n') {
                            i3 = R.string.abc_menu_enter_shortcut_label;
                        } else if (c != ' ') {
                            sb2.append(c);
                            sb = sb2.toString();
                        } else {
                            i3 = R.string.abc_menu_space_shortcut_label;
                        }
                        sb2.append(resources.getString(i3));
                        sb = sb2.toString();
                    }
                    textView.setText(sb);
                }
                if (this.f606.getVisibility() != i4) {
                    this.f606.setVisibility(i4);
                }
                setIcon(zk1Var.getIcon());
                setEnabled(zk1Var.isEnabled());
                setSubMenuArrowVisible(zk1Var.hasSubMenu());
                setContentDescription(zk1Var.f17359);
            }
        }
        z = false;
        tk1Var.isQwertyMode();
        if (z) {
        }
        i4 = 8;
        if (i4 == 0) {
        }
        if (this.f606.getVisibility() != i4) {
        }
        setIcon(zk1Var.getIcon());
        setEnabled(zk1Var.isEnabled());
        setSubMenuArrowVisible(zk1Var.hasSubMenu());
        setContentDescription(zk1Var.f17359);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f614);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f610 = textView;
        int i2 = this.f612;
        if (i2 != -1) {
            textView.setTextAppearance(this.f613, i2);
        }
        this.f606 = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f607 = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f618);
        }
        this.f619 = (ImageView) findViewById(R.id.group_divider);
        this.f620 = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        if (this.f609 != null && this.f617) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f609.getLayoutParams();
            int i4 = layoutParams.height;
            if (i4 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i4;
            }
        }
        super.onMeasure(i2, i3);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        TextView textView;
        TextView textView2;
        if (!z && this.f611 == null && this.f605 == null) {
            return;
        }
        if ((this.f608.f17380 & 4) != 0) {
            if (this.f611 == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f611 = radioButton;
                LinearLayout linearLayout = this.f620;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f611;
            textView2 = this.f605;
            textView = textView2;
        } else {
            if (this.f605 == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f605 = checkBox;
                LinearLayout linearLayout2 = this.f620;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f605;
            textView = this.f611;
            textView2 = compoundButton;
        }
        if (!z) {
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            RadioButton radioButton2 = this.f611;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
                return;
            }
            return;
        }
        compoundButton.setChecked(this.f608.isChecked());
        if (compoundButton.getVisibility() != 0) {
            compoundButton.setVisibility(0);
        }
        if (textView == null || textView.getVisibility() == 8) {
            return;
        }
        textView.setVisibility(8);
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.f608.f17380 & 4) != 0) {
            if (this.f611 == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f611 = radioButton;
                LinearLayout linearLayout = this.f620;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f611;
        } else {
            if (this.f605 == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f605 = checkBox;
                LinearLayout linearLayout2 = this.f620;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f605;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.f616 = z;
        this.f617 = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f619;
        if (imageView != null) {
            imageView.setVisibility((this.f615 || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z = this.f608.f17363.getOptionalIconsVisible() || this.f616;
        if (z || this.f617) {
            ImageView imageView = this.f609;
            if (imageView == null && drawable == null && !this.f617) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f609 = imageView2;
                LinearLayout linearLayout = this.f620;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f617) {
                this.f609.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f609;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f609.getVisibility() != 0) {
                this.f609.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.f610;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.f610.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.f610.getVisibility() != 0) {
                this.f610.setVisibility(0);
            }
        }
    }
}
