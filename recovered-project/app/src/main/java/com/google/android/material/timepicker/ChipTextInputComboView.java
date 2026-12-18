package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.R;
import com.google.android.material.chip.Chip;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.textfield.TextInputLayout;
import i.f1;
import i.i63;
import i.y0;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class ChipTextInputComboView extends FrameLayout implements Checkable {
    private final Chip chip;
    private CharSequence chipText;
    private final EditText editText;
    private final y0 editTextAccessibilityDelegate;
    private boolean hasError;
    private TextView label;
    private ColorStateList originalChipBackgroundColor;
    private int originalChipStrokeColor;
    private ColorStateList originalChipTextColor;
    private ColorStateList originalEditTextColor;
    private ColorStateList originalEditTextCursorColor;
    private ColorStateList originalLabelColor;
    private final TextInputLayout textInputLayout;
    private TextWatcher watcher;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public class TextFormatter extends TextWatcherAdapter {
        private static final String DEFAULT_TEXT = "00";

        private TextFormatter() {
        }

        @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean isEmpty = TextUtils.isEmpty(editable);
            ChipTextInputComboView chipTextInputComboView = ChipTextInputComboView.this;
            if (isEmpty) {
                chipTextInputComboView.chipText = chipTextInputComboView.formatText(DEFAULT_TEXT);
                return;
            }
            String formatText = chipTextInputComboView.formatText(editable);
            ChipTextInputComboView chipTextInputComboView2 = ChipTextInputComboView.this;
            if (TextUtils.isEmpty(formatText)) {
                formatText = ChipTextInputComboView.this.formatText(DEFAULT_TEXT);
            }
            chipTextInputComboView2.chipText = formatText;
        }
    }

    public ChipTextInputComboView(Context context) {
        this(context, null);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.chipText = "";
        this.hasError = false;
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip = (Chip) from.inflate(R.layout.material_time_chip, (ViewGroup) this, false);
        this.chip = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(R.layout.material_time_input, (ViewGroup) this, false);
        this.textInputLayout = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.editText = editText;
        editText.setVisibility(4);
        TextFormatter textFormatter = new TextFormatter();
        this.watcher = textFormatter;
        editText.addTextChangedListener(textFormatter);
        updateHintLocales();
        addView(chip);
        addView(textInputLayout);
        this.label = (TextView) findViewById(R.id.material_label);
        editText.setId(View.generateViewId());
        this.label.setLabelFor(editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
        this.editTextAccessibilityDelegate = new y0() { // from class: com.google.android.material.timepicker.ChipTextInputComboView.1
            @Override // i.y0
            public void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
                super.onInitializeAccessibilityNodeInfo(view, f1Var);
                f1Var.m5245(((EditText) view).getText());
                f1Var.m5235(ChipTextInputComboView.this.label.getText());
                f1Var.f5306.setMaxTextLength(2);
            }
        };
    }

    private void applyErrorColors() {
        this.originalChipBackgroundColor = this.chip.getChipBackgroundColor();
        this.originalChipTextColor = this.chip.getTextColors();
        this.originalEditTextColor = this.editText.getTextColors();
        this.originalLabelColor = this.label.getTextColors();
        this.originalChipStrokeColor = this.textInputLayout.getBoxStrokeColor();
        int color = MaterialColors.getColor(this, com.turbr00t.idm.R.attr.colorError);
        ColorStateList colorStateListOrNull = MaterialColors.getColorStateListOrNull(getContext(), R.attr.colorErrorContainer);
        ColorStateList colorStateListOrNull2 = MaterialColors.getColorStateListOrNull(getContext(), R.attr.colorOnErrorContainer);
        if (colorStateListOrNull == null || colorStateListOrNull2 == null) {
            return;
        }
        this.chip.setChipBackgroundColor(colorStateListOrNull);
        this.chip.setTextColor(colorStateListOrNull2);
        this.editText.setTextColor(colorStateListOrNull2);
        this.textInputLayout.setBoxStrokeColor(color);
        this.label.setTextColor(color);
        this.originalEditTextCursorColor = this.textInputLayout.getCursorColor();
        this.textInputLayout.setCursorColor(colorStateListOrNull2);
    }

    private void clearErrorColors() {
        this.chip.setChipBackgroundColor(this.originalChipBackgroundColor);
        this.chip.setTextColor(this.originalChipTextColor);
        this.editText.setTextColor(this.originalEditTextColor);
        this.textInputLayout.setBoxStrokeColor(this.originalChipStrokeColor);
        this.label.setTextColor(this.originalLabelColor);
        this.textInputLayout.setCursorColor(this.originalEditTextCursorColor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatText(CharSequence charSequence) {
        return TimeModel.formatText(getResources(), charSequence);
    }

    private void updateHintLocales() {
        this.editText.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    public void addInputFilter(InputFilter inputFilter) {
        InputFilter[] filters = this.editText.getFilters();
        int length = filters.length;
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, length + 1);
        inputFilterArr[length] = inputFilter;
        this.editText.setFilters(inputFilterArr);
    }

    public CharSequence getChipText() {
        return this.chipText;
    }

    public TextInputLayout getTextInput() {
        return this.textInputLayout;
    }

    public boolean hasError() {
        return this.hasError;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.chip.isChecked();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        updateHintLocales();
    }

    public void requestAccessibilityFocus() {
        (this.editText.getVisibility() == 0 ? this.editText : this.chip).sendAccessibilityEvent(8);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        int i2;
        this.chip.setChecked(z);
        Chip chip = this.chip;
        if (z) {
            chip.setText("");
            i2 = 2;
        } else {
            chip.setText(this.chipText);
            i2 = 1;
        }
        this.chip.setImportantForAccessibility(i2);
        this.editText.setVisibility(z ? 0 : 4);
        if (isChecked()) {
            ViewUtils.requestFocusAndShowKeyboard(this.editText, false);
        }
    }

    public void setChipDelegate(y0 y0Var) {
        i63.m6030(this.chip, y0Var);
    }

    public void setCursorVisible(boolean z) {
        this.editText.setCursorVisible(z);
    }

    public void setError(boolean z) {
        if (this.hasError != z) {
            this.hasError = z;
            if (z) {
                applyErrorColors();
            } else {
                clearErrorColors();
            }
        }
    }

    public void setHelperText(CharSequence charSequence) {
        this.label.setText(charSequence);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.chip.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i2, Object obj) {
        this.chip.setTag(i2, obj);
    }

    public void setText(CharSequence charSequence) {
        String formatText = formatText(charSequence);
        this.chipText = formatText;
        this.chip.setText(formatText);
        if (TextUtils.isEmpty(formatText)) {
            return;
        }
        this.editText.removeTextChangedListener(this.watcher);
        this.editText.setText(formatText);
        i63.m6030(this.editText, this.editTextAccessibilityDelegate);
        this.editText.addTextChangedListener(this.watcher);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.chip.toggle();
    }
}
