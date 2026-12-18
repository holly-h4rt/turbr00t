package acr.browser.lightning.fragment;

import acr.browser.lightning.activity.UISettings;
import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import acr.browser.lightning.fragment.MediaSettingsFragment;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.preference.Preference;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.turbr00t.idm.R;
import i.a50;
import i.as;
import i.bs;
import i.cs;
import i.d43;
import i.ei1;
import i.hb1;
import i.hu0;
import i.k01;
import i.le1;
import i.m30;
import i.mi1;
import i.nx0;
import i.ox0;
import i.vk;
import i.zj1;
import idm.internet.download.manager.EEditTextPreference;
import idm.internet.download.manager.ESwitchPreference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MediaSettingsFragment extends LightningPreferenceFragment implements Preference.OnPreferenceClickListener, Preference.OnPreferenceChangeListener {
    private static final String OVERLAY_GESTURE_GUIDE = "overlay_gesture_guide";
    private static final String PLAY_VIDEO_LANDSCAPE_MODE = "play_video_landscape_mode";
    private Activity mActivity;
    private Preference mediaPlaybackOnMinimize;
    private EEditTextPreference overlayAutoHideDelaySeconds;
    private EEditTextPreference overlayGestureTopAreaPercentage;
    private Preference overlayPersistSettings;
    private Preference overlayPlayerActions;
    private Preference overlaySeekStep;
    private Preference overlayToolbarPositionLandscape;
    private Preference overlayToolbarPositionPortrait;
    private Preference subtitleDisplaySettings;
    private static final String[] OVERLAY_PERSIST_KEYS = {"equalizer", "scale", "brightness", "volume", "rotation", "visual_boost", UISettings.PERSIST_TOOLBAR_POSITION};
    private static final int[] OVERLAY_PERSIST_LABEL_RES_IDS = {R.string.overlay_equalizer, R.string.overlay_scale, R.string.overlay_brightness, R.string.overlay_volume, R.string.overlay_rotation, R.string.overlay_visual_boost, R.string.overlay_toolbar_position};
    private static final LinkedHashMap<String, Integer> OVERLAY_ACTION_KEYS = d43.m4550("overlay_btn_subtitle", Integer.valueOf(R.string.subtitles), "overlay_btn_speed", Integer.valueOf(R.string.speed), "overlay_btn_scale", Integer.valueOf(R.string.overlay_aspect_ratio), "overlay_btn_rotate", Integer.valueOf(R.string.overlay_rotate), "overlay_btn_download", Integer.valueOf(R.string.action_download), "overlay_btn_pip", Integer.valueOf(R.string.overlay_pip), "overlay_btn_bgplay", Integer.valueOf(R.string.action_background_play), "overlay_btn_minimize", Integer.valueOf(R.string.overlay_minimize), "overlay_btn_mute", Integer.valueOf(R.string.overlay_mute), "overlay_btn_loop", Integer.valueOf(R.string.overlay_loop), "overlay_btn_equalizer", Integer.valueOf(R.string.overlay_equalizer), "overlay_btn_visual_boost", Integer.valueOf(R.string.overlay_visual_boost), "overlay_btn_progress_duration_seekbar", Integer.valueOf(R.string.overlay_progress_duration_seekbar), "overlay_btn_info", Integer.valueOf(R.string.overlay_video_info), "overlay_persist_settings", Integer.valueOf(R.string.settings_media), "overlay_btn_report_issue", Integer.valueOf(R.string.overlay_btn_report_issue), "overlay_btn_drag", Integer.valueOf(R.string.overlay_drag_toolbar), "overlay_btn_collapse", Integer.valueOf(R.string.overlay_collapse_toolbar), "overlay_btn_lock", Integer.valueOf(R.string.overlay_lock));

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.fragment.MediaSettingsFragment$1 */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements ReorderableSelectableDialog.Callback<OverlayActionItem> {
        public AnonymousClass1() {
        }

        @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
        public void onCancel() {
        }

        @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
        public void onSave(List<OverlayActionItem> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (OverlayActionItem overlayActionItem : list) {
                linkedHashMap.put(overlayActionItem.key, Boolean.valueOf(overlayActionItem.isSelected()));
            }
            ox0 m4567 = d43.m4567(MediaSettingsFragment.this.mActivity);
            m4567.getClass();
            StringBuilder sb = new StringBuilder();
            boolean z = true;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                if (!TextUtils.isEmpty(str)) {
                    if (!z) {
                        sb.append(',');
                    }
                    if (!Boolean.TRUE.equals(entry.getValue())) {
                        sb.append("!");
                    }
                    sb.append(str);
                    z = false;
                }
            }
            m4567.f11157 = sb.toString();
            m4567.f11233 = null;
            m4567.m7916();
            d43.m4566(d43.f4112).m7590("overlay_player_actions", m4567.f11157);
            MediaSettingsFragment.this.updateOverlayActionsSummary();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.fragment.MediaSettingsFragment$2 */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements cs {
        final /* synthetic */ SubtitleColorCallback val$callback;
        final /* synthetic */ int val$defaultColor;

        public AnonymousClass2(SubtitleColorCallback subtitleColorCallback, int i2) {
            r2 = subtitleColorCallback;
            r3 = i2;
        }

        @Override // i.cs
        public void onColorSelected(int i2, int i3) {
            r2.onColorSelected(i3);
        }

        @Override // i.cs
        public void onDialogCancelClicked(int i2) {
            r2.onColorSelected(r3);
        }

        @Override // i.cs
        public void onDialogDismissed(int i2) {
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class OverlayActionItem implements k01 {
        final String key;
        final int labelResId;
        private int orderId;
        private boolean selected;

        public OverlayActionItem(String str, int i2, boolean z, int i3) {
            this.key = str;
            this.labelResId = i2;
            this.selected = z;
            this.orderId = i3;
        }

        @Override // i.k01, i.n01
        public /* bridge */ /* synthetic */ Bitmap getIconBitmap() {
            return null;
        }

        @Override // i.k01
        public /* bridge */ /* synthetic */ String getIconKey() {
            return null;
        }

        @Override // i.k01
        public /* bridge */ /* synthetic */ int getIconResDark() {
            return 0;
        }

        @Override // i.k01
        public /* bridge */ /* synthetic */ int getIconResLight() {
            return 0;
        }

        @Override // i.k01
        public CharSequence getName(Context context) {
            return context.getString(this.labelResId);
        }

        public int getOrderId() {
            return this.orderId;
        }

        @Override // i.k01
        public boolean isDisabled() {
            return false;
        }

        @Override // i.k01, i.n01
        public boolean isSelected() {
            return this.selected;
        }

        @Override // i.k01
        public k01 setIconBitmap(Bitmap bitmap) {
            return this;
        }

        @Override // i.k01
        public void setOrderId(int i2) {
            this.orderId = i2;
        }

        @Override // i.k01, i.n01
        public void setSelected(boolean z) {
            this.selected = z;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface SubtitleColorCallback {
        void onColorSelected(int i2);
    }

    private int getEffectiveMediaPlaybackOnMinimizeValue(int i2) {
        if (supportsPictureInPicture()) {
            return i2;
        }
        if (i2 == 2) {
            return 3;
        }
        if (i2 == 1) {
            return 0;
        }
        return i2;
    }

    private CharSequence[] getMediaPlaybackOnMinimizeItems() {
        return supportsPictureInPicture() ? new CharSequence[]{getString(R.string.none), getString(R.string.media_playback_on_minimize_pip), getString(R.string.media_playback_on_minimize_pip_video_bgplay_audio), getString(R.string.action_background_play)} : new CharSequence[]{getString(R.string.none), getString(R.string.action_background_play)};
    }

    private int[] getMediaPlaybackOnMinimizeValues() {
        return supportsPictureInPicture() ? new int[]{0, 1, 2, 3} : new int[]{0, 3};
    }

    private String getOverlayToolbarPositionLabel(int i2) {
        int m7831 = ox0.m7831(i2);
        return getString(m7831 != 1 ? m7831 != 2 ? m7831 != 3 ? R.string.top : R.string.bottom : R.string.right : R.string.left);
    }

    private int getSelectedMediaPlaybackOnMinimizeIndex(int i2, int[] iArr) {
        int effectiveMediaPlaybackOnMinimizeValue = getEffectiveMediaPlaybackOnMinimizeValue(i2);
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (iArr[i3] == effectiveMediaPlaybackOnMinimizeValue) {
                return i3;
            }
        }
        return 0;
    }

    private void initPrefs() {
        ESwitchPreference eSwitchPreference = (ESwitchPreference) findPreference("enovp");
        ESwitchPreference eSwitchPreference2 = (ESwitchPreference) findPreference(PLAY_VIDEO_LANDSCAPE_MODE);
        ESwitchPreference eSwitchPreference3 = (ESwitchPreference) findPreference("maintain_pip_aspect_ratio");
        ESwitchPreference eSwitchPreference4 = (ESwitchPreference) findPreference("media_playback_on_screen_lock");
        ESwitchPreference eSwitchPreference5 = (ESwitchPreference) findPreference("match_video_refresh_rate");
        ESwitchPreference eSwitchPreference6 = (ESwitchPreference) findPreference("overlay_toolbar_single_line_scroll_enabled");
        ESwitchPreference eSwitchPreference7 = (ESwitchPreference) findPreference("overlay_toolbar_labels_enabled");
        ESwitchPreference eSwitchPreference8 = (ESwitchPreference) findPreference("overlay_buffering_indicator_enabled");
        ESwitchPreference eSwitchPreference9 = (ESwitchPreference) findPreference("overlay_long_press_seek_enabled");
        this.mediaPlaybackOnMinimize = findPreference("mpbonmin");
        this.overlayPlayerActions = findPreference("overlay_player_actions");
        this.overlayToolbarPositionPortrait = findPreference("overlay_toolbar_position_portrait");
        this.overlayToolbarPositionLandscape = findPreference("overlay_toolbar_position_landscape");
        this.subtitleDisplaySettings = findPreference("overlay_subtitle_display_settings");
        this.overlayAutoHideDelaySeconds = (EEditTextPreference) findPreference("overlay_auto_hide_delay_seconds");
        this.overlaySeekStep = findPreference("overlay_seek_step_seconds");
        findPreference(OVERLAY_GESTURE_GUIDE).setOnPreferenceClickListener(this);
        Preference preference = this.overlaySeekStep;
        if (preference != null) {
            preference.setOnPreferenceClickListener(this);
            this.overlaySeekStep.setSummary(getString(R.string.overlay_seek_step_seconds, Integer.valueOf(d43.m4567(this.mActivity).f10946)));
        }
        this.overlayGestureTopAreaPercentage = (EEditTextPreference) findPreference("overlay_gesture_top_area_percentage");
        eSwitchPreference.f17777 = this;
        eSwitchPreference2.f17777 = this;
        eSwitchPreference2.m10718(d43.m4567(getActivity()).f11215);
        eSwitchPreference4.f17777 = this;
        eSwitchPreference4.m10718(d43.m4567(getActivity()).f10942);
        if (eSwitchPreference5 != null) {
            eSwitchPreference5.f17777 = this;
            eSwitchPreference5.m10718(d43.m4567(getActivity()).f10943);
        }
        if (eSwitchPreference3 != null) {
            eSwitchPreference3.f17777 = this;
            eSwitchPreference3.m10718(d43.m4567(getActivity()).f11216);
        }
        if (eSwitchPreference6 != null) {
            eSwitchPreference6.f17777 = this;
            eSwitchPreference6.m10718(d43.m4567(getActivity()).f11021);
        }
        if (eSwitchPreference7 != null) {
            eSwitchPreference7.f17777 = this;
            eSwitchPreference7.m10718(d43.m4567(getActivity()).f11097);
        }
        if (eSwitchPreference8 != null) {
            eSwitchPreference8.f17777 = this;
            eSwitchPreference8.m10718(d43.m4567(getActivity()).f11119);
        }
        if (eSwitchPreference9 != null) {
            eSwitchPreference9.f17777 = this;
            eSwitchPreference9.m10718(d43.m4567(getActivity()).f11138);
        }
        Preference preference2 = this.mediaPlaybackOnMinimize;
        if (preference2 != null) {
            preference2.setOnPreferenceClickListener(this);
            updateMediaPlaybackOnMinimizeSummary();
        }
        Preference preference3 = this.overlayPlayerActions;
        if (preference3 != null) {
            preference3.setOnPreferenceClickListener(this);
            updateOverlayActionsSummary();
        }
        Preference preference4 = this.overlayToolbarPositionPortrait;
        if (preference4 != null) {
            preference4.setOnPreferenceClickListener(this);
            updateOverlayToolbarPositionSummary(this.overlayToolbarPositionPortrait, 1);
        }
        Preference preference5 = this.overlayToolbarPositionLandscape;
        if (preference5 != null) {
            preference5.setOnPreferenceClickListener(this);
            updateOverlayToolbarPositionSummary(this.overlayToolbarPositionLandscape, 2);
        }
        Preference preference6 = this.subtitleDisplaySettings;
        if (preference6 != null) {
            preference6.setOnPreferenceClickListener(this);
            updateSubtitleDisplaySettingsSummary();
        }
        EEditTextPreference eEditTextPreference = this.overlayAutoHideDelaySeconds;
        if (eEditTextPreference != null) {
            eEditTextPreference.f17752 = getString(R.string.overlay_auto_hide_delay_seconds_hint, 1);
            this.overlayAutoHideDelaySeconds.setOnPreferenceChangeListener(this);
            updateOverlayAutoHideDelaySecondsSummary();
        }
        EEditTextPreference eEditTextPreference2 = this.overlayGestureTopAreaPercentage;
        if (eEditTextPreference2 != null) {
            eEditTextPreference2.f17752 = getString(R.string.overlay_gesture_top_area_percentage_hint, 1, 100);
            this.overlayGestureTopAreaPercentage.setOnPreferenceChangeListener(this);
            updateOverlayGestureTopAreaPercentageSummary();
        }
        Preference findPreference = findPreference("overlay_persist_settings");
        this.overlayPersistSettings = findPreference;
        if (findPreference != null) {
            findPreference.setOnPreferenceClickListener(this);
            updateOverlayPersistSummary();
        }
    }

    public boolean lambda$mediaPlaybackOnMinimizeDialog$11(int[] iArr, mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        int i3 = iArr[i2];
        ox0 m4567 = d43.m4567(this.mActivity);
        m4567.f10941 = i3;
        d43.m4566(d43.f4112).m7594(m4567.f10941, "mpbonmin");
        updateMediaPlaybackOnMinimizeSummary();
        return true;
    }

    public /* synthetic */ boolean lambda$showOverlaySeekStepDialog$10(int[] iArr, String[] strArr, mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        d43.m4567(this.mActivity).m7963(iArr[i2], true);
        this.overlaySeekStep.setSummary(strArr[i2]);
        return true;
    }

    public boolean lambda$showOverlayToolbarPositionDialog$2(int[] iArr, ox0 ox0Var, int i2, Preference preference, mi1 mi1Var, View view, int i3, CharSequence charSequence) {
        nx0 m4566;
        int i4;
        String str;
        if (i3 < 0 || i3 >= iArr.length) {
            return true;
        }
        int i5 = iArr[i3];
        if (i5 == (i2 == 2 ? ox0Var.f10996 : ox0Var.f10994)) {
            return true;
        }
        int m7831 = ox0.m7831(i5);
        if (i2 == 2) {
            ox0Var.f10996 = m7831;
            m4566 = d43.m4566(d43.f4112);
            i4 = ox0Var.f10996;
            str = "overlay_toolbar_position_landscape";
        } else {
            ox0Var.f10994 = m7831;
            m4566 = d43.m4566(d43.f4112);
            i4 = ox0Var.f10994;
            str = "overlay_toolbar_position_portrait";
        }
        m4566.m7594(i4, str);
        UISettings.getInstance(this.mActivity.getApplicationContext()).setToolbarPosition(null);
        updateOverlayToolbarPositionSummary(preference, i2);
        return true;
    }

    public static /* synthetic */ boolean lambda$showPersistSettingsDialog$0(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return true;
    }

    public void lambda$showPersistSettingsDialog$1(mi1 mi1Var, m30 m30Var) {
        Integer[] m7287 = mi1Var.m7287();
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
        if (m7287 != null) {
            for (Integer num : m7287) {
                linkedHashSet.add(OVERLAY_PERSIST_KEYS[num.intValue()]);
            }
        }
        ox0 m4567 = d43.m4567(this.mActivity);
        m4567.getClass();
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : linkedHashSet) {
            if (!z) {
                sb.append(',');
            }
            sb.append(str);
            z = false;
        }
        m4567.f11195 = sb.toString();
        m4567.f11257 = null;
        m4567.m7920();
        d43.m4566(d43.f4112).m7590("overlay_persist_set", m4567.f11195);
        updateOverlayPersistSummary();
    }

    public /* synthetic */ void lambda$showSubtitleDisplaySettingsDialog$3(int[] iArr, TextView textView, int i2) {
        iArr[0] = i2;
        setSubtitleColorValue(textView, i2);
    }

    public /* synthetic */ void lambda$showSubtitleDisplaySettingsDialog$4(int[] iArr, TextView textView, View view) {
        showSubtitleColorPicker(1, iArr[0], -1, new c(this, iArr, textView, 1));
    }

    public /* synthetic */ void lambda$showSubtitleDisplaySettingsDialog$5(int[] iArr, TextView textView, int i2) {
        iArr[0] = i2;
        setSubtitleColorValue(textView, i2);
    }

    public /* synthetic */ void lambda$showSubtitleDisplaySettingsDialog$6(int[] iArr, TextView textView, View view) {
        showSubtitleColorPicker(2, iArr[0], -16777216, new c(this, iArr, textView, 0));
    }

    public /* synthetic */ void lambda$showSubtitleDisplaySettingsDialog$8(int[] iArr, int[] iArr2, TextView textView, TextView textView2, EditText editText, EditText editText2, EditText editText3, EditText editText4, mi1 mi1Var, m30 m30Var) {
        iArr[0] = -1;
        iArr2[0] = -16777216;
        setSubtitleColorValue(textView, iArr[0]);
        setSubtitleColorValue(textView2, iArr2[0]);
        editText.setText(String.valueOf(100));
        editText2.setText(String.valueOf(15));
        editText3.setText(String.valueOf(5));
        editText4.setText(String.valueOf(5));
    }

    public void lambda$showSubtitleDisplaySettingsDialog$9(ox0 ox0Var, int[] iArr, int[] iArr2, EditText editText, EditText editText2, EditText editText3, EditText editText4, mi1 mi1Var, m30 m30Var) {
        String m4568 = d43.m4568(iArr[0]);
        ox0Var.getClass();
        ox0Var.f10960 = ox0.m7828(-1, m4568);
        d43.m4566(d43.f4112).m7590("overlay_subtitle_text_color", d43.m4568(ox0Var.f10960));
        ox0Var.f10967 = ox0.m7828(-16777216, d43.m4568(iArr2[0]));
        d43.m4566(d43.f4112).m7590("overlay_subtitle_background_color", d43.m4568(ox0Var.f10967));
        ox0Var.f10974 = Math.min(Math.max(d43.m4499(100, editText.getText().toString()), 10), 600);
        d43.m4566(d43.f4112).m7594(ox0Var.f10974, "overlay_subtitle_text_size_percentage");
        ox0Var.f10981 = Math.min(Math.max(d43.m4499(15, editText2.getText().toString()), 0), 90);
        d43.m4566(d43.f4112).m7594(ox0Var.f10981, "overlay_subtitle_bottom_padding_percentage");
        ox0Var.f10989 = ox0.m7824(d43.m4499(5, editText3.getText().toString()));
        d43.m4566(d43.f4112).m7594(ox0Var.f10989, "overlay_subtitle_horizontal_padding_dp");
        ox0Var.f10993 = ox0.m7824(d43.m4499(5, editText4.getText().toString()));
        d43.m4566(d43.f4112).m7594(ox0Var.f10993, "overlay_subtitle_vertical_padding_dp");
        updateSubtitleDisplaySettingsSummary();
        mi1Var.dismiss();
    }

    private void mediaPlaybackOnMinimizeDialog() {
        int i2 = d43.m4567(this.mActivity).f10941;
        int[] mediaPlaybackOnMinimizeValues = getMediaPlaybackOnMinimizeValues();
        ei1 itemsCallbackSingleChoice = new ei1(this.mActivity).title(getString(R.string.media_playback_on_minimize)).items(getMediaPlaybackOnMinimizeItems()).itemsCallbackSingleChoice(getSelectedMediaPlaybackOnMinimizeIndex(i2, mediaPlaybackOnMinimizeValues), new hu0(20, this, mediaPlaybackOnMinimizeValues));
        if (supportsPictureInPicture()) {
            itemsCallbackSingleChoice.content(getString(R.string.media_playback_on_minimize_pip_note));
        }
        itemsCallbackSingleChoice.positiveText(getString(R.string.action_ok)).show();
    }

    private void setSubtitleColorValue(TextView textView, int i2) {
        textView.setText(d43.m4568(i2));
        textView.setTextColor((Color.alpha(i2) > 25 ? !d43.m4712(i2, false) : !d43.m4716(this.mActivity)) ? -16777216 : -1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(d43.m4383(this.mActivity, 4));
        gradientDrawable.setStroke(Math.max(1, d43.m4383(this.mActivity, 1)), d43.m4716(this.mActivity) ? -1 : -16777216);
        textView.setBackgroundDrawable(gradientDrawable);
    }

    private void showOverlayActionsDialog() {
        ArrayList arrayList = new ArrayList();
        ox0 m4567 = d43.m4567(this.mActivity);
        Set<String> keySet = OVERLAY_ACTION_KEYS.keySet();
        m4567.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashSet hashSet = new HashSet(keySet);
        if (TextUtils.isEmpty(m4567.f11157)) {
            for (String str : ox0.f10926) {
                if (hashSet.contains(str)) {
                    linkedHashMap.put(str, Boolean.TRUE);
                }
            }
        } else {
            for (String str2 : m4567.f11157.split(",")) {
                String trim = str2.trim();
                boolean startsWith = trim.startsWith("!");
                boolean z = !startsWith;
                if (startsWith) {
                    trim = trim.substring(1).trim();
                }
                if (!TextUtils.isEmpty(trim) && hashSet.contains(trim) && !linkedHashMap.containsKey(trim)) {
                    linkedHashMap.put(trim, Boolean.valueOf(z));
                }
            }
        }
        for (String str3 : keySet) {
            if (!linkedHashMap.containsKey(str3)) {
                linkedHashMap.put(str3, Boolean.FALSE);
            }
        }
        int i2 = -1;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Integer num = OVERLAY_ACTION_KEYS.get(entry.getKey());
            if (num != null) {
                i2++;
                arrayList.add(new OverlayActionItem((String) entry.getKey(), num.intValue(), Boolean.TRUE.equals(entry.getValue()), i2));
            }
        }
        Activity activity = this.mActivity;
        new ReorderableSelectableDialog(activity, arrayList, d43.m4716(activity), true, false, false, getString(R.string.overlay_player_actions), new ReorderableSelectableDialog.Callback<OverlayActionItem>() { // from class: acr.browser.lightning.fragment.MediaSettingsFragment.1
            public AnonymousClass1() {
            }

            @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
            public void onCancel() {
            }

            @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
            public void onSave(List<OverlayActionItem> list) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (OverlayActionItem overlayActionItem : list) {
                    linkedHashMap2.put(overlayActionItem.key, Boolean.valueOf(overlayActionItem.isSelected()));
                }
                ox0 m45672 = d43.m4567(MediaSettingsFragment.this.mActivity);
                m45672.getClass();
                StringBuilder sb = new StringBuilder();
                boolean z2 = true;
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    String str4 = (String) entry2.getKey();
                    if (!TextUtils.isEmpty(str4)) {
                        if (!z2) {
                            sb.append(',');
                        }
                        if (!Boolean.TRUE.equals(entry2.getValue())) {
                            sb.append("!");
                        }
                        sb.append(str4);
                        z2 = false;
                    }
                }
                m45672.f11157 = sb.toString();
                m45672.f11233 = null;
                m45672.m7916();
                d43.m4566(d43.f4112).m7590("overlay_player_actions", m45672.f11157);
                MediaSettingsFragment.this.updateOverlayActionsSummary();
            }
        }).show();
    }

    private void showOverlaySeekStepDialog() {
        int[] iArr = ox0.f10925;
        String[] strArr = new String[3];
        int i2 = 0;
        for (int i3 = 0; i3 < 3; i3++) {
            strArr[i3] = getString(R.string.overlay_seek_step_seconds, Integer.valueOf(iArr[i3]));
            if (iArr[i3] == d43.m4567(this.mActivity).f10946) {
                i2 = i3;
            }
        }
        new ei1(this.mActivity).title(R.string.overlay_seek_step).items(strArr).itemsCallbackSingleChoice(i2, new hu0(this, iArr, strArr)).show();
    }

    private void showOverlayToolbarPositionDialog(int i2) {
        Preference preference;
        int i3;
        ox0 m4567 = d43.m4567(this.mActivity);
        int m7831 = ox0.m7831(i2 == 2 ? m4567.f10996 : m4567.f10994);
        int i4 = m7831 != 1 ? m7831 != 2 ? m7831 != 3 ? 0 : 3 : 2 : 1;
        CharSequence[] charSequenceArr = {getString(R.string.top), getString(R.string.left), getString(R.string.right), getString(R.string.bottom)};
        int[] iArr = {0, 1, 2, 3};
        if (i2 == 2) {
            preference = this.overlayToolbarPositionLandscape;
            i3 = R.string.overlay_toolbar_position_landscape;
        } else {
            preference = this.overlayToolbarPositionPortrait;
            i3 = R.string.overlay_toolbar_position_portrait;
        }
        new ei1(this.mActivity).title(i3).items(charSequenceArr).itemsCallbackSingleChoice(i4, new zj1(this, iArr, m4567, i2, preference)).positiveText(getString(R.string.action_ok)).show();
    }

    private void showPersistSettingsDialog() {
        Set m7920 = d43.m4567(this.mActivity).m7920();
        String[] strArr = new String[OVERLAY_PERSIST_KEYS.length];
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            String[] strArr2 = OVERLAY_PERSIST_KEYS;
            if (i2 >= strArr2.length) {
                break;
            }
            strArr[i2] = this.mActivity.getString(OVERLAY_PERSIST_LABEL_RES_IDS[i2]);
            if (((TreeSet) m7920).contains(strArr2[i2])) {
                arrayList.add(Integer.valueOf(i2));
            }
            i2++;
        }
        new ei1(this.mActivity).title(R.string.overlay_player_persist_settings).items(strArr).itemsCallbackMultiChoice(arrayList.isEmpty() ? null : (Integer[]) arrayList.toArray(new Integer[0]), new hb1(25)).positiveText(R.string.action_save).negativeText(R.string.action_cancel).onPositive(new le1(this, 6)).show();
    }

    private void showSubtitleColorPicker(int i2, int i3, int i4, SubtitleColorCallback subtitleColorCallback) {
        as m3822 = bs.m3822();
        m3822.f2822 = i2;
        m3822.f2823 = true;
        m3822.f2826 = getString(R.string.reset);
        m3822.f2824 = i3;
        bs m3546 = m3822.m3546();
        m3546.f3389 = new cs() { // from class: acr.browser.lightning.fragment.MediaSettingsFragment.2
            final /* synthetic */ SubtitleColorCallback val$callback;
            final /* synthetic */ int val$defaultColor;

            public AnonymousClass2(SubtitleColorCallback subtitleColorCallback2, int i42) {
                r2 = subtitleColorCallback2;
                r3 = i42;
            }

            @Override // i.cs
            public void onColorSelected(int i22, int i32) {
                r2.onColorSelected(i32);
            }

            @Override // i.cs
            public void onDialogCancelClicked(int i22) {
                r2.onColorSelected(r3);
            }

            @Override // i.cs
            public void onDialogDismissed(int i22) {
            }
        };
        m3546.show(this.mActivity.getFragmentManager(), UUID.randomUUID().toString());
    }

    private void showSubtitleDisplaySettingsDialog() {
        ox0 m4567 = d43.m4567(this.mActivity);
        final int i2 = 0;
        View inflate = LayoutInflater.from(this.mActivity).inflate(R.layout.dialog_overlay_subtitle_display_settings, (ViewGroup) null, false);
        final TextView textView = (TextView) inflate.findViewById(R.id.subtitle_text_color_value);
        final TextView textView2 = (TextView) inflate.findViewById(R.id.subtitle_background_color_value);
        EditText editText = (EditText) inflate.findViewById(R.id.subtitle_text_size);
        EditText editText2 = (EditText) inflate.findViewById(R.id.subtitle_bottom_padding);
        EditText editText3 = (EditText) inflate.findViewById(R.id.subtitle_horizontal_padding);
        EditText editText4 = (EditText) inflate.findViewById(R.id.subtitle_vertical_padding);
        editText.setHint(getString(R.string.overlay_subtitle_text_size_hint, 10, 600));
        editText2.setHint(getString(R.string.overlay_subtitle_bottom_padding_hint, 0, 90));
        editText3.setHint(getString(R.string.overlay_subtitle_padding_hint, 0, 100));
        editText4.setHint(getString(R.string.overlay_subtitle_padding_hint, 0, 100));
        final int[] iArr = {m4567.f10960};
        final int[] iArr2 = {m4567.f10967};
        setSubtitleColorValue(textView, iArr[0]);
        setSubtitleColorValue(textView2, iArr2[0]);
        editText.setText(String.valueOf(m4567.f10974));
        editText2.setText(String.valueOf(m4567.f10981));
        editText3.setText(String.valueOf(m4567.f10989));
        editText4.setText(String.valueOf(m4567.f10993));
        inflate.findViewById(R.id.subtitle_text_color_select).setOnClickListener(new View.OnClickListener(this) { // from class: i.yj1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ MediaSettingsFragment f16777;

            {
                this.f16777 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                TextView textView3 = textView;
                int[] iArr3 = iArr;
                MediaSettingsFragment mediaSettingsFragment = this.f16777;
                if (i3 != 0) {
                    mediaSettingsFragment.lambda$showSubtitleDisplaySettingsDialog$6(iArr3, textView3, view);
                } else {
                    mediaSettingsFragment.lambda$showSubtitleDisplaySettingsDialog$4(iArr3, textView3, view);
                }
            }
        });
        final int i3 = 1;
        inflate.findViewById(R.id.subtitle_background_color_select).setOnClickListener(new View.OnClickListener(this) { // from class: i.yj1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ MediaSettingsFragment f16777;

            {
                this.f16777 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                TextView textView3 = textView2;
                int[] iArr3 = iArr2;
                MediaSettingsFragment mediaSettingsFragment = this.f16777;
                if (i32 != 0) {
                    mediaSettingsFragment.lambda$showSubtitleDisplaySettingsDialog$6(iArr3, textView3, view);
                } else {
                    mediaSettingsFragment.lambda$showSubtitleDisplaySettingsDialog$4(iArr3, textView3, view);
                }
            }
        });
        new ei1(this.mActivity).title(R.string.overlay_subtitle_display_settings).customView(inflate, true).autoDismiss(false).positiveText(R.string.action_save).negativeText(R.string.action_cancel).neutralText(R.string.reset).onNegative(new hb1(24)).onNeutral(new vk(this, iArr, iArr2, textView, textView2, editText, editText2, editText3, editText4)).onPositive(new a50(this, m4567, iArr, iArr2, editText, editText2, editText3, editText4)).show();
    }

    private boolean supportsPictureInPicture() {
        return true;
    }

    private void updateMediaPlaybackOnMinimizeSummary() {
        if (this.mediaPlaybackOnMinimize != null) {
            int effectiveMediaPlaybackOnMinimizeValue = getEffectiveMediaPlaybackOnMinimizeValue(d43.m4567(this.mActivity).f10941);
            this.mediaPlaybackOnMinimize.setSummary(getString(1 == effectiveMediaPlaybackOnMinimizeValue ? R.string.media_playback_on_minimize_pip : 2 == effectiveMediaPlaybackOnMinimizeValue ? R.string.media_playback_on_minimize_pip_video_bgplay_audio : 3 == effectiveMediaPlaybackOnMinimizeValue ? R.string.action_background_play : R.string.none));
        }
    }

    public void updateOverlayActionsSummary() {
        if (this.overlayPlayerActions != null) {
            this.overlayPlayerActions.setSummary(getString(R.string.x_of_y_visible, Integer.valueOf(((HashSet) d43.m4567(this.mActivity).m7916()).size()), Integer.valueOf(OVERLAY_ACTION_KEYS.size())));
        }
    }

    private void updateOverlayAutoHideDelaySecondsSummary() {
        EEditTextPreference eEditTextPreference = this.overlayAutoHideDelaySeconds;
        if (eEditTextPreference != null) {
            eEditTextPreference.setSummary(getString(R.string.overlay_auto_hide_delay_seconds_summary, Integer.valueOf(d43.m4567(this.mActivity).f10945)));
        }
    }

    private void updateOverlayGestureTopAreaPercentageSummary() {
        EEditTextPreference eEditTextPreference = this.overlayGestureTopAreaPercentage;
        if (eEditTextPreference != null) {
            eEditTextPreference.setSummary(getString(R.string.overlay_gesture_top_area_percentage_summary, Integer.valueOf(d43.m4567(this.mActivity).f10953)));
        }
    }

    private void updateOverlayPersistSummary() {
        if (this.overlayPersistSettings != null) {
            this.overlayPersistSettings.setSummary(getString(R.string.x_of_y_persisted, Integer.valueOf(((TreeSet) d43.m4567(this.mActivity).m7920()).size()), Integer.valueOf(OVERLAY_PERSIST_KEYS.length)));
        }
    }

    private void updateOverlayToolbarPositionSummary(Preference preference, int i2) {
        if (preference != null) {
            ox0 m4567 = d43.m4567(this.mActivity);
            preference.setSummary(getOverlayToolbarPositionLabel(i2 == 2 ? m4567.f10996 : m4567.f10994));
        }
    }

    private void updateSubtitleDisplaySettingsSummary() {
        if (this.subtitleDisplaySettings != null) {
            ox0 m4567 = d43.m4567(this.mActivity);
            this.subtitleDisplaySettings.setSummary(getString(R.string.overlay_subtitle_display_summary, Integer.valueOf(m4567.f10974), Integer.valueOf(m4567.f10981)));
        }
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment
    public String getTAG() {
        return MediaSettingsFragment.class.getName();
    }

    @Override // acr.browser.lightning.fragment.LightningPreferenceFragment, android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addPreferencesFromResource(R.xml.preference_media);
        this.mActivity = getActivity();
        initPrefs();
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        if (obj == null) {
            return true;
        }
        boolean equals = obj instanceof Boolean ? Boolean.TRUE.equals(obj) : false;
        String key = preference.getKey();
        key.getClass();
        char c = 65535;
        switch (key.hashCode()) {
            case -893517548:
                if (key.equals("overlay_toolbar_labels_enabled")) {
                    c = 0;
                    break;
                }
                break;
            case -873805162:
                if (key.equals("overlay_toolbar_single_line_scroll_enabled")) {
                    c = 1;
                    break;
                }
                break;
            case -841070314:
                if (key.equals(PLAY_VIDEO_LANDSCAPE_MODE)) {
                    c = 2;
                    break;
                }
                break;
            case -681182937:
                if (key.equals("overlay_auto_hide_delay_seconds")) {
                    c = 3;
                    break;
                }
                break;
            case -200181179:
                if (key.equals("overlay_buffering_indicator_enabled")) {
                    c = 4;
                    break;
                }
                break;
            case 96663072:
                if (key.equals("enovp")) {
                    c = 5;
                    break;
                }
                break;
            case 315522880:
                if (key.equals("maintain_pip_aspect_ratio")) {
                    c = 6;
                    break;
                }
                break;
            case 505413127:
                if (key.equals("media_playback_on_screen_lock")) {
                    c = 7;
                    break;
                }
                break;
            case 1028534077:
                if (key.equals("overlay_gesture_top_area_percentage")) {
                    c = '\b';
                    break;
                }
                break;
            case 1411318442:
                if (key.equals("overlay_long_press_seek_enabled")) {
                    c = '\t';
                    break;
                }
                break;
            case 1504411074:
                if (key.equals("match_video_refresh_rate")) {
                    c = '\n';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                d43.m4567(getActivity()).f11097 = equals;
                return true;
            case 1:
                d43.m4567(getActivity()).f11021 = equals;
                return true;
            case 2:
                d43.m4567(getActivity()).f11215 = equals;
                return true;
            case 3:
                ox0 m4567 = d43.m4567(getActivity());
                int m4499 = d43.m4499(3, obj.toString());
                m4567.getClass();
                m4567.f10945 = Math.max(m4499, 1);
                EEditTextPreference eEditTextPreference = this.overlayAutoHideDelaySeconds;
                if (eEditTextPreference != null) {
                    eEditTextPreference.setText(String.valueOf(d43.m4567(getActivity()).f10945));
                }
                updateOverlayAutoHideDelaySecondsSummary();
                break;
            case 4:
                d43.m4567(getActivity()).f11119 = equals;
                return true;
            case 5:
                d43.m4567(getActivity()).f10944 = equals;
                return true;
            case 6:
                d43.m4567(getActivity()).f11216 = equals;
                return true;
            case 7:
                d43.m4567(getActivity()).f10942 = equals;
                return true;
            case '\b':
                ox0 m45672 = d43.m4567(getActivity());
                int m44992 = d43.m4499(60, obj.toString());
                m45672.getClass();
                m45672.f10953 = Math.min(Math.max(m44992, 1), 100);
                EEditTextPreference eEditTextPreference2 = this.overlayGestureTopAreaPercentage;
                if (eEditTextPreference2 != null) {
                    eEditTextPreference2.setText(String.valueOf(d43.m4567(getActivity()).f10953));
                }
                updateOverlayGestureTopAreaPercentageSummary();
                break;
            case '\t':
                d43.m4567(getActivity()).f11138 = equals;
                return true;
            case '\n':
                d43.m4567(getActivity()).f10943 = equals;
                return true;
        }
        return false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x0062. Please report as an issue. */
    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        String key = preference.getKey();
        key.getClass();
        char c = 65535;
        switch (key.hashCode()) {
            case -1744418243:
                if (key.equals("overlay_persist_settings")) {
                    c = 0;
                    break;
                }
                break;
            case -1716873474:
                if (key.equals("overlay_toolbar_position_portrait")) {
                    c = 1;
                    break;
                }
                break;
            case -1453259708:
                if (key.equals("overlay_seek_step_seconds")) {
                    c = 2;
                    break;
                }
                break;
            case -1385266248:
                if (key.equals("overlay_toolbar_position_landscape")) {
                    c = 3;
                    break;
                }
                break;
            case -767661353:
                if (key.equals(OVERLAY_GESTURE_GUIDE)) {
                    c = 4;
                    break;
                }
                break;
            case -451890920:
                if (key.equals("overlay_subtitle_display_settings")) {
                    c = 5;
                    break;
                }
                break;
            case -118023826:
                if (key.equals("overlay_player_actions")) {
                    c = 6;
                    break;
                }
                break;
            case 220515412:
                if (key.equals("mpbonmin")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                showPersistSettingsDialog();
                return true;
            case 1:
                showOverlayToolbarPositionDialog(1);
                return true;
            case 2:
                showOverlaySeekStepDialog();
                return true;
            case 3:
                showOverlayToolbarPositionDialog(2);
                return true;
            case 4:
                ox0 m4567 = d43.m4567(this.mActivity);
                new ei1(this.mActivity).title(R.string.overlay_gesture_guide).content(getString(R.string.overlay_gesture_guide_body, Integer.valueOf(m4567.f10953), Integer.valueOf(m4567.f10946))).positiveText(R.string.action_ok).show();
                return true;
            case 5:
                showSubtitleDisplaySettingsDialog();
                return true;
            case 6:
                showOverlayActionsDialog();
                return true;
            case 7:
                mediaPlaybackOnMinimizeDialog();
                return true;
            default:
                return false;
        }
    }
}
