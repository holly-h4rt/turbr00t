package acr.browser.lightning.bottomsheets;

import acr.browser.lightning.activity.SettingsActivity;
import acr.browser.lightning.activity.WebSiteSettingsActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.bottomsheets.PopupBottomSheet;
import acr.browser.lightning.bus.BrowserEvents;
import acr.browser.lightning.controller.UIController;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.turbr00t.idm.R;
import i.ao1;
import i.d43;
import i.ei1;
import i.k4;
import i.m30;
import i.ma1;
import i.mi1;
import i.n2;
import i.n9;
import i.ol;
import i.ox0;
import i.q;
import i.r;
import i.r60;
import i.u02;
import idm.internet.download.manager.AppSettingInfo;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PopupBottomSheet extends r {
    public static final String HIDE_SETTINGS = "arg_hide_settings";
    public static final String RESULT_MESSAGE_ID = "arg_result_msg_id";
    public static final String SOURCE_URL = "arg_source_url";
    public static final String TAB_ID = "arg_tab_id";
    public static final String TARGET_URL = "arg_target_url";
    public static final String TITLE_TEXT = "arg_title_text";
    public static final String USER_AGENT = "arg_useragent";
    private boolean incognito;
    private boolean injected;
    private LightningView lightningView;

    @Inject
    AdBlock mAdBlock;

    @Inject
    ol mEventBus;
    private Message resultMsg;
    private String resultMsgId;
    private String sourceUrl;
    private int tabId;
    private String targetUrl;
    private CharSequence titleText;
    private String userAgent;
    private boolean open = false;
    private final ViewTreeObserver.OnWindowFocusChangeListener bottomMarginFocusListener = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: i.ww1
        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public final void onWindowFocusChanged(boolean z) {
            PopupBottomSheet.this.lambda$new$0(z);
        }
    };

    private void ensureInjected() {
        if (this.injected) {
            return;
        }
        BrowserApp.getAppComponent().inject(this);
        this.injected = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean initializeForActivity(Activity activity) {
        boolean z = false;
        if (!(activity instanceof UIController)) {
            d43.m4315(activity, activity.getString(R.string.bottom_sheet_requires_ui_controller_activity, "PopupBottomSheet"), 1);
            dismiss();
            return false;
        }
        LightningView tabById = ((UIController) activity).getTabById(this.tabId);
        this.lightningView = tabById;
        this.resultMsg = tabById != null ? tabById.consumeOnCreateWindowMessage(this.resultMsgId) : null;
        LightningView lightningView = this.lightningView;
        if (lightningView != null && lightningView.isIncognito()) {
            z = true;
        }
        this.incognito = z;
        return true;
    }

    public /* synthetic */ void lambda$new$0(boolean z) {
        View sheetView = getSheetView();
        if (!z || sheetView == null) {
            return;
        }
        setBottomMargin(sheetView);
    }

    public static /* synthetic */ void lambda$onCreateSheetView$1(mi1 mi1Var, CharSequence charSequence) {
    }

    public void lambda$onCreateSheetView$2(q qVar, View view, mi1 mi1Var, m30 m30Var) {
        ox0 m4567 = d43.m4567(qVar.f11923);
        int m4499 = d43.m4499(-1, mi1Var.f9660.getText());
        m4567.f11387 = m4499;
        d43.m4566(d43.f4112).m7594(m4499, "bsbm");
        setBottomMargin(view);
    }

    public void lambda$onCreateSheetView$3(q qVar, View view, View view2) {
        String m4508 = d43.m4508(this.sourceUrl);
        if (d43.m4679(m4508, true) != null) {
            qVar.f11924.startActivity(new Intent(qVar.f11924, (Class<?>) WebSiteSettingsActivity.class).putExtra("extra_domain", m4508).putExtra("ext_highlight_keys", new int[]{67}));
            return;
        }
        Activity activity = qVar.f11924;
        Context context = qVar.f11923;
        new ei1(activity).title(R.string.set_bottom_margin_dp).canceledOnTouchOutside(false).inputType(2).input("0", d43.m4567(context).f11387 >= 0 ? String.valueOf(d43.m4567(context).f11387) : null, new ao1(18)).negativeText(R.string.action_cancel).positiveText(R.string.action_set).onPositive(new ma1(this, qVar, view, 14)).show();
    }

    public void lambda$onCreateSheetView$4(q qVar, View view) {
        Activity activity;
        Intent putExtra;
        String m4508 = d43.m4508(this.sourceUrl);
        if (d43.m4679(m4508, true) != null) {
            activity = qVar.f11924;
            putExtra = new Intent(qVar.f11924, (Class<?>) WebSiteSettingsActivity.class).putExtra("extra_domain", m4508).putExtra("ext_highlight_keys", new int[]{8});
        } else {
            Bundle bundle = new Bundle();
            AppSettingInfo appSettingInfo = new AppSettingInfo();
            appSettingInfo.f17542 = 4;
            bundle.putParcelable("ext_app_setting", appSettingInfo);
            activity = qVar.f11924;
            putExtra = new Intent(qVar.f11924, (Class<?>) SettingsActivity.class).putExtra(":android:show_fragment", SettingsActivity.TAB_ADVANCE_FRAGMENT_NAME).putExtra(":android:show_fragment_args", bundle);
        }
        activity.startActivity(putExtra);
    }

    public /* synthetic */ void lambda$onCreateSheetView$5(View view) {
        dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void lambda$onCreateSheetView$6(q qVar, View.OnClickListener onClickListener, ImageView imageView, CheckBox checkBox, CheckBox checkBox2, View view) {
        String message;
        Activity activity = qVar.f11924;
        if (activity instanceof UIController) {
            UIController uIController = (UIController) activity;
            try {
                uIController.onCreateWindow(uIController.getTabById(this.tabId), this.sourceUrl, this.resultMsg, checkBox.isChecked(), checkBox2.isChecked());
                this.open = true;
            } catch (Throwable th) {
                th.printStackTrace();
                message = th.getMessage();
            }
            onClickListener.onClick(imageView);
        }
        message = activity.getString(R.string.bottom_sheet_requires_ui_controller_activity, "PopupBottomSheet");
        d43.m4315(activity, message, 1);
        onClickListener.onClick(imageView);
    }

    public void lambda$onCreateSheetView$7(View.OnClickListener onClickListener, ImageView imageView, q qVar, CheckBox checkBox, CheckBox checkBox2, Pair pair) {
        String str = pair != null ? (String) pair.getValue() : null;
        if (TextUtils.isEmpty(str) || d43.m4273(this.targetUrl, str)) {
            onClickListener.onClick(imageView);
        } else {
            openPreviewUrl(qVar.f11924, str, checkBox.isChecked(), checkBox2.isChecked());
        }
    }

    public void lambda$onCreateSheetView$8(final q qVar, final View.OnClickListener onClickListener, final ImageView imageView, final CheckBox checkBox, final CheckBox checkBox2, View view) {
        Activity activity = qVar.f11924;
        boolean z = this.incognito;
        String str = this.targetUrl;
        String str2 = this.sourceUrl;
        String str3 = this.userAgent;
        u02 u02Var = u02.other;
        n9 n9Var = new n9() { // from class: i.xw1
            @Override // i.n9
            /* renamed from: ۦۖ۫ */
            public final void mo1159(Object obj) {
                PopupBottomSheet.this.lambda$onCreateSheetView$7(onClickListener, imageView, qVar, checkBox, checkBox2, (Pair) obj);
            }
        };
        LightningView lightningView = this.lightningView;
        idm.internet.download.manager.a.m10877(this.mAdBlock, lightningView != null ? lightningView.getDownloadListener() : null, activity, null, n9Var, u02Var, str, str2, null, str3, null, null, null, z, false, true, false, d43.m4567(qVar.f11923).f11258, false);
    }

    public static PopupBottomSheet newInstance(int i2, String str, String str2, String str3, CharSequence charSequence, String str4) {
        PopupBottomSheet popupBottomSheet = new PopupBottomSheet();
        popupBottomSheet.titleText = charSequence;
        popupBottomSheet.tabId = i2;
        popupBottomSheet.sourceUrl = str;
        popupBottomSheet.targetUrl = str2;
        popupBottomSheet.userAgent = str3;
        popupBottomSheet.resultMsgId = str4;
        return popupBottomSheet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void openPreviewUrl(Activity activity, String str, boolean z, boolean z2) {
        if (activity instanceof UIController) {
            UIController uIController = (UIController) activity;
            LightningView tabById = uIController.getTabById(this.tabId);
            int size = uIController.getTabModel().size();
            this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(str).setOpenInBackgroundTab(z2).setCallerTabId(this.tabId));
            if (z && tabById != null && uIController.getTabModel().size() > size) {
                releasePendingResultMessage(activity, false);
                uIController.onCloseWindow(tabById);
            }
        } else {
            d43.m4315(activity, activity.getString(R.string.bottom_sheet_requires_ui_controller_activity, "PopupBottomSheet"), 1);
        }
        dismiss();
    }

    private void releasePendingResultMessage(Activity activity, boolean z) {
        Message message;
        if (!this.open && (message = this.resultMsg) != null) {
            try {
                ((WebView.WebViewTransport) message.obj).setWebView(null);
                this.resultMsg.sendToTarget();
            } catch (Throwable th) {
                if (z && activity != null) {
                    d43.m4315(activity, th.getMessage(), 1);
                }
            }
        }
        try {
            LightningView lightningView = this.lightningView;
            if (lightningView != null) {
                lightningView.setOnCreateWindowMessage(this.resultMsgId, null);
            }
        } catch (Throwable unused) {
        }
        this.lightningView = null;
        this.resultMsg = null;
    }

    private void setBottomMargin(View view) {
        int i2;
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            ox0 m4567 = d43.m4567(getSheetContext().f11923);
            String str = this.sourceUrl;
            m4567.getClass();
            WebsiteSettingsInfo m4679 = d43.m4679(str, true);
            if (m4679 == null || (i2 = m4679.getBottomSheetBottomMargin()) < 0) {
                i2 = m4567.f11387;
            }
            if (i2 > 0) {
                int min = Math.min(d43.m4435(i2), Resources.getSystem().getDisplayMetrics().heightPixels - d43.m4435(70.0f));
                if (marginLayoutParams == null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
                    marginLayoutParams2.setMargins(0, 0, 0, min);
                    view.setLayoutParams(marginLayoutParams2);
                    return;
                } else if (marginLayoutParams.bottomMargin == min) {
                    return;
                } else {
                    marginLayoutParams.setMargins(0, 0, 0, min);
                }
            } else if (marginLayoutParams == null || marginLayoutParams.bottomMargin == 0) {
                return;
            } else {
                marginLayoutParams.setMargins(0, 0, 0, 0);
            }
            view.setLayoutParams(marginLayoutParams);
            refreshSheetPeekHeight(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: ۥۡ۬ۗ */
    public static /* synthetic */ void m1203(PopupBottomSheet popupBottomSheet, q qVar, View view) {
        popupBottomSheet.lambda$onCreateSheetView$4(qVar, view);
    }

    /* renamed from: ۦۗ۫ */
    public static /* synthetic */ void m1210(PopupBottomSheet popupBottomSheet, q qVar, View view, View view2) {
        popupBottomSheet.lambda$onCreateSheetView$3(qVar, view, view2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0146, code lost:
    
        if (r2.getNewTabBackground() != 0) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x019b  */
    @Override // i.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateSheetView(final q qVar, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        String str;
        boolean z;
        Spanned m4451;
        Activity activity = qVar.f11924;
        Context context = qVar.f11923;
        if (!initializeForActivity(activity)) {
            return new View(context);
        }
        ensureInjected();
        boolean z2 = false;
        View inflate = layoutInflater.inflate(R.layout.bottomsheet_popup, viewGroup, false);
        setBottomMargin(inflate);
        View findViewById = inflate.findViewById(R.id.header);
        View findViewById2 = inflate.findViewById(R.id.popupContent);
        TextView textView = (TextView) inflate.findViewById(R.id.title);
        TextView textView2 = (TextView) inflate.findViewById(R.id.message);
        final ImageView imageView = (ImageView) inflate.findViewById(R.id.close);
        View view = (ImageView) inflate.findViewById(R.id.settings);
        View view2 = (ImageView) inflate.findViewById(R.id.bottom_margin);
        final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.closeCurrentTab);
        final CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.open_background);
        Button button = (Button) inflate.findViewById(R.id.btnPreview);
        applyStandardSheetChrome(findViewById, null, textView, new View[]{view, view2, imageView}, findViewById2, null, new View[0]);
        textView.setText(this.titleText);
        String str2 = this.sourceUrl;
        if (str2 != null) {
            int indexOf = str2.indexOf(47, 8);
            str = this.sourceUrl;
            if (indexOf != -1) {
                str = str.substring(0, indexOf);
            }
        } else {
            str = "";
        }
        if (d43.m4567(context).f11365) {
            z = true;
            String m4429 = d43.m4429(this.targetUrl, "N/A");
            m4451 = (d43.m4567(context).f11380 <= 0 || d43.m4567(context).f11380 >= m4429.length()) ? d43.m4451(context, R.string.war_page_popup_x, str, m4429) : d43.m4451(context, R.string.war_page_popup_x, str, TextUtils.concat(m4429.substring(0, d43.m4567(context).f11380), "…"));
        } else {
            z = true;
            m4451 = d43.m4451(context, R.string.war_page_popup, str);
        }
        textView2.setText(m4451);
        ox0 m4567 = d43.m4567(context);
        String str3 = this.sourceUrl;
        m4567.getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(str3, z);
        if (m4679 != null) {
            if (m4679.getNewTabBackground() == z) {
                z2 = z;
            }
            checkBox2.setChecked(z2);
            view2.setOnClickListener(new k4(this, qVar, inflate, 20));
            view.setOnClickListener(new r60(24, this, qVar));
            final n2 n2Var = new n2(this, 16);
            final int i2 = 0;
            final View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: i.vw1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ PopupBottomSheet f15460;

                {
                    this.f15460 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    int i3 = i2;
                    View.OnClickListener onClickListener2 = n2Var;
                    if (i3 != 0) {
                        this.f15460.lambda$onCreateSheetView$8(qVar, (vw1) onClickListener2, imageView, checkBox, checkBox2, view3);
                        return;
                    }
                    CheckBox checkBox3 = checkBox;
                    CheckBox checkBox4 = checkBox2;
                    this.f15460.lambda$onCreateSheetView$6(qVar, (n2) onClickListener2, imageView, checkBox3, checkBox4, view3);
                }
            };
            inflate.findViewById(R.id.btnYes).setOnClickListener(onClickListener);
            imageView.setOnClickListener(n2Var);
            inflate.findViewById(R.id.btnNo).setOnClickListener(n2Var);
            if (TextUtils.isEmpty(this.targetUrl)) {
                final int i3 = 1;
                button.setOnClickListener(new View.OnClickListener(this) { // from class: i.vw1

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ PopupBottomSheet f15460;

                    {
                        this.f15460 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        int i32 = i3;
                        View.OnClickListener onClickListener2 = onClickListener;
                        if (i32 != 0) {
                            this.f15460.lambda$onCreateSheetView$8(qVar, (vw1) onClickListener2, imageView, checkBox, checkBox2, view3);
                            return;
                        }
                        CheckBox checkBox3 = checkBox;
                        CheckBox checkBox4 = checkBox2;
                        this.f15460.lambda$onCreateSheetView$6(qVar, (n2) onClickListener2, imageView, checkBox3, checkBox4, view3);
                    }
                });
            } else {
                button.setVisibility(8);
            }
            return inflate;
        }
        z2 = m4567.f11153;
        checkBox2.setChecked(z2);
        view2.setOnClickListener(new k4(this, qVar, inflate, 20));
        view.setOnClickListener(new r60(24, this, qVar));
        final View.OnClickListener n2Var2 = new n2(this, 16);
        final int i22 = 0;
        final View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: i.vw1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ PopupBottomSheet f15460;

            {
                this.f15460 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i32 = i22;
                View.OnClickListener onClickListener22 = n2Var2;
                if (i32 != 0) {
                    this.f15460.lambda$onCreateSheetView$8(qVar, (vw1) onClickListener22, imageView, checkBox, checkBox2, view3);
                    return;
                }
                CheckBox checkBox3 = checkBox;
                CheckBox checkBox4 = checkBox2;
                this.f15460.lambda$onCreateSheetView$6(qVar, (n2) onClickListener22, imageView, checkBox3, checkBox4, view3);
            }
        };
        inflate.findViewById(R.id.btnYes).setOnClickListener(onClickListener2);
        imageView.setOnClickListener(n2Var2);
        inflate.findViewById(R.id.btnNo).setOnClickListener(n2Var2);
        if (TextUtils.isEmpty(this.targetUrl)) {
        }
        return inflate;
    }

    @Override // i.r
    public void onDismiss(DialogInterface dialogInterface) {
        releasePendingResultMessage(getSheetActivityOrNull(), true);
        super.onDismiss(dialogInterface);
    }

    @Override // i.r
    public void onSheetSetupFailed(q qVar, View view, Throwable th) {
        super.onSheetSetupFailed(qVar, view, th);
        releasePendingResultMessage(qVar.f11924, false);
    }

    @Override // i.r
    public void onSheetViewCreated(q qVar, View view) {
        view.getViewTreeObserver().addOnWindowFocusChangeListener(this.bottomMarginFocusListener);
    }

    @Override // i.r
    public void onSheetViewDestroyed(q qVar, View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this.bottomMarginFocusListener);
        }
        super.onSheetViewDestroyed(qVar, view);
    }
}
