package i;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import com.turbr00t.idm.R;
import java.text.NumberFormat;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ei1 {
    protected ListAdapter adapter;
    protected boolean alwaysCallInputCallback;
    protected boolean alwaysCallMultiChoiceCallback;
    protected boolean alwaysCallSingleChoiceCallback;
    protected boolean autoDismiss;
    protected ci1 backPressedListener;
    protected int backgroundColor;
    protected int btnSelectorNegative;
    protected int btnSelectorNeutral;
    protected int btnSelectorPositive;
    protected int btnSelectorStacked;
    protected hs0 btnStackedGravity;
    protected int buttonRippleColor;
    protected hs0 buttonsGravity;
    protected fi1 callback;
    protected DialogInterface.OnCancelListener cancelListener;
    protected boolean cancelable;
    protected boolean canceledOnTouchOutside;
    protected CharSequence content;
    protected int contentColor;
    protected boolean contentColorSet;
    protected hs0 contentGravity;
    protected float contentLineSpacingMultiplier;
    protected final Context context;
    protected View customView;
    protected boolean disableAnimation;
    protected boolean disableChoices;
    protected DialogInterface.OnDismissListener dismissListener;
    protected int dividerColor;
    protected boolean dividerColorSet;
    protected boolean forceStacking;
    protected Drawable icon;
    protected boolean indeterminateIsHorizontalProgress;
    protected boolean indeterminateProgress;
    protected boolean inputAllowEmpty;
    protected hi1 inputCallback;
    protected CharSequence inputHint;
    protected boolean inputMatchParent;
    protected int inputMaxLength;
    protected int inputMinLength;
    protected CharSequence inputPrefill;
    protected int inputRangeErrorColor;
    protected int inputType;
    protected int itemColor;
    protected boolean itemColorSet;
    protected int[] itemIds;
    protected int itemLineCount;
    protected CharSequence[] items;
    protected hs0 itemsGravity;
    protected DialogInterface.OnKeyListener keyListener;
    protected boolean limitIconToDefaultSize;
    protected int lineCount;
    protected ColorStateList linkColor;
    protected ii1 listCallback;
    protected ii1 listCallbackCustom;
    protected ji1 listCallbackMultiChoice;
    protected ki1 listCallbackSingleChoice;
    protected int listDividerColor;
    protected int listSelector;
    protected int maxIconSize;
    protected int maxLineCount;
    protected Typeface mediumFont;
    protected ColorStateList negativeColor;
    protected boolean negativeColorSet;
    protected CharSequence negativeText;
    protected ColorStateList neutralColor;
    protected boolean neutralColorSet;
    protected CharSequence neutralText;
    protected li1 onAnyCallback;
    protected li1 onNegativeCallback;
    protected li1 onNeutralCallback;
    protected li1 onPositiveCallback;
    protected ColorStateList positiveColor;
    protected boolean positiveColorSet;
    protected CharSequence positiveText;
    protected int progress;
    protected int progressMax;
    protected String progressNumberFormat;
    protected NumberFormat progressPercentFormat;
    protected Typeface regularFont;
    protected int selectedIndex;
    protected Integer[] selectedIndices;
    protected boolean showKeyboard;
    protected DialogInterface.OnShowListener showListener;
    protected boolean showMinMax;
    protected boolean showProgressInSizeFormat;
    protected nm2 theme;
    protected CharSequence title;
    protected int titleColor;
    protected boolean titleColorSet;
    protected hs0 titleGravity;
    protected int titleMaxLineCount;
    protected di1 titleRightIconClickListener;
    protected int titleRightIconId;
    protected int widgetColor;
    protected boolean widgetColorSet;
    protected boolean wrapCustomViewInScroll;

    public ei1(Context context) {
        int m8594;
        hs0 hs0Var = hs0.f6834;
        this.titleGravity = hs0Var;
        this.contentGravity = hs0Var;
        hs0 hs0Var2 = hs0.f6837;
        this.btnStackedGravity = hs0Var2;
        this.itemsGravity = hs0Var;
        this.buttonsGravity = hs0Var;
        this.buttonRippleColor = 0;
        this.titleColor = -1;
        this.contentColor = -1;
        this.itemLineCount = 0;
        this.disableChoices = false;
        this.alwaysCallMultiChoiceCallback = false;
        this.alwaysCallSingleChoiceCallback = false;
        nm2 nm2Var = nm2.f10307;
        this.theme = nm2Var;
        this.cancelable = true;
        this.canceledOnTouchOutside = true;
        this.contentLineSpacingMultiplier = 1.2f;
        this.selectedIndex = -1;
        this.selectedIndices = null;
        this.autoDismiss = true;
        this.maxIconSize = -1;
        this.listDividerColor = 0;
        this.progress = -2;
        this.progressMax = 0;
        this.inputType = -1;
        this.inputMinLength = -1;
        this.inputMaxLength = -1;
        this.inputRangeErrorColor = 0;
        this.titleColorSet = false;
        this.contentColorSet = false;
        this.itemColorSet = false;
        this.positiveColorSet = false;
        this.neutralColorSet = false;
        this.negativeColorSet = false;
        this.widgetColorSet = false;
        this.dividerColorSet = false;
        this.showProgressInSizeFormat = false;
        this.inputMatchParent = false;
        this.showKeyboard = false;
        this.titleRightIconId = 0;
        this.disableAnimation = false;
        this.context = context;
        int color = context.getColor(R.color.md_material_blue_600);
        Integer m7844 = d43.m4567(context).m7844(null);
        if (m7844 != null) {
            m8594 = m7844.intValue();
        } else {
            int m85942 = qk0.m8594(context, R.attr.colorAccent, color);
            this.widgetColor = m85942;
            m8594 = qk0.m8594(context, android.R.attr.colorAccent, m85942);
        }
        this.widgetColor = m8594;
        Integer m7879 = d43.m4567(context).m7879(null);
        if (m7879 != null) {
            this.itemColor = m7879.intValue();
            this.titleColor = m7879.intValue();
            this.contentColor = m7879.intValue();
            this.itemColorSet = true;
            this.titleColorSet = true;
            this.contentColorSet = true;
        }
        Integer m7862 = d43.m4567(context).m7862(null);
        if (m7862 != null) {
            this.dividerColor = m7862.intValue();
            this.dividerColorSet = true;
        }
        ox0 m4567 = d43.m4567(context);
        Integer m7864 = m4567.m7864(m4567.m7838(null));
        if (m7864 != null) {
            this.backgroundColor = m7864.intValue();
        }
        this.positiveColor = qk0.m8575(context, this.widgetColor);
        this.negativeColor = qk0.m8575(context, this.widgetColor);
        this.neutralColor = qk0.m8575(context, this.widgetColor);
        this.linkColor = qk0.m8575(context, qk0.m8594(context, R.attr.md_link_color, this.widgetColor));
        this.buttonRippleColor = qk0.m8594(context, R.attr.md_btn_ripple_color, qk0.m8594(context, R.attr.colorControlHighlight, qk0.m8594(context, android.R.attr.colorControlHighlight, 0)));
        this.progressPercentFormat = NumberFormat.getPercentInstance();
        this.progressNumberFormat = "%1d/%2d";
        int m85943 = qk0.m8594(context, android.R.attr.textColorPrimary, 0);
        ComponentCallbacks2 m4457 = d43.m4457(getContext());
        this.theme = m4457 instanceof o01 ? ((o01) m4457).isDarkTheme() : d43.m4712(m85943, false) ^ true ? nm2.f10308 : nm2Var;
        if (fc2.m5348(false) != null) {
            fc2.m5348(true).getClass();
            this.titleGravity = hs0Var;
            this.contentGravity = hs0Var;
            this.btnStackedGravity = hs0Var2;
            this.itemsGravity = hs0Var;
            this.buttonsGravity = hs0Var;
        }
        this.titleGravity = qk0.m8593(context, R.attr.md_title_gravity, this.titleGravity);
        this.contentGravity = qk0.m8593(context, R.attr.md_content_gravity, this.contentGravity);
        this.btnStackedGravity = qk0.m8593(context, R.attr.md_btnstacked_gravity, this.btnStackedGravity);
        this.itemsGravity = qk0.m8593(context, R.attr.md_items_gravity, this.itemsGravity);
        this.buttonsGravity = qk0.m8593(context, R.attr.md_buttons_gravity, this.buttonsGravity);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.md_medium_font, typedValue, true);
        String str = (String) typedValue.string;
        TypedValue typedValue2 = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.md_regular_font, typedValue2, true);
        typeface(str, (String) typedValue2.string);
        if (this.mediumFont == null) {
            try {
                this.mediumFont = Typeface.create("sans-serif-medium", 0);
            } catch (Exception unused) {
            }
        }
        if (this.regularFont == null) {
            try {
                this.regularFont = Typeface.create("sans-serif", 0);
            } catch (Exception unused2) {
            }
        }
    }

    public ei1 adapter(ListAdapter listAdapter, ii1 ii1Var) {
        if (this.customView != null) {
            jk.m6318("You cannot set adapter() when you're using a custom view.");
            return null;
        }
        this.adapter = listAdapter;
        this.listCallbackCustom = ii1Var;
        return this;
    }

    public ei1 alwaysCallInputCallback() {
        this.alwaysCallInputCallback = true;
        return this;
    }

    public ei1 alwaysCallMultiChoiceCallback() {
        this.alwaysCallMultiChoiceCallback = true;
        return this;
    }

    public ei1 alwaysCallSingleChoiceCallback() {
        this.alwaysCallSingleChoiceCallback = true;
        return this;
    }

    public ei1 autoDismiss(boolean z) {
        this.autoDismiss = z;
        return this;
    }

    public ei1 backgroundColor(int i2) {
        this.backgroundColor = i2;
        return this;
    }

    public ei1 backgroundColorAttr(int i2) {
        return backgroundColor(qk0.m8594(this.context, i2, 0));
    }

    public ei1 backgroundColorRes(int i2) {
        return backgroundColor(this.context.getColor(i2));
    }

    public ei1 btnSelector(int i2) {
        this.btnSelectorPositive = i2;
        this.btnSelectorNeutral = i2;
        this.btnSelectorNegative = i2;
        return this;
    }

    public ei1 btnSelector(int i2, m30 m30Var) {
        int ordinal = m30Var.ordinal();
        if (ordinal == 1) {
            this.btnSelectorNeutral = i2;
        } else if (ordinal != 2) {
            this.btnSelectorPositive = i2;
        } else {
            this.btnSelectorNegative = i2;
        }
        return this;
    }

    public ei1 btnSelectorStacked(int i2) {
        this.btnSelectorStacked = i2;
        return this;
    }

    public ei1 btnStackedGravity(hs0 hs0Var) {
        this.btnStackedGravity = hs0Var;
        return this;
    }

    public mi1 build() {
        if (!TextUtils.isEmpty(this.title) && this.titleRightIconId == 0 && this.titleRightIconClickListener == null && !this.indeterminateProgress) {
            Context context = this.context;
            if (d43.m4567(context).f11291 && d43.m4283(context)) {
                this.titleRightIconId = this.theme == nm2.f10308 ? R.drawable.ic_1dm_plus_dark : R.drawable.ic_1dm_plus_light;
                this.titleRightIconClickListener = new bi1(this, 0);
            }
        }
        return new mi1(this);
    }

    public ei1 buttonRippleColor(int i2) {
        this.buttonRippleColor = i2;
        return this;
    }

    public ei1 buttonRippleColorAttr(int i2) {
        return buttonRippleColor(qk0.m8594(this.context, i2, 0));
    }

    public ei1 buttonRippleColorRes(int i2) {
        return buttonRippleColor(this.context.getColor(i2));
    }

    public ei1 buttonsGravity(hs0 hs0Var) {
        this.buttonsGravity = hs0Var;
        return this;
    }

    public ei1 callback(fi1 fi1Var) {
        this.callback = fi1Var;
        return this;
    }

    public ei1 cancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.cancelListener = onCancelListener;
        return this;
    }

    public ei1 cancelable(boolean z) {
        this.cancelable = z;
        this.canceledOnTouchOutside = z;
        return this;
    }

    public ei1 canceledOnTouchOutside(boolean z) {
        this.canceledOnTouchOutside = z;
        return this;
    }

    public ei1 content(int i2) {
        content(this.context.getText(i2));
        return this;
    }

    public ei1 content(int i2, Object... objArr) {
        content(this.context.getString(i2, objArr));
        return this;
    }

    public ei1 content(CharSequence charSequence) {
        if (this.customView == null) {
            this.content = charSequence;
            return this;
        }
        jk.m6318("You cannot set content() when you're using a custom view.");
        return null;
    }

    public ei1 content(CharSequence charSequence, boolean z) {
        if (z) {
            return this;
        }
        if (this.customView == null) {
            this.content = charSequence;
            return this;
        }
        jk.m6318("You cannot set content() when you're using a custom view.");
        return null;
    }

    public ei1 contentColor(int i2) {
        this.contentColor = i2;
        this.contentColorSet = true;
        return this;
    }

    public ei1 contentColorAttr(int i2) {
        contentColor(qk0.m8594(this.context, i2, 0));
        return this;
    }

    public ei1 contentColorRes(int i2) {
        contentColor(this.context.getColor(i2));
        return this;
    }

    public ei1 contentGravity(hs0 hs0Var) {
        this.contentGravity = hs0Var;
        return this;
    }

    public ei1 contentLineSpacing(float f) {
        this.contentLineSpacingMultiplier = f;
        return this;
    }

    public ei1 customView(int i2, boolean z) {
        return customView(LayoutInflater.from(this.context).inflate(i2, (ViewGroup) null), z);
    }

    public ei1 customView(View view, boolean z) {
        String str;
        if (this.content != null) {
            str = "You cannot use customView() when you have content set.";
        } else if (this.items != null) {
            str = "You cannot use customView() when you have items set.";
        } else if (this.inputCallback != null) {
            str = "You cannot use customView() with an input dialog";
        } else {
            if (this.progress <= -2 && !this.indeterminateProgress) {
                if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) view.getParent()).removeView(view);
                }
                this.customView = view;
                this.wrapCustomViewInScroll = z;
                return this;
            }
            str = "You cannot use customView() with a progress dialog";
        }
        jk.m6318(str);
        return null;
    }

    public ei1 disableAnimation(boolean z) {
        this.disableAnimation = z;
        return this;
    }

    public ei1 dismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.dismissListener = onDismissListener;
        return this;
    }

    public ei1 dividerColor(int i2) {
        this.dividerColor = i2;
        this.dividerColorSet = true;
        return this;
    }

    public ei1 dividerColorAttr(int i2) {
        return dividerColor(qk0.m8594(this.context, i2, 0));
    }

    public ei1 dividerColorRes(int i2) {
        return dividerColor(this.context.getColor(i2));
    }

    public ei1 forceStacking(boolean z) {
        this.forceStacking = z;
        return this;
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getItemColor() {
        return this.itemColor;
    }

    public final Typeface getRegularFont() {
        return this.regularFont;
    }

    public ei1 icon(Drawable drawable) {
        this.icon = drawable;
        return this;
    }

    public ei1 iconAttr(int i2) {
        this.icon = qk0.m8595(this.context, i2);
        return this;
    }

    public ei1 iconRes(int i2) {
        Resources resources = this.context.getResources();
        WeakHashMap weakHashMap = t52.f13826;
        this.icon = resources.getDrawable(i2, null);
        return this;
    }

    public ei1 input(int i2, int i3, hi1 hi1Var) {
        return input(i2, i3, true, hi1Var);
    }

    public ei1 input(int i2, int i3, boolean z, hi1 hi1Var) {
        return input(i2 == 0 ? null : this.context.getText(i2), i3 != 0 ? this.context.getText(i3) : null, z, hi1Var);
    }

    public ei1 input(CharSequence charSequence, CharSequence charSequence2, hi1 hi1Var) {
        return input(charSequence, charSequence2, true, hi1Var);
    }

    public ei1 input(CharSequence charSequence, CharSequence charSequence2, boolean z, hi1 hi1Var) {
        if (this.customView != null) {
            jk.m6318("You cannot set content() when you're using a custom view.");
            return null;
        }
        this.inputCallback = hi1Var;
        this.inputHint = charSequence;
        this.inputPrefill = charSequence2;
        this.inputAllowEmpty = z;
        return this;
    }

    public ei1 inputMatchParent(boolean z) {
        this.inputMatchParent = z;
        return this;
    }

    public ei1 inputMaxLength(int i2) {
        return inputRange(0, i2, 0);
    }

    public ei1 inputMaxLength(int i2, int i3) {
        return inputRange(0, i2, i3);
    }

    public ei1 inputMaxLengthRes(int i2, int i3) {
        return inputRangeRes(0, i2, i3);
    }

    public ei1 inputRange(int i2, int i3) {
        return inputRange(i2, i3, 0);
    }

    public ei1 inputRange(int i2, int i3, int i4) {
        if (i2 < 0) {
            jk.m6316("Min length for input dialogs cannot be less than 0.");
            return null;
        }
        this.inputMinLength = i2;
        this.inputMaxLength = i3;
        if (i4 == 0) {
            this.inputRangeErrorColor = this.context.getColor(R.color.md_edittext_error);
            return this;
        }
        this.inputRangeErrorColor = i4;
        return this;
    }

    public ei1 inputRangeRes(int i2, int i3, int i4) {
        return inputRange(i2, i3, this.context.getColor(i4));
    }

    public ei1 inputType(int i2) {
        this.inputType = i2;
        return this;
    }

    public ei1 itemColor(int i2) {
        return itemsColor(i2);
    }

    public ei1 itemColorAttr(int i2) {
        return itemsColorAttr(i2);
    }

    public ei1 itemColorRes(int i2) {
        return itemsColorRes(i2);
    }

    public ei1 itemLineCount(int i2) {
        this.itemLineCount = i2;
        return this;
    }

    public ei1 itemObjects(List<? extends gi1> list) {
        if (list.size() > 0) {
            CharSequence[] charSequenceArr = new CharSequence[list.size()];
            Iterator<? extends gi1> it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                charSequenceArr[i2] = it.next().getText(getContext());
                i2++;
            }
            items(charSequenceArr);
        }
        return this;
    }

    public ei1 items(int i2) {
        items(this.context.getResources().getTextArray(i2));
        return this;
    }

    public ei1 items(Collection collection) {
        if (collection.size() > 0) {
            String[] strArr = new String[collection.size()];
            Iterator it = collection.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                strArr[i2] = it.next().toString();
                i2++;
            }
            items(strArr);
        }
        return this;
    }

    public ei1 items(boolean z, int i2) {
        items(z, this.context.getResources().getTextArray(i2));
        return this;
    }

    public ei1 items(boolean z, CharSequence... charSequenceArr) {
        if (this.customView != null) {
            jk.m6318("You cannot set items() when you're using a custom view.");
            return null;
        }
        this.items = charSequenceArr;
        this.disableChoices = z;
        return this;
    }

    public ei1 items(CharSequence... charSequenceArr) {
        if (this.customView == null) {
            this.items = charSequenceArr;
            return this;
        }
        jk.m6318("You cannot set items() when you're using a custom view.");
        return null;
    }

    public ei1 itemsCallback(ii1 ii1Var) {
        this.listCallback = ii1Var;
        this.listCallbackSingleChoice = null;
        this.listCallbackMultiChoice = null;
        return this;
    }

    public ei1 itemsCallbackMultiChoice(Integer[] numArr, ji1 ji1Var) {
        this.selectedIndices = numArr;
        this.listCallback = null;
        this.listCallbackSingleChoice = null;
        this.listCallbackMultiChoice = ji1Var;
        return this;
    }

    public ei1 itemsCallbackSingleChoice(int i2, ki1 ki1Var) {
        this.selectedIndex = i2;
        this.listCallback = null;
        this.listCallbackSingleChoice = ki1Var;
        this.listCallbackMultiChoice = null;
        return this;
    }

    public ei1 itemsColor(int i2) {
        this.itemColor = i2;
        this.itemColorSet = true;
        return this;
    }

    public ei1 itemsColorAttr(int i2) {
        return itemsColor(qk0.m8594(this.context, i2, 0));
    }

    public ei1 itemsColorRes(int i2) {
        return itemsColor(this.context.getColor(i2));
    }

    public ei1 itemsGravity(hs0 hs0Var) {
        this.itemsGravity = hs0Var;
        return this;
    }

    public ei1 itemsIds(int i2) {
        return itemsIds(this.context.getResources().getIntArray(i2));
    }

    public ei1 itemsIds(int[] iArr) {
        this.itemIds = iArr;
        return this;
    }

    public ei1 keyListener(DialogInterface.OnKeyListener onKeyListener) {
        this.keyListener = onKeyListener;
        return this;
    }

    public ei1 limitIconToDefaultSize() {
        this.limitIconToDefaultSize = true;
        return this;
    }

    public ei1 lineCount(int i2) {
        this.lineCount = i2;
        return this;
    }

    public ei1 linkColor(int i2) {
        return linkColor(qk0.m8575(this.context, i2));
    }

    public ei1 linkColor(ColorStateList colorStateList) {
        this.linkColor = colorStateList;
        return this;
    }

    public ei1 linkColorAttr(int i2) {
        return linkColor(qk0.m8598(this.context, i2, null));
    }

    public ei1 linkColorRes(int i2) {
        return linkColor(qk0.m8574(this.context, i2));
    }

    public ei1 listDividerColor(int i2) {
        this.listDividerColor = i2;
        return this;
    }

    public ei1 listSelector(int i2) {
        this.listSelector = i2;
        return this;
    }

    public ei1 maxIconSize(int i2) {
        this.maxIconSize = i2;
        return this;
    }

    public ei1 maxIconSizeRes(int i2) {
        return maxIconSize((int) this.context.getResources().getDimension(i2));
    }

    public ei1 maxLineCount(int i2) {
        this.maxLineCount = i2;
        return this;
    }

    public ei1 negativeColor(int i2) {
        return negativeColor(qk0.m8575(this.context, i2));
    }

    public ei1 negativeColor(ColorStateList colorStateList) {
        this.negativeColor = colorStateList;
        this.negativeColorSet = true;
        return this;
    }

    public ei1 negativeColorAttr(int i2) {
        return negativeColor(qk0.m8598(this.context, i2, null));
    }

    public ei1 negativeColorRes(int i2) {
        return negativeColor(qk0.m8574(this.context, i2));
    }

    public ei1 negativeText(int i2) {
        return i2 != 0 ? negativeText(this.context.getText(i2)) : this;
    }

    public ei1 negativeText(CharSequence charSequence) {
        this.negativeText = charSequence;
        return this;
    }

    public ei1 negativeText(CharSequence charSequence, boolean z) {
        if (!z) {
            this.negativeText = charSequence;
        }
        return this;
    }

    public ei1 neutralColor(int i2) {
        return neutralColor(qk0.m8575(this.context, i2));
    }

    public ei1 neutralColor(ColorStateList colorStateList) {
        this.neutralColor = colorStateList;
        this.neutralColorSet = true;
        return this;
    }

    public ei1 neutralColorAttr(int i2) {
        return neutralColor(qk0.m8598(this.context, i2, null));
    }

    public ei1 neutralColorRes(int i2) {
        return neutralColor(qk0.m8574(this.context, i2));
    }

    public ei1 neutralText(int i2) {
        return i2 != 0 ? neutralText(this.context.getText(i2)) : this;
    }

    public ei1 neutralText(CharSequence charSequence) {
        this.neutralText = charSequence;
        return this;
    }

    public ei1 neutralText(CharSequence charSequence, boolean z) {
        if (!z) {
            this.neutralText = charSequence;
        }
        return this;
    }

    public ei1 onAny(li1 li1Var) {
        this.onAnyCallback = li1Var;
        return this;
    }

    public ei1 onNegative(li1 li1Var) {
        this.onNegativeCallback = li1Var;
        return this;
    }

    public ei1 onNeutral(li1 li1Var) {
        this.onNeutralCallback = li1Var;
        return this;
    }

    public ei1 onPositive(li1 li1Var) {
        this.onPositiveCallback = li1Var;
        return this;
    }

    public ei1 positiveColor(int i2) {
        return positiveColor(qk0.m8575(this.context, i2));
    }

    public ei1 positiveColor(ColorStateList colorStateList) {
        this.positiveColor = colorStateList;
        this.positiveColorSet = true;
        return this;
    }

    public ei1 positiveColorAttr(int i2) {
        return positiveColor(qk0.m8598(this.context, i2, null));
    }

    public ei1 positiveColorRes(int i2) {
        return positiveColor(qk0.m8574(this.context, i2));
    }

    public ei1 positiveText(int i2) {
        if (i2 != 0) {
            positiveText(this.context.getText(i2));
        }
        return this;
    }

    public ei1 positiveText(CharSequence charSequence) {
        this.positiveText = charSequence;
        return this;
    }

    public ei1 progress(boolean z, int i2) {
        if (this.customView != null) {
            jk.m6318("You cannot set progress() when you're using a custom view.");
            return null;
        }
        if (z) {
            this.indeterminateProgress = true;
            this.progress = -2;
            return this;
        }
        this.indeterminateProgress = false;
        this.progress = -1;
        this.progressMax = i2;
        return this;
    }

    public ei1 progress(boolean z, int i2, boolean z2) {
        this.showMinMax = z2;
        return progress(z, i2);
    }

    public ei1 progressIndeterminateStyle(boolean z) {
        this.indeterminateIsHorizontalProgress = z;
        return this;
    }

    public ei1 progressNumberFormat(String str) {
        this.progressNumberFormat = str;
        return this;
    }

    public ei1 progressPercentFormat(NumberFormat numberFormat) {
        this.progressPercentFormat = numberFormat;
        return this;
    }

    public ei1 setBackPressedListener(ci1 ci1Var) {
        this.backPressedListener = ci1Var;
        return this;
    }

    public mi1 show() {
        mi1 build = build();
        build.show();
        return build;
    }

    public ei1 showKeyboard(boolean z) {
        this.showKeyboard = z;
        return this;
    }

    public ei1 showListener(DialogInterface.OnShowListener onShowListener) {
        this.showListener = onShowListener;
        return this;
    }

    public ei1 showProgressInSizeFormat(boolean z) {
        this.showProgressInSizeFormat = z;
        return this;
    }

    public ei1 theme(nm2 nm2Var) {
        this.theme = nm2Var;
        return this;
    }

    public ei1 title(int i2) {
        title(this.context.getText(i2));
        return this;
    }

    public ei1 title(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() >= 512) {
            charSequence = charSequence.subSequence(0, 512);
        }
        this.title = charSequence;
        return this;
    }

    public ei1 titleColor(int i2) {
        this.titleColor = i2;
        this.titleColorSet = true;
        return this;
    }

    public ei1 titleColorAttr(int i2) {
        return titleColor(qk0.m8594(this.context, i2, 0));
    }

    public ei1 titleColorRes(int i2) {
        return titleColor(this.context.getColor(i2));
    }

    public ei1 titleGravity(hs0 hs0Var) {
        this.titleGravity = hs0Var;
        return this;
    }

    public ei1 titleMaxLineCount(int i2) {
        this.titleMaxLineCount = i2;
        return this;
    }

    public ei1 titleRightIcon(int i2, di1 di1Var) {
        return titleRightIcon(i2, di1Var, false);
    }

    public ei1 titleRightIcon(int i2, di1 di1Var, boolean z) {
        if (!z) {
            this.titleRightIconId = i2;
            this.titleRightIconClickListener = di1Var;
        }
        return this;
    }

    public ei1 typeface(Typeface typeface, Typeface typeface2) {
        this.mediumFont = typeface;
        this.regularFont = typeface2;
        return this;
    }

    public ei1 typeface(String str, String str2) {
        String concat;
        if (str != null) {
            Typeface m5958 = hw2.m5958(this.context, str);
            this.mediumFont = m5958;
            if (m5958 == null) {
                concat = "No font asset found for ".concat(str);
                jk.m6316(concat);
                return null;
            }
        }
        if (str2 == null) {
            return this;
        }
        Typeface m59582 = hw2.m5958(this.context, str2);
        this.regularFont = m59582;
        if (m59582 != null) {
            return this;
        }
        concat = "No font asset found for ".concat(str2);
        jk.m6316(concat);
        return null;
    }

    public ei1 widgetColor(int i2) {
        this.widgetColor = i2;
        this.widgetColorSet = true;
        return this;
    }

    public ei1 widgetColorAttr(int i2) {
        return widgetColorRes(qk0.m8594(this.context, i2, 0));
    }

    public ei1 widgetColorRes(int i2) {
        return widgetColor(this.context.getColor(i2));
    }
}
