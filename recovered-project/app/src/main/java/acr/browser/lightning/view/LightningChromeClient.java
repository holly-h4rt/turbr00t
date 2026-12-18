package acr.browser.lightning.view;

import acr.browser.lightning.activity.SettingsActivity;
import acr.browser.lightning.activity.TabsManager;
import acr.browser.lightning.activity.WebSiteSettingsActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.bottomsheets.PopupBottomSheet;
import acr.browser.lightning.browser.BrowserPresenter;
import acr.browser.lightning.controller.UIController;
import acr.browser.lightning.database.passwords.PasswordAutofillManager;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.Preconditions;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.turbr00t.idm.R;
import i.a52;
import i.ai;
import i.bb1;
import i.c01;
import i.cz;
import i.d43;
import i.e10;
import i.ei1;
import i.f30;
import i.fd1;
import i.fv1;
import i.li1;
import i.m30;
import i.m9;
import i.mi1;
import i.mz;
import i.om2;
import i.ox0;
import i.p7;
import i.rz0;
import i.t80;
import i.u02;
import i.yw1;
import idm.internet.download.manager.AppSettingInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LightningChromeClient extends WebChromeClient {
    private static final String TAG = "WebChromeClient1DM";
    private final Activity mActivity;
    private final AdBlock mAdBlock;
    private final LightningView mLightningView;
    private final UIController mUIController;
    private WClient mWClient;
    private static final String[] LOCATION_PERMISSION = {"android.permission.ACCESS_FINE_LOCATION"};
    private static final String[] CAMERA_PERMISSION = {"android.permission.CAMERA"};
    private static final String[] MICROPHONE_PERMISSION = {"android.permission.RECORD_AUDIO"};
    private boolean firstTime = true;
    private final List<String> preventAlertPages = new ArrayList();
    private final Map<String, List<PermissionRequest>> pendingDrmPermissionRequests = new HashMap();
    private final Map<String, mi1> pendingDrmPermissionDialogs = new HashMap();
    private final Map<String, Boolean> pageDrmPermissionDecisions = new HashMap();

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningChromeClient$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends DismissListener {
        final /* synthetic */ AtomicBoolean val$clicked;
        final /* synthetic */ AtomicBoolean val$closeTab;
        final /* synthetic */ String val$page;
        final /* synthetic */ JsResult val$result;

        public AnonymousClass1(AtomicBoolean atomicBoolean, String str, AtomicBoolean atomicBoolean2, JsResult jsResult) {
            r2 = atomicBoolean;
            r3 = str;
            r4 = atomicBoolean2;
            r5 = jsResult;
        }

        @Override // acr.browser.lightning.view.DismissListener
        public void onDialogDismiss(DialogInterface dialogInterface) {
            if (r2.get()) {
                return;
            }
            if (dialogInterface instanceof mi1) {
                mi1 mi1Var = (mi1) dialogInterface;
                if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
                    LightningChromeClient.this.preventAlertPages.add(r3);
                }
            }
            if (r4.get()) {
                return;
            }
            r5.cancel();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningChromeClient$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends DismissListener {
        final /* synthetic */ AtomicBoolean val$clicked;
        final /* synthetic */ AtomicBoolean val$closeTab;
        final /* synthetic */ String val$page;
        final /* synthetic */ JsResult val$result;

        public AnonymousClass2(AtomicBoolean atomicBoolean, String str, AtomicBoolean atomicBoolean2, JsResult jsResult) {
            r2 = atomicBoolean;
            r3 = str;
            r4 = atomicBoolean2;
            r5 = jsResult;
        }

        @Override // acr.browser.lightning.view.DismissListener
        public void onDialogDismiss(DialogInterface dialogInterface) {
            if (r2.get()) {
                return;
            }
            if (dialogInterface instanceof mi1) {
                mi1 mi1Var = (mi1) dialogInterface;
                if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
                    LightningChromeClient.this.preventAlertPages.add(r3);
                }
            }
            if (r4.get()) {
                return;
            }
            r5.cancel();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningChromeClient$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends fv1 {
        final /* synthetic */ PermissionRequest val$request;

        public AnonymousClass3(PermissionRequest permissionRequest) {
            r2 = permissionRequest;
        }

        @Override // i.fv1
        public void onDenied(String str) {
            r2.deny();
            LightningChromeClient lightningChromeClient = LightningChromeClient.this;
            lightningChromeClient.showAccessBlockedMessage(6, lightningChromeClient.mActivity.getString(R.string.x_permission_denied, LightningChromeClient.this.mActivity.getString(R.string.permission_microphone)));
        }

        @Override // i.fv1
        public void onGranted() {
            r2.grant(new String[]{"android.webkit.resource.AUDIO_CAPTURE"});
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningChromeClient$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 extends fv1 {
        final /* synthetic */ PermissionRequest val$request;

        public AnonymousClass4(PermissionRequest permissionRequest) {
            r2 = permissionRequest;
        }

        @Override // i.fv1
        public void onDenied(String str) {
            r2.deny();
            LightningChromeClient lightningChromeClient = LightningChromeClient.this;
            lightningChromeClient.showAccessBlockedMessage(6, lightningChromeClient.mActivity.getString(R.string.x_permission_denied, LightningChromeClient.this.mActivity.getString(R.string.permission_microphone)));
        }

        @Override // i.fv1
        public void onGranted() {
            r2.grant(new String[]{"android.webkit.resource.AUDIO_CAPTURE"});
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningChromeClient$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 extends fv1 {
        final /* synthetic */ PermissionRequest val$request;

        public AnonymousClass5(PermissionRequest permissionRequest) {
            r2 = permissionRequest;
        }

        @Override // i.fv1
        public void onDenied(String str) {
            r2.deny();
            LightningChromeClient lightningChromeClient = LightningChromeClient.this;
            lightningChromeClient.showAccessBlockedMessage(5, lightningChromeClient.mActivity.getString(R.string.x_permission_denied, LightningChromeClient.this.mActivity.getString(R.string.permission_camera)));
        }

        @Override // i.fv1
        public void onGranted() {
            r2.grant(new String[]{"android.webkit.resource.VIDEO_CAPTURE"});
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningChromeClient$6 */
    /* loaded from: classes.dex */
    public class AnonymousClass6 extends fv1 {
        final /* synthetic */ PermissionRequest val$request;

        public AnonymousClass6(PermissionRequest permissionRequest) {
            r2 = permissionRequest;
        }

        @Override // i.fv1
        public void onDenied(String str) {
            r2.deny();
            LightningChromeClient lightningChromeClient = LightningChromeClient.this;
            lightningChromeClient.showAccessBlockedMessage(5, lightningChromeClient.mActivity.getString(R.string.x_permission_denied, LightningChromeClient.this.mActivity.getString(R.string.permission_camera)));
        }

        @Override // i.fv1
        public void onGranted() {
            r2.grant(new String[]{"android.webkit.resource.VIDEO_CAPTURE"});
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningChromeClient$7 */
    /* loaded from: classes.dex */
    public class AnonymousClass7 extends fv1 {
        final /* synthetic */ GeolocationPermissions.Callback val$callback;
        final /* synthetic */ String val$origin;

        public AnonymousClass7(GeolocationPermissions.Callback callback, String str) {
            r2 = callback;
            r3 = str;
        }

        @Override // i.fv1
        public void onDenied(String str) {
            r2.invoke(r3, false, false);
            LightningChromeClient lightningChromeClient = LightningChromeClient.this;
            lightningChromeClient.showAccessBlockedMessage(7, lightningChromeClient.mActivity.getString(R.string.x_permission_denied, LightningChromeClient.this.mActivity.getString(R.string.permission_location)));
        }

        @Override // i.fv1
        public void onGranted() {
            r2.invoke(r3, true, false);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningChromeClient$8 */
    /* loaded from: classes.dex */
    public class AnonymousClass8 extends fv1 {
        final /* synthetic */ GeolocationPermissions.Callback val$callback;
        final /* synthetic */ String val$origin;

        public AnonymousClass8(GeolocationPermissions.Callback callback, String str) {
            r2 = callback;
            r3 = str;
        }

        @Override // i.fv1
        public void onDenied(String str) {
            r2.invoke(r3, false, false);
            LightningChromeClient lightningChromeClient = LightningChromeClient.this;
            lightningChromeClient.showAccessBlockedMessage(7, lightningChromeClient.mActivity.getString(R.string.x_permission_denied, LightningChromeClient.this.mActivity.getString(R.string.permission_location)));
        }

        @Override // i.fv1
        public void onGranted() {
            r2.invoke(r3, true, false);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.view.LightningChromeClient$9 */
    /* loaded from: classes.dex */
    public class AnonymousClass9 extends bb1 {
        final /* synthetic */ boolean val$isPopupProbably;
        final /* synthetic */ Message val$resultMsg;
        final /* synthetic */ Runnable val$runnable;
        final /* synthetic */ String val$sourceUrl;
        final /* synthetic */ String val$targetUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(c01 c01Var, boolean z, String str, String str2, Message message, Runnable runnable) {
            super(c01Var);
            r3 = z;
            r4 = str;
            r5 = str2;
            r6 = message;
            r7 = runnable;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
        
            if (r1 != null) goto L50;
         */
        @Override // i.xg0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public ai doInBackground() {
            ai aiVar;
            try {
                if (r3) {
                    aiVar = LightningChromeClient.this.mAdBlock.getPopupResponse(LightningChromeClient.this.mLightningView.getId(), r4, r5, true, LightningChromeClient.this.mAdBlock.isBlockAd(r4));
                    if (aiVar != null) {
                        if (!aiVar.f2738) {
                            if (aiVar.m3485()) {
                            }
                        }
                        return aiVar;
                    }
                } else {
                    aiVar = null;
                }
                ai popupResponse = LightningChromeClient.this.mAdBlock.getPopupResponse(LightningChromeClient.this.mLightningView.getId(), r4, r5, false, LightningChromeClient.this.mAdBlock.isBlockAd(r4));
                if (popupResponse == null || (!popupResponse.f2738 && !popupResponse.m3485())) {
                    HashMap hashMap = d43.O;
                }
                return popupResponse;
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // i.bb1
        public void onSuccess2(ai aiVar) {
            if (aiVar != null) {
                LightningChromeClient.this.mLightningView.addResource(aiVar);
                if (aiVar.f2738) {
                    try {
                        ((WebView.WebViewTransport) r6.obj).setWebView(null);
                        r6.sendToTarget();
                        try {
                            int i2 = aiVar.f2731.f2541 == u02.popup ? 0 : 1;
                            LightningChromeClient lightningChromeClient = LightningChromeClient.this;
                            lightningChromeClient.showAccessBlockedMessage(i2, lightningChromeClient.mActivity.getString(R.string.x_is_blocked_by_adblocker, LightningChromeClient.this.mActivity.getString(i2 == 0 ? R.string.popup : R.string.action_new_tab)));
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    } catch (Throwable th) {
                        d43.m4315(LightningChromeClient.this.mActivity, th.getMessage(), 1);
                        return;
                    }
                }
            }
            r7.run();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class NewWindowHandler extends Handler {
        private final m9 newWindowRunnable;
        private String targetUrl;

        public NewWindowHandler(String str, m9 m9Var) {
            this.targetUrl = str;
            this.newWindowRunnable = m9Var;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                String str = (String) message.getData().get("url");
                if (!TextUtils.isEmpty(str)) {
                    this.targetUrl = str;
                }
            } catch (Throwable unused) {
            }
            try {
                m9 m9Var = this.newWindowRunnable;
                z zVar = (z) m9Var;
                zVar.f579.lambda$continuePopupWindow$30(zVar.f578, zVar.f580, zVar.f577, zVar.f575, zVar.f576, this.targetUrl);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LightningChromeClient(Activity activity, LightningView lightningView, AdBlock adBlock) {
        this.mAdBlock = adBlock;
        Preconditions.checkNonNull(activity);
        Preconditions.checkNonNull(lightningView);
        this.mActivity = activity;
        this.mUIController = (UIController) activity;
        this.mLightningView = lightningView;
    }

    private boolean addPendingDrmPermissionRequest(String str, PermissionRequest permissionRequest) {
        List<PermissionRequest> list = this.pendingDrmPermissionRequests.get(str);
        if (list != null) {
            list.add(permissionRequest);
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(permissionRequest);
        this.pendingDrmPermissionRequests.put(str, arrayList);
        return true;
    }

    private static void cacheFavicon(String str, Bitmap bitmap, Context context) {
        if (bitmap == null || str == null) {
            return;
        }
        Uri parse = Uri.parse(str);
        if (parse.getHost() != null) {
            p7.m8078().m8122(new IconCacheTask(parse, bitmap, BrowserApp.get(context)));
        }
    }

    private boolean continuePopupWindow(WebView webView, boolean z, Message message, yw1 yw1Var) {
        try {
            String url = webView.getUrl();
            WebView.HitTestResult hitTestResult = webView.getHitTestResult();
            String extra = hitTestResult != null ? hitTestResult.getExtra() : null;
            if (!TextUtils.isEmpty(extra)) {
                extra = e10.m5035(url, extra);
            }
            String str = extra;
            boolean z2 = hitTestResult != null && hitTestResult.getType() == 0;
            if (this.mLightningView.getLightningWebClient().getJavascriptBooleanData(LightningView.DISABLE_NEW_WINDOW_ALLOW_1DM) && !TextUtils.isEmpty(str)) {
                try {
                    String m4508 = d43.m4508(str);
                    if (!"apps2sd.info".equals(m4508)) {
                        if (!"play.google.com".equals(m4508)) {
                            return false;
                        }
                        if (!d43.m4273(Uri.parse(str).getQueryParameter("id"), "idm.internet.download.manager", "idm.internet.download.manager.adm.lite", "com.turbr00t.idm")) {
                            return false;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            boolean z3 = z2;
            z zVar = new z(this, z, yw1Var, z3, url, message);
            if (hitTestResult == null || hitTestResult.getType() != 8) {
                lambda$continuePopupWindow$30(z, yw1Var, z3, url, message, str);
            } else {
                webView.requestFocusNodeHref(new NewWindowHandler(str, zVar).obtainMessage());
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    private void handleCameraRequest(PermissionRequest permissionRequest) {
        int i2;
        Integer num;
        String m4508 = d43.m4508(permissionRequest.getOrigin().toString());
        int intValue = (TextUtils.isEmpty(m4508) || (num = (Integer) d43.f4170.get(m4508)) == null) ? 0 : num.intValue();
        if (intValue == 1) {
            permissionRequest.deny();
            return;
        }
        ox0 m4567 = d43.m4567(this.mActivity);
        boolean isIncognito = this.mLightningView.isIncognito();
        m4567.getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(m4508, true);
        if (m4679 == null || (i2 = m4679.getCameraAccess(isIncognito)) == -1) {
            i2 = isIncognito ? m4567.f11311 : m4567.f10954;
        }
        if (i2 == 0 && intValue != 2) {
            permissionRequest.deny();
            showAccessBlockedMessage(5, null);
            return;
        }
        if (i2 == 2 || intValue == 2) {
            t80.m9254().m9263(this.mActivity, CAMERA_PERMISSION, new fv1() { // from class: acr.browser.lightning.view.LightningChromeClient.5
                final /* synthetic */ PermissionRequest val$request;

                public AnonymousClass5(PermissionRequest permissionRequest2) {
                    r2 = permissionRequest2;
                }

                @Override // i.fv1
                public void onDenied(String str) {
                    r2.deny();
                    LightningChromeClient lightningChromeClient = LightningChromeClient.this;
                    lightningChromeClient.showAccessBlockedMessage(5, lightningChromeClient.mActivity.getString(R.string.x_permission_denied, LightningChromeClient.this.mActivity.getString(R.string.permission_camera)));
                }

                @Override // i.fv1
                public void onGranted() {
                    r2.grant(new String[]{"android.webkit.resource.VIDEO_CAPTURE"});
                }
            });
            return;
        }
        ei1 ei1Var = new ei1(this.mActivity);
        Activity activity = this.mActivity;
        ei1Var.title(activity.getString(R.string.x_request, activity.getString(R.string.camera_access)));
        ei1Var.titleRightIcon(d43.m4716(this.mActivity) ? R.drawable.ic_action_settings_small_dark : R.drawable.ic_action_settings_small_light, new w(0, this, m4508));
        ei1Var.items(this.mActivity.getString(R.string.remember_my_choice_for_this_website)).itemsCallbackMultiChoice(new Integer[]{0}, new h(9));
        Activity activity2 = this.mActivity;
        CharSequence m4327 = d43.m4327(activity2.getString(R.string.website_request_access_message, m4508, activity2.getString(R.string.permission_camera)));
        Activity activity3 = this.mActivity;
        ei1Var.content(TextUtils.concat(m4327, "\n\n", d43.m4451(activity3, R.string.website_request_access_message_note, m4508, activity3.getString(R.string.website_permissions)))).cancelable(false).autoDismiss(false).positiveText(this.mActivity.getString(R.string.action_allow)).negativeText(this.mActivity.getString(R.string.action_block)).neutralText(R.string.settings).onPositive(new y(this, permissionRequest2, m4508, 0)).onNeutral(new s(this, 1)).onNegative(new y(this, permissionRequest2, m4508, 1));
        ei1Var.show();
    }

    private void handleDRMRequest(PermissionRequest permissionRequest) {
        final int i2;
        Boolean bool;
        Cursor cursor;
        final String m4508 = d43.m4508(permissionRequest.getOrigin().toString());
        if (TextUtils.isEmpty(m4508)) {
            super.onPermissionRequest(permissionRequest);
            return;
        }
        ox0 m4567 = d43.m4567(this.mActivity);
        m4567.getClass();
        final int i3 = 1;
        WebsiteSettingsInfo m4679 = d43.m4679(m4508, true);
        int i4 = -1;
        if (m4679 == null || (i2 = m4679.getDrmHandling()) == -1) {
            i2 = m4567.f11240;
        }
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3 && i2 != 4) {
                permissionRequest.deny();
                return;
            }
            if (i2 != 2 ? (bool = (Boolean) d43.f4179.get(m4508)) != null : (bool = this.pageDrmPermissionDecisions.get(m4508)) != null) {
                resolveDrmPermissionRequest(permissionRequest, bool.booleanValue());
                return;
            }
            final int i5 = 0;
            if (i2 == 4) {
                try {
                    cursor = ((cz) ((om2) mz.m7342(this.mActivity.getApplicationContext()).f9939).f10826).getReadableDatabase().rawQuery("select selected from protected_content_consent where host = ?", new String[]{m4508});
                    try {
                        if (cursor.moveToNext()) {
                            i4 = cursor.getInt(cursor.getColumnIndex("selected"));
                        }
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    cursor = null;
                }
                d43.m4385(cursor);
                if (i4 != 1) {
                    if (i4 == 0) {
                        resolveDrmPermissionRequest(permissionRequest, false);
                        return;
                    }
                }
            }
            if (addPendingDrmPermissionRequest(m4508, permissionRequest)) {
                this.pendingDrmPermissionDialogs.put(m4508, new ei1(this.mActivity).cancelable(false).autoDismiss(false).title(R.string.drm_protected_video_handling).titleRightIcon(d43.m4716(this.mActivity) ? R.drawable.ic_action_settings_small_dark : R.drawable.ic_action_settings_small_light, new s(this, 0)).content(TextUtils.concat(d43.m4451(this.mActivity, R.string.play_protected_content, m4508), "\n\n", d43.m4453(this.mActivity, R.string.play_protected_content_new, R.string.action_block, R.string.action_allow, R.string.drm_protected_video_handling, R.string.settings_advanced))).positiveText(this.mActivity.getString(R.string.action_allow)).negativeText(this.mActivity.getString(R.string.action_block)).neutralText(R.string.site_settings).onPositive(new li1(this) { // from class: acr.browser.lightning.view.x

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ LightningChromeClient f568;

                    {
                        this.f568 = this;
                    }

                    @Override // i.li1
                    public final void onClick(mi1 mi1Var, m30 m30Var) {
                        int i6 = i5;
                        int i7 = i2;
                        String str = m4508;
                        LightningChromeClient lightningChromeClient = this.f568;
                        if (i6 != 0) {
                            lightningChromeClient.lambda$handleDRMRequest$12(str, i7, mi1Var, m30Var);
                        } else {
                            lightningChromeClient.lambda$handleDRMRequest$9(str, i7, mi1Var, m30Var);
                        }
                    }
                }).onNeutral(new w(2, this, m4508)).onNegative(new li1(this) { // from class: acr.browser.lightning.view.x

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ LightningChromeClient f568;

                    {
                        this.f568 = this;
                    }

                    @Override // i.li1
                    public final void onClick(mi1 mi1Var, m30 m30Var) {
                        int i6 = i3;
                        int i7 = i2;
                        String str = m4508;
                        LightningChromeClient lightningChromeClient = this.f568;
                        if (i6 != 0) {
                            lightningChromeClient.lambda$handleDRMRequest$12(str, i7, mi1Var, m30Var);
                        } else {
                            lightningChromeClient.lambda$handleDRMRequest$9(str, i7, mi1Var, m30Var);
                        }
                    }
                }).show());
                return;
            }
            return;
        }
        resolveDrmPermissionRequest(permissionRequest, true);
    }

    private void handleMicrophoneRequest(PermissionRequest permissionRequest) {
        Integer num;
        String m4508 = d43.m4508(permissionRequest.getOrigin().toString());
        int intValue = (TextUtils.isEmpty(m4508) || (num = (Integer) d43.f4160.get(m4508)) == null) ? 0 : num.intValue();
        if (intValue == 1) {
            permissionRequest.deny();
            return;
        }
        ox0 m4567 = d43.m4567(this.mActivity);
        boolean isIncognito = this.mLightningView.isIncognito();
        m4567.getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(m4508, true);
        int microphoneAccess = m4679 != null ? m4679.getMicrophoneAccess(isIncognito) : isIncognito ? m4567.f11309 : m4567.f10956;
        if (microphoneAccess == 0 && intValue != 2) {
            permissionRequest.deny();
            showAccessBlockedMessage(6, null);
            return;
        }
        if (microphoneAccess == 2 || intValue == 2) {
            t80.m9254().m9263(this.mActivity, MICROPHONE_PERMISSION, new fv1() { // from class: acr.browser.lightning.view.LightningChromeClient.3
                final /* synthetic */ PermissionRequest val$request;

                public AnonymousClass3(PermissionRequest permissionRequest2) {
                    r2 = permissionRequest2;
                }

                @Override // i.fv1
                public void onDenied(String str) {
                    r2.deny();
                    LightningChromeClient lightningChromeClient = LightningChromeClient.this;
                    lightningChromeClient.showAccessBlockedMessage(6, lightningChromeClient.mActivity.getString(R.string.x_permission_denied, LightningChromeClient.this.mActivity.getString(R.string.permission_microphone)));
                }

                @Override // i.fv1
                public void onGranted() {
                    r2.grant(new String[]{"android.webkit.resource.AUDIO_CAPTURE"});
                }
            });
            return;
        }
        ei1 ei1Var = new ei1(this.mActivity);
        Activity activity = this.mActivity;
        ei1Var.title(activity.getString(R.string.x_request, activity.getString(R.string.microphone_access)));
        ei1Var.titleRightIcon(d43.m4716(this.mActivity) ? R.drawable.ic_action_settings_small_dark : R.drawable.ic_action_settings_small_light, new w(3, this, m4508));
        ei1Var.items(this.mActivity.getString(R.string.remember_my_choice_for_this_website)).itemsCallbackMultiChoice(new Integer[]{0}, new h(11));
        Activity activity2 = this.mActivity;
        CharSequence m4327 = d43.m4327(activity2.getString(R.string.website_request_access_message, m4508, activity2.getString(R.string.permission_microphone)));
        Activity activity3 = this.mActivity;
        ei1Var.content(TextUtils.concat(m4327, "\n\n", d43.m4451(activity3, R.string.website_request_access_message_note, m4508, activity3.getString(R.string.website_permissions)))).cancelable(false).autoDismiss(false).positiveText(this.mActivity.getString(R.string.action_allow)).negativeText(this.mActivity.getString(R.string.action_block)).neutralText(R.string.settings).onPositive(new y(this, permissionRequest2, m4508, 2)).onNeutral(new s(this, 3)).onNegative(new y(this, permissionRequest2, m4508, 3));
        ei1Var.show();
    }

    private boolean isCameraRequest(String[] strArr) {
        if (strArr == null || (strArr.length) == 0) {
            return false;
        }
        for (String str : strArr) {
            if (d43.m4431(str, "android.webkit.resource.VIDEO_CAPTURE")) {
                return true;
            }
        }
        return false;
    }

    private boolean isDRMRequest(String[] strArr) {
        if (strArr == null || (strArr.length) == 0) {
            return false;
        }
        for (String str : strArr) {
            if (d43.m4431(str, "android.webkit.resource.PROTECTED_MEDIA_ID")) {
                return true;
            }
        }
        return false;
    }

    private boolean isMicrophoneRequest(String[] strArr) {
        if (strArr == null || (strArr.length) == 0) {
            return false;
        }
        for (String str : strArr) {
            if (d43.m4431(str, "android.webkit.resource.AUDIO_CAPTURE")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$continuePopupWindow$29(String str, boolean z, yw1 yw1Var, String str2, Message message) {
        boolean z2;
        Message message2;
        boolean z3;
        LightningChromeClient lightningChromeClient;
        String str3;
        String str4;
        Message message3;
        String str5;
        ox0 m4567 = d43.m4567(this.mActivity);
        m4567.getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            if (m4679.getNewTabBackground() == 1) {
                z2 = true;
            } else if (m4679.getNewTabBackground() == 0) {
                z2 = false;
            }
            Activity activity = this.mActivity;
            if (z) {
                message2 = message;
                if (d43.m4567(activity).m7931(str, true)) {
                    z3 = false;
                    lightningChromeClient = this;
                    str3 = str;
                    str4 = str2;
                    message3 = message2;
                    str5 = this.mActivity.getString(R.string.new_tab_alert) + "!";
                    lightningChromeClient.showPopupBottomSheet(str3, str4, str5, message3, z3);
                    return;
                }
                this.mUIController.onCreateWindow(this.mLightningView, str, message2, false, z2);
                return;
            }
            int m7915 = d43.m4567(activity).m7915(str);
            if (m7915 > 0 && d43.m4276(str)) {
                m7915 = 2;
            }
            if (m7915 == 5 || (yw1Var != null && (m7915 == 3 || m7915 == 4))) {
                Activity activity2 = this.mActivity;
                showAccessBlockedMessage(0, activity2.getString(R.string.x_is_blocked_by_popup_blocker, activity2.getString(R.string.popup)));
                return;
            }
            if (m7915 != 2 && m7915 != 4 && (yw1Var == null || m7915 != 1)) {
                if (!d43.m4567(this.mActivity).m7931(str, true)) {
                    message2 = message;
                    this.mUIController.onCreateWindow(this.mLightningView, str, message2, false, z2);
                    return;
                } else {
                    showPopupBottomSheet(str, str2, this.mActivity.getString(R.string.popup_alert) + "!", message, true);
                    return;
                }
            }
            z3 = true;
            lightningChromeClient = this;
            str4 = str2;
            message3 = message;
            str5 = this.mActivity.getString(R.string.popup_alert) + "!";
            str3 = str;
            lightningChromeClient.showPopupBottomSheet(str3, str4, str5, message3, z3);
            return;
        }
        z2 = m4567.f11153;
        Activity activity3 = this.mActivity;
        if (z) {
        }
    }

    public void lambda$continuePopupWindow$30(boolean z, final yw1 yw1Var, boolean z2, String str, final Message message, String str2) {
        String str3;
        String str4;
        final boolean z3 = (z && yw1Var == null && !z2) ? false : true;
        if (yw1Var != null) {
            String m4429 = d43.m4429(str, yw1Var.f17000);
            str4 = d43.m4429(yw1Var.f17002, str2);
            str3 = m4429;
        } else {
            str3 = str;
            str4 = str2;
        }
        final String m44292 = d43.m4429(str4, this.mLightningView.getClickHitResult().getUrl());
        this.mLightningView.resetHitResult(true);
        final String str5 = str3;
        Runnable runnable = new Runnable() { // from class: acr.browser.lightning.view.b0
            @Override // java.lang.Runnable
            public final void run() {
                LightningChromeClient.this.lambda$continuePopupWindow$29(str5, z3, yw1Var, m44292, message);
            }
        };
        if (TextUtils.isEmpty(m44292)) {
            LightningView lightningView = this.mLightningView;
            ai aiVar = new ai();
            aiVar.f2731 = a52.m3332(lightningView.getId(), str3, d43.m4429(m44292), null, null, null, null, Boolean.valueOf(z3), Boolean.valueOf(!z3), null, null, null, null);
            lightningView.addResource(aiVar);
        } else if (!d43.m4276(str3)) {
            new bb1(this.mUIController.getLoadingOverlaySubject()) { // from class: acr.browser.lightning.view.LightningChromeClient.9
                final /* synthetic */ boolean val$isPopupProbably;
                final /* synthetic */ Message val$resultMsg;
                final /* synthetic */ Runnable val$runnable;
                final /* synthetic */ String val$sourceUrl;
                final /* synthetic */ String val$targetUrl;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass9(c01 c01Var, final boolean z32, String str32, final String m442922, final Message message2, Runnable runnable2) {
                    super(c01Var);
                    r3 = z32;
                    r4 = str32;
                    r5 = m442922;
                    r6 = message2;
                    r7 = runnable2;
                }

                /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
                
                    if (r1 != null) goto L50;
                 */
                @Override // i.xg0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public ai doInBackground() {
                    ai aiVar2;
                    try {
                        if (r3) {
                            aiVar2 = LightningChromeClient.this.mAdBlock.getPopupResponse(LightningChromeClient.this.mLightningView.getId(), r4, r5, true, LightningChromeClient.this.mAdBlock.isBlockAd(r4));
                            if (aiVar2 != null) {
                                if (!aiVar2.f2738) {
                                    if (aiVar2.m3485()) {
                                    }
                                }
                                return aiVar2;
                            }
                        } else {
                            aiVar2 = null;
                        }
                        ai popupResponse = LightningChromeClient.this.mAdBlock.getPopupResponse(LightningChromeClient.this.mLightningView.getId(), r4, r5, false, LightningChromeClient.this.mAdBlock.isBlockAd(r4));
                        if (popupResponse == null || (!popupResponse.f2738 && !popupResponse.m3485())) {
                            HashMap hashMap = d43.O;
                        }
                        return popupResponse;
                    } catch (Throwable unused) {
                        return null;
                    }
                }

                @Override // i.bb1
                public void onSuccess2(ai aiVar2) {
                    if (aiVar2 != null) {
                        LightningChromeClient.this.mLightningView.addResource(aiVar2);
                        if (aiVar2.f2738) {
                            try {
                                ((WebView.WebViewTransport) r6.obj).setWebView(null);
                                r6.sendToTarget();
                                try {
                                    int i2 = aiVar2.f2731.f2541 == u02.popup ? 0 : 1;
                                    LightningChromeClient lightningChromeClient = LightningChromeClient.this;
                                    lightningChromeClient.showAccessBlockedMessage(i2, lightningChromeClient.mActivity.getString(R.string.x_is_blocked_by_adblocker, LightningChromeClient.this.mActivity.getString(i2 == 0 ? R.string.popup : R.string.action_new_tab)));
                                    return;
                                } catch (Throwable unused) {
                                    return;
                                }
                            } catch (Throwable th) {
                                d43.m4315(LightningChromeClient.this.mActivity, th.getMessage(), 1);
                                return;
                            }
                        }
                    }
                    r7.run();
                }
            }.execute();
            return;
        }
        runnable2.run();
    }

    public /* synthetic */ void lambda$handleCameraRequest$18(String str, mi1 mi1Var, View view) {
        Intent intent = new Intent(this.mActivity, (Class<?>) WebSiteSettingsActivity.class);
        intent.putExtra("extra_domain", str);
        intent.putExtra("ext_highlight_keys", new int[]{41, 44});
        this.mActivity.startActivity(intent);
    }

    public static /* synthetic */ boolean lambda$handleCameraRequest$19(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return true;
    }

    public void lambda$handleCameraRequest$20(PermissionRequest permissionRequest, String str, mi1 mi1Var, m30 m30Var) {
        t80.m9254().m9263(this.mActivity, CAMERA_PERMISSION, new fv1() { // from class: acr.browser.lightning.view.LightningChromeClient.6
            final /* synthetic */ PermissionRequest val$request;

            public AnonymousClass6(PermissionRequest permissionRequest2) {
                r2 = permissionRequest2;
            }

            @Override // i.fv1
            public void onDenied(String str2) {
                r2.deny();
                LightningChromeClient lightningChromeClient = LightningChromeClient.this;
                lightningChromeClient.showAccessBlockedMessage(5, lightningChromeClient.mActivity.getString(R.string.x_permission_denied, LightningChromeClient.this.mActivity.getString(R.string.permission_camera)));
            }

            @Override // i.fv1
            public void onGranted() {
                r2.grant(new String[]{"android.webkit.resource.VIDEO_CAPTURE"});
            }
        });
        if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
            HashMap hashMap = d43.O;
            if (!TextUtils.isEmpty(str)) {
                d43.f4170.put(str, 2);
            }
        }
        mi1Var.dismiss();
    }

    public void lambda$handleCameraRequest$21(mi1 mi1Var, m30 m30Var) {
        Bundle bundle = new Bundle();
        AppSettingInfo appSettingInfo = new AppSettingInfo();
        appSettingInfo.f17542 = 0;
        appSettingInfo.f17543 = 3;
        bundle.putParcelable("ext_app_setting", appSettingInfo);
        this.mActivity.startActivityForResult(new Intent(this.mActivity, (Class<?>) SettingsActivity.class).putExtra(":android:show_fragment", SettingsActivity.TAB_WEBSITE_PERMISSION_FRAGMENT_NAME).putExtra(":android:show_fragment_args", bundle), 148);
    }

    public void lambda$handleCameraRequest$22(PermissionRequest permissionRequest, String str, mi1 mi1Var, m30 m30Var) {
        permissionRequest.deny();
        showAccessBlockedMessage(5, null);
        if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
            HashMap hashMap = d43.O;
            if (!TextUtils.isEmpty(str)) {
                d43.f4170.put(str, 1);
            }
        }
        mi1Var.dismiss();
    }

    public /* synthetic */ void lambda$handleDRMRequest$10(String str, mi1 mi1Var, m30 m30Var) {
        Intent intent = new Intent(this.mActivity, (Class<?>) WebSiteSettingsActivity.class);
        intent.putExtra("extra_domain", str);
        intent.putExtra("ext_highlight_keys", new int[]{15});
        this.mActivity.startActivity(intent);
    }

    public /* synthetic */ void lambda$handleDRMRequest$11(String str) {
        mz.m7342(this.mActivity.getApplicationContext()).m7374(str);
    }

    public /* synthetic */ void lambda$handleDRMRequest$12(String str, int i2, mi1 mi1Var, m30 m30Var) {
        storeDrmPermissionDecision(str, i2, false);
        resolvePendingDrmPermissionRequests(str, false);
        if (i2 == 4) {
            p7.m8078().m8122(new t(1, this, str));
        }
        mi1Var.dismiss();
    }

    public /* synthetic */ void lambda$handleDRMRequest$7(mi1 mi1Var, View view) {
        LightningDialogBuilder.openDrmProtectionHandlePicker(this.mActivity);
    }

    public /* synthetic */ void lambda$handleDRMRequest$8(String str) {
        mz.m7342(this.mActivity.getApplicationContext()).m7349(str);
    }

    public /* synthetic */ void lambda$handleDRMRequest$9(String str, int i2, mi1 mi1Var, m30 m30Var) {
        storeDrmPermissionDecision(str, i2, true);
        resolvePendingDrmPermissionRequests(str, true);
        if (i2 == 4) {
            p7.m8078().m8122(new t(0, this, str));
        }
        mi1Var.dismiss();
    }

    public /* synthetic */ void lambda$handleMicrophoneRequest$13(String str, mi1 mi1Var, View view) {
        Intent intent = new Intent(this.mActivity, (Class<?>) WebSiteSettingsActivity.class);
        intent.putExtra("extra_domain", str);
        intent.putExtra("ext_highlight_keys", new int[]{42, 45});
        this.mActivity.startActivity(intent);
    }

    public static /* synthetic */ boolean lambda$handleMicrophoneRequest$14(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return true;
    }

    public void lambda$handleMicrophoneRequest$15(PermissionRequest permissionRequest, String str, mi1 mi1Var, m30 m30Var) {
        t80.m9254().m9263(this.mActivity, MICROPHONE_PERMISSION, new fv1() { // from class: acr.browser.lightning.view.LightningChromeClient.4
            final /* synthetic */ PermissionRequest val$request;

            public AnonymousClass4(PermissionRequest permissionRequest2) {
                r2 = permissionRequest2;
            }

            @Override // i.fv1
            public void onDenied(String str2) {
                r2.deny();
                LightningChromeClient lightningChromeClient = LightningChromeClient.this;
                lightningChromeClient.showAccessBlockedMessage(6, lightningChromeClient.mActivity.getString(R.string.x_permission_denied, LightningChromeClient.this.mActivity.getString(R.string.permission_microphone)));
            }

            @Override // i.fv1
            public void onGranted() {
                r2.grant(new String[]{"android.webkit.resource.AUDIO_CAPTURE"});
            }
        });
        if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
            HashMap hashMap = d43.O;
            if (!TextUtils.isEmpty(str)) {
                d43.f4160.put(str, 2);
            }
        }
        mi1Var.dismiss();
    }

    public void lambda$handleMicrophoneRequest$16(mi1 mi1Var, m30 m30Var) {
        Bundle bundle = new Bundle();
        AppSettingInfo appSettingInfo = new AppSettingInfo();
        appSettingInfo.f17542 = 1;
        appSettingInfo.f17543 = 4;
        bundle.putParcelable("ext_app_setting", appSettingInfo);
        this.mActivity.startActivityForResult(new Intent(this.mActivity, (Class<?>) SettingsActivity.class).putExtra(":android:show_fragment", SettingsActivity.TAB_WEBSITE_PERMISSION_FRAGMENT_NAME).putExtra(":android:show_fragment_args", bundle), 148);
    }

    public void lambda$handleMicrophoneRequest$17(PermissionRequest permissionRequest, String str, mi1 mi1Var, m30 m30Var) {
        permissionRequest.deny();
        showAccessBlockedMessage(6, null);
        if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
            HashMap hashMap = d43.O;
            if (!TextUtils.isEmpty(str)) {
                d43.f4160.put(str, 1);
            }
        }
        mi1Var.dismiss();
    }

    public /* synthetic */ void lambda$onGeolocationPermissionsShowPrompt$23(String str, mi1 mi1Var, View view) {
        Intent intent = new Intent(this.mActivity, (Class<?>) WebSiteSettingsActivity.class);
        intent.putExtra("extra_domain", str);
        intent.putExtra("ext_highlight_keys", new int[]{43, 46});
        this.mActivity.startActivity(intent);
    }

    public static /* synthetic */ boolean lambda$onGeolocationPermissionsShowPrompt$24(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return true;
    }

    public void lambda$onGeolocationPermissionsShowPrompt$25(GeolocationPermissions.Callback callback, String str, String str2, mi1 mi1Var, m30 m30Var) {
        t80.m9254().m9263(this.mActivity, LOCATION_PERMISSION, new fv1() { // from class: acr.browser.lightning.view.LightningChromeClient.8
            final /* synthetic */ GeolocationPermissions.Callback val$callback;
            final /* synthetic */ String val$origin;

            public AnonymousClass8(GeolocationPermissions.Callback callback2, String str3) {
                r2 = callback2;
                r3 = str3;
            }

            @Override // i.fv1
            public void onDenied(String str3) {
                r2.invoke(r3, false, false);
                LightningChromeClient lightningChromeClient = LightningChromeClient.this;
                lightningChromeClient.showAccessBlockedMessage(7, lightningChromeClient.mActivity.getString(R.string.x_permission_denied, LightningChromeClient.this.mActivity.getString(R.string.permission_location)));
            }

            @Override // i.fv1
            public void onGranted() {
                r2.invoke(r3, true, false);
            }
        });
        if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
            HashMap hashMap = d43.O;
            if (!TextUtils.isEmpty(str2)) {
                d43.f4161.put(str2, 2);
            }
        }
        mi1Var.dismiss();
    }

    public void lambda$onGeolocationPermissionsShowPrompt$26(mi1 mi1Var, m30 m30Var) {
        Bundle bundle = new Bundle();
        AppSettingInfo appSettingInfo = new AppSettingInfo();
        appSettingInfo.f17542 = 2;
        appSettingInfo.f17543 = 5;
        bundle.putParcelable("ext_app_setting", appSettingInfo);
        this.mActivity.startActivityForResult(new Intent(this.mActivity, (Class<?>) SettingsActivity.class).putExtra(":android:show_fragment", SettingsActivity.TAB_WEBSITE_PERMISSION_FRAGMENT_NAME).putExtra(":android:show_fragment_args", bundle), 148);
    }

    public void lambda$onGeolocationPermissionsShowPrompt$27(GeolocationPermissions.Callback callback, String str, String str2, mi1 mi1Var, m30 m30Var) {
        callback.invoke(str, false, false);
        showAccessBlockedMessage(7, null);
        if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
            HashMap hashMap = d43.O;
            if (!TextUtils.isEmpty(str2)) {
                d43.f4161.put(str2, 1);
            }
        }
        mi1Var.dismiss();
    }

    public static /* synthetic */ boolean lambda$onJsAlert$4(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return false;
    }

    public static /* synthetic */ void lambda$onJsAlert$5(JsResult jsResult, AtomicBoolean atomicBoolean, mi1 mi1Var, m30 m30Var) {
        jsResult.confirm();
        atomicBoolean.set(true);
    }

    public /* synthetic */ void lambda$onJsAlert$6(JsResult jsResult, AtomicBoolean atomicBoolean, mi1 mi1Var, m30 m30Var) {
        try {
            jsResult.cancel();
            TabsManager tabModel = this.mUIController.getTabModel();
            BrowserPresenter browserPresenter = this.mLightningView.getBrowserPresenter();
            if (tabModel.size() <= 1) {
                try {
                    browserPresenter.closeAllTabs();
                } catch (Exception unused) {
                }
                atomicBoolean.set(true);
            }
            browserPresenter.deleteTab(tabModel.indexOfTab(this.mLightningView));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            d43.m4315(this.mActivity, th.getMessage(), 1);
        }
    }

    public static /* synthetic */ boolean lambda$onJsConfirm$0(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return false;
    }

    public static /* synthetic */ void lambda$onJsConfirm$1(JsResult jsResult, AtomicBoolean atomicBoolean, mi1 mi1Var, m30 m30Var) {
        jsResult.confirm();
        atomicBoolean.set(true);
    }

    public static /* synthetic */ void lambda$onJsConfirm$2(JsResult jsResult, AtomicBoolean atomicBoolean, mi1 mi1Var, m30 m30Var) {
        jsResult.cancel();
        atomicBoolean.set(true);
    }

    public /* synthetic */ void lambda$onJsConfirm$3(JsResult jsResult, AtomicBoolean atomicBoolean, mi1 mi1Var, m30 m30Var) {
        try {
            jsResult.cancel();
            TabsManager tabModel = this.mUIController.getTabModel();
            BrowserPresenter browserPresenter = this.mLightningView.getBrowserPresenter();
            if (tabModel.size() <= 1) {
                try {
                    browserPresenter.closeAllTabs();
                } catch (Exception unused) {
                }
                atomicBoolean.set(true);
            }
            browserPresenter.deleteTab(tabModel.indexOfTab(this.mLightningView));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            d43.m4315(this.mActivity, th.getMessage(), 1);
        }
    }

    public static /* synthetic */ void lambda$showAccessBlockedMessage$28() {
    }

    private void removePendingDrmPermissionRequest(PermissionRequest permissionRequest) {
        String str;
        mi1 remove;
        Iterator<Map.Entry<String, List<PermissionRequest>>> it = this.pendingDrmPermissionRequests.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, List<PermissionRequest>> next = it.next();
            if (next.getValue().remove(permissionRequest)) {
                if (next.getValue().isEmpty()) {
                    str = next.getKey();
                    it.remove();
                }
            }
        }
        str = null;
        if (str == null || (remove = this.pendingDrmPermissionDialogs.remove(str)) == null || !remove.isShowing()) {
            return;
        }
        remove.dismiss();
    }

    private void resolveDrmPermissionRequest(PermissionRequest permissionRequest, boolean z) {
        if (z) {
            permissionRequest.grant(new String[]{"android.webkit.resource.PROTECTED_MEDIA_ID"});
        } else {
            permissionRequest.deny();
        }
    }

    private void resolvePendingDrmPermissionRequests(String str, boolean z) {
        List<PermissionRequest> remove = this.pendingDrmPermissionRequests.remove(str);
        this.pendingDrmPermissionDialogs.remove(str);
        if (remove == null || remove.isEmpty()) {
            return;
        }
        Iterator<PermissionRequest> it = remove.iterator();
        while (it.hasNext()) {
            resolveDrmPermissionRequest(it.next(), z);
        }
    }

    private void scrollPage(WebView webView, int i2) {
        try {
            if (webView instanceof EWebView) {
                EWebView eWebView = (EWebView) webView;
                String currentUrl = eWebView.getCurrentUrl();
                String originalUrl = eWebView.getOriginalUrl();
                String urlSuper = eWebView.getUrlSuper();
                HashSet hashSet = new HashSet(3);
                if (!TextUtils.isEmpty(currentUrl)) {
                    hashSet.add(currentUrl);
                }
                if (!TextUtils.isEmpty(originalUrl)) {
                    hashSet.add(originalUrl);
                }
                if (!TextUtils.isEmpty(urlSuper)) {
                    hashSet.add(urlSuper);
                }
                Integer scrollPosition = eWebView.getScrollPosition(hashSet);
                if (scrollPosition == null || scrollPosition.intValue() <= 0 || webView.getScrollY() > 0) {
                    return;
                }
                webView.scrollTo(0, scrollPosition.intValue());
            }
        } catch (Throwable unused) {
        }
    }

    public void showAccessBlockedMessage(int i2, String str) {
        try {
            if (d43.m4567(this.mActivity).m7946(i2)) {
                if (TextUtils.isEmpty(str)) {
                    String str2 = "";
                    if (i2 == 5) {
                        str2 = this.mActivity.getString(R.string.camera_access);
                    } else if (i2 == 6) {
                        str2 = this.mActivity.getString(R.string.microphone_access);
                    } else if (i2 == 7) {
                        str2 = this.mActivity.getString(R.string.location);
                    }
                    str = this.mActivity.getString(R.string.x_is_blocked, str2);
                }
                this.mLightningView.getUIController().showSnackView(str, this.mActivity.getString(R.string.dismiss), new m(1), false, 3000);
            }
        } catch (Throwable unused) {
        }
    }

    private void showPopupBottomSheet(String str, String str2, CharSequence charSequence, Message message, boolean z) {
        String uuid = UUID.randomUUID().toString();
        this.mLightningView.setOnCreateWindowMessage(uuid, message);
        PopupBottomSheet.newInstance(this.mLightningView.getId(), str, str2, this.mLightningView.getUserAgent(), charSequence, uuid).show(this.mActivity);
    }

    private void storeDrmPermissionDecision(String str, int i2, boolean z) {
        if (i2 == 2) {
            this.pageDrmPermissionDecisions.put(str, Boolean.valueOf(z));
        } else {
            d43.f4179.put(str, Boolean.valueOf(z));
        }
    }

    public void destroy() {
        try {
            this.preventAlertPages.clear();
            this.pendingDrmPermissionRequests.clear();
            this.pendingDrmPermissionDialogs.clear();
            this.pageDrmPermissionDecisions.clear();
        } catch (Throwable unused) {
        }
    }

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        return null;
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        return LayoutInflater.from(this.mActivity).inflate(R.layout.video_loading_progress, (ViewGroup) null);
    }

    @Override // android.webkit.WebChromeClient
    public void onCloseWindow(WebView webView) {
        this.mUIController.onCloseWindow(this.mLightningView);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        try {
            consoleMessage.message();
            if (consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        try {
            PasswordAutofillManager passwordAutofillManager = this.mLightningView.getPasswordAutofillManager();
            if (passwordAutofillManager != null) {
                passwordAutofillManager.onExternalBrowsingContextRequested(webView);
            }
            yw1 takePopupInfo = webView instanceof EWebView ? ((EWebView) webView).takePopupInfo() : null;
            if (!this.mLightningView.getLightningWebClient().getJavascriptBooleanData(LightningView.DISABLE_NEW_WINDOW)) {
                return continuePopupWindow(webView, z2, message, takePopupInfo);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(final String str, final GeolocationPermissions.Callback callback) {
        Integer num;
        final String m4508 = d43.m4508(str);
        int intValue = (TextUtils.isEmpty(m4508) || (num = (Integer) d43.f4161.get(m4508)) == null) ? 0 : num.intValue();
        if (intValue == 1) {
            callback.invoke(str, false, false);
            return;
        }
        ox0 m4567 = d43.m4567(this.mActivity);
        boolean isIncognito = this.mLightningView.isIncognito();
        m4567.getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(m4508, true);
        int locationAccess = m4679 != null ? m4679.getLocationAccess(isIncognito) : isIncognito ? m4567.f10962 : m4567.f10998;
        if (locationAccess == 0 && intValue != 2) {
            callback.invoke(str, false, false);
            showAccessBlockedMessage(7, null);
            return;
        }
        if (locationAccess == 2 || intValue == 2) {
            t80.m9254().m9263(this.mActivity, LOCATION_PERMISSION, new fv1() { // from class: acr.browser.lightning.view.LightningChromeClient.7
                final /* synthetic */ GeolocationPermissions.Callback val$callback;
                final /* synthetic */ String val$origin;

                public AnonymousClass7(final GeolocationPermissions.Callback callback2, final String str2) {
                    r2 = callback2;
                    r3 = str2;
                }

                @Override // i.fv1
                public void onDenied(String str2) {
                    r2.invoke(r3, false, false);
                    LightningChromeClient lightningChromeClient = LightningChromeClient.this;
                    lightningChromeClient.showAccessBlockedMessage(7, lightningChromeClient.mActivity.getString(R.string.x_permission_denied, LightningChromeClient.this.mActivity.getString(R.string.permission_location)));
                }

                @Override // i.fv1
                public void onGranted() {
                    r2.invoke(r3, true, false);
                }
            });
            return;
        }
        ei1 ei1Var = new ei1(this.mActivity);
        Activity activity = this.mActivity;
        ei1Var.title(activity.getString(R.string.x_request, activity.getString(R.string.location)));
        ei1Var.titleRightIcon(d43.m4716(this.mActivity) ? R.drawable.ic_action_settings_small_dark : R.drawable.ic_action_settings_small_light, new w(1, this, m4508));
        ei1Var.items(this.mActivity.getString(R.string.remember_my_choice_for_this_website)).itemsCallbackMultiChoice(new Integer[]{0}, new h(10));
        Activity activity2 = this.mActivity;
        CharSequence m4327 = d43.m4327(activity2.getString(R.string.website_request_access_message, m4508, activity2.getString(R.string.permission_location)));
        Activity activity3 = this.mActivity;
        final int i2 = 0;
        ei1 onNeutral = ei1Var.content(TextUtils.concat(m4327, "\n\n", d43.m4451(activity3, R.string.website_request_access_message_note, m4508, activity3.getString(R.string.website_permissions)))).cancelable(false).autoDismiss(false).positiveText(this.mActivity.getString(R.string.action_allow)).negativeText(this.mActivity.getString(R.string.action_block)).neutralText(R.string.settings).onPositive(new li1(this) { // from class: acr.browser.lightning.view.a0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ LightningChromeClient f466;

            {
                this.f466 = this;
            }

            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                int i3 = i2;
                String str2 = str2;
                String str3 = m4508;
                LightningChromeClient lightningChromeClient = this.f466;
                if (i3 != 0) {
                    lightningChromeClient.lambda$onGeolocationPermissionsShowPrompt$27(callback2, str2, str3, mi1Var, m30Var);
                } else {
                    lightningChromeClient.lambda$onGeolocationPermissionsShowPrompt$25(callback2, str2, str3, mi1Var, m30Var);
                }
            }
        }).onNeutral(new s(this, 2));
        final int i3 = 1;
        onNeutral.onNegative(new li1(this) { // from class: acr.browser.lightning.view.a0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ LightningChromeClient f466;

            {
                this.f466 = this;
            }

            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                int i32 = i3;
                String str2 = str2;
                String str3 = m4508;
                LightningChromeClient lightningChromeClient = this.f466;
                if (i32 != 0) {
                    lightningChromeClient.lambda$onGeolocationPermissionsShowPrompt$27(callback2, str2, str3, mi1Var, m30Var);
                } else {
                    lightningChromeClient.lambda$onGeolocationPermissionsShowPrompt$25(callback2, str2, str3, mi1Var, m30Var);
                }
            }
        });
        ei1Var.show();
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        this.mUIController.onHideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (!"Script Error: See Browser Console for Detail".equalsIgnoreCase(str2)) {
            if (str.equalsIgnoreCase("about:blank")) {
                str = webView.getUrl();
            }
            String substring = str.contains("?") ? str.substring(0, str.indexOf(63)) : str;
            if (!this.preventAlertPages.contains(substring)) {
                try {
                    int indexOf = str.indexOf(47, 8);
                    if (indexOf != -1) {
                        str = str.substring(0, indexOf);
                    }
                } catch (Exception unused) {
                }
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                new ei1(this.mActivity).title(this.mActivity.getString(R.string.page_says, f30.m5288("\"", str, "\""))).content(str2).items(this.mActivity.getString(R.string.prevent_dialogs)).itemsCallbackMultiChoice(null, new h(7)).onPositive(new u(jsResult, atomicBoolean, 0)).onNeutral(new v(this, jsResult, atomicBoolean2, 0)).neutralText(this.mActivity.getString(R.string.action_close_tab)).positiveText(this.mActivity.getString(R.string.action_ok)).dismissListener(new DismissListener() { // from class: acr.browser.lightning.view.LightningChromeClient.2
                    final /* synthetic */ AtomicBoolean val$clicked;
                    final /* synthetic */ AtomicBoolean val$closeTab;
                    final /* synthetic */ String val$page;
                    final /* synthetic */ JsResult val$result;

                    public AnonymousClass2(AtomicBoolean atomicBoolean22, String substring2, AtomicBoolean atomicBoolean3, JsResult jsResult2) {
                        r2 = atomicBoolean22;
                        r3 = substring2;
                        r4 = atomicBoolean3;
                        r5 = jsResult2;
                    }

                    @Override // acr.browser.lightning.view.DismissListener
                    public void onDialogDismiss(DialogInterface dialogInterface) {
                        if (r2.get()) {
                            return;
                        }
                        if (dialogInterface instanceof mi1) {
                            mi1 mi1Var = (mi1) dialogInterface;
                            if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
                                LightningChromeClient.this.preventAlertPages.add(r3);
                            }
                        }
                        if (r4.get()) {
                            return;
                        }
                        r5.cancel();
                    }
                }).show();
                return true;
            }
        }
        jsResult2.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (str.equalsIgnoreCase("about:blank")) {
            str = webView.getUrl();
        }
        String substring = str.contains("?") ? str.substring(0, str.indexOf(63)) : str;
        if (this.preventAlertPages.contains(substring)) {
            jsResult.cancel();
            return true;
        }
        try {
            int indexOf = str.indexOf(47, 8);
            if (indexOf != -1) {
                str = str.substring(0, indexOf);
            }
        } catch (Exception unused) {
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        new ei1(this.mActivity).title(this.mActivity.getString(R.string.page_says, f30.m5288("\"", str, "\""))).content(str2).items(this.mActivity.getString(R.string.prevent_dialogs)).itemsCallbackMultiChoice(null, new h(8)).positiveText(this.mActivity.getString(R.string.action_ok)).negativeText(this.mActivity.getString(R.string.action_cancel)).neutralText(this.mActivity.getString(R.string.action_close_tab)).onPositive(new u(jsResult, atomicBoolean, 1)).onNegative(new u(jsResult, atomicBoolean, 2)).onNeutral(new v(this, jsResult, atomicBoolean2, 1)).dismissListener(new DismissListener() { // from class: acr.browser.lightning.view.LightningChromeClient.1
            final /* synthetic */ AtomicBoolean val$clicked;
            final /* synthetic */ AtomicBoolean val$closeTab;
            final /* synthetic */ String val$page;
            final /* synthetic */ JsResult val$result;

            public AnonymousClass1(AtomicBoolean atomicBoolean22, String substring2, AtomicBoolean atomicBoolean3, JsResult jsResult2) {
                r2 = atomicBoolean22;
                r3 = substring2;
                r4 = atomicBoolean3;
                r5 = jsResult2;
            }

            @Override // acr.browser.lightning.view.DismissListener
            public void onDialogDismiss(DialogInterface dialogInterface) {
                if (r2.get()) {
                    return;
                }
                if (dialogInterface instanceof mi1) {
                    mi1 mi1Var = (mi1) dialogInterface;
                    if (mi1Var.m7287() != null && mi1Var.m7287().length > 0) {
                        LightningChromeClient.this.preventAlertPages.add(r3);
                    }
                }
                if (r4.get()) {
                    return;
                }
                r5.cancel();
            }
        }).show();
        return true;
    }

    public void onPageStartedForDrmPermissions() {
        this.pageDrmPermissionDecisions.clear();
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        String[] resources = permissionRequest.getResources();
        if (isCameraRequest(resources)) {
            handleCameraRequest(permissionRequest);
            return;
        }
        if (isMicrophoneRequest(resources)) {
            handleMicrophoneRequest(permissionRequest);
        } else if (isDRMRequest(resources)) {
            handleDRMRequest(permissionRequest);
        } else {
            super.onPermissionRequest(permissionRequest);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        removePendingDrmPermissionRequest(permissionRequest);
        super.onPermissionRequestCanceled(permissionRequest);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i2) {
        String url = webView.getUrl();
        try {
            if (this.firstTime) {
                this.firstTime = false;
                if (i2 < 100 && (TextUtils.isEmpty(this.mLightningView.getLightningWebClient().lastPageStarted) || !d43.m4273(this.mLightningView.getLightningWebClient().lastPageStarted, url))) {
                    this.mLightningView.getLightningWebClient().lastPageStarted = url;
                    onPageStartedForDrmPermissions();
                    if (this.mLightningView.isShown() || this.mLightningView.isCurrentTab()) {
                        this.mUIController.updateUrl(url, false);
                    }
                    if (!this.mLightningView.isIncognito()) {
                        ((fd1) p7.m8078().f11549).m5366(webView.getContext(), this.mLightningView.getId(), url, this.mLightningView.getTitle(), this.mLightningView.isDesktopMode(null, false), this.mLightningView.getOrderId());
                    }
                    try {
                        this.mLightningView.getLightningWebClient().resetCosmeticFiltersInfoForStartedUrl(url);
                    } catch (Throwable unused) {
                    }
                    try {
                        this.mLightningView.getJsInterface().pageStarted();
                    } catch (Throwable unused2) {
                    }
                    try {
                        WClient wClient = this.mWClient;
                        if (wClient != null) {
                            wClient.onPageLoadStart(webView, url, this.mLightningView.getId(), true);
                        }
                    } catch (Throwable unused3) {
                    }
                    try {
                        this.mLightningView.onPageStartedGreedy(webView, url, true);
                    } catch (Throwable unused4) {
                    }
                    this.mUIController.onPageStarted(this.mLightningView, true);
                    this.mLightningView.setupJavascriptListeners(webView, url);
                }
            }
        } catch (Throwable unused5) {
        }
        scrollPage(webView, i2);
        if (this.mLightningView.isShown() || this.mLightningView.isCurrentTab()) {
            this.mUIController.updateProgress(i2);
        }
        if (i2 >= 100) {
            this.firstTime = true;
            try {
                this.mLightningView.getLightningWebClient().resetBackForwardReloadFlag();
            } catch (Throwable unused6) {
            }
        }
        LinkedHashMap linkedHashMap = rz0.O;
        try {
            d43.m4567(webView.getContext()).getClass();
            WebsiteSettingsInfo m4679 = d43.m4679(url, true);
            if (m4679 == null || m4679.getEnableDownloadButtonInSocialMediaPostsIfSupported() != 0) {
                String m4504 = d43.m4504(url);
                if (!TextUtils.isEmpty(m4504)) {
                    rz0.m8940(webView, m4504, null);
                }
            }
        } catch (Exception unused7) {
        }
        boolean isContextMenuDisabled = this.mAdBlock.isContextMenuDisabled(url);
        rz0.m8940(webView, "if(typeof origOncontextmenu === 'undefined') var origOncontextmenu = null; if(typeof origBodyOncontextmenu === 'undefined') var origBodyOncontextmenu = null;", null);
        rz0.m8940(webView, isContextMenuDisabled ? "(function() {if(origOncontextmenu == null) origOncontextmenu = document.oncontextmenu; document.oncontextmenu = null; if(origBodyOncontextmenu == null) origBodyOncontextmenu = document.body.oncontextmenu; document.body.oncontextmenu = null;})();" : "(function() {if(origOncontextmenu != null) document.oncontextmenu = origOncontextmenu; if(origBodyOncontextmenu != null) document.body.oncontextmenu = origBodyOncontextmenu;})();", null);
        if (this.mLightningView.isStaticDocumentStartScriptsInstalled()) {
            return;
        }
        rz0.m8940(webView, LightningDocumentStartJavaScript.TEXT_SELECTION_OVERRIDE, null);
        this.mLightningView.setViewPortMetaData(webView, url);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        this.mLightningView.getTitleInfo().setFavicon(bitmap);
        this.mUIController.tabChanged(this.mLightningView, false);
        cacheFavicon(webView.getUrl(), bitmap, this.mActivity);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        if (str == null || str.isEmpty()) {
            this.mLightningView.getTitleInfo().setTitle(this.mActivity.getString(R.string.untitled));
        } else {
            this.mLightningView.getTitleInfo().setTitle(str);
        }
        this.mUIController.tabChanged(this.mLightningView, false);
        if (webView == null || webView.getUrl() == null) {
            return;
        }
        this.mUIController.updateHistory(str, webView.getUrl());
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, int i2, WebChromeClient.CustomViewCallback customViewCallback) {
        this.mUIController.onShowCustomView(view, customViewCallback, i2);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        this.mUIController.onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        this.mUIController.showFileChooser(valueCallback, fileChooserParams);
        return true;
    }

    public LightningChromeClient setWClient(WClient wClient) {
        this.mWClient = wClient;
        return this;
    }
}
