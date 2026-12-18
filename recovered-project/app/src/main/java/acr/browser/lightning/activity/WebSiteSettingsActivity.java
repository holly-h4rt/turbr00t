package acr.browser.lightning.activity;

import acr.browser.lightning.activity.WebSiteSettingsActivity;
import acr.browser.lightning.view.ESearchView;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.b5;
import i.bb1;
import i.c53;
import i.d43;
import i.du2;
import i.ei1;
import i.hi1;
import i.ht2;
import i.le1;
import i.m30;
import i.mi1;
import i.n9;
import i.nr2;
import i.p7;
import i.rz0;
import i.vs1;
import i.xh1;
import i.zw1;
import idm.internet.download.manager.MyTextView;
import idm.internet.download.manager.MyToolbar;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class WebSiteSettingsActivity extends MyAppCompatActivity {
    private static final int CUSTOM_ADDITIONAL_RESOURCE_SNIFFER_VALUE = 2;
    private static final int CUSTOM_BOTTOM_MARGIN_VALUE = 1;
    private static final int CUSTOM_TEXT_SIZE_VALUE = 1;
    private static final int CUSTOM_USERAGENT_VALUE = 3;
    private static final int VIEW_ALL = 1;
    private SettingAdapter adapter;
    private final AtomicBoolean dirty = new AtomicBoolean(false);
    private final Set<Integer> highlightSettingsIds = new HashSet();
    private final Set<Integer> highlightSettingsIdsCopy = new HashSet();
    private String lastSearchString;
    private MyTextView noRecord;
    private boolean saving;
    private MyToolbar toolbar;
    private CheckBox use4Subdomain;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class Data {
        Pair<Integer, du2> customValue;
        CharSequence dialogNotes;
        int id;
        CharSequence[] optionTexts;
        int[] options;
        CharSequence title;
        CharSequence titleEnglish;
        int value;

        public Data(WebSiteSettingsActivity webSiteSettingsActivity, int i2, int i3, int i4) {
            this(i2, webSiteSettingsActivity.getString(i3), webSiteSettingsActivity.getApplicationContext().getString(i3), new int[]{-1, 1, 0}, new CharSequence[]{webSiteSettingsActivity.getString(R.string.use_browser_setting), webSiteSettingsActivity.getString(R.string.action_yes), webSiteSettingsActivity.getString(R.string.action_no)}, i4, null);
        }

        public Data(WebSiteSettingsActivity webSiteSettingsActivity, int i2, int i3, int[] iArr, CharSequence[] charSequenceArr, int i4, Pair<Integer, du2> pair) {
            this(i2, webSiteSettingsActivity.getString(i3), webSiteSettingsActivity.getApplicationContext().getString(i3), iArr, charSequenceArr, i4, pair);
        }

        public Data(WebSiteSettingsActivity webSiteSettingsActivity, int i2, CharSequence charSequence, CharSequence charSequence2, int i3) {
            this(i2, charSequence, charSequence2, new int[]{-1, 1, 0}, new CharSequence[]{webSiteSettingsActivity.getString(R.string.use_browser_setting), webSiteSettingsActivity.getString(R.string.action_yes), webSiteSettingsActivity.getString(R.string.action_no)}, i3, null);
        }

        public Data(int i2, CharSequence charSequence, CharSequence charSequence2, int[] iArr, CharSequence[] charSequenceArr, int i3, Pair<Integer, du2> pair) {
            this.id = i2;
            this.title = charSequence;
            this.titleEnglish = charSequence2;
            this.options = iArr;
            this.optionTexts = charSequenceArr;
            this.value = i3;
            this.customValue = pair;
        }

        public int getSelectedIndex() {
            int i2 = 0;
            while (true) {
                int[] iArr = this.options;
                if (i2 >= iArr.length) {
                    return 0;
                }
                if (iArr[i2] == this.value) {
                    return i2;
                }
                i2++;
            }
        }

        public CharSequence getSelectedText() {
            Pair<Integer, du2> pair = this.customValue;
            return (pair == null || pair.getKey().intValue() != this.value) ? this.optionTexts[getSelectedIndex()] : (CharSequence) this.customValue.getValue().f4619;
        }

        public Data setDialogNotes(CharSequence charSequence) {
            this.dialogNotes = charSequence;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class SettingAdapter extends androidx.recyclerview.widget.m {
        private List<Data> originalValues;
        private WebsiteSettingsInfo settingsInfo;
        private final List<Data> values = new ArrayList(50);

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class ViewHolder extends androidx.recyclerview.widget.y {
            public TextView summary;
            public TextView title;

            public ViewHolder(View view) {
                super(view);
                this.title = (TextView) view.findViewById(R.id.title);
                this.summary = (TextView) view.findViewById(R.id.summary);
                this.itemView.setOnClickListener(new nr2(this, 9));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ boolean lambda$new$0(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
                return true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$10(EditText editText, EditText editText2, Data data, int i2, mi1 mi1Var, m30 m30Var) {
                String trim = editText.getText().toString().trim();
                Locale locale = Locale.ROOT;
                String lowerCase = trim.toLowerCase(locale);
                String lowerCase2 = editText2.getText().toString().trim().toLowerCase(locale);
                SettingAdapter.this.settingsInfo.setAdditionalResourceExtensions(lowerCase);
                SettingAdapter.this.settingsInfo.setAdditionalResourceContentTypes(lowerCase2);
                data.customValue.setValue(new du2(lowerCase, lowerCase2, SettingAdapter.this.settingsInfo.getAdditionalFileTypeAndContentTypeInSnifferStr(WebSiteSettingsActivity.this.getString(R.string.file_extension), WebSiteSettingsActivity.this.getString(R.string.content_type_mime_type), WebSiteSettingsActivity.this.getString(R.string.ignore), WebSiteSettingsActivity.this.getString(R.string.capture))));
                WebSiteSettingsActivity.this.adapter.notifyItemChanged(i2);
                mi1Var.dismiss();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void lambda$new$11(final Data data, final int i2, mi1 mi1Var, m30 m30Var) {
                ei1 onPositive;
                if (mi1Var.m7286() != -1) {
                    int i3 = 1;
                    int i4 = 2;
                    int i5 = 8;
                    if (data.id == 67 && data.options[mi1Var.m7286()] == 1) {
                        int bottomSheetBottomMargin = SettingAdapter.this.settingsInfo.getBottomSheetBottomMargin();
                        if (bottomSheetBottomMargin < 0) {
                            bottomSheetBottomMargin = d43.m4567(WebSiteSettingsActivity.this).f11387;
                        }
                        new ei1(WebSiteSettingsActivity.this).title(data.title).autoDismiss(false).canceledOnTouchOutside(false).inputType(2).input((CharSequence) "0", (CharSequence) String.valueOf(Math.max(0, bottomSheetBottomMargin)), false, (hi1) new c53(i5)).negativeText(R.string.action_cancel).positiveText(R.string.action_set).onNegative(new c53(11)).onPositive(new k1(this, data, i2, i3)).show();
                    } else if (data.id == 66 && data.options[mi1Var.m7286()] == 1) {
                        int textZoom = SettingAdapter.this.settingsInfo.getTextZoom();
                        if (textZoom < -1) {
                            textZoom = d43.m4567(WebSiteSettingsActivity.this).m7912();
                        }
                        idm.internet.download.manager.a.m10881(WebSiteSettingsActivity.this, textZoom, new n9() { // from class: acr.browser.lightning.activity.l1
                            @Override // i.n9
                            /* renamed from: ۦۖ۫ */
                            public final void mo1159(Object obj) {
                                WebSiteSettingsActivity.SettingAdapter.ViewHolder.this.lambda$new$5(data, i2, (Integer) obj);
                            }
                        });
                    } else {
                        WebSiteSettingsActivity.this.dirty.set(true);
                        data.value = data.options[mi1Var.m7286()];
                        switch (data.id) {
                            case 1:
                                SettingAdapter.this.settingsInfo.setAdblock(data.value);
                                break;
                            case 2:
                                SettingAdapter.this.settingsInfo.setJavascript(data.value);
                                break;
                            case 3:
                                SettingAdapter.this.settingsInfo.setOpenNewWindow(data.value);
                                break;
                            case 4:
                                SettingAdapter.this.settingsInfo.setAskOpenTab(data.value);
                                break;
                            case 5:
                                SettingAdapter.this.settingsInfo.setNewTabBackground(data.value);
                                break;
                            case 6:
                                SettingAdapter.this.settingsInfo.setUseragent(data.value);
                                Pair<Integer, du2> pair = data.customValue;
                                if (pair != null && pair.getKey().intValue() == data.value) {
                                    onPositive = new ei1(WebSiteSettingsActivity.this).canceledOnTouchOutside(false).title(R.string.title_user_agent).input((CharSequence) null, (CharSequence) data.customValue.getValue().f4618, new c53(12)).positiveText(R.string.action_ok).onPositive(new k1(this, data, i2, i4));
                                    onPositive.show();
                                    break;
                                }
                                break;
                            case 7:
                                SettingAdapter.this.settingsInfo.setDesktopMode(data.value);
                                break;
                            case 8:
                                SettingAdapter.this.settingsInfo.setPopupHandling(data.value);
                                break;
                            case 9:
                                SettingAdapter.this.settingsInfo.setDarkMode(data.value);
                                break;
                            case 10:
                                SettingAdapter.this.settingsInfo.setBlockImages(data.value);
                                break;
                            case 11:
                                SettingAdapter.this.settingsInfo.setIgnoreSSLErrors(data.value);
                                break;
                            case 12:
                                SettingAdapter.this.settingsInfo.setSaveData(data.value);
                                break;
                            case 13:
                                SettingAdapter.this.settingsInfo.setRemoveIdentifyingHeader(data.value);
                                break;
                            case 14:
                                SettingAdapter.this.settingsInfo.setDoNotTrack(data.value);
                                break;
                            case 15:
                                SettingAdapter.this.settingsInfo.setDrmHandling(data.value);
                                break;
                            case 16:
                                SettingAdapter.this.settingsInfo.setPlayVideoLandscapeMode(data.value);
                                break;
                            case 17:
                                SettingAdapter.this.settingsInfo.setForceZoom(data.value);
                                break;
                            case 18:
                                SettingAdapter.this.settingsInfo.setForceEnableText(data.value);
                                break;
                            case 19:
                                SettingAdapter.this.settingsInfo.setForceEnableContextMenu(data.value);
                                break;
                            case 20:
                                SettingAdapter.this.settingsInfo.setCaptureResources(data.value);
                                break;
                            case 21:
                                SettingAdapter.this.settingsInfo.setDisablePull2Refresh(data.value);
                                break;
                            case 22:
                                SettingAdapter.this.settingsInfo.setSkipDownloadEditorRowClick(data.value);
                                break;
                            case 23:
                                SettingAdapter.this.settingsInfo.setSkipDownloadEditorDownloadOptionClick(data.value);
                                break;
                            case 24:
                                SettingAdapter.this.settingsInfo.setWebsiteTitleAsFileName(data.value);
                                break;
                            case 25:
                                SettingAdapter.this.settingsInfo.setDownloadButtonAtBottom(data.value);
                                break;
                            case 26:
                                SettingAdapter.this.settingsInfo.setReturn2IDMButtonAtBottom(data.value);
                                break;
                            case 27:
                                SettingAdapter.this.settingsInfo.setAdditionalResourceSniffing(data.value);
                                Pair<Integer, du2> pair2 = data.customValue;
                                if (pair2 != null && pair2.getKey().intValue() == data.value) {
                                    View inflate = WebSiteSettingsActivity.this.getLayoutInflater().inflate(R.layout.dialog_additional_file_type_sniffer, (ViewGroup) null);
                                    inflate.findViewById(R.id.disable).setVisibility(8);
                                    EditText editText = (EditText) inflate.findViewById(R.id.file_extension);
                                    EditText editText2 = (EditText) inflate.findViewById(R.id.content_type);
                                    ((TextView) inflate.findViewById(R.id.note_ignore_custom_type)).setTextColor(d43.m4483(WebSiteSettingsActivity.this));
                                    editText.setHint(TextUtils.concat(WebSiteSettingsActivity.this.getString(R.string.sniffer_extension_note), "\n", WebSiteSettingsActivity.this.getString(R.string.custom_sniffer_ignore_extension)));
                                    editText2.setHint(TextUtils.concat(WebSiteSettingsActivity.this.getString(R.string.sniffer_content_type_note), "\n", WebSiteSettingsActivity.this.getString(R.string.custom_sniffer_ignore_content_type)));
                                    editText.setText((CharSequence) data.customValue.getValue().f4618);
                                    editText2.setText((CharSequence) data.customValue.getValue().f4617);
                                    onPositive = new ei1(WebSiteSettingsActivity.this).autoDismiss(false).canceledOnTouchOutside(false).title(R.string.capture_additional_file_type_sniffer).customView(inflate, false).neutralText(R.string.clear).negativeText(R.string.action_cancel).positiveText(R.string.action_save).onNeutral(new b5(editText, editText2, i3)).onNegative(new c53(13)).onPositive(new d1(this, editText, editText2, data, i2));
                                    onPositive.show();
                                    break;
                                }
                                break;
                            case 28:
                                SettingAdapter.this.settingsInfo.setAllowOpenExternalApp(data.value);
                                break;
                            case 29:
                                SettingAdapter.this.settingsInfo.setDisableAutomaticSubtitleCaptureInBrowser(data.value);
                                break;
                            case 30:
                                SettingAdapter.this.settingsInfo.setExtractLinksFromHtmlPageDisabled(data.value);
                                break;
                            case 31:
                                SettingAdapter.this.settingsInfo.setCosmeticFiltersEnabled(data.value);
                                break;
                            case 33:
                                SettingAdapter.this.settingsInfo.setGenericCosmeticFiltersEnabled(data.value);
                                break;
                            case 34:
                                SettingAdapter.this.settingsInfo.setUseWideViewportEnabled(data.value);
                                break;
                            case 35:
                                SettingAdapter.this.settingsInfo.setOverviewModeEnabled(data.value);
                                break;
                            case 36:
                                SettingAdapter.this.settingsInfo.setDisableDarkModeInPreviewDialog(data.value);
                                break;
                            case 37:
                                SettingAdapter.this.settingsInfo.setShowPageTitleInCapturedList(data.value);
                                break;
                            case 38:
                                SettingAdapter.this.settingsInfo.setPreviewOpenAllowed(data.value);
                                break;
                            case 39:
                                SettingAdapter.this.settingsInfo.setBlockThirdPartyCookiesEnabled(data.value);
                                break;
                            case 40:
                                SettingAdapter.this.settingsInfo.setSkipDownloadEditorOnBrowserDownload(data.value);
                                break;
                            case 41:
                                SettingAdapter.this.settingsInfo.setCameraAccess(false, data.value);
                                break;
                            case 42:
                                SettingAdapter.this.settingsInfo.setMicrophoneAccess(false, data.value);
                                break;
                            case 43:
                                SettingAdapter.this.settingsInfo.setLocationAccess(false, data.value);
                                break;
                            case 44:
                                SettingAdapter.this.settingsInfo.setCameraAccess(true, data.value);
                                break;
                            case 45:
                                SettingAdapter.this.settingsInfo.setMicrophoneAccess(true, data.value);
                                break;
                            case 46:
                                SettingAdapter.this.settingsInfo.setLocationAccess(true, data.value);
                                break;
                            case 47:
                                SettingAdapter.this.settingsInfo.setSkipDownloadEditorOnBrowserDownloadImageOption(data.value);
                                break;
                            case 48:
                                SettingAdapter.this.settingsInfo.setUseFileNameReturnedFromServerForImageDownload(data.value);
                                break;
                            case 49:
                                SettingAdapter.this.settingsInfo.setEnableDownloadButtonInSocialMediaPostsIfSupported(data.value);
                                break;
                            case 50:
                                SettingAdapter.this.settingsInfo.setBlockWebsite(data.value);
                                break;
                            case 52:
                                SettingAdapter.this.settingsInfo.setPageTranslation(data.value);
                                break;
                            case 53:
                                SettingAdapter.this.settingsInfo.setOverlayVideoPlayer(data.value);
                                break;
                            case 54:
                                SettingAdapter.this.settingsInfo.setMediaPlaybackOnMinimize(data.value);
                                break;
                            case 55:
                                SettingAdapter.this.settingsInfo.setOverlayToolbarPosition(data.value);
                                break;
                            case 57:
                                SettingAdapter.this.settingsInfo.setPasswordManagerEnabled(data.value);
                                break;
                            case 59:
                                SettingAdapter.this.settingsInfo.setBlockWebRTCLeak(data.value);
                                break;
                            case 61:
                                SettingAdapter.this.settingsInfo.setMaintainPipAspectRatio(data.value);
                                break;
                            case 62:
                                SettingAdapter.this.settingsInfo.setPasswordSaveUpdatePromptEnabled(data.value);
                                break;
                            case 63:
                                SettingAdapter.this.settingsInfo.setMediaPlaybackOnScreenLock(data.value);
                                break;
                            case 64:
                                SettingAdapter.this.settingsInfo.setSkipAdblockerScriptletsInCloudflareFrames(data.value);
                                break;
                            case 65:
                                SettingAdapter.this.settingsInfo.setMatchVideoRefreshRate(data.value);
                                break;
                            case 66:
                                SettingAdapter.this.settingsInfo.setTextZoom(data.value);
                                break;
                            case 67:
                                SettingAdapter.this.settingsInfo.setBottomSheetBottomMargin(data.value);
                                break;
                            case 68:
                                SettingAdapter.this.settingsInfo.setOverlayLongPressSeek(data.value);
                                break;
                        }
                        WebSiteSettingsActivity.this.adapter.notifyItemChanged(i2);
                    }
                }
                mi1Var.dismiss();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$12(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    Data data = (Data) SettingAdapter.this.values.get(adapterPosition);
                    new ei1(WebSiteSettingsActivity.this).autoDismiss(false).canceledOnTouchOutside(false).title(data.title).items(data.optionTexts).content(data.dialogNotes).itemsCallbackSingleChoice(data.getSelectedIndex(), new c53(9)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).onNegative(new c53(10)).onPositive(new k1(this, data, adapterPosition, 0)).show();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$new$2(mi1 mi1Var, CharSequence charSequence) {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void lambda$new$4(Data data, int i2, mi1 mi1Var, m30 m30Var) {
                int m4499 = d43.m4499(-1, mi1Var.f9660.getText());
                if (m4499 < 0) {
                    mi1Var.f9660.setError(WebSiteSettingsActivity.this.getString(R.string.invalid_number));
                    return;
                }
                SettingAdapter.this.settingsInfo.setBottomSheetBottomMargin(m4499);
                data.value = 1;
                data.customValue.setValue(new du2(null, null, WebSiteSettingsActivity.this.getString(R.string.value_x_dp, Integer.valueOf(m4499))));
                WebSiteSettingsActivity.this.dirty.set(true);
                WebSiteSettingsActivity.this.adapter.notifyItemChanged(i2);
                mi1Var.dismiss();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$5(Data data, int i2, Integer num) {
                SettingAdapter.this.settingsInfo.setTextZoom(num.intValue());
                data.value = num.intValue() > 0 ? 1 : num.intValue();
                data.customValue.setValue(new du2(null, null, SettingAdapter.this.settingsInfo.getTextZoom() + "%"));
                WebSiteSettingsActivity.this.dirty.set(true);
                WebSiteSettingsActivity.this.adapter.notifyItemChanged(i2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$new$6(mi1 mi1Var, CharSequence charSequence) {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void lambda$new$7(Data data, int i2, mi1 mi1Var, m30 m30Var) {
                MaterialEditText materialEditText = mi1Var.f9660;
                if (materialEditText != null) {
                    String m9734 = materialEditText.getText() == null ? null : vs1.m9734(mi1Var.f9660);
                    data.customValue.setValue(new du2(m9734, null, m9734));
                    SettingAdapter.this.settingsInfo.setUseragentText(m9734);
                    WebSiteSettingsActivity.this.adapter.notifyItemChanged(i2);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$new$8(EditText editText, EditText editText2, mi1 mi1Var, m30 m30Var) {
                editText.setText("");
                editText2.setText("");
            }
        }

        public SettingAdapter(WebsiteSettingsInfo websiteSettingsInfo) {
            this.settingsInfo = websiteSettingsInfo;
            init();
        }

        private Data createMediaPlaybackOnMinimizeData() {
            Data data = new Data(WebSiteSettingsActivity.this, 54, R.string.media_playback_on_minimize, getMediaPlaybackOnMinimizeOptions(), getMediaPlaybackOnMinimizeOptionTexts(), getMediaPlaybackOnMinimizeDisplayValue(this.settingsInfo.getMediaPlaybackOnMinimize()), null);
            if (supportsPictureInPicture()) {
                data.setDialogNotes(WebSiteSettingsActivity.this.getString(R.string.media_playback_on_minimize_pip_note));
            }
            return data;
        }

        private int getMediaPlaybackOnMinimizeDisplayValue(int i2) {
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

        private CharSequence[] getMediaPlaybackOnMinimizeOptionTexts() {
            boolean supportsPictureInPicture = supportsPictureInPicture();
            WebSiteSettingsActivity webSiteSettingsActivity = WebSiteSettingsActivity.this;
            return supportsPictureInPicture ? new CharSequence[]{webSiteSettingsActivity.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.none), WebSiteSettingsActivity.this.getString(R.string.media_playback_on_minimize_pip), WebSiteSettingsActivity.this.getString(R.string.media_playback_on_minimize_pip_video_bgplay_audio), WebSiteSettingsActivity.this.getString(R.string.action_background_play)} : new CharSequence[]{webSiteSettingsActivity.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.none), WebSiteSettingsActivity.this.getString(R.string.action_background_play)};
        }

        private int[] getMediaPlaybackOnMinimizeOptions() {
            return supportsPictureInPicture() ? new int[]{-1, 0, 1, 2, 3} : new int[]{-1, 0, 3};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void init() {
            List<Data> list = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity = WebSiteSettingsActivity.this;
            list.add(new Data(webSiteSettingsActivity, 62, R.string.pm_show_save_update_prompt, new int[]{1, 0}, new CharSequence[]{webSiteSettingsActivity.getString(R.string.action_yes), WebSiteSettingsActivity.this.getString(R.string.action_no)}, this.settingsInfo.getPasswordSaveUpdatePromptEnabled(), null));
            this.values.add(new Data(WebSiteSettingsActivity.this, 1, R.string.block_ads, this.settingsInfo.getAdblock()));
            List<Data> list2 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity2 = WebSiteSettingsActivity.this;
            list2.add(new Data(webSiteSettingsActivity2, 50, R.string.block_website, new int[]{-1, 1, 0}, new CharSequence[]{webSiteSettingsActivity2.getString(R.string.agent_default), WebSiteSettingsActivity.this.getString(R.string.action_yes), WebSiteSettingsActivity.this.getString(R.string.action_no)}, this.settingsInfo.getBlockWebsite(), null));
            List<Data> list3 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity3 = WebSiteSettingsActivity.this;
            list3.add(new Data(41, TextUtils.concat(webSiteSettingsActivity3.getString(R.string.camera_access), " (", d43.m4327(WebSiteSettingsActivity.this.getString(R.string.normal_browser)), ")"), TextUtils.concat(WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.camera_access), " (", d43.m4327(WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.normal_browser)), ")"), new int[]{-1, 1, 2, 0}, new CharSequence[]{WebSiteSettingsActivity.this.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.always_ask), WebSiteSettingsActivity.this.getString(R.string.action_allow), WebSiteSettingsActivity.this.getString(R.string.action_block)}, this.settingsInfo.getCameraAccess(false), null));
            List<Data> list4 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity4 = WebSiteSettingsActivity.this;
            list4.add(new Data(42, TextUtils.concat(webSiteSettingsActivity4.getString(R.string.microphone_access), " (", d43.m4327(WebSiteSettingsActivity.this.getString(R.string.normal_browser)), ")"), TextUtils.concat(WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.microphone_access), " (", d43.m4327(WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.normal_browser)), ")"), new int[]{-1, 1, 2, 0}, new CharSequence[]{WebSiteSettingsActivity.this.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.always_ask), WebSiteSettingsActivity.this.getString(R.string.action_allow), WebSiteSettingsActivity.this.getString(R.string.action_block)}, this.settingsInfo.getMicrophoneAccess(false), null));
            List<Data> list5 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity5 = WebSiteSettingsActivity.this;
            list5.add(new Data(43, TextUtils.concat(webSiteSettingsActivity5.getString(R.string.location), " (", d43.m4327(WebSiteSettingsActivity.this.getString(R.string.normal_browser)), ")"), TextUtils.concat(WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.location), " (", d43.m4327(WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.normal_browser)), ")"), new int[]{-1, 1, 2, 0}, new CharSequence[]{WebSiteSettingsActivity.this.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.always_ask), WebSiteSettingsActivity.this.getString(R.string.action_allow), WebSiteSettingsActivity.this.getString(R.string.action_block)}, this.settingsInfo.getLocationAccess(false), null));
            List<Data> list6 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity6 = WebSiteSettingsActivity.this;
            list6.add(new Data(44, TextUtils.concat(webSiteSettingsActivity6.getString(R.string.camera_access), " (", d43.m4327(WebSiteSettingsActivity.this.getString(R.string.incognito_browser)), ")"), TextUtils.concat(WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.camera_access), " (", d43.m4327(WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.incognito_browser)), ")"), new int[]{-1, 1, 2, 0}, new CharSequence[]{WebSiteSettingsActivity.this.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.always_ask), WebSiteSettingsActivity.this.getString(R.string.action_allow), WebSiteSettingsActivity.this.getString(R.string.action_block)}, this.settingsInfo.getCameraAccess(true), null));
            List<Data> list7 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity7 = WebSiteSettingsActivity.this;
            list7.add(new Data(45, TextUtils.concat(webSiteSettingsActivity7.getString(R.string.microphone_access), " (", d43.m4327(WebSiteSettingsActivity.this.getString(R.string.incognito_browser)), ")"), TextUtils.concat(WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.microphone_access), " (", d43.m4327(WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.incognito_browser)), ")"), new int[]{-1, 1, 2, 0}, new CharSequence[]{WebSiteSettingsActivity.this.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.always_ask), WebSiteSettingsActivity.this.getString(R.string.action_allow), WebSiteSettingsActivity.this.getString(R.string.action_block)}, this.settingsInfo.getMicrophoneAccess(true), null));
            List<Data> list8 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity8 = WebSiteSettingsActivity.this;
            list8.add(new Data(46, TextUtils.concat(webSiteSettingsActivity8.getString(R.string.location), " (", d43.m4327(WebSiteSettingsActivity.this.getString(R.string.incognito_browser)), ")"), TextUtils.concat(WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.location), " (", d43.m4327(WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.incognito_browser)), ")"), new int[]{-1, 1, 2, 0}, new CharSequence[]{WebSiteSettingsActivity.this.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.always_ask), WebSiteSettingsActivity.this.getString(R.string.action_allow), WebSiteSettingsActivity.this.getString(R.string.action_block)}, this.settingsInfo.getLocationAccess(true), null));
            this.values.add(new Data(WebSiteSettingsActivity.this, 2, R.string.java, this.settingsInfo.getJavascript()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 3, R.string.window, this.settingsInfo.getOpenNewWindow()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 4, R.string.ask_new_tabs_open_title, this.settingsInfo.getAskOpenTab()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 5, R.string.open_new_tabs_background, this.settingsInfo.getNewTabBackground()));
            List<Data> list9 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity9 = WebSiteSettingsActivity.this;
            list9.add(new Data(webSiteSettingsActivity9, 28, R.string.allow_website_open_external_app, new int[]{-1, 1, 0}, new CharSequence[]{webSiteSettingsActivity9.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.action_allow), WebSiteSettingsActivity.this.getString(R.string.action_block)}, this.settingsInfo.getAllowOpenExternalApp(), null));
            this.values.add(new Data(WebSiteSettingsActivity.this, 38, R.string.allow_website_open_preview_dialog, this.settingsInfo.getPreviewOpenAllowed()));
            List<Data> list10 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity10 = WebSiteSettingsActivity.this;
            list10.add(new Data(webSiteSettingsActivity10, 6, R.string.title_user_agent, new int[]{-1, 0, 1, 2, 3}, new CharSequence[]{webSiteSettingsActivity10.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.agent_default), WebSiteSettingsActivity.this.getString(R.string.agent_desktop), WebSiteSettingsActivity.this.getString(R.string.agent_mobile), WebSiteSettingsActivity.this.getString(R.string.agent_custom)}, this.settingsInfo.getUseragent(), new Pair(3, new du2(this.settingsInfo.getUseragentText(), null, this.settingsInfo.getUseragentText()))));
            this.values.add(new Data(WebSiteSettingsActivity.this, 7, R.string.request_desktop_site, this.settingsInfo.getDesktopMode()));
            List<Data> list11 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity11 = WebSiteSettingsActivity.this;
            list11.add(new Data(webSiteSettingsActivity11, 8, R.string.popup_handling, new int[]{-1, 0, 1, 2, 3, 4, 5}, new CharSequence[]{webSiteSettingsActivity11.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.agent_default), WebSiteSettingsActivity.this.getString(R.string.popup_blocker_option_1), WebSiteSettingsActivity.this.getString(R.string.popup_blocker_option_2), WebSiteSettingsActivity.this.getString(R.string.popup_blocker_option_3), WebSiteSettingsActivity.this.getString(R.string.popup_blocker_option_4), WebSiteSettingsActivity.this.getString(R.string.popup_blocker_option_5)}, this.settingsInfo.getPopupHandling(), null));
            int bottomSheetBottomMargin = this.settingsInfo.getBottomSheetBottomMargin();
            List<Data> list12 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity12 = WebSiteSettingsActivity.this;
            list12.add(new Data(webSiteSettingsActivity12, 67, R.string.set_bottom_margin_dp, new int[]{-1, 1}, new CharSequence[]{webSiteSettingsActivity12.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.agent_custom)}, bottomSheetBottomMargin >= 0 ? 1 : -1, new Pair(1, new du2(null, null, WebSiteSettingsActivity.this.getString(R.string.value_x_dp, Integer.valueOf(Math.max(0, bottomSheetBottomMargin)))))));
            if (rz0.m9014("FORCE_DARK")) {
                this.values.add(new Data(WebSiteSettingsActivity.this, 9, R.string.webview_dark_mode, this.settingsInfo.getDarkMode()));
                this.values.add(new Data(WebSiteSettingsActivity.this, 36, R.string.disable_dark_mode_preview_dialog, this.settingsInfo.getDisableDarkModeInPreviewDialog()));
            }
            this.values.add(new Data(WebSiteSettingsActivity.this, 39, R.string.third_party, this.settingsInfo.getBlockThirdPartyCookiesEnabled()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 10, R.string.block, this.settingsInfo.getBlockImages()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 11, R.string.ignore_ssl_errors, this.settingsInfo.getIgnoreSSLErrors()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 12, R.string.save_data, this.settingsInfo.getSaveData()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 13, R.string.remove_identifying_headers, this.settingsInfo.getRemoveIdentifyingHeader()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 14, R.string.do_not_track, this.settingsInfo.getDoNotTrack()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 59, R.string.block_webrtc_leak_title, this.settingsInfo.getBlockWebRTCLeak()));
            List<Data> list13 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity13 = WebSiteSettingsActivity.this;
            list13.add(new Data(webSiteSettingsActivity13, 15, R.string.drm_protected_video_handling, new int[]{-1, 0, 1, 2, 3, 4}, new CharSequence[]{webSiteSettingsActivity13.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.action_block), WebSiteSettingsActivity.this.getString(R.string.action_allow), WebSiteSettingsActivity.this.getString(R.string.always_ask), WebSiteSettingsActivity.this.getString(R.string.ask_session), WebSiteSettingsActivity.this.getString(R.string.ask_persistent)}, this.settingsInfo.getDrmHandling(), null));
            this.values.add(new Data(WebSiteSettingsActivity.this, 16, R.string.play_video_landscape_mode, this.settingsInfo.getPlayVideoLandscapeMode()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 17, R.string.force_enable_zoom_pages, this.settingsInfo.getForceZoom()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 34, R.string.wideViewPort, this.settingsInfo.getUseWideViewportEnabled()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 35, R.string.overViewMode, this.settingsInfo.getOverviewModeEnabled()));
            int textZoom = this.settingsInfo.getTextZoom();
            List<Data> list14 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity14 = WebSiteSettingsActivity.this;
            list14.add(new Data(webSiteSettingsActivity14, 66, R.string.title_text_size, new int[]{-2, -1, 1}, new CharSequence[]{webSiteSettingsActivity14.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.agent_default), WebSiteSettingsActivity.this.getString(R.string.agent_custom)}, textZoom > 0 ? 1 : textZoom, new Pair(1, new du2(null, null, textZoom + "%"))));
            this.values.add(new Data(WebSiteSettingsActivity.this, 18, R.string.force_enable_text_selection_copy_paste_pages, this.settingsInfo.getForceEnableText()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 19, R.string.force_enable_context_menu, this.settingsInfo.getForceEnableContextMenu()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 20, R.string.capture_audio_video, this.settingsInfo.getCaptureResources()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 29, R.string.disable_automatic_subtitle_capture_browser, this.settingsInfo.getDisableAutomaticSubtitleCaptureInBrowser()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 21, R.string.disable_pull_refresh_browser_desc, this.settingsInfo.getDisablePull2Refresh()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 22, R.string.skip_editor_row_clicked_captured_list, this.settingsInfo.getSkipDownloadEditorRowClick()));
            List<Data> list15 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity15 = WebSiteSettingsActivity.this;
            list15.add(new Data(webSiteSettingsActivity15, 23, webSiteSettingsActivity15.getString(R.string.skip_editor_download_clicked_captured_list, webSiteSettingsActivity15.getString(R.string.action_download)), WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.skip_editor_download_clicked_captured_list, WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.action_download)), this.settingsInfo.getSkipDownloadEditorDownloadOptionClick()));
            List<Data> list16 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity16 = WebSiteSettingsActivity.this;
            list16.add(new Data(webSiteSettingsActivity16, 47, webSiteSettingsActivity16.getString(R.string.skip_download_editor_download_image_option), WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.skip_download_editor_download_image_option), this.settingsInfo.getSkipDownloadEditorOnBrowserDownloadImageOption()));
            List<Data> list17 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity17 = WebSiteSettingsActivity.this;
            list17.add(new Data(webSiteSettingsActivity17, 48, webSiteSettingsActivity17.getString(R.string.use_filename_returned_from_server_for_image_download), WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.use_filename_returned_from_server_for_image_download), this.settingsInfo.getUseFileNameReturnedFromServerForImageDownload()));
            List<Data> list18 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity18 = WebSiteSettingsActivity.this;
            list18.add(new Data(webSiteSettingsActivity18, 40, webSiteSettingsActivity18.getString(R.string.skip_editor_download_on_download_by_website), WebSiteSettingsActivity.this.getApplicationContext().getString(R.string.skip_editor_download_on_download_by_website), this.settingsInfo.getSkipDownloadEditorOnBrowserDownload()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 24, R.string.capture_page_title_title, this.settingsInfo.getWebsiteTitleAsFileName()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 37, R.string.show_webpage_title_capture_file_list, this.settingsInfo.getShowPageTitleInCapturedList()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 25, R.string.show_floating_download_button_bottom_right, this.settingsInfo.getDownloadButtonAtBottom()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 26, R.string.show_floating_button_to_switch_to_download_list, this.settingsInfo.getReturn2IDMButtonAtBottom()));
            List<Data> list19 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity19 = WebSiteSettingsActivity.this;
            list19.add(new Data(webSiteSettingsActivity19, 27, R.string.capture_additional_file_type_sniffer, new int[]{-1, 1, 0, 2}, new CharSequence[]{webSiteSettingsActivity19.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.action_yes), WebSiteSettingsActivity.this.getString(R.string.action_no), WebSiteSettingsActivity.this.getString(R.string.agent_custom)}, this.settingsInfo.getAdditionalResourceSniffing(), new Pair(2, new du2(this.settingsInfo.getAdditionalResourceExtensions(), this.settingsInfo.getAdditionalResourceContentTypes(), this.settingsInfo.getAdditionalFileTypeAndContentTypeInSnifferStr(WebSiteSettingsActivity.this.getString(R.string.file_extension), WebSiteSettingsActivity.this.getString(R.string.content_type_mime_type), WebSiteSettingsActivity.this.getString(R.string.ignore), WebSiteSettingsActivity.this.getString(R.string.capture))))));
            List<Data> list20 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity20 = WebSiteSettingsActivity.this;
            list20.add(new Data(webSiteSettingsActivity20, 30, R.string.disable_download_link_extraction_webpage_html, new int[]{-1, 1, 0}, new CharSequence[]{webSiteSettingsActivity20.getString(R.string.agent_default), WebSiteSettingsActivity.this.getString(R.string.action_yes), WebSiteSettingsActivity.this.getString(R.string.action_no)}, this.settingsInfo.getExtractLinksFromHtmlPageDisabled(), null));
            List<Data> list21 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity21 = WebSiteSettingsActivity.this;
            list21.add(new Data(webSiteSettingsActivity21, 49, R.string.enable_download_button_social_media_posts, new int[]{1, 0}, new CharSequence[]{webSiteSettingsActivity21.getString(R.string.action_yes), WebSiteSettingsActivity.this.getString(R.string.action_no)}, this.settingsInfo.getEnableDownloadButtonInSocialMediaPostsIfSupported(), null));
            List<Data> list22 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity22 = WebSiteSettingsActivity.this;
            list22.add(new Data(webSiteSettingsActivity22, 31, R.string.enable_cosmetic_filters, new int[]{-1, 1, 0}, new CharSequence[]{webSiteSettingsActivity22.getString(R.string.agent_default), WebSiteSettingsActivity.this.getString(R.string.action_yes), WebSiteSettingsActivity.this.getString(R.string.action_no)}, this.settingsInfo.getCosmeticFiltersEnabled(), null));
            List<Data> list23 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity23 = WebSiteSettingsActivity.this;
            list23.add(new Data(webSiteSettingsActivity23, 33, R.string.enable_generic_cosmetic_filters, new int[]{-1, 1, 0}, new CharSequence[]{webSiteSettingsActivity23.getString(R.string.agent_default), WebSiteSettingsActivity.this.getString(R.string.action_yes), WebSiteSettingsActivity.this.getString(R.string.action_no)}, this.settingsInfo.getGenericCosmeticFiltersEnabled(), null));
            this.values.add(new Data(WebSiteSettingsActivity.this, 64, R.string.skip_adblocker_scriptlets_in_cloudflare_frames, this.settingsInfo.getSkipAdblockerScriptletsInCloudflareFrames()));
            List<Data> list24 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity24 = WebSiteSettingsActivity.this;
            list24.add(new Data(webSiteSettingsActivity24, 52, R.string.page_translation, new int[]{-1, 1, 2, 3, 4}, new CharSequence[]{webSiteSettingsActivity24.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.never_translate), WebSiteSettingsActivity.this.getString(R.string.translate_offer), WebSiteSettingsActivity.this.getString(R.string.translate_auto), WebSiteSettingsActivity.this.getString(R.string.always_translate)}, this.settingsInfo.getPageTranslation(), null));
            this.values.add(new Data(WebSiteSettingsActivity.this, 57, R.string.pm_enable_password_manager, this.settingsInfo.getPasswordManagerEnabled()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 53, R.string.enable_overlay_video_player, this.settingsInfo.getOverlayVideoPlayer()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 68, R.string.overlay_long_press_seek, this.settingsInfo.getOverlayLongPressSeek()));
            this.values.add(createMediaPlaybackOnMinimizeData());
            this.values.add(new Data(WebSiteSettingsActivity.this, 63, R.string.media_playback_on_screen_lock, this.settingsInfo.getMediaPlaybackOnScreenLock()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 65, R.string.match_video_refresh_rate, this.settingsInfo.getMatchVideoRefreshRate()));
            this.values.add(new Data(WebSiteSettingsActivity.this, 61, R.string.maintain_pip_aspect_ratio, this.settingsInfo.getMaintainPipAspectRatio()));
            List<Data> list25 = this.values;
            WebSiteSettingsActivity webSiteSettingsActivity25 = WebSiteSettingsActivity.this;
            list25.add(new Data(webSiteSettingsActivity25, 55, R.string.overlay_toolbar_position, new int[]{-1, 0, 1, 2, 3}, new CharSequence[]{webSiteSettingsActivity25.getString(R.string.use_browser_setting), WebSiteSettingsActivity.this.getString(R.string.top), WebSiteSettingsActivity.this.getString(R.string.left), WebSiteSettingsActivity.this.getString(R.string.right), WebSiteSettingsActivity.this.getString(R.string.bottom)}, this.settingsInfo.getOverlayToolbarPosition(), null));
            List<Data> list26 = this.originalValues;
            if (list26 == null) {
                this.originalValues = new ArrayList();
            } else {
                list26.clear();
            }
            this.originalValues.addAll(this.values);
            MyAppCompatActivity.setVisibility(WebSiteSettingsActivity.this.noRecord, 8);
        }

        private boolean supportsPictureInPicture() {
            return true;
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return this.values.size();
        }

        public WebsiteSettingsInfo getSettingsInfo() {
            return this.settingsInfo;
        }

        public boolean isValid() {
            return this.settingsInfo.isValid();
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(ViewHolder viewHolder, int i2) {
            Data data = this.values.get(i2);
            boolean remove = WebSiteSettingsActivity.this.highlightSettingsIds.remove(Integer.valueOf(data.id));
            WebSiteSettingsActivity webSiteSettingsActivity = WebSiteSettingsActivity.this;
            if (remove) {
                rz0.m9017(webSiteSettingsActivity.getTheme(), viewHolder.itemView);
            } else if (webSiteSettingsActivity.highlightSettingsIdsCopy.size() > 0 && !WebSiteSettingsActivity.this.highlightSettingsIdsCopy.contains(Integer.valueOf(data.id)) && (viewHolder.itemView.getTag() instanceof ObjectAnimator)) {
                try {
                    ObjectAnimator objectAnimator = (ObjectAnimator) viewHolder.itemView.getTag();
                    viewHolder.itemView.setTag(null);
                    objectAnimator.end();
                } catch (Throwable unused) {
                }
            }
            viewHolder.title.setText(data.title);
            viewHolder.summary.setText(data.getSelectedText());
        }

        @Override // androidx.recyclerview.widget.m
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            return new ViewHolder(zw1.m10442(viewGroup, R.layout.row_site_settings, viewGroup, false));
        }

        public void reset() {
            WebSiteSettingsActivity.this.resetSearchSilent();
            this.settingsInfo.reset();
            int size = this.values.size();
            this.values.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            init();
            notifyDataSetChanged();
        }

        public void scrollToItemById(RecyclerView recyclerView, int i2) {
            for (int i3 = 0; i3 < this.values.size(); i3++) {
                if (this.values.get(i3).id == i2) {
                    recyclerView.scrollToPosition(i3);
                    return;
                }
            }
        }

        public void search(String str) {
            CharSequence charSequence;
            int size = this.values.size();
            this.values.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (TextUtils.isEmpty(str)) {
                this.values.addAll(this.originalValues);
            } else {
                Locale locale = WebSiteSettingsActivity.this.getResources().getConfiguration().locale;
                String lowerCase = str.toLowerCase(Locale.ENGLISH);
                String lowerCase2 = str.toLowerCase(locale);
                ArrayList arrayList = new ArrayList(this.originalValues.size());
                for (Data data : this.originalValues) {
                    CharSequence charSequence2 = data.title;
                    if ((charSequence2 != null && charSequence2.toString().toLowerCase(locale).contains(lowerCase2)) || ((charSequence = data.titleEnglish) != null && charSequence.toString().toLowerCase(Locale.ENGLISH).contains(lowerCase))) {
                        arrayList.add(data);
                    }
                }
                this.values.addAll(arrayList);
                arrayList.clear();
            }
            if (this.values.size() > 0) {
                notifyItemRangeInserted(0, this.values.size());
            }
            MyAppCompatActivity.setVisibility(WebSiteSettingsActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
        }

        public void setUseForSubDomain(boolean z) {
            this.settingsInfo.setUseForSubDomain(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        try {
            finish();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$1(CompoundButton compoundButton, boolean z) {
        if (this.use4Subdomain.f1740) {
            return;
        }
        this.dirty.set(true);
        this.adapter.setUseForSubDomain(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$2(mi1 mi1Var, m30 m30Var) {
        this.dirty.set(true);
        this.use4Subdomain.setCheckedProgrammatically(false);
        this.adapter.reset();
        d43.m4244(this, getString(R.string.success_action), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$3(View view) {
        if (this.adapter.isValid()) {
            new ei1(this).canceledOnTouchOutside(false).title(R.string.confirm).content(R.string.q_reset_options).negativeText(R.string.action_no).positiveText(R.string.action_yes).onPositive(new le1(this, 23)).show();
            return;
        }
        this.use4Subdomain.setCheckedProgrammatically(false);
        this.adapter.reset();
        d43.m4244(this, getString(R.string.success_action), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDestroy$4(WebsiteSettingsInfo websiteSettingsInfo) {
        try {
            d43.m4216(websiteSettingsInfo);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetSearchSilent() {
        MenuItem findItem = this.toolbar.getMenu().findItem(R.id.action_search);
        if (findItem != null) {
            ESearchView eSearchView = (ESearchView) findItem.getActionView();
            if (findItem.isActionViewExpanded()) {
                eSearchView.setProgrammaticCollapse(true);
                findItem.collapseActionView();
                eSearchView.setProgrammaticCollapse(false);
            }
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, android.app.Activity
    public void finish() {
        if (!this.dirty.get()) {
            setResult(0);
            super.finish();
        } else {
            if (this.saving) {
                return;
            }
            this.saving = true;
            new bb1(this, true) { // from class: acr.browser.lightning.activity.WebSiteSettingsActivity.4
                @Override // i.xg0
                public Void doInBackground() {
                    try {
                        d43.m4216(WebSiteSettingsActivity.this.adapter.getSettingsInfo());
                        return null;
                    } catch (Exception unused) {
                        d43.m4216(WebSiteSettingsActivity.this.adapter.getSettingsInfo());
                        return null;
                    }
                }

                @Override // i.bb1
                public void onError2(Throwable th) {
                    WebSiteSettingsActivity.this.saving = false;
                    WebSiteSettingsActivity.this.dirty.set(false);
                    super.onError2(th);
                    WebSiteSettingsActivity.super.finish();
                }

                @Override // i.bb1
                public void onSuccess2(Void r4) {
                    WebSiteSettingsActivity.this.saving = false;
                    WebSiteSettingsActivity.this.dirty.set(false);
                    WebSiteSettingsActivity.this.setResult(-1, new Intent().putExtra("extra_return_object", WebSiteSettingsActivity.this.adapter.getSettingsInfo()));
                    WebSiteSettingsActivity.super.finish();
                }
            }.execute();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        if (i2 == 1) {
            if (this.adapter.settingsInfo != null) {
                int position = this.adapter.settingsInfo.getPosition();
                boolean isSelected = this.adapter.settingsInfo.isSelected();
                SettingAdapter settingAdapter = this.adapter;
                settingAdapter.settingsInfo = d43.m4679(settingAdapter.settingsInfo.getDomain(), true);
                if (this.adapter.settingsInfo != null) {
                    resetSearchSilent();
                    this.adapter.settingsInfo.setPosition(position);
                    this.adapter.settingsInfo.setSelected(isSelected);
                    this.use4Subdomain.setCheckedProgrammatically(this.adapter.settingsInfo.isUseForSubDomain());
                    int size = this.adapter.values.size();
                    this.adapter.values.clear();
                    if (size > 0) {
                        this.adapter.notifyItemRangeRemoved(0, size);
                    }
                    this.adapter.init();
                    this.adapter.notifyDataSetChanged();
                }
            }
            this.dirty.set(false);
            finish();
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra;
        WebsiteSettingsInfo m4679;
        int intValue;
        super.onCreate(bundle);
        final int i2 = 0;
        if (getIntent() != null) {
            try {
                int[] intArrayExtra = getIntent().getIntArrayExtra("ext_highlight_keys");
                if (intArrayExtra != null) {
                    for (int i3 : intArrayExtra) {
                        this.highlightSettingsIds.add(Integer.valueOf(i3));
                    }
                }
            } catch (Throwable unused) {
            }
            this.highlightSettingsIdsCopy.clear();
            this.highlightSettingsIdsCopy.addAll(this.highlightSettingsIds);
            stringExtra = getIntent().getStringExtra("extra_domain");
            m4679 = d43.m4679(stringExtra, false);
        } else {
            stringExtra = null;
            m4679 = null;
        }
        final int i4 = 1;
        if (m4679 == null) {
            if (TextUtils.isEmpty(stringExtra) || d43.m4238("data:", stringExtra)) {
                d43.m4315(this, getString(R.string.err_invalid_url), 1);
                finish();
                return;
            } else {
                m4679 = new WebsiteSettingsInfo();
                m4679.setDomain(stringExtra);
            }
        }
        m4679.setPosition(getIntent().getIntExtra("ext_position", -1));
        m4679.setSelected(getIntent().getBooleanExtra("ext_selected", false));
        setContentView(R.layout.activity_web_site_settings);
        this.toolbar = (MyToolbar) findViewById(R.id.toolbar);
        MyTextView myTextView = (MyTextView) findViewById(R.id.noRecord);
        this.noRecord = myTextView;
        myTextView.setTextColor(d43.m4483(getApplicationContext()));
        this.toolbar.setTitle(getString(R.string.site_settings_x, m4679.getDomain()));
        MyToolbar myToolbar = this.toolbar;
        myToolbar.getClass();
        try {
            Field declaredField = Toolbar.class.getDeclaredField("mTitleTextView");
            declaredField.setAccessible(true);
            TextView textView = (TextView) declaredField.get(myToolbar);
            if (textView != null) {
                textView.setSingleLine(false);
                textView.setMaxLines(2);
                textView.setTextSize(18.0f);
            }
        } catch (Throwable unused2) {
        }
        try {
            setSupportActionBar(this.toolbar);
        } catch (Exception unused3) {
        }
        this.toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        this.toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.ba3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ WebSiteSettingsActivity f3106;

            {
                this.f3106 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i2;
                WebSiteSettingsActivity webSiteSettingsActivity = this.f3106;
                if (i5 != 0) {
                    webSiteSettingsActivity.lambda$onCreate$3(view);
                } else {
                    webSiteSettingsActivity.lambda$onCreate$0(view);
                }
            }
        });
        this.adapter = new SettingAdapter(m4679);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list);
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.adapter);
        try {
            if (this.highlightSettingsIds.size() > 0 && (intValue = this.highlightSettingsIds.iterator().next().intValue()) >= 0) {
                this.adapter.scrollToItemById(recyclerView, intValue);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        CheckBox checkBox = (CheckBox) findViewById(R.id.use4Subdomain);
        this.use4Subdomain = checkBox;
        checkBox.setCheckedProgrammatically(m4679.isUseForSubDomain());
        this.use4Subdomain.setOnCheckedChangeListener(new xh1(this, 18));
        findViewById(R.id.reset).setOnClickListener(new View.OnClickListener(this) { // from class: i.ba3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ WebSiteSettingsActivity f3106;

            {
                this.f3106 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i4;
                WebSiteSettingsActivity webSiteSettingsActivity = this.f3106;
                if (i5 != 0) {
                    webSiteSettingsActivity.lambda$onCreate$3(view);
                } else {
                    webSiteSettingsActivity.lambda$onCreate$0(view);
                }
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_site_settings, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (m7873 != null) {
            rz0.m9062(findItem, m7873.intValue());
        }
        final ESearchView eSearchView = (ESearchView) findItem.getActionView();
        EditText editText = (EditText) eSearchView.findViewById(R.id.search_src_text);
        Integer m7844 = d43.m4567(getApplicationContext()).m7844(null);
        if (m7844 != null) {
            d43.m4226(editText, m7844.intValue());
        }
        if (m7873 != null) {
            try {
                ImageView imageView = (ImageView) eSearchView.findViewById(R.id.search_close_btn);
                if (imageView != null) {
                    imageView.setColorFilter(m7873.intValue());
                }
                if (editText != null) {
                    editText.setTextColor(m7873.intValue());
                    editText.setHintTextColor(m7873.intValue() & (-2130706433));
                }
            } catch (Throwable unused) {
            }
        }
        if (editText != null) {
            editText.setHint(R.string.hint_search);
            if (m7873 == null) {
                editText.setHintTextColor(editText.getCurrentTextColor() & (-2130706433));
            }
        } else {
            eSearchView.setQueryHint(getString(R.string.search_hint));
        }
        eSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: acr.browser.lightning.activity.WebSiteSettingsActivity.1
            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String str) {
                if (!eSearchView.isProgrammaticCollapse() && !d43.m4681(str, WebSiteSettingsActivity.this.lastSearchString)) {
                    WebSiteSettingsActivity.this.lastSearchString = str;
                    WebSiteSettingsActivity.this.adapter.search(WebSiteSettingsActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String str) {
                if (!eSearchView.isProgrammaticCollapse() && !d43.m4681(str, WebSiteSettingsActivity.this.lastSearchString)) {
                    WebSiteSettingsActivity.this.lastSearchString = str;
                    WebSiteSettingsActivity.this.adapter.search(WebSiteSettingsActivity.this.lastSearchString);
                }
                return true;
            }
        });
        findItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: acr.browser.lightning.activity.WebSiteSettingsActivity.2
            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem) {
                if (!eSearchView.isProgrammaticCollapse() && !TextUtils.isEmpty(WebSiteSettingsActivity.this.lastSearchString)) {
                    WebSiteSettingsActivity.this.lastSearchString = "";
                    WebSiteSettingsActivity.this.adapter.search(WebSiteSettingsActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem) {
                if (!eSearchView.isProgrammaticCollapse() && !TextUtils.isEmpty(WebSiteSettingsActivity.this.lastSearchString)) {
                    WebSiteSettingsActivity.this.lastSearchString = "";
                    WebSiteSettingsActivity.this.adapter.search(WebSiteSettingsActivity.this.lastSearchString);
                }
                return true;
            }
        });
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.dirty.get() && !this.saving) {
            this.dirty.set(false);
            p7.m8078().m8122(new ht2(this.adapter.getSettingsInfo(), 5));
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_view_all) {
            if (this.dirty.get()) {
                new bb1(this, false) { // from class: acr.browser.lightning.activity.WebSiteSettingsActivity.3
                    @Override // i.xg0
                    public Void doInBackground() {
                        if (!WebSiteSettingsActivity.this.dirty.get()) {
                            return null;
                        }
                        WebSiteSettingsActivity.this.dirty.set(false);
                        d43.m4216(WebSiteSettingsActivity.this.adapter.getSettingsInfo());
                        return null;
                    }

                    @Override // i.bb1
                    public void onSuccess2(Void r3) {
                        WebSiteSettingsActivity.this.startActivityForResult(new Intent(WebSiteSettingsActivity.this, (Class<?>) WebsiteSettingsListActivity.class), 1);
                    }
                }.execute();
            } else {
                startActivityForResult(new Intent(this, (Class<?>) WebsiteSettingsListActivity.class), 1);
            }
        }
        return true;
    }
}
