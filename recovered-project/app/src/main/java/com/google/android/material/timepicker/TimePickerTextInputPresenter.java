package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.timepicker.TimePickerView;
import i.f1;
import i.i63;
import i.u53;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class TimePickerTextInputPresenter implements TimePickerView.OnSelectionChange, TimePickerPresenter {
    private static final int HOURS_MAX_LENGTH = 2;
    private static final int HOURS_MAX_VALUE_12H = 12;
    private static final int HOURS_MAX_VALUE_24H = 23;
    private static final int MINUTES_MAX_LENGTH = 2;
    private static final int MINUTES_MAX_VALUE = 59;
    private final TimePickerTextInputKeyController controller;
    private final EditText hourEditText;
    private final String hourError24hText;
    private final String hourErrorText;
    private final TextView hourLabel;
    private final String hourText;
    private final ChipTextInputComboView hourTextInput;
    private final EditText minuteEditText;
    private final String minuteErrorText;
    private final TextView minuteLabel;
    private final String minuteText;
    private final ChipTextInputComboView minuteTextInput;
    private final TimeModel time;
    private final LinearLayout timePickerView;
    private MaterialButtonToggleGroup toggle;
    private final TextWatcher minuteTextWatcher = new TextWatcherAdapter() { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.1
        public AnonymousClass1() {
        }

        @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    TimePickerTextInputPresenter.this.time.setMinute(0);
                    TimePickerTextInputPresenter.this.clearMinuteError();
                    return;
                }
                if (editable.length() > 2) {
                    editable.delete(2, editable.length());
                    TimePickerTextInputPresenter timePickerTextInputPresenter = TimePickerTextInputPresenter.this;
                    timePickerTextInputPresenter.vibrateAndMaybeBeep(timePickerTextInputPresenter.minuteEditText);
                } else {
                    int parseInt = Integer.parseInt(editable.toString());
                    TimePickerTextInputPresenter timePickerTextInputPresenter2 = TimePickerTextInputPresenter.this;
                    if (parseInt > 59) {
                        timePickerTextInputPresenter2.setMinuteError();
                    } else {
                        timePickerTextInputPresenter2.clearMinuteError();
                    }
                    TimePickerTextInputPresenter.this.time.setMinute(parseInt);
                }
            } catch (NumberFormatException unused) {
                TimePickerTextInputPresenter.this.setMinuteError();
            }
        }
    };
    private final TextWatcher hourTextWatcher = new TextWatcherAdapter() { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.2
        public AnonymousClass2() {
        }

        @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    TimePickerTextInputPresenter.this.time.setHour(0);
                    TimePickerTextInputPresenter.this.clearHourError();
                    return;
                }
                if (editable.length() > 2) {
                    editable.delete(2, editable.length());
                    TimePickerTextInputPresenter timePickerTextInputPresenter = TimePickerTextInputPresenter.this;
                    timePickerTextInputPresenter.vibrateAndMaybeBeep(timePickerTextInputPresenter.hourEditText);
                    return;
                }
                int parseInt = Integer.parseInt(editable.toString());
                if ((TimePickerTextInputPresenter.this.time.format != 0 || parseInt <= 12) && (TimePickerTextInputPresenter.this.time.format != 1 || parseInt <= 23)) {
                    TimePickerTextInputPresenter.this.clearHourError();
                } else {
                    TimePickerTextInputPresenter.this.setHourError();
                }
                TimePickerTextInputPresenter.this.time.setHour(parseInt);
            } catch (NumberFormatException unused) {
                TimePickerTextInputPresenter.this.setHourError();
            }
        }
    };

    /* compiled from: RBMods */
    /* renamed from: com.google.android.material.timepicker.TimePickerTextInputPresenter$1 */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 extends TextWatcherAdapter {
        public AnonymousClass1() {
        }

        @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    TimePickerTextInputPresenter.this.time.setMinute(0);
                    TimePickerTextInputPresenter.this.clearMinuteError();
                    return;
                }
                if (editable.length() > 2) {
                    editable.delete(2, editable.length());
                    TimePickerTextInputPresenter timePickerTextInputPresenter = TimePickerTextInputPresenter.this;
                    timePickerTextInputPresenter.vibrateAndMaybeBeep(timePickerTextInputPresenter.minuteEditText);
                } else {
                    int parseInt = Integer.parseInt(editable.toString());
                    TimePickerTextInputPresenter timePickerTextInputPresenter2 = TimePickerTextInputPresenter.this;
                    if (parseInt > 59) {
                        timePickerTextInputPresenter2.setMinuteError();
                    } else {
                        timePickerTextInputPresenter2.clearMinuteError();
                    }
                    TimePickerTextInputPresenter.this.time.setMinute(parseInt);
                }
            } catch (NumberFormatException unused) {
                TimePickerTextInputPresenter.this.setMinuteError();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: com.google.android.material.timepicker.TimePickerTextInputPresenter$2 */
    /* loaded from: classes2.dex */
    public class AnonymousClass2 extends TextWatcherAdapter {
        public AnonymousClass2() {
        }

        @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    TimePickerTextInputPresenter.this.time.setHour(0);
                    TimePickerTextInputPresenter.this.clearHourError();
                    return;
                }
                if (editable.length() > 2) {
                    editable.delete(2, editable.length());
                    TimePickerTextInputPresenter timePickerTextInputPresenter = TimePickerTextInputPresenter.this;
                    timePickerTextInputPresenter.vibrateAndMaybeBeep(timePickerTextInputPresenter.hourEditText);
                    return;
                }
                int parseInt = Integer.parseInt(editable.toString());
                if ((TimePickerTextInputPresenter.this.time.format != 0 || parseInt <= 12) && (TimePickerTextInputPresenter.this.time.format != 1 || parseInt <= 23)) {
                    TimePickerTextInputPresenter.this.clearHourError();
                } else {
                    TimePickerTextInputPresenter.this.setHourError();
                }
                TimePickerTextInputPresenter.this.time.setHour(parseInt);
            } catch (NumberFormatException unused) {
                TimePickerTextInputPresenter.this.setHourError();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: com.google.android.material.timepicker.TimePickerTextInputPresenter$3 */
    /* loaded from: classes2.dex */
    public class AnonymousClass3 extends ClickActionDelegate {
        final /* synthetic */ Resources val$res;
        final /* synthetic */ TimeModel val$time;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Context context, int i2, Resources resources, TimeModel timeModel) {
            super(context, i2);
            r4 = resources;
            r5 = timeModel;
        }

        @Override // com.google.android.material.timepicker.ClickActionDelegate, i.y0
        public void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
            super.onInitializeAccessibilityNodeInfo(view, f1Var);
            f1Var.m5230(r4.getString(R.string.material_timepicker_hour) + " " + view.getResources().getString(r5.getHourContentDescriptionResId(), String.valueOf(r5.getHourForDisplay())));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: com.google.android.material.timepicker.TimePickerTextInputPresenter$4 */
    /* loaded from: classes2.dex */
    public class AnonymousClass4 extends ClickActionDelegate {
        final /* synthetic */ Resources val$res;
        final /* synthetic */ TimeModel val$time;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Context context, int i2, Resources resources, TimeModel timeModel) {
            super(context, i2);
            r4 = resources;
            r5 = timeModel;
        }

        @Override // com.google.android.material.timepicker.ClickActionDelegate, i.y0
        public void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
            super.onInitializeAccessibilityNodeInfo(view, f1Var);
            f1Var.m5230(r4.getString(R.string.material_timepicker_minute) + " " + view.getResources().getString(R.string.material_minute_suffix, String.valueOf(r5.minute)));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: com.google.android.material.timepicker.TimePickerTextInputPresenter$5 */
    /* loaded from: classes2.dex */
    public class AnonymousClass5 extends View.AccessibilityDelegate {
        final /* synthetic */ int val$contentDescriptionResId;
        final /* synthetic */ Resources val$res;

        public AnonymousClass5(Resources resources, int i2) {
            r2 = resources;
            r3 = i2;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setText(r2.getString(r3));
        }
    }

    public TimePickerTextInputPresenter(LinearLayout linearLayout, TimeModel timeModel) {
        this.timePickerView = linearLayout;
        this.time = timeModel;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(R.id.material_minute_text_input);
        this.minuteTextInput = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(R.id.material_hour_text_input);
        this.hourTextInput = chipTextInputComboView2;
        int i2 = R.id.material_label;
        TextView textView = (TextView) chipTextInputComboView.findViewById(i2);
        this.minuteLabel = textView;
        TextView textView2 = (TextView) chipTextInputComboView2.findViewById(i2);
        this.hourLabel = textView2;
        int i3 = R.string.material_timepicker_minute;
        textView.setText(resources.getString(i3));
        textView.setImportantForAccessibility(2);
        int i4 = R.string.material_timepicker_hour;
        textView2.setText(resources.getString(i4));
        textView2.setImportantForAccessibility(2);
        this.minuteText = resources.getString(i3);
        this.hourText = resources.getString(i4);
        this.minuteErrorText = resources.getString(R.string.material_timepicker_minute_error);
        this.hourErrorText = resources.getString(R.string.material_timepicker_hour_error);
        this.hourError24hText = resources.getString(R.string.material_timepicker_hour_error_24h);
        int i5 = R.id.selection_type;
        chipTextInputComboView.setTag(i5, 12);
        chipTextInputComboView2.setTag(i5, 10);
        if (timeModel.format == 0) {
            setupPeriodToggle();
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.google.android.material.timepicker.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimePickerTextInputPresenter.this.lambda$new$0(view);
            }
        };
        chipTextInputComboView2.setOnClickListener(onClickListener);
        chipTextInputComboView.setOnClickListener(onClickListener);
        EditText editText = chipTextInputComboView2.getTextInput().getEditText();
        this.hourEditText = editText;
        editText.setAccessibilityDelegate(setTimeUnitAccessibilityLabel(linearLayout.getResources(), i4));
        EditText editText2 = chipTextInputComboView.getTextInput().getEditText();
        this.minuteEditText = editText2;
        editText2.setAccessibilityDelegate(setTimeUnitAccessibilityLabel(linearLayout.getResources(), i3));
        this.controller = new TimePickerTextInputKeyController(chipTextInputComboView2, chipTextInputComboView, timeModel);
        chipTextInputComboView2.setChipDelegate(new ClickActionDelegate(linearLayout.getContext(), R.string.material_hour_selection) { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.3
            final /* synthetic */ Resources val$res;
            final /* synthetic */ TimeModel val$time;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(Context context, int i22, Resources resources2, TimeModel timeModel2) {
                super(context, i22);
                r4 = resources2;
                r5 = timeModel2;
            }

            @Override // com.google.android.material.timepicker.ClickActionDelegate, i.y0
            public void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
                super.onInitializeAccessibilityNodeInfo(view, f1Var);
                f1Var.m5230(r4.getString(R.string.material_timepicker_hour) + " " + view.getResources().getString(r5.getHourContentDescriptionResId(), String.valueOf(r5.getHourForDisplay())));
            }
        });
        chipTextInputComboView.setChipDelegate(new ClickActionDelegate(linearLayout.getContext(), R.string.material_minute_selection) { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.4
            final /* synthetic */ Resources val$res;
            final /* synthetic */ TimeModel val$time;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(Context context, int i22, Resources resources2, TimeModel timeModel2) {
                super(context, i22);
                r4 = resources2;
                r5 = timeModel2;
            }

            @Override // com.google.android.material.timepicker.ClickActionDelegate, i.y0
            public void onInitializeAccessibilityNodeInfo(View view, f1 f1Var) {
                super.onInitializeAccessibilityNodeInfo(view, f1Var);
                f1Var.m5230(r4.getString(R.string.material_timepicker_minute) + " " + view.getResources().getString(R.string.material_minute_suffix, String.valueOf(r5.minute)));
            }
        });
        initialize();
    }

    private void addTextWatchers() {
        this.hourEditText.addTextChangedListener(this.hourTextWatcher);
        this.minuteEditText.addTextChangedListener(this.minuteTextWatcher);
    }

    private void beep(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            audioManager.playSoundEffect(9);
        }
    }

    public void clearHourError() {
        this.hourTextInput.setError(false);
        this.hourLabel.setText(this.hourText);
    }

    public void clearMinuteError() {
        this.minuteTextInput.setError(false);
        this.minuteLabel.setText(this.minuteText);
    }

    private static boolean isTouchExplorationEnabled(Context context) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    public /* synthetic */ void lambda$new$0(View view) {
        onSelectionChanged(((Integer) view.getTag(R.id.selection_type)).intValue());
    }

    public /* synthetic */ void lambda$setupPeriodToggle$1(MaterialButtonToggleGroup materialButtonToggleGroup, int i2, boolean z) {
        if (z) {
            this.time.setPeriod(i2 == R.id.material_clock_period_pm_button ? 1 : 0);
        }
    }

    private void removeTextWatchers() {
        this.hourEditText.removeTextChangedListener(this.hourTextWatcher);
        this.minuteEditText.removeTextChangedListener(this.minuteTextWatcher);
    }

    private void requestAccessibilityFocusAndAnnounce(ChipTextInputComboView chipTextInputComboView, TextView textView) {
        chipTextInputComboView.requestAccessibilityFocus();
        textView.announceForAccessibility(textView.getText());
    }

    public void setHourError() {
        this.hourTextInput.setError(true);
        this.hourLabel.setText(this.time.format == 1 ? this.hourError24hText : this.hourErrorText);
        TextView textView = this.hourLabel;
        textView.announceForAccessibility(textView.getText());
        vibrateAndMaybeBeep(this.hourLabel);
    }

    public void setMinuteError() {
        this.minuteTextInput.setError(true);
        this.minuteLabel.setText(this.minuteErrorText);
        TextView textView = this.minuteLabel;
        textView.announceForAccessibility(textView.getText());
        vibrateAndMaybeBeep(this.minuteLabel);
    }

    private void setTime(TimeModel timeModel) {
        removeTextWatchers();
        Locale locale = this.timePickerView.getResources().getConfiguration().locale;
        String format = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(timeModel.minute));
        String format2 = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(timeModel.getHourForDisplay()));
        this.minuteTextInput.setText(format);
        this.hourTextInput.setText(format2);
        addTextWatchers();
        onSelectionChanged(timeModel.selection);
    }

    private View.AccessibilityDelegate setTimeUnitAccessibilityLabel(Resources resources, int i2) {
        return new View.AccessibilityDelegate() { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.5
            final /* synthetic */ int val$contentDescriptionResId;
            final /* synthetic */ Resources val$res;

            public AnonymousClass5(Resources resources2, int i22) {
                r2 = resources2;
                r3 = i22;
            }

            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setText(r2.getString(r3));
            }
        };
    }

    private void setupPeriodToggle() {
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.timePickerView.findViewById(R.id.material_clock_period_toggle);
        this.toggle = materialButtonToggleGroup;
        materialButtonToggleGroup.addOnButtonCheckedListener(new c(this, 0));
        this.toggle.setVisibility(0);
        updateSelection();
    }

    private void updateSelection() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.toggle;
        if (materialButtonToggleGroup != null) {
            materialButtonToggleGroup.check(this.time.period == 0 ? R.id.material_clock_period_am_button : R.id.material_clock_period_pm_button);
        }
    }

    private void vibrate(View view) {
        u53 u53Var = i63.f7043;
        view.performHapticFeedback(Build.VERSION.SDK_INT < 30 ? 0 : 17);
    }

    public void accessibilityFocusOnError() {
        ChipTextInputComboView chipTextInputComboView;
        TextView textView;
        if (this.hourTextInput.hasError()) {
            chipTextInputComboView = this.hourTextInput;
            textView = this.hourLabel;
        } else {
            if (!this.minuteTextInput.hasError()) {
                return;
            }
            chipTextInputComboView = this.minuteTextInput;
            textView = this.minuteLabel;
        }
        requestAccessibilityFocusAndAnnounce(chipTextInputComboView, textView);
    }

    public void clearCheck() {
        this.minuteTextInput.setChecked(false);
        this.hourTextInput.setChecked(false);
    }

    public void clearError() {
        clearMinuteError();
        clearHourError();
    }

    public boolean hasError() {
        return this.minuteTextInput.hasError() || this.hourTextInput.hasError();
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void hide() {
        View focusedChild = this.timePickerView.getFocusedChild();
        if (focusedChild != null) {
            ViewUtils.hideKeyboard(focusedChild, false);
        }
        this.timePickerView.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void initialize() {
        addTextWatchers();
        setTime(this.time);
        this.controller.bind();
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void invalidate() {
        setTime(this.time);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.OnSelectionChange
    public void onSelectionChanged(int i2) {
        this.time.selection = i2;
        this.minuteTextInput.setChecked(i2 == 12);
        this.hourTextInput.setChecked(i2 == 10);
        updateSelection();
    }

    public void resetChecked() {
        this.minuteTextInput.setChecked(this.time.selection == 12);
        this.hourTextInput.setChecked(this.time.selection == 10);
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void show() {
        this.timePickerView.setVisibility(0);
        onSelectionChanged(this.time.selection);
    }

    public void vibrateAndMaybeBeep(View view) {
        vibrate(view);
        if (isTouchExplorationEnabled(view.getContext())) {
            return;
        }
        beep(view.getContext());
    }
}
