package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.widget.PopupMenu;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonGroup;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearance;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.StateListCornerSize;
import com.google.android.material.shape.StateListShapeAppearanceModel;
import com.google.android.material.shape.StateListSizeChange;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import i.jk;
import i.n2;
import i.uh1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MaterialButtonGroup extends LinearLayout {
    private static final String LOG_TAG = "MButtonGroup";
    public static final int OVERFLOW_MODE_MENU = 1;
    public static final int OVERFLOW_MODE_NONE = 0;
    public static final int OVERFLOW_MODE_WRAP = 2;
    private boolean buttonOverflowInitialized;
    private StateListSizeChange buttonSizeChange;
    private final Map<Button, MenuItem> buttonToMenuItemMapping;
    private Integer[] childOrder;
    private final Comparator<MaterialButton> childOrderComparator;
    private boolean childShapesDirty;
    private StateListShapeAppearanceModel groupStateListShapeAppearance;
    StateListCornerSize innerCornerSize;
    private final List<ShapeAppearance> originalChildShapeAppearanceModels;
    private MaterialButton overflowButton;
    private final List<Button> overflowButtonsList;
    private final int overflowMenuItemIconPadding;
    private int overflowMode;
    private PopupMenu popupMenu;
    private final Map<Integer, Button> popupMenuItemToButtonMapping;
    private final PressedStateTracker pressedStateTracker;
    private final List<Integer> rowButtonFirstIndices;
    private int spacing;
    private final List<Button> tempOverflowButtonsList;
    private static final int DEF_STYLE_RES = R.style.Widget_Material3_MaterialButtonGroup;
    public static final Object OVERFLOW_BUTTON_TAG = new Object();

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class LayoutParams extends LinearLayout.LayoutParams {
        public Drawable overflowIcon;
        public CharSequence overflowText;

        public LayoutParams(int i2, int i3) {
            super(i2, i3);
            this.overflowIcon = null;
            this.overflowText = null;
        }

        public LayoutParams(int i2, int i3, float f) {
            super(i2, i3, f);
            this.overflowIcon = null;
            this.overflowText = null;
        }

        public LayoutParams(int i2, int i3, float f, Drawable drawable, CharSequence charSequence) {
            super(i2, i3, f);
            this.overflowIcon = drawable;
            this.overflowText = charSequence;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.overflowIcon = null;
            this.overflowText = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MaterialButtonGroup_Layout);
            this.overflowIcon = obtainStyledAttributes.getDrawable(R.styleable.MaterialButtonGroup_Layout_layout_overflowIcon);
            this.overflowText = obtainStyledAttributes.getText(R.styleable.MaterialButtonGroup_Layout_layout_overflowText);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.overflowIcon = null;
            this.overflowText = null;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.overflowIcon = null;
            this.overflowText = null;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.overflowIcon = null;
            this.overflowText = null;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((LinearLayout.LayoutParams) layoutParams);
            this.overflowIcon = null;
            this.overflowText = null;
            this.overflowText = layoutParams.overflowText;
            this.overflowIcon = layoutParams.overflowIcon;
        }
    }

    /* compiled from: RBMods */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface OverflowMode {
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class OverflowUtils {
        private OverflowUtils() {
        }

        public static CharSequence getMenuItemText(View view, CharSequence charSequence) {
            if (!TextUtils.isEmpty(charSequence)) {
                return charSequence;
            }
            if (view instanceof MaterialButton) {
                MaterialButton materialButton = (MaterialButton) view;
                if (!TextUtils.isEmpty(materialButton.getText())) {
                    return materialButton.getText();
                }
            }
            return view.getContentDescription();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public class PressedStateTracker implements MaterialButton.OnPressedChangeListener {
        private PressedStateTracker() {
        }

        public /* synthetic */ PressedStateTracker(MaterialButtonGroup materialButtonGroup, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.android.material.button.MaterialButton.OnPressedChangeListener
        public void onPressedChanged(MaterialButton materialButton, boolean z) {
            MaterialButtonGroup.this.invalidate();
        }
    }

    public MaterialButtonGroup(Context context) {
        this(context, null);
    }

    public MaterialButtonGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonGroupStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialButtonGroup(Context context, AttributeSet attributeSet, int i2) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i2, r4), attributeSet, i2);
        int i3 = DEF_STYLE_RES;
        this.overflowMode = 0;
        this.originalChildShapeAppearanceModels = new ArrayList();
        this.pressedStateTracker = new PressedStateTracker();
        this.childOrderComparator = new uh1(this, 0);
        this.childShapesDirty = true;
        this.popupMenuItemToButtonMapping = new HashMap();
        this.buttonToMenuItemMapping = new HashMap();
        this.tempOverflowButtonsList = new ArrayList();
        this.overflowButtonsList = new ArrayList();
        this.rowButtonFirstIndices = new ArrayList();
        Context context2 = getContext();
        TypedArray obtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R.styleable.MaterialButtonGroup, i2, i3, new int[0]);
        int i4 = R.styleable.MaterialButtonGroup_buttonSizeChange;
        if (obtainStyledAttributes.hasValue(i4)) {
            this.buttonSizeChange = StateListSizeChange.create(context2, obtainStyledAttributes, i4);
        }
        int i5 = R.styleable.MaterialButtonGroup_shapeAppearance;
        if (obtainStyledAttributes.hasValue(i5)) {
            StateListShapeAppearanceModel create = StateListShapeAppearanceModel.create(context2, obtainStyledAttributes, i5);
            this.groupStateListShapeAppearance = create;
            if (create == null) {
                this.groupStateListShapeAppearance = new StateListShapeAppearanceModel.Builder(ShapeAppearanceModel.builder(context2, obtainStyledAttributes.getResourceId(i5, 0), obtainStyledAttributes.getResourceId(R.styleable.MaterialButtonGroup_shapeAppearanceOverlay, 0)).build()).build();
            }
        }
        int i6 = R.styleable.MaterialButtonGroup_innerCornerSize;
        if (obtainStyledAttributes.hasValue(i6)) {
            this.innerCornerSize = StateListCornerSize.create(context2, obtainStyledAttributes, i6, new AbsoluteCornerSize(0.0f));
        }
        this.spacing = obtainStyledAttributes.getDimensionPixelSize(R.styleable.MaterialButtonGroup_android_spacing, 0);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(obtainStyledAttributes.getBoolean(R.styleable.MaterialButtonGroup_android_enabled, true));
        setOverflowMode(obtainStyledAttributes.getInt(R.styleable.MaterialButtonGroup_overflowMode, 0));
        this.overflowMenuItemIconPadding = getResources().getDimensionPixelOffset(R.dimen.m3_btn_group_overflow_item_icon_horizontal_padding);
        if (isOverflowMenuSupported()) {
            initializeButtonOverflow(context2, obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
    }

    private MenuItem addMenuItemForButton(Menu menu, final Button button) {
        if (!(button.getLayoutParams() instanceof LayoutParams)) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) button.getLayoutParams();
        CharSequence menuItemText = OverflowUtils.getMenuItemText(button, layoutParams.overflowText);
        Drawable drawable = layoutParams.overflowIcon;
        MenuItem add = menu.add(menuItemText);
        if (drawable != null) {
            int i2 = this.overflowMenuItemIconPadding;
            add.setIcon(new InsetDrawable(drawable, i2, 0, i2, 0));
        }
        add.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: i.vh1
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                boolean lambda$addMenuItemForButton$2;
                lambda$addMenuItemForButton$2 = MaterialButtonGroup.lambda$addMenuItemForButton$2(button, menuItem);
                return lambda$addMenuItemForButton$2;
            }
        });
        return add;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void adjustChildMarginsAndUpdateLayout() {
        int i2;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex != -1) {
            for (int i3 = firstVisibleChildIndex + 1; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                View childAt2 = getChildAt(i3 - 1);
                if ((childAt instanceof MaterialButton) && (childAt2 instanceof MaterialButton)) {
                    MaterialButton materialButton = (MaterialButton) childAt;
                    MaterialButton materialButton2 = (MaterialButton) childAt2;
                    if (this.spacing <= 0) {
                        i2 = Math.min(materialButton.getStrokeWidth(), materialButton2.getStrokeWidth());
                        materialButton.setShouldDrawSurfaceColorStroke(true);
                        materialButton2.setShouldDrawSurfaceColorStroke(true);
                        LinearLayout.LayoutParams buildLayoutParams = buildLayoutParams(childAt);
                        if (getOrientation() != 0) {
                            buildLayoutParams.setMarginEnd(0);
                            buildLayoutParams.setMarginStart(this.spacing - i2);
                            buildLayoutParams.topMargin = 0;
                        } else {
                            buildLayoutParams.bottomMargin = 0;
                            buildLayoutParams.topMargin = this.spacing - i2;
                            buildLayoutParams.setMarginStart(0);
                        }
                        childAt.setLayoutParams(buildLayoutParams);
                    } else {
                        materialButton.setShouldDrawSurfaceColorStroke(false);
                        materialButton2.setShouldDrawSurfaceColorStroke(false);
                    }
                }
                i2 = 0;
                LinearLayout.LayoutParams buildLayoutParams2 = buildLayoutParams(childAt);
                if (getOrientation() != 0) {
                }
                childAt.setLayoutParams(buildLayoutParams2);
            }
            resetChildMargins(firstVisibleChildIndex);
        }
    }

    private void adjustChildSizeChange() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        if (firstVisibleChildIndex == -1 || this.buttonSizeChange == null) {
            return;
        }
        if (this.overflowMode != 2) {
            adjustChildSizeChangeInRange(firstVisibleChildIndex, lastVisibleChildIndex);
            return;
        }
        int i2 = 0;
        while (i2 < this.rowButtonFirstIndices.size()) {
            adjustChildSizeChangeInRange(this.rowButtonFirstIndices.get(i2).intValue(), (i2 == this.rowButtonFirstIndices.size() + (-1) ? getChildCount() : this.rowButtonFirstIndices.get(i2 + 1).intValue()) - 1);
            i2++;
        }
    }

    private void adjustChildSizeChangeInRange(int i2, int i3) {
        if (i2 == i3) {
            getChildButton(i2).setWidthChangeDirection(MaterialButton.WidthChangeDirection.NONE);
            return;
        }
        int i4 = Integer.MAX_VALUE;
        int i5 = i2;
        while (i5 <= i3) {
            if (isChildVisible(i5)) {
                getChildButton(i5).setWidthChangeDirection(i5 == i2 ? MaterialButton.WidthChangeDirection.END : i5 == i3 ? MaterialButton.WidthChangeDirection.START : MaterialButton.WidthChangeDirection.BOTH);
                int buttonAllowedWidthIncrease = getButtonAllowedWidthIncrease(i5);
                if (i5 != i2 && i5 != i3) {
                    buttonAllowedWidthIncrease /= 2;
                }
                i4 = Math.min(i4, buttonAllowedWidthIncrease);
            }
            i5++;
        }
        while (i2 <= i3) {
            if (isChildVisible(i2)) {
                MaterialButton childButton = getChildButton(i2);
                childButton.setSizeChange(this.buttonSizeChange);
                childButton.setWidthChangeMax(i4 << 1);
            }
            i2++;
        }
    }

    private int getButtonAllowedWidthIncrease(int i2) {
        if (!isChildVisible(i2) || this.buttonSizeChange == null) {
            return 0;
        }
        int max = Math.max(0, this.buttonSizeChange.getMaxWidthChange(getChildButton(i2).getWidth()));
        MaterialButton prevVisibleChildButton = getPrevVisibleChildButton(i2, true);
        int allowedWidthDecrease = prevVisibleChildButton == null ? 0 : prevVisibleChildButton.getAllowedWidthDecrease();
        MaterialButton nextVisibleChildButton = getNextVisibleChildButton(i2, true);
        return Math.min(max, allowedWidthDecrease + (nextVisibleChildButton != null ? nextVisibleChildButton.getAllowedWidthDecrease() : 0));
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (isChildVisible(i2)) {
                return i2;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (isChildVisible(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private MaterialButton getNextVisibleChildButton(int i2) {
        return getNextVisibleChildButton(i2, false);
    }

    private MaterialButton getNextVisibleChildButton(int i2, boolean z) {
        int childCount = getChildCount();
        int i3 = i2 + 1;
        while (true) {
            if (i3 >= childCount) {
                i3 = -1;
                break;
            }
            if (isChildVisible(i3)) {
                break;
            }
            i3++;
        }
        if (z && !this.rowButtonFirstIndices.isEmpty()) {
            int i4 = 0;
            while (i4 < this.rowButtonFirstIndices.size()) {
                int intValue = this.rowButtonFirstIndices.get(i4).intValue();
                int intValue2 = i4 == this.rowButtonFirstIndices.size() + (-1) ? childCount - 1 : this.rowButtonFirstIndices.get(i4 + 1).intValue() - 1;
                if (i2 >= intValue && i2 <= intValue2 && (i3 < intValue || i3 > intValue2)) {
                    return null;
                }
                i4++;
            }
        }
        if (i3 != -1) {
            return getChildButton(i3);
        }
        return null;
    }

    private StateListShapeAppearanceModel.Builder getOriginalStateListShapeBuilder(boolean z, boolean z2, int i2) {
        Object obj = this.groupStateListShapeAppearance;
        if (obj == null || (!z && !z2)) {
            obj = (ShapeAppearance) this.originalChildShapeAppearanceModels.get(i2);
        }
        return !(obj instanceof StateListShapeAppearanceModel) ? new StateListShapeAppearanceModel.Builder((ShapeAppearanceModel) this.originalChildShapeAppearanceModels.get(i2)) : ((StateListShapeAppearanceModel) obj).toBuilder();
    }

    private MaterialButton getPrevVisibleChildButton(int i2) {
        return getPrevVisibleChildButton(i2, false);
    }

    private MaterialButton getPrevVisibleChildButton(int i2, boolean z) {
        int childCount = getChildCount();
        int i3 = i2 - 1;
        while (true) {
            if (i3 < 0) {
                i3 = -1;
                break;
            }
            if (isChildVisible(i3)) {
                break;
            }
            i3--;
        }
        if (z && !this.rowButtonFirstIndices.isEmpty()) {
            int i4 = 0;
            while (i4 < this.rowButtonFirstIndices.size()) {
                int intValue = this.rowButtonFirstIndices.get(i4).intValue();
                int intValue2 = i4 == this.rowButtonFirstIndices.size() + (-1) ? childCount : this.rowButtonFirstIndices.get(i4 + 1).intValue();
                if (i2 >= intValue && i2 < intValue2 && (i3 < intValue || i3 >= intValue2)) {
                    return null;
                }
                i4++;
            }
        }
        if (i3 != -1) {
            return getChildButton(i3);
        }
        return null;
    }

    private boolean isChildVisible(int i2) {
        return getChildAt(i2).getVisibility() != 8;
    }

    public static /* synthetic */ boolean lambda$addMenuItemForButton$2(Button button, MenuItem menuItem) {
        button.performClick();
        return true;
    }

    public /* synthetic */ void lambda$initializeButtonOverflow$1(View view) {
        updateOverflowMenuItemsState();
        this.popupMenu.show();
    }

    public /* synthetic */ int lambda$new$0(MaterialButton materialButton, MaterialButton materialButton2) {
        int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
        if (compareTo != 0) {
            return compareTo;
        }
        int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
        return compareTo2 == 0 ? Integer.compare(indexOfChild(materialButton), indexOfChild(materialButton2)) : compareTo2;
    }

    private void maybeUpdateOverflowMenu(int i2, int i3) {
        if (this.buttonOverflowInitialized) {
            if (this.overflowMode != 1) {
                this.overflowButton.setVisibility(8);
                return;
            }
            boolean z = getOrientation() == 0;
            this.tempOverflowButtonsList.clear();
            int size = z ? View.MeasureSpec.getSize(i2) : View.MeasureSpec.getSize(i3);
            int measureAndGetChildButtonSize = measureAndGetChildButtonSize(z, this.overflowButton, i2, i3);
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i4 >= getChildCount() - 1) {
                    this.overflowButton.setVisibility(8);
                    this.tempOverflowButtonsList.clear();
                    break;
                }
                MaterialButton childButton = getChildButton(i4);
                i5 += measureAndGetChildButtonSize(z, childButton, i2, i3);
                if (i5 + measureAndGetChildButtonSize > size) {
                    this.tempOverflowButtonsList.add(childButton);
                }
                if (i5 > size) {
                    for (int i6 = i4 + 1; i6 < getChildCount() - 1; i6++) {
                        this.tempOverflowButtonsList.add(getChildButton(i6));
                    }
                    this.overflowButton.setVisibility(0);
                } else {
                    i4++;
                }
            }
            maybeUpdateOverflowMenuItemsAndChildVisibility();
        }
    }

    private void maybeUpdateOverflowMenuItemsAndChildVisibility() {
        if (this.tempOverflowButtonsList.equals(this.overflowButtonsList)) {
            return;
        }
        for (int i2 = 0; i2 < getChildCount() - 1; i2++) {
            MaterialButton childButton = getChildButton(i2);
            if (this.buttonToMenuItemMapping.containsKey(childButton)) {
                childButton.setVisibility(0);
            }
        }
        this.overflowButtonsList.clear();
        this.overflowButtonsList.addAll(this.tempOverflowButtonsList);
        Menu menu = this.popupMenu.getMenu();
        this.popupMenuItemToButtonMapping.clear();
        this.buttonToMenuItemMapping.clear();
        menu.clear();
        for (Button button : this.overflowButtonsList) {
            MenuItem addMenuItemForButton = addMenuItemForButton(menu, button);
            if (addMenuItemForButton != null) {
                this.popupMenuItemToButtonMapping.put(Integer.valueOf(addMenuItemForButton.getItemId()), button);
                this.buttonToMenuItemMapping.put(button, addMenuItemForButton);
                button.setVisibility(8);
            }
        }
        updateOverflowMenuItemsState();
    }

    private int maybeWrapButtons(int i2, int i3) {
        this.rowButtonFirstIndices.clear();
        int size = View.MeasureSpec.getSize(i2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            if (isChildVisible(i7)) {
                MaterialButton childButton = getChildButton(i7);
                measureChild(childButton, i2, i3);
                int measuredWidth = childButton.getMeasuredWidth();
                int measuredHeight = childButton.getMeasuredHeight();
                if (measuredWidth > 0) {
                    LinearLayout.LayoutParams buildLayoutParams = buildLayoutParams(childButton);
                    if (i4 + measuredWidth + (arrayList.isEmpty() ? 0 : this.spacing) > size || arrayList.isEmpty()) {
                        if (!arrayList.isEmpty()) {
                            arrayList2.add(Integer.valueOf(i4));
                        }
                        i6 += i5 + (this.rowButtonFirstIndices.isEmpty() ? 0 : this.spacing);
                        this.rowButtonFirstIndices.add(Integer.valueOf(i7));
                        buildLayoutParams.setMarginStart(-i4);
                        arrayList.clear();
                        i4 = 0;
                        i5 = 0;
                    }
                    i4 += measuredWidth + (i4 == 0 ? 0 : this.spacing);
                    i5 = Math.max(i5, measuredHeight);
                    arrayList.add(Integer.valueOf(i7));
                    buildLayoutParams.topMargin += i6;
                    childButton.setLayoutParams(buildLayoutParams);
                }
            }
        }
        arrayList2.add(Integer.valueOf(i4));
        int intValue = ((Integer) Collections.max(arrayList2)).intValue();
        int i8 = 0;
        for (int i9 = 0; i9 < this.rowButtonFirstIndices.size(); i9++) {
            int intValue2 = this.rowButtonFirstIndices.get(i9).intValue();
            int intValue3 = ((Integer) arrayList2.get(i9)).intValue();
            MaterialButton childButton2 = getChildButton(intValue2);
            LinearLayout.LayoutParams buildLayoutParams2 = buildLayoutParams(childButton2);
            int i10 = buildLayoutParams2.gravity & 8388615;
            int absoluteGravity = Gravity.getAbsoluteGravity(i10, getLayoutDirection());
            int i11 = intValue - intValue3;
            if (i10 != 8388611) {
                if (absoluteGravity == 1) {
                    i11 /= 2;
                }
                buildLayoutParams2.setMarginStart((buildLayoutParams2.getMarginStart() + i11) - i8);
                childButton2.setLayoutParams(buildLayoutParams2);
                i8 = i11;
            }
        }
        return getPaddingBottom() + getPaddingTop() + i6 + i5;
    }

    private int measureAndGetChildButtonSize(boolean z, Button button, int i2, int i3) {
        int measuredHeight;
        int i4;
        int i5;
        measureChild(button, i2, i3);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        if (z) {
            measuredHeight = button.getMeasuredWidth();
            i4 = layoutParams.leftMargin;
            i5 = layoutParams.rightMargin;
        } else {
            measuredHeight = button.getMeasuredHeight();
            i4 = layoutParams.topMargin;
            i5 = layoutParams.bottomMargin;
        }
        int i6 = i4 + i5;
        if (measuredHeight == 0) {
            measuredHeight = z ? button.getMinimumWidth() : button.getMinimumHeight();
        }
        return measuredHeight + i6;
    }

    private void recoverAllChildrenLayoutParams() {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            getChildButton(i2).recoverOriginalLayoutParams();
        }
    }

    private void resetChildMargins(int i2) {
        if (getChildCount() == 0 || i2 == -1) {
            return;
        }
        LinearLayout.LayoutParams buildLayoutParams = buildLayoutParams(getChildButton(i2));
        if (getOrientation() == 1) {
            buildLayoutParams.topMargin = 0;
            buildLayoutParams.bottomMargin = 0;
        } else {
            buildLayoutParams.setMarginEnd(0);
            buildLayoutParams.setMarginStart(0);
            buildLayoutParams.leftMargin = 0;
            buildLayoutParams.rightMargin = 0;
        }
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
    }

    private void updateChildOrder() {
        TreeMap treeMap = new TreeMap(this.childOrderComparator);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            treeMap.put(getChildButton(i2), Integer.valueOf(i2));
        }
        this.childOrder = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void updateOverflowMenuItemsState() {
        for (Map.Entry<Button, MenuItem> entry : this.buttonToMenuItemMapping.entrySet()) {
            Button key = entry.getKey();
            MenuItem value = entry.getValue();
            if (entry.getKey() instanceof MaterialButton) {
                MaterialButton materialButton = (MaterialButton) key;
                value.setCheckable(materialButton.isCheckable());
                value.setChecked(materialButton.isChecked());
            }
            value.setEnabled(key.isEnabled());
        }
    }

    /* renamed from: ۦۖ۬ */
    public static /* synthetic */ void m2840(MaterialButtonGroup materialButtonGroup, View view) {
        materialButtonGroup.lambda$initializeButtonOverflow$1(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof MaterialButton) {
            recoverAllChildrenLayoutParams();
            this.childShapesDirty = true;
            int indexOfChild = indexOfChild(this.overflowButton);
            if (indexOfChild < 0 || i2 != -1) {
                super.addView(view, i2, layoutParams);
            } else {
                super.addView(view, indexOfChild, layoutParams);
            }
            MaterialButton materialButton = (MaterialButton) view;
            setGeneratedIdIfNeeded(materialButton);
            materialButton.setOnPressedChangeListenerInternal(this.pressedStateTracker);
            this.originalChildShapeAppearanceModels.add(materialButton.getShapeAppearance());
            materialButton.setEnabled(isEnabled());
        }
    }

    public LinearLayout.LayoutParams buildLayoutParams(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LayoutParams(layoutParams.width, layoutParams.height);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        updateChildOrder();
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new LayoutParams((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public StateListSizeChange getButtonSizeChange() {
        return this.buttonSizeChange;
    }

    public MaterialButton getChildButton(int i2) {
        return (MaterialButton) getChildAt(i2);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        Integer[] numArr = this.childOrder;
        return (numArr == null || i3 >= numArr.length) ? i3 : numArr[i3].intValue();
    }

    public ShapeAppearanceModel getChildOriginalShapeAppearanceModel(int i2) {
        return this.originalChildShapeAppearanceModels.get(i2).getDefaultShape();
    }

    public CornerSize getInnerCornerSize() {
        return this.innerCornerSize.getDefaultCornerSize();
    }

    public StateListCornerSize getInnerCornerSizeStateList() {
        return this.innerCornerSize;
    }

    public Drawable getOverflowButtonIcon() {
        return this.overflowButton.getIcon();
    }

    public int getOverflowMode() {
        return this.overflowMode;
    }

    public ShapeAppearanceModel getShapeAppearance() {
        StateListShapeAppearanceModel stateListShapeAppearanceModel = this.groupStateListShapeAppearance;
        if (stateListShapeAppearanceModel == null) {
            return null;
        }
        return stateListShapeAppearanceModel.getDefaultShape(true);
    }

    public int getSpacing() {
        return this.spacing;
    }

    public StateListShapeAppearanceModel getStateListShapeAppearance() {
        return this.groupStateListShapeAppearance;
    }

    public void initializeButtonOverflow(Context context, TypedArray typedArray) {
        Drawable drawable = typedArray.getDrawable(R.styleable.MaterialButtonGroup_overflowButtonIcon);
        MaterialButton materialButton = (MaterialButton) LayoutInflater.from(context).inflate(R.layout.m3_button_group_overflow_button, (ViewGroup) this, false);
        this.overflowButton = materialButton;
        materialButton.setTag(OVERFLOW_BUTTON_TAG);
        setOverflowButtonIcon(drawable);
        if (this.overflowButton.getContentDescription() == null) {
            this.overflowButton.setContentDescription(getResources().getString(R.string.mtrl_button_overflow_icon_content_description));
        }
        this.overflowButton.setVisibility(8);
        PopupMenu popupMenu = new PopupMenu(getContext(), this.overflowButton, 17, 0, MaterialAttributes.resolveOrThrow(this, R.attr.materialButtonGroupPopupMenuStyle));
        this.popupMenu = popupMenu;
        popupMenu.setForceShowIcon(true);
        this.overflowButton.setOnClickListener(new n2(this, 9));
        addView(this.overflowButton);
        this.buttonOverflowInitialized = true;
    }

    public boolean isOverflowMenuSupported() {
        return true;
    }

    public void onButtonWidthChanged(MaterialButton materialButton, int i2) {
        int indexOfChild = indexOfChild(materialButton);
        if (indexOfChild >= 0) {
            MaterialButton prevVisibleChildButton = getPrevVisibleChildButton(indexOfChild, true);
            MaterialButton nextVisibleChildButton = getNextVisibleChildButton(indexOfChild, true);
            if (prevVisibleChildButton == null) {
                if (nextVisibleChildButton == null) {
                    return;
                } else {
                    nextVisibleChildButton.setDisplayedWidthDecrease(i2);
                }
            }
            if (nextVisibleChildButton == null) {
                prevVisibleChildButton.setDisplayedWidthDecrease(i2);
            }
            if (prevVisibleChildButton == null || nextVisibleChildButton == null) {
                return;
            }
            prevVisibleChildButton.setDisplayedWidthDecrease(i2 / 2);
            nextVisibleChildButton.setDisplayedWidthDecrease((i2 + 1) / 2);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            recoverAllChildrenLayoutParams();
            adjustChildSizeChange();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        String str;
        adjustChildMarginsAndUpdateLayout();
        if (this.overflowMode == 2) {
            if (getOrientation() == 1) {
                str = "The wrap overflow mode is not compatible to the vertical orientation.";
            } else if (View.MeasureSpec.getMode(i2) != Integer.MIN_VALUE) {
                i4 = maybeWrapButtons(i2, i3);
            } else {
                str = "The wrap overflow mode is not compatible with wrap_content layout width.";
            }
            jk.m6316(str);
            return;
        }
        i4 = 0;
        maybeUpdateOverflowMenu(i2, i3);
        updateChildShapes();
        super.onMeasure(i2, i3);
        if (this.overflowMode != 2 || i4 == getMeasuredHeight()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), i4);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.originalChildShapeAppearanceModels.remove(indexOfChild);
        }
        this.childShapesDirty = true;
        updateChildShapes();
        recoverAllChildrenLayoutParams();
        adjustChildMarginsAndUpdateLayout();
    }

    public void setButtonSizeChange(StateListSizeChange stateListSizeChange) {
        if (this.buttonSizeChange != stateListSizeChange) {
            this.buttonSizeChange = stateListSizeChange;
            adjustChildSizeChange();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            getChildButton(i2).setEnabled(z);
        }
    }

    public void setInnerCornerSize(CornerSize cornerSize) {
        this.innerCornerSize = StateListCornerSize.create(cornerSize);
        this.childShapesDirty = true;
        updateChildShapes();
        invalidate();
    }

    public void setInnerCornerSizeStateList(StateListCornerSize stateListCornerSize) {
        this.innerCornerSize = stateListCornerSize;
        this.childShapesDirty = true;
        updateChildShapes();
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i2) {
        if (getOrientation() != i2) {
            this.childShapesDirty = true;
        }
        super.setOrientation(i2);
    }

    public void setOverflowButtonIcon(Drawable drawable) {
        this.overflowButton.lambda$setSecondaryIcon$3(drawable);
    }

    public void setOverflowButtonIconResource(int i2) {
        this.overflowButton.setIconResource(i2);
    }

    public void setOverflowMode(int i2) {
        if (this.overflowMode != i2) {
            this.overflowMode = i2;
            requestLayout();
            invalidate();
        }
    }

    public void setShapeAppearance(ShapeAppearanceModel shapeAppearanceModel) {
        this.groupStateListShapeAppearance = new StateListShapeAppearanceModel.Builder(shapeAppearanceModel).build();
        this.childShapesDirty = true;
        updateChildShapes();
        invalidate();
    }

    public void setSpacing(int i2) {
        this.spacing = i2;
        invalidate();
        requestLayout();
    }

    public void setStateListShapeAppearance(StateListShapeAppearanceModel stateListShapeAppearanceModel) {
        this.groupStateListShapeAppearance = stateListShapeAppearanceModel;
        this.childShapesDirty = true;
        updateChildShapes();
        invalidate();
    }

    public void updateChildShapes() {
        int i2;
        if (!(this.innerCornerSize == null && this.groupStateListShapeAppearance == null) && this.childShapesDirty) {
            this.childShapesDirty = false;
            int childCount = getChildCount();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            int lastVisibleChildIndex = getLastVisibleChildIndex();
            int i3 = 0;
            while (i3 < childCount) {
                MaterialButton childButton = getChildButton(i3);
                if (childButton.getVisibility() != 8) {
                    boolean z = i3 == firstVisibleChildIndex;
                    boolean z2 = i3 == lastVisibleChildIndex;
                    StateListShapeAppearanceModel.Builder originalStateListShapeBuilder = getOriginalStateListShapeBuilder(z, z2, i3);
                    boolean z3 = getOrientation() == 0;
                    boolean isLayoutRtl = ViewUtils.isLayoutRtl(this);
                    if (z3) {
                        i2 = z ? 5 : 0;
                        if (z2) {
                            i2 |= 10;
                        }
                        if (isLayoutRtl) {
                            i2 = StateListShapeAppearanceModel.swapCornerPositionRtl(i2);
                        }
                    } else {
                        i2 = z ? 3 : 0;
                        if (z2) {
                            i2 |= 12;
                        }
                    }
                    StateListShapeAppearanceModel build = originalStateListShapeBuilder.setCornerSizeOverride(this.innerCornerSize, ~i2).build();
                    boolean isStateful = build.isStateful();
                    ShapeAppearance shapeAppearance = build;
                    if (!isStateful) {
                        shapeAppearance = build.getDefaultShape(true);
                    }
                    childButton.setShapeAppearance(shapeAppearance);
                }
                i3++;
            }
        }
    }
}
