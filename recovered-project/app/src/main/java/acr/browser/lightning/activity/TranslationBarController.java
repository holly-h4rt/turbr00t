package acr.browser.lightning.activity;

import acr.browser.lightning.utils.PageTranslator;
import acr.browser.lightning.view.BrowserPanelColors;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.TranslateBarView;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.turbr00t.idm.R;
import i.ay2;
import i.d43;
import i.ei1;
import i.ht2;
import i.ko;
import i.kt2;
import i.mi1;
import i.ox0;
import i.p7;
import i.rz0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class TranslationBarController implements TranslateBarView.Listener {
    private static final long ERROR_MS = 8000;
    private static final int MENU_LANGUAGE = 1;
    private static final int MENU_SETTINGS = 3;
    private static final int MENU_SITE = 2;
    private static final long OFFER_MS = 12000;
    private static final long RESULT_MS = 6000;
    private static final int SITE_ALWAYS = 4;
    private static final int SITE_AUTO = 3;
    private static final int SITE_DEFAULT = -1;
    private static final int[] SITE_MODES = {-1, 1, 2, 3, 4};
    private static final int[] SITE_MODE_NAMES = {R.string.use_browser_setting, R.string.never_translate, R.string.translate_offer, R.string.translate_auto, R.string.always_translate};
    private static final int SITE_NEVER = 1;
    private static final int SITE_OFFER = 2;
    private final BrowserActivity activity;
    private final TranslateBarView bar;
    private WeakReference<LightningView> barTab;
    private boolean busy;
    private boolean dialogOpen;
    private boolean manual;
    private Runnable messageAction;
    private String source;
    private String target;
    private boolean translated;

    public TranslationBarController(BrowserActivity browserActivity, TranslateBarView translateBarView) {
        this.activity = browserActivity;
        this.bar = translateBarView;
        translateBarView.setListener(this);
        translateBarView.setColors(BrowserPanelColors.of(browserActivity));
    }

    private void applySiteMode(LightningView lightningView, String str, int i2, int i3) {
        setSiteMode(str, i2);
        if (isUsable(lightningView, i3) && isBarTab(lightningView) && this.bar.isShowing()) {
            if (i2 == 1) {
                showOriginal(lightningView);
            } else if (i2 == 4 || (i2 == 3 && !isNeverLanguage(this.source))) {
                translateOfferedPage(lightningView);
            }
        }
    }

    private LightningView barTab() {
        WeakReference<LightningView> weakReference = this.barTab;
        LightningView lightningView = weakReference != null ? weakReference.get() : null;
        if (lightningView == null || lightningView != this.activity.getCurrentTab()) {
            return null;
        }
        return lightningView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: chooseLanguage, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$translateCurrentPage$4(LightningView lightningView, String str) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : PageTranslator.getLanguages().entrySet()) {
            arrayList.add(new kt2(entry.getKey(), d43.m4429(entry.getValue(), entry.getKey()), false));
        }
        int translationPageGeneration = lightningView.getTranslationPageGeneration();
        boolean[] zArr = {false};
        BrowserActivity browserActivity = this.activity;
        keepBarWhile(idm.internet.download.manager.a.m10888(browserActivity, browserActivity.getString(R.string.select_language), false, arrayList, new d1(this, zArr, lightningView, translationPageGeneration, str)), new p0(this, zArr, lightningView, str));
    }

    private void chooseSiteMode(LightningView lightningView, String str) {
        int translationPageGeneration = lightningView.getTranslationPageGeneration();
        int length = SITE_MODES.length;
        CharSequence[] charSequenceArr = new CharSequence[length];
        int i2 = 0;
        while (true) {
            BrowserActivity browserActivity = this.activity;
            if (i2 >= length) {
                keepBarWhile(new ei1(browserActivity).title(R.string.page_translation).content(str).items(charSequenceArr).itemsCallbackSingleChoice(siteModeIndex(str), new a0(this, lightningView, str, translationPageGeneration)).show(), null);
                return;
            } else {
                charSequenceArr[i2] = browserActivity.getString(SITE_MODE_NAMES[i2]);
                i2++;
            }
        }
    }

    private void clear() {
        this.barTab = null;
        this.source = null;
        this.target = null;
        this.translated = false;
        this.busy = false;
        this.messageAction = null;
        this.manual = false;
    }

    private void engage() {
        this.manual = true;
        this.bar.stayOpen();
    }

    private boolean isBarTab(LightningView lightningView) {
        WeakReference<LightningView> weakReference = this.barTab;
        return weakReference != null && weakReference.get() == lightningView;
    }

    private boolean isNeverLanguage(String str) {
        LinkedHashSet m7907 = d43.m4567(this.activity).m7907();
        return (str == null || m7907 == null || !((ko) m7907).contains(str)) ? false : true;
    }

    private boolean isUsable(LightningView lightningView, int i2) {
        return (this.activity.isFinishing() || this.activity.isActivityDestroyed() || lightningView != this.activity.getCurrentTab() || lightningView.getWebView() == null || i2 != lightningView.getTranslationPageGeneration()) ? false : true;
    }

    private void keepBarWhile(mi1 mi1Var, final Runnable runnable) {
        this.dialogOpen = true;
        this.bar.pauseAutoHide();
        mi1Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: acr.browser.lightning.activity.f1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TranslationBarController.this.lambda$keepBarWhile$11(runnable, dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$chooseLanguage$10(boolean[] zArr, LightningView lightningView, String str) {
        if (!zArr[0] && this.bar.isShowing() && isBarTab(lightningView) && this.target == null && this.messageAction == null) {
            this.messageAction = new c1(1, this, lightningView, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$chooseLanguage$8(boolean[] zArr, LightningView lightningView, int i2, String str, int i3, int i4, kt2 kt2Var) {
        zArr[0] = true;
        lightningView.setTranslationTargetLanguage(kt2Var.f8574);
        if (isUsable(lightningView, lightningView.getTranslationPageGeneration())) {
            if (i2 != lightningView.getTranslationPageGeneration()) {
                str = null;
            }
            translate(lightningView, str, kt2Var.f8574);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$chooseSiteMode$3(LightningView lightningView, String str, int i2, mi1 mi1Var, View view, int i3, CharSequence charSequence) {
        if (i3 < 0) {
            return true;
        }
        int[] iArr = SITE_MODES;
        if (i3 >= iArr.length) {
            return true;
        }
        applySiteMode(lightningView, str, iArr[i3], i2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$keepBarWhile$11(Runnable runnable, DialogInterface dialogInterface) {
        this.dialogOpen = false;
        if (runnable != null) {
            runnable.run();
        }
        this.bar.resumeAutoHide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onMenuTranslate$0(ox0 ox0Var, LightningView lightningView) {
        ox0Var.f10928 = true;
        persist(ox0Var);
        translateCurrentPage(lightningView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onMoreClicked$1(LightningView lightningView, String str, MenuItem menuItem) {
        onMenuItem(lightningView, menuItem.getItemId(), str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onMoreClicked$2(PopupMenu popupMenu) {
        if (this.dialogOpen) {
            return;
        }
        this.bar.resumeAutoHide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setSiteMode$12(WebsiteSettingsInfo websiteSettingsInfo) {
        try {
            d43.m4216(websiteSettingsInfo);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$translateCurrentPage$5(LightningView lightningView, int i2, String str, String str2) {
        if (isUsable(lightningView, i2)) {
            if (str2 == null || !PageTranslator.isSameLang(str2, str)) {
                translate(lightningView, str2, str);
            } else {
                showMessage(lightningView, str2, this.activity.getString(R.string.translate_bar_already_in, name(str)), this.activity.getString(R.string.language), true, new c1(0, this, lightningView, str2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$translateCurrentPage$6(final LightningView lightningView, final int i2, boolean z, String str) {
        if (isUsable(lightningView, i2)) {
            final String targetLanguage = targetLanguage(lightningView);
            if (z) {
                showLanguages(lightningView, lightningView.getTranslationSourceLanguage(), str != null ? str : targetLanguage, true, false, OFFER_MS);
            } else {
                withSourceLanguage(lightningView, new ValueCallback() { // from class: acr.browser.lightning.activity.e1
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        this.lambda$translateCurrentPage$5(lightningView, i2, targetLanguage, (String) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$withSourceLanguage$7(int i2, LightningView lightningView, ValueCallback valueCallback, String str) {
        String normalizeLanguageTag = str != null ? PageTranslator.normalizeLanguageTag(str.replace("\"", "").trim()) : null;
        if (i2 == lightningView.getTranslationPageGeneration()) {
            lightningView.setTranslationSourceLanguage(normalizeLanguageTag);
        }
        valueCallback.onReceiveValue(normalizeLanguageTag);
    }

    private static String name(String str) {
        return d43.m4429(PageTranslator.getLanguageName(str), str);
    }

    private void onMenuItem(LightningView lightningView, int i2, String str) {
        if (i2 == 1) {
            lambda$translateCurrentPage$4(lightningView, this.source);
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                keepBarWhile(idm.internet.download.manager.a.m10880(this.activity), null);
            }
        } else if (str != null) {
            chooseSiteMode(lightningView, str);
        }
    }

    private static void persist(ox0 ox0Var) {
        p7 m8078 = p7.m8078();
        Objects.requireNonNull(ox0Var);
        m8078.m8122(new ht2(ox0Var, 1));
    }

    private static void setSiteMode(String str, int i2) {
        WebsiteSettingsInfo m4679 = d43.m4679(str, false);
        if (m4679 == null) {
            if (i2 == -1) {
                return;
            }
            m4679 = new WebsiteSettingsInfo();
            m4679.setDomain(str);
        }
        m4679.setPageTranslation(i2);
        p7.m8078().m8122(new s(m4679, 2));
    }

    private void showLanguages(LightningView lightningView, String str, String str2, boolean z, boolean z2, long j) {
        if (lightningView == this.activity.getCurrentTab()) {
            this.barTab = new WeakReference<>(lightningView);
            this.source = str;
            this.target = str2;
            this.translated = z;
            this.busy = z2;
            this.messageAction = null;
            this.activity.hideSnackForTranslationBar();
            TranslateBarView translateBarView = this.bar;
            String name = str != null ? name(str) : this.activity.getString(R.string.translate_bar_original);
            String name2 = name(str2);
            if (this.manual) {
                j = 0;
            }
            translateBarView.showLanguages(name, name2, z, z2, j);
            if (z2) {
                this.bar.announceForAccessibility(this.activity.getString(R.string.translating));
            }
        }
    }

    private void showMessage(LightningView lightningView, String str, CharSequence charSequence, CharSequence charSequence2, boolean z, Runnable runnable) {
        if (lightningView == this.activity.getCurrentTab()) {
            this.barTab = new WeakReference<>(lightningView);
            this.source = str;
            this.target = null;
            this.translated = false;
            this.busy = false;
            this.messageAction = runnable;
            this.activity.hideSnackForTranslationBar();
            this.bar.showMessage(charSequence, charSequence2, z, this.manual ? 0L : OFFER_MS);
            this.bar.announceForAccessibility(charSequence);
        }
    }

    private void showOriginal(LightningView lightningView) {
        if ((!this.translated && !this.busy) || this.target == null || lightningView.getWebView() == null) {
            return;
        }
        lightningView.setTranslationRequested(true);
        showLanguages(lightningView, this.source, this.target, false, false, RESULT_MS);
        PageTranslator.revertTranslation(lightningView);
    }

    private static int siteModeIndex(String str) {
        int i2 = 0;
        WebsiteSettingsInfo m4679 = d43.m4679(str, false);
        int pageTranslation = m4679 != null ? m4679.getPageTranslation() : -1;
        while (true) {
            int[] iArr = SITE_MODES;
            if (i2 >= iArr.length) {
                return -1;
            }
            if (iArr[i2] == pageTranslation) {
                return i2;
            }
            i2++;
        }
    }

    private String targetLanguage(LightningView lightningView) {
        return PageTranslator.getTargetLanguage(lightningView, d43.m4567(this.activity));
    }

    private void translate(LightningView lightningView, String str, String str2) {
        if (lightningView.getWebView() != null) {
            lightningView.setTranslationRequested(true);
            showLanguages(lightningView, str, str2, false, true, 0L);
            PageTranslator.translatePage(lightningView, str2);
        }
    }

    private void translateCurrentPage(LightningView lightningView) {
        EWebView webView = lightningView.getWebView();
        if (webView != null) {
            PageTranslator.getPageTranslationStatus(webView, new j0(lightningView.getTranslationPageGeneration(), this, lightningView));
        }
    }

    private void translateOfferedPage(LightningView lightningView) {
        String str;
        if (this.translated || this.busy || (str = this.target) == null) {
            return;
        }
        translate(lightningView, this.source, str);
    }

    private void withSourceLanguage(final LightningView lightningView, final ValueCallback<String> valueCallback) {
        EWebView webView = lightningView.getWebView();
        if (lightningView.isTranslationSourceDetected() || webView == null) {
            valueCallback.onReceiveValue(lightningView.getTranslationSourceLanguage());
        } else {
            final int translationPageGeneration = lightningView.getTranslationPageGeneration();
            rz0.m8934(webView, PageTranslator.getDetectLanguageJS(), new ValueCallback() { // from class: acr.browser.lightning.activity.b1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    TranslationBarController.lambda$withSourceLanguage$7(translationPageGeneration, lightningView, valueCallback, (String) obj);
                }
            });
        }
    }

    public void hide() {
        this.bar.hide();
        clear();
    }

    public boolean isShowing() {
        return this.bar.isShowing();
    }

    @Override // acr.browser.lightning.view.TranslateBarView.Listener
    public void onDismissed() {
        clear();
    }

    public void onMenuTranslate(LightningView lightningView) {
        if (lightningView == null || lightningView.getWebView() == null) {
            return;
        }
        String url = lightningView.getUrl();
        if (TextUtils.isEmpty(url) || ay2.m3571(url)) {
            BrowserActivity browserActivity = this.activity;
            d43.m4315(browserActivity, browserActivity.getString(R.string.invalid_page), 1);
            return;
        }
        this.manual = true;
        ox0 m4567 = d43.m4567(this.activity);
        if (m4567.f10928) {
            translateCurrentPage(lightningView);
        } else {
            showMessage(lightningView, null, this.activity.getString(R.string.translate_bar_consent), this.activity.getString(R.string.translate), false, new v(this, m4567, lightningView, 7));
        }
    }

    @Override // acr.browser.lightning.view.TranslateBarView.Listener
    public void onMessageActionClicked() {
        engage();
        Runnable runnable = this.messageAction;
        this.messageAction = null;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // acr.browser.lightning.view.TranslateBarView.Listener
    public void onMoreClicked(View view) {
        engage();
        LightningView barTab = barTab();
        if (barTab != null) {
            String url = barTab.getUrl();
            String m4508 = URLUtil.isNetworkUrl(url) ? d43.m4508(url) : null;
            PopupMenu popupMenu = new PopupMenu(this.activity, view);
            Menu menu = popupMenu.getMenu();
            menu.add(0, 1, 0, R.string.translate_bar_choose_language);
            int i2 = 2;
            if (!TextUtils.isEmpty(m4508)) {
                int siteModeIndex = siteModeIndex(m4508);
                BrowserActivity browserActivity = this.activity;
                menu.add(0, 2, 1, browserActivity.getString(R.string.translate_bar_this_site, siteModeIndex >= 0 ? browserActivity.getString(SITE_MODE_NAMES[siteModeIndex]) : m4508));
            }
            menu.add(0, 3, 2, R.string.translation_settings);
            popupMenu.setOnMenuItemClickListener(new s0(this, barTab, m4508, i2));
            popupMenu.setOnDismissListener(new j(this, 3));
            this.bar.pauseAutoHide();
            popupMenu.show();
        }
    }

    public void onOffer(LightningView lightningView, String str) {
        if (isBarTab(lightningView) && this.busy) {
            return;
        }
        showLanguages(lightningView, str, targetLanguage(lightningView), false, false, OFFER_MS);
    }

    public void onPageChanged(LightningView lightningView) {
        if (isBarTab(lightningView)) {
            hide();
        }
    }

    public void onRequested(LightningView lightningView, String str, boolean z) {
        lightningView.setTranslationRequested(true);
        if (z) {
            showLanguages(lightningView, str, targetLanguage(lightningView), false, true, 0L);
        }
    }

    public void onResult(LightningView lightningView, boolean z, String str) {
        int errorMessage = PageTranslator.getErrorMessage(str);
        if (errorMessage != 0 && lightningView == this.activity.getCurrentTab()) {
            BrowserActivity browserActivity = this.activity;
            d43.m4315(browserActivity, browserActivity.getString(errorMessage), 1);
        }
        if (isBarTab(lightningView) && this.bar.isShowing() && this.messageAction == null) {
            String str2 = this.target;
            if (str2 == null) {
                str2 = targetLanguage(lightningView);
            }
            String str3 = str2;
            showLanguages(lightningView, lightningView.getTranslationSourceLanguage() != null ? lightningView.getTranslationSourceLanguage() : this.source, str3, z, false, errorMessage != 0 ? ERROR_MS : RESULT_MS);
            if (errorMessage == 0) {
                TranslateBarView translateBarView = this.bar;
                BrowserActivity browserActivity2 = this.activity;
                translateBarView.announceForAccessibility(z ? browserActivity2.getString(R.string.translate_bar_translated_to, name(str3)) : browserActivity2.getString(R.string.translate_bar_showing_original));
            }
        }
    }

    @Override // acr.browser.lightning.view.TranslateBarView.Listener
    public void onShowOriginalClicked() {
        engage();
        LightningView barTab = barTab();
        if (barTab != null) {
            showOriginal(barTab);
        }
    }

    @Override // acr.browser.lightning.view.TranslateBarView.Listener
    public void onTargetLongClicked() {
        engage();
        LightningView barTab = barTab();
        if (barTab != null) {
            lambda$translateCurrentPage$4(barTab, this.source);
        }
    }

    @Override // acr.browser.lightning.view.TranslateBarView.Listener
    public void onTranslateClicked() {
        String str;
        engage();
        LightningView barTab = barTab();
        if (barTab == null || this.translated || this.busy || (str = this.target) == null) {
            return;
        }
        translate(barTab, this.source, str);
    }
}
