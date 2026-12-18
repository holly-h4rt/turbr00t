package acr.browser.lightning.database.passwords;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet;
import acr.browser.lightning.database.passwords.PasswordAutofillManager;
import acr.browser.lightning.view.EWebView;
import acr.browser.lightning.view.LightningView;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.JsonToken;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.turbr00t.idm.R;
import i.aj;
import i.ay2;
import i.bc2;
import i.bt1;
import i.d43;
import i.da3;
import i.ed1;
import i.ee;
import i.eu1;
import i.gu1;
import i.hu1;
import i.le1;
import i.ox0;
import i.p7;
import i.r41;
import i.rz0;
import i.vs1;
import i.x93;
import i.xd;
import java.io.IOException;
import java.io.StringReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PasswordAutofillManager {
    private static final String JS_ASSET = "idm_password_manager.js";
    private static final String JS_INTERFACE_NAME = "IDMPasswordManager";
    private static final int MAX_BRIDGE_IDENTIFIER_CHARACTERS = 512;
    private static final int MAX_BRIDGE_JSON_CONTAINER_DEPTH = 16;
    private static final int MAX_BRIDGE_MESSAGE_CHARACTERS = 256;
    private static final int MAX_BRIDGE_PAYLOAD_CHARACTERS = 131072;
    private static final int MAX_BRIDGE_RESULT_CHARACTERS = 262144;
    private static final int MAX_BRIDGE_URL_CHARACTERS = 8192;
    private static final int MAX_DETECTED_FIELDS = 80;
    private static final int MAX_DETECTED_FORMS = 12;
    private static final int MAX_DIRECT_BRIDGE_MESSAGE_CHARACTERS = 65536;
    private static final int MAX_FORM_SIGNATURE_CHARACTERS = 4096;
    private static final int MAX_NONCE_LENGTH = 96;
    private static final long PENDING_OUTCOME_RETRY_MS = 1200;
    private static final long PENDING_OUTCOME_STABLE_MS = 1200;
    private static final long SCRIPTED_SUBMISSION_CANDIDATE_TTL_MS = 10000;
    private static final long SUBMISSION_CANDIDATE_TTL_MS = 1000;
    private static final int SUBMISSION_TTL_MS = 60000;
    private static final String TAG = "PasswordAutofill";
    private AcceptedMainFrameRedirect mAcceptedMainFrameRedirect;
    private String mActiveSheetPromptKey;
    private DetectedForm mActiveSuggestionForm;
    private PasswordAutofillBottomSheet.AutofillPrompt mAutofillSheet;
    private boolean mBridgeInstalled;
    private volatile BridgeDocumentContext mCurrentBridgeDocument;
    private volatile String mCurrentCredentialHost;
    private DepartingSubmissionCandidate mDepartingSubmissionCandidate;
    private String mDismissedSheetPromptKey;
    private DocumentCredentialCaptureBlock mDocumentCaptureBlock;
    private volatile String mExpectedBridgeDocumentUrl;
    private volatile boolean mHostResumed;
    private volatile FilledCredential mLastFilledCredential;
    private final WeakReference<LightningView> mLightningViewRef;
    private PendingIdentifier mPendingIdentifier;
    private volatile PendingSubmission mPendingSubmission;
    private volatile PendingSubmissionCandidate mPendingSubmissionCandidate;
    private PendingSubmission mPendingSubmissionExpiryOwner;
    private PendingSubmission mPendingSubmissionOutcomeOwner;
    private bc2 mScriptHandler;
    private static final Set<String> BRIDGE_ALLOWED_ORIGINS = Collections.singleton("*");
    private static final Handler sMainHandler = new Handler(Looper.getMainLooper());
    private final AtomicBoolean mDestroyed = new AtomicBoolean(false);
    private final AtomicInteger mGeneration = new AtomicInteger();
    private final ConcurrentHashMap<String, DetectedForm> mForms = new ConcurrentHashMap<>();
    private final Runnable mPendingSubmissionExpiryRunnable = new gu1(this, 2);
    private long mPendingSubmissionOutcomeDueAt = -1;
    private final Runnable mPendingSubmissionOutcomeRunnable = new gu1(this, 3);
    private final Runnable mPendingSubmissionCandidateExpiryRunnable = new gu1(this, 4);
    private int mFinishedBridgeReadyGeneration = -1;
    private final Set<PasswordAutofillBottomSheet.AutofillPrompt> mSuppressedDismissCallbacks = Collections.newSetFromMap(new IdentityHashMap());
    private int mScheduledFormsGeneration = -1;
    private long mObservedCredentialMutationGeneration = rz0.f13245.f11413;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.database.passwords.PasswordAutofillManager$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements PasswordAutofillBottomSheet.Callback {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$domain;
        final /* synthetic */ int val$generation;
        final /* synthetic */ LightningView val$lv;
        final /* synthetic */ String val$promptKey;
        final /* synthetic */ boolean val$showGenerate;

        public AnonymousClass1(String str, Activity activity, LightningView lightningView, String str2, int i2, boolean z) {
            r2 = str;
            r3 = activity;
            r4 = lightningView;
            r5 = str2;
            r6 = i2;
            r7 = z;
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.Callback
        public void onCredentialSelected(PasswordEntry passwordEntry) {
            PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt = PasswordAutofillManager.this.mAutofillSheet;
            if (autofillPrompt == null || !r2.equals(PasswordAutofillManager.this.mActiveSheetPromptKey)) {
                return;
            }
            DetectedForm activeSuggestionForm = PasswordAutofillManager.this.activeSuggestionForm(r2, autofillPrompt);
            if (activeSuggestionForm != null && activeSuggestionForm.supportsCredentialFill() && PasswordAutofillManager.this.isPasswordManagerEnabledForCurrentPage()) {
                PasswordAutofillManager.this.decryptAndFill(r4, activeSuggestionForm, passwordEntry, r5, r6, r2, autofillPrompt);
            } else {
                PasswordAutofillManager.this.showFillFailureAndRescan(r3);
            }
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.Callback
        public void onGeneratePassword() {
            if (r7 && PasswordAutofillManager.this.isCredentialSavingAllowed()) {
                if (PasswordAutofillManager.this.mGeneration.get() == r6 && PasswordAutofillManager.this.isPasswordManagerEnabledForCurrentPage()) {
                    PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt = PasswordAutofillManager.this.mAutofillSheet;
                    DetectedForm activeSuggestionForm = autofillPrompt == null ? null : PasswordAutofillManager.this.activeSuggestionForm(r2, autofillPrompt);
                    if (activeSuggestionForm != null && activeSuggestionForm.supportsStrongPassword()) {
                        PasswordAutofillManager.this.generateAndFill(r3, r4, activeSuggestionForm, r5, r6);
                        return;
                    }
                }
                PasswordAutofillManager.this.showFillFailureAndRescan(r3);
            }
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.Callback
        public void onOpenPasswordManager() {
            if (PasswordAutofillManager.this.isPasswordManagerEnabledForCurrentPage()) {
                PasswordAutofillManager.this.openPasswordManagerForRefresh(r3);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.database.passwords.PasswordAutofillManager$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements PasswordAutofillBottomSheet.Callback {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ long val$credentialMutationGeneration;
        final /* synthetic */ int val$navigationGeneration;
        final /* synthetic */ PendingSubmission val$pending;
        final /* synthetic */ String val$promptKey;
        final /* synthetic */ WebView val$webView;

        public AnonymousClass2(String str, PendingSubmission pendingSubmission, int i2, long j, Activity activity, WebView webView) {
            r2 = str;
            r3 = pendingSubmission;
            r4 = i2;
            r5 = j;
            r7 = activity;
            r8 = webView;
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.Callback
        public void onCredentialSelected(PasswordEntry passwordEntry) {
            if (r2.equals(PasswordAutofillManager.this.mActiveSheetPromptKey) && PasswordAutofillManager.this.isPendingPromptContextCurrent(r3, r4, r5)) {
                PasswordEntry m8935 = rz0.m8935(passwordEntry.getId(), r3.domain);
                if (!PasswordAutofillManager.isSelectableUpdateCredential(m8935, r3)) {
                    r3.promptPrepared = false;
                    PasswordAutofillManager.this.dismissAutofillSheetPreservingPendingState();
                    PasswordAutofillManager.this.prepareSaveOrUpdatePrompt(r3);
                    return;
                }
                PasswordAutofillManager.this.dismissAutofillSheetPreservingPendingState();
                boolean equals = r3.password.equals(m8935.getDecryptedPassword());
                PasswordAutofillManager passwordAutofillManager = PasswordAutofillManager.this;
                if (equals) {
                    passwordAutofillManager.dismissAuthEntrySheetAfterAcceptedSubmission(r3);
                } else {
                    passwordAutofillManager.showUpdatePrompt(r7, r8, r3, m8935, r4, r5);
                }
            }
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.Callback
        public void onGeneratePassword() {
        }

        @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.Callback
        public void onOpenPasswordManager() {
            PasswordAutofillManager.this.openPasswordManagerForRefresh(r7);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.database.passwords.PasswordAutofillManager$3 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$android$util$JsonToken;

        static {
            int[] iArr = new int[JsonToken.values().length];
            $SwitchMap$android$util$JsonToken = iArr;
            try {
                iArr[JsonToken.BEGIN_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$util$JsonToken[JsonToken.END_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$util$JsonToken[JsonToken.BEGIN_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$util$JsonToken[JsonToken.END_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$android$util$JsonToken[JsonToken.NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$android$util$JsonToken[JsonToken.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$android$util$JsonToken[JsonToken.NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$android$util$JsonToken[JsonToken.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$android$util$JsonToken[JsonToken.NULL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$android$util$JsonToken[JsonToken.END_DOCUMENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class AcceptedMainFrameRedirect {
        final WeakReference<PendingSubmissionCandidate> candidate;
        boolean candidateProofPending;
        boolean candidateProofResolved;
        final MainFrameNavigationRequest request;
        final int sourceGeneration;
        final String url;

        private AcceptedMainFrameRedirect(MainFrameNavigationRequest mainFrameNavigationRequest) {
            this.request = mainFrameNavigationRequest;
            this.url = mainFrameNavigationRequest.url;
            this.sourceGeneration = mainFrameNavigationRequest.sourceGeneration;
            this.candidate = mainFrameNavigationRequest.candidate;
        }

        public /* synthetic */ AcceptedMainFrameRedirect(MainFrameNavigationRequest mainFrameNavigationRequest, int i2) {
            this(mainFrameNavigationRequest);
        }

        private boolean matches(String str) {
            return PasswordAutofillManager.sameNavigationUrl(this.url, str);
        }

        public void resolveCandidateProof() {
            this.candidateProofPending = false;
            this.candidateProofResolved = true;
        }

        /* renamed from: ۦۖ۫ */
        public static /* bridge */ /* synthetic */ boolean m1421(String str, AcceptedMainFrameRedirect acceptedMainFrameRedirect) {
            return acceptedMainFrameRedirect.matches(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class BridgeDocumentContext {
        final String documentToken;
        final int navigationGeneration;
        final r41 replyProxy;
        final String sourceOrigin;

        private BridgeDocumentContext(String str, String str2, r41 r41Var, int i2) {
            this.documentToken = str;
            this.sourceOrigin = str2;
            this.replyProxy = r41Var;
            this.navigationGeneration = i2;
        }

        public /* synthetic */ BridgeDocumentContext(String str, String str2, r41 r41Var, int i2, int i3) {
            this(str, str2, r41Var, i2);
        }

        private boolean matches(String str, String str2, int i2) {
            return this.documentToken.equals(str) && this.sourceOrigin.equals(str2) && this.navigationGeneration == i2;
        }

        /* renamed from: ۦۖ۫ */
        public static /* bridge */ /* synthetic */ boolean m1422(int i2, String str, String str2, BridgeDocumentContext bridgeDocumentContext) {
            return bridgeDocumentContext.matches(str, str2, i2);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class DepartingSubmissionCandidate {
        final AcceptedMainFrameRedirect acceptedRedirect;
        final PendingSubmissionCandidate candidate;
        final int destinationGeneration;
        final String destinationUrl;
        final BridgeDocumentContext document;
        final PendingSubmission pendingSubmission;
        final WeakReference<WebView> sourceView;

        private DepartingSubmissionCandidate(PendingSubmissionCandidate pendingSubmissionCandidate, BridgeDocumentContext bridgeDocumentContext, WebView webView, String str, int i2, AcceptedMainFrameRedirect acceptedMainFrameRedirect, PendingSubmission pendingSubmission) {
            this.candidate = pendingSubmissionCandidate;
            this.document = bridgeDocumentContext;
            this.sourceView = new WeakReference<>(webView);
            this.destinationUrl = str == null ? "" : str;
            this.destinationGeneration = i2;
            this.acceptedRedirect = acceptedMainFrameRedirect;
            this.pendingSubmission = pendingSubmission;
        }

        public /* synthetic */ DepartingSubmissionCandidate(PendingSubmissionCandidate pendingSubmissionCandidate, BridgeDocumentContext bridgeDocumentContext, WebView webView, String str, int i2, AcceptedMainFrameRedirect acceptedMainFrameRedirect, PendingSubmission pendingSubmission, int i3) {
            this(pendingSubmissionCandidate, bridgeDocumentContext, webView, str, i2, acceptedMainFrameRedirect, pendingSubmission);
        }

        public boolean hasPendingAcceptedNavigationProof() {
            AcceptedMainFrameRedirect acceptedMainFrameRedirect = this.acceptedRedirect;
            if (acceptedMainFrameRedirect != null && acceptedMainFrameRedirect.candidate.get() == this.candidate) {
                AcceptedMainFrameRedirect acceptedMainFrameRedirect2 = this.acceptedRedirect;
                if (acceptedMainFrameRedirect2.candidateProofPending && !acceptedMainFrameRedirect2.candidateProofResolved) {
                    return true;
                }
            }
            return false;
        }

        public boolean matchesAcceptedProofOwner(PasswordAutofillManager passwordAutofillManager, WebView webView) {
            LightningView lightningView = (LightningView) passwordAutofillManager.mLightningViewRef.get();
            BridgeDocumentContext bridgeDocumentContext = passwordAutofillManager.mCurrentBridgeDocument;
            AcceptedMainFrameRedirect acceptedMainFrameRedirect = this.acceptedRedirect;
            if (acceptedMainFrameRedirect != null && acceptedMainFrameRedirect.candidate.get() == this.candidate && !passwordAutofillManager.mDestroyed.get() && lightningView != null && lightningView.getWebView() == webView && lightningView.isCurrentTab() && this.sourceView.get() == webView) {
                int i2 = passwordAutofillManager.mGeneration.get();
                int i3 = this.destinationGeneration;
                if (i2 == i3 && this.document.navigationGeneration + 1 == i3 && TextUtils.equals(this.destinationUrl, passwordAutofillManager.mExpectedBridgeDocumentUrl) && TextUtils.equals(this.destinationUrl, webView.getUrl()) && this.candidate.matchesDocument(this.document) && (bridgeDocumentContext == null || (bridgeDocumentContext.navigationGeneration == this.destinationGeneration && TextUtils.equals(PasswordAutofillManager.getOrigin(this.destinationUrl), bridgeDocumentContext.sourceOrigin)))) {
                    AcceptedMainFrameRedirect acceptedMainFrameRedirect2 = this.acceptedRedirect;
                    if (acceptedMainFrameRedirect2.sourceGeneration == this.document.navigationGeneration && acceptedMainFrameRedirect2.request.sourceView.get() == webView) {
                        if (AcceptedMainFrameRedirect.m1421(this.destinationUrl, this.acceptedRedirect)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        public boolean matchesChannel(String str, String str2, WebView webView, r41 r41Var) {
            if (this.sourceView.get() == webView) {
                BridgeDocumentContext bridgeDocumentContext = this.document;
                if (bridgeDocumentContext.replyProxy == r41Var && bridgeDocumentContext.documentToken.equals(str) && this.document.sourceOrigin.equals(str2)) {
                    return true;
                }
            }
            return false;
        }

        public boolean matchesCurrentOwner(PasswordAutofillManager passwordAutofillManager, WebView webView) {
            LightningView lightningView = (LightningView) passwordAutofillManager.mLightningViewRef.get();
            if (!passwordAutofillManager.mDestroyed.get() && lightningView != null && lightningView.isCurrentTab() && lightningView.getWebView() == webView && this.sourceView.get() == webView && passwordAutofillManager.mCurrentBridgeDocument == null) {
                int i2 = passwordAutofillManager.mGeneration.get();
                int i3 = this.destinationGeneration;
                if (i2 == i3 && this.document.navigationGeneration + 1 == i3 && TextUtils.equals(this.destinationUrl, passwordAutofillManager.mExpectedBridgeDocumentUrl) && TextUtils.equals(this.destinationUrl, webView.getUrl()) && this.candidate.matchesDocument(this.document)) {
                    AcceptedMainFrameRedirect acceptedMainFrameRedirect = this.acceptedRedirect;
                    if (acceptedMainFrameRedirect == null) {
                        return true;
                    }
                    if (acceptedMainFrameRedirect.sourceGeneration == this.document.navigationGeneration && acceptedMainFrameRedirect.candidate.get() == this.candidate && this.acceptedRedirect.request.sourceView.get() == webView) {
                        if (AcceptedMainFrameRedirect.m1421(this.destinationUrl, this.acceptedRedirect)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        public void resolveAcceptedNavigationProof() {
            AcceptedMainFrameRedirect acceptedMainFrameRedirect = this.acceptedRedirect;
            if (acceptedMainFrameRedirect != null) {
                acceptedMainFrameRedirect.resolveCandidateProof();
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class DetectedForm {
        final String action;
        final List<String> confirmPasswordFieldIds;
        final List<String> currentPasswordFieldIds;
        final String formId;
        final boolean hasVisibleCredentialField;
        final boolean httpsOnlyEligible;
        final String kind;
        final List<String> newPasswordFieldIds;
        final List<String> passwordFieldIds;
        final int passwordMaxLength;
        final int passwordMinLength;
        final boolean passwordPatternConstrained;
        final String topOrigin;
        final String usernameFieldId;

        private DetectedForm(String str, String str2, String str3, boolean z, String str4, String str5, List<String> list, List<String> list2, List<String> list3, List<String> list4, boolean z2, boolean z3, int i2, int i3) {
            this.formId = str;
            this.topOrigin = str2;
            this.action = str3;
            this.httpsOnlyEligible = z;
            this.kind = str4;
            this.usernameFieldId = str5;
            this.passwordFieldIds = list;
            this.currentPasswordFieldIds = list2;
            this.newPasswordFieldIds = list3;
            this.confirmPasswordFieldIds = list4;
            this.hasVisibleCredentialField = z2;
            this.passwordPatternConstrained = z3;
            this.passwordMinLength = Math.max(0, i2);
            this.passwordMaxLength = Math.max(0, i3);
        }

        public static DetectedForm fromJson(JSONObject jSONObject, String str) {
            if (jSONObject != null) {
                String optString = jSONObject.optString("formId");
                String optString2 = jSONObject.optString("action");
                String optString3 = jSONObject.optString("kind", "login");
                String optString4 = jSONObject.optString("usernameFieldId");
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && PasswordAutofillManager.m1404(512, optString) && PasswordAutofillManager.m1404(8192, optString2) && PasswordAutofillManager.m1404(512, optString4) && isAllowedFormKind(optString3)) {
                    List<String> list = toList(jSONObject.optJSONArray("passwordFieldIds"));
                    List<String> list2 = toList(jSONObject.optJSONArray("currentPasswordFieldIds"));
                    List<String> list3 = toList(jSONObject.optJSONArray("newPasswordFieldIds"));
                    List<String> list4 = toList(jSONObject.optJSONArray("confirmPasswordFieldIds"));
                    if (list != null && list2 != null && list3 != null && list4 != null) {
                        if (list4.size() + list3.size() + list2.size() + list.size() <= 80) {
                            return new DetectedForm(optString, str, optString2, jSONObject.optBoolean("httpsOnlyEligible", false), optString3, optString4, list, list2, list3, list4, jSONObject.optBoolean("hasVisibleCredentialField"), jSONObject.optBoolean("passwordPatternConstrained", false), Math.min(500, jSONObject.optInt("passwordMinLength", 0)), Math.min(500, jSONObject.optInt("passwordMaxLength", 0)));
                        }
                    }
                }
            }
            return null;
        }

        public static boolean isAllowedFormKind(String str) {
            return "login".equals(str) || "signup".equals(str) || "change".equals(str) || "reset".equals(str) || "identifier".equals(str);
        }

        private String passwordRole(String str) {
            return this.currentPasswordFieldIds.contains(str) ? "current" : this.newPasswordFieldIds.contains(str) ? "new" : this.confirmPasswordFieldIds.contains(str) ? "confirm" : this.passwordFieldIds.contains(str) ? "password" : "";
        }

        private static List<String> toList(JSONArray jSONArray) {
            if (jSONArray == null || jSONArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            if (jSONArray.length() <= 80) {
                ArrayList arrayList = new ArrayList(jSONArray.length());
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    String optString = jSONArray.optString(i2);
                    if (PasswordAutofillManager.m1404(512, optString)) {
                        if (!TextUtils.isEmpty(optString)) {
                            arrayList.add(optString);
                        }
                    }
                }
                return arrayList;
            }
            return null;
        }

        public boolean hasCredentialPasswordTarget() {
            return ("login".equals(this.kind) || "signup".equals(this.kind)) ? true ^ this.passwordFieldIds.isEmpty() : "change".equals(this.kind) && !this.currentPasswordFieldIds.isEmpty();
        }

        public boolean hasGeneratedPasswordTarget() {
            return PasswordAutofillManager.isGeneratedOrUpdateKind(this.kind) && !this.newPasswordFieldIds.isEmpty();
        }

        public boolean hasUsername() {
            return !TextUtils.isEmpty(this.usernameFieldId);
        }

        public String key() {
            return this.topOrigin + "|" + this.formId;
        }

        public boolean preservesBindingFrom(DetectedForm detectedForm) {
            if (!this.formId.equals(detectedForm.formId) || !this.topOrigin.equals(detectedForm.topOrigin) || !this.action.equals(detectedForm.action) || !this.kind.equals(detectedForm.kind)) {
                return false;
            }
            if (!TextUtils.isEmpty(detectedForm.usernameFieldId) && !this.usernameFieldId.equals(detectedForm.usernameFieldId)) {
                return false;
            }
            for (String str : detectedForm.passwordFieldIds) {
                if (!this.passwordFieldIds.contains(str) || !passwordRole(str).equals(detectedForm.passwordRole(str))) {
                    return false;
                }
            }
            return true;
        }

        public boolean retainsRenderedTargetsFrom(DetectedForm detectedForm) {
            if (!this.formId.equals(detectedForm.formId) || !this.topOrigin.equals(detectedForm.topOrigin)) {
                return false;
            }
            if (!TextUtils.isEmpty(detectedForm.usernameFieldId) && !this.usernameFieldId.equals(detectedForm.usernameFieldId)) {
                return false;
            }
            Iterator<String> it = detectedForm.passwordFieldIds.iterator();
            while (it.hasNext()) {
                if (!this.passwordFieldIds.contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        public boolean supportsCredentialFill() {
            return "login".equals(this.kind) || "signup".equals(this.kind) || "change".equals(this.kind) || "identifier".equals(this.kind);
        }

        public boolean supportsStrongPassword() {
            return hasGeneratedPasswordTarget() && !this.passwordPatternConstrained && PasswordGenerator.canGenerate(this.passwordMinLength, this.passwordMaxLength);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class DocumentCredentialCaptureBlock {
        final String documentToken;
        final boolean invalidatesResolvedPrompt;
        final int navigationGeneration;

        private DocumentCredentialCaptureBlock(int i2, String str, boolean z) {
            this.navigationGeneration = i2;
            this.documentToken = str;
            this.invalidatesResolvedPrompt = z;
        }

        public /* synthetic */ DocumentCredentialCaptureBlock(int i2, String str, boolean z, int i3) {
            this(i2, str, z);
        }

        public DocumentCredentialCaptureBlock rebind(int i2) {
            return new DocumentCredentialCaptureBlock(i2, this.documentToken, this.invalidatesResolvedPrompt);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public interface FillResultCallback {
        void onResult(JSONObject jSONObject);
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class FilledCredential {
        final String action;
        final String domain;
        final String formId;
        final long id;
        final String kind;
        final String topOrigin;
        final String username;

        private FilledCredential(long j, String str, String str2, String str3, String str4, String str5, String str6) {
            this.id = j;
            this.domain = str;
            this.username = str2;
            this.topOrigin = str3;
            this.formId = str4;
            this.action = str5;
            this.kind = str6;
        }

        public /* synthetic */ FilledCredential(long j, String str, String str2, String str3, String str4, String str5, String str6, int i2) {
            this(j, str, str2, str3, str4, str5, str6);
        }

        public boolean matches(String str, String str2, String str3, String str4, String str5) {
            return this.topOrigin.equals(str2) && this.formId.equals(str3) && this.action.equals(str4) && this.kind.equals(str5) && PasswordAutofillManager.credentialHostMatches(str, this.domain);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class MainFrameNavigationRequest {
        private final AtomicBoolean accepted;
        private final WeakReference<PendingSubmissionCandidate> candidate;
        private final WeakReference<PasswordAutofillManager> owner;
        private final int sourceGeneration;
        private final WeakReference<WebView> sourceView;
        private final String url;

        private MainFrameNavigationRequest(PasswordAutofillManager passwordAutofillManager, WebView webView, String str, int i2, PendingSubmissionCandidate pendingSubmissionCandidate) {
            this.accepted = new AtomicBoolean(false);
            this.owner = new WeakReference<>(passwordAutofillManager);
            this.sourceView = new WeakReference<>(webView);
            this.url = str;
            this.sourceGeneration = i2;
            this.candidate = new WeakReference<>(pendingSubmissionCandidate);
        }

        public /* synthetic */ MainFrameNavigationRequest(PasswordAutofillManager passwordAutofillManager, WebView webView, String str, int i2, PendingSubmissionCandidate pendingSubmissionCandidate, int i3) {
            this(passwordAutofillManager, webView, str, i2, pendingSubmissionCandidate);
        }

        public boolean matchesCurrentOwner(PasswordAutofillManager passwordAutofillManager) {
            return this.sourceGeneration == passwordAutofillManager.mGeneration.get();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PendingIdentifier {
        final String domain;
        String lastObservedUrl;
        int navigationGeneration;
        final String sourceDocumentToken;
        final String topOrigin;
        boolean usedNavigationTransition;
        final String username;

        private PendingIdentifier(String str, String str2, String str3, String str4, int i2, String str5) {
            this.topOrigin = str;
            this.domain = str2;
            this.username = str3;
            this.sourceDocumentToken = str4 == null ? "" : str4;
            this.navigationGeneration = i2;
            this.lastObservedUrl = str5 == null ? "" : str5;
        }

        public /* synthetic */ PendingIdentifier(String str, String str2, String str3, String str4, int i2, String str5, int i3) {
            this(str, str2, str3, str4, i2, str5);
        }

        public boolean advanceForNavigation(String str, int i2) {
            if (this.usedNavigationTransition || !this.topOrigin.equals(PasswordAutofillManager.getOrigin(str))) {
                return false;
            }
            this.usedNavigationTransition = true;
            this.navigationGeneration = i2;
            if (str == null) {
                str = "";
            }
            this.lastObservedUrl = str;
            return true;
        }

        public boolean advanceForRoute(String str, int i2) {
            if (this.navigationGeneration != i2 || !this.topOrigin.equals(PasswordAutofillManager.getOrigin(str))) {
                return false;
            }
            if (!TextUtils.equals(this.lastObservedUrl, str)) {
                if (this.usedNavigationTransition) {
                    return false;
                }
                this.usedNavigationTransition = true;
                if (str == null) {
                    str = "";
                }
                this.lastObservedUrl = str;
            }
            return true;
        }

        public boolean matches(String str, String str2, int i2) {
            return this.navigationGeneration == i2 && this.topOrigin.equals(str2) && PasswordAutofillManager.credentialHostMatches(str, this.domain);
        }

        public boolean rebindForUnchangedDocument(BridgeDocumentContext bridgeDocumentContext, int i2, String str) {
            if (this.navigationGeneration != bridgeDocumentContext.navigationGeneration || TextUtils.isEmpty(this.sourceDocumentToken) || !this.sourceDocumentToken.equals(bridgeDocumentContext.documentToken) || !this.topOrigin.equals(bridgeDocumentContext.sourceOrigin) || !this.topOrigin.equals(PasswordAutofillManager.getOrigin(str))) {
                return false;
            }
            this.navigationGeneration = i2;
            if (str == null) {
                str = "";
            }
            this.lastObservedUrl = str;
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PendingSubmission {
        final String action;
        boolean captureConflictInvalidated;
        final long createdAt;
        long destinationStableSince;
        final String domain;
        final String formId;
        final boolean httpsOnlyDefault;
        boolean httpsOnlyWarningShown;
        final String kind;
        String observedDestinationUrl;
        long outcomeStartedAt;
        final String password;
        boolean promptPrepared;
        final String readonlyUsernameHint;
        final boolean requiresScriptedSuccessProof;
        final int sourceDocumentGeneration;
        final String sourceDocumentToken;
        final String sourceFormSignature;
        final String sourceUrl;
        final String submissionAction;
        final String submissionMethod;
        long submissionSequence;
        final String submissionTarget;
        final int tabId;
        final String topOrigin;
        int unsettledLoginSurfaceGeneration;
        final String username;

        private PendingSubmission(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, String str14, int i3, long j, boolean z2) {
            this.unsettledLoginSurfaceGeneration = -1;
            this.tabId = i2;
            this.domain = str;
            this.topOrigin = str2;
            this.formId = str3;
            this.action = str4;
            this.submissionAction = str5;
            this.submissionTarget = str6;
            this.submissionMethod = str7;
            this.sourceFormSignature = str8;
            this.sourceUrl = str9;
            this.kind = str10;
            this.username = str11;
            this.readonlyUsernameHint = str12;
            this.password = str13;
            this.httpsOnlyDefault = z;
            this.sourceDocumentToken = str14;
            this.sourceDocumentGeneration = i3;
            this.createdAt = j;
            this.outcomeStartedAt = j;
            this.requiresScriptedSuccessProof = z2;
            this.observedDestinationUrl = str9;
            this.destinationStableSince = j;
        }

        private PendingSubmission(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, String str14, int i3, boolean z2) {
            this(i2, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, z, str14, i3, SystemClock.elapsedRealtime(), z2);
        }

        public /* synthetic */ PendingSubmission(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, String str14, int i3, boolean z2, int i4) {
            this(i2, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, z, str14, i3, z2);
        }

        public boolean isDestinationStable(String str, long j) {
            if (TextUtils.isEmpty(str) || j < this.createdAt) {
                return false;
            }
            if (TextUtils.equals(this.observedDestinationUrl, str)) {
                return j - this.destinationStableSince >= 1200;
            }
            this.observedDestinationUrl = str;
            this.destinationStableSince = j;
            return false;
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [int, boolean] */
        public boolean isFresh() {
            return ((SystemClock.elapsedRealtime() - this.outcomeStartedAt) > 60000L ? 1 : ((SystemClock.elapsedRealtime() - this.outcomeStartedAt) == 60000L ? 0 : -1)) >>> 31;
        }

        public boolean matches(String str, String str2) {
            return isFresh() && this.topOrigin.equals(str2) && PasswordAutofillManager.credentialHostMatches(str, this.domain);
        }

        public void observeDestination(String str, long j) {
            if (TextUtils.isEmpty(str) || j < this.createdAt || TextUtils.equals(this.observedDestinationUrl, str)) {
                return;
            }
            this.observedDestinationUrl = str;
            this.destinationStableSince = j;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class PendingSubmissionCandidate {
        final String action;
        final String candidateId;
        final long createdAt;
        final String documentToken;
        final String formId;
        final String kind;
        boolean navigationConfirmed;
        final int navigationGeneration;
        final String payload;
        boolean proofRequested;
        final String sourceFormSignature;
        final String sourceOrigin;
        final String sourceUrl;
        final String submissionAction;
        final String submissionMethod;
        final String submissionTarget;
        final boolean submitControl;
        final String topOrigin;
        final String trigger;

        private PendingSubmissionCandidate(String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, String str8, String str9, boolean z, String str10, String str11, String str12, String str13, String str14) {
            this.createdAt = SystemClock.elapsedRealtime();
            this.candidateId = str;
            this.payload = str2;
            this.sourceUrl = str3;
            this.sourceOrigin = str4;
            this.documentToken = str5;
            this.navigationGeneration = i2;
            this.submissionAction = str6;
            this.submissionTarget = str7;
            this.submissionMethod = str8;
            this.trigger = str9;
            this.submitControl = z;
            this.topOrigin = str10;
            this.formId = str11;
            this.action = str12;
            this.kind = str13;
            this.sourceFormSignature = str14;
        }

        public /* synthetic */ PendingSubmissionCandidate(String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, String str8, String str9, boolean z, String str10, String str11, String str12, String str13, String str14, int i3) {
            this(str, str2, str3, str4, str5, i2, str6, str7, str8, str9, z, str10, str11, str12, str13, str14);
        }

        private boolean matchesAcceptedRedirect(String str, AcceptedMainFrameRedirect acceptedMainFrameRedirect) {
            if (acceptedMainFrameRedirect == null || acceptedMainFrameRedirect.candidate.get() != this || !AcceptedMainFrameRedirect.m1421(str, acceptedMainFrameRedirect)) {
                return false;
            }
            if (!"get".equals(this.submissionMethod) && !"post".equals(this.submissionMethod)) {
                return false;
            }
            String origin = PasswordAutofillManager.getOrigin(this.submissionAction);
            String origin2 = PasswordAutofillManager.getOrigin(str);
            if (TextUtils.isEmpty(this.topOrigin) || !this.topOrigin.equals(this.sourceOrigin) || !this.topOrigin.equals(origin) || TextUtils.isEmpty(origin2)) {
                return false;
            }
            return (this.topOrigin.startsWith("https://") && origin2.startsWith("http://")) ? false : true;
        }

        public boolean canDepartForNavigation(String str, AcceptedMainFrameRedirect acceptedMainFrameRedirect) {
            if (isNavigationFresh() && hasSameContextTarget()) {
                if (isScriptedAuthentication()) {
                    if (PasswordAutofillManager.isSameOriginNonFragmentNavigation(this.sourceUrl, str) || (this.submitControl && isWithinFormNavigationWindow() && matchesAcceptedRedirect(str, acceptedMainFrameRedirect))) {
                    }
                } else if (!PasswordAutofillManager.navigationMatchesSubmissionAction(str, this.submissionAction, this.submissionMethod)) {
                    return matchesAcceptedRedirect(str, acceptedMainFrameRedirect);
                }
                return true;
            }
            return false;
        }

        public boolean canPromoteForNavigation(String str, AcceptedMainFrameRedirect acceptedMainFrameRedirect) {
            return this.navigationConfirmed && canDepartForNavigation(str, acceptedMainFrameRedirect);
        }

        public boolean hasSameContextTarget() {
            return PasswordAutofillManager.isSameContextSubmissionTarget(this.submissionTarget);
        }

        public boolean isFormTriggered() {
            return "form".equals(this.trigger);
        }

        public boolean isFresh() {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.createdAt;
            return elapsedRealtime >= 0 && elapsedRealtime < retentionMs();
        }

        public boolean isNavigationFresh() {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.createdAt;
            return elapsedRealtime >= 0 && elapsedRealtime < (isScriptedAuthentication() ? PasswordAutofillManager.SCRIPTED_SUBMISSION_CANDIDATE_TTL_MS : PasswordAutofillManager.SUBMISSION_CANDIDATE_TTL_MS);
        }

        public boolean isScriptedAuthentication() {
            return "script-auth".equals(this.trigger);
        }

        public boolean isWithinFormNavigationWindow() {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.createdAt;
            return elapsedRealtime >= 0 && elapsedRealtime < PasswordAutofillManager.SUBMISSION_CANDIDATE_TTL_MS;
        }

        public boolean matches(String str, BridgeDocumentContext bridgeDocumentContext) {
            return this.candidateId.equals(str) && matchesDocument(bridgeDocumentContext);
        }

        public boolean matchesDocument(BridgeDocumentContext bridgeDocumentContext) {
            return this.documentToken.equals(bridgeDocumentContext.documentToken) && this.sourceOrigin.equals(bridgeDocumentContext.sourceOrigin) && this.navigationGeneration == bridgeDocumentContext.navigationGeneration;
        }

        public boolean matchesNavigationConfirmation(JSONObject jSONObject, String str) {
            return TextUtils.equals(this.candidateId, jSONObject.optString("candidateId")) && TextUtils.equals(this.formId, jSONObject.optString("formId")) && TextUtils.equals(this.action, jSONObject.optString("action")) && TextUtils.equals(this.sourceUrl, jSONObject.optString("href")) && TextUtils.equals(this.sourceUrl, str) && TextUtils.equals(this.topOrigin, jSONObject.optString("topOrigin"));
        }

        public boolean matchesScriptedEvidence(JSONObject jSONObject, String str, boolean z) {
            if (isScriptedAuthentication() && TextUtils.equals(this.candidateId, jSONObject.optString("candidateId")) && TextUtils.equals(this.formId, jSONObject.optString("formId")) && TextUtils.equals(this.action, jSONObject.optString("action")) && TextUtils.equals(this.kind, jSONObject.optString("kind")) && TextUtils.equals(this.sourceFormSignature, jSONObject.optString("sourceFormSignature")) && TextUtils.equals(this.sourceUrl, jSONObject.optString("href")) && TextUtils.equals(this.sourceUrl, str) && TextUtils.equals(this.topOrigin, jSONObject.optString("topOrigin"))) {
                return !z || jSONObject.optBoolean("successVisible", false);
            }
            return false;
        }

        public long retentionMs() {
            return isScriptedAuthentication() ? PasswordAutofillManager.SCRIPTED_SUBMISSION_CANDIDATE_TTL_MS : PasswordAutofillManager.SUBMISSION_CANDIDATE_TTL_MS;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class SubmissionCredentialMatch {
        final boolean blockedByHttpsOnly;
        final PasswordEntry entry;
        static final SubmissionCredentialMatch NONE = new SubmissionCredentialMatch(null, false);
        private static final SubmissionCredentialMatch BLOCKED = new SubmissionCredentialMatch(null, true);

        private SubmissionCredentialMatch(PasswordEntry passwordEntry, boolean z) {
            this.entry = passwordEntry;
            this.blockedByHttpsOnly = z;
        }

        public static SubmissionCredentialMatch forEntry(PasswordEntry passwordEntry, boolean z) {
            return (z || !passwordEntry.isHttpsOnly()) ? new SubmissionCredentialMatch(passwordEntry, false) : BLOCKED;
        }
    }

    public PasswordAutofillManager(LightningView lightningView) {
        this.mLightningViewRef = new WeakReference<>(lightningView);
    }

    public DetectedForm activeSuggestionForm(String str, PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt) {
        DetectedForm detectedForm;
        DetectedForm detectedForm2;
        if (this.mAutofillSheet != autofillPrompt || !autofillPrompt.isShowing() || !str.equals(this.mActiveSheetPromptKey) || isSaveUpdatePromptKey(this.mActiveSheetPromptKey) || (detectedForm = this.mActiveSuggestionForm) == null || (detectedForm2 = this.mForms.get(detectedForm.formId)) == null) {
            return null;
        }
        if (detectedForm2 == detectedForm || detectedForm2.retainsRenderedTargetsFrom(detectedForm)) {
            return detectedForm;
        }
        return null;
    }

    private synchronized void advanceOrClearPendingIdentifierForNavigation(String str) {
        PendingIdentifier pendingIdentifier = this.mPendingIdentifier;
        if (pendingIdentifier != null && !pendingIdentifier.advanceForNavigation(str, this.mGeneration.get() + 1)) {
            this.mPendingIdentifier = null;
        }
    }

    private synchronized void advanceOrClearPendingIdentifierForRoute(String str) {
        PendingIdentifier pendingIdentifier = this.mPendingIdentifier;
        if (pendingIdentifier != null && !pendingIdentifier.advanceForRoute(str, this.mGeneration.get())) {
            this.mPendingIdentifier = null;
        }
    }

    private void blockCurrentDocumentCredentialCapture(boolean z) {
        int i2 = this.mGeneration.get();
        BridgeDocumentContext bridgeDocumentContext = this.mCurrentBridgeDocument;
        DocumentCredentialCaptureBlock documentCredentialCaptureBlock = this.mDocumentCaptureBlock;
        boolean z2 = false;
        boolean z3 = !z || (documentCredentialCaptureBlock != null && documentCredentialCaptureBlock.navigationGeneration == i2 && documentCredentialCaptureBlock.invalidatesResolvedPrompt);
        String str = (bridgeDocumentContext == null || bridgeDocumentContext.navigationGeneration != i2) ? "" : bridgeDocumentContext.documentToken;
        if (TextUtils.isEmpty(str) && documentCredentialCaptureBlock != null && documentCredentialCaptureBlock.navigationGeneration == i2) {
            str = documentCredentialCaptureBlock.documentToken;
        }
        this.mDocumentCaptureBlock = new DocumentCredentialCaptureBlock(i2, str, z3, 0);
        clearPendingIdentifier();
        clearPendingSubmissionCandidate();
        PendingSubmission pendingSubmission = this.mPendingSubmission;
        String str2 = this.mActiveSheetPromptKey;
        if (isSaveUpdatePromptKey(str2) || (!TextUtils.isEmpty(str2) && str2.startsWith("choose-update|"))) {
            z2 = true;
        }
        if (z) {
            if (z2 || pendingSubmission == null) {
                return;
            }
            clearPendingSubmission(pendingSubmission);
            return;
        }
        if (pendingSubmission != null) {
            pendingSubmission.captureConflictInvalidated = true;
        }
        dismissAutofillSheet();
        clearPendingCredentialState(true);
    }

    private boolean canDeliverCredentialMutationSuccess(Activity activity, WebView webView, int i2, int i3) {
        LightningView lightningView;
        return this.mHostResumed && !this.mDestroyed.get() && !activity.isFinishing() && !activity.isDestroyed() && this.mGeneration.get() == i3 && (lightningView = this.mLightningViewRef.get()) != null && lightningView.getId() == i2 && lightningView.isCurrentTab() && lightningView.getWebView() == webView && lightningView.getAppActivity() == activity;
    }

    private void cancelMatchingSubmissionCandidate(JSONObject jSONObject, BridgeDocumentContext bridgeDocumentContext) {
        String optString = jSONObject.optString("candidateId");
        PendingSubmissionCandidate pendingSubmissionCandidate = this.mPendingSubmissionCandidate;
        if (pendingSubmissionCandidate == null || !pendingSubmissionCandidate.matches(optString, bridgeDocumentContext)) {
            return;
        }
        clearPendingSubmissionCandidate(pendingSubmissionCandidate);
    }

    private void clearBridgeDocumentContexts() {
        discardDepartingSubmissionCandidate();
        this.mCurrentBridgeDocument = null;
        this.mExpectedBridgeDocumentUrl = null;
    }

    private void clearDetectedForms() {
        clearDetectedForms(false);
    }

    private void clearDetectedForms(boolean z) {
        this.mForms.clear();
        if (!z || !isSaveUpdatePromptKey(this.mActiveSheetPromptKey)) {
            dismissAutofillSheet();
        }
        this.mDismissedSheetPromptKey = null;
    }

    private void clearPageState(boolean z) {
        clearPageState(z, false);
    }

    private void clearPageState(boolean z, boolean z2) {
        this.mScheduledFormsGeneration = -1;
        clearDetectedForms(z2);
        clearPendingCredentialState(z);
        this.mCurrentCredentialHost = null;
    }

    private void clearPendingCredentialState(boolean z) {
        clearPendingCredentialState(z, null);
    }

    private void clearPendingCredentialState(boolean z, PendingSubmissionCandidate pendingSubmissionCandidate) {
        DepartingSubmissionCandidate departingSubmissionCandidate;
        clearPendingIdentifier();
        if (pendingSubmissionCandidate == null || this.mPendingSubmissionCandidate != pendingSubmissionCandidate || (departingSubmissionCandidate = this.mDepartingSubmissionCandidate) == null || departingSubmissionCandidate.candidate != pendingSubmissionCandidate) {
            clearPendingSubmissionCandidate();
        }
        this.mLastFilledCredential = null;
        if (z) {
            clearPendingSubmission(null);
        }
    }

    private synchronized void clearPendingIdentifier() {
        this.mPendingIdentifier = null;
    }

    private void clearPendingSubmission(PendingSubmission pendingSubmission) {
        if (pendingSubmission == null || this.mPendingSubmission == pendingSubmission) {
            this.mPendingSubmission = null;
            clearPendingSubmissionOutcomeEvaluation();
            if (pendingSubmission == null || this.mPendingSubmissionExpiryOwner == pendingSubmission) {
                sMainHandler.removeCallbacks(this.mPendingSubmissionExpiryRunnable);
                this.mPendingSubmissionExpiryOwner = null;
            }
        }
    }

    private void clearPendingSubmissionCandidate() {
        clearPendingSubmissionCandidate(null);
    }

    private void clearPendingSubmissionCandidate(PendingSubmissionCandidate pendingSubmissionCandidate) {
        PendingSubmissionCandidate pendingSubmissionCandidate2;
        if (pendingSubmissionCandidate == null || this.mPendingSubmissionCandidate == pendingSubmissionCandidate) {
            PendingSubmissionCandidate pendingSubmissionCandidate3 = this.mPendingSubmissionCandidate;
            this.mPendingSubmissionCandidate = null;
            AcceptedMainFrameRedirect acceptedMainFrameRedirect = this.mAcceptedMainFrameRedirect;
            if (pendingSubmissionCandidate3 != null && acceptedMainFrameRedirect != null && acceptedMainFrameRedirect.candidate.get() == pendingSubmissionCandidate3) {
                acceptedMainFrameRedirect.resolveCandidateProof();
            }
            DepartingSubmissionCandidate departingSubmissionCandidate = this.mDepartingSubmissionCandidate;
            if (departingSubmissionCandidate != null && (pendingSubmissionCandidate == null || (pendingSubmissionCandidate2 = departingSubmissionCandidate.candidate) == pendingSubmissionCandidate || pendingSubmissionCandidate2 == pendingSubmissionCandidate3)) {
                departingSubmissionCandidate.resolveAcceptedNavigationProof();
                this.mDepartingSubmissionCandidate = null;
            }
            sMainHandler.removeCallbacks(this.mPendingSubmissionCandidateExpiryRunnable);
        }
    }

    private void clearPendingSubmissionOutcomeEvaluation() {
        sMainHandler.removeCallbacks(this.mPendingSubmissionOutcomeRunnable);
        this.mPendingSubmissionOutcomeOwner = null;
        this.mPendingSubmissionOutcomeDueAt = -1L;
    }

    public void clearResolvedPendingCredentialState() {
        clearPendingCredentialState(true);
    }

    private void clearSubmissionCandidateForConfirmedMessage(BridgeDocumentContext bridgeDocumentContext) {
        PendingSubmissionCandidate pendingSubmissionCandidate = this.mPendingSubmissionCandidate;
        if (pendingSubmissionCandidate == null || !pendingSubmissionCandidate.matchesDocument(bridgeDocumentContext)) {
            return;
        }
        clearPendingSubmissionCandidate(pendingSubmissionCandidate);
    }

    private void collectDetectedFormsFromTopDocument() {
        if (!isPasswordManagerEnabledForCurrentPage()) {
            clearPageState(true);
            return;
        }
        LightningView lightningView = this.mLightningViewRef.get();
        if (lightningView == null || lightningView.getWebView() == null) {
            return;
        }
        final EWebView webView = lightningView.getWebView();
        final int i2 = this.mGeneration.get();
        final String origin = getOrigin(webView.getUrl());
        final BridgeDocumentContext bridgeDocumentContext = this.mCurrentBridgeDocument;
        if (TextUtils.isEmpty(origin) || bridgeDocumentContext == null || !origin.equals(bridgeDocumentContext.sourceOrigin)) {
            return;
        }
        executeInCurrentDocument(bridgeDocumentContext, "(function(){var p=window.__idmPasswordManager;return p&&typeof p.collectForms==='function'?p.collectForms(" + JSONObject.quote(bridgeDocumentContext.documentToken) + "):null;})()", new ValueCallback() { // from class: acr.browser.lightning.database.passwords.c
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                PasswordAutofillManager.this.lambda$collectDetectedFormsFromTopDocument$7(i2, bridgeDocumentContext, origin, webView, (String) obj);
            }
        });
    }

    private AcceptedMainFrameRedirect consumeAcceptedMainFrameRedirect(WebView webView, String str) {
        LightningView lightningView;
        AcceptedMainFrameRedirect acceptedMainFrameRedirect = this.mAcceptedMainFrameRedirect;
        this.mAcceptedMainFrameRedirect = null;
        if (acceptedMainFrameRedirect != null && (lightningView = this.mLightningViewRef.get()) != null && lightningView.getWebView() == webView && acceptedMainFrameRedirect.request.matchesCurrentOwner(this) && AcceptedMainFrameRedirect.m1421(str, acceptedMainFrameRedirect)) {
            return acceptedMainFrameRedirect;
        }
        return null;
    }

    private static JSONObject createFillPayload(DetectedForm detectedForm, String str, String str2, boolean z, boolean z2) {
        boolean z3 = false;
        boolean z4 = (z || TextUtils.isEmpty(str) || !detectedForm.hasUsername()) ? false : true;
        boolean z5 = !TextUtils.isEmpty(str2) && (!z ? !detectedForm.hasCredentialPasswordTarget() : !detectedForm.hasGeneratedPasswordTarget());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("expectedTopOrigin", detectedForm.topOrigin);
        jSONObject.put("formId", detectedForm.formId);
        jSONObject.put("action", detectedForm.action);
        jSONObject.put("usernameFieldId", detectedForm.usernameFieldId);
        jSONObject.put("passwordFieldIds", new JSONArray((Collection) detectedForm.passwordFieldIds));
        jSONObject.put("currentPasswordFieldIds", new JSONArray((Collection) detectedForm.currentPasswordFieldIds));
        jSONObject.put("newPasswordFieldIds", new JSONArray((Collection) detectedForm.newPasswordFieldIds));
        jSONObject.put("confirmPasswordFieldIds", new JSONArray((Collection) detectedForm.confirmPasswordFieldIds));
        jSONObject.put("fillUsername", z4);
        jSONObject.put("fillPassword", z5);
        if (!z4 || str == null) {
            str = "";
        }
        jSONObject.put("username", str);
        if (!z5 || str2 == null) {
            str2 = "";
        }
        jSONObject.put("password", str2);
        jSONObject.put("mode", z ? "generated" : "credential");
        if (!z && z2) {
            z3 = true;
        }
        jSONObject.put("httpsOnly", z3);
        jSONObject.put("kind", detectedForm.kind);
        return jSONObject;
    }

    private static String credentialHostFromUrl(String str) {
        String normalizeBrowserUrl;
        return (shouldSkipUrl(str) || (normalizeBrowserUrl = PasswordCredentialTarget.normalizeBrowserUrl(str)) == null) ? "" : normalizeBrowserUrl;
    }

    public static boolean credentialHostMatches(String str, String str2) {
        return PasswordCredentialTarget.matches(str, str2);
    }

    private static List<PasswordEntry> credentialsAllowedForForm(List<PasswordEntry> list, List<PasswordEntry> list2, String str, DetectedForm detectedForm) {
        return credentialsAllowedForTransport(list, list2, str, detectedForm.action, detectedForm.httpsOnlyEligible);
    }

    public static List<PasswordEntry> credentialsAllowedForTransport(List<PasswordEntry> list, List<PasswordEntry> list2, String str, String str2, boolean z) {
        return (z && PasswordCredentialTarget.isCredentialTransportAllowed(true, str, str2)) ? list : list2;
    }

    public void decryptAndFill(LightningView lightningView, final DetectedForm detectedForm, PasswordEntry passwordEntry, final String str, int i2, String str2, PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt) {
        Activity appActivity = lightningView.getAppActivity();
        xd xdVar = new xd(this, appActivity, str2, autofillPrompt, 24);
        if (appActivity != null && !appActivity.isFinishing()) {
            if (this.mDestroyed.get() || !this.mHostResumed || this.mGeneration.get() != i2 || !lightningView.isCurrentTab() || this.mAutofillSheet != autofillPrompt || !str2.equals(this.mActiveSheetPromptKey)) {
                return;
            }
            if (detectedForm.supportsCredentialFill() && isPasswordManagerEnabledForCurrentPage()) {
                long j = rz0.f13245.f11413;
                final PasswordEntry m8935 = rz0.m8935(passwordEntry.getId(), str);
                if (m8935 != null && rz0.f13245.f11413 == j) {
                    EWebView webView = lightningView.getWebView();
                    String url = webView == null ? null : webView.getUrl();
                    if (isCredentialAllowedForTransport(m8935, url, detectedForm.action, detectedForm.httpsOnlyEligible)) {
                        boolean hasCredentialPasswordTarget = detectedForm.hasCredentialPasswordTarget();
                        String decryptedPassword = hasCredentialPasswordTarget ? m8935.getDecryptedPassword() : "";
                        final boolean z = !TextUtils.isEmpty(m8935.getUsername()) && detectedForm.hasUsername();
                        final boolean z2 = hasCredentialPasswordTarget && !TextUtils.isEmpty(decryptedPassword);
                        if ((z || z2) && !this.mDestroyed.get() && this.mGeneration.get() == i2 && isPasswordManagerEnabledForCurrentPage()) {
                            final FilledCredential filledCredential = new FilledCredential(m8935.getId(), m8935.getDomain(), m8935.getUsername(), detectedForm.topOrigin, detectedForm.formId, detectedForm.action, detectedForm.kind, 0);
                            fillDetectedForm(lightningView, detectedForm, m8935.getUsername(), decryptedPassword, str, false, j, m8935.isHttpsOnly(), i2, new FillResultCallback() { // from class: acr.browser.lightning.database.passwords.g
                                @Override // acr.browser.lightning.database.passwords.PasswordAutofillManager.FillResultCallback
                                public final void onResult(JSONObject jSONObject) {
                                    PasswordAutofillManager.this.lambda$decryptAndFill$16(z2, filledCredential, z, detectedForm, str, m8935, jSONObject);
                                }
                            }, xdVar);
                            return;
                        }
                    } else if (m8935.isHttpsOnly() && !PasswordCredentialTarget.isCredentialTransportAllowed(true, url, detectedForm.action)) {
                        d43.m4315(appActivity, appActivity.getString(R.string.pm_https_only_refused), 1);
                        reconcileSuggestionStripAfterFailedFill(str2, autofillPrompt);
                        return;
                    }
                }
            }
        }
        runFillFailure(xdVar);
    }

    private boolean deferSaveUpdatePromptUntilHostResumed(PendingSubmission pendingSubmission) {
        if (pendingSubmission != this.mPendingSubmission || this.mHostResumed || !isSameCurrentTab(pendingSubmission)) {
            return false;
        }
        pendingSubmission.promptPrepared = false;
        return true;
    }

    private void discardDepartingSubmissionCandidate() {
        DepartingSubmissionCandidate departingSubmissionCandidate = this.mDepartingSubmissionCandidate;
        if (departingSubmissionCandidate != null) {
            this.mDepartingSubmissionCandidate = null;
            clearPendingSubmissionCandidate(departingSubmissionCandidate.candidate);
        }
    }

    public void dismissAuthEntrySheetAfterAcceptedSubmission(PendingSubmission pendingSubmission) {
        if (pendingSubmission == this.mPendingSubmission && isSameCurrentTab(pendingSubmission)) {
            String str = this.mActiveSheetPromptKey;
            if (!TextUtils.isEmpty(str) && !isSaveUpdatePromptKey(str)) {
                dismissAutofillSheet();
                this.mDismissedSheetPromptKey = null;
            }
            clearResolvedPendingCredentialState();
        }
    }

    private void dismissAutofillSheet() {
        PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt = this.mAutofillSheet;
        this.mAutofillSheet = null;
        this.mActiveSheetPromptKey = null;
        this.mActiveSuggestionForm = null;
        if (autofillPrompt != null) {
            autofillPrompt.dismiss();
        }
    }

    private void dismissAutofillSheetAfterRendererGone() {
        PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt = this.mAutofillSheet;
        this.mAutofillSheet = null;
        this.mActiveSheetPromptKey = null;
        this.mActiveSuggestionForm = null;
        if (autofillPrompt != null) {
            autofillPrompt.dismissAfterRendererGone();
        }
    }

    public void dismissAutofillSheetPreservingPendingState() {
        PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt = this.mAutofillSheet;
        if (autofillPrompt != null) {
            this.mSuppressedDismissCallbacks.add(autofillPrompt);
        }
        dismissAutofillSheet();
    }

    private void dropUnsettledSubmissionOnDeparture() {
        PendingSubmission pendingSubmission = this.mPendingSubmission;
        if (pendingSubmission == null || pendingSubmission.unsettledLoginSurfaceGeneration != this.mGeneration.get()) {
            return;
        }
        clearPendingSubmission(pendingSubmission);
    }

    private static boolean equalsAsciiIgnoreCase(String str, String str2) {
        if (str.length() != str2.length()) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt >= 'A' && charAt <= 'Z') {
                charAt = (char) (charAt + ' ');
            }
            if (charAt != str2.charAt(i2)) {
                return false;
            }
        }
        return true;
    }

    private void evaluatePendingSubmission() {
        final PendingSubmission pendingSubmission = this.mPendingSubmission;
        if (pendingSubmission == null || this.mDestroyed.get()) {
            return;
        }
        if (!isCredentialSavingAllowed()) {
            clearResolvedPendingCredentialState();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (pendingSubmission.isFresh()) {
            LightningView lightningView = this.mLightningViewRef.get();
            if (lightningView == null || lightningView.getWebView() == null) {
                return;
            }
            if (isPasswordManagerEnabledForUrl(pendingSubmission.sourceUrl)) {
                final String url = lightningView.getWebView().getUrl();
                if (!shouldSkipUrl(url)) {
                    pendingSubmission.observeDestination(url, elapsedRealtime);
                    if (!pendingSubmission.requiresScriptedSuccessProof || isSubmissionDestinationReady(pendingSubmission, url, elapsedRealtime)) {
                        if (hasCurrentSubmissionOutcomeCollector(url)) {
                            BridgeDocumentContext bridgeDocumentContext = this.mCurrentBridgeDocument;
                            if (bridgeDocumentContext != null) {
                                String str = "(function(){var p=window.__idmPasswordManager;return p&&typeof p.collectOutcome==='function'?p.collectOutcome(" + JSONObject.quote(bridgeDocumentContext.documentToken) + "," + JSONObject.quote(pendingSubmission.formId) + "," + JSONObject.quote(pendingSubmission.action) + "," + JSONObject.quote(pendingSubmission.kind) + "," + JSONObject.quote(pendingSubmission.sourceFormSignature) + "," + JSONObject.quote(pendingSubmission.sourceDocumentToken) + "):null;})()";
                                final int i2 = this.mGeneration.get();
                                if (executeInCurrentDocument(bridgeDocumentContext, str, new ValueCallback() { // from class: acr.browser.lightning.database.passwords.r
                                    @Override // android.webkit.ValueCallback
                                    public final void onReceiveValue(Object obj) {
                                        PasswordAutofillManager.this.lambda$evaluatePendingSubmission$20(i2, pendingSubmission, url, (String) obj);
                                    }
                                })) {
                                    return;
                                }
                            }
                        }
                    }
                    schedulePendingOutcomeRetry(pendingSubmission);
                    return;
                }
            }
        }
        clearPendingSubmission(pendingSubmission);
    }

    private boolean executeInCurrentDocument(final BridgeDocumentContext bridgeDocumentContext, String str, final ValueCallback<String> valueCallback) {
        if (!this.mDestroyed.get() && this.mBridgeInstalled && bridgeDocumentContext == this.mCurrentBridgeDocument && bridgeDocumentContext.navigationGeneration == this.mGeneration.get()) {
            LightningView lightningView = this.mLightningViewRef.get();
            final EWebView webView = lightningView == null ? null : lightningView.getWebView();
            if (webView != null && bridgeDocumentContext.sourceOrigin.equals(getOrigin(webView.getUrl()))) {
                try {
                    webView.evaluateJavascript(str, new ValueCallback() { // from class: acr.browser.lightning.database.passwords.e
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            PasswordAutofillManager.this.lambda$executeInCurrentDocument$40(bridgeDocumentContext, webView, valueCallback, (String) obj);
                        }
                    });
                    return true;
                } catch (IllegalStateException unused) {
                }
            }
        }
        return false;
    }

    public void expirePendingSubmissionCandidateWhenDue() {
        PendingSubmissionCandidate pendingSubmissionCandidate = this.mPendingSubmissionCandidate;
        if (pendingSubmissionCandidate != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - pendingSubmissionCandidate.createdAt;
            long retentionMs = pendingSubmissionCandidate.retentionMs();
            if (elapsedRealtime < 0 || elapsedRealtime >= retentionMs) {
                clearPendingSubmissionCandidate(pendingSubmissionCandidate);
            } else {
                sMainHandler.postDelayed(this.mPendingSubmissionCandidateExpiryRunnable, retentionMs - elapsedRealtime);
            }
        }
    }

    private void expirePendingSubmissionWhenDue(PendingSubmission pendingSubmission) {
        if (pendingSubmission == this.mPendingSubmission) {
            if (60000 - (SystemClock.elapsedRealtime() - pendingSubmission.outcomeStartedAt) > 0) {
                schedulePendingSubmissionExpiry(pendingSubmission);
                return;
            }
            if (this.mPendingSubmissionExpiryOwner == pendingSubmission) {
                this.mPendingSubmissionExpiryOwner = null;
            }
            String str = this.mActiveSheetPromptKey;
            if (isSaveUpdatePromptKey(str) || (!TextUtils.isEmpty(str) && str.startsWith("choose-update|"))) {
                dismissAutofillSheetPreservingPendingState();
            }
            clearResolvedPendingCredentialState();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0092, code lost:
    
        if (r14.hasCredentialPasswordTarget() != false) goto L110;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void fillDetectedForm(final LightningView lightningView, final DetectedForm detectedForm, String str, String str2, final String str3, boolean z, long j, boolean z2, final int i2, final FillResultCallback fillResultCallback, final Runnable runnable) {
        final EWebView webView;
        boolean z3;
        final BridgeDocumentContext bridgeDocumentContext;
        if ((!z || isCredentialSavingAllowed()) && (webView = lightningView.getWebView()) != null && this.mGeneration.get() == i2) {
            String url = webView.getUrl();
            if (!shouldSkipUrl(url) && isPasswordManagerEnabled(webView.getContext().getApplicationContext(), url)) {
                String origin = getOrigin(url);
                String credentialHostFromUrl = credentialHostFromUrl(url);
                if (detectedForm.topOrigin.equals(origin) && !TextUtils.isEmpty(credentialHostFromUrl) && credentialHostMatches(credentialHostFromUrl, str3) && (z || (rz0.f13245.f11413 == j && PasswordCredentialTarget.isCredentialTransportAllowed(z2, url, detectedForm.action) && (!z2 || detectedForm.httpsOnlyEligible)))) {
                    boolean z4 = false;
                    if (!z) {
                        if (!TextUtils.isEmpty(str) && detectedForm.hasUsername()) {
                            z3 = true;
                            if (!TextUtils.isEmpty(str2)) {
                                if (z) {
                                    if (detectedForm.hasGeneratedPasswordTarget()) {
                                        z4 = true;
                                    }
                                }
                            }
                            if ((!z3 || z4) && (bridgeDocumentContext = this.mCurrentBridgeDocument) != null && detectedForm.topOrigin.equals(bridgeDocumentContext.sourceOrigin)) {
                                String str4 = "(function(expectedOrigin,credentialPayload){if(window.location.origin!==expectedOrigin){return null;}var manager=window.__idmPasswordManager;return manager&&typeof manager.fillCredential==='function'?manager.fillCredential(" + JSONObject.quote(bridgeDocumentContext.documentToken) + ",credentialPayload):null;})(" + JSONObject.quote(detectedForm.topOrigin) + "," + JSONObject.quote(createFillPayload(detectedForm, str, str2, z, z2).toString()) + ")";
                                if ((!z || rz0.f13245.f11413 == j) && executeInCurrentDocument(bridgeDocumentContext, str4, new ValueCallback() { // from class: acr.browser.lightning.database.passwords.i
                                    @Override // android.webkit.ValueCallback
                                    public final void onReceiveValue(Object obj) {
                                        PasswordAutofillManager.this.lambda$fillDetectedForm$17(i2, bridgeDocumentContext, lightningView, webView, runnable, detectedForm, str3, fillResultCallback, (String) obj);
                                    }
                                })) {
                                    return;
                                }
                            }
                            runFillFailure(runnable);
                            return;
                        }
                    }
                    z3 = false;
                    if (!TextUtils.isEmpty(str2)) {
                    }
                    if (!z3) {
                    }
                    String str42 = "(function(expectedOrigin,credentialPayload){if(window.location.origin!==expectedOrigin){return null;}var manager=window.__idmPasswordManager;return manager&&typeof manager.fillCredential==='function'?manager.fillCredential(" + JSONObject.quote(bridgeDocumentContext.documentToken) + ",credentialPayload):null;})(" + JSONObject.quote(detectedForm.topOrigin) + "," + JSONObject.quote(createFillPayload(detectedForm, str, str2, z, z2).toString()) + ")";
                    if (!z) {
                    }
                    return;
                }
            }
        }
        runFillFailure(runnable);
    }

    private BridgeDocumentContext findBridgeDocumentContext(String str, String str2) {
        BridgeDocumentContext bridgeDocumentContext = this.mCurrentBridgeDocument;
        if (bridgeDocumentContext == null || !BridgeDocumentContext.m1422(this.mGeneration.get(), str, str2, bridgeDocumentContext)) {
            return null;
        }
        return bridgeDocumentContext;
    }

    private SubmissionCredentialMatch findExistingInCachedEntries(List<PasswordEntry> list, PendingSubmission pendingSubmission) {
        if (TextUtils.isEmpty(pendingSubmission.username)) {
            return SubmissionCredentialMatch.NONE;
        }
        FilledCredential filledCredential = this.mLastFilledCredential;
        return findSubmissionCredentialMatch(list, pendingSubmission.domain, pendingSubmission.username, (filledCredential != null && filledCredential.matches(pendingSubmission.domain, pendingSubmission.topOrigin, pendingSubmission.formId, pendingSubmission.action, pendingSubmission.kind) && pendingSubmission.username.equals(filledCredential.username)) ? filledCredential.id : -1L, pendingSubmission.httpsOnlyDefault);
    }

    private static GeneratedPasswordRecovery findGeneratedRecoveryForSecret(Context context, String str, String str2) {
        List<GeneratedPasswordRecovery> m8970 = rz0.m8970(context);
        if (m8970 == null) {
            return null;
        }
        for (GeneratedPasswordRecovery generatedPasswordRecovery : m8970) {
            if (str.equals(generatedPasswordRecovery.getTarget()) && str2.equals(generatedPasswordRecovery.getPassword())) {
                return generatedPasswordRecovery;
            }
        }
        return null;
    }

    public static long findReadonlyUsernameHintCredentialId(List<PasswordEntry> list, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return -1L;
        }
        long j = -1;
        for (PasswordEntry passwordEntry : list) {
            if (str2.equals(passwordEntry.getUsername()) && credentialHostMatches(str, passwordEntry.getDomain())) {
                if (j != -1 || passwordEntry.getId() < 0) {
                    return -1L;
                }
                j = passwordEntry.getId();
            }
        }
        return j;
    }

    public static SubmissionCredentialMatch findSubmissionCredentialMatch(List<PasswordEntry> list, String str, String str2, long j, boolean z) {
        if (list != null && !TextUtils.isEmpty(str2)) {
            PasswordEntry passwordEntry = null;
            for (PasswordEntry passwordEntry2 : list) {
                if (str2.equals(passwordEntry2.getUsername()) && credentialHostMatches(str, passwordEntry2.getDomain())) {
                    if (passwordEntry2.getId() == j) {
                        return SubmissionCredentialMatch.forEntry(passwordEntry2, z);
                    }
                    if (passwordEntry == null) {
                        passwordEntry = passwordEntry2;
                    }
                }
            }
            if (passwordEntry != null) {
                return SubmissionCredentialMatch.forEntry(passwordEntry, z);
            }
        }
        return SubmissionCredentialMatch.NONE;
    }

    /* renamed from: finishAcceptedNavigationCandidateProof */
    public void lambda$requestAcceptedNavigationCandidateProof$2(AcceptedMainFrameRedirect acceptedMainFrameRedirect, PendingSubmissionCandidate pendingSubmissionCandidate, BridgeDocumentContext bridgeDocumentContext, WebView webView, String str) {
        if (!acceptedMainFrameRedirect.candidateProofPending || acceptedMainFrameRedirect.candidateProofResolved) {
            return;
        }
        boolean z = false;
        acceptedMainFrameRedirect.candidateProofPending = false;
        acceptedMainFrameRedirect.candidateProofResolved = true;
        if (pendingSubmissionCandidate.navigationConfirmed) {
            return;
        }
        JSONObject parseJsObject = parseJsObject(str);
        if (pendingSubmissionCandidate.isFresh() && parseJsObject != null && pendingSubmissionCandidate.matchesNavigationConfirmation(parseJsObject, pendingSubmissionCandidate.sourceUrl)) {
            z = true;
        }
        LightningView lightningView = this.mLightningViewRef.get();
        String url = webView.getUrl();
        if (z && this.mAcceptedMainFrameRedirect == acceptedMainFrameRedirect && this.mPendingSubmissionCandidate == pendingSubmissionCandidate && this.mCurrentBridgeDocument == bridgeDocumentContext && bridgeDocumentContext.navigationGeneration == this.mGeneration.get() && acceptedMainFrameRedirect.sourceGeneration == this.mGeneration.get() && acceptedMainFrameRedirect.request.sourceView.get() == webView && lightningView != null && lightningView.getWebView() == webView && lightningView.isCurrentTab() && (TextUtils.equals(pendingSubmissionCandidate.sourceUrl, url) || TextUtils.equals(acceptedMainFrameRedirect.url, url))) {
            pendingSubmissionCandidate.navigationConfirmed = true;
            return;
        }
        DepartingSubmissionCandidate departingSubmissionCandidate = this.mDepartingSubmissionCandidate;
        if (z && departingSubmissionCandidate != null && departingSubmissionCandidate.acceptedRedirect == acceptedMainFrameRedirect && departingSubmissionCandidate.candidate == pendingSubmissionCandidate && departingSubmissionCandidate.document == bridgeDocumentContext && this.mPendingSubmissionCandidate == pendingSubmissionCandidate && this.mPendingSubmission == departingSubmissionCandidate.pendingSubmission && departingSubmissionCandidate.matchesAcceptedProofOwner(this, webView)) {
            pendingSubmissionCandidate.navigationConfirmed = true;
            if (pendingSubmissionCandidate.canPromoteForNavigation(departingSubmissionCandidate.destinationUrl, acceptedMainFrameRedirect)) {
                this.mDepartingSubmissionCandidate = null;
                promoteMatchingSubmissionCandidate(pendingSubmissionCandidate.candidateId, bridgeDocumentContext);
                return;
            }
        }
        clearPendingSubmissionCandidate(pendingSubmissionCandidate);
    }

    /* renamed from: finishRouteChangeAfterCandidateConfirmation */
    public void lambda$onVisitedHistoryChanged$5(WebView webView, BridgeDocumentContext bridgeDocumentContext, PendingSubmissionCandidate pendingSubmissionCandidate, int i2, String str, String str2) {
        LightningView lightningView = this.mLightningViewRef.get();
        if (!this.mDestroyed.get() && lightningView != null && lightningView.getWebView() == webView && bridgeDocumentContext == this.mCurrentBridgeDocument && i2 == this.mGeneration.get() && bridgeDocumentContext.navigationGeneration == i2 && TextUtils.equals(str, webView.getUrl()) && bridgeDocumentContext.sourceOrigin.equals(getOrigin(str))) {
            PendingSubmissionCandidate pendingSubmissionCandidate2 = this.mPendingSubmissionCandidate;
            if (pendingSubmissionCandidate2 == null || pendingSubmissionCandidate2 == pendingSubmissionCandidate) {
                JSONObject parseJsObject = parseJsObject(str2);
                if (pendingSubmissionCandidate2 == pendingSubmissionCandidate && pendingSubmissionCandidate.isFresh() && parseJsObject != null && pendingSubmissionCandidate.matchesNavigationConfirmation(parseJsObject, pendingSubmissionCandidate.sourceUrl)) {
                    pendingSubmissionCandidate.navigationConfirmed = true;
                } else {
                    clearPendingSubmissionCandidate(pendingSubmissionCandidate);
                }
                handleRouteChanged(str);
            }
        }
    }

    private static DetectedForm firstPromptableForm(List<DetectedForm> list, String str, List<PasswordEntry> list2, List<PasswordEntry> list3, boolean z) {
        if (z) {
            for (DetectedForm detectedForm : list) {
                if (detectedForm.hasVisibleCredentialField && detectedForm.supportsStrongPassword()) {
                    return detectedForm;
                }
            }
        }
        for (DetectedForm detectedForm2 : list) {
            if (detectedForm2.hasVisibleCredentialField && detectedForm2.supportsCredentialFill() && !credentialsAllowedForForm(list2, list3, str, detectedForm2).isEmpty()) {
                return detectedForm2;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (acr.browser.lightning.database.passwords.PasswordCredentialTarget.isCredentialTransportAllowed(true, r0, r16.action) == false) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void generateAndFill(final Activity activity, final LightningView lightningView, final DetectedForm detectedForm, final String str, final int i2) {
        if (detectedForm.supportsStrongPassword()) {
            try {
                final String generate = PasswordGenerator.generate(detectedForm.passwordMinLength, detectedForm.passwordMaxLength);
                final EWebView webView = lightningView.getWebView();
                String url = webView == null ? null : webView.getUrl();
                if (webView == null || this.mGeneration.get() != i2 || !detectedForm.topOrigin.equals(getOrigin(url))) {
                    showFillFailureAndRescan(activity);
                    return;
                }
                boolean z = detectedForm.httpsOnlyEligible;
                final boolean z2 = z;
                final Context applicationContext = activity.getApplicationContext();
                final int id = lightningView.getId();
                p7.m8078().m8122(new Runnable() { // from class: acr.browser.lightning.database.passwords.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        PasswordAutofillManager.this.lambda$generateAndFill$13(applicationContext, str, generate, z2, activity, webView, id, i2, lightningView, detectedForm);
                    }
                });
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    public static String getOrigin(String str) {
        return PasswordCredentialTarget.normalizeBrowserOrigin(str);
    }

    private void handleBridgeReady(JSONObject jSONObject, String str, WebView webView, r41 r41Var) {
        String optString = jSONObject.optString("documentToken");
        String optString2 = jSONObject.optString("href");
        String url = webView.getUrl();
        String str2 = this.mExpectedBridgeDocumentUrl;
        boolean z = false;
        boolean z2 = TextUtils.equals(optString2, url) && str.equals(getOrigin(url));
        boolean z3 = TextUtils.equals(optString2, str2) && str.equals(getOrigin(str2));
        int i2 = this.mGeneration.get();
        if (i2 == 0 && TextUtils.isEmpty(str2) && z2) {
            z = true;
        }
        if (isInvalidNonce(optString) || !isWithinLength(optString2, 8192) || shouldSkipUrl(optString2) || !str.equals(getOrigin(optString2))) {
            return;
        }
        if ((z3 || z) && this.mCurrentBridgeDocument == null) {
            DepartingSubmissionCandidate departingSubmissionCandidate = this.mDepartingSubmissionCandidate;
            if (departingSubmissionCandidate == null || !departingSubmissionCandidate.hasPendingAcceptedNavigationProof()) {
                discardDepartingSubmissionCandidate();
            }
            this.mCurrentBridgeDocument = new BridgeDocumentContext(optString, str, r41Var, i2, 0);
            if (this.mFinishedBridgeReadyGeneration == i2) {
                collectDetectedFormsFromTopDocument();
                schedulePendingOutcomeEvaluation(1200L);
            }
        }
    }

    private void handleCollectedIdentifierInDocument(JSONObject jSONObject, String str, String str2, BridgeDocumentContext bridgeDocumentContext) {
        if (!isCredentialSavingAllowed()) {
            clearResolvedPendingCredentialState();
            return;
        }
        LightningView lightningView = this.mLightningViewRef.get();
        if (lightningView == null || lightningView.getWebView() == null) {
            return;
        }
        Context applicationContext = lightningView.getWebView().getContext().getApplicationContext();
        if (shouldSkipUrl(str) || !isPasswordManagerEnabled(applicationContext, str)) {
            return;
        }
        String credentialHostFromUrl = credentialHostFromUrl(str);
        String optString = jSONObject.optString("topOrigin");
        String sanitize = sanitize(jSONObject.optString("username"));
        if (TextUtils.isEmpty(optString) || optString.length() > 512 || TextUtils.isEmpty(sanitize) || sanitize.length() > 500 || !PasswordCredentialLimits.isWellFormedUtf16(sanitize) || !optString.equals(str2) || TextUtils.isEmpty(credentialHostFromUrl) || !PasswordDatabase.isValidCredentialDomain(credentialHostFromUrl)) {
            return;
        }
        storePendingIdentifier(optString, credentialHostFromUrl, sanitize, bridgeDocumentContext == null ? null : bridgeDocumentContext.documentToken, this.mGeneration.get(), str);
        this.mCurrentCredentialHost = credentialHostFromUrl;
    }

    private void handleCollectedSubmissionInDocument(JSONObject jSONObject, String str, String str2, BridgeDocumentContext bridgeDocumentContext) {
        handleCollectedSubmissionInDocument(jSONObject, str, str2, bridgeDocumentContext, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void handleCollectedSubmissionInDocument(JSONObject jSONObject, String str, String str2, BridgeDocumentContext bridgeDocumentContext, boolean z) {
        String str3;
        String str4;
        int i2;
        int i3;
        String str5;
        int i4;
        if (this.mDestroyed.get()) {
            return;
        }
        if (!isCredentialSavingAllowed()) {
            clearResolvedPendingCredentialState();
            return;
        }
        LightningView lightningView = this.mLightningViewRef.get();
        if (lightningView == null || lightningView.getWebView() == null) {
            return;
        }
        Context applicationContext = lightningView.getWebView().getContext().getApplicationContext();
        if (shouldSkipUrl(str) || !isPasswordManagerEnabled(applicationContext, str)) {
            return;
        }
        String credentialHostFromUrl = credentialHostFromUrl(str);
        String optString = jSONObject.optString("topOrigin");
        String optString2 = jSONObject.optString("formId");
        String optString3 = jSONObject.optString("action");
        String optString4 = jSONObject.optString("submissionAction");
        String optString5 = jSONObject.optString("submissionTarget", "");
        String normalizeSubmissionMethod = normalizeSubmissionMethod(jSONObject.optString("submissionMethod", "get"));
        String optString6 = jSONObject.optString("sourceFormSignature");
        String optString7 = jSONObject.optString("kind");
        if (TextUtils.isEmpty(credentialHostFromUrl) || TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2) || TextUtils.isEmpty(optString3) || optString.length() > 512 || !isWithinLength(optString2, 512) || !isWithinLength(optString3, 8192) || !isWithinLength(optString4, 8192) || !isWithinLength(optString5, 512) || !isSameContextSubmissionTarget(optString5) || normalizeSubmissionMethod == null || !isWithinLength(optString6, 4096) || PasswordCredentialTarget.normalizeBrowserOrigin(optString3) == null || !DetectedForm.isAllowedFormKind(optString7) || !optString.equals(str2) || !PasswordDatabase.isValidCredentialDomain(credentialHostFromUrl)) {
            return;
        }
        DetectedForm detectedForm = this.mForms.get(optString2);
        if (detectedForm != null && (!detectedForm.action.equals(optString3) || !detectedForm.kind.equals(optString7))) {
            return;
        }
        String sanitize = sanitize(jSONObject.optString("username"));
        String sanitize2 = (!TextUtils.isEmpty(sanitize) || (detectedForm != null && detectedForm.hasUsername())) ? "" : sanitize(jSONObject.optString("readonlyUsernameHint"));
        String selectPasswordToStore = selectPasswordToStore(jSONObject, optString7);
        if (TextUtils.isEmpty(selectPasswordToStore) || sanitize.length() > 500 || sanitize2.length() > 500 || selectPasswordToStore.length() > 500 || !PasswordCredentialLimits.isWellFormedUtf16(sanitize) || !PasswordCredentialLimits.isWellFormedUtf16(sanitize2) || !PasswordCredentialLimits.isWellFormedUtf16(selectPasswordToStore)) {
            return;
        }
        String optString8 = jSONObject.optString("confirmPassword");
        String optString9 = jSONObject.optString("newPassword");
        if (!TextUtils.isEmpty(optString8) && !TextUtils.isEmpty(optString9) && !optString8.equals(optString9)) {
            return;
        }
        if (hasConflictingConfirmedSubmission(lightningView.getId(), optString2, optString6, bridgeDocumentContext)) {
            blockCurrentDocumentCredentialCapture(false);
            return;
        }
        if (TextUtils.isEmpty(sanitize2) && TextUtils.isEmpty(sanitize)) {
            str3 = sanitize(takePendingIdentifier(credentialHostFromUrl, optString));
        } else {
            clearPendingIdentifier();
            str3 = sanitize;
        }
        if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(sanitize2)) {
            FilledCredential filledCredential = this.mLastFilledCredential;
            if (filledCredential != null) {
                i2 = 8192;
                boolean matches = filledCredential.matches(credentialHostFromUrl, optString, optString2, optString3, optString7);
                optString = optString;
                str4 = optString3;
                if (matches) {
                    str3 = filledCredential.username;
                }
                if (isWithinLength(str, i2)) {
                    return;
                }
                boolean isCredentialTransportAllowed = PasswordCredentialTarget.isCredentialTransportAllowed(true, str, optString4);
                long parseSubmissionSequence = parseSubmissionSequence(jSONObject.optString("candidateId"));
                String str6 = str3;
                String str7 = sanitize2;
                if (shouldKeepExistingPendingSubmission(credentialHostFromUrl, optString, optString2, str4, optString4, optString5, normalizeSubmissionMethod, optString6, str, optString7, str6, str7, selectPasswordToStore, isCredentialTransportAllowed, z, parseSubmissionSequence)) {
                    return;
                }
                clearPendingSubmission(null);
                int id = lightningView.getId();
                if (bridgeDocumentContext == null) {
                    i3 = -1;
                    i4 = id;
                    str5 = "";
                } else {
                    String str8 = bridgeDocumentContext.documentToken;
                    i3 = bridgeDocumentContext.navigationGeneration;
                    str5 = str8;
                    i4 = id;
                }
                this.mPendingSubmission = new PendingSubmission(i4, credentialHostFromUrl, optString, optString2, str4, optString4, optString5, normalizeSubmissionMethod, optString6, str, optString7, str6, str7, selectPasswordToStore, isCredentialTransportAllowed, str5, i3, z, 0);
                this.mPendingSubmission.submissionSequence = parseSubmissionSequence;
                schedulePendingSubmissionExpiry(this.mPendingSubmission);
                schedulePendingOutcomeEvaluation(1800L);
                return;
            }
            optString = optString;
        }
        str4 = optString3;
        i2 = 8192;
        if (isWithinLength(str, i2)) {
        }
    }

    private void handleCredentialChanged(Activity activity, Context context, WebView webView, int i2, int i3) {
        try {
            rz0.m9041(context, true);
            sMainHandler.post(new hu1(this, activity, webView, i2, i3, 2));
        } catch (PasswordManagerStorageException e) {
            handleCredentialStorageFailure(activity, e);
        }
    }

    private void handleCredentialStorageFailure(PasswordManagerStorageException passwordManagerStorageException) {
        handleCredentialStorageFailure(null, passwordManagerStorageException);
    }

    private void handleCredentialStorageFailure(Activity activity, PasswordManagerStorageException passwordManagerStorageException) {
        rz0.m9033(passwordManagerStorageException);
        sMainHandler.post(new bt1(1, this, activity));
    }

    private boolean handleDepartingSubmissionCandidateMessage(String str, JSONObject jSONObject, String str2, String str3, WebView webView, r41 r41Var) {
        DepartingSubmissionCandidate departingSubmissionCandidate = this.mDepartingSubmissionCandidate;
        if (departingSubmissionCandidate == null || !departingSubmissionCandidate.matchesChannel(str2, str3, webView, r41Var)) {
            return false;
        }
        if (!"submissionCandidateConfirm".equals(str) && !"submissionCandidateCancel".equals(str)) {
            return true;
        }
        PendingSubmissionCandidate pendingSubmissionCandidate = departingSubmissionCandidate.candidate;
        if (!pendingSubmissionCandidate.candidateId.equals(jSONObject.optString("candidateId"))) {
            return true;
        }
        if ((departingSubmissionCandidate.matchesCurrentOwner(this, webView) || (departingSubmissionCandidate.hasPendingAcceptedNavigationProof() && departingSubmissionCandidate.matchesAcceptedProofOwner(this, webView))) && this.mPendingSubmissionCandidate == pendingSubmissionCandidate && this.mPendingSubmission == departingSubmissionCandidate.pendingSubmission && pendingSubmissionCandidate.isFresh()) {
            if ("submissionCandidateCancel".equals(str)) {
                if (!isSameContextSubmissionTarget(jSONObject.optString("submissionTarget", ""))) {
                    return true;
                }
            } else if (pendingSubmissionCandidate.matchesNavigationConfirmation(jSONObject, pendingSubmissionCandidate.sourceUrl)) {
                departingSubmissionCandidate.resolveAcceptedNavigationProof();
                pendingSubmissionCandidate.navigationConfirmed = true;
                if (pendingSubmissionCandidate.canPromoteForNavigation(departingSubmissionCandidate.destinationUrl, departingSubmissionCandidate.acceptedRedirect)) {
                    this.mDepartingSubmissionCandidate = null;
                    promoteMatchingSubmissionCandidate(pendingSubmissionCandidate.candidateId, departingSubmissionCandidate.document);
                    return true;
                }
            }
        }
        clearPendingSubmissionCandidate(pendingSubmissionCandidate);
        return true;
    }

    private void handleDirectBridgeMessage(JSONObject jSONObject, String str, String str2, WebView webView, r41 r41Var) {
        JSONObject parseJsObject;
        BridgeDocumentContext findBridgeDocumentContext;
        String resolveDirectMessageSourceUrl;
        Object opt = jSONObject.opt("payload");
        if (opt instanceof String) {
            String str3 = (String) opt;
            String optString = jSONObject.optString("documentToken");
            if (TextUtils.isEmpty(str3) || str3.length() > MAX_BRIDGE_PAYLOAD_CHARACTERS || isInvalidNonce(optString) || (parseJsObject = parseJsObject(str3)) == null || handleDepartingSubmissionCandidateMessage(str, parseJsObject, optString, str2, webView, r41Var) || (findBridgeDocumentContext = findBridgeDocumentContext(optString, str2)) == null || findBridgeDocumentContext != this.mCurrentBridgeDocument || findBridgeDocumentContext.replyProxy != r41Var || (resolveDirectMessageSourceUrl = resolveDirectMessageSourceUrl(parseJsObject, findBridgeDocumentContext, webView)) == null) {
                return;
            }
            DocumentCredentialCaptureBlock documentCredentialCaptureBlock = this.mDocumentCaptureBlock;
            if (documentCredentialCaptureBlock == null || documentCredentialCaptureBlock.navigationGeneration != findBridgeDocumentContext.navigationGeneration) {
                if ("submission".equals(str)) {
                    if (isSameContextSubmissionTarget(parseJsObject.optString("submissionTarget", ""))) {
                        clearSubmissionCandidateForConfirmedMessage(findBridgeDocumentContext);
                        handleCollectedSubmissionInDocument(parseJsObject, resolveDirectMessageSourceUrl, findBridgeDocumentContext.sourceOrigin, findBridgeDocumentContext);
                        return;
                    }
                    return;
                }
                if ("identifier".equals(str)) {
                    if (isSameContextSubmissionTarget(parseJsObject.optString("submissionTarget", ""))) {
                        clearSubmissionCandidateForConfirmedMessage(findBridgeDocumentContext);
                        handleCollectedIdentifierInDocument(parseJsObject, resolveDirectMessageSourceUrl, findBridgeDocumentContext.sourceOrigin, findBridgeDocumentContext);
                        return;
                    }
                    return;
                }
                if ("submissionCandidate".equals(str)) {
                    if (isSameContextSubmissionTarget(parseJsObject.optString("submissionTarget", ""))) {
                        handleSubmissionCandidate(parseJsObject, resolveDirectMessageSourceUrl, findBridgeDocumentContext);
                    }
                } else if ("submissionCandidateCancel".equals(str)) {
                    if (isSameContextSubmissionTarget(parseJsObject.optString("submissionTarget", ""))) {
                        cancelMatchingSubmissionCandidate(parseJsObject, findBridgeDocumentContext);
                    }
                } else if ("submissionCandidateSuccess".equals(str)) {
                    verifyScriptedSubmissionCandidate(parseJsObject, resolveDirectMessageSourceUrl, findBridgeDocumentContext);
                } else {
                    observeSubmissionCandidateConfirmation(parseJsObject, resolveDirectMessageSourceUrl, findBridgeDocumentContext);
                }
            }
        }
    }

    private void handleDuplicateCredential(Activity activity, Context context, WebView webView, int i2, int i3) {
        try {
            rz0.m9041(context, true);
            sMainHandler.post(new hu1(this, activity, webView, i2, i3, 3));
        } catch (PasswordManagerStorageException e) {
            handleCredentialStorageFailure(activity, e);
        }
    }

    private void handleFormsDetected(JSONObject jSONObject) {
        LightningView lightningView;
        DetectedForm detectedForm;
        boolean z;
        List<PasswordEntry> list;
        PasswordAutofillManager passwordAutofillManager;
        if (this.mDestroyed.get() || (lightningView = this.mLightningViewRef.get()) == null) {
            return;
        }
        EWebView webView = lightningView.getWebView();
        Activity appActivity = lightningView.getAppActivity();
        if (webView == null || appActivity == null || appActivity.isFinishing()) {
            return;
        }
        String url = webView.getUrl();
        if (shouldSkipUrl(url)) {
            return;
        }
        if (!isPasswordManagerEnabledForCurrentPage()) {
            clearPageState(true);
            return;
        }
        String origin = getOrigin(url);
        String credentialHostFromUrl = credentialHostFromUrl(url);
        if (TextUtils.isEmpty(origin) || TextUtils.isEmpty(credentialHostFromUrl)) {
            return;
        }
        int i2 = this.mGeneration.get();
        if (TextUtils.equals(url, jSONObject.optString("href")) && origin.equals(jSONObject.optString("topOrigin"))) {
            List<DetectedForm> parseDetectedForms = parseDetectedForms(jSONObject, origin);
            this.mForms.clear();
            for (DetectedForm detectedForm2 : parseDetectedForms) {
                this.mForms.put(detectedForm2.formId, detectedForm2);
            }
            observeLandingDocumentForms(parseDetectedForms, i2);
            if (!parseDetectedForms.isEmpty()) {
                String optString = jSONObject.optString("focusedFormId");
                Iterator<DetectedForm> it = parseDetectedForms.iterator();
                while (true) {
                    if (it.hasNext()) {
                        detectedForm = it.next();
                        if (detectedForm.formId.equals(optString)) {
                            break;
                        }
                    } else {
                        detectedForm = null;
                        break;
                    }
                }
                DetectedForm reconcileActiveSuggestionForm = reconcileActiveSuggestionForm(parseDetectedForms, url, detectedForm);
                if (!rz0.f13245.f11414) {
                    boolean isCredentialSavingAllowed = isCredentialSavingAllowed();
                    if (!rz0.f13245.f11417) {
                        List list2 = Collections.EMPTY_LIST;
                        if (firstPromptableForm(parseDetectedForms, url, list2, list2, isCredentialSavingAllowed) == null) {
                            clearDetectedForms(true);
                        }
                        scheduleCredentialCacheLoad(appActivity.getApplicationContext(), url, i2);
                        return;
                    }
                    List m8963 = rz0.m8963(credentialHostFromUrl);
                    if (m8963 == null) {
                        m8963 = Collections.EMPTY_LIST;
                    }
                    List<PasswordEntry> httpCompatibleCredentials = httpCompatibleCredentials(m8963);
                    if (reconcileActiveSuggestionForm != null && refreshRetainedSuggestionStrip(reconcileActiveSuggestionForm, credentialsAllowedForForm(m8963, httpCompatibleCredentials, url, reconcileActiveSuggestionForm))) {
                        return;
                    }
                    if (detectedForm == null) {
                        detectedForm = firstPromptableForm(parseDetectedForms, url, m8963, httpCompatibleCredentials, isCredentialSavingAllowed);
                    }
                    if (detectedForm != null) {
                        List<PasswordEntry> credentialsAllowedForForm = credentialsAllowedForForm(m8963, httpCompatibleCredentials, url, detectedForm);
                        if (!isPromptableForm(detectedForm, !credentialsAllowedForForm.isEmpty(), isCredentialSavingAllowed)) {
                            detectedForm = firstPromptableForm(parseDetectedForms, url, m8963, httpCompatibleCredentials, isCredentialSavingAllowed);
                            if (detectedForm != null) {
                                credentialsAllowedForForm = credentialsAllowedForForm(m8963, httpCompatibleCredentials, url, detectedForm);
                            }
                        }
                        DetectedForm detectedForm3 = detectedForm;
                        boolean z2 = isCredentialSavingAllowed && detectedForm3.supportsStrongPassword();
                        boolean z3 = detectedForm3.supportsCredentialFill() && !credentialsAllowedForForm.isEmpty();
                        if (z2) {
                            if (!detectedForm3.supportsCredentialFill()) {
                                credentialsAllowedForForm = Collections.EMPTY_LIST;
                            }
                            z = true;
                            passwordAutofillManager = this;
                            list = credentialsAllowedForForm;
                        } else {
                            if (!z3) {
                                return;
                            }
                            z = false;
                            list = credentialsAllowedForForm;
                            passwordAutofillManager = this;
                        }
                        passwordAutofillManager.offerSuggestionStrip(lightningView, detectedForm3, credentialHostFromUrl, list, z, i2);
                        return;
                    }
                }
            }
            clearDetectedForms(true);
        }
    }

    private void handleRouteChanged(String str) {
        if (this.mDestroyed.get() || !isWithinLength(str, 8192)) {
            return;
        }
        promoteOrClearSubmissionCandidateForNavigation(str);
        advanceOrClearPendingIdentifierForRoute(str);
        this.mLastFilledCredential = null;
        clearDetectedForms();
        if (isPasswordManagerEnabledForCurrentPage()) {
            schedulePendingOutcomeEvaluation(800L);
        } else {
            clearPageState(true);
        }
    }

    private void handleSubmissionCandidate(JSONObject jSONObject, String str, BridgeDocumentContext bridgeDocumentContext) {
        if (!isCredentialSavingAllowed() || !isPasswordManagerEnabledForUrl(str)) {
            clearPendingSubmissionCandidate();
            return;
        }
        String optString = jSONObject.optString("candidateId");
        String optString2 = jSONObject.optString("topOrigin");
        String optString3 = jSONObject.optString("formId");
        String optString4 = jSONObject.optString("action");
        String optString5 = jSONObject.optString("submissionAction");
        String optString6 = jSONObject.optString("submissionTarget", "");
        String normalizeSubmissionMethod = normalizeSubmissionMethod(jSONObject.optString("submissionMethod", "get"));
        String optString7 = jSONObject.optString("sourceFormSignature");
        String optString8 = jSONObject.optString("kind");
        String optString9 = jSONObject.has("trigger") ? jSONObject.optString("trigger") : "form";
        boolean equals = "script-auth".equals(optString9);
        boolean equals2 = Boolean.TRUE.equals(jSONObject.opt("submitControl"));
        String sanitize = sanitize(jSONObject.optString("username"));
        String sanitize2 = sanitize(jSONObject.optString("readonlyUsernameHint"));
        String selectPasswordToStore = selectPasswordToStore(jSONObject, optString8);
        boolean z = "identifier".equals(optString8) && TextUtils.isEmpty(selectPasswordToStore) && !TextUtils.isEmpty(sanitize);
        if (isInvalidNonce(optString) || TextUtils.isEmpty(optString2) || TextUtils.isEmpty(optString3) || TextUtils.isEmpty(optString4)) {
            return;
        }
        boolean z2 = z;
        if (bridgeDocumentContext.sourceOrigin.equals(optString2) && DetectedForm.isAllowedFormKind(optString8) && isWithinLength(optString3, 512) && isWithinLength(optString4, 8192) && isWithinLength(optString5, 8192) && isWithinLength(optString6, 512) && normalizeSubmissionMethod != null && isWithinLength(optString7, 4096) && isWithinLength(str, 8192)) {
            if ((z2 || !TextUtils.isEmpty(selectPasswordToStore)) && sanitize.length() <= 500 && sanitize2.length() <= 500 && selectPasswordToStore.length() <= 500 && PasswordCredentialLimits.isWellFormedUtf16(sanitize) && PasswordCredentialLimits.isWellFormedUtf16(sanitize2) && PasswordCredentialLimits.isWellFormedUtf16(selectPasswordToStore)) {
                if (("form".equals(optString9) || equals) && isSameContextSubmissionTarget(optString6)) {
                    if (equals && TextUtils.isEmpty(optString7)) {
                        return;
                    }
                    DetectedForm detectedForm = this.mForms.get(optString3);
                    if (detectedForm == null || (detectedForm.action.equals(optString4) && detectedForm.kind.equals(optString8))) {
                        PendingSubmissionCandidate pendingSubmissionCandidate = this.mPendingSubmissionCandidate;
                        if (pendingSubmissionCandidate != null) {
                            if (pendingSubmissionCandidate.matches(optString, bridgeDocumentContext)) {
                                if (pendingSubmissionCandidate.isFresh()) {
                                    return;
                                }
                                clearPendingSubmissionCandidate(pendingSubmissionCandidate);
                                return;
                            }
                            clearPendingSubmissionCandidate(pendingSubmissionCandidate);
                        }
                        this.mPendingSubmissionCandidate = new PendingSubmissionCandidate(optString, jSONObject.toString(), str, bridgeDocumentContext.sourceOrigin, bridgeDocumentContext.documentToken, bridgeDocumentContext.navigationGeneration, optString5, optString6, normalizeSubmissionMethod, optString9, equals2, optString2, optString3, optString4, optString8, optString7, 0);
                        schedulePendingSubmissionCandidateExpiry();
                    }
                }
            }
        }
    }

    private void handleSubmissionOutcome(PendingSubmission pendingSubmission, String str, String str2) {
        JSONObject parseJsObject;
        if (pendingSubmission == this.mPendingSubmission) {
            LightningView lightningView = this.mLightningViewRef.get();
            EWebView webView = lightningView != null ? lightningView.getWebView() : null;
            String url = webView != null ? webView.getUrl() : null;
            if (TextUtils.equals(str, url) && (parseJsObject = parseJsObject(str2)) != null) {
                String origin = getOrigin(url);
                String optString = parseJsObject.optString("topOrigin");
                String origin2 = getOrigin(parseJsObject.optString("href"));
                if (!TextUtils.isEmpty(origin) && origin.equals(optString) && origin.equals(origin2)) {
                    boolean optBoolean = parseJsObject.optBoolean("successVisible");
                    if ((pendingSubmission.requiresScriptedSuccessProof && !optBoolean) || parseJsObject.optBoolean("errorVisible") || parseJsObject.optBoolean("sourceFormEmptyPassword")) {
                        clearPendingSubmission(pendingSubmission);
                        return;
                    } else if (hasBlockingCredentialSurface(pendingSubmission, parseJsObject)) {
                        markUnsettledLoginSurface(pendingSubmission);
                    } else if (optBoolean || isSubmissionDestinationReady(pendingSubmission, url, SystemClock.elapsedRealtime())) {
                        prepareSaveOrUpdatePrompt(pendingSubmission);
                        return;
                    }
                }
            }
            schedulePendingOutcomeRetry(pendingSubmission);
        }
    }

    private void handleUnshownSaveUpdatePrompt(PendingSubmission pendingSubmission, long j) {
        if (pendingSubmission != this.mPendingSubmission || deferSaveUpdatePromptUntilHostResumed(pendingSubmission)) {
            return;
        }
        if (rz0.f13245.f11413 == j || !isSameCurrentTab(pendingSubmission) || !isPasswordManagerEnabledForUrl(pendingSubmission.sourceUrl) || !isPasswordSaveUpdatePromptEnabledForUrl(pendingSubmission.sourceUrl)) {
            clearResolvedPendingCredentialState();
        } else {
            pendingSubmission.promptPrepared = false;
            prepareSaveOrUpdatePrompt(pendingSubmission);
        }
    }

    private static boolean hasBlockingCredentialSurface(PendingSubmission pendingSubmission, JSONObject jSONObject) {
        boolean optBoolean = jSONObject.optBoolean("sourceFormPresent");
        boolean optBoolean2 = jSONObject.optBoolean("loginSurfacePresent");
        boolean optBoolean3 = jSONObject.optBoolean("newPasswordSurfacePresent");
        if (optBoolean || optBoolean2) {
            return true;
        }
        if (isGeneratedOrUpdateKind(pendingSubmission.kind) && optBoolean3) {
            return true;
        }
        return jSONObject.optBoolean("credentialSurfacePresent") && !optBoolean3;
    }

    private boolean hasConflictingConfirmedSubmission(int i2, String str, String str2, BridgeDocumentContext bridgeDocumentContext) {
        PendingSubmission pendingSubmission = this.mPendingSubmission;
        if (pendingSubmission != null && bridgeDocumentContext != null && bridgeDocumentContext.navigationGeneration == this.mGeneration.get() && !TextUtils.isEmpty(bridgeDocumentContext.documentToken) && !TextUtils.isEmpty(pendingSubmission.sourceDocumentToken) && pendingSubmission.tabId == i2 && pendingSubmission.sourceDocumentGeneration == bridgeDocumentContext.navigationGeneration && pendingSubmission.sourceDocumentToken.equals(bridgeDocumentContext.documentToken) && pendingSubmission.topOrigin.equals(bridgeDocumentContext.sourceOrigin)) {
            return (pendingSubmission.formId.equals(str) && (TextUtils.isEmpty(pendingSubmission.sourceFormSignature) || TextUtils.isEmpty(str2) || pendingSubmission.sourceFormSignature.equals(str2))) ? false : true;
        }
        return false;
    }

    private boolean hasCurrentSubmissionOutcomeCollector(String str) {
        String origin = getOrigin(str);
        BridgeDocumentContext bridgeDocumentContext = this.mCurrentBridgeDocument;
        return (TextUtils.isEmpty(origin) || bridgeDocumentContext == null || !bridgeDocumentContext.sourceOrigin.equals(origin)) ? false : true;
    }

    private static boolean hasProtectedCredentialIdentity(List<PasswordEntry> list, String str, String str2) {
        for (PasswordEntry passwordEntry : list) {
            if (passwordEntry.isHttpsOnly() && str2.equals(passwordEntry.getUsername()) && credentialHostMatches(str, passwordEntry.getDomain())) {
                return true;
            }
        }
        return false;
    }

    public static List<PasswordEntry> httpCompatibleCredentials(List<PasswordEntry> list) {
        int i2 = 0;
        while (true) {
            if (i2 >= list.size()) {
                i2 = -1;
                break;
            }
            if (list.get(i2).isHttpsOnly()) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size() - 1);
        arrayList.addAll(list.subList(0, i2));
        while (true) {
            i2++;
            if (i2 >= list.size()) {
                break;
            }
            PasswordEntry passwordEntry = list.get(i2);
            if (!passwordEntry.isHttpsOnly()) {
                arrayList.add(passwordEntry);
            }
        }
        return arrayList.isEmpty() ? Collections.EMPTY_LIST : arrayList;
    }

    public static boolean isCredentialAllowedForTransport(PasswordEntry passwordEntry, String str, String str2, boolean z) {
        return PasswordCredentialTarget.isCredentialTransportAllowed(passwordEntry.isHttpsOnly(), str, str2) && (!passwordEntry.isHttpsOnly() || z);
    }

    public boolean isCredentialSavingAllowed() {
        LightningView lightningView = this.mLightningViewRef.get();
        return (lightningView == null || lightningView.isIncognito()) ? false : true;
    }

    public static boolean isCredentialTransportDowngrade(String str, String str2, boolean z, String str3, boolean z2) {
        return (z && PasswordCredentialTarget.isCredentialTransportAllowed(true, str, str2)) && !(z2 && PasswordCredentialTarget.isCredentialTransportAllowed(true, str, str3));
    }

    private static boolean isDirectBridgeMessageType(String str) {
        return "submission".equals(str) || "identifier".equals(str) || "submissionCandidate".equals(str) || "submissionCandidateCancel".equals(str) || "submissionCandidateConfirm".equals(str) || "submissionCandidateSuccess".equals(str);
    }

    public static boolean isGeneratedOrUpdateKind(String str) {
        return "signup".equals(str) || "change".equals(str) || "reset".equals(str);
    }

    private static boolean isInvalidNonce(String str) {
        if (TextUtils.isEmpty(str) || str.length() > 96) {
            return true;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt != '_' && charAt != '-' && ((charAt < '0' || charAt > '9') && ((charAt < 'A' || charAt > 'Z') && (charAt < 'a' || charAt > 'z')))) {
                return true;
            }
        }
        return false;
    }

    private static boolean isLoginSurfaceForm(DetectedForm detectedForm) {
        return "login".equals(detectedForm.kind) || "identifier".equals(detectedForm.kind);
    }

    private static boolean isNewAccountPromptKey(String str) {
        return str != null && str.startsWith("save-new|");
    }

    private boolean isNewAccountPromptOwnerCurrent(Activity activity, WebView webView, PendingSubmission pendingSubmission) {
        LightningView lightningView = this.mLightningViewRef.get();
        return !this.mDestroyed.get() && this.mHostResumed && !activity.isFinishing() && !activity.isDestroyed() && pendingSubmission == this.mPendingSubmission && pendingSubmission.isFresh() && lightningView != null && lightningView.isCurrentTab() && lightningView.getId() == pendingSubmission.tabId && lightningView.getWebView() == webView && lightningView.getAppActivity() == activity && isCredentialSavingAllowed() && isPasswordManagerEnabledForUrl(pendingSubmission.sourceUrl) && isPasswordSaveUpdatePromptEnabledForUrl(pendingSubmission.sourceUrl);
    }

    private boolean isPasswordManagerEnabled(Context context, String str) {
        if (context == null || shouldSkipUrl(str)) {
            return false;
        }
        ox0 m4567 = d43.m4567(context);
        m4567.getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        if (m4679 != null) {
            int passwordManagerEnabled = m4679.getPasswordManagerEnabled();
            if (passwordManagerEnabled == 1) {
                return true;
            }
            if (passwordManagerEnabled == 0) {
                return false;
            }
        }
        return m4567.f11206;
    }

    public boolean isPasswordManagerEnabledForCurrentPage() {
        LightningView lightningView = this.mLightningViewRef.get();
        EWebView webView = lightningView == null ? null : lightningView.getWebView();
        return webView != null && isPasswordManagerEnabledForUrl(webView.getUrl());
    }

    private boolean isPasswordManagerEnabledForUrl(String str) {
        LightningView lightningView = this.mLightningViewRef.get();
        EWebView webView = lightningView == null ? null : lightningView.getWebView();
        Context context = webView != null ? webView.getContext() : null;
        return context != null && isPasswordManagerEnabled(context.getApplicationContext(), str);
    }

    private boolean isPasswordSaveUpdatePromptEnabled(Context context, String str) {
        if (context == null || shouldSkipUrl(str)) {
            return false;
        }
        d43.m4567(context).getClass();
        WebsiteSettingsInfo m4679 = d43.m4679(str, true);
        return m4679 == null || m4679.getPasswordSaveUpdatePromptEnabled() != 0;
    }

    private boolean isPasswordSaveUpdatePromptEnabledForUrl(String str) {
        LightningView lightningView;
        EWebView webView;
        Context context;
        if (!isCredentialSavingAllowed() || (lightningView = this.mLightningViewRef.get()) == null || (webView = lightningView.getWebView()) == null || (context = webView.getContext()) == null) {
            return false;
        }
        return isPasswordSaveUpdatePromptEnabled(context.getApplicationContext(), str);
    }

    public boolean isPendingPromptContextCurrent(PendingSubmission pendingSubmission, int i2, long j) {
        if (pendingSubmission != this.mPendingSubmission || this.mGeneration.get() != i2 || !isSameCurrentTab(pendingSubmission)) {
            return false;
        }
        if (rz0.f13245.f11413 == j) {
            return true;
        }
        dismissAutofillSheetPreservingPendingState();
        pendingSubmission.promptPrepared = false;
        prepareSaveOrUpdatePrompt(pendingSubmission);
        return false;
    }

    private static boolean isPromptableForm(DetectedForm detectedForm, boolean z, boolean z2) {
        return detectedForm.hasVisibleCredentialField && ((z2 && detectedForm.supportsStrongPassword()) || (z && detectedForm.supportsCredentialFill()));
    }

    public static boolean isSameContextSubmissionTarget(String str) {
        if (str == null) {
            str = "";
        }
        return equalsAsciiIgnoreCase(str, "_self") || equalsAsciiIgnoreCase(str, "_top") || equalsAsciiIgnoreCase(str, "_parent");
    }

    private boolean isSameCurrentTab(PendingSubmission pendingSubmission) {
        LightningView lightningView = this.mLightningViewRef.get();
        return lightningView != null && lightningView.getId() == pendingSubmission.tabId && lightningView.isCurrentTab();
    }

    public static boolean isSameOriginNonFragmentNavigation(String str, String str2) {
        String origin = getOrigin(str);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(origin) && TextUtils.equals(origin, getOrigin(str2))) {
            try {
                return !Uri.parse(str).buildUpon().fragment(null).build().equals(Uri.parse(str2).buildUpon().fragment(null).build());
            } catch (RuntimeException unused) {
            }
        }
        return false;
    }

    private static boolean isSaveUpdatePromptKey(String str) {
        return !TextUtils.isEmpty(str) && (str.startsWith("save|") || str.startsWith("update|") || isNewAccountPromptKey(str));
    }

    public static boolean isSelectableUpdateCredential(PasswordEntry passwordEntry, PendingSubmission pendingSubmission) {
        return passwordEntry != null && credentialHostMatches(pendingSubmission.domain, passwordEntry.getDomain()) && isCredentialAllowedForTransport(passwordEntry, pendingSubmission.sourceUrl, pendingSubmission.submissionAction, pendingSubmission.httpsOnlyDefault);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0025. Please report as an issue. */
    public static boolean isStrictJsonWithinBridgeDepth(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                jsonReader.setLenient(false);
                boolean z = false;
                int i2 = 0;
                do {
                    switch (AnonymousClass3.$SwitchMap$android$util$JsonToken[jsonReader.peek().ordinal()]) {
                        case 1:
                            jsonReader.beginObject();
                            i2++;
                            if (i2 > 16) {
                                jsonReader.close();
                                return false;
                            }
                            z = true;
                            break;
                        case 2:
                            jsonReader.endObject();
                            i2--;
                            break;
                        case 3:
                            jsonReader.beginArray();
                            i2++;
                            if (i2 > 16) {
                                jsonReader.close();
                                return false;
                            }
                            z = true;
                            break;
                        case 4:
                            jsonReader.endArray();
                            i2--;
                            break;
                        case 5:
                            jsonReader.nextName();
                            break;
                        case 6:
                        case 7:
                            jsonReader.nextString();
                            z = true;
                            break;
                        case 8:
                            jsonReader.nextBoolean();
                            z = true;
                            break;
                        case 9:
                            jsonReader.nextNull();
                            z = true;
                            break;
                        case 10:
                            boolean z2 = z && i2 == 0;
                            jsonReader.close();
                            return z2;
                        default:
                            jsonReader.close();
                            return false;
                    }
                } while (i2 >= 0);
                jsonReader.close();
                return false;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | IllegalStateException | NumberFormatException unused) {
            return false;
        }
    }

    private boolean isSubmissionDestinationReady(PendingSubmission pendingSubmission, String str, long j) {
        return pendingSubmission.isDestinationStable(str, j);
    }

    private boolean isSubmissionSourceDocumentBlocked(PendingSubmission pendingSubmission) {
        DocumentCredentialCaptureBlock documentCredentialCaptureBlock;
        return pendingSubmission.captureConflictInvalidated || (pendingSubmission.sourceDocumentGeneration >= 0 && !TextUtils.isEmpty(pendingSubmission.sourceDocumentToken) && (documentCredentialCaptureBlock = this.mDocumentCaptureBlock) != null && documentCredentialCaptureBlock.invalidatesResolvedPrompt && pendingSubmission.sourceDocumentToken.equals(documentCredentialCaptureBlock.documentToken));
    }

    private static boolean isWithinLength(String str, int i2) {
        return str != null && str.length() <= i2;
    }

    public /* synthetic */ void lambda$collectDetectedFormsFromTopDocument$7(int i2, BridgeDocumentContext bridgeDocumentContext, String str, WebView webView, String str2) {
        JSONObject parseJsObject;
        if (i2 != this.mGeneration.get() || str2 == null || str2.length() > MAX_BRIDGE_RESULT_CHARACTERS || bridgeDocumentContext != this.mCurrentBridgeDocument || !str.equals(getOrigin(webView.getUrl())) || (parseJsObject = parseJsObject(str2)) == null) {
            return;
        }
        handleFormsDetected(parseJsObject);
    }

    public void lambda$decryptAndFill$15(Activity activity, String str, PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt) {
        if (activity != null && !activity.isFinishing()) {
            d43.m4315(activity, activity.getString(R.string.pm_fill_failed_retry), 1);
        }
        reconcileSuggestionStripAfterFailedFill(str, autofillPrompt);
    }

    public /* synthetic */ void lambda$decryptAndFill$16(boolean z, FilledCredential filledCredential, boolean z2, DetectedForm detectedForm, String str, PasswordEntry passwordEntry, JSONObject jSONObject) {
        if (z) {
            this.mLastFilledCredential = filledCredential;
        } else if (z2 && "identifier".equals(detectedForm.kind)) {
            storePendingIdentifier(detectedForm.topOrigin, str, passwordEntry.getUsername());
        }
    }

    public /* synthetic */ void lambda$evaluatePendingSubmission$20(int i2, PendingSubmission pendingSubmission, String str, String str2) {
        if (i2 == this.mGeneration.get()) {
            handleSubmissionOutcome(pendingSubmission, str, str2);
        }
    }

    public /* synthetic */ void lambda$executeInCurrentDocument$40(BridgeDocumentContext bridgeDocumentContext, WebView webView, ValueCallback valueCallback, String str) {
        LightningView lightningView = this.mLightningViewRef.get();
        if (!this.mDestroyed.get() && bridgeDocumentContext == this.mCurrentBridgeDocument && bridgeDocumentContext.navigationGeneration == this.mGeneration.get() && lightningView != null && lightningView.getWebView() == webView && bridgeDocumentContext.sourceOrigin.equals(getOrigin(webView.getUrl()))) {
            valueCallback.onReceiveValue(str);
        } else {
            valueCallback.onReceiveValue(null);
        }
    }

    public /* synthetic */ void lambda$fillDetectedForm$17(int i2, BridgeDocumentContext bridgeDocumentContext, LightningView lightningView, WebView webView, Runnable runnable, DetectedForm detectedForm, String str, FillResultCallback fillResultCallback, String str2) {
        JSONObject parseJsObject = parseJsObject(str2);
        if (parseJsObject != null && parseJsObject.optBoolean("filled") && !this.mDestroyed.get() && this.mGeneration.get() == i2 && bridgeDocumentContext == this.mCurrentBridgeDocument && lightningView.getWebView() == webView && isPasswordManagerEnabledForCurrentPage()) {
            String url = webView.getUrl();
            String origin = getOrigin(url);
            String credentialHostFromUrl = credentialHostFromUrl(url);
            if (detectedForm.topOrigin.equals(origin) && !TextUtils.isEmpty(credentialHostFromUrl) && credentialHostMatches(credentialHostFromUrl, str)) {
                if (fillResultCallback != null) {
                    fillResultCallback.onResult(parseJsObject);
                    return;
                }
                return;
            }
        }
        runFillFailure(runnable);
    }

    public void lambda$generateAndFill$10(Activity activity, WebView webView, int i2, int i3, JSONObject jSONObject) {
        if (canDeliverCredentialMutationSuccess(activity, webView, i2, i3)) {
            d43.m4244(activity, activity.getString(R.string.pm_strong_password_filled), 1);
        }
    }

    public /* synthetic */ void lambda$generateAndFill$11(Activity activity, WebView webView, int i2, int i3) {
        if (canDeliverCredentialMutationSuccess(activity, webView, i2, i3)) {
            showFillFailureAndRescan(activity);
        }
    }

    public /* synthetic */ void lambda$generateAndFill$12(final Activity activity, final WebView webView, final int i2, final int i3, LightningView lightningView, DetectedForm detectedForm, String str, String str2) {
        if (canDeliverCredentialMutationSuccess(activity, webView, i2, i3)) {
            fillDetectedForm(lightningView, detectedForm, null, str, str2, true, -1L, false, i3, new FillResultCallback() { // from class: acr.browser.lightning.database.passwords.d
                @Override // acr.browser.lightning.database.passwords.PasswordAutofillManager.FillResultCallback
                public final void onResult(JSONObject jSONObject) {
                    PasswordAutofillManager.this.lambda$generateAndFill$10(activity, webView, i2, i3, jSONObject);
                }
            }, new hu1(this, activity, webView, i2, i3, 1));
        }
    }

    public /* synthetic */ void lambda$generateAndFill$13(Context context, final String str, final String str2, boolean z, final Activity activity, final WebView webView, final int i2, final int i3, final LightningView lightningView, final DetectedForm detectedForm) {
        try {
            rz0.m9067(context, str, str2, z);
            sMainHandler.post(new Runnable() { // from class: acr.browser.lightning.database.passwords.t
                @Override // java.lang.Runnable
                public final void run() {
                    PasswordAutofillManager.this.lambda$generateAndFill$12(activity, webView, i2, i3, lightningView, detectedForm, str2, str);
                }
            });
        } catch (GeneratedPasswordRecoveryFullException unused) {
            postGeneratedRecoveryFailure(activity, webView, i2, i3, R.string.pm_generated_recovery_full);
        } catch (PasswordManagerStorageException | IllegalArgumentException unused2) {
            postGeneratedRecoveryFailure(activity, webView, i2, i3);
        }
    }

    public void lambda$handleCredentialChanged$37(Activity activity, WebView webView, int i2, int i3) {
        if (canDeliverCredentialMutationSuccess(activity, webView, i2, i3)) {
            d43.m4315(activity, activity.getString(R.string.pm_credentials_changed_retry), 1);
        }
    }

    public void lambda$handleCredentialStorageFailure$39(Activity activity) {
        if (this.mDestroyed.get()) {
            return;
        }
        dismissAutofillSheet();
        clearResolvedPendingCredentialState();
        if (!this.mHostResumed || activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        LightningView lightningView = this.mLightningViewRef.get();
        EWebView webView = lightningView == null ? null : lightningView.getWebView();
        if (lightningView == null || !lightningView.isCurrentTab() || webView == null || webView.getContext() != activity) {
            return;
        }
        d43.m4315(activity, activity.getString(R.string.pm_storage_unavailable), 1);
    }

    public void lambda$handleDuplicateCredential$38(Activity activity, WebView webView, int i2, int i3) {
        if (canDeliverCredentialMutationSuccess(activity, webView, i2, i3)) {
            d43.m4315(activity, activity.getString(R.string.record_already_exists), 1);
        }
    }

    public /* synthetic */ void lambda$new$0() {
        PendingSubmission pendingSubmission = this.mPendingSubmissionExpiryOwner;
        if (pendingSubmission != null) {
            expirePendingSubmissionWhenDue(pendingSubmission);
        }
    }

    public /* synthetic */ void lambda$new$1() {
        this.mPendingSubmissionOutcomeDueAt = -1L;
        if (this.mPendingSubmissionOutcomeOwner != this.mPendingSubmission) {
            this.mPendingSubmissionOutcomeOwner = null;
        } else {
            evaluatePendingSubmission();
        }
    }

    public static /* synthetic */ void lambda$onVisitedHistoryChanged$4(String str) {
    }

    public void lambda$postGeneratedRecoveryFailure$18(Activity activity, WebView webView, int i2, int i3, int i4) {
        if (canDeliverCredentialMutationSuccess(activity, webView, i2, i3)) {
            d43.m4315(activity, activity.getString(i4), 1);
        }
    }

    public /* synthetic */ void lambda$prepareSaveOrUpdatePrompt$21(PendingSubmission pendingSubmission) {
        if (pendingSubmission == this.mPendingSubmission) {
            clearResolvedPendingCredentialState();
        }
    }

    public /* synthetic */ void lambda$prepareSaveOrUpdatePrompt$22() {
        dismissAutofillSheet();
        clearResolvedPendingCredentialState();
    }

    public /* synthetic */ void lambda$prepareSaveOrUpdatePrompt$23(PendingSubmission pendingSubmission, int i2, long j, List list, boolean z, Activity activity, WebView webView, boolean z2) {
        if (isPendingPromptContextCurrent(pendingSubmission, i2, j)) {
            if (!list.isEmpty()) {
                if (z) {
                    showHttpsOnlyRefusal(activity, pendingSubmission);
                }
                showUnknownAccountChooser(activity, webView, pendingSubmission, list, i2, j);
            } else if (!z2 && !z) {
                showSavePrompt(activity, webView, pendingSubmission, i2, j);
            } else {
                showHttpsOnlyRefusal(activity, pendingSubmission);
                dismissAuthEntrySheetAfterAcceptedSubmission(pendingSubmission);
            }
        }
    }

    public void lambda$prepareSaveOrUpdatePrompt$24(PendingSubmission pendingSubmission, int i2, long j, Activity activity) {
        if (pendingSubmission == this.mPendingSubmission && this.mGeneration.get() == i2 && isSameCurrentTab(pendingSubmission)) {
            if (rz0.f13245.f11413 != j) {
                pendingSubmission.promptPrepared = false;
                prepareSaveOrUpdatePrompt(pendingSubmission);
            } else {
                showHttpsOnlyRefusal(activity, pendingSubmission);
                dismissAuthEntrySheetAfterAcceptedSubmission(pendingSubmission);
            }
        }
    }

    public void lambda$prepareSaveOrUpdatePrompt$25(PendingSubmission pendingSubmission, int i2, long j) {
        if (pendingSubmission == this.mPendingSubmission && this.mGeneration.get() == i2 && isSameCurrentTab(pendingSubmission)) {
            if (rz0.f13245.f11413 != j) {
                pendingSubmission.promptPrepared = false;
                prepareSaveOrUpdatePrompt(pendingSubmission);
            } else if (isPasswordManagerEnabledForUrl(pendingSubmission.sourceUrl) && isPasswordSaveUpdatePromptEnabledForUrl(pendingSubmission.sourceUrl)) {
                dismissAuthEntrySheetAfterAcceptedSubmission(pendingSubmission);
            } else {
                clearResolvedPendingCredentialState();
            }
        }
    }

    public /* synthetic */ void lambda$prepareSaveOrUpdatePrompt$26(PendingSubmission pendingSubmission, int i2, long j, Activity activity, WebView webView, PasswordEntry passwordEntry) {
        if (isPendingPromptContextCurrent(pendingSubmission, i2, j)) {
            showUpdatePrompt(activity, webView, pendingSubmission, passwordEntry, i2, j);
        }
    }

    public /* synthetic */ void lambda$prepareSaveOrUpdatePrompt$27(PendingSubmission pendingSubmission, int i2, long j, Activity activity, WebView webView) {
        if (isPendingPromptContextCurrent(pendingSubmission, i2, j)) {
            showSavePrompt(activity, webView, pendingSubmission, i2, j);
        }
    }

    public void lambda$prepareSaveOrUpdatePrompt$28(Context context, final PendingSubmission pendingSubmission, final int i2, final Activity activity, final WebView webView) {
        if (!isCredentialSavingAllowed() || !isPasswordManagerEnabled(context, pendingSubmission.sourceUrl) || !isPasswordSaveUpdatePromptEnabled(context, pendingSubmission.sourceUrl)) {
            sMainHandler.post(new Runnable() { // from class: acr.browser.lightning.database.passwords.m
                @Override // java.lang.Runnable
                public final void run() {
                    PasswordAutofillManager.this.lambda$prepareSaveOrUpdatePrompt$21(pendingSubmission);
                }
            });
            return;
        }
        if (rz0.f13245.f11414) {
            sMainHandler.post(new gu1(this, 1));
            return;
        }
        try {
            rz0.m9041(context, true);
            final long j = rz0.f13245.f11413;
            List<PasswordEntry> m8968 = rz0.m8968(pendingSubmission.domain);
            if (m8968 == null) {
                m8968 = Collections.EMPTY_LIST;
            }
            if (TextUtils.isEmpty(pendingSubmission.username)) {
                final List<PasswordEntry> credentialsAllowedForTransport = credentialsAllowedForTransport(m8968, httpCompatibleCredentials(m8968), pendingSubmission.sourceUrl, pendingSubmission.submissionAction, pendingSubmission.httpsOnlyDefault);
                final boolean z = !pendingSubmission.httpsOnlyDefault && hasProtectedCredentialIdentity(m8968, pendingSubmission.domain, "");
                final boolean z2 = (pendingSubmission.httpsOnlyDefault || TextUtils.isEmpty(pendingSubmission.readonlyUsernameHint) || !hasProtectedCredentialIdentity(m8968, pendingSubmission.domain, pendingSubmission.readonlyUsernameHint)) ? false : true;
                sMainHandler.post(new Runnable() { // from class: acr.browser.lightning.database.passwords.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        PasswordAutofillManager.this.lambda$prepareSaveOrUpdatePrompt$23(pendingSubmission, i2, j, credentialsAllowedForTransport, z2, activity, webView, z);
                    }
                });
                return;
            }
            SubmissionCredentialMatch findExistingInCachedEntries = findExistingInCachedEntries(m8968, pendingSubmission);
            if (findExistingInCachedEntries.blockedByHttpsOnly) {
                sMainHandler.post(new Runnable() { // from class: acr.browser.lightning.database.passwords.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        PasswordAutofillManager.this.lambda$prepareSaveOrUpdatePrompt$24(pendingSubmission, i2, j, activity);
                    }
                });
                return;
            }
            final PasswordEntry passwordEntry = findExistingInCachedEntries.entry;
            if (passwordEntry == null) {
                sMainHandler.post(new Runnable() { // from class: acr.browser.lightning.database.passwords.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        Activity activity2 = activity;
                        WebView webView2 = webView;
                        int i3 = i2;
                        long j2 = j;
                        this.lambda$prepareSaveOrUpdatePrompt$27(pendingSubmission, i3, j2, activity2, webView2);
                    }
                });
            } else {
                sMainHandler.post(pendingSubmission.password.equals(passwordEntry.getDecryptedPassword()) ? new Runnable() { // from class: acr.browser.lightning.database.passwords.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        PasswordAutofillManager.this.lambda$prepareSaveOrUpdatePrompt$25(pendingSubmission, i2, j);
                    }
                } : new Runnable() { // from class: acr.browser.lightning.database.passwords.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        WebView webView2 = webView;
                        PasswordEntry passwordEntry2 = passwordEntry;
                        int i3 = i2;
                        long j2 = j;
                        this.lambda$prepareSaveOrUpdatePrompt$26(pendingSubmission, i3, j2, activity, webView2, passwordEntry2);
                    }
                });
            }
        } catch (PasswordManagerStorageException e) {
            handleCredentialStorageFailure(e);
        }
    }

    public /* synthetic */ void lambda$requestFinishedDocumentBridge$3(int i2, WebView webView, String str, String str2) {
        LightningView lightningView = this.mLightningViewRef.get();
        if (!this.mDestroyed.get() && this.mGeneration.get() == i2 && this.mFinishedBridgeReadyGeneration == i2 && lightningView != null && lightningView.getWebView() == webView && TextUtils.equals(str, webView.getUrl()) && TextUtils.equals(str, this.mExpectedBridgeDocumentUrl) && !"true".equals(str2) && this.mCurrentBridgeDocument == null) {
            clearBridgeDocumentContexts();
            clearPageState(true);
        }
    }

    public void lambda$saveNewPassword$33(Activity activity, WebView webView, int i2, int i3) {
        if (canDeliverCredentialMutationSuccess(activity, webView, i2, i3)) {
            d43.m4244(activity, activity.getString(R.string.pm_password_saved), 1);
        }
    }

    public void lambda$saveNewPassword$34(Context context, String str, String str2, String str3, boolean z, long j, Activity activity, WebView webView, int i2, int i3) {
        PasswordAutofillManager passwordAutofillManager;
        Context context2;
        Activity activity2;
        WebView webView2;
        int i4;
        int i5;
        PasswordManagerStorageException passwordManagerStorageException;
        Handler handler;
        hu1 hu1Var;
        if (isCredentialSavingAllowed() && isPasswordManagerEnabled(context, str)) {
            try {
                try {
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        try {
                            PasswordEntry passwordEntry = new PasswordEntry();
                            passwordEntry.setDomain(str);
                            passwordEntry.setUsername(str2);
                            passwordEntry.setDecryptedPassword(str3);
                            passwordEntry.setHttpsOnly(z);
                            passwordEntry.setCreatedTime(currentTimeMillis);
                            passwordEntry.setModifiedTime(currentTimeMillis);
                            GeneratedPasswordRecovery findGeneratedRecoveryForSecret = findGeneratedRecoveryForSecret(context, str, str3);
                            if (findGeneratedRecoveryForSecret != null) {
                                try {
                                } catch (PasswordManagerStorageException e) {
                                    passwordManagerStorageException = e;
                                    passwordAutofillManager = this;
                                    activity2 = activity;
                                    passwordAutofillManager.handleCredentialStorageFailure(activity2, passwordManagerStorageException);
                                    return;
                                }
                            }
                            handler = sMainHandler;
                            passwordAutofillManager = this;
                            activity2 = activity;
                            try {
                                try {
                                    hu1Var = new hu1(passwordAutofillManager, activity2, webView, i2, i3, 4);
                                    i5 = i3;
                                    i4 = i2;
                                    webView2 = webView;
                                } catch (PasswordManagerStorageException e2) {
                                    e = e2;
                                    passwordManagerStorageException = e;
                                    passwordAutofillManager.handleCredentialStorageFailure(activity2, passwordManagerStorageException);
                                    return;
                                }
                            } catch (PasswordCredentialChangedException unused) {
                                i5 = i3;
                                i4 = i2;
                                webView2 = webView;
                            } catch (PasswordDuplicateCredentialException unused2) {
                                i5 = i3;
                                i4 = i2;
                                webView2 = webView;
                            }
                        } catch (PasswordDuplicateCredentialException unused3) {
                            passwordAutofillManager = this;
                            activity2 = activity;
                            webView2 = webView;
                            i4 = i2;
                            i5 = i3;
                        }
                    } catch (PasswordCredentialChangedException unused4) {
                        passwordAutofillManager = this;
                        activity2 = activity;
                        webView2 = webView;
                        i4 = i2;
                        i5 = i3;
                    }
                } catch (PasswordManagerStorageException e3) {
                    e = e3;
                    passwordAutofillManager = this;
                    activity2 = activity;
                }
            } catch (PasswordDuplicateCredentialException unused5) {
                passwordAutofillManager = this;
                context2 = context;
                activity2 = activity;
                webView2 = webView;
                i4 = i2;
                i5 = i3;
            }
            try {
                handler.post(hu1Var);
            } catch (PasswordCredentialChangedException unused6) {
                passwordAutofillManager.handleCredentialChanged(activity2, context, webView2, i4, i5);
            } catch (PasswordDuplicateCredentialException unused7) {
                context2 = context;
                passwordAutofillManager.handleDuplicateCredential(activity2, context2, webView2, i4, i5);
            }
        }
    }

    public /* synthetic */ void lambda$scheduleCredentialCacheLoad$8(int i2) {
        if (!this.mDestroyed.get() && this.mGeneration.get() == i2 && isPasswordManagerEnabledForCurrentPage()) {
            collectDetectedFormsFromTopDocument();
        }
    }

    public void lambda$scheduleCredentialCacheLoad$9(Context context, String str, int i2) {
        if (!isPasswordManagerEnabled(context, str) || rz0.f13245.f11414) {
            return;
        }
        try {
            rz0.m9041(context, false);
            if (rz0.f13245.f11414) {
                return;
            }
            sMainHandler.postDelayed(new eu1(this, i2, 1), rz0.f13245.f11417 ? 0L : 500L);
        } catch (PasswordManagerStorageException e) {
            handleCredentialStorageFailure(e);
        }
    }

    public /* synthetic */ void lambda$scheduleDetectedFormsCollection$6(int i2) {
        if (this.mScheduledFormsGeneration == i2) {
            this.mScheduledFormsGeneration = -1;
        }
        if (i2 == this.mGeneration.get()) {
            collectDetectedFormsFromTopDocument();
        }
    }

    public /* synthetic */ CharSequence lambda$showNewAccountPrompt$30(String str, Activity activity, WebView webView, PendingSubmission pendingSubmission, int i2, long j, String str2) {
        int i3;
        if (!str.equals(this.mActiveSheetPromptKey)) {
            return null;
        }
        if (!isNewAccountPromptOwnerCurrent(activity, webView, pendingSubmission)) {
            dismissAutofillSheet();
            return null;
        }
        if (!isPendingPromptContextCurrent(pendingSubmission, i2, j)) {
            if (!str.equals(this.mActiveSheetPromptKey)) {
                return null;
            }
            dismissAutofillSheetPreservingPendingState();
            return null;
        }
        String trim = str2.trim();
        if (trim.length() <= 500 && PasswordCredentialLimits.isWellFormedUtf16(trim)) {
            List<PasswordEntry> m8968 = rz0.m8968(pendingSubmission.domain);
            if (m8968 != null) {
                for (PasswordEntry passwordEntry : m8968) {
                    if (trim.equals(passwordEntry.getUsername()) && credentialHostMatches(pendingSubmission.domain, passwordEntry.getDomain())) {
                        i3 = R.string.record_already_exists;
                    }
                }
            }
            saveNewPassword(activity, webView, pendingSubmission.tabId, i2, pendingSubmission.domain, trim, pendingSubmission.password, pendingSubmission.httpsOnlyDefault, j);
            return null;
        }
        i3 = R.string.pm_username_invalid_text;
        return activity.getString(i3);
    }

    public /* synthetic */ void lambda$showSavePrompt$32(PendingSubmission pendingSubmission, Activity activity, WebView webView, int i2, long j) {
        if (isSubmissionSourceDocumentBlocked(pendingSubmission) || !isPasswordManagerEnabledForUrl(pendingSubmission.sourceUrl)) {
            return;
        }
        saveNewPassword(activity, webView, pendingSubmission.tabId, i2, pendingSubmission.domain, pendingSubmission.username, pendingSubmission.password, pendingSubmission.httpsOnlyDefault, j);
    }

    public /* synthetic */ void lambda$showUnknownAccountChooser$29(String str, PendingSubmission pendingSubmission, int i2, long j, Activity activity, WebView webView) {
        if (str.equals(this.mActiveSheetPromptKey) && isPendingPromptContextCurrent(pendingSubmission, i2, j)) {
            dismissAutofillSheetPreservingPendingState();
            showNewAccountPrompt(activity, webView, pendingSubmission, i2, j);
        }
    }

    public /* synthetic */ void lambda$showUpdatePrompt$31(Activity activity, WebView webView, PendingSubmission pendingSubmission, PasswordEntry passwordEntry, int i2, long j) {
        updateSelectedPassword(activity, webView, pendingSubmission, passwordEntry.getId(), passwordEntry.getUsername(), i2, j);
    }

    public /* synthetic */ void lambda$trackAutofillSheet$14(PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt, String str, Runnable runnable) {
        boolean remove = this.mSuppressedDismissCallbacks.remove(autofillPrompt);
        if (this.mAutofillSheet == autofillPrompt) {
            this.mAutofillSheet = null;
            this.mActiveSuggestionForm = null;
            this.mDismissedSheetPromptKey = str;
        }
        if (str.equals(this.mActiveSheetPromptKey)) {
            this.mActiveSheetPromptKey = null;
        }
        if (runnable == null || remove) {
            return;
        }
        runnable.run();
    }

    public void lambda$updatePassword$35(Activity activity, WebView webView, int i2, int i3) {
        if (canDeliverCredentialMutationSuccess(activity, webView, i2, i3)) {
            d43.m4244(activity, activity.getString(R.string.pm_password_updated), 1);
        }
    }

    public void lambda$updatePassword$36(Context context, String str, PasswordEntry passwordEntry, String str2, String str3, long j, Activity activity, WebView webView, int i2, int i3) {
        PasswordAutofillManager passwordAutofillManager;
        Activity activity2;
        WebView webView2;
        int i4;
        int i5;
        Context context2;
        PasswordManagerStorageException passwordManagerStorageException;
        if (!isCredentialSavingAllowed() || !isPasswordManagerEnabled(context, str)) {
            return;
        }
        try {
            try {
                try {
                    PasswordEntry copyForUpdate = passwordEntry.copyForUpdate();
                    try {
                        copyForUpdate.setUsername(str2);
                        copyForUpdate.setDecryptedPassword(str3);
                        copyForUpdate.setModifiedTime(System.currentTimeMillis());
                        GeneratedPasswordRecovery findGeneratedRecoveryForSecret = findGeneratedRecoveryForSecret(context, str, str3);
                        if (findGeneratedRecoveryForSecret != null) {
                            try {
                            } catch (PasswordManagerStorageException e) {
                                passwordManagerStorageException = e;
                                passwordAutofillManager = this;
                                activity2 = activity;
                                passwordAutofillManager.handleCredentialStorageFailure(activity2, passwordManagerStorageException);
                            }
                        }
                        Handler handler = sMainHandler;
                        passwordAutofillManager = this;
                        activity2 = activity;
                        try {
                            try {
                                hu1 hu1Var = new hu1(passwordAutofillManager, activity2, webView, i2, i3, 0);
                                i5 = i3;
                                i4 = i2;
                                webView2 = webView;
                                try {
                                    handler.post(hu1Var);
                                } catch (PasswordCredentialChangedException unused) {
                                    passwordAutofillManager.handleCredentialChanged(activity2, context, webView2, i4, i5);
                                } catch (PasswordDuplicateCredentialException unused2) {
                                    context2 = context;
                                    passwordAutofillManager.handleDuplicateCredential(activity2, context2, webView2, i4, i5);
                                }
                            } catch (PasswordManagerStorageException e2) {
                                e = e2;
                                passwordManagerStorageException = e;
                                passwordAutofillManager.handleCredentialStorageFailure(activity2, passwordManagerStorageException);
                            }
                        } catch (PasswordCredentialChangedException unused3) {
                            i5 = i3;
                            i4 = i2;
                            webView2 = webView;
                        } catch (PasswordDuplicateCredentialException unused4) {
                            i5 = i3;
                            i4 = i2;
                            webView2 = webView;
                        }
                    } catch (PasswordDuplicateCredentialException unused5) {
                        passwordAutofillManager = this;
                        activity2 = activity;
                        webView2 = webView;
                        i4 = i2;
                        i5 = i3;
                    }
                } catch (PasswordDuplicateCredentialException unused6) {
                    passwordAutofillManager = this;
                    context2 = context;
                    activity2 = activity;
                    webView2 = webView;
                    i4 = i2;
                    i5 = i3;
                }
            } catch (PasswordManagerStorageException e3) {
                e = e3;
                passwordAutofillManager = this;
                activity2 = activity;
            }
        } catch (PasswordCredentialChangedException unused7) {
            passwordAutofillManager = this;
            activity2 = activity;
            webView2 = webView;
            i4 = i2;
            i5 = i3;
        }
    }

    public /* synthetic */ void lambda$verifyScriptedSubmissionCandidate$19(PendingSubmissionCandidate pendingSubmissionCandidate, BridgeDocumentContext bridgeDocumentContext, String str) {
        JSONObject parseJsObject;
        PendingSubmissionCandidate pendingSubmissionCandidate2 = this.mPendingSubmissionCandidate;
        LightningView lightningView = this.mLightningViewRef.get();
        EWebView webView = lightningView == null ? null : lightningView.getWebView();
        if (pendingSubmissionCandidate2 == pendingSubmissionCandidate && pendingSubmissionCandidate.isFresh() && bridgeDocumentContext == this.mCurrentBridgeDocument && bridgeDocumentContext.navigationGeneration == this.mGeneration.get() && webView != null && TextUtils.equals(pendingSubmissionCandidate.sourceUrl, webView.getUrl()) && str != null && str.length() <= MAX_BRIDGE_RESULT_CHARACTERS && (parseJsObject = parseJsObject(str)) != null && pendingSubmissionCandidate.matchesScriptedEvidence(parseJsObject, webView.getUrl(), true)) {
            promoteMatchingSubmissionCandidate(pendingSubmissionCandidate.candidateId, bridgeDocumentContext, true);
        } else {
            clearPendingSubmissionCandidate(pendingSubmissionCandidate);
        }
    }

    private void markUnsettledLoginSurface(PendingSubmission pendingSubmission) {
        int i2 = this.mGeneration.get();
        if (i2 != pendingSubmission.sourceDocumentGeneration) {
            pendingSubmission.unsettledLoginSurfaceGeneration = i2;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:23:0x0074
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    public static boolean navigationMatchesSubmissionAction(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L74
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L74
            java.lang.String r3 = normalizeSubmissionMethod(r3)
            if (r3 == 0) goto L74
            java.lang.String r0 = "dialog"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L74
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.RuntimeException -> L74
            android.net.Uri$Builder r1 = r1.buildUpon()     // Catch: java.lang.RuntimeException -> L74
            r0 = 0
            android.net.Uri$Builder r1 = r1.fragment(r0)     // Catch: java.lang.RuntimeException -> L74
            android.net.Uri r1 = r1.build()     // Catch: java.lang.RuntimeException -> L74
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.RuntimeException -> L74
            android.net.Uri$Builder r2 = r2.buildUpon()     // Catch: java.lang.RuntimeException -> L74
            android.net.Uri$Builder r2 = r2.fragment(r0)     // Catch: java.lang.RuntimeException -> L74
            android.net.Uri r2 = r2.build()     // Catch: java.lang.RuntimeException -> L74
            java.lang.String r0 = "get"
            boolean r3 = r0.equals(r3)     // Catch: java.lang.RuntimeException -> L74
            if (r3 == 0) goto L6f
            java.lang.String r3 = r1.getScheme()     // Catch: java.lang.RuntimeException -> L74
            java.lang.String r0 = r2.getScheme()     // Catch: java.lang.RuntimeException -> L74
            boolean r3 = android.text.TextUtils.equals(r3, r0)     // Catch: java.lang.RuntimeException -> L74
            if (r3 == 0) goto L74
            java.lang.String r3 = r1.getEncodedAuthority()     // Catch: java.lang.RuntimeException -> L74
            java.lang.String r0 = r2.getEncodedAuthority()     // Catch: java.lang.RuntimeException -> L74
            boolean r3 = android.text.TextUtils.equals(r3, r0)     // Catch: java.lang.RuntimeException -> L74
            if (r3 == 0) goto L74
            java.lang.String r1 = r1.getEncodedPath()     // Catch: java.lang.RuntimeException -> L74
            java.lang.String r2 = r2.getEncodedPath()     // Catch: java.lang.RuntimeException -> L74
            boolean r1 = android.text.TextUtils.equals(r1, r2)     // Catch: java.lang.RuntimeException -> L74
            if (r1 == 0) goto L74
            r1 = 1
            goto L75
        L6f:
            boolean r1 = r1.equals(r2)     // Catch: java.lang.RuntimeException -> L74
            goto L75
        L74:
            r1 = 0
        L75:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: acr.browser.lightning.database.passwords.PasswordAutofillManager.navigationMatchesSubmissionAction(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    private static String normalizeSubmissionMethod(String str) {
        if (str == null) {
            return null;
        }
        String lowerCase = str.trim().toLowerCase(Locale.ROOT);
        if ("get".equals(lowerCase) || "post".equals(lowerCase) || "dialog".equals(lowerCase)) {
            return lowerCase;
        }
        return null;
    }

    private boolean notifyJsRouteChange(BridgeDocumentContext bridgeDocumentContext, String str, String str2, ValueCallback<String> valueCallback) {
        StringBuilder sb = new StringBuilder("(function(){var p=window.__idmPasswordManager;return p&&typeof p.notifyRouteChange==='function'?p.notifyRouteChange(");
        sb.append(JSONObject.quote(bridgeDocumentContext.documentToken));
        sb.append(",");
        sb.append(JSONObject.quote(str));
        sb.append(",");
        return executeInCurrentDocument(bridgeDocumentContext, vs1.m9757(sb, str2 == null ? "null" : JSONObject.quote(str2), "):null;})()"), valueCallback);
    }

    private void observeLandingDocumentForms(List<DetectedForm> list, int i2) {
        PendingSubmission pendingSubmission = this.mPendingSubmission;
        if (pendingSubmission == null || i2 == pendingSubmission.sourceDocumentGeneration) {
            return;
        }
        for (DetectedForm detectedForm : list) {
            if (isLoginSurfaceForm(detectedForm) || (detectedForm.action.equals(pendingSubmission.action) && detectedForm.kind.equals(pendingSubmission.kind))) {
                pendingSubmission.unsettledLoginSurfaceGeneration = i2;
                break;
            }
        }
        schedulePendingOutcomeEvaluation(0L);
    }

    private void observeSubmissionCandidateConfirmation(JSONObject jSONObject, String str, BridgeDocumentContext bridgeDocumentContext) {
        PendingSubmissionCandidate pendingSubmissionCandidate = this.mPendingSubmissionCandidate;
        if (pendingSubmissionCandidate == null || !pendingSubmissionCandidate.matches(jSONObject.optString("candidateId"), bridgeDocumentContext)) {
            return;
        }
        if (pendingSubmissionCandidate.isFresh() && pendingSubmissionCandidate.matchesNavigationConfirmation(jSONObject, str)) {
            pendingSubmissionCandidate.navigationConfirmed = true;
        } else {
            clearPendingSubmissionCandidate(pendingSubmissionCandidate);
        }
    }

    private void offerSuggestionStrip(LightningView lightningView, DetectedForm detectedForm, String str, List<PasswordEntry> list, boolean z, int i2) {
        EWebView webView;
        Activity appActivity = lightningView.getAppActivity();
        if (!this.mHostResumed || appActivity == null || appActivity.isFinishing() || !isPasswordManagerEnabledForCurrentPage() || (webView = lightningView.getWebView()) == null) {
            return;
        }
        List<PasswordEntry> credentialsAllowedForForm = credentialsAllowedForForm(list, httpCompatibleCredentials(list), webView.getUrl(), detectedForm);
        if (z || !credentialsAllowedForForm.isEmpty()) {
            String suggestionPromptKey = suggestionPromptKey(i2, z, detectedForm);
            if (updateVisibleSuggestionStrip(suggestionPromptKey, credentialsAllowedForForm) || !shouldOfferSuggestionStrip(suggestionPromptKey)) {
                return;
            }
            dismissAutofillSheet();
            PasswordAutofillBottomSheet.AutofillPrompt showSuggestionStrip = PasswordAutofillBottomSheet.showSuggestionStrip(appActivity, webView, str, credentialsAllowedForForm, z, new PasswordAutofillBottomSheet.Callback() { // from class: acr.browser.lightning.database.passwords.PasswordAutofillManager.1
                final /* synthetic */ Activity val$activity;
                final /* synthetic */ String val$domain;
                final /* synthetic */ int val$generation;
                final /* synthetic */ LightningView val$lv;
                final /* synthetic */ String val$promptKey;
                final /* synthetic */ boolean val$showGenerate;

                public AnonymousClass1(String suggestionPromptKey2, Activity appActivity2, LightningView lightningView2, String str2, int i22, boolean z2) {
                    r2 = suggestionPromptKey2;
                    r3 = appActivity2;
                    r4 = lightningView2;
                    r5 = str2;
                    r6 = i22;
                    r7 = z2;
                }

                @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.Callback
                public void onCredentialSelected(PasswordEntry passwordEntry) {
                    PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt = PasswordAutofillManager.this.mAutofillSheet;
                    if (autofillPrompt == null || !r2.equals(PasswordAutofillManager.this.mActiveSheetPromptKey)) {
                        return;
                    }
                    DetectedForm activeSuggestionForm = PasswordAutofillManager.this.activeSuggestionForm(r2, autofillPrompt);
                    if (activeSuggestionForm != null && activeSuggestionForm.supportsCredentialFill() && PasswordAutofillManager.this.isPasswordManagerEnabledForCurrentPage()) {
                        PasswordAutofillManager.this.decryptAndFill(r4, activeSuggestionForm, passwordEntry, r5, r6, r2, autofillPrompt);
                    } else {
                        PasswordAutofillManager.this.showFillFailureAndRescan(r3);
                    }
                }

                @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.Callback
                public void onGeneratePassword() {
                    if (r7 && PasswordAutofillManager.this.isCredentialSavingAllowed()) {
                        if (PasswordAutofillManager.this.mGeneration.get() == r6 && PasswordAutofillManager.this.isPasswordManagerEnabledForCurrentPage()) {
                            PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt = PasswordAutofillManager.this.mAutofillSheet;
                            DetectedForm activeSuggestionForm = autofillPrompt == null ? null : PasswordAutofillManager.this.activeSuggestionForm(r2, autofillPrompt);
                            if (activeSuggestionForm != null && activeSuggestionForm.supportsStrongPassword()) {
                                PasswordAutofillManager.this.generateAndFill(r3, r4, activeSuggestionForm, r5, r6);
                                return;
                            }
                        }
                        PasswordAutofillManager.this.showFillFailureAndRescan(r3);
                    }
                }

                @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.Callback
                public void onOpenPasswordManager() {
                    if (PasswordAutofillManager.this.isPasswordManagerEnabledForCurrentPage()) {
                        PasswordAutofillManager.this.openPasswordManagerForRefresh(r3);
                    }
                }
            });
            if (showSuggestionStrip != null) {
                trackAutofillSheet(showSuggestionStrip, suggestionPromptKey2, detectedForm, null);
            }
        }
    }

    public void onBridgeMessage(WebView webView, x93 x93Var, Uri uri, boolean z, r41 r41Var) {
        LightningView lightningView;
        BridgeDocumentContext findBridgeDocumentContext;
        if (!this.mDestroyed.get() && z && (lightningView = this.mLightningViewRef.get()) != null && lightningView.getWebView() == webView && x93Var.f16155 == 0) {
            x93Var.m9906(0);
            String str = x93Var.f16154;
            if (TextUtils.isEmpty(str) || str.length() > MAX_DIRECT_BRIDGE_MESSAGE_CHARACTERS || !isStrictJsonWithinBridgeDepth(str)) {
                return;
            }
            String origin = getOrigin(uri.toString());
            if (TextUtils.isEmpty(origin)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString("type");
                if ("ready".equals(optString)) {
                    handleBridgeReady(jSONObject, origin, webView, r41Var);
                } else if (isDirectBridgeMessageType(optString) && jSONObject.has("payload")) {
                    handleDirectBridgeMessage(jSONObject, optString, origin, webView, r41Var);
                } else if (str.length() <= 256) {
                    String origin2 = getOrigin(webView.getUrl());
                    if (!TextUtils.isEmpty(origin2) && origin2.equals(origin) && "forms".equals(optString) && (findBridgeDocumentContext = findBridgeDocumentContext(jSONObject.optString("documentToken"), origin)) != null && findBridgeDocumentContext == this.mCurrentBridgeDocument && findBridgeDocumentContext.replyProxy == r41Var) {
                        scheduleDetectedFormsCollection();
                    }
                }
            } catch (JSONException unused) {
            }
        }
    }

    public void openPasswordManagerForRefresh(Activity activity) {
        LightningView lightningView = this.mLightningViewRef.get();
        if (!(activity instanceof BrowserActivity) || activity.isFinishing() || lightningView == null || !lightningView.isCurrentTab()) {
            return;
        }
        ((BrowserActivity) activity).launchPasswordManagerForAutofillRefresh(lightningView.getId());
    }

    private List<DetectedForm> parseDetectedForms(JSONObject jSONObject, String str) {
        JSONArray optJSONArray;
        ArrayList arrayList = new ArrayList();
        String optString = jSONObject.optString("topOrigin");
        if (optString.length() <= 512 && str.equals(optString) && (optJSONArray = jSONObject.optJSONArray("forms")) != null && optJSONArray.length() <= 12) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                DetectedForm fromJson = DetectedForm.fromJson(optJSONArray.optJSONObject(i2), str);
                if (fromJson != null) {
                    arrayList.add(fromJson);
                }
            }
        }
        return arrayList;
    }

    private static JSONObject parseJsObject(String str) {
        if (TextUtils.isEmpty(str) || str.length() > MAX_BRIDGE_PAYLOAD_CHARACTERS || "null".equals(str) || "undefined".equals(str)) {
            return null;
        }
        try {
            String trim = str.trim();
            if (trim.startsWith("\"")) {
                String str2 = "[" + trim + "]";
                if (!isStrictJsonWithinBridgeDepth(str2)) {
                    return null;
                }
                trim = new JSONArray(str2).optString(0, null);
            }
            if (TextUtils.isEmpty(trim) || trim.length() > MAX_BRIDGE_PAYLOAD_CHARACTERS || "null".equals(trim) || !isStrictJsonWithinBridgeDepth(trim)) {
                return null;
            }
            return new JSONObject(trim);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static long parseSubmissionSequence(String str) {
        if (str == null || str.length() < 2 || str.length() > 17 || str.charAt(0) != 'c') {
            return 0L;
        }
        if (str.charAt(1) < '1' || str.charAt(1) > '9') {
            return 0L;
        }
        long j = 0;
        for (int i2 = 1; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt < '0' || charAt > '9') {
                return 0L;
            }
            j = ((j * 10) + charAt) - 48;
        }
        if (j <= 9007199254740991L) {
            return j;
        }
        return 0L;
    }

    private void postGeneratedRecoveryFailure(Activity activity, WebView webView, int i2, int i3) {
        postGeneratedRecoveryFailure(activity, webView, i2, i3, R.string.pm_generated_recovery_failed);
    }

    private void postGeneratedRecoveryFailure(Activity activity, WebView webView, int i2, int i3, int i4) {
        sMainHandler.post(new aj(this, activity, webView, i2, i3, i4));
    }

    public void prepareSaveOrUpdatePrompt(final PendingSubmission pendingSubmission) {
        if (pendingSubmission == this.mPendingSubmission) {
            if (isCredentialSavingAllowed() && pendingSubmission.isFresh() && isPasswordManagerEnabledForUrl(pendingSubmission.sourceUrl) && isPasswordSaveUpdatePromptEnabledForUrl(pendingSubmission.sourceUrl)) {
                if (!isSameCurrentTab(pendingSubmission)) {
                    pendingSubmission.promptPrepared = false;
                    return;
                }
                if (deferSaveUpdatePromptUntilHostResumed(pendingSubmission) || pendingSubmission.promptPrepared) {
                    return;
                }
                pendingSubmission.promptPrepared = true;
                LightningView lightningView = this.mLightningViewRef.get();
                if (lightningView != null) {
                    final Activity appActivity = lightningView.getAppActivity();
                    final EWebView webView = lightningView.getWebView();
                    if (appActivity != null && !appActivity.isFinishing() && webView != null) {
                        final Context applicationContext = appActivity.getApplicationContext();
                        final int i2 = this.mGeneration.get();
                        p7.m8078().m8122(new Runnable() { // from class: acr.browser.lightning.database.passwords.j
                            @Override // java.lang.Runnable
                            public final void run() {
                                PasswordAutofillManager.this.lambda$prepareSaveOrUpdatePrompt$28(applicationContext, pendingSubmission, i2, appActivity, webView);
                            }
                        });
                        return;
                    }
                }
            }
            clearResolvedPendingCredentialState();
        }
    }

    private void promoteMatchingSubmissionCandidate(String str, BridgeDocumentContext bridgeDocumentContext) {
        promoteMatchingSubmissionCandidate(str, bridgeDocumentContext, false);
    }

    private void promoteMatchingSubmissionCandidate(String str, BridgeDocumentContext bridgeDocumentContext, boolean z) {
        PendingSubmissionCandidate pendingSubmissionCandidate = this.mPendingSubmissionCandidate;
        if (pendingSubmissionCandidate == null || !pendingSubmissionCandidate.matches(str, bridgeDocumentContext) || !pendingSubmissionCandidate.isFresh()) {
            if (pendingSubmissionCandidate == null || pendingSubmissionCandidate.isFresh()) {
                return;
            }
            clearPendingSubmissionCandidate(pendingSubmissionCandidate);
            return;
        }
        clearPendingSubmissionCandidate(pendingSubmissionCandidate);
        try {
            JSONObject jSONObject = new JSONObject(pendingSubmissionCandidate.payload);
            if ("identifier".equals(jSONObject.optString("kind")) && TextUtils.isEmpty(selectPasswordToStore(jSONObject, jSONObject.optString("kind")))) {
                handleCollectedIdentifierInDocument(jSONObject, pendingSubmissionCandidate.sourceUrl, pendingSubmissionCandidate.sourceOrigin, bridgeDocumentContext);
            } else {
                handleCollectedSubmissionInDocument(jSONObject, pendingSubmissionCandidate.sourceUrl, pendingSubmissionCandidate.sourceOrigin, bridgeDocumentContext, z);
            }
        } catch (JSONException unused) {
        }
    }

    private void promoteOrClearSubmissionCandidateForNavigation(String str) {
        promoteOrClearSubmissionCandidateForNavigation(str, null);
    }

    private void promoteOrClearSubmissionCandidateForNavigation(String str, AcceptedMainFrameRedirect acceptedMainFrameRedirect) {
        PendingSubmissionCandidate pendingSubmissionCandidate = this.mPendingSubmissionCandidate;
        BridgeDocumentContext bridgeDocumentContext = this.mCurrentBridgeDocument;
        if (pendingSubmissionCandidate != null) {
            if (bridgeDocumentContext != null && pendingSubmissionCandidate.matchesDocument(bridgeDocumentContext) && pendingSubmissionCandidate.canPromoteForNavigation(str, acceptedMainFrameRedirect)) {
                promoteMatchingSubmissionCandidate(pendingSubmissionCandidate.candidateId, bridgeDocumentContext);
            } else {
                clearPendingSubmissionCandidate(pendingSubmissionCandidate);
            }
        }
    }

    private PendingSubmissionCandidate promoteOrRetainSubmissionCandidateForNavigation(WebView webView, String str, AcceptedMainFrameRedirect acceptedMainFrameRedirect) {
        PendingSubmissionCandidate pendingSubmissionCandidate = this.mPendingSubmissionCandidate;
        BridgeDocumentContext bridgeDocumentContext = this.mCurrentBridgeDocument;
        if (pendingSubmissionCandidate != null) {
            if (bridgeDocumentContext != null && bridgeDocumentContext.navigationGeneration == this.mGeneration.get() && isWithinLength(str, 8192) && pendingSubmissionCandidate.matchesDocument(bridgeDocumentContext) && pendingSubmissionCandidate.canDepartForNavigation(str, acceptedMainFrameRedirect)) {
                if (pendingSubmissionCandidate.navigationConfirmed) {
                    promoteMatchingSubmissionCandidate(pendingSubmissionCandidate.candidateId, bridgeDocumentContext);
                } else {
                    LightningView lightningView = this.mLightningViewRef.get();
                    if (lightningView != null && lightningView.getWebView() == webView && lightningView.isCurrentTab() && !hasConflictingConfirmedSubmission(lightningView.getId(), pendingSubmissionCandidate.formId, pendingSubmissionCandidate.sourceFormSignature, bridgeDocumentContext)) {
                        this.mDepartingSubmissionCandidate = new DepartingSubmissionCandidate(pendingSubmissionCandidate, bridgeDocumentContext, webView, str, this.mGeneration.get() + 1, acceptedMainFrameRedirect, this.mPendingSubmission, 0);
                        return pendingSubmissionCandidate;
                    }
                }
            }
            clearPendingSubmissionCandidate(pendingSubmissionCandidate);
        }
        return null;
    }

    private synchronized void rebindPendingIdentifierForUnchangedDocument(BridgeDocumentContext bridgeDocumentContext, int i2, String str) {
        PendingIdentifier pendingIdentifier = this.mPendingIdentifier;
        if (pendingIdentifier != null && !pendingIdentifier.rebindForUnchangedDocument(bridgeDocumentContext, i2, str)) {
            this.mPendingIdentifier = null;
        }
    }

    private DetectedForm reconcileActiveSuggestionForm(List<DetectedForm> list, String str, DetectedForm detectedForm) {
        DetectedForm detectedForm2;
        DetectedForm detectedForm3 = this.mActiveSuggestionForm;
        PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt = this.mAutofillSheet;
        if (detectedForm3 != null) {
            if (autofillPrompt == null || !autofillPrompt.isShowing() || isSaveUpdatePromptKey(this.mActiveSheetPromptKey)) {
                this.mActiveSuggestionForm = null;
            } else {
                Iterator<DetectedForm> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        detectedForm2 = null;
                        break;
                    }
                    detectedForm2 = it.next();
                    if (detectedForm2.formId.equals(detectedForm3.formId)) {
                        break;
                    }
                }
                String str2 = this.mActiveSheetPromptKey;
                boolean z = false;
                boolean z2 = str2 != null && str2.contains("|suggest|strong|");
                if (detectedForm2 != null && !detectedForm3.httpsOnlyEligible && detectedForm2.httpsOnlyEligible) {
                    z = true;
                }
                if (detectedForm == null || detectedForm2 == detectedForm) {
                    if (detectedForm2 != null && detectedForm2.preservesBindingFrom(detectedForm3) && !z && (!z2 || detectedForm2.supportsStrongPassword())) {
                        this.mActiveSuggestionForm = detectedForm2;
                        return detectedForm2;
                    }
                    if (detectedForm2 != null && detectedForm != detectedForm2 && detectedForm2.retainsRenderedTargetsFrom(detectedForm3) && !isCredentialTransportDowngrade(str, detectedForm3.action, detectedForm3.httpsOnlyEligible, detectedForm2.action, detectedForm2.httpsOnlyEligible)) {
                        return detectedForm3;
                    }
                }
                dismissAutofillSheet();
                this.mDismissedSheetPromptKey = null;
            }
        }
        return null;
    }

    private void reconcileSuggestionStripAfterFailedFill(String str, PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt) {
        if (this.mAutofillSheet == autofillPrompt && autofillPrompt.isShowing() && str.equals(this.mActiveSheetPromptKey) && !isSaveUpdatePromptKey(this.mActiveSheetPromptKey)) {
            collectDetectedFormsFromTopDocument();
        }
    }

    private boolean refreshAfterCredentialMutation(boolean z) {
        if (this.mDestroyed.get()) {
            return false;
        }
        long j = rz0.f13245.f11413;
        if (!z && j == this.mObservedCredentialMutationGeneration) {
            return false;
        }
        this.mObservedCredentialMutationGeneration = j;
        onPasswordManagerActivityResult(true);
        return true;
    }

    private boolean refreshRetainedSuggestionStrip(DetectedForm detectedForm, List<PasswordEntry> list) {
        PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt = this.mAutofillSheet;
        if (autofillPrompt == null || !autofillPrompt.isShowing() || this.mActiveSuggestionForm != detectedForm || isSaveUpdatePromptKey(this.mActiveSheetPromptKey)) {
            this.mActiveSuggestionForm = null;
            return false;
        }
        if (!detectedForm.supportsCredentialFill()) {
            list = Collections.EMPTY_LIST;
        }
        return autofillPrompt.updateEntries(list);
    }

    private boolean refreshVisibleAutofillSheetEntries() {
        LightningView lightningView;
        PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt = this.mAutofillSheet;
        if (autofillPrompt == null || !autofillPrompt.isShowing() || (lightningView = this.mLightningViewRef.get()) == null || lightningView.getWebView() == null) {
            return false;
        }
        String url = lightningView.getWebView().getUrl();
        String credentialHostFromUrl = credentialHostFromUrl(url);
        if (TextUtils.isEmpty(credentialHostFromUrl)) {
            return false;
        }
        List m8963 = rz0.m8963(credentialHostFromUrl);
        if (m8963 == null) {
            m8963 = Collections.EMPTY_LIST;
        }
        DetectedForm detectedForm = this.mActiveSuggestionForm;
        return autofillPrompt.updateEntries((detectedForm == null || !detectedForm.supportsCredentialFill()) ? Collections.EMPTY_LIST : credentialsAllowedForForm(m8963, httpCompatibleCredentials(m8963), url, detectedForm));
    }

    private void requestAcceptedNavigationCandidateProof(AcceptedMainFrameRedirect acceptedMainFrameRedirect, final WebView webView) {
        PasswordAutofillManager passwordAutofillManager;
        final AcceptedMainFrameRedirect acceptedMainFrameRedirect2;
        final PendingSubmissionCandidate pendingSubmissionCandidate = acceptedMainFrameRedirect.candidate.get();
        final BridgeDocumentContext bridgeDocumentContext = this.mCurrentBridgeDocument;
        LightningView lightningView = this.mLightningViewRef.get();
        if (pendingSubmissionCandidate != null && pendingSubmissionCandidate == this.mPendingSubmissionCandidate && bridgeDocumentContext != null && pendingSubmissionCandidate.matchesDocument(bridgeDocumentContext) && pendingSubmissionCandidate.isFresh() && !pendingSubmissionCandidate.navigationConfirmed && bridgeDocumentContext.navigationGeneration == this.mGeneration.get() && acceptedMainFrameRedirect.sourceGeneration == this.mGeneration.get() && acceptedMainFrameRedirect.request.sourceView.get() == webView && lightningView != null && lightningView.getWebView() == webView && lightningView.isCurrentTab() && TextUtils.equals(pendingSubmissionCandidate.sourceUrl, webView.getUrl())) {
            acceptedMainFrameRedirect.candidateProofPending = true;
            try {
                passwordAutofillManager = this;
                acceptedMainFrameRedirect2 = acceptedMainFrameRedirect;
            } catch (IllegalStateException unused) {
                passwordAutofillManager = this;
                acceptedMainFrameRedirect2 = acceptedMainFrameRedirect;
            }
            try {
                webView.evaluateJavascript("(function(){var p=window.__idmPasswordManager;return p&&typeof p.confirmAcceptedNavigation==='function'?p.confirmAcceptedNavigation(" + JSONObject.quote(bridgeDocumentContext.documentToken) + "," + JSONObject.quote(pendingSubmissionCandidate.sourceUrl) + "," + JSONObject.quote(pendingSubmissionCandidate.candidateId) + "):null;})()", new ValueCallback() { // from class: acr.browser.lightning.database.passwords.f
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        PasswordAutofillManager.this.lambda$requestAcceptedNavigationCandidateProof$2(acceptedMainFrameRedirect2, pendingSubmissionCandidate, bridgeDocumentContext, webView, (String) obj);
                    }
                });
            } catch (IllegalStateException unused2) {
                acceptedMainFrameRedirect2.candidateProofPending = false;
                acceptedMainFrameRedirect2.candidateProofResolved = true;
                passwordAutofillManager.clearPendingSubmissionCandidate(pendingSubmissionCandidate);
            }
        }
    }

    private void requestFinishedDocumentBridge(final WebView webView, final String str) {
        final int i2 = this.mGeneration.get();
        if (this.mFinishedBridgeReadyGeneration != i2) {
            this.mFinishedBridgeReadyGeneration = i2;
            try {
                webView.evaluateJavascript("(function(){if(window!==window.top)return false;var p=window.__idmPasswordManager;return !!(p&&typeof p.notifyReady==='function'&&p.notifyReady(" + JSONObject.quote(str) + "));})()", new ValueCallback() { // from class: i.fu1
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        PasswordAutofillManager.this.lambda$requestFinishedDocumentBridge$3(i2, webView, str, (String) obj);
                    }
                });
            } catch (IllegalStateException unused) {
                clearBridgeDocumentContexts();
                clearPageState(true);
            }
        }
    }

    private String resolveDirectMessageSourceUrl(JSONObject jSONObject, BridgeDocumentContext bridgeDocumentContext, WebView webView) {
        String optString = jSONObject.optString("href");
        if (!isWithinLength(optString, 8192) || shouldSkipUrl(optString) || !bridgeDocumentContext.sourceOrigin.equals(getOrigin(optString))) {
            return null;
        }
        String url = webView.getUrl();
        if (TextUtils.equals(optString, url)) {
            return url;
        }
        String str = this.mExpectedBridgeDocumentUrl;
        if (TextUtils.equals(optString, str)) {
            return str;
        }
        return null;
    }

    private static void runFillFailure(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public static boolean sameNavigationUrl(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                return Uri.parse(str).buildUpon().fragment(null).build().equals(Uri.parse(str2).buildUpon().fragment(null).build());
            } catch (RuntimeException unused) {
            }
        }
        return false;
    }

    private static String sanitize(String str) {
        return str == null ? "" : str.trim();
    }

    private void saveNewPassword(final Activity activity, final WebView webView, final int i2, final int i3, final String str, final String str2, final String str3, final boolean z, final long j) {
        final Context applicationContext = activity.getApplicationContext();
        if (isCredentialSavingAllowed() && isPasswordManagerEnabled(applicationContext, str)) {
            p7.m8078().m8122(new Runnable() { // from class: i.ku1
                @Override // java.lang.Runnable
                public final void run() {
                    PasswordAutofillManager.this.lambda$saveNewPassword$34(applicationContext, str, str2, str3, z, j, activity, webView, i2, i3);
                }
            });
        }
    }

    private void scheduleCredentialCacheLoad(Context context, String str, int i2) {
        p7.m8078().m8122(new ee(this, context, str, i2, 4));
    }

    private void scheduleDetectedFormsCollection() {
        int i2 = this.mGeneration.get();
        if (this.mScheduledFormsGeneration != i2) {
            this.mScheduledFormsGeneration = i2;
            sMainHandler.post(new eu1(this, i2, 0));
        }
    }

    private void schedulePendingOutcomeEvaluation(long j) {
        PendingSubmission pendingSubmission = this.mPendingSubmission;
        if (pendingSubmission == null) {
            clearPendingSubmissionOutcomeEvaluation();
            return;
        }
        long max = Math.max(0L, j);
        long elapsedRealtime = SystemClock.elapsedRealtime() + max;
        if (this.mPendingSubmissionOutcomeOwner == pendingSubmission) {
            long j2 = this.mPendingSubmissionOutcomeDueAt;
            if (j2 >= 0 && j2 <= elapsedRealtime) {
                return;
            }
        }
        Handler handler = sMainHandler;
        handler.removeCallbacks(this.mPendingSubmissionOutcomeRunnable);
        this.mPendingSubmissionOutcomeOwner = pendingSubmission;
        this.mPendingSubmissionOutcomeDueAt = elapsedRealtime;
        handler.postDelayed(this.mPendingSubmissionOutcomeRunnable, max);
    }

    private void schedulePendingOutcomeRetry(PendingSubmission pendingSubmission) {
        if (pendingSubmission == this.mPendingSubmission) {
            long elapsedRealtime = 60000 - (SystemClock.elapsedRealtime() - pendingSubmission.outcomeStartedAt);
            if (elapsedRealtime <= 0) {
                clearPendingSubmission(pendingSubmission);
            } else {
                schedulePendingOutcomeEvaluation(Math.min(1200L, elapsedRealtime));
            }
        }
    }

    private void schedulePendingSubmissionCandidateExpiry() {
        Handler handler = sMainHandler;
        handler.removeCallbacks(this.mPendingSubmissionCandidateExpiryRunnable);
        PendingSubmissionCandidate pendingSubmissionCandidate = this.mPendingSubmissionCandidate;
        if (pendingSubmissionCandidate != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - pendingSubmissionCandidate.createdAt;
            long retentionMs = pendingSubmissionCandidate.retentionMs();
            if (elapsedRealtime < 0 || elapsedRealtime >= retentionMs) {
                clearPendingSubmissionCandidate(pendingSubmissionCandidate);
            } else {
                handler.postDelayed(this.mPendingSubmissionCandidateExpiryRunnable, retentionMs - elapsedRealtime);
            }
        }
    }

    private void schedulePendingSubmissionExpiry(PendingSubmission pendingSubmission) {
        Handler handler = sMainHandler;
        handler.removeCallbacks(this.mPendingSubmissionExpiryRunnable);
        this.mPendingSubmissionExpiryOwner = pendingSubmission;
        long elapsedRealtime = 60000 - (SystemClock.elapsedRealtime() - pendingSubmission.outcomeStartedAt);
        if (elapsedRealtime <= 0) {
            expirePendingSubmissionWhenDue(pendingSubmission);
        } else {
            handler.postDelayed(this.mPendingSubmissionExpiryRunnable, elapsedRealtime);
        }
    }

    private String selectPasswordToStore(JSONObject jSONObject, String str) {
        String optString = jSONObject.optString("newPassword");
        if (isGeneratedOrUpdateKind(str) && !TextUtils.isEmpty(optString)) {
            return optString;
        }
        String optString2 = jSONObject.optString("password");
        return !TextUtils.isEmpty(optString2) ? optString2 : optString == null ? "" : optString;
    }

    private boolean shouldKeepExistingPendingSubmission(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, boolean z2, long j) {
        PendingSubmission pendingSubmission = this.mPendingSubmission;
        if (pendingSubmission == null || pendingSubmission.submissionSequence != j || SystemClock.elapsedRealtime() - pendingSubmission.createdAt >= 3000 || !pendingSubmission.matches(str, str2) || !TextUtils.equals(pendingSubmission.formId, str3) || !TextUtils.equals(pendingSubmission.action, str4) || !TextUtils.equals(pendingSubmission.submissionAction, str5) || !TextUtils.equals(pendingSubmission.submissionTarget, str6) || !TextUtils.equals(pendingSubmission.submissionMethod, str7) || !TextUtils.equals(pendingSubmission.sourceFormSignature, str8) || !TextUtils.equals(pendingSubmission.sourceUrl, str9) || !TextUtils.equals(pendingSubmission.kind, str10) || !TextUtils.equals(pendingSubmission.readonlyUsernameHint, str12) || !TextUtils.equals(pendingSubmission.password, str13) || pendingSubmission.httpsOnlyDefault != z) {
            return false;
        }
        if (TextUtils.equals(pendingSubmission.username, str11) || (TextUtils.isEmpty(str11) && !TextUtils.isEmpty(pendingSubmission.username))) {
            return pendingSubmission.requiresScriptedSuccessProof || !z2;
        }
        return false;
    }

    private boolean shouldKeepPendingSubmissionAcrossNavigationTo(String str, String str2) {
        PendingSubmission pendingSubmission = this.mPendingSubmission;
        return (pendingSubmission == null || TextUtils.isEmpty(str2) || TextUtils.equals(str, pendingSubmission.sourceUrl) || !pendingSubmission.isFresh()) ? false : true;
    }

    private boolean shouldKeepPendingSubmissionForPostSubmitRedirect(Context context, String str) {
        PendingSubmission pendingSubmission = this.mPendingSubmission;
        if (context == null || pendingSubmission == null || shouldSkipUrl(str) || !isPasswordManagerEnabled(context, pendingSubmission.sourceUrl)) {
            return false;
        }
        String credentialHostFromUrl = credentialHostFromUrl(str);
        return (TextUtils.isEmpty(credentialHostFromUrl) || credentialHostMatches(credentialHostFromUrl, pendingSubmission.domain) || TextUtils.equals(str, pendingSubmission.sourceUrl) || !pendingSubmission.isFresh()) ? false : true;
    }

    private boolean shouldOfferSuggestionStrip(String str) {
        PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt = this.mAutofillSheet;
        if (autofillPrompt != null && autofillPrompt.isShowing() && (isSaveUpdatePromptKey(this.mActiveSheetPromptKey) || str.equals(this.mActiveSheetPromptKey))) {
            return false;
        }
        return !str.equals(this.mDismissedSheetPromptKey);
    }

    private static boolean shouldSkipUrl(String str) {
        return TextUtils.isEmpty(str) || ay2.m3571(str);
    }

    public void showFillFailureAndRescan(Activity activity) {
        if (!activity.isFinishing()) {
            d43.m4315(activity, activity.getString(R.string.pm_fill_failed_retry), 1);
        }
        collectDetectedFormsFromTopDocument();
    }

    private void showHttpsOnlyRefusal(Activity activity, PendingSubmission pendingSubmission) {
        if (pendingSubmission == this.mPendingSubmission && !pendingSubmission.httpsOnlyWarningShown && !this.mDestroyed.get() && this.mHostResumed && !activity.isFinishing() && isSameCurrentTab(pendingSubmission) && isPasswordManagerEnabledForUrl(pendingSubmission.sourceUrl) && isPasswordSaveUpdatePromptEnabledForUrl(pendingSubmission.sourceUrl)) {
            pendingSubmission.httpsOnlyWarningShown = true;
            d43.m4315(activity, activity.getString(R.string.pm_https_only_refused), 1);
        }
    }

    private void showNewAccountPrompt(Activity activity, WebView webView, PendingSubmission pendingSubmission, int i2, long j) {
        if (isNewAccountPromptOwnerCurrent(activity, webView, pendingSubmission)) {
            if (!isPendingPromptContextCurrent(pendingSubmission, i2, j)) {
                return;
            }
            String str = "save-new|" + pendingSubmission.domain + "|" + pendingSubmission.formId + "|" + pendingSubmission.sourceUrl + "|" + j;
            PasswordAutofillBottomSheet.AutofillPrompt showNewAccountDialog = PasswordAutofillBottomSheet.showNewAccountDialog(activity, pendingSubmission.domain, new b(this, str, activity, webView, pendingSubmission, i2, j));
            if (showNewAccountDialog != null) {
                trackAutofillSheet(showNewAccountDialog, str, null, new gu1(this, 0));
                return;
            }
        }
        handleUnshownSaveUpdatePrompt(pendingSubmission, j);
    }

    private void showSavePrompt(final Activity activity, final WebView webView, final PendingSubmission pendingSubmission, final int i2, final long j) {
        if (deferSaveUpdatePromptUntilHostResumed(pendingSubmission)) {
            return;
        }
        if (showSaveUpdateStrip(activity, webView, activity.getString(R.string.pm_save_credential_q, pendingSubmission.domain), activity.getString(R.string.action_save), "save|" + pendingSubmission.domain + "|" + pendingSubmission.username + "|" + pendingSubmission.formId + "|" + pendingSubmission.sourceUrl, pendingSubmission.sourceUrl, j, new PasswordAutofillBottomSheet.SaveUpdateAction() { // from class: acr.browser.lightning.database.passwords.k
            @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.SaveUpdateAction
            public final void onClick() {
                int i3 = i2;
                long j2 = j;
                this.lambda$showSavePrompt$32(pendingSubmission, activity, webView, i3, j2);
            }
        })) {
            return;
        }
        handleUnshownSaveUpdatePrompt(pendingSubmission, j);
    }

    private boolean showSaveUpdateStrip(Activity activity, WebView webView, CharSequence charSequence, CharSequence charSequence2, String str, String str2, long j, PasswordAutofillBottomSheet.SaveUpdateAction saveUpdateAction) {
        LightningView lightningView;
        if (!isCredentialSavingAllowed() || !this.mHostResumed || this.mDestroyed.get() || activity.isFinishing() || !isPasswordManagerEnabledForUrl(str2) || !isPasswordSaveUpdatePromptEnabledForUrl(str2) || rz0.f13245.f11413 != j || (lightningView = this.mLightningViewRef.get()) == null || !lightningView.isCurrentTab() || lightningView.getWebView() != webView) {
            return false;
        }
        dismissAutofillSheet();
        PasswordAutofillBottomSheet.AutofillPrompt showSaveUpdateStrip = PasswordAutofillBottomSheet.showSaveUpdateStrip(activity, webView, charSequence, charSequence2, saveUpdateAction);
        if (showSaveUpdateStrip == null) {
            return false;
        }
        trackAutofillSheet(showSaveUpdateStrip, str, null, new gu1(this, 0));
        return true;
    }

    private void showUnknownAccountChooser(Activity activity, WebView webView, PendingSubmission pendingSubmission, List<PasswordEntry> list, int i2, long j) {
        if (activity.isFinishing() || !isPasswordManagerEnabledForUrl(pendingSubmission.sourceUrl) || !isPasswordSaveUpdatePromptEnabledForUrl(pendingSubmission.sourceUrl)) {
            clearResolvedPendingCredentialState();
            return;
        }
        if (deferSaveUpdatePromptUntilHostResumed(pendingSubmission)) {
            return;
        }
        String str = "choose-update|" + pendingSubmission.formId + "|" + pendingSubmission.sourceUrl + "|" + j;
        dismissAutofillSheet();
        PasswordAutofillBottomSheet.AutofillPrompt showSuggestionStrip = PasswordAutofillBottomSheet.showSuggestionStrip(activity, webView, pendingSubmission.domain, list, false, new PasswordAutofillBottomSheet.Callback() { // from class: acr.browser.lightning.database.passwords.PasswordAutofillManager.2
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ long val$credentialMutationGeneration;
            final /* synthetic */ int val$navigationGeneration;
            final /* synthetic */ PendingSubmission val$pending;
            final /* synthetic */ String val$promptKey;
            final /* synthetic */ WebView val$webView;

            public AnonymousClass2(String str2, PendingSubmission pendingSubmission2, int i22, long j2, Activity activity2, WebView webView2) {
                r2 = str2;
                r3 = pendingSubmission2;
                r4 = i22;
                r5 = j2;
                r7 = activity2;
                r8 = webView2;
            }

            @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.Callback
            public void onCredentialSelected(PasswordEntry passwordEntry) {
                if (r2.equals(PasswordAutofillManager.this.mActiveSheetPromptKey) && PasswordAutofillManager.this.isPendingPromptContextCurrent(r3, r4, r5)) {
                    PasswordEntry m8935 = rz0.m8935(passwordEntry.getId(), r3.domain);
                    if (!PasswordAutofillManager.isSelectableUpdateCredential(m8935, r3)) {
                        r3.promptPrepared = false;
                        PasswordAutofillManager.this.dismissAutofillSheetPreservingPendingState();
                        PasswordAutofillManager.this.prepareSaveOrUpdatePrompt(r3);
                        return;
                    }
                    PasswordAutofillManager.this.dismissAutofillSheetPreservingPendingState();
                    boolean equals = r3.password.equals(m8935.getDecryptedPassword());
                    PasswordAutofillManager passwordAutofillManager = PasswordAutofillManager.this;
                    if (equals) {
                        passwordAutofillManager.dismissAuthEntrySheetAfterAcceptedSubmission(r3);
                    } else {
                        passwordAutofillManager.showUpdatePrompt(r7, r8, r3, m8935, r4, r5);
                    }
                }
            }

            @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.Callback
            public void onGeneratePassword() {
            }

            @Override // acr.browser.lightning.bottomsheets.PasswordAutofillBottomSheet.Callback
            public void onOpenPasswordManager() {
                PasswordAutofillManager.this.openPasswordManagerForRefresh(r7);
            }
        }, new b(this, str2, pendingSubmission2, i22, j2, activity2, webView2), findReadonlyUsernameHintCredentialId(list, pendingSubmission2.domain, pendingSubmission2.readonlyUsernameHint));
        if (showSuggestionStrip == null) {
            handleUnshownSaveUpdatePrompt(pendingSubmission2, j2);
        } else {
            trackAutofillSheet(showSuggestionStrip, str2, null, new gu1(this, 0));
        }
    }

    public void showUpdatePrompt(Activity activity, WebView webView, PendingSubmission pendingSubmission, PasswordEntry passwordEntry, int i2, long j) {
        String m9757;
        if (deferSaveUpdatePromptUntilHostResumed(pendingSubmission)) {
            return;
        }
        if (TextUtils.isEmpty(passwordEntry.getUsername())) {
            m9757 = pendingSubmission.domain;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(passwordEntry.getUsername());
            sb.append(" (");
            m9757 = vs1.m9757(sb, pendingSubmission.domain, ")");
        }
        if (showSaveUpdateStrip(activity, webView, activity.getString(R.string.pm_update_credential_q, m9757), activity.getString(R.string.update), "update|" + passwordEntry.getId() + "|" + pendingSubmission.formId + "|" + pendingSubmission.sourceUrl, pendingSubmission.sourceUrl, j, new b(i2, j, pendingSubmission, this, passwordEntry, activity, webView))) {
            return;
        }
        handleUnshownSaveUpdatePrompt(pendingSubmission, j);
    }

    private synchronized void storePendingIdentifier(String str, String str2, String str3) {
        Throwable th;
        PasswordAutofillManager passwordAutofillManager;
        try {
            try {
                BridgeDocumentContext bridgeDocumentContext = this.mCurrentBridgeDocument;
                LightningView lightningView = this.mLightningViewRef.get();
                String str4 = null;
                EWebView webView = lightningView == null ? null : lightningView.getWebView();
                String str5 = bridgeDocumentContext == null ? null : bridgeDocumentContext.documentToken;
                int i2 = this.mGeneration.get();
                if (webView != null) {
                    try {
                        str4 = webView.getUrl();
                    } catch (Throwable th2) {
                        th = th2;
                        passwordAutofillManager = this;
                        throw th;
                    }
                }
                storePendingIdentifier(str, str2, str3, str5, i2, str4);
            } catch (Throwable th3) {
                passwordAutofillManager = this;
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private synchronized void storePendingIdentifier(String str, String str2, String str3, String str4, int i2, String str5) {
        this.mPendingIdentifier = new PendingIdentifier(str, str2, str3, str4, i2, str5, 0);
    }

    private static String suggestionPromptKey(int i2, boolean z, DetectedForm detectedForm) {
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append("|suggest|");
        sb.append(z ? "strong" : "fill");
        sb.append("|");
        sb.append(detectedForm.kind);
        sb.append("|");
        sb.append(detectedForm.key());
        return sb.toString();
    }

    private synchronized String takePendingIdentifier(String str, String str2) {
        String str3;
        PendingIdentifier pendingIdentifier = this.mPendingIdentifier;
        str3 = null;
        this.mPendingIdentifier = null;
        if (pendingIdentifier != null && pendingIdentifier.matches(str, str2, this.mGeneration.get())) {
            str3 = pendingIdentifier.username;
        }
        return str3;
    }

    private void trackAutofillSheet(PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt, String str, DetectedForm detectedForm, Runnable runnable) {
        if (str.equals(this.mDismissedSheetPromptKey)) {
            this.mDismissedSheetPromptKey = null;
        }
        this.mAutofillSheet = autofillPrompt;
        this.mActiveSheetPromptKey = str;
        this.mActiveSuggestionForm = detectedForm;
        autofillPrompt.setOnDismissListener(new xd(this, autofillPrompt, str, runnable, 25));
    }

    private void updateCredentialHostForNavigation(String str) {
        updateCredentialHostForNavigation(str, null);
    }

    private void updateCredentialHostForNavigation(String str, PendingSubmissionCandidate pendingSubmissionCandidate) {
        String credentialHostFromUrl = credentialHostFromUrl(str);
        if (TextUtils.isEmpty(credentialHostFromUrl)) {
            clearPendingCredentialState(true, null);
            this.mCurrentCredentialHost = null;
            return;
        }
        String str2 = this.mCurrentCredentialHost;
        if (!TextUtils.isEmpty(str2) && !credentialHostMatches(credentialHostFromUrl, str2)) {
            clearPendingCredentialState(!shouldKeepPendingSubmissionAcrossNavigationTo(str, credentialHostFromUrl), pendingSubmissionCandidate);
        }
        this.mCurrentCredentialHost = credentialHostFromUrl;
    }

    private void updatePassword(final Activity activity, final WebView webView, final int i2, final int i3, final PasswordEntry passwordEntry, final String str, final String str2, final long j) {
        final Context applicationContext = activity.getApplicationContext();
        final String domain = passwordEntry.getDomain();
        if (isCredentialSavingAllowed() && isPasswordManagerEnabled(applicationContext, domain)) {
            p7.m8078().m8122(new Runnable() { // from class: i.ju1
                @Override // java.lang.Runnable
                public final void run() {
                    PasswordAutofillManager.this.lambda$updatePassword$36(applicationContext, domain, passwordEntry, str, str2, j, activity, webView, i2, i3);
                }
            });
        }
    }

    private void updateSelectedPassword(Activity activity, WebView webView, PendingSubmission pendingSubmission, long j, String str, int i2, long j2) {
        if (!isSubmissionSourceDocumentBlocked(pendingSubmission) && isPasswordManagerEnabledForUrl(pendingSubmission.sourceUrl) && rz0.f13245.f11413 == j2) {
            PasswordEntry m8935 = rz0.m8935(j, pendingSubmission.domain);
            if (isSelectableUpdateCredential(m8935, pendingSubmission) && TextUtils.equals(str, m8935.getUsername())) {
                updatePassword(activity, webView, pendingSubmission.tabId, i2, m8935, m8935.getUsername(), pendingSubmission.password, j2);
            }
        }
    }

    private boolean updateVisibleSuggestionStrip(String str, List<PasswordEntry> list) {
        PasswordAutofillBottomSheet.AutofillPrompt autofillPrompt = this.mAutofillSheet;
        return autofillPrompt != null && autofillPrompt.isShowing() && str.equals(this.mActiveSheetPromptKey) && autofillPrompt.updateEntries(list);
    }

    private void verifyScriptedSubmissionCandidate(JSONObject jSONObject, String str, final BridgeDocumentContext bridgeDocumentContext) {
        final PendingSubmissionCandidate pendingSubmissionCandidate = this.mPendingSubmissionCandidate;
        if (pendingSubmissionCandidate != null && pendingSubmissionCandidate.isScriptedAuthentication() && pendingSubmissionCandidate.matches(jSONObject.optString("candidateId"), bridgeDocumentContext)) {
            if (pendingSubmissionCandidate.isFresh() && pendingSubmissionCandidate.matchesScriptedEvidence(jSONObject, str, false)) {
                if (pendingSubmissionCandidate.proofRequested) {
                    return;
                }
                pendingSubmissionCandidate.proofRequested = true;
                if (executeInCurrentDocument(bridgeDocumentContext, "(function(){var p=window.__idmPasswordManager;return p&&typeof p.collectScriptedLoginProof==='function'?p.collectScriptedLoginProof(" + JSONObject.quote(bridgeDocumentContext.documentToken) + "," + JSONObject.quote(pendingSubmissionCandidate.candidateId) + "):null;})()", new ValueCallback() { // from class: acr.browser.lightning.database.passwords.a
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        PasswordAutofillManager.this.lambda$verifyScriptedSubmissionCandidate$19(pendingSubmissionCandidate, bridgeDocumentContext, (String) obj);
                    }
                })) {
                    return;
                }
            }
            clearPendingSubmissionCandidate(pendingSubmissionCandidate);
        }
    }

    /* renamed from: ۦۙۖ */
    public static /* bridge */ /* synthetic */ boolean m1404(int i2, String str) {
        return isWithinLength(str, i2);
    }

    public void acceptMainFrameNavigationRequest(MainFrameNavigationRequest mainFrameNavigationRequest, WebView webView, String str) {
        LightningView lightningView;
        if (mainFrameNavigationRequest != null && mainFrameNavigationRequest.owner.get() == this && !this.mDestroyed.get() && mainFrameNavigationRequest.sourceView.get() == webView && mainFrameNavigationRequest.matchesCurrentOwner(this) && sameNavigationUrl(mainFrameNavigationRequest.url, str) && (lightningView = this.mLightningViewRef.get()) != null && lightningView.getWebView() == webView && mainFrameNavigationRequest.accepted.compareAndSet(false, true)) {
            AcceptedMainFrameRedirect acceptedMainFrameRedirect = new AcceptedMainFrameRedirect(mainFrameNavigationRequest, 0);
            this.mAcceptedMainFrameRedirect = acceptedMainFrameRedirect;
            requestAcceptedNavigationCandidateProof(acceptedMainFrameRedirect, webView);
        }
    }

    public void attach(WebView webView) {
        this.mBridgeInstalled = false;
        this.mScriptHandler = null;
        this.mExpectedBridgeDocumentUrl = null;
        if (rz0.m9014("WEB_MESSAGE_LISTENER") && rz0.m9014("DOCUMENT_START_SCRIPT")) {
            String m8955 = rz0.m8955(webView.getContext(), JS_ASSET);
            if (TextUtils.isEmpty(m8955)) {
                return;
            }
            try {
                Set<String> set = BRIDGE_ALLOWED_ORIGINS;
                da3.m4804(webView, JS_INTERFACE_NAME, set, new le1(this, 9));
                try {
                    this.mScriptHandler = da3.m4805(webView, m8955, set);
                    this.mBridgeInstalled = true;
                } catch (IllegalArgumentException | UnsupportedOperationException unused) {
                    da3.m4803(webView, JS_INTERFACE_NAME);
                    this.mScriptHandler = null;
                }
            } catch (IllegalArgumentException | UnsupportedOperationException unused2) {
                this.mScriptHandler = null;
            }
        }
    }

    public MainFrameNavigationRequest createMainFrameNavigationRequest(WebView webView, String str, boolean z) {
        LightningView lightningView;
        if (z && !this.mDestroyed.get() && isWithinLength(str, 8192) && (lightningView = this.mLightningViewRef.get()) != null && lightningView.getWebView() == webView) {
            return new MainFrameNavigationRequest(this, webView, str, this.mGeneration.get(), this.mPendingSubmissionCandidate, 0);
        }
        return null;
    }

    public void destroy() {
        if (this.mDestroyed.compareAndSet(false, true)) {
            this.mHostResumed = false;
            this.mGeneration.incrementAndGet();
            this.mDocumentCaptureBlock = null;
            this.mAcceptedMainFrameRedirect = null;
            clearBridgeDocumentContexts();
            clearPageState(true);
            LightningView lightningView = this.mLightningViewRef.get();
            if (lightningView != null && lightningView.getWebView() != null) {
                bc2 bc2Var = this.mScriptHandler;
                if (bc2Var != null) {
                    try {
                        ((ScriptHandlerBoundaryInterface) ((ed1) bc2Var).f4996).remove();
                    } catch (UnsupportedOperationException unused) {
                    }
                }
                if (this.mBridgeInstalled) {
                    try {
                        da3.m4803(lightningView.getWebView(), JS_INTERFACE_NAME);
                    } catch (UnsupportedOperationException unused2) {
                    }
                }
            }
            this.mBridgeInstalled = false;
            this.mScriptHandler = null;
            this.mExpectedBridgeDocumentUrl = null;
            sMainHandler.removeCallbacks(this.mPendingSubmissionExpiryRunnable);
            this.mPendingSubmissionExpiryOwner = null;
            this.mSuppressedDismissCallbacks.clear();
            this.mLightningViewRef.clear();
        }
    }

    public boolean isDestroyed() {
        return this.mDestroyed.get();
    }

    public void onExternalBrowsingContextRequested(WebView webView) {
        LightningView lightningView;
        if (this.mDestroyed.get() || (lightningView = this.mLightningViewRef.get()) == null || lightningView.getWebView() != webView) {
            return;
        }
        blockCurrentDocumentCredentialCapture(true);
    }

    public void onHostPaused() {
        this.mHostResumed = false;
        if (isNewAccountPromptKey(this.mActiveSheetPromptKey)) {
            dismissAutofillSheetPreservingPendingState();
            PendingSubmission pendingSubmission = this.mPendingSubmission;
            if (pendingSubmission != null) {
                pendingSubmission.promptPrepared = false;
            }
        }
    }

    public void onHostResumed() {
        LightningView lightningView = this.mLightningViewRef.get();
        if (lightningView == null || !lightningView.isCurrentTab()) {
            this.mHostResumed = false;
            return;
        }
        this.mHostResumed = true;
        if (!isPasswordManagerEnabledForCurrentPage()) {
            clearPageState(true);
            return;
        }
        PendingSubmission pendingSubmission = this.mPendingSubmission;
        boolean isSaveUpdatePromptKey = isSaveUpdatePromptKey(this.mActiveSheetPromptKey);
        if ((isSaveUpdatePromptKey && pendingSubmission == null) || (pendingSubmission != null && (!isPasswordManagerEnabledForUrl(pendingSubmission.sourceUrl) || !isPasswordSaveUpdatePromptEnabledForUrl(pendingSubmission.sourceUrl)))) {
            if (isSaveUpdatePromptKey) {
                dismissAutofillSheet();
            }
            clearResolvedPendingCredentialState();
        }
        boolean refreshAfterCredentialMutation = refreshAfterCredentialMutation(false);
        PendingSubmission pendingSubmission2 = this.mPendingSubmission;
        boolean isSaveUpdatePromptKey2 = isSaveUpdatePromptKey(this.mActiveSheetPromptKey);
        if (pendingSubmission2 != null && !isSaveUpdatePromptKey2) {
            schedulePendingOutcomeEvaluation(0L);
        }
        if (refreshAfterCredentialMutation || this.mPendingSubmission != null || isSaveUpdatePromptKey(this.mActiveSheetPromptKey)) {
            return;
        }
        collectDetectedFormsFromTopDocument();
    }

    public void onManualNavigation(String str) {
        dropUnsettledSubmissionOnDeparture();
        this.mGeneration.incrementAndGet();
        this.mDocumentCaptureBlock = null;
        this.mAcceptedMainFrameRedirect = null;
        clearBridgeDocumentContexts();
        this.mScheduledFormsGeneration = -1;
        clearDetectedForms();
        clearPendingIdentifier();
        clearPendingSubmissionCandidate();
        this.mLastFilledCredential = null;
        updateCredentialHostForNavigation(str);
    }

    public void onPageFinished(WebView webView, String str) {
        LightningView lightningView;
        long j;
        if (TextUtils.equals(str, webView.getUrl())) {
            this.mExpectedBridgeDocumentUrl = str;
            if (this.mBridgeInstalled && !shouldSkipUrl(str) && (lightningView = this.mLightningViewRef.get()) != null && lightningView.getWebView() == webView) {
                updateCredentialHostForNavigation(str);
                Context applicationContext = webView.getContext().getApplicationContext();
                if (isPasswordManagerEnabled(applicationContext, str)) {
                    clearDetectedForms(true);
                    String origin = getOrigin(webView.getUrl());
                    BridgeDocumentContext bridgeDocumentContext = this.mCurrentBridgeDocument;
                    if (!TextUtils.isEmpty(origin)) {
                        if (bridgeDocumentContext == null) {
                            requestFinishedDocumentBridge(webView, str);
                            return;
                        } else if (bridgeDocumentContext.sourceOrigin.equals(origin)) {
                            collectDetectedFormsFromTopDocument();
                            j = 0;
                        }
                    }
                } else {
                    clearBridgeDocumentContexts();
                    boolean shouldKeepPendingSubmissionForPostSubmitRedirect = shouldKeepPendingSubmissionForPostSubmitRedirect(applicationContext, str);
                    clearPageState(!shouldKeepPendingSubmissionForPostSubmitRedirect, shouldKeepPendingSubmissionForPostSubmitRedirect);
                    if (!shouldKeepPendingSubmissionForPostSubmitRedirect) {
                        return;
                    }
                    this.mCurrentCredentialHost = credentialHostFromUrl(str);
                    j = 300;
                }
                schedulePendingOutcomeEvaluation(j);
                return;
            }
            clearBridgeDocumentContexts();
            clearPageState(true);
        }
    }

    public void onPageStarted(WebView webView, String str) {
        LightningView lightningView;
        if (this.mDestroyed.get() || (lightningView = this.mLightningViewRef.get()) == null || lightningView.getWebView() != webView) {
            return;
        }
        dropUnsettledSubmissionOnDeparture();
        discardDepartingSubmissionCandidate();
        if (isNewAccountPromptKey(this.mActiveSheetPromptKey)) {
            dismissAutofillSheetPreservingPendingState();
            PendingSubmission pendingSubmission = this.mPendingSubmission;
            if (pendingSubmission != null) {
                pendingSubmission.promptPrepared = false;
            }
        }
        PendingSubmissionCandidate promoteOrRetainSubmissionCandidateForNavigation = promoteOrRetainSubmissionCandidateForNavigation(webView, str, consumeAcceptedMainFrameRedirect(webView, str));
        advanceOrClearPendingIdentifierForNavigation(str);
        this.mExpectedBridgeDocumentUrl = str;
        this.mCurrentBridgeDocument = null;
        this.mGeneration.incrementAndGet();
        this.mDocumentCaptureBlock = null;
        this.mScheduledFormsGeneration = -1;
        clearDetectedForms(true);
        this.mLastFilledCredential = null;
        updateCredentialHostForNavigation(str, promoteOrRetainSubmissionCandidateForNavigation);
    }

    public void onPasswordManagerActivityResult(boolean z) {
        String str;
        if (this.mDestroyed.get()) {
            return;
        }
        long j = rz0.f13245.f11413;
        boolean z2 = j != this.mObservedCredentialMutationGeneration;
        this.mObservedCredentialMutationGeneration = j;
        boolean z3 = z || z2;
        if (z3) {
            clearPendingIdentifier();
            clearPendingSubmissionCandidate();
            this.mLastFilledCredential = null;
            if (isSaveUpdatePromptKey(this.mActiveSheetPromptKey) || ((str = this.mActiveSheetPromptKey) != null && str.startsWith("choose-update|"))) {
                dismissAutofillSheet();
                clearResolvedPendingCredentialState();
            }
        }
        if (!isPasswordManagerEnabledForCurrentPage()) {
            clearPageState(true);
        } else {
            if (refreshVisibleAutofillSheetEntries() || !z3) {
                return;
            }
            this.mDismissedSheetPromptKey = null;
            collectDetectedFormsFromTopDocument();
        }
    }

    public void onRenderProcessGone() {
        this.mGeneration.incrementAndGet();
        this.mDocumentCaptureBlock = null;
        this.mAcceptedMainFrameRedirect = null;
        this.mBridgeInstalled = false;
        this.mScriptHandler = null;
        this.mExpectedBridgeDocumentUrl = null;
        clearBridgeDocumentContexts();
        this.mScheduledFormsGeneration = -1;
        this.mForms.clear();
        this.mDismissedSheetPromptKey = null;
        dismissAutofillSheetAfterRendererGone();
        clearPendingCredentialState(true);
        this.mCurrentCredentialHost = null;
    }

    public void onTabHidden() {
        this.mHostResumed = false;
        int andIncrement = this.mGeneration.getAndIncrement();
        DocumentCredentialCaptureBlock documentCredentialCaptureBlock = this.mDocumentCaptureBlock;
        if (documentCredentialCaptureBlock != null && documentCredentialCaptureBlock.navigationGeneration == andIncrement) {
            this.mDocumentCaptureBlock = documentCredentialCaptureBlock.rebind(andIncrement + 1);
        }
        PendingSubmission pendingSubmission = this.mPendingSubmission;
        if (pendingSubmission != null && pendingSubmission.unsettledLoginSurfaceGeneration == andIncrement) {
            pendingSubmission.unsettledLoginSurfaceGeneration = andIncrement + 1;
        }
        AcceptedMainFrameRedirect acceptedMainFrameRedirect = this.mAcceptedMainFrameRedirect;
        this.mAcceptedMainFrameRedirect = null;
        if (acceptedMainFrameRedirect != null && acceptedMainFrameRedirect.candidateProofPending && !acceptedMainFrameRedirect.candidateProofResolved) {
            PendingSubmissionCandidate pendingSubmissionCandidate = acceptedMainFrameRedirect.candidate.get();
            acceptedMainFrameRedirect.resolveCandidateProof();
            if (pendingSubmissionCandidate != null) {
                clearPendingSubmissionCandidate(pendingSubmissionCandidate);
            }
        }
        discardDepartingSubmissionCandidate();
        this.mScheduledFormsGeneration = -1;
        this.mForms.clear();
        dismissAutofillSheetPreservingPendingState();
        this.mDismissedSheetPromptKey = null;
        PendingSubmission pendingSubmission2 = this.mPendingSubmission;
        if (pendingSubmission2 != null) {
            pendingSubmission2.promptPrepared = false;
        }
    }

    public void onTabShown(boolean z) {
        if (!z) {
            this.mHostResumed = false;
            return;
        }
        LightningView lightningView = this.mLightningViewRef.get();
        EWebView webView = lightningView == null ? null : lightningView.getWebView();
        BridgeDocumentContext bridgeDocumentContext = this.mCurrentBridgeDocument;
        int i2 = this.mGeneration.get();
        String url = webView != null ? webView.getUrl() : null;
        if (lightningView != null && lightningView.isCurrentTab() && bridgeDocumentContext != null && bridgeDocumentContext.navigationGeneration != i2 && TextUtils.equals(url, this.mExpectedBridgeDocumentUrl) && bridgeDocumentContext.sourceOrigin.equals(getOrigin(url))) {
            rebindPendingIdentifierForUnchangedDocument(bridgeDocumentContext, i2, url);
            this.mCurrentBridgeDocument = new BridgeDocumentContext(bridgeDocumentContext.documentToken, bridgeDocumentContext.sourceOrigin, bridgeDocumentContext.replyProxy, i2, 0);
        }
        onHostResumed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.webkit.ValueCallback, java.lang.Object] */
    public void onVisitedHistoryChanged(final WebView webView, final String str) {
        if (this.mDestroyed.get() || !isWithinLength(str, 8192)) {
            return;
        }
        LightningView lightningView = this.mLightningViewRef.get();
        final BridgeDocumentContext bridgeDocumentContext = this.mCurrentBridgeDocument;
        String url = webView.getUrl();
        if (lightningView != null && lightningView.getWebView() == webView && bridgeDocumentContext != null && TextUtils.equals(str, url) && bridgeDocumentContext.sourceOrigin.equals(getOrigin(str)) && bridgeDocumentContext.sourceOrigin.equals(getOrigin(url))) {
            this.mExpectedBridgeDocumentUrl = str;
            final PendingSubmissionCandidate pendingSubmissionCandidate = this.mPendingSubmissionCandidate;
            if (pendingSubmissionCandidate == null || !pendingSubmissionCandidate.matchesDocument(bridgeDocumentContext) || !pendingSubmissionCandidate.isFresh()) {
                handleRouteChanged(str);
                notifyJsRouteChange(bridgeDocumentContext, str, null, new Object());
            } else {
                final int i2 = this.mGeneration.get();
                if (notifyJsRouteChange(bridgeDocumentContext, str, pendingSubmissionCandidate.candidateId, new ValueCallback() { // from class: acr.browser.lightning.database.passwords.h
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        PasswordAutofillManager.this.lambda$onVisitedHistoryChanged$5(webView, bridgeDocumentContext, pendingSubmissionCandidate, i2, str, (String) obj);
                    }
                })) {
                    return;
                }
                lambda$onVisitedHistoryChanged$5(webView, bridgeDocumentContext, pendingSubmissionCandidate, i2, str, null);
            }
        }
    }
}
