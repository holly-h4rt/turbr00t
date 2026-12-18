package acr.browser.lightning.activity;

import acr.browser.lightning.activity.PasswordManagerActivity;
import acr.browser.lightning.database.passwords.GeneratedPasswordRecovery;
import acr.browser.lightning.database.passwords.GeneratedPasswordRecoveryMismatchException;
import acr.browser.lightning.database.passwords.PasswordAuthenticationChangedException;
import acr.browser.lightning.database.passwords.PasswordCredentialChangedException;
import acr.browser.lightning.database.passwords.PasswordCredentialLimits;
import acr.browser.lightning.database.passwords.PasswordCredentialTarget;
import acr.browser.lightning.database.passwords.PasswordCsvCodec;
import acr.browser.lightning.database.passwords.PasswordDatabase;
import acr.browser.lightning.database.passwords.PasswordDuplicateCredentialException;
import acr.browser.lightning.database.passwords.PasswordEntry;
import acr.browser.lightning.database.passwords.PasswordEntryComparator;
import acr.browser.lightning.database.passwords.PasswordGenerator;
import acr.browser.lightning.database.passwords.PasswordJsonCodec;
import acr.browser.lightning.database.passwords.PasswordManagerAuth;
import acr.browser.lightning.database.passwords.PasswordManagerStorageException;
import acr.browser.lightning.database.passwords.PasswordTsvCodec;
import acr.browser.lightning.security.Pbkdf2HmacSha256;
import acr.browser.lightning.utils.DrawableUtils;
import acr.browser.lightning.view.Barcode;
import acr.browser.lightning.view.ESearchView;
import acr.browser.lightning.view.PasswordManagerPasswordEditText;
import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.biometrics.BiometricManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.KeyListener;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.CheckBox;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.a42;
import i.ao1;
import i.bb1;
import i.bt1;
import i.c01;
import i.d43;
import i.du1;
import i.ei1;
import i.f30;
import i.g4;
import i.gi;
import i.hu0;
import i.ic;
import i.jc;
import i.jk;
import i.jw0;
import i.jy;
import i.k4;
import i.kr0;
import i.li1;
import i.lx0;
import i.ly0;
import i.m30;
import i.ma1;
import i.me;
import i.mi1;
import i.nh;
import i.oc0;
import i.oh;
import i.ox0;
import i.oz0;
import i.p7;
import i.ph;
import i.pu1;
import i.qh;
import i.qk0;
import i.qu1;
import i.rh;
import i.rz0;
import i.sh;
import i.su1;
import i.t40;
import i.t80;
import i.tu1;
import i.uh;
import i.vk0;
import i.vr0;
import i.vs1;
import i.vu1;
import i.w63;
import i.wh;
import i.xg0;
import i.xu1;
import i.y21;
import i.y63;
import i.y7;
import i.yr0;
import i.z80;
import i.zp;
import i.zw0;
import idm.internet.download.manager.EFloatingActionButton;
import idm.internet.download.manager.FolderPicker;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.reflect.KClass;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PasswordManagerActivity extends MyAppCompatActivity {
    private static final int ACTION_GENERATED_PASSWORD_RECOVERY = 61441;
    private static final long CLIPBOARD_CLEAR_DELAY_MS = 30000;
    private static final String CLIPBOARD_OPERATION_KEY = "acr.browser.lightning.password_clip_operation";
    private static final String CLIPBOARD_SENSITIVE_KEY = "android.content.extra.IS_SENSITIVE";
    static final int CREDENTIAL_ACTION_COPY_PASSWORD = 4;
    static final int CREDENTIAL_ACTION_COPY_USERNAME = 3;
    static final int CREDENTIAL_ACTION_DELETE = 5;
    static final int CREDENTIAL_ACTION_EDIT = 2;
    static final int CREDENTIAL_ACTION_VIEW = 1;
    static final int EXPORT_MODE_ENCRYPTED = 1;
    static final int EXPORT_MODE_NONE = 0;
    static final int EXPORT_MODE_PLAINTEXT = 2;
    public static final String EXTRA_CREDENTIALS_CHANGED = "acr.browser.lightning.extra.CREDENTIALS_CHANGED";
    private static final int FILE_ACTION_EXPORT = 2;
    private static final int FILE_ACTION_IMPORT = 1;
    private static final int FILE_ACTION_NONE = 0;
    private static final int MANAGER_ACTION_CHANGE_PIN = 4;
    private static final int MANAGER_ACTION_DELETE = 1;
    private static final int MANAGER_ACTION_EXPORT = 3;
    private static final int MANAGER_ACTION_IMPORT = 2;
    private static final int MANAGER_ACTION_LOCK_NOW = 6;
    private static final int MIN_EXPORT_PASSWORD_LENGTH = 12;
    private static final int PASSWORD_MANAGER_BIOMETRIC_AUTHENTICATORS = 15;
    private static final String STATE_CREDENTIALS_CHANGED = "pm_credentials_changed";
    private static final String STATE_DATA_RELOAD_REQUIRED = "pm_data_reload_required";
    private static final String STATE_PENDING_EXPORT_IDS = "pm_pending_export_ids";
    private static final String STATE_PENDING_EXPORT_MODE = "pm_pending_export_mode";
    private static final String STATE_PENDING_FILE_ACTION = "pm_pending_file_action";
    private static final String STATE_PICKER_REQUEST_PENDING = "pm_picker_request_pending";
    private static final String TAG = "PasswordManager";
    private static long pendingClipboardExpiresAt;
    private static String pendingClipboardOperationId;
    private uh activeBiometricPrompt;
    private boolean activityResumed;
    private PasswordListAdapter adapter;
    private Api29SuperCaller api29SuperCaller;
    private View busyOverlay;
    private TextView busyStatus;
    private boolean credentialsChanged;
    private boolean dataLoadedForSession;
    private boolean dataLoading;
    private boolean dataReloadRequired;
    private EFloatingActionButton fabAdd;
    private boolean fileActionPromptShowing;
    private String lastSearchString;
    private MaterialProgressBar mProgressBar;
    private TextView noRecord;
    private View passwordManagerContent;
    private String pendingFilePath;
    private boolean pickerRequestPending;
    private Toolbar toolbar;
    private boolean transferOperationBusy;
    private final AtomicBoolean authenticated = new AtomicBoolean(false);
    private final AtomicBoolean authenticationInProgress = new AtomicBoolean(false);
    private final AtomicInteger authenticationAttemptGeneration = new AtomicInteger();
    private final AtomicBoolean storageFailureHandled = new AtomicBoolean(false);
    private final Handler authenticationHandler = new Handler(Looper.getMainLooper());
    private final Runnable authenticationExpiryRunnable = new tu1(this, 1);
    private final Set<Dialog> operationalDialogs = Collections.newSetFromMap(new IdentityHashMap());
    private final Set<Dialog> credentialBoundDialogs = Collections.newSetFromMap(new IdentityHashMap());
    private int pendingFileAction = 0;
    private int pendingExportMode = 0;
    private long[] pendingExportIds = new long[0];
    private long displayedCredentialMutationGeneration = -1;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends bb1 {
        final /* synthetic */ mi1 val$dialog;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c01 c01Var, mi1 mi1Var) {
            super(c01Var);
            r3 = mi1Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            Context applicationContext = PasswordManagerActivity.this.getApplicationContext();
            LinkedHashMap linkedHashMap = rz0.O;
            Context applicationContext2 = applicationContext.getApplicationContext();
            synchronized (rz0.f13247) {
                try {
                    PasswordDatabase.getInstance(applicationContext2).resetVaultAfterKeyFailure();
                    PasswordManagerAuth.resetAfterKeyFailure(applicationContext2);
                    rz0.m9055(rz0.f13245.f11413 + 1, Collections.EMPTY_LIST);
                } catch (PasswordManagerStorageException e) {
                    rz0.m9033(e);
                    throw e;
                }
            }
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            r3.dismiss();
            PasswordManagerActivity.this.markCredentialsChanged();
            PasswordManagerActivity.this.clearPendingFileAction();
            PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
            d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(R.string.pm_reset_complete), 1);
            PasswordManagerActivity.this.recreate();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$10 */
    /* loaded from: classes.dex */
    public class AnonymousClass10 extends bb1 {
        final /* synthetic */ mi1 val$owner;
        final /* synthetic */ GeneratedPasswordRecovery val$selected;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(c01 c01Var, GeneratedPasswordRecovery generatedPasswordRecovery, mi1 mi1Var) {
            super(c01Var);
            r3 = generatedPasswordRecovery;
            r4 = mi1Var;
        }

        @Override // i.xg0
        public GeneratedPasswordRecovery doInBackground() {
            for (GeneratedPasswordRecovery generatedPasswordRecovery : rz0.m8970(PasswordManagerActivity.this.getApplicationContext())) {
                if (generatedPasswordRecovery.getId() == r3.getId() && TextUtils.equals(generatedPasswordRecovery.getBindingId(), r3.getBindingId())) {
                    return generatedPasswordRecovery;
                }
            }
            throw new PasswordCredentialChangedException();
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            if (!PasswordManagerActivity.this.isAuthenticatedAndResumed() || PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                return;
            }
            boolean z = th instanceof PasswordCredentialChangedException;
            PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
            if (z) {
                passwordManagerActivity.showGeneratedPasswordRecoveryChanged(r4);
            } else {
                d43.m4315(passwordManagerActivity, passwordManagerActivity.getString(R.string.pm_generated_recovery_load_failed), 1);
            }
        }

        @Override // i.bb1
        public void onSuccess2(GeneratedPasswordRecovery generatedPasswordRecovery) {
            if (PasswordManagerActivity.this.isAuthenticatedAndResumed() && PasswordManagerActivity.this.requireAuthenticatedSession() && r4.isShowing()) {
                PasswordManagerActivity.this.copySensitivePasswordToClipboard(generatedPasswordRecovery.getPassword());
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$11 */
    /* loaded from: classes.dex */
    public class AnonymousClass11 extends bb1 {
        final /* synthetic */ PasswordEntry val$destination;
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ long val$expectedMutationGeneration;
        final /* synthetic */ MaterialEditText val$inputUsername;
        final /* synthetic */ GeneratedPasswordRecovery val$recovery;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(c01 c01Var, GeneratedPasswordRecovery generatedPasswordRecovery, PasswordEntry passwordEntry, long j, mi1 mi1Var, MaterialEditText materialEditText) {
            super(c01Var);
            r3 = generatedPasswordRecovery;
            r4 = passwordEntry;
            r5 = j;
            r7 = mi1Var;
            r8 = materialEditText;
        }

        @Override // i.xg0
        public Long doInBackground() {
            return (Long) rz0.m9034(PasswordManagerActivity.this.getApplicationContext(), r5, new oc0(r3.getId(), r3.getBindingId(), r4));
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            if (!PasswordManagerActivity.this.isAuthenticatedAndResumed() || PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                return;
            }
            if (th instanceof PasswordCredentialChangedException) {
                PasswordManagerActivity.this.showGeneratedPasswordRecoveryChanged(r7);
                return;
            }
            if (th instanceof PasswordDuplicateCredentialException) {
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                passwordManagerActivity.setPasswordFieldError(r8, passwordManagerActivity.getString(R.string.record_already_exists));
            } else {
                if (!(th instanceof GeneratedPasswordRecoveryMismatchException)) {
                    super.onError2(th);
                    return;
                }
                r7.dismiss();
                PasswordManagerActivity passwordManagerActivity2 = PasswordManagerActivity.this;
                d43.m4315(passwordManagerActivity2, passwordManagerActivity2.getString(R.string.pm_generated_recovery_password_mismatch), 1);
            }
        }

        @Override // i.bb1
        public void onSuccess2(Long l) {
            r7.dismiss();
            PasswordManagerActivity.this.markCredentialsChanged();
            PasswordManagerActivity.this.dataReloadRequired = true;
            if (PasswordManagerActivity.this.isAuthenticatedAndResumed()) {
                PasswordManagerActivity.this.dismissCredentialBoundDialogs();
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(R.string.success_action), 1);
                PasswordManagerActivity.this.reloadDataIfRequired(false);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$12 */
    /* loaded from: classes.dex */
    public class AnonymousClass12 extends bb1 {
        final /* synthetic */ mi1 val$confirmation;
        final /* synthetic */ mi1 val$details;
        final /* synthetic */ GeneratedPasswordRecovery val$recovery;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(c01 c01Var, GeneratedPasswordRecovery generatedPasswordRecovery, mi1 mi1Var, mi1 mi1Var2) {
            super(c01Var);
            r3 = generatedPasswordRecovery;
            r4 = mi1Var;
            r5 = mi1Var2;
        }

        @Override // i.xg0
        public Void doInBackground() {
            Context applicationContext = PasswordManagerActivity.this.getApplicationContext();
            long id = r3.getId();
            String bindingId = r3.getBindingId();
            LinkedHashMap linkedHashMap = rz0.O;
            Context applicationContext2 = applicationContext.getApplicationContext();
            synchronized (rz0.f13247) {
                try {
                    PasswordDatabase.getInstance(applicationContext2).discardGeneratedPasswordRecovery(id, bindingId);
                } catch (PasswordManagerStorageException e) {
                    rz0.m9033(e);
                    throw e;
                }
            }
            return null;
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            if (!PasswordManagerActivity.this.isAuthenticatedAndResumed() || PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                return;
            }
            if (!(th instanceof PasswordCredentialChangedException)) {
                super.onError2(th);
            } else {
                r4.dismiss();
                PasswordManagerActivity.this.showGeneratedPasswordRecoveryChanged(r5);
            }
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            r4.dismiss();
            r5.dismiss();
            if (PasswordManagerActivity.this.isAuthenticatedAndResumed() && PasswordManagerActivity.this.requireAuthenticatedSession()) {
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(R.string.success_action), 1);
                PasswordManagerActivity.this.showGeneratedPasswordRecoveries();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$13 */
    /* loaded from: classes.dex */
    public class AnonymousClass13 extends bb1 {
        final /* synthetic */ PasswordEntry val$existing;
        final /* synthetic */ long val$expectedMutationGeneration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(c01 c01Var, PasswordEntry passwordEntry, long j) {
            super(c01Var);
            r3 = passwordEntry;
            r4 = j;
        }

        @Override // i.xg0
        public String doInBackground() {
            if (!r3.hasStoredPassword()) {
                return "";
            }
            if (r3.hasDecryptedPassword()) {
                return r3.getDecryptedPassword();
            }
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(String str) {
            if (!PasswordManagerActivity.this.rejectPasswordMutationIfBlocked() && PasswordManagerActivity.this.requireAuthenticatedSession() && PasswordManagerActivity.this.requireCredentialGeneration(r4, null)) {
                PasswordManagerActivity.this.showAddEditDialogInternal(r3, str, r4);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$14 */
    /* loaded from: classes.dex */
    public class AnonymousClass14 implements TextWatcher {
        final /* synthetic */ ImageView val$action;
        final /* synthetic */ MaterialEditText val$input;

        public AnonymousClass14(MaterialEditText materialEditText, ImageView imageView) {
            r2 = materialEditText;
            r3 = imageView;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            PasswordManagerActivity.updateCredentialFieldCopyAction(r2, r3);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$15 */
    /* loaded from: classes.dex */
    public class AnonymousClass15 extends bb1 {
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ MaterialEditText val$duplicateUsernameInput;
        final /* synthetic */ PasswordEntry val$entry;
        final /* synthetic */ long val$expectedMutationGeneration;
        final /* synthetic */ boolean val$isEdit;
        final /* synthetic */ String val$password;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass15(c01 c01Var, PasswordEntry passwordEntry, long j, String str, boolean z, mi1 mi1Var, MaterialEditText materialEditText) {
            super(c01Var);
            r3 = passwordEntry;
            r4 = j;
            r6 = str;
            r7 = z;
            r8 = mi1Var;
            r9 = materialEditText;
        }

        @Override // i.xg0
        public PasswordEntry doInBackground() {
            Context applicationContext;
            ly0 ly0Var;
            PasswordEntry findPassword;
            PasswordEntry passwordEntry = r3;
            long j = r4;
            passwordEntry.setDecryptedPassword(r6);
            if (!r7 && TextUtils.isEmpty(passwordEntry.getUsername())) {
                long j2 = rz0.f13245.f11413;
                Context applicationContext2 = PasswordManagerActivity.this.getApplicationContext();
                String domain = passwordEntry.getDomain();
                String username = passwordEntry.getUsername();
                synchronized (rz0.f13247) {
                    try {
                        findPassword = PasswordDatabase.getInstance(applicationContext2.getApplicationContext()).findPassword(domain, username);
                    } catch (PasswordManagerStorageException e) {
                        rz0.m9033(e);
                        throw e;
                    }
                }
                if (findPassword != null) {
                    PasswordEntry copyForUpdate = findPassword.copyForUpdate();
                    copyForUpdate.setDomain(passwordEntry.getDomain());
                    copyForUpdate.setUsername(passwordEntry.getUsername());
                    copyForUpdate.setDecryptedPassword(passwordEntry.getDecryptedPassword());
                    copyForUpdate.setNotes(passwordEntry.getNotes());
                    copyForUpdate.setHttpsOnly(passwordEntry.isHttpsOnly());
                    copyForUpdate.setModifiedTime(passwordEntry.getModifiedTime());
                    passwordEntry = copyForUpdate;
                    j = j2;
                }
            }
            if (r7) {
                applicationContext = PasswordManagerActivity.this.getApplicationContext();
                ly0Var = new ly0(0, passwordEntry);
            } else {
                long id = passwordEntry.getId();
                applicationContext = PasswordManagerActivity.this.getApplicationContext();
                if (id <= 0) {
                    passwordEntry.setId(((Long) rz0.m9034(applicationContext, -1L, new ly0(1, passwordEntry))).longValue());
                    return passwordEntry;
                }
                ly0Var = new ly0(0, passwordEntry);
            }
            return passwordEntry;
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            MaterialEditText materialEditText;
            if (PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                return;
            }
            if (th instanceof PasswordCredentialChangedException) {
                PasswordManagerActivity.this.handleCredentialChangedAction(r8);
            } else if (!(th instanceof PasswordDuplicateCredentialException) || (materialEditText = r9) == null) {
                super.onError2(th);
            } else {
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                passwordManagerActivity.setPasswordFieldError(materialEditText, passwordManagerActivity.getString(R.string.record_already_exists));
            }
        }

        @Override // i.bb1
        public void onSuccess2(PasswordEntry passwordEntry) {
            r8.dismiss();
            PasswordManagerActivity.this.markCredentialsChanged();
            PasswordManagerActivity.this.dataReloadRequired = true;
            if (PasswordManagerActivity.this.isAuthenticatedAndResumed()) {
                PasswordManagerActivity.this.dismissCredentialBoundDialogs();
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(R.string.success_action), 1);
                PasswordManagerActivity.this.reloadDataIfRequired(false);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$16 */
    /* loaded from: classes.dex */
    public class AnonymousClass16 extends bb1 {
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ long val$expectedMutationGeneration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass16(c01 c01Var, long j, mi1 mi1Var) {
            super(c01Var);
            r3 = j;
            r5 = mi1Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            return null;
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            if (PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                return;
            }
            if (th instanceof PasswordCredentialChangedException) {
                PasswordManagerActivity.this.handleCredentialChangedAction(r5);
            } else {
                super.onError2(th);
            }
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            r5.dismiss();
            PasswordManagerActivity.this.markCredentialsChanged();
            PasswordManagerActivity.this.dataReloadRequired = true;
            if (PasswordManagerActivity.this.isAuthenticatedAndResumed()) {
                PasswordManagerActivity.this.dismissCredentialBoundDialogs();
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(R.string.success_action), 1);
                PasswordManagerActivity.this.reloadDataIfRequired(false);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$17 */
    /* loaded from: classes.dex */
    public class AnonymousClass17 extends bb1 {
        final /* synthetic */ long val$expectedMutationGeneration;
        final /* synthetic */ List val$targets;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass17(c01 c01Var, List list, long j) {
            super(c01Var);
            r3 = list;
            r4 = j;
        }

        @Override // i.xg0
        public Void doInBackground() {
            ArrayList arrayList = new ArrayList(r3.size());
            Iterator it = r3.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((PasswordEntry) it.next()).getId()));
            }
            if (((Integer) rz0.m9034(PasswordManagerActivity.this.getApplicationContext(), r4, new z80(arrayList, 19))).intValue() == arrayList.size()) {
                return null;
            }
            throw new PasswordCredentialChangedException();
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            if (PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                return;
            }
            if (th instanceof PasswordCredentialChangedException) {
                PasswordManagerActivity.this.handleCredentialChangedAction(null);
            } else {
                super.onError2(th);
            }
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            PasswordManagerActivity.this.markCredentialsChanged();
            PasswordManagerActivity.this.dataReloadRequired = true;
            if (PasswordManagerActivity.this.isAuthenticatedAndResumed()) {
                PasswordManagerActivity.this.dismissCredentialBoundDialogs();
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(R.string.success_action), 1);
                PasswordManagerActivity.this.reloadDataIfRequired(false);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$18 */
    /* loaded from: classes.dex */
    public class AnonymousClass18 extends kr0 {
        private boolean encrypted;
        final /* synthetic */ String val$filePath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass18(Activity activity, String str) {
            super(activity);
            r3 = str;
        }

        @Override // i.xg0
        public Void doInBackground() {
            InputStream requirePasswordTransferInput = PasswordManagerActivity.requirePasswordTransferInput(PasswordManagerActivity.this.getApplicationContext(), PasswordManagerActivity.requireReadablePasswordTransferFile(PasswordManagerActivity.this.getApplicationContext(), r3));
            try {
                byte[] bArr = jc.f7688;
                byte[] bArr2 = new byte[8];
                jc.m6235(requirePasswordTransferInput, bArr2);
                this.encrypted = Arrays.equals(bArr2, bArr);
                if (requirePasswordTransferInput == null) {
                    return null;
                }
                requirePasswordTransferInput.close();
                return null;
            } catch (Throwable th) {
                if (requirePasswordTransferInput != null) {
                    try {
                        requirePasswordTransferInput.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // i.kr0, i.xg0
        public void onCleanup() {
            super.onCleanup();
            PasswordManagerActivity.this.finishTransferOperation();
        }

        @Override // i.kr0, i.xg0
        public void onError(Throwable th) {
            if (!PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                super.onError(th);
            }
            PasswordManagerActivity.this.clearPendingFileAction();
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r2) {
            super.onPostExecute(r2);
            PasswordManagerActivity.this.finishTransferOperation();
            if (PasswordManagerActivity.this.pendingFileAction == 1 && PasswordManagerActivity.this.isAuthenticatedAndResumed()) {
                boolean z = this.encrypted;
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                String str = r3;
                if (z) {
                    passwordManagerActivity.showImportPasswordDialog(str);
                } else {
                    passwordManagerActivity.importPasswords(str, false, null);
                }
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$19 */
    /* loaded from: classes.dex */
    public class AnonymousClass19 extends kr0 {
        private boolean retryWithPassword;
        private int skippedRecords;
        final /* synthetic */ boolean val$encrypted;
        final /* synthetic */ String val$filePath;
        final /* synthetic */ char[] val$password;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass19(Activity activity, String str, boolean z, char[] cArr) {
            super(activity);
            r3 = str;
            r4 = z;
            r5 = cArr;
        }

        @Override // i.xg0
        public Void doInBackground() {
            InputStream inputStream;
            List<PasswordTsvCodec.Record> list;
            try {
                lx0 requireReadablePasswordTransferFile = PasswordManagerActivity.requireReadablePasswordTransferFile(PasswordManagerActivity.this.getApplicationContext(), r3);
                int i2 = R.string.pm_encrypted_file_auth_failed;
                try {
                    InputStream requirePasswordTransferInput = PasswordManagerActivity.requirePasswordTransferInput(PasswordManagerActivity.this.getApplicationContext(), requireReadablePasswordTransferFile);
                    try {
                        if (r4) {
                            inputStream = jc.m6238(new PasswordTsvCodec.BoundedInputStream(requirePasswordTransferInput, jc.f7689 + PasswordCredentialLimits.MAX_TRANSFER_BYTES), r5);
                            if (inputStream == null) {
                                throw new IOException(PasswordManagerActivity.this.getString(R.string.pm_encrypted_file_auth_failed));
                            }
                        } else {
                            inputStream = requirePasswordTransferInput;
                        }
                        try {
                            if (r4) {
                                list = PasswordJsonCodec.read(inputStream);
                            } else {
                                PasswordCsvCodec.Result readPlaintext = PasswordCsvCodec.readPlaintext(inputStream);
                                List<PasswordTsvCodec.Record> list2 = readPlaintext.records;
                                this.skippedRecords = readPlaintext.skipped;
                                list = list2;
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (requirePasswordTransferInput != null) {
                                requirePasswordTransferInput.close();
                            }
                            if (list.isEmpty()) {
                                throw new IOException(PasswordManagerActivity.this.getString(R.string.no_records_found));
                            }
                            PasswordManagerActivity.wipePassword(r5);
                            return null;
                        } finally {
                        }
                    } catch (Throwable th) {
                        if (requirePasswordTransferInput != null) {
                            try {
                                requirePasswordTransferInput.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                    if (!r4) {
                        i2 = R.string.pm_invalid_tsv;
                    }
                    throw new IOException(passwordManagerActivity.getString(i2), e);
                }
            } catch (Throwable th3) {
                PasswordManagerActivity.wipePassword(r5);
                throw th3;
            }
        }

        @Override // i.kr0, i.xg0
        public void onCleanup() {
            super.onCleanup();
            PasswordManagerActivity.this.finishTransferOperation();
            if (!this.retryWithPassword || PasswordManagerActivity.this.pendingFileAction != 1) {
                if (PasswordManagerActivity.this.pendingFileAction == 1) {
                    PasswordManagerActivity.this.clearPendingFileAction();
                    return;
                }
                return;
            }
            boolean isAuthenticatedAndResumed = PasswordManagerActivity.this.isAuthenticatedAndResumed();
            PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
            if (isAuthenticatedAndResumed) {
                passwordManagerActivity.showImportPasswordDialog(r3);
            } else {
                if (passwordManagerActivity.isFinishing()) {
                    return;
                }
                PasswordManagerActivity.this.pendingFilePath = r3;
            }
        }

        @Override // i.kr0, i.xg0
        public void onError(Throwable th) {
            boolean handlePasswordManagerStorageFailure = PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th);
            this.retryWithPassword = r4 && !handlePasswordManagerStorageFailure;
            if (handlePasswordManagerStorageFailure) {
                return;
            }
            super.onError(th);
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r4) {
            super.onPostExecute(r4);
            PasswordManagerActivity.this.finishTransferOperation();
            PasswordManagerActivity.this.clearPendingFileAction();
            PasswordManagerActivity.this.dataReloadRequired = true;
            PasswordManagerActivity.this.markCredentialsChanged();
            if (PasswordManagerActivity.this.isAuthenticatedAndResumed()) {
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                int i2 = this.skippedRecords;
                d43.m4244(passwordManagerActivity, i2 > 0 ? passwordManagerActivity.getString(R.string.pm_import_skipped, Integer.valueOf(i2)) : passwordManagerActivity.getString(R.string.success_action), 1);
                PasswordManagerActivity.this.reloadDataIfRequired(false);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends rh {
        final /* synthetic */ int val$attemptGeneration;
        final /* synthetic */ Runnable val$onSuccess;

        public AnonymousClass2(int i2, Runnable runnable) {
            r2 = i2;
            r3 = runnable;
        }

        @Override // i.rh
        public void onAuthenticationError(int i2, CharSequence charSequence) {
            if (PasswordManagerActivity.this.isCurrentAuthenticationAttempt(r2)) {
                PasswordManagerActivity.this.activeBiometricPrompt = null;
                if (PasswordManagerActivity.shouldShowBiometricErrorBeforePin(i2)) {
                    d43.m4315(PasswordManagerActivity.this, charSequence.toString(), 1);
                }
                PasswordManagerActivity.this.showPinDialog(r3);
            }
        }

        @Override // i.rh
        public void onAuthenticationFailed() {
        }

        @Override // i.rh
        public void onAuthenticationSucceeded(sh shVar) {
            if (PasswordManagerActivity.this.isCurrentAuthenticationAttempt(r2)) {
                PasswordManagerActivity.this.activeBiometricPrompt = null;
                r3.run();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$20 */
    /* loaded from: classes.dex */
    public class AnonymousClass20 extends kr0 {
        private String outputPath;
        final /* synthetic */ String val$directoryPath;
        final /* synthetic */ boolean val$encrypted;
        final /* synthetic */ char[] val$password;
        final /* synthetic */ long[] val$selectedIds;
        final /* synthetic */ String val$suggestedName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass20(Activity activity, String str, long[] jArr, String str2, boolean z, char[] cArr) {
            super(activity);
            r3 = str;
            r4 = jArr;
            r5 = str2;
            r6 = z;
            r7 = cArr;
        }

        @Override // i.xg0
        public Void doInBackground() {
            try {
                lx0 lx0Var = new lx0(r3);
                if (!lx0Var.m7023() || !lx0Var.m7005()) {
                    throw new IOException(PasswordManagerActivity.this.getString(R.string.invalid_path));
                }
                try {
                    List loadPasswordExportRecords = PasswordManagerActivity.loadPasswordExportRecords(PasswordManagerActivity.this.getApplicationContext(), r4);
                    if (loadPasswordExportRecords.isEmpty()) {
                        throw new IOException(PasswordManagerActivity.this.getString(R.string.nothing_to_export));
                    }
                    lx0 lx0Var2 = new lx0(r5, lx0Var);
                    if (lx0Var2.m7014()) {
                        throw new IOException(PasswordManagerActivity.this.getString(R.string.file_exists));
                    }
                    try {
                        FileOutputStream m7025 = lx0Var2.m7025(null);
                        if (m7025 == null) {
                            throw new IOException(PasswordManagerActivity.this.getString(R.string.invalid_path));
                        }
                        try {
                            if (r6) {
                                ic m6232 = jc.m6232(m7025, r7);
                                if (m6232 == null) {
                                    throw new IOException(PasswordManagerActivity.this.getString(R.string.pm_encryption_error));
                                }
                                try {
                                    PasswordJsonCodec.write(m6232, loadPasswordExportRecords);
                                    m6232.close();
                                } finally {
                                }
                            } else {
                                PasswordTsvCodec.write(m7025, loadPasswordExportRecords);
                            }
                            m7025.close();
                            this.outputPath = lx0Var2.f9191.getAbsolutePath();
                            return null;
                        } catch (Throwable th) {
                            try {
                                m7025.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Error | Exception e) {
                        throw PasswordManagerActivity.cleanupFailedPasswordExport(lx0Var2, e, PasswordManagerActivity.this.getString(R.string.pm_incomplete_export_delete_failed));
                    }
                } catch (PasswordCredentialChangedException e2) {
                    throw new IOException(PasswordManagerActivity.this.getString(R.string.pm_export_selection_changed), e2);
                }
            } finally {
                PasswordManagerActivity.wipePassword(r7);
            }
        }

        @Override // i.kr0, i.xg0
        public void onCleanup() {
            super.onCleanup();
            PasswordManagerActivity.this.finishTransferOperation();
        }

        @Override // i.kr0, i.xg0
        public void onError(Throwable th) {
            if (!PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                super.onError(th);
            }
            PasswordManagerActivity.this.clearPendingFileAction();
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r4) {
            super.onPostExecute(r4);
            PasswordManagerActivity.this.finishTransferOperation();
            PasswordManagerActivity.this.clearPendingFileAction();
            boolean isEmpty = TextUtils.isEmpty(this.outputPath);
            PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
            d43.m4244(passwordManagerActivity, isEmpty ? passwordManagerActivity.getString(R.string.pm_export_completed) : passwordManagerActivity.getBoldString(R.string.export_file_success, this.outputPath), 1);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$21 */
    /* loaded from: classes.dex */
    public class AnonymousClass21 extends bb1 {
        final /* synthetic */ PasswordEntry val$entry;
        final /* synthetic */ long val$expectedMutationGeneration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass21(c01 c01Var, PasswordEntry passwordEntry, long j) {
            super(c01Var);
            r3 = passwordEntry;
            r4 = j;
        }

        @Override // i.xg0
        public String doInBackground() {
            if (!r3.hasStoredPassword()) {
                return "";
            }
            if (r3.hasDecryptedPassword()) {
                return r3.getDecryptedPassword();
            }
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(String str) {
            if (PasswordManagerActivity.this.requireAuthenticatedSession() && PasswordManagerActivity.this.requireCredentialGeneration(r4, null)) {
                PasswordManagerActivity.this.showPasswordDetailsDialog(r3, str, r4);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$22 */
    /* loaded from: classes.dex */
    public class AnonymousClass22 extends bb1 {
        final /* synthetic */ PasswordEntry val$entry;
        final /* synthetic */ long val$expectedMutationGeneration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass22(c01 c01Var, PasswordEntry passwordEntry, long j) {
            super(c01Var);
            r3 = passwordEntry;
            r4 = j;
        }

        @Override // i.xg0
        public String doInBackground() {
            if (r3.hasDecryptedPassword()) {
                return r3.getDecryptedPassword();
            }
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(String str) {
            if (PasswordManagerActivity.this.requireAuthenticatedSession() && PasswordManagerActivity.this.requireCredentialGeneration(r4, null)) {
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                if (str != null) {
                    passwordManagerActivity.copySensitivePasswordToClipboard(str);
                } else {
                    d43.m4315(passwordManagerActivity, passwordManagerActivity.getString(R.string.pm_decryption_error), 1);
                }
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends bb1 {
        final /* synthetic */ mi1 val$d;
        final /* synthetic */ MaterialEditText val$inputPin;
        final /* synthetic */ Runnable val$onSuccess;
        final /* synthetic */ String val$pin;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(c01 c01Var, String str, mi1 mi1Var, Runnable runnable, MaterialEditText materialEditText) {
            super(c01Var);
            r3 = str;
            r4 = mi1Var;
            r5 = runnable;
            r6 = materialEditText;
        }

        @Override // i.xg0
        public Boolean doInBackground() {
            return Boolean.valueOf(PasswordManagerAuth.verifyPin(PasswordManagerActivity.this.getApplicationContext(), r3));
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            if (PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                return;
            }
            super.onError2(th);
        }

        @Override // i.bb1
        public void onSuccess2(Boolean bool) {
            if (Boolean.TRUE.equals(bool)) {
                r4.dismiss();
                r5.run();
                return;
            }
            long remainingLockoutMs = PasswordManagerAuth.getRemainingLockoutMs(PasswordManagerActivity.this);
            r6.setText("");
            MaterialEditText materialEditText = r6;
            PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
            materialEditText.setError(remainingLockoutMs > 0 ? passwordManagerActivity.getString(R.string.pm_too_many_attempts, Integer.valueOf((int) Math.ceil(remainingLockoutMs / 1000.0d))) : passwordManagerActivity.getString(R.string.pm_wrong_pin));
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 extends bb1 {
        final /* synthetic */ boolean val$biometricAvailable;
        final /* synthetic */ String val$currentPin;
        final /* synthetic */ mi1 val$d;
        final /* synthetic */ int val$dialogAuthenticationGeneration;
        final /* synthetic */ MaterialEditText val$inputPin;
        final /* synthetic */ MaterialEditText val$inputPinConfirm;
        final /* synthetic */ AtomicReference val$pinChangeAuthorization;
        final /* synthetic */ TextView val$subtitle;
        final /* synthetic */ ESwitch val$switchBiometric;
        final /* synthetic */ TextView val$title;
        final /* synthetic */ AtomicBoolean val$verifyCurrentPin;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(c01 c01Var, String str, mi1 mi1Var, int i2, AtomicReference atomicReference, AtomicBoolean atomicBoolean, TextView textView, TextView textView2, MaterialEditText materialEditText, MaterialEditText materialEditText2, ESwitch eSwitch, boolean z) {
            super(c01Var);
            r3 = str;
            r4 = mi1Var;
            r5 = i2;
            r6 = atomicReference;
            r7 = atomicBoolean;
            r8 = textView;
            r9 = textView2;
            r10 = materialEditText;
            r11 = materialEditText2;
            r12 = eSwitch;
            r13 = z;
        }

        @Override // i.xg0
        public PasswordManagerAuth.PinChangeAuthorization doInBackground() {
            return PasswordManagerAuth.verifyPinForChange(PasswordManagerActivity.this.getApplicationContext(), r3);
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            if (PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                return;
            }
            super.onError2(th);
        }

        @Override // i.bb1
        public void onSuccess2(PasswordManagerAuth.PinChangeAuthorization pinChangeAuthorization) {
            if (r4.isShowing() && PasswordManagerActivity.this.authenticationAttemptGeneration.get() == r5) {
                if (pinChangeAuthorization != null) {
                    r6.set(pinChangeAuthorization);
                    r7.set(false);
                    PasswordManagerActivity.this.updatePinSetupOrChangeDialogUi(true, false, r8, r9, r10, r11, r12, r13);
                } else {
                    long remainingLockoutMs = PasswordManagerAuth.getRemainingLockoutMs(PasswordManagerActivity.this);
                    r10.setText("");
                    MaterialEditText materialEditText = r10;
                    PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                    materialEditText.setError(remainingLockoutMs > 0 ? passwordManagerActivity.getString(R.string.pm_too_many_attempts, Integer.valueOf((int) Math.ceil(remainingLockoutMs / 1000.0d))) : passwordManagerActivity.getString(R.string.pm_wrong_pin));
                }
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 extends bb1 {
        final /* synthetic */ mi1 val$d;
        final /* synthetic */ int val$dialogAuthenticationGeneration;
        final /* synthetic */ boolean val$enableBiometric;
        final /* synthetic */ boolean val$isChange;
        final /* synthetic */ Runnable val$onSuccess;
        final /* synthetic */ String val$pin;
        final /* synthetic */ AtomicReference val$pinChangeAuthorization;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(c01 c01Var, boolean z, AtomicReference atomicReference, String str, boolean z2, mi1 mi1Var, int i2, Runnable runnable) {
            super(c01Var);
            r3 = z;
            r4 = atomicReference;
            r5 = str;
            r6 = z2;
            r7 = mi1Var;
            r8 = i2;
            r9 = runnable;
        }

        @Override // i.xg0
        public Void doInBackground() {
            if (!r3) {
                PasswordManagerAuth.setInitialPinAndBiometric(PasswordManagerActivity.this.getApplicationContext(), r5, r6);
                return null;
            }
            PasswordManagerAuth.PinChangeAuthorization pinChangeAuthorization = (PasswordManagerAuth.PinChangeAuthorization) r4.get();
            if (pinChangeAuthorization == null) {
                throw new PasswordAuthenticationChangedException();
            }
            PasswordManagerAuth.changePinAndBiometric(PasswordManagerActivity.this.getApplicationContext(), r5, r6, pinChangeAuthorization);
            return null;
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            if (!(th instanceof PasswordAuthenticationChangedException)) {
                if (PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                    return;
                }
                super.onError2(th);
            } else if (r7.isShowing() && PasswordManagerActivity.this.authenticationAttemptGeneration.get() == r8) {
                r7.dismiss();
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                d43.m4315(passwordManagerActivity, passwordManagerActivity.getString(R.string.pm_authentication_changed_retry), 1);
                boolean z = r3;
                PasswordManagerActivity passwordManagerActivity2 = PasswordManagerActivity.this;
                if (z) {
                    passwordManagerActivity2.expireAuthenticatedSession(true);
                } else if (passwordManagerActivity2.isCurrentAuthenticationAttempt(r8)) {
                    PasswordManagerActivity.this.authenticate(r9);
                }
            }
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            if (r7.isShowing() && PasswordManagerActivity.this.authenticationAttemptGeneration.get() == r8) {
                r7.dismiss();
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(r3 ? R.string.pm_pin_changed : R.string.pm_pin_set), 1);
                Runnable runnable = r9;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                try {
                    if (!PasswordManagerAuth.isLockOnPauseEnabled(PasswordManagerActivity.this.getApplicationContext()) || PasswordManagerActivity.this.activityResumed) {
                        PasswordManagerAuth.markAuthenticated();
                        PasswordManagerActivity.this.scheduleAuthenticationExpiry();
                    } else {
                        PasswordManagerAuth.lockNow();
                        PasswordManagerActivity.this.authenticated.set(false);
                        PasswordManagerActivity.this.setAuthenticatedUiVisible(false);
                    }
                } catch (Exception e) {
                    PasswordManagerAuth.lockNow();
                    PasswordManagerActivity.this.authenticated.set(false);
                    PasswordManagerActivity.this.handlePasswordManagerStorageFailure(e);
                }
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$6 */
    /* loaded from: classes.dex */
    public class AnonymousClass6 extends bb1 {
        final /* synthetic */ int val$attemptGeneration;
        final /* synthetic */ Runnable val$onSuccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(c01 c01Var, int i2, Runnable runnable) {
            super(c01Var);
            r3 = i2;
            r4 = runnable;
        }

        @Override // i.xg0
        public Void doInBackground() {
            PasswordDatabase.getInstance(PasswordManagerActivity.this.getApplicationContext()).prepareAuthenticationStorageForSetup();
            return null;
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            if (!PasswordManagerActivity.this.isCurrentAuthenticationAttempt(r3) || !PasswordManagerActivity.this.activityResumed || PasswordManagerActivity.this.isFinishing() || PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                return;
            }
            super.onError2(th);
        }

        @Override // i.bb1
        public void onSuccess2(Void r2) {
            if (PasswordManagerActivity.this.isCurrentAuthenticationAttempt(r3) && PasswordManagerActivity.this.activityResumed && !PasswordManagerActivity.this.isFinishing()) {
                PasswordManagerActivity.this.authenticate(r4);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$7 */
    /* loaded from: classes.dex */
    public class AnonymousClass7 implements SearchView.OnQueryTextListener {
        final /* synthetic */ ESearchView val$searchView;

        public AnonymousClass7(ESearchView eSearchView) {
            r2 = eSearchView;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            if (!r2.isProgrammaticCollapse() && !d43.m4681(str, PasswordManagerActivity.this.lastSearchString)) {
                PasswordManagerActivity.this.lastSearchString = str;
                PasswordManagerActivity.this.adapter.search(PasswordManagerActivity.this.lastSearchString);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            if (!r2.isProgrammaticCollapse() && !d43.m4681(str, PasswordManagerActivity.this.lastSearchString)) {
                PasswordManagerActivity.this.lastSearchString = str;
                PasswordManagerActivity.this.adapter.search(PasswordManagerActivity.this.lastSearchString);
            }
            return true;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$8 */
    /* loaded from: classes.dex */
    public class AnonymousClass8 implements MenuItem.OnActionExpandListener {
        final /* synthetic */ ESearchView val$searchView;

        public AnonymousClass8(ESearchView eSearchView) {
            r2 = eSearchView;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(PasswordManagerActivity.this.lastSearchString)) {
                PasswordManagerActivity.this.lastSearchString = "";
                PasswordManagerActivity.this.adapter.search(PasswordManagerActivity.this.lastSearchString);
            }
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(PasswordManagerActivity.this.lastSearchString)) {
                PasswordManagerActivity.this.lastSearchString = "";
                PasswordManagerActivity.this.adapter.search(PasswordManagerActivity.this.lastSearchString);
            }
            return true;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PasswordManagerActivity$9 */
    /* loaded from: classes.dex */
    public class AnonymousClass9 extends bb1 {
        public AnonymousClass9(c01 c01Var) {
            super(c01Var);
        }

        @Override // i.xg0
        public List<GeneratedPasswordRecovery> doInBackground() {
            return rz0.m8970(PasswordManagerActivity.this.getApplicationContext());
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            if (!PasswordManagerActivity.this.isAuthenticatedAndResumed() || PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                return;
            }
            PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
            d43.m4315(passwordManagerActivity, passwordManagerActivity.getString(R.string.pm_generated_recovery_load_failed), 1);
        }

        @Override // i.bb1
        public void onSuccess2(List<GeneratedPasswordRecovery> list) {
            if (PasswordManagerActivity.this.isAuthenticatedAndResumed() && PasswordManagerActivity.this.requireAuthenticatedSession()) {
                PasswordManagerActivity.this.showGeneratedPasswordRecoveryListDialog(list);
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Api24Impl {
        private Api24Impl() {
        }

        public static PersistableBundle getExtras(ClipDescription clipDescription) {
            return clipDescription.getExtras();
        }

        public static void setExtras(ClipDescription clipDescription, PersistableBundle persistableBundle) {
            clipDescription.setExtras(persistableBundle);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Api28Impl {
        private Api28Impl() {
        }

        public static void clearPrimaryClip(ClipboardManager clipboardManager) {
            clipboardManager.clearPrimaryClip();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class Api29SuperCaller {
        private Api29SuperCaller() {
        }

        public /* synthetic */ Api29SuperCaller(PasswordManagerActivity passwordManagerActivity, int i2) {
            this();
        }

        public void onTopResumedActivityChanged(boolean z) {
            PasswordManagerActivity.super.onTopResumedActivityChanged(z);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Api30Impl {
        private Api30Impl() {
        }

        public static void setStateDescription(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Api31Impl {
        private Api31Impl() {
        }

        public static void setHideOverlayWindows(Activity activity, boolean z) {
            activity.getWindow().setHideOverlayWindows(z);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class CredentialGroupAdapter extends androidx.recyclerview.widget.m {
        private final List<PasswordEntry> entries;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class ViewHolder extends androidx.recyclerview.widget.y {
            ImageView btnMore;
            CheckBox checkbox;
            TextView domain;
            TextView passwordPreview;
            TextView username;

            private ViewHolder(View view) {
                super(view);
                this.domain = (TextView) view.findViewById(R.id.domain);
                this.username = (TextView) view.findViewById(R.id.username);
                this.passwordPreview = (TextView) view.findViewById(R.id.password_preview);
                this.checkbox = (CheckBox) view.findViewById(R.id.checkbox);
                this.btnMore = (ImageView) view.findViewById(R.id.btn_more);
                final int i2 = 0;
                view.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.v0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ PasswordManagerActivity.CredentialGroupAdapter.ViewHolder f209;

                    {
                        this.f209 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i3 = i2;
                        PasswordManagerActivity.CredentialGroupAdapter.ViewHolder viewHolder = this.f209;
                        if (i3 != 0) {
                            viewHolder.lambda$new$1(view2);
                        } else {
                            viewHolder.lambda$new$0(view2);
                        }
                    }
                });
                PasswordManagerActivity.protectSensitiveAction(view);
                final int i3 = 1;
                this.btnMore.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.v0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ PasswordManagerActivity.CredentialGroupAdapter.ViewHolder f209;

                    {
                        this.f209 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i32 = i3;
                        PasswordManagerActivity.CredentialGroupAdapter.ViewHolder viewHolder = this.f209;
                        if (i32 != 0) {
                            viewHolder.lambda$new$1(view2);
                        } else {
                            viewHolder.lambda$new$0(view2);
                        }
                    }
                });
                PasswordManagerActivity.protectSensitiveAction(this.btnMore);
            }

            public /* synthetic */ ViewHolder(CredentialGroupAdapter credentialGroupAdapter, View view, int i2) {
                this(view);
            }

            public /* synthetic */ void lambda$new$0(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    PasswordManagerActivity.this.showPasswordDetails((PasswordEntry) CredentialGroupAdapter.this.entries.get(adapterPosition));
                }
            }

            public /* synthetic */ void lambda$new$1(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    CredentialGroupAdapter credentialGroupAdapter = CredentialGroupAdapter.this;
                    PasswordManagerActivity.this.showItemActionsPopup(view, (PasswordEntry) credentialGroupAdapter.entries.get(adapterPosition));
                }
            }
        }

        private CredentialGroupAdapter(List<PasswordEntry> list) {
            this.entries = list;
            PasswordManagerActivity.sortPasswordGroupEntriesForUi(list);
        }

        public /* synthetic */ CredentialGroupAdapter(PasswordManagerActivity passwordManagerActivity, List list, int i2) {
            this(list);
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return this.entries.size();
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(ViewHolder viewHolder, int i2) {
            PasswordEntry passwordEntry = this.entries.get(i2);
            viewHolder.domain.setText(d43.m4508(passwordEntry.getDomain()));
            viewHolder.username.setText(passwordEntry.getUsername());
            boolean hasStoredPassword = passwordEntry.hasStoredPassword();
            viewHolder.passwordPreview.setVisibility(hasStoredPassword ? 0 : 8);
            viewHolder.passwordPreview.setContentDescription(hasStoredPassword ? PasswordManagerActivity.this.getString(R.string.pm_password_available) : null);
            if (hasStoredPassword) {
                viewHolder.passwordPreview.setText(R.string.pm_masked_password);
            }
            viewHolder.btnMore.setContentDescription(PasswordManagerActivity.this.getString(R.string.pm_options_for, PasswordManagerActivity.this.credentialActionTarget(passwordEntry)));
            viewHolder.checkbox.setVisibility(8);
            viewHolder.btnMore.setVisibility(0);
            viewHolder.itemView.setSelected(false);
            viewHolder.itemView.setActivated(false);
            if (Build.VERSION.SDK_INT >= 30) {
                Api30Impl.setStateDescription(viewHolder.itemView, null);
            }
        }

        @Override // androidx.recyclerview.widget.m
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            return new ViewHolder(this, PasswordManagerActivity.this.getLayoutInflater().inflate(R.layout.row_password_item, viewGroup, false), 0);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public final class CredentialGroupBottomSheet extends i.r {
        private final List<PasswordEntry> entries;
        private final String host;

        public /* synthetic */ CredentialGroupBottomSheet(PasswordManagerActivity passwordManagerActivity, String str, ArrayList arrayList) {
            this(str, (List<PasswordEntry>) arrayList);
        }

        private CredentialGroupBottomSheet(String str, List<PasswordEntry> list) {
            this.host = str;
            this.entries = list;
        }

        public /* synthetic */ void lambda$onSheetViewCreated$0(View view) {
            dismiss();
        }

        @Override // i.r
        public void configureSheet(i.p pVar) {
            pVar.f11426 = true;
            pVar.f11425 = true;
        }

        @Override // i.r
        public View onCreateSheetView(i.q qVar, LayoutInflater layoutInflater, ViewGroup viewGroup) {
            return layoutInflater.inflate(R.layout.bottom_sheet_password_credential_group, viewGroup, false);
        }

        @Override // i.r
        public void onDismiss(DialogInterface dialogInterface) {
            Dialog dialog = getDialog();
            if (dialog != null) {
                PasswordManagerActivity.this.operationalDialogs.remove(dialog);
                PasswordManagerActivity.this.credentialBoundDialogs.remove(dialog);
            }
            super.onDismiss(dialogInterface);
        }

        @Override // i.r
        public void onSheetShown(i.q qVar, BottomSheetDialog bottomSheetDialog) {
            FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
            if (frameLayout != null) {
                BottomSheetBehavior.from(frameLayout).setSkipCollapsed(true);
            }
            PasswordManagerActivity.this.trackCredentialBoundDialog(bottomSheetDialog);
        }

        @Override // i.r
        public void onSheetViewCreated(i.q qVar, View view) {
            View findViewById = view.findViewById(R.id.password_group_sheet_header);
            View findViewById2 = view.findViewById(R.id.password_group_sheet_toolbar);
            TextView textView = (TextView) view.findViewById(R.id.password_group_sheet_title);
            TextView textView2 = (TextView) view.findViewById(R.id.password_group_sheet_subtitle);
            ImageView imageView = (ImageView) view.findViewById(R.id.password_group_sheet_close);
            applyStandardSheetChrome(findViewById, findViewById2, textView, new View[]{imageView}, view.findViewById(R.id.password_group_sheet_content), null, new View[0]);
            textView.setText(this.host);
            textView2.setText(getString(R.string.pm_multiple_credentials, Integer.valueOf(this.entries.size())));
            textView2.setTextColor(getSheetColors().f9279);
            imageView.setOnClickListener(new c(this, 2));
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.password_group_sheet_list);
            recyclerView.setLayoutManager(new LinearLayoutManager());
            recyclerView.setAdapter(new CredentialGroupAdapter(PasswordManagerActivity.this, this.entries, 0));
            recyclerView.setItemAnimator(null);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setOverScrollMode(1);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class LoadData extends xg0 {
        private long credentialGenerationAtStart;
        private Throwable error;
        private final boolean forceReload;

        public /* synthetic */ LoadData(int i2, PasswordManagerActivity passwordManagerActivity, boolean z) {
            this(z);
        }

        private LoadData(boolean z) {
            this.forceReload = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0014 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000a, B:8:0x000e, B:10:0x0014, B:12:0x0021), top: B:1:0x0000 }] */
        /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
        @Override // i.xg0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public List<PasswordEntry> doInBackground() {
            List<PasswordEntry> list;
            try {
                if (!this.forceReload) {
                    oz0 oz0Var = rz0.f13245;
                    if (oz0Var.f11417 && !oz0Var.f11414) {
                        list = oz0Var.f11416;
                        if (list == null) {
                            return list;
                        }
                        List<PasswordEntry> m9041 = rz0.m9041(PasswordManagerActivity.this.getApplicationContext(), true);
                        return m9041 == null ? Collections.EMPTY_LIST : m9041;
                    }
                }
                list = null;
                if (list == null) {
                }
            } catch (Exception e) {
                this.error = e;
                return new ArrayList(0);
            }
        }

        @Override // i.xg0
        public void onPostExecute(List<PasswordEntry> list) {
            PasswordManagerActivity.this.dataLoading = false;
            PasswordManagerActivity.this.updateLoadingUi();
            if (!PasswordManagerActivity.this.requireAuthenticatedSession()) {
                PasswordManagerActivity.this.dataReloadRequired = true;
                return;
            }
            Throwable th = this.error;
            if (th == null || !PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                Throwable th2 = this.error;
                if (th2 != null) {
                    d43.m4315(PasswordManagerActivity.this, th2.getMessage(), 1);
                }
                PasswordManagerActivity.this.adapter.replace(list);
                PasswordManagerActivity.this.dataLoadedForSession = true;
                long j = rz0.f13245.f11413;
                long j2 = this.credentialGenerationAtStart;
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                if (j == j2) {
                    passwordManagerActivity.displayedCredentialMutationGeneration = j;
                    PasswordManagerActivity.this.dataReloadRequired = false;
                } else {
                    passwordManagerActivity.dataReloadRequired = true;
                }
                if (PasswordManagerActivity.this.reloadDataIfRequired()) {
                    return;
                }
                PasswordManagerActivity.this.continuePendingFileActionIfReady();
            }
        }

        @Override // i.xg0
        public void onPreExecute() {
            this.credentialGenerationAtStart = rz0.f13245.f11413;
            PasswordManagerActivity.this.dataLoading = true;
            PasswordManagerActivity.this.updateLoadingUi();
            MyAppCompatActivity.setVisibility(PasswordManagerActivity.this.noRecord, 8);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class PasswordListAdapter extends androidx.recyclerview.widget.m {
        private final Set<Long> mSelection = new HashSet();
        private final List<PasswordEntry> originalValues;
        private final List<PasswordRow> values;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class PasswordRow {
            private final List<PasswordEntry> entries;
            private final String host;

            private PasswordRow(String str) {
                this.entries = new ArrayList();
                this.host = str;
            }

            public /* synthetic */ PasswordRow(PasswordListAdapter passwordListAdapter, String str, int i2) {
                this(str);
            }

            public PasswordEntry firstEntry() {
                return this.entries.get(0);
            }

            public boolean isGroup() {
                return this.entries.size() > 1;
            }

            public boolean isSelected(Set<Long> set) {
                if (this.entries.isEmpty()) {
                    return false;
                }
                Iterator<PasswordEntry> it = this.entries.iterator();
                while (it.hasNext()) {
                    if (!set.contains(Long.valueOf(it.next().getId()))) {
                        return false;
                    }
                }
                return true;
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class ViewHolder extends androidx.recyclerview.widget.y {
            ImageView btnMore;
            CheckBox checkbox;
            TextView domain;
            TextView passwordPreview;
            TextView username;

            public ViewHolder(View view) {
                super(view);
                this.domain = (TextView) view.findViewById(R.id.domain);
                this.username = (TextView) view.findViewById(R.id.username);
                this.passwordPreview = (TextView) view.findViewById(R.id.password_preview);
                this.checkbox = (CheckBox) view.findViewById(R.id.checkbox);
                this.btnMore = (ImageView) view.findViewById(R.id.btn_more);
                final int i2 = 0;
                view.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.w0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ PasswordManagerActivity.PasswordListAdapter.ViewHolder f217;

                    {
                        this.f217 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i3 = i2;
                        PasswordManagerActivity.PasswordListAdapter.ViewHolder viewHolder = this.f217;
                        if (i3 != 0) {
                            viewHolder.lambda$new$2(view2);
                        } else {
                            viewHolder.lambda$new$0(view2);
                        }
                    }
                });
                PasswordManagerActivity.protectSensitiveAction(view);
                final int i3 = 1;
                view.setOnLongClickListener(new i0(this, 1));
                this.btnMore.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.w0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ PasswordManagerActivity.PasswordListAdapter.ViewHolder f217;

                    {
                        this.f217 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i32 = i3;
                        PasswordManagerActivity.PasswordListAdapter.ViewHolder viewHolder = this.f217;
                        if (i32 != 0) {
                            viewHolder.lambda$new$2(view2);
                        } else {
                            viewHolder.lambda$new$0(view2);
                        }
                    }
                });
                PasswordManagerActivity.protectSensitiveAction(this.btnMore);
            }

            public /* synthetic */ void lambda$new$0(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    PasswordRow passwordRow = (PasswordRow) PasswordListAdapter.this.values.get(adapterPosition);
                    if (!PasswordListAdapter.this.mSelection.isEmpty()) {
                        toggleSelection(passwordRow, adapterPosition);
                        return;
                    }
                    boolean isGroup = passwordRow.isGroup();
                    PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                    if (isGroup) {
                        passwordManagerActivity.showCredentialGroupBottomSheet(passwordRow.host, passwordRow.entries);
                    } else {
                        passwordManagerActivity.showPasswordDetails(passwordRow.firstEntry());
                    }
                }
            }

            public /* synthetic */ boolean lambda$new$1(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition == -1) {
                    return false;
                }
                toggleSelection((PasswordRow) PasswordListAdapter.this.values.get(adapterPosition), adapterPosition);
                return true;
            }

            public /* synthetic */ void lambda$new$2(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    PasswordRow passwordRow = (PasswordRow) PasswordListAdapter.this.values.get(adapterPosition);
                    if (passwordRow.isGroup()) {
                        showGroupItemActionsPopup(view, passwordRow);
                    } else {
                        PasswordManagerActivity.this.showItemActionsPopup(view, passwordRow.firstEntry());
                    }
                }
            }

            public /* synthetic */ boolean lambda$showGroupItemActionsPopup$3(PasswordRow passwordRow, MenuItem menuItem) {
                if (menuItem.getItemId() != 5) {
                    return false;
                }
                if (PasswordManagerActivity.this.requireCurrentCredentialUi()) {
                    PasswordManagerActivity.this.confirmDeletePasswords(new ArrayList(passwordRow.entries), false);
                }
                return true;
            }

            private void showGroupItemActionsPopup(View view, PasswordRow passwordRow) {
                if (PasswordManagerActivity.this.requireAuthenticatedSession() && PasswordManagerActivity.this.requireCurrentCredentialUi()) {
                    PopupMenu popupMenu = new PopupMenu(PasswordManagerActivity.this, view);
                    popupMenu.getMenu().add(0, 5, 0, R.string.action_delete);
                    popupMenu.setOnMenuItemClickListener(new h(1, this, passwordRow));
                    popupMenu.show();
                }
            }

            private void toggleSelection(PasswordRow passwordRow, int i2) {
                boolean isSelected = passwordRow.isSelected(PasswordListAdapter.this.mSelection);
                Iterator it = passwordRow.entries.iterator();
                if (isSelected) {
                    while (it.hasNext()) {
                        PasswordListAdapter.this.mSelection.remove(Long.valueOf(((PasswordEntry) it.next()).getId()));
                    }
                } else {
                    while (it.hasNext()) {
                        PasswordListAdapter.this.mSelection.add(Long.valueOf(((PasswordEntry) it.next()).getId()));
                    }
                }
                PasswordListAdapter.this.notifyItemChanged(i2);
                PasswordManagerActivity.this.toggleMultiSelect();
            }
        }

        public PasswordListAdapter(List<PasswordEntry> list) {
            ArrayList arrayList = new ArrayList();
            this.values = arrayList;
            ArrayList arrayList2 = new ArrayList(list);
            this.originalValues = arrayList2;
            PasswordManagerActivity.sortPasswordEntriesForUi(arrayList2);
            arrayList.addAll(groupCredentialRows(arrayList2));
        }

        private List<PasswordRow> groupCredentialRows(List<PasswordEntry> list) {
            ArrayList arrayList = new ArrayList();
            PasswordRow passwordRow = null;
            for (PasswordEntry passwordEntry : list) {
                if (passwordEntry != null) {
                    String domain = passwordEntry.getDomain();
                    if (passwordRow == null || !passwordRow.host.equals(domain)) {
                        passwordRow = new PasswordRow(this, domain, 0);
                        arrayList.add(passwordRow);
                    }
                    passwordRow.entries.add(passwordEntry);
                }
            }
            return arrayList;
        }

        private void updateEmptyState() {
            boolean isEmpty = this.values.isEmpty();
            if (isEmpty) {
                PasswordManagerActivity.this.noRecord.setText((TextUtils.isEmpty(PasswordManagerActivity.this.lastSearchString) || this.originalValues.isEmpty()) ? R.string.pm_no_passwords : R.string.pm_no_matching_passwords);
            }
            MyAppCompatActivity.setVisibility(PasswordManagerActivity.this.noRecord, isEmpty ? 0 : 8);
        }

        public boolean clearSelection() {
            if (this.mSelection.size() <= 0) {
                return false;
            }
            this.mSelection.clear();
            notifyDataSetChanged();
            PasswordManagerActivity.this.toggleMultiSelect();
            return true;
        }

        public void destroy() {
            this.values.clear();
            this.originalValues.clear();
            this.mSelection.clear();
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return this.values.size();
        }

        public int getItemOriginalCount() {
            return this.originalValues.size();
        }

        public List<PasswordEntry> getOriginalValues() {
            return this.originalValues;
        }

        public List<PasswordEntry> getSelected() {
            ArrayList arrayList = new ArrayList(this.mSelection.size());
            for (PasswordEntry passwordEntry : this.originalValues) {
                if (this.mSelection.contains(Long.valueOf(passwordEntry.getId()))) {
                    arrayList.add(passwordEntry);
                }
            }
            return arrayList;
        }

        public int getSelectedCount() {
            return this.mSelection.size();
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(ViewHolder viewHolder, int i2) {
            PasswordRow passwordRow = this.values.get(i2);
            PasswordEntry firstEntry = passwordRow.firstEntry();
            boolean isSelected = passwordRow.isSelected(this.mSelection);
            boolean isEmpty = this.mSelection.isEmpty();
            String str = null;
            if (passwordRow.isGroup()) {
                viewHolder.domain.setText(d43.m4508(passwordRow.host));
                viewHolder.username.setText(PasswordManagerActivity.this.getString(R.string.pm_multiple_credentials, Integer.valueOf(passwordRow.entries.size())));
                viewHolder.passwordPreview.setVisibility(8);
                viewHolder.passwordPreview.setContentDescription(null);
            } else {
                viewHolder.domain.setText(d43.m4508(firstEntry.getDomain()));
                viewHolder.username.setText(firstEntry.getUsername());
                boolean hasStoredPassword = firstEntry.hasStoredPassword();
                viewHolder.passwordPreview.setVisibility(hasStoredPassword ? 0 : 8);
                viewHolder.passwordPreview.setContentDescription(hasStoredPassword ? PasswordManagerActivity.this.getString(R.string.pm_password_available) : null);
                if (hasStoredPassword) {
                    viewHolder.passwordPreview.setText(R.string.pm_masked_password);
                }
            }
            String credentialActionTarget = passwordRow.isGroup() ? passwordRow.host : PasswordManagerActivity.this.credentialActionTarget(firstEntry);
            ImageView imageView = viewHolder.btnMore;
            boolean isGroup = passwordRow.isGroup();
            PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
            imageView.setContentDescription(isGroup ? passwordManagerActivity.getString(R.string.pm_group_options_for, passwordRow.host, Integer.valueOf(passwordRow.entries.size())) : passwordManagerActivity.getString(R.string.pm_options_for, credentialActionTarget));
            viewHolder.checkbox.setVisibility(!isEmpty ? 0 : 8);
            viewHolder.checkbox.setChecked(isSelected);
            viewHolder.btnMore.setVisibility(isEmpty ? 0 : 8);
            viewHolder.itemView.setSelected(isSelected);
            viewHolder.itemView.setActivated(isSelected);
            if (Build.VERSION.SDK_INT >= 30) {
                View view = viewHolder.itemView;
                if (!isEmpty) {
                    str = PasswordManagerActivity.this.getString(isSelected ? R.string.pm_selected : R.string.pm_not_selected);
                }
                Api30Impl.setStateDescription(view, str);
            }
        }

        @Override // androidx.recyclerview.widget.m
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            return new ViewHolder(PasswordManagerActivity.this.getLayoutInflater().inflate(R.layout.row_password_item, viewGroup, false));
        }

        public void replace(List<PasswordEntry> list) {
            this.originalValues.clear();
            this.mSelection.clear();
            if (list != null && !list.isEmpty()) {
                this.originalValues.addAll(list);
            }
            search(PasswordManagerActivity.this.lastSearchString);
        }

        public void search(String str) {
            List<PasswordRow> list;
            List<PasswordEntry> list2;
            int size = this.values.size();
            this.values.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (TextUtils.isEmpty(str)) {
                list = this.values;
                list2 = this.originalValues;
            } else {
                ArrayList arrayList = new ArrayList();
                for (PasswordEntry passwordEntry : this.originalValues) {
                    if (PasswordManagerActivity.credentialMatchesSearch(passwordEntry, str)) {
                        arrayList.add(passwordEntry);
                    }
                }
                list = this.values;
                list2 = arrayList;
            }
            list.addAll(groupCredentialRows(list2));
            if (!this.values.isEmpty()) {
                notifyItemRangeInserted(0, this.values.size());
            }
            updateEmptyState();
            PasswordManagerActivity.this.toggleMultiSelect();
        }
    }

    public void authenticate(Runnable runnable) {
        if (!PasswordManagerAuth.isPinSetUp(this)) {
            if (PasswordManagerAuth.isStorageInitialized(this)) {
                showSetupOrChangePinDialog(false, runnable);
                return;
            } else {
                verifyFreshAuthenticationStateBeforeSetup(runnable);
                return;
            }
        }
        if (PasswordManagerAuth.isAuthenticationValid(this)) {
            runnable.run();
            return;
        }
        try {
            if (PasswordManagerAuth.isBiometricEnabled(this) && isBiometricAvailable()) {
                showBiometricPrompt(runnable);
            } else {
                showPinDialog(runnable);
            }
        } catch (Exception e) {
            handlePasswordManagerStorageFailure(e);
        }
    }

    private void beginImportAfterAuthentication(String str) {
        if (requireAuthenticatedSession()) {
            if (this.pendingFileAction != 1 || !TextUtils.equals(str, this.pendingFilePath)) {
                clearPendingFileAction();
                d43.m4315(this, getString(R.string.invalid_file), 1);
            } else if (beginTransferOperation()) {
                try {
                    new kr0(this) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.18
                        private boolean encrypted;
                        final /* synthetic */ String val$filePath;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass18(Activity this, String str2) {
                            super(this);
                            r3 = str2;
                        }

                        @Override // i.xg0
                        public Void doInBackground() {
                            InputStream requirePasswordTransferInput = PasswordManagerActivity.requirePasswordTransferInput(PasswordManagerActivity.this.getApplicationContext(), PasswordManagerActivity.requireReadablePasswordTransferFile(PasswordManagerActivity.this.getApplicationContext(), r3));
                            try {
                                byte[] bArr = jc.f7688;
                                byte[] bArr2 = new byte[8];
                                jc.m6235(requirePasswordTransferInput, bArr2);
                                this.encrypted = Arrays.equals(bArr2, bArr);
                                if (requirePasswordTransferInput == null) {
                                    return null;
                                }
                                requirePasswordTransferInput.close();
                                return null;
                            } catch (Throwable th) {
                                if (requirePasswordTransferInput != null) {
                                    try {
                                        requirePasswordTransferInput.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        }

                        @Override // i.kr0, i.xg0
                        public void onCleanup() {
                            super.onCleanup();
                            PasswordManagerActivity.this.finishTransferOperation();
                        }

                        @Override // i.kr0, i.xg0
                        public void onError(Throwable th) {
                            if (!PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                                super.onError(th);
                            }
                            PasswordManagerActivity.this.clearPendingFileAction();
                        }

                        @Override // i.kr0, i.xg0
                        public void onPostExecute(Void r2) {
                            super.onPostExecute(r2);
                            PasswordManagerActivity.this.finishTransferOperation();
                            if (PasswordManagerActivity.this.pendingFileAction == 1 && PasswordManagerActivity.this.isAuthenticatedAndResumed()) {
                                boolean z = this.encrypted;
                                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                                String str2 = r3;
                                if (z) {
                                    passwordManagerActivity.showImportPasswordDialog(str2);
                                } else {
                                    passwordManagerActivity.importPasswords(str2, false, null);
                                }
                            }
                        }
                    }.execute();
                } catch (Error | RuntimeException e) {
                    finishTransferOperation();
                    clearPendingFileAction();
                    throw e;
                }
            }
        }
    }

    private void beginPendingPickerRequest(int i2, int i3, long[] jArr) {
        this.pickerRequestPending = true;
        this.pendingFileAction = i2;
        this.pendingFilePath = null;
        this.pendingExportMode = i3;
        this.pendingExportIds = (long[]) jArr.clone();
        refreshOptionsMenu();
    }

    private boolean beginTransferOperation() {
        if (this.transferOperationBusy) {
            return false;
        }
        this.transferOperationBusy = true;
        updateLoadingUi();
        refreshOptionsMenu();
        return true;
    }

    private void bindPasswordDetailsReadOnly(PasswordEntry passwordEntry, String str, MaterialEditText materialEditText, MaterialEditText materialEditText2, MaterialEditText materialEditText3, MaterialEditText materialEditText4, TextView textView, ImageView imageView) {
        textView.setVisibility(8);
        boolean hasStoredPassword = passwordEntry.hasStoredPassword();
        materialEditText.setText(passwordEntry.getDomain());
        materialEditText.setEnabled(false);
        materialEditText2.setText(passwordEntry.getUsername());
        materialEditText2.setEnabled(false);
        if (hasStoredPassword) {
            materialEditText3.setVisibility(0);
            if (str != null) {
                imageView.setVisibility(0);
                materialEditText3.setText(str);
                setPasswordFieldVisible(materialEditText3, false);
                materialEditText3.setKeyListener(null);
                materialEditText3.setCursorVisible(false);
                materialEditText3.setLongClickable(false);
                materialEditText3.setTextIsSelectable(false);
            } else {
                imageView.setVisibility(8);
                materialEditText3.setText(getString(R.string.pm_masked_password));
                materialEditText3.setEnabled(false);
                refreshPasswordToggleIconIfPresent(materialEditText3);
            }
        } else {
            materialEditText3.setVisibility(8);
            imageView.setVisibility(8);
            materialEditText3.setText("");
        }
        materialEditText4.setText(passwordEntry.getNotes());
        materialEditText4.setEnabled(false);
    }

    public static Throwable cleanupFailedPasswordExport(lx0 lx0Var, Throwable th, String str) {
        if (lx0Var.m7000()) {
            return th;
        }
        return new IOException(f30.m5293(lx0Var.f9191, f30.m5294(str, ": ")), th);
    }

    private void clearAndCollapseCredentialSearch() {
        MenuItem findItem;
        this.lastSearchString = "";
        Toolbar toolbar = this.toolbar;
        if (toolbar == null || (findItem = toolbar.getMenu().findItem(R.id.action_search)) == null || !(findItem.getActionView() instanceof ESearchView)) {
            return;
        }
        ESearchView eSearchView = (ESearchView) findItem.getActionView();
        eSearchView.setProgrammaticCollapse(true);
        try {
            eSearchView.setQuery("", false);
            if (findItem.isActionViewExpanded()) {
                findItem.collapseActionView();
            }
        } finally {
            eSearchView.setProgrammaticCollapse(false);
        }
    }

    private static void clearClipboardNow(ClipboardManager clipboardManager) {
        Api28Impl.clearPrimaryClip(clipboardManager);
    }

    public static void clearExpiredPasswordClipboard(Context context) {
        ClipboardManager clipboardManager;
        if (pendingClipboardOperationId == null || SystemClock.elapsedRealtime() < pendingClipboardExpiresAt || (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) == null) {
            return;
        }
        try {
            if (clearOwnedClipboard(clipboardManager, pendingClipboardOperationId)) {
                pendingClipboardOperationId = null;
                pendingClipboardExpiresAt = 0L;
            }
        } catch (SecurityException unused) {
        }
    }

    public static boolean clearOwnedClipboard(ClipboardManager clipboardManager, String str) {
        ClipDescription primaryClipDescription = clipboardManager.getPrimaryClipDescription();
        if (primaryClipDescription == null) {
            return false;
        }
        if (isOwnedClipboardOperation(primaryClipDescription, str)) {
            clearClipboardNow(clipboardManager);
        }
        return true;
    }

    private void clearPasswordFieldErrors(MaterialEditText... materialEditTextArr) {
        for (MaterialEditText materialEditText : materialEditTextArr) {
            materialEditText.setError(null);
        }
    }

    public void clearPendingFileAction() {
        this.pickerRequestPending = false;
        this.pendingFileAction = 0;
        this.pendingFilePath = null;
        this.pendingExportMode = 0;
        this.pendingExportIds = new long[0];
        updateLoadingUi();
        refreshOptionsMenu();
    }

    private void clearPinFieldErrors(MaterialEditText... materialEditTextArr) {
        for (MaterialEditText materialEditText : materialEditTextArr) {
            materialEditText.setError(null);
        }
    }

    private void configureCredentialFieldCopyAction(final MaterialEditText materialEditText, ImageView imageView, final long j, final mi1 mi1Var) {
        materialEditText.addTextChangedListener(new TextWatcher() { // from class: acr.browser.lightning.activity.PasswordManagerActivity.14
            final /* synthetic */ ImageView val$action;
            final /* synthetic */ MaterialEditText val$input;

            public AnonymousClass14(final MaterialEditText materialEditText2, ImageView imageView2) {
                r2 = materialEditText2;
                r3 = imageView2;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                PasswordManagerActivity.updateCredentialFieldCopyAction(r2, r3);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: i.ru1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordManagerActivity.this.lambda$configureCredentialFieldCopyAction$34(j, mi1Var, materialEditText2, view);
            }
        });
        protectSensitiveAction(imageView2);
        updateCredentialFieldCopyAction(materialEditText2, imageView2);
    }

    private void configureGeneratePasswordButton(TextView textView, MaterialEditText materialEditText) {
        textView.setTextColor(getPasswordDialogActionColor());
        textView.setOnClickListener(new su1(this, materialEditText, 0));
        protectSensitiveAction(textView);
    }

    public void confirmDeletePasswords(List<PasswordEntry> list, boolean z) {
        if (!rejectPasswordMutationIfBlocked() && requireAuthenticatedSession() && requireCurrentCredentialUi()) {
            long j = this.displayedCredentialMutationGeneration;
            ArrayList arrayList = new ArrayList(list.size());
            for (PasswordEntry passwordEntry : list) {
                if (passwordEntry != null) {
                    arrayList.add(passwordEntry);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            mi1 build = new ei1(this).title(R.string.confirm).autoDismiss(true).cancelable(false).content(passwordDeleteConfirmation(arrayList, z)).positiveText(R.string.action_yes).negativeText(R.string.action_cancel).onPositive(new oc0(this, arrayList, j, 4)).build();
            trackCredentialBoundDialog(build);
            build.show();
        }
    }

    private void confirmDiscardGeneratedPasswordRecovery(GeneratedPasswordRecovery generatedPasswordRecovery, mi1 mi1Var) {
        if (requireAuthenticatedSession()) {
            mi1 build = new ei1(this).title(R.string.pm_generated_recovery_discard).content(formatGeneratedPasswordRecovery(generatedPasswordRecovery)).cancelable(false).autoDismiss(false).positiveText(R.string.action_delete).negativeText(R.string.action_cancel).onPositive(new ma1(this, generatedPasswordRecovery, mi1Var, 9)).onNegative(new ao1(14)).build();
            trackGeneratedRecoveryDialog(build);
            build.show();
        }
    }

    public void continuePendingFileActionIfReady() {
        if (!isAuthenticatedAndResumed() || !this.dataLoadedForSession || this.pendingFileAction == 0 || this.transferOperationBusy || TextUtils.isEmpty(this.pendingFilePath)) {
            return;
        }
        String str = this.pendingFilePath;
        int i2 = this.pendingFileAction;
        if (i2 == 1) {
            beginImportAfterAuthentication(str);
        } else if (i2 == 2) {
            if (this.pendingExportMode == 2) {
                showPlaintextExportWarning(str);
            } else {
                showEncryptedExportPasswordDialog(str);
            }
        }
    }

    private static char[] copyCharacters(MaterialEditText materialEditText) {
        Editable text = materialEditText.getText();
        if (text == null || text.length() == 0) {
            return new char[0];
        }
        char[] cArr = new char[text.length()];
        for (int i2 = 0; i2 < text.length(); i2++) {
            cArr[i2] = text.charAt(i2);
        }
        return cArr;
    }

    private void copyGeneratedPasswordRecovery(GeneratedPasswordRecovery generatedPasswordRecovery, mi1 mi1Var) {
        if (requireAuthenticatedSession()) {
            new bb1(mi1Var) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.10
                final /* synthetic */ mi1 val$owner;
                final /* synthetic */ GeneratedPasswordRecovery val$selected;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass10(mi1 mi1Var2, GeneratedPasswordRecovery generatedPasswordRecovery2, mi1 mi1Var22) {
                    super(mi1Var22);
                    r3 = generatedPasswordRecovery2;
                    r4 = mi1Var22;
                }

                @Override // i.xg0
                public GeneratedPasswordRecovery doInBackground() {
                    for (GeneratedPasswordRecovery generatedPasswordRecovery2 : rz0.m8970(PasswordManagerActivity.this.getApplicationContext())) {
                        if (generatedPasswordRecovery2.getId() == r3.getId() && TextUtils.equals(generatedPasswordRecovery2.getBindingId(), r3.getBindingId())) {
                            return generatedPasswordRecovery2;
                        }
                    }
                    throw new PasswordCredentialChangedException();
                }

                @Override // i.bb1
                public void onError2(Throwable th) {
                    if (!PasswordManagerActivity.this.isAuthenticatedAndResumed() || PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                        return;
                    }
                    boolean z = th instanceof PasswordCredentialChangedException;
                    PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                    if (z) {
                        passwordManagerActivity.showGeneratedPasswordRecoveryChanged(r4);
                    } else {
                        d43.m4315(passwordManagerActivity, passwordManagerActivity.getString(R.string.pm_generated_recovery_load_failed), 1);
                    }
                }

                @Override // i.bb1
                public void onSuccess2(GeneratedPasswordRecovery generatedPasswordRecovery2) {
                    if (PasswordManagerActivity.this.isAuthenticatedAndResumed() && PasswordManagerActivity.this.requireAuthenticatedSession() && r4.isShowing()) {
                        PasswordManagerActivity.this.copySensitivePasswordToClipboard(generatedPasswordRecovery2.getPassword());
                    }
                }
            }.execute();
        }
    }

    private void copyPasswordToClipboard(PasswordEntry passwordEntry) {
        if (requireAuthenticatedSession() && requireCurrentCredentialUi()) {
            long j = this.displayedCredentialMutationGeneration;
            if (passwordEntry.hasStoredPassword()) {
                new bb1(this) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.22
                    final /* synthetic */ PasswordEntry val$entry;
                    final /* synthetic */ long val$expectedMutationGeneration;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass22(c01 this, PasswordEntry passwordEntry2, long j2) {
                        super(this);
                        r3 = passwordEntry2;
                        r4 = j2;
                    }

                    @Override // i.xg0
                    public String doInBackground() {
                        if (r3.hasDecryptedPassword()) {
                            return r3.getDecryptedPassword();
                        }
                        return null;
                    }

                    @Override // i.bb1
                    public void onSuccess2(String str) {
                        if (PasswordManagerActivity.this.requireAuthenticatedSession() && PasswordManagerActivity.this.requireCredentialGeneration(r4, null)) {
                            PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                            if (str != null) {
                                passwordManagerActivity.copySensitivePasswordToClipboard(str);
                            } else {
                                d43.m4315(passwordManagerActivity, passwordManagerActivity.getString(R.string.pm_decryption_error), 1);
                            }
                        }
                    }
                }.execute();
            } else {
                d43.m4315(this, getString(R.string.pm_decryption_error), 1);
            }
        }
    }

    public boolean copySensitivePasswordToClipboard(String str) {
        ClipboardManager clipboardManager;
        boolean z = false;
        if (requireAuthenticatedSession() && (clipboardManager = (ClipboardManager) getApplicationContext().getSystemService("clipboard")) != null) {
            String str2 = "CPFROM1DM:" + UUID.randomUUID();
            clipboardManager.setPrimaryClip(createSensitiveClipboardClip("CPFROM1DM", str, str2));
            schedulePasswordClipboardClear(getApplicationContext(), str2);
            z = true;
            if (shouldShowClipboardCopyFeedback()) {
                d43.m4244(this, getString(R.string.pm_copied_to_clipboard), 1);
            }
        }
        return z;
    }

    public static ClipData createSensitiveClipboardClip(CharSequence charSequence, String str, String str2) {
        ClipData newPlainText = ClipData.newPlainText(charSequence, str);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putBoolean(CLIPBOARD_SENSITIVE_KEY, true);
        persistableBundle.putString(CLIPBOARD_OPERATION_KEY, str2);
        Api24Impl.setExtras(newPlainText.getDescription(), persistableBundle);
        return newPlainText;
    }

    public static List<Integer> credentialActionIds(PasswordEntry passwordEntry) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        arrayList.add(2);
        if (!TextUtils.isEmpty(passwordEntry.getUsername())) {
            arrayList.add(3);
        }
        if (passwordEntry.hasStoredPassword()) {
            arrayList.add(4);
        }
        arrayList.add(5);
        return arrayList;
    }

    private CharSequence credentialActionLabel(int i2) {
        int i3;
        if (i2 == 1) {
            i3 = R.string.pm_view_details;
        } else if (i2 == 2) {
            i3 = R.string.action_edit;
        } else if (i2 == 3) {
            i3 = R.string.pm_copy_username;
        } else if (i2 == 4) {
            i3 = R.string.pm_copy_password;
        } else {
            if (i2 != 5) {
                jk.m6316(f30.m5276(i2, "Unknown credential action: "));
                return null;
            }
            i3 = R.string.action_delete;
        }
        return getString(i3);
    }

    public String credentialActionTarget(PasswordEntry passwordEntry) {
        String username = passwordEntry.getUsername();
        String domain = passwordEntry.getDomain();
        return (TextUtils.isEmpty(username) || TextUtils.isEmpty(domain)) ? TextUtils.isEmpty(username) ? !TextUtils.isEmpty(domain) ? domain : getString(R.string.pm_saved_credential) : username : getString(R.string.pm_credential_identity, username, domain);
    }

    private static String credentialGroupKey(PasswordEntry passwordEntry) {
        return credentialGroupKey(passwordEntry.getDomain());
    }

    private static String credentialGroupKey(String str) {
        return PasswordEntryComparator.credentialHostKey(str);
    }

    public static boolean credentialMatchesSearch(PasswordEntry passwordEntry, String str) {
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        String domain = passwordEntry.getDomain();
        String username = passwordEntry.getUsername();
        String notes = passwordEntry.getNotes();
        return (domain != null && domain.toLowerCase(locale).contains(lowerCase)) || (username != null && username.toLowerCase(locale).contains(lowerCase)) || (notes != null && notes.toLowerCase(locale).contains(lowerCase));
    }

    private void deleteAllPasswords() {
        if (!rejectPasswordMutationIfBlocked() && requireAuthenticatedSession() && requireCurrentCredentialUi()) {
            final long j = this.displayedCredentialMutationGeneration;
            mi1 build = new ei1(this).title(R.string.confirm).cancelable(false).content(R.string.pm_delete_all_confirm).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new li1() { // from class: i.ou1
                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    PasswordManagerActivity.this.lambda$deleteAllPasswords$35(j, mi1Var, m30Var);
                }
            }).onNegative(new ao1(12)).autoDismiss(false).build();
            trackCredentialBoundDialog(build);
            build.show();
        }
    }

    private void deleteAllPasswordsConfirmed(mi1 mi1Var, long j) {
        if (!rejectPasswordMutationIfBlocked() && requireAuthenticatedSession() && requireCredentialGeneration(j, mi1Var)) {
            new bb1(mi1Var) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.16
                final /* synthetic */ mi1 val$dialog;
                final /* synthetic */ long val$expectedMutationGeneration;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass16(mi1 mi1Var2, long j2, mi1 mi1Var22) {
                    super(mi1Var22);
                    r3 = j2;
                    r5 = mi1Var22;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    return null;
                }

                @Override // i.bb1
                public void onError2(Throwable th) {
                    if (PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                        return;
                    }
                    if (th instanceof PasswordCredentialChangedException) {
                        PasswordManagerActivity.this.handleCredentialChangedAction(r5);
                    } else {
                        super.onError2(th);
                    }
                }

                @Override // i.bb1
                public void onSuccess2(Void r3) {
                    r5.dismiss();
                    PasswordManagerActivity.this.markCredentialsChanged();
                    PasswordManagerActivity.this.dataReloadRequired = true;
                    if (PasswordManagerActivity.this.isAuthenticatedAndResumed()) {
                        PasswordManagerActivity.this.dismissCredentialBoundDialogs();
                        PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                        d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(R.string.success_action), 1);
                        PasswordManagerActivity.this.reloadDataIfRequired(false);
                    }
                }
            }.execute();
        }
    }

    private void deletePasswords(List<PasswordEntry> list, long j) {
        if (!rejectPasswordMutationIfBlocked() && requireAuthenticatedSession() && requireCredentialGeneration(j, null)) {
            new bb1(this) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.17
                final /* synthetic */ long val$expectedMutationGeneration;
                final /* synthetic */ List val$targets;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass17(c01 this, List list2, long j2) {
                    super(this);
                    r3 = list2;
                    r4 = j2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    ArrayList arrayList = new ArrayList(r3.size());
                    Iterator it = r3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Long.valueOf(((PasswordEntry) it.next()).getId()));
                    }
                    if (((Integer) rz0.m9034(PasswordManagerActivity.this.getApplicationContext(), r4, new z80(arrayList, 19))).intValue() == arrayList.size()) {
                        return null;
                    }
                    throw new PasswordCredentialChangedException();
                }

                @Override // i.bb1
                public void onError2(Throwable th) {
                    if (PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                        return;
                    }
                    if (th instanceof PasswordCredentialChangedException) {
                        PasswordManagerActivity.this.handleCredentialChangedAction(null);
                    } else {
                        super.onError2(th);
                    }
                }

                @Override // i.bb1
                public void onSuccess2(Void r3) {
                    PasswordManagerActivity.this.markCredentialsChanged();
                    PasswordManagerActivity.this.dataReloadRequired = true;
                    if (PasswordManagerActivity.this.isAuthenticatedAndResumed()) {
                        PasswordManagerActivity.this.dismissCredentialBoundDialogs();
                        PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                        d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(R.string.success_action), 1);
                        PasswordManagerActivity.this.reloadDataIfRequired(false);
                    }
                }
            }.execute();
        }
    }

    private void discardGeneratedPasswordRecovery(GeneratedPasswordRecovery generatedPasswordRecovery, mi1 mi1Var, mi1 mi1Var2) {
        if (requireAuthenticatedSession()) {
            new bb1(mi1Var2) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.12
                final /* synthetic */ mi1 val$confirmation;
                final /* synthetic */ mi1 val$details;
                final /* synthetic */ GeneratedPasswordRecovery val$recovery;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass12(mi1 mi1Var22, GeneratedPasswordRecovery generatedPasswordRecovery2, mi1 mi1Var222, mi1 mi1Var3) {
                    super(mi1Var222);
                    r3 = generatedPasswordRecovery2;
                    r4 = mi1Var222;
                    r5 = mi1Var3;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    Context applicationContext = PasswordManagerActivity.this.getApplicationContext();
                    long id = r3.getId();
                    String bindingId = r3.getBindingId();
                    LinkedHashMap linkedHashMap = rz0.O;
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    synchronized (rz0.f13247) {
                        try {
                            PasswordDatabase.getInstance(applicationContext2).discardGeneratedPasswordRecovery(id, bindingId);
                        } catch (PasswordManagerStorageException e) {
                            rz0.m9033(e);
                            throw e;
                        }
                    }
                    return null;
                }

                @Override // i.bb1
                public void onError2(Throwable th) {
                    if (!PasswordManagerActivity.this.isAuthenticatedAndResumed() || PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                        return;
                    }
                    if (!(th instanceof PasswordCredentialChangedException)) {
                        super.onError2(th);
                    } else {
                        r4.dismiss();
                        PasswordManagerActivity.this.showGeneratedPasswordRecoveryChanged(r5);
                    }
                }

                @Override // i.bb1
                public void onSuccess2(Void r3) {
                    r4.dismiss();
                    r5.dismiss();
                    if (PasswordManagerActivity.this.isAuthenticatedAndResumed() && PasswordManagerActivity.this.requireAuthenticatedSession()) {
                        PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                        d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(R.string.success_action), 1);
                        PasswordManagerActivity.this.showGeneratedPasswordRecoveries();
                    }
                }
            }.execute();
        }
    }

    public void dismissCredentialBoundDialogs() {
        Dialog[] dialogArr = (Dialog[]) this.credentialBoundDialogs.toArray(new Dialog[0]);
        this.credentialBoundDialogs.clear();
        for (Dialog dialog : dialogArr) {
            this.operationalDialogs.remove(dialog);
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
        }
    }

    private void dismissOperationalDialogs() {
        Dialog[] dialogArr = (Dialog[]) this.operationalDialogs.toArray(new Dialog[0]);
        this.operationalDialogs.clear();
        this.credentialBoundDialogs.clear();
        for (Dialog dialog : dialogArr) {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
        }
    }

    private void ensureAuthenticatedSession() {
        try {
            if (isFinishing()) {
                return;
            }
            if (this.authenticated.get() && PasswordManagerAuth.isPinSetUp(this) && PasswordManagerAuth.isAuthenticationValid(this)) {
                setAuthenticatedUiVisible(true);
                scheduleAuthenticationExpiry();
                if (reloadDataIfRequired()) {
                    return;
                }
                continuePendingFileActionIfReady();
                return;
            }
            if (this.authenticated.getAndSet(false)) {
                PasswordManagerAuth.lockNow();
                dismissOperationalDialogs();
            }
            setAuthenticatedUiVisible(false);
            requestAuthentication(true);
        } catch (Exception e) {
            handlePasswordManagerStorageFailure(e);
        }
    }

    public void expireAuthenticatedSession(boolean z) {
        this.authenticationHandler.removeCallbacks(this.authenticationExpiryRunnable);
        this.authenticated.set(false);
        PasswordManagerAuth.lockNow();
        dismissOperationalDialogs();
        setAuthenticatedUiVisible(false);
        if (z && this.activityResumed && !isFinishing()) {
            requestAuthentication(true);
        }
    }

    private void exportPasswords(String str, int i2, char[] cArr) {
        int i3;
        char[] cArr2;
        String string;
        if (cArr != null) {
            if (cArr.length > 1024) {
                Arrays.fill(cArr, (char) 0);
                clearPendingFileAction();
                string = getString(R.string.pm_export_password_too_long, Integer.valueOf(Barcode.UPC_E));
                d43.m4315(this, string, 1);
                return;
            }
            if (!Pbkdf2HmacSha256.isWellFormedUtf16(cArr)) {
                Arrays.fill(cArr, (char) 0);
                clearPendingFileAction();
                i3 = R.string.pm_transfer_password_invalid_text;
                string = getString(i3);
                d43.m4315(this, string, 1);
                return;
            }
        }
        if (!requireAuthenticatedSession()) {
            if (cArr != null) {
                Arrays.fill(cArr, (char) 0);
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (cArr != null) {
                if (cArr.length < 12) {
                    Arrays.fill(cArr, (char) 0);
                }
            }
            clearPendingFileAction();
            i3 = R.string.pm_export_password_too_short;
            string = getString(i3);
            d43.m4315(this, string, 1);
            return;
        }
        if (this.pendingFileAction != 2 || this.pendingExportMode != i2 || !TextUtils.equals(str, this.pendingFilePath)) {
            if (cArr != null) {
                Arrays.fill(cArr, (char) 0);
            }
            clearPendingFileAction();
            i3 = R.string.invalid_path;
            string = getString(i3);
            d43.m4315(this, string, 1);
            return;
        }
        boolean z = i2 == 1;
        StringBuilder sb = new StringBuilder("1DM_Passwords_");
        sb.append(d43.f4175.format(new Date()));
        sb.append(z ? "_encrypted.1dmpw" : ".tsv");
        String sb2 = sb.toString();
        long[] jArr = (long[]) this.pendingExportIds.clone();
        if (!beginTransferOperation()) {
            wipePassword(cArr);
            return;
        }
        try {
            cArr2 = cArr;
            try {
                try {
                    new kr0(this) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.20
                        private String outputPath;
                        final /* synthetic */ String val$directoryPath;
                        final /* synthetic */ boolean val$encrypted;
                        final /* synthetic */ char[] val$password;
                        final /* synthetic */ long[] val$selectedIds;
                        final /* synthetic */ String val$suggestedName;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass20(Activity this, String str2, long[] jArr2, String sb22, boolean z2, char[] cArr22) {
                            super(this);
                            r3 = str2;
                            r4 = jArr2;
                            r5 = sb22;
                            r6 = z2;
                            r7 = cArr22;
                        }

                        @Override // i.xg0
                        public Void doInBackground() {
                            try {
                                lx0 lx0Var = new lx0(r3);
                                if (!lx0Var.m7023() || !lx0Var.m7005()) {
                                    throw new IOException(PasswordManagerActivity.this.getString(R.string.invalid_path));
                                }
                                try {
                                    List loadPasswordExportRecords = PasswordManagerActivity.loadPasswordExportRecords(PasswordManagerActivity.this.getApplicationContext(), r4);
                                    if (loadPasswordExportRecords.isEmpty()) {
                                        throw new IOException(PasswordManagerActivity.this.getString(R.string.nothing_to_export));
                                    }
                                    lx0 lx0Var2 = new lx0(r5, lx0Var);
                                    if (lx0Var2.m7014()) {
                                        throw new IOException(PasswordManagerActivity.this.getString(R.string.file_exists));
                                    }
                                    try {
                                        FileOutputStream m7025 = lx0Var2.m7025(null);
                                        if (m7025 == null) {
                                            throw new IOException(PasswordManagerActivity.this.getString(R.string.invalid_path));
                                        }
                                        try {
                                            if (r6) {
                                                ic m6232 = jc.m6232(m7025, r7);
                                                if (m6232 == null) {
                                                    throw new IOException(PasswordManagerActivity.this.getString(R.string.pm_encryption_error));
                                                }
                                                try {
                                                    PasswordJsonCodec.write(m6232, loadPasswordExportRecords);
                                                    m6232.close();
                                                } finally {
                                                }
                                            } else {
                                                PasswordTsvCodec.write(m7025, loadPasswordExportRecords);
                                            }
                                            m7025.close();
                                            this.outputPath = lx0Var2.f9191.getAbsolutePath();
                                            return null;
                                        } catch (Throwable th) {
                                            try {
                                                m7025.close();
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                            }
                                            throw th;
                                        }
                                    } catch (Error | Exception e) {
                                        throw PasswordManagerActivity.cleanupFailedPasswordExport(lx0Var2, e, PasswordManagerActivity.this.getString(R.string.pm_incomplete_export_delete_failed));
                                    }
                                } catch (PasswordCredentialChangedException e2) {
                                    throw new IOException(PasswordManagerActivity.this.getString(R.string.pm_export_selection_changed), e2);
                                }
                            } finally {
                                PasswordManagerActivity.wipePassword(r7);
                            }
                        }

                        @Override // i.kr0, i.xg0
                        public void onCleanup() {
                            super.onCleanup();
                            PasswordManagerActivity.this.finishTransferOperation();
                        }

                        @Override // i.kr0, i.xg0
                        public void onError(Throwable th) {
                            if (!PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                                super.onError(th);
                            }
                            PasswordManagerActivity.this.clearPendingFileAction();
                        }

                        @Override // i.kr0, i.xg0
                        public void onPostExecute(Void r4) {
                            super.onPostExecute(r4);
                            PasswordManagerActivity.this.finishTransferOperation();
                            PasswordManagerActivity.this.clearPendingFileAction();
                            boolean isEmpty = TextUtils.isEmpty(this.outputPath);
                            PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                            d43.m4244(passwordManagerActivity, isEmpty ? passwordManagerActivity.getString(R.string.pm_export_completed) : passwordManagerActivity.getBoldString(R.string.export_file_success, this.outputPath), 1);
                        }
                    }.execute();
                } catch (Error | RuntimeException e) {
                    e = e;
                    Throwable th = e;
                    wipePassword(cArr22);
                    this.finishTransferOperation();
                    this.clearPendingFileAction();
                    throw th;
                }
            } catch (Error | RuntimeException e2) {
                e = e2;
                this = this;
            }
        } catch (Error | RuntimeException e3) {
            e = e3;
            cArr22 = cArr;
        }
    }

    private PasswordEntry findCredentialByDomainAndUsername(String str, String str2) {
        PasswordListAdapter passwordListAdapter = this.adapter;
        if (passwordListAdapter == null) {
            return null;
        }
        for (PasswordEntry passwordEntry : passwordListAdapter.getOriginalValues()) {
            if (passwordEntry != null && PasswordCredentialTarget.matches(str, passwordEntry.getDomain()) && TextUtils.equals(str2, passwordEntry.getUsername())) {
                return passwordEntry;
            }
        }
        return null;
    }

    public void finishTransferOperation() {
        if (this.transferOperationBusy) {
            this.transferOperationBusy = false;
            updateLoadingUi();
            refreshOptionsMenu();
        }
    }

    private CharSequence formatGeneratedPasswordRecovery(GeneratedPasswordRecovery generatedPasswordRecovery) {
        return formatGeneratedPasswordRecovery(generatedPasswordRecovery, DateFormat.getDateTimeInstance(2, 3, Locale.getDefault()));
    }

    private CharSequence formatGeneratedPasswordRecovery(GeneratedPasswordRecovery generatedPasswordRecovery, DateFormat dateFormat) {
        return generatedPasswordRecovery.getTarget() + "\n" + getString(R.string.pm_username) + ": " + generatedPasswordRecovery.getUsername() + "\n" + getString(R.string.pm_generated_recovery_expires, dateFormat.format(new Date(generatedPasswordRecovery.getExpiresTime())));
    }

    private String formatGeneratedPasswordRecoveryExpiry(GeneratedPasswordRecovery generatedPasswordRecovery) {
        return getString(R.string.pm_generated_recovery_expires, DateFormat.getDateTimeInstance(2, 3, Locale.getDefault()).format(new Date(generatedPasswordRecovery.getExpiresTime())));
    }

    private Api29SuperCaller getApi29SuperCaller() {
        Api29SuperCaller api29SuperCaller = this.api29SuperCaller;
        if (api29SuperCaller != null) {
            return api29SuperCaller;
        }
        Api29SuperCaller api29SuperCaller2 = new Api29SuperCaller(this, 0);
        this.api29SuperCaller = api29SuperCaller2;
        return api29SuperCaller2;
    }

    private int getPasswordDialogActionColor() {
        Integer colorFromAttr = getColorFromAttr(R.attr.colorAccent);
        return d43.m4567(this).m7844(Integer.valueOf(colorFromAttr != null ? colorFromAttr.intValue() : ContextCompat.getColor(this, R.color.accent))).intValue();
    }

    public void handleCredentialChangedAction(Dialog dialog) {
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        handleCredentialMutation(rz0.f13245.f11413);
        d43.m4315(this, getString(R.string.pm_credentials_changed_retry), 1);
    }

    private void handleCredentialMutation(long j) {
        if (isFinishing() || j == this.displayedCredentialMutationGeneration) {
            return;
        }
        dismissCredentialBoundDialogs();
        this.dataReloadRequired = true;
        markCredentialsChanged();
        reloadDataIfRequired();
    }

    public boolean handlePasswordManagerStorageFailure(Throwable th) {
        PasswordManagerStorageException findCause = PasswordManagerStorageException.findCause(th);
        if (findCause == null) {
            return false;
        }
        if (this.storageFailureHandled.compareAndSet(false, true)) {
            rz0.m9033(findCause);
            runOnUiThread(new bt1(2, this, findCause));
        }
        return true;
    }

    public void importPasswords(String str, boolean z, char[] cArr) {
        char[] cArr2;
        String string;
        if (cArr != null) {
            if (cArr.length > 1024) {
                Arrays.fill(cArr, (char) 0);
                string = getString(R.string.pm_export_password_too_long, Integer.valueOf(Barcode.UPC_E));
            } else if (!Pbkdf2HmacSha256.isWellFormedUtf16(cArr)) {
                Arrays.fill(cArr, (char) 0);
                string = getString(R.string.pm_transfer_password_invalid_text);
            }
            d43.m4315(this, string, 1);
            clearPendingFileAction();
            return;
        }
        if (!requireAuthenticatedSession()) {
            if (cArr != null) {
                Arrays.fill(cArr, (char) 0);
                return;
            }
            return;
        }
        if (this.pendingFileAction != 1 || this.transferOperationBusy) {
            if (cArr != null) {
                Arrays.fill(cArr, (char) 0);
            }
            clearPendingFileAction();
            d43.m4315(this, getString(R.string.invalid_file), 1);
            return;
        }
        if (!beginTransferOperation()) {
            wipePassword(cArr);
            return;
        }
        this.pendingFilePath = null;
        try {
            cArr2 = cArr;
            try {
                try {
                    new kr0(this) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.19
                        private boolean retryWithPassword;
                        private int skippedRecords;
                        final /* synthetic */ boolean val$encrypted;
                        final /* synthetic */ String val$filePath;
                        final /* synthetic */ char[] val$password;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass19(Activity this, String str2, boolean z2, char[] cArr22) {
                            super(this);
                            r3 = str2;
                            r4 = z2;
                            r5 = cArr22;
                        }

                        @Override // i.xg0
                        public Void doInBackground() {
                            InputStream inputStream;
                            List<PasswordTsvCodec.Record> list;
                            try {
                                lx0 requireReadablePasswordTransferFile = PasswordManagerActivity.requireReadablePasswordTransferFile(PasswordManagerActivity.this.getApplicationContext(), r3);
                                int i2 = R.string.pm_encrypted_file_auth_failed;
                                try {
                                    InputStream requirePasswordTransferInput = PasswordManagerActivity.requirePasswordTransferInput(PasswordManagerActivity.this.getApplicationContext(), requireReadablePasswordTransferFile);
                                    try {
                                        if (r4) {
                                            inputStream = jc.m6238(new PasswordTsvCodec.BoundedInputStream(requirePasswordTransferInput, jc.f7689 + PasswordCredentialLimits.MAX_TRANSFER_BYTES), r5);
                                            if (inputStream == null) {
                                                throw new IOException(PasswordManagerActivity.this.getString(R.string.pm_encrypted_file_auth_failed));
                                            }
                                        } else {
                                            inputStream = requirePasswordTransferInput;
                                        }
                                        try {
                                            if (r4) {
                                                list = PasswordJsonCodec.read(inputStream);
                                            } else {
                                                PasswordCsvCodec.Result readPlaintext = PasswordCsvCodec.readPlaintext(inputStream);
                                                List<PasswordTsvCodec.Record> list2 = readPlaintext.records;
                                                this.skippedRecords = readPlaintext.skipped;
                                                list = list2;
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (requirePasswordTransferInput != null) {
                                                requirePasswordTransferInput.close();
                                            }
                                            if (list.isEmpty()) {
                                                throw new IOException(PasswordManagerActivity.this.getString(R.string.no_records_found));
                                            }
                                            PasswordManagerActivity.wipePassword(r5);
                                            return null;
                                        } finally {
                                        }
                                    } catch (Throwable th) {
                                        if (requirePasswordTransferInput != null) {
                                            try {
                                                requirePasswordTransferInput.close();
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (IOException e) {
                                    PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                                    if (!r4) {
                                        i2 = R.string.pm_invalid_tsv;
                                    }
                                    throw new IOException(passwordManagerActivity.getString(i2), e);
                                }
                            } catch (Throwable th3) {
                                PasswordManagerActivity.wipePassword(r5);
                                throw th3;
                            }
                        }

                        @Override // i.kr0, i.xg0
                        public void onCleanup() {
                            super.onCleanup();
                            PasswordManagerActivity.this.finishTransferOperation();
                            if (!this.retryWithPassword || PasswordManagerActivity.this.pendingFileAction != 1) {
                                if (PasswordManagerActivity.this.pendingFileAction == 1) {
                                    PasswordManagerActivity.this.clearPendingFileAction();
                                    return;
                                }
                                return;
                            }
                            boolean isAuthenticatedAndResumed = PasswordManagerActivity.this.isAuthenticatedAndResumed();
                            PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                            if (isAuthenticatedAndResumed) {
                                passwordManagerActivity.showImportPasswordDialog(r3);
                            } else {
                                if (passwordManagerActivity.isFinishing()) {
                                    return;
                                }
                                PasswordManagerActivity.this.pendingFilePath = r3;
                            }
                        }

                        @Override // i.kr0, i.xg0
                        public void onError(Throwable th) {
                            boolean handlePasswordManagerStorageFailure = PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th);
                            this.retryWithPassword = r4 && !handlePasswordManagerStorageFailure;
                            if (handlePasswordManagerStorageFailure) {
                                return;
                            }
                            super.onError(th);
                        }

                        @Override // i.kr0, i.xg0
                        public void onPostExecute(Void r4) {
                            super.onPostExecute(r4);
                            PasswordManagerActivity.this.finishTransferOperation();
                            PasswordManagerActivity.this.clearPendingFileAction();
                            PasswordManagerActivity.this.dataReloadRequired = true;
                            PasswordManagerActivity.this.markCredentialsChanged();
                            if (PasswordManagerActivity.this.isAuthenticatedAndResumed()) {
                                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                                int i2 = this.skippedRecords;
                                d43.m4244(passwordManagerActivity, i2 > 0 ? passwordManagerActivity.getString(R.string.pm_import_skipped, Integer.valueOf(i2)) : passwordManagerActivity.getString(R.string.success_action), 1);
                                PasswordManagerActivity.this.reloadDataIfRequired(false);
                            }
                        }
                    }.execute();
                } catch (Error | RuntimeException e) {
                    e = e;
                    Throwable th = e;
                    wipePassword(cArr22);
                    this.finishTransferOperation();
                    this.clearPendingFileAction();
                    throw th;
                }
            } catch (Error | RuntimeException e2) {
                e = e2;
                this = this;
            }
        } catch (Error | RuntimeException e3) {
            e = e3;
            cArr22 = cArr;
        }
    }

    private void invalidateAuthenticationAttempt() {
        FragmentManager fragmentManager;
        oh ohVar;
        this.authenticationAttemptGeneration.incrementAndGet();
        this.authenticationInProgress.set(false);
        uh uhVar = this.activeBiometricPrompt;
        this.activeBiometricPrompt = null;
        if (uhVar == null || (fragmentManager = uhVar.f14691) == null || (ohVar = (oh) fragmentManager.findFragmentByTag("i.oh")) == null) {
            return;
        }
        ohVar.m7664(3);
    }

    public boolean isAuthenticatedAndResumed() {
        try {
            if (this.activityResumed && this.authenticated.get()) {
                if (PasswordManagerAuth.isAuthenticationValid(this)) {
                    return true;
                }
            }
        } catch (Exception e) {
            this.handlePasswordManagerStorageFailure(e);
        }
        return false;
    }

    private boolean isBiometricAvailable() {
        return new p7(new yr0(this, 2)).m8086(15) == 0;
    }

    public boolean isCurrentAuthenticationAttempt(int i2) {
        return this.authenticationInProgress.get() && this.authenticationAttemptGeneration.get() == i2;
    }

    private boolean isGeneratedPasswordRecoveryExpired(GeneratedPasswordRecovery generatedPasswordRecovery) {
        return generatedPasswordRecovery.getExpiresTime() <= System.currentTimeMillis();
    }

    private static boolean isObscuredTouch(MotionEvent motionEvent) {
        return (motionEvent.getFlags() & 3) != 0;
    }

    public static boolean isOwnedClipboardOperation(ClipData clipData, String str) {
        return clipData != null && isOwnedClipboardOperation(clipData.getDescription(), str);
    }

    public static boolean isOwnedClipboardOperation(ClipDescription clipDescription, String str) {
        PersistableBundle extras;
        return (clipDescription == null || (extras = Api24Impl.getExtras(clipDescription)) == null || !str.equals(extras.getString(CLIPBOARD_OPERATION_KEY))) ? false : true;
    }

    private boolean isPasswordFieldVisible(MaterialEditText materialEditText) {
        return !(materialEditText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private boolean isPasswordMutationBlocked() {
        return this.transferOperationBusy || this.pendingFileAction != 0;
    }

    public void lambda$configureCredentialFieldCopyAction$34(long j, mi1 mi1Var, MaterialEditText materialEditText, View view) {
        if (requireAuthenticatedSession() && requireCredentialGeneration(j, mi1Var)) {
            String m9734 = materialEditText.getText() == null ? "" : vs1.m9734(materialEditText);
            if (TextUtils.isEmpty(m9734)) {
                return;
            }
            if (!d43.m4371(this, m9734, false)) {
                d43.m4315(this, getString(R.string.unable_to_copy_text), 1);
            } else if (shouldShowClipboardCopyFeedback()) {
                d43.m4244(this, getString(R.string.pm_copied_to_clipboard), 1);
            }
        }
    }

    public /* synthetic */ void lambda$configureGeneratePasswordButton$32(MaterialEditText materialEditText, View view) {
        materialEditText.setText(PasswordGenerator.generate());
        setPasswordFieldVisible(materialEditText, true);
    }

    public /* synthetic */ void lambda$confirmDeletePasswords$37(List list, long j, mi1 mi1Var, m30 m30Var) {
        deletePasswords(list, j);
    }

    public /* synthetic */ void lambda$confirmDiscardGeneratedPasswordRecovery$27(GeneratedPasswordRecovery generatedPasswordRecovery, mi1 mi1Var, mi1 mi1Var2, m30 m30Var) {
        discardGeneratedPasswordRecovery(generatedPasswordRecovery, mi1Var, mi1Var2);
    }

    public /* synthetic */ void lambda$deleteAllPasswords$35(long j, mi1 mi1Var, m30 m30Var) {
        deleteAllPasswordsConfirmed(mi1Var, j);
    }

    public void lambda$handlePasswordManagerStorageFailure$5(PasswordManagerStorageException passwordManagerStorageException) {
        invalidateAuthenticationAttempt();
        this.authenticated.set(false);
        this.dataLoadedForSession = false;
        this.dataLoading = false;
        this.transferOperationBusy = false;
        View view = this.passwordManagerContent;
        if (view != null) {
            view.setVisibility(4);
        }
        EFloatingActionButton eFloatingActionButton = this.fabAdd;
        if (eFloatingActionButton != null) {
            eFloatingActionButton.setVisibility(8);
        }
        MaterialProgressBar materialProgressBar = this.mProgressBar;
        if (materialProgressBar != null) {
            materialProgressBar.setVisibility(8);
        }
        updateLoadingUi();
        dismissOperationalDialogs();
        closeOptionsMenu();
        Toolbar toolbar = this.toolbar;
        if (toolbar != null) {
            toolbar.dismissPopupMenus();
        }
        if (passwordManagerStorageException.isKeyFailure() && !isFinishing()) {
            showPasswordManagerResetDialog();
        } else {
            d43.m4315(this, getString(R.string.pm_storage_unavailable), 1);
            finish();
        }
    }

    public /* synthetic */ void lambda$new$0() {
        expireAuthenticatedSession(true);
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        PasswordListAdapter passwordListAdapter = this.adapter;
        if (passwordListAdapter == null || passwordListAdapter.getSelectedCount() <= 0) {
            finish();
        } else {
            this.adapter.clearSelection();
        }
    }

    public /* synthetic */ void lambda$onCreate$2(View view) {
        if (this.dataLoading || isPasswordMutationBlocked() || !requireAuthenticatedSession()) {
            return;
        }
        showAddEditDialog(null);
    }

    public static /* synthetic */ boolean lambda$protectSensitiveAction$3(View view, MotionEvent motionEvent) {
        return isObscuredTouch(motionEvent);
    }

    public /* synthetic */ void lambda$requestAuthentication$4(int i2, boolean z) {
        if (isCurrentAuthenticationAttempt(i2)) {
            this.authenticationInProgress.set(false);
            this.activeBiometricPrompt = null;
            onAuthenticationSucceeded(z);
        }
    }

    public /* synthetic */ void lambda$setupPasswordVisibilityToggle$33(MaterialEditText materialEditText, View view) {
        setPasswordFieldVisible(materialEditText, !isPasswordFieldVisible(materialEditText));
    }

    public /* synthetic */ void lambda$showAddEditDialogInternal$30(PasswordEntry passwordEntry, MaterialEditText materialEditText, MaterialEditText materialEditText2, PasswordManagerPasswordEditText passwordManagerPasswordEditText, MaterialEditText materialEditText3, ESwitch eSwitch, long j, mi1 mi1Var, m30 m30Var) {
        submitPasswordDialogEntry(passwordEntry, materialEditText, materialEditText2, passwordManagerPasswordEditText, materialEditText3, eSwitch, mi1Var, j);
    }

    public void lambda$showEncryptedExportPasswordDialog$43(MaterialEditText materialEditText, MaterialEditText materialEditText2, String str, mi1 mi1Var, m30 m30Var) {
        String string;
        String string2;
        int i2;
        if (materialEditText.length() > 1024 || materialEditText2.length() > 1024) {
            if (materialEditText.length() <= 1024) {
                materialEditText = materialEditText2;
            }
            string = getString(R.string.pm_export_password_too_long, Integer.valueOf(Barcode.UPC_E));
        } else {
            char[] copyCharacters = copyCharacters(materialEditText);
            char[] copyCharacters2 = copyCharacters(materialEditText2);
            materialEditText.setText("");
            materialEditText2.setText("");
            int length = copyCharacters.length;
            if (length == 0) {
                Arrays.fill(copyCharacters2, (char) 0);
                Arrays.fill(copyCharacters, (char) 0);
                i2 = R.string.pm_export_password_required;
            } else {
                if (Pbkdf2HmacSha256.isWellFormedUtf16(copyCharacters)) {
                    if (!Pbkdf2HmacSha256.isWellFormedUtf16(copyCharacters2)) {
                        Arrays.fill(copyCharacters2, (char) 0);
                        Arrays.fill(copyCharacters, (char) 0);
                        string2 = getString(R.string.pm_transfer_password_invalid_text);
                    } else if (length < 12) {
                        Arrays.fill(copyCharacters2, (char) 0);
                        Arrays.fill(copyCharacters, (char) 0);
                        i2 = R.string.pm_export_password_too_short;
                    } else {
                        boolean equals = Arrays.equals(copyCharacters, copyCharacters2);
                        Arrays.fill(copyCharacters2, (char) 0);
                        if (equals) {
                            exportPasswords(str, 1, copyCharacters);
                            mi1Var.dismiss();
                            return;
                        } else {
                            Arrays.fill(copyCharacters, (char) 0);
                            string2 = getString(R.string.pm_export_password_mismatch);
                        }
                    }
                    setPasswordFieldError(materialEditText2, string2);
                    return;
                }
                Arrays.fill(copyCharacters2, (char) 0);
                Arrays.fill(copyCharacters, (char) 0);
                string = getString(R.string.pm_transfer_password_invalid_text);
            }
            string = getString(i2);
        }
        setPasswordFieldError(materialEditText, string);
    }

    public /* synthetic */ void lambda$showEncryptedExportPasswordDialog$44(MaterialEditText materialEditText, MaterialEditText materialEditText2, mi1 mi1Var, m30 m30Var) {
        materialEditText.setText("");
        materialEditText2.setText("");
        clearPendingFileAction();
        mi1Var.dismiss();
    }

    public /* synthetic */ void lambda$showEncryptedExportPasswordDialog$45(MaterialEditText materialEditText, MaterialEditText materialEditText2, mi1 mi1Var, DialogInterface dialogInterface) {
        this.fileActionPromptShowing = false;
        materialEditText.setText("");
        materialEditText2.setText("");
        this.operationalDialogs.remove(mi1Var);
        if (this.pendingFileAction != 2 || this.transferOperationBusy) {
            return;
        }
        clearPendingFileAction();
    }

    public /* synthetic */ void lambda$showGeneratedPasswordRecoveryDetails$22(GeneratedPasswordRecovery generatedPasswordRecovery, mi1 mi1Var, m30 m30Var) {
        if (requireAuthenticatedSession()) {
            if (isGeneratedPasswordRecoveryExpired(generatedPasswordRecovery)) {
                showGeneratedPasswordRecoveryChanged(mi1Var);
            } else {
                mi1Var.dismiss();
                showGeneratedPasswordRecoverySaveDialog(generatedPasswordRecovery);
            }
        }
    }

    public /* synthetic */ void lambda$showGeneratedPasswordRecoveryDetails$23(GeneratedPasswordRecovery generatedPasswordRecovery, mi1 mi1Var, m30 m30Var) {
        copyGeneratedPasswordRecovery(generatedPasswordRecovery, mi1Var);
    }

    public /* synthetic */ void lambda$showGeneratedPasswordRecoveryDetails$24(GeneratedPasswordRecovery generatedPasswordRecovery, mi1 mi1Var, m30 m30Var) {
        confirmDiscardGeneratedPasswordRecovery(generatedPasswordRecovery, mi1Var);
    }

    public /* synthetic */ void lambda$showGeneratedPasswordRecoveryListDialog$21(List list, mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        if (requireAuthenticatedSession()) {
            GeneratedPasswordRecovery generatedPasswordRecovery = (GeneratedPasswordRecovery) list.get(i2);
            mi1Var.dismiss();
            if (isGeneratedPasswordRecoveryExpired(generatedPasswordRecovery)) {
                showGeneratedPasswordRecoveryChanged(null);
            } else {
                showGeneratedPasswordRecoveryDetails(generatedPasswordRecovery);
            }
        }
    }

    public /* synthetic */ void lambda$showGeneratedPasswordRecoverySaveDialog$25(GeneratedPasswordRecovery generatedPasswordRecovery, MaterialEditText materialEditText, PasswordManagerPasswordEditText passwordManagerPasswordEditText, ESwitch eSwitch, long j, mi1 mi1Var, m30 m30Var) {
        submitGeneratedPasswordRecovery(generatedPasswordRecovery, materialEditText, passwordManagerPasswordEditText, eSwitch, mi1Var, j);
    }

    public void lambda$showImportPasswordDialog$40(MaterialEditText materialEditText, String str, mi1 mi1Var, m30 m30Var) {
        int i2;
        String string;
        if (materialEditText.length() > 1024) {
            string = getString(R.string.pm_export_password_too_long, Integer.valueOf(Barcode.UPC_E));
        } else {
            char[] copyCharacters = copyCharacters(materialEditText);
            materialEditText.setText("");
            if (copyCharacters.length == 0) {
                i2 = R.string.pm_export_password_required;
            } else if (Pbkdf2HmacSha256.isWellFormedUtf16(copyCharacters)) {
                importPasswords(str, true, copyCharacters);
                mi1Var.dismiss();
                return;
            } else {
                Arrays.fill(copyCharacters, (char) 0);
                i2 = R.string.pm_transfer_password_invalid_text;
            }
            string = getString(i2);
        }
        setPasswordFieldError(materialEditText, string);
    }

    public /* synthetic */ void lambda$showImportPasswordDialog$41(MaterialEditText materialEditText, mi1 mi1Var, m30 m30Var) {
        materialEditText.setText("");
        clearPendingFileAction();
        mi1Var.dismiss();
    }

    public /* synthetic */ void lambda$showImportPasswordDialog$42(MaterialEditText materialEditText, mi1 mi1Var, DialogInterface dialogInterface) {
        this.fileActionPromptShowing = false;
        materialEditText.setText("");
        this.operationalDialogs.remove(mi1Var);
        if (this.pendingFileAction != 1 || this.transferOperationBusy) {
            return;
        }
        clearPendingFileAction();
    }

    public /* synthetic */ boolean lambda$showItemActionsPopup$53(List list, PasswordEntry passwordEntry, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (!list.contains(Integer.valueOf(itemId))) {
            return false;
        }
        if (requireCurrentCredentialUi()) {
            performCredentialAction(itemId, passwordEntry);
        }
        return true;
    }

    public /* synthetic */ void lambda$showPasswordDetailsDialog$51(long j, boolean[] zArr, PasswordEntry passwordEntry, String str, MaterialEditText materialEditText, MaterialEditText materialEditText2, PasswordManagerPasswordEditText passwordManagerPasswordEditText, MaterialEditText materialEditText3, ESwitch eSwitch, TextView textView, ImageView imageView, KeyListener keyListener, int i2, mi1 mi1Var, m30 m30Var) {
        if (requireCredentialGeneration(j, mi1Var)) {
            if (zArr[0]) {
                submitPasswordDialogEntry(passwordEntry, materialEditText, materialEditText2, passwordManagerPasswordEditText, materialEditText3, eSwitch, mi1Var, j);
            } else {
                zArr[0] = true;
                switchPasswordDetailsDialogToEdit(mi1Var, passwordEntry, str, materialEditText, materialEditText2, passwordManagerPasswordEditText, materialEditText3, eSwitch, textView, imageView, keyListener, i2);
            }
        }
    }

    public /* synthetic */ void lambda$showPasswordDetailsDialog$52(long j, String str, mi1 mi1Var, m30 m30Var) {
        if (requireCredentialGeneration(j, mi1Var)) {
            copySensitivePasswordToClipboard(str);
            mi1Var.dismiss();
        }
    }

    public /* synthetic */ void lambda$showPasswordManagerResetDialog$6(mi1 mi1Var, m30 m30Var) {
        resetPasswordManagerAfterKeyFailure(mi1Var);
    }

    public /* synthetic */ void lambda$showPasswordManagerResetDialog$7(mi1 mi1Var, m30 m30Var) {
        mi1Var.dismiss();
        finish();
    }

    public /* synthetic */ void lambda$showPasswordManagerResetDialog$8(mi1 mi1Var, DialogInterface dialogInterface) {
        this.operationalDialogs.remove(mi1Var);
    }

    public void lambda$showPasswordManagerSettingsDialog$17(CompoundButton compoundButton, boolean z) {
        ox0 m4567 = d43.m4567(getApplicationContext());
        m4567.f11206 = z;
        d43.m4566(d43.f4112).m7591("password_manager_enabled", m4567.f11206);
    }

    public void lambda$showPasswordManagerSettingsDialog$18(CompoundButton compoundButton, boolean z) {
        ox0 m4567 = d43.m4567(getApplicationContext());
        m4567.f11203 = z;
        d43.m4566(d43.f4112).m7591("system_autofill_enabled", m4567.f11203);
        rz0.f13231.set(true);
        rz0.f13225.set(true);
    }

    public void lambda$showPasswordManagerSettingsDialog$19(CompoundButton compoundButton, boolean z) {
        if (this.dataLoading || isPasswordMutationBlocked() || !requireAuthenticatedSession()) {
            return;
        }
        try {
            PasswordManagerAuth.setBiometricEnabled(getApplicationContext(), z);
            d43.m4244(this, getString(z ? R.string.pm_biometric_enabled : R.string.pm_biometric_disabled), 1);
        } catch (Exception e) {
            handlePasswordManagerStorageFailure(e);
        }
    }

    public /* synthetic */ void lambda$showPasswordManagerSettingsDialog$20(CompoundButton compoundButton, boolean z) {
        try {
            PasswordManagerAuth.setLockOnPauseEnabled(getApplicationContext(), z);
        } catch (Exception e) {
            handlePasswordManagerStorageFailure(e);
        }
    }

    public /* synthetic */ void lambda$showPinDialog$10(MaterialEditText materialEditText, Runnable runnable, mi1 mi1Var, m30 m30Var) {
        clearPinFieldErrors(materialEditText);
        try {
            long remainingLockoutMs = PasswordManagerAuth.getRemainingLockoutMs(this);
            if (remainingLockoutMs > 0) {
                materialEditText.setError(getString(R.string.pm_too_many_attempts, Integer.valueOf((int) Math.ceil(remainingLockoutMs / 1000.0d))));
            } else {
                new bb1(mi1Var) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.3
                    final /* synthetic */ mi1 val$d;
                    final /* synthetic */ MaterialEditText val$inputPin;
                    final /* synthetic */ Runnable val$onSuccess;
                    final /* synthetic */ String val$pin;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(mi1 mi1Var2, String str, mi1 mi1Var22, Runnable runnable2, MaterialEditText materialEditText2) {
                        super(mi1Var22);
                        r3 = str;
                        r4 = mi1Var22;
                        r5 = runnable2;
                        r6 = materialEditText2;
                    }

                    @Override // i.xg0
                    public Boolean doInBackground() {
                        return Boolean.valueOf(PasswordManagerAuth.verifyPin(PasswordManagerActivity.this.getApplicationContext(), r3));
                    }

                    @Override // i.bb1
                    public void onError2(Throwable th) {
                        if (PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                            return;
                        }
                        super.onError2(th);
                    }

                    @Override // i.bb1
                    public void onSuccess2(Boolean bool) {
                        if (Boolean.TRUE.equals(bool)) {
                            r4.dismiss();
                            r5.run();
                            return;
                        }
                        long remainingLockoutMs2 = PasswordManagerAuth.getRemainingLockoutMs(PasswordManagerActivity.this);
                        r6.setText("");
                        MaterialEditText materialEditText2 = r6;
                        PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                        materialEditText2.setError(remainingLockoutMs2 > 0 ? passwordManagerActivity.getString(R.string.pm_too_many_attempts, Integer.valueOf((int) Math.ceil(remainingLockoutMs2 / 1000.0d))) : passwordManagerActivity.getString(R.string.pm_wrong_pin));
                    }
                }.execute();
            }
        } catch (Exception e) {
            handlePasswordManagerStorageFailure(e);
        }
    }

    public /* synthetic */ void lambda$showPinDialog$11(mi1 mi1Var, m30 m30Var) {
        mi1Var.dismiss();
        finish();
    }

    public /* synthetic */ void lambda$showPinDialog$12(mi1 mi1Var, Runnable runnable, View view) {
        mi1Var.dismiss();
        showBiometricPrompt(runnable);
    }

    public /* synthetic */ void lambda$showPinDialog$13(MaterialEditText materialEditText, mi1 mi1Var, DialogInterface dialogInterface) {
        materialEditText.setText("");
        this.operationalDialogs.remove(mi1Var);
    }

    public /* synthetic */ void lambda$showPlaintextExportWarning$46(String str, mi1 mi1Var, m30 m30Var) {
        exportPasswords(str, 2, null);
    }

    public /* synthetic */ void lambda$showPlaintextExportWarning$47(mi1 mi1Var, m30 m30Var) {
        clearPendingFileAction();
    }

    public /* synthetic */ void lambda$showPlaintextExportWarning$48(mi1 mi1Var, DialogInterface dialogInterface) {
        this.fileActionPromptShowing = false;
        this.operationalDialogs.remove(mi1Var);
        if (this.pendingFileAction != 2 || this.transferOperationBusy) {
            return;
        }
        clearPendingFileAction();
    }

    public /* synthetic */ void lambda$showSetupOrChangePinDialog$14(MaterialEditText materialEditText, MaterialEditText materialEditText2, AtomicBoolean atomicBoolean, int i2, AtomicReference atomicReference, TextView textView, TextView textView2, ESwitch eSwitch, boolean z, boolean z2, Runnable runnable, mi1 mi1Var, m30 m30Var) {
        xg0 anonymousClass4;
        String string;
        clearPinFieldErrors(materialEditText, materialEditText2);
        if (atomicBoolean.get()) {
            try {
                long remainingLockoutMs = PasswordManagerAuth.getRemainingLockoutMs(this);
                if (remainingLockoutMs > 0) {
                    string = getString(R.string.pm_too_many_attempts, Integer.valueOf((int) Math.ceil(remainingLockoutMs / 1000.0d)));
                    materialEditText.setError(string);
                } else {
                    anonymousClass4 = new bb1(mi1Var) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.4
                        final /* synthetic */ boolean val$biometricAvailable;
                        final /* synthetic */ String val$currentPin;
                        final /* synthetic */ mi1 val$d;
                        final /* synthetic */ int val$dialogAuthenticationGeneration;
                        final /* synthetic */ MaterialEditText val$inputPin;
                        final /* synthetic */ MaterialEditText val$inputPinConfirm;
                        final /* synthetic */ AtomicReference val$pinChangeAuthorization;
                        final /* synthetic */ TextView val$subtitle;
                        final /* synthetic */ ESwitch val$switchBiometric;
                        final /* synthetic */ TextView val$title;
                        final /* synthetic */ AtomicBoolean val$verifyCurrentPin;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass4(mi1 mi1Var2, String str, mi1 mi1Var22, int i22, AtomicReference atomicReference2, AtomicBoolean atomicBoolean2, TextView textView3, TextView textView22, MaterialEditText materialEditText3, MaterialEditText materialEditText22, ESwitch eSwitch2, boolean z3) {
                            super(mi1Var22);
                            r3 = str;
                            r4 = mi1Var22;
                            r5 = i22;
                            r6 = atomicReference2;
                            r7 = atomicBoolean2;
                            r8 = textView3;
                            r9 = textView22;
                            r10 = materialEditText3;
                            r11 = materialEditText22;
                            r12 = eSwitch2;
                            r13 = z3;
                        }

                        @Override // i.xg0
                        public PasswordManagerAuth.PinChangeAuthorization doInBackground() {
                            return PasswordManagerAuth.verifyPinForChange(PasswordManagerActivity.this.getApplicationContext(), r3);
                        }

                        @Override // i.bb1
                        public void onError2(Throwable th) {
                            if (PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                                return;
                            }
                            super.onError2(th);
                        }

                        @Override // i.bb1
                        public void onSuccess2(PasswordManagerAuth.PinChangeAuthorization pinChangeAuthorization) {
                            if (r4.isShowing() && PasswordManagerActivity.this.authenticationAttemptGeneration.get() == r5) {
                                if (pinChangeAuthorization != null) {
                                    r6.set(pinChangeAuthorization);
                                    r7.set(false);
                                    PasswordManagerActivity.this.updatePinSetupOrChangeDialogUi(true, false, r8, r9, r10, r11, r12, r13);
                                } else {
                                    long remainingLockoutMs2 = PasswordManagerAuth.getRemainingLockoutMs(PasswordManagerActivity.this);
                                    r10.setText("");
                                    MaterialEditText materialEditText3 = r10;
                                    PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                                    materialEditText3.setError(remainingLockoutMs2 > 0 ? passwordManagerActivity.getString(R.string.pm_too_many_attempts, Integer.valueOf((int) Math.ceil(remainingLockoutMs2 / 1000.0d))) : passwordManagerActivity.getString(R.string.pm_wrong_pin));
                                }
                            }
                        }
                    };
                    anonymousClass4.execute();
                }
            } catch (Exception e) {
                handlePasswordManagerStorageFailure(e);
                return;
            }
        }
        String obj = materialEditText3.getText() != null ? materialEditText3.getText().toString() : "";
        String obj2 = materialEditText22.getText() != null ? materialEditText22.getText().toString() : "";
        if (obj.length() < 6) {
            string = getString(R.string.pm_pin_too_short);
            materialEditText3.setError(string);
        } else if (!TextUtils.equals(obj, obj2)) {
            materialEditText22.setError(getString(R.string.pm_pin_mismatch));
        } else {
            anonymousClass4 = new bb1(mi1Var22) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.5
                final /* synthetic */ mi1 val$d;
                final /* synthetic */ int val$dialogAuthenticationGeneration;
                final /* synthetic */ boolean val$enableBiometric;
                final /* synthetic */ boolean val$isChange;
                final /* synthetic */ Runnable val$onSuccess;
                final /* synthetic */ String val$pin;
                final /* synthetic */ AtomicReference val$pinChangeAuthorization;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(mi1 mi1Var22, boolean z22, AtomicReference atomicReference2, String obj3, boolean z23, mi1 mi1Var222, int i22, Runnable runnable2) {
                    super(mi1Var222);
                    r3 = z22;
                    r4 = atomicReference2;
                    r5 = obj3;
                    r6 = z23;
                    r7 = mi1Var222;
                    r8 = i22;
                    r9 = runnable2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    if (!r3) {
                        PasswordManagerAuth.setInitialPinAndBiometric(PasswordManagerActivity.this.getApplicationContext(), r5, r6);
                        return null;
                    }
                    PasswordManagerAuth.PinChangeAuthorization pinChangeAuthorization = (PasswordManagerAuth.PinChangeAuthorization) r4.get();
                    if (pinChangeAuthorization == null) {
                        throw new PasswordAuthenticationChangedException();
                    }
                    PasswordManagerAuth.changePinAndBiometric(PasswordManagerActivity.this.getApplicationContext(), r5, r6, pinChangeAuthorization);
                    return null;
                }

                @Override // i.bb1
                public void onError2(Throwable th) {
                    if (!(th instanceof PasswordAuthenticationChangedException)) {
                        if (PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                            return;
                        }
                        super.onError2(th);
                    } else if (r7.isShowing() && PasswordManagerActivity.this.authenticationAttemptGeneration.get() == r8) {
                        r7.dismiss();
                        PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                        d43.m4315(passwordManagerActivity, passwordManagerActivity.getString(R.string.pm_authentication_changed_retry), 1);
                        boolean z3 = r3;
                        PasswordManagerActivity passwordManagerActivity2 = PasswordManagerActivity.this;
                        if (z3) {
                            passwordManagerActivity2.expireAuthenticatedSession(true);
                        } else if (passwordManagerActivity2.isCurrentAuthenticationAttempt(r8)) {
                            PasswordManagerActivity.this.authenticate(r9);
                        }
                    }
                }

                @Override // i.bb1
                public void onSuccess2(Void r3) {
                    if (r7.isShowing() && PasswordManagerActivity.this.authenticationAttemptGeneration.get() == r8) {
                        r7.dismiss();
                        PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                        d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(r3 ? R.string.pm_pin_changed : R.string.pm_pin_set), 1);
                        Runnable runnable2 = r9;
                        if (runnable2 != null) {
                            runnable2.run();
                            return;
                        }
                        try {
                            if (!PasswordManagerAuth.isLockOnPauseEnabled(PasswordManagerActivity.this.getApplicationContext()) || PasswordManagerActivity.this.activityResumed) {
                                PasswordManagerAuth.markAuthenticated();
                                PasswordManagerActivity.this.scheduleAuthenticationExpiry();
                            } else {
                                PasswordManagerAuth.lockNow();
                                PasswordManagerActivity.this.authenticated.set(false);
                                PasswordManagerActivity.this.setAuthenticatedUiVisible(false);
                            }
                        } catch (Exception e2) {
                            PasswordManagerAuth.lockNow();
                            PasswordManagerActivity.this.authenticated.set(false);
                            PasswordManagerActivity.this.handlePasswordManagerStorageFailure(e2);
                        }
                    }
                }
            };
            anonymousClass4.execute();
        }
    }

    public /* synthetic */ void lambda$showSetupOrChangePinDialog$15(boolean z, mi1 mi1Var, m30 m30Var) {
        mi1Var.dismiss();
        if (z) {
            return;
        }
        finish();
    }

    public /* synthetic */ void lambda$showSetupOrChangePinDialog$16(MaterialEditText materialEditText, MaterialEditText materialEditText2, mi1 mi1Var, DialogInterface dialogInterface) {
        materialEditText.setText("");
        materialEditText2.setText("");
        this.operationalDialogs.remove(mi1Var);
    }

    public static /* synthetic */ boolean lambda$startExport$38(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        return false;
    }

    public /* synthetic */ void lambda$startExport$39(mi1 mi1Var, m30 m30Var) {
        launchExportFolderPicker(mi1Var.m7286() == 1 ? 2 : 1);
    }

    public /* synthetic */ void lambda$trackCredentialEditorDialog$9(PasswordManagerPasswordEditText passwordManagerPasswordEditText, mi1 mi1Var, DialogInterface dialogInterface) {
        Editable text = passwordManagerPasswordEditText.getText();
        if (text != null) {
            text.clear();
        }
        passwordManagerPasswordEditText.setSensitiveClipboardHandler(null);
        this.operationalDialogs.remove(mi1Var);
        this.credentialBoundDialogs.remove(mi1Var);
        mi1Var.setOnDismissListener(null);
    }

    public /* synthetic */ void lambda$trackGeneratedRecoveryDialog$29(mi1 mi1Var, DialogInterface dialogInterface) {
        this.operationalDialogs.remove(mi1Var);
        mi1Var.setOnDismissListener(null);
    }

    public static void launch(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) PasswordManagerActivity.class).addFlags(131072));
    }

    private void launchExportFolderPicker(int i2) {
        if (this.dataLoading || isPasswordMutationBlocked() || !requireAuthenticatedSession() || !requireCurrentCredentialUi()) {
            return;
        }
        PasswordListAdapter passwordListAdapter = this.adapter;
        List<PasswordEntry> selected = passwordListAdapter == null ? Collections.EMPTY_LIST : passwordListAdapter.getSelected();
        long[] jArr = new long[selected.size()];
        for (int i3 = 0; i3 < selected.size(); i3++) {
            jArr[i3] = selected.get(i3).getId();
        }
        Arrays.sort(jArr);
        beginPendingPickerRequest(2, i2, jArr);
        try {
            startActivityForResult(new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", 140), 128);
        } catch (Throwable th) {
            clearPendingFileAction();
            throw th;
        }
    }

    public static List<PasswordTsvCodec.Record> loadPasswordExportRecords(Context context, long[] jArr) {
        List m9041 = rz0.m9041(context, true);
        List<PasswordEntry> list = m9041;
        if (m9041 == null) {
            list = Collections.EMPTY_LIST;
        }
        int length = jArr.length;
        List list2 = list;
        if (length != 0) {
            HashMap hashMap = new HashMap(list.size());
            for (PasswordEntry passwordEntry : list) {
                hashMap.put(Long.valueOf(passwordEntry.getId()), passwordEntry);
            }
            ArrayList arrayList = new ArrayList(length);
            for (long j : jArr) {
                PasswordEntry passwordEntry2 = (PasswordEntry) hashMap.remove(Long.valueOf(j));
                if (passwordEntry2 == null) {
                    throw new PasswordCredentialChangedException();
                }
                arrayList.add(passwordEntry2);
            }
            arrayList.sort(PasswordEntryComparator.BY_HOST_AND_USERNAME);
            list2 = arrayList;
        }
        return toPasswordTransferRecords(list2);
    }

    private void loadSessionDataOrDefer() {
        if (this.transferOperationBusy) {
            this.dataReloadRequired = true;
        } else {
            if (this.dataLoading) {
                return;
            }
            new LoadData(0, this, true).execute();
        }
    }

    private void lockAuthenticatedSession() {
        try {
            boolean isLockOnPauseEnabled = PasswordManagerAuth.isLockOnPauseEnabled(this);
            if (this.pickerRequestPending) {
                return;
            }
            if (!isLockOnPauseEnabled) {
                if (this.authenticationInProgress.get()) {
                    invalidateAuthenticationAttempt();
                    dismissOperationalDialogs();
                    return;
                }
                return;
            }
            this.authenticationHandler.removeCallbacks(this.authenticationExpiryRunnable);
            invalidateAuthenticationAttempt();
            this.authenticated.set(false);
            PasswordManagerAuth.lockNow();
            dismissOperationalDialogs();
            setAuthenticatedUiVisible(false);
        } catch (Exception e) {
            PasswordManagerAuth.lockNow();
            this.authenticated.set(false);
            handlePasswordManagerStorageFailure(e);
        }
    }

    private void markCredentialReloadIfGenerationChanged() {
        if (!this.dataLoadedForSession || rz0.f13245.f11413 == this.displayedCredentialMutationGeneration) {
            return;
        }
        this.dataReloadRequired = true;
    }

    public void markCredentialsChanged() {
        if (this.credentialsChanged) {
            return;
        }
        this.credentialsChanged = true;
        setResult(-1, new Intent().putExtra(EXTRA_CREDENTIALS_CHANGED, true));
    }

    private void onAuthenticationSucceeded(boolean z) {
        try {
            if (PasswordManagerAuth.isLockOnPauseEnabled(this) && !this.activityResumed) {
                PasswordManagerAuth.lockNow();
                this.authenticated.set(false);
                setAuthenticatedUiVisible(false);
                return;
            }
            PasswordManagerAuth.markAuthenticated();
            this.authenticated.set(true);
            setAuthenticatedUiVisible(true);
            scheduleAuthenticationExpiry();
            if (z) {
                loadSessionDataOrDefer();
            } else {
                if (reloadDataIfRequired()) {
                    return;
                }
                continuePendingFileActionIfReady();
            }
        } catch (Exception e) {
            PasswordManagerAuth.lockNow();
            this.authenticated.set(false);
            handlePasswordManagerStorageFailure(e);
        }
    }

    private CharSequence passwordDeleteConfirmation(List<PasswordEntry> list, boolean z) {
        PasswordEntry passwordEntry = list.get(0);
        if (z) {
            return getString(R.string.pm_delete_credential_for, credentialActionTarget(passwordEntry));
        }
        String credentialGroupKey = credentialGroupKey(passwordEntry);
        boolean z2 = !TextUtils.isEmpty(credentialGroupKey);
        for (int i2 = 1; z2 && i2 < list.size(); i2++) {
            z2 = credentialGroupKey.equals(credentialGroupKey(list.get(i2)));
        }
        Integer valueOf = Integer.valueOf(list.size());
        return z2 ? getString(R.string.pm_delete_credentials_for, valueOf, credentialGroupKey) : getString(R.string.pm_delete_selected_credentials, valueOf);
    }

    private ImageView passwordVisibilityToggle(MaterialEditText materialEditText) {
        Object tag = materialEditText.getTag(R.id.btn_password_visibility);
        if (tag instanceof ImageView) {
            return (ImageView) tag;
        }
        return null;
    }

    private void performCredentialAction(int i2, PasswordEntry passwordEntry) {
        if (i2 == 1) {
            showPasswordDetails(passwordEntry);
            return;
        }
        if (i2 == 2) {
            showAddEditDialog(passwordEntry);
            return;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                copyPasswordToClipboard(passwordEntry);
                return;
            } else if (i2 == 5) {
                confirmDeletePasswords(Collections.singletonList(passwordEntry), true);
                return;
            } else {
                jk.m6316(f30.m5276(i2, "Unknown credential action: "));
                return;
            }
        }
        if (requireAuthenticatedSession()) {
            if (!d43.m4371(this, passwordEntry.getUsername(), false)) {
                d43.m4315(this, getString(R.string.unable_to_copy_text), 1);
            } else if (shouldShowClipboardCopyFeedback()) {
                d43.m4244(this, getString(R.string.pm_copied_to_clipboard), 1);
            }
        }
    }

    private void performPasswordManagerAction(int i2) {
        if (this.dataLoading || isPasswordMutationBlocked() || !requireAuthenticatedSession()) {
            return;
        }
        if (i2 == 2) {
            startImport();
            return;
        }
        if (i2 == 3) {
            startExport();
            return;
        }
        if (i2 == 1) {
            if (this.adapter.getItemOriginalCount() <= 0) {
                d43.m4315(this, getString(R.string.nothing_to_delete), 1);
                return;
            } else if (this.adapter.getSelectedCount() > 0) {
                confirmDeletePasswords(this.adapter.getSelected(), false);
                return;
            } else {
                deleteAllPasswords();
                return;
            }
        }
        if (i2 == 4) {
            showChangePinDialog();
        } else if (i2 == 6) {
            PasswordManagerAuth.lockNow();
            this.authenticated.set(false);
            refreshOptionsMenu();
            finish();
        }
    }

    public static void protectSensitiveAction(View view) {
        if (view != null) {
            view.setFilterTouchesWhenObscured(true);
            view.setOnTouchListener(new du1(1));
        }
    }

    private void refreshOptionsMenu() {
        runOnUiThread(new tu1(this, 0));
    }

    private void refreshPasswordToggleIconIfPresent(MaterialEditText materialEditText) {
        updatePasswordVisibilityToggle(materialEditText);
    }

    public boolean rejectPasswordMutationIfBlocked() {
        if (!isPasswordMutationBlocked()) {
            return false;
        }
        d43.m4315(this, getString(R.string.pm_transfer_in_progress), 1);
        return true;
    }

    public boolean reloadDataIfRequired() {
        return reloadDataIfRequired(true);
    }

    public boolean reloadDataIfRequired(boolean z) {
        if (!this.dataReloadRequired) {
            return false;
        }
        if (isAuthenticatedAndResumed() && !this.transferOperationBusy && !this.dataLoading) {
            new LoadData(0, this, z).execute();
        }
        return true;
    }

    private void requestAuthentication(boolean z) {
        if (this.activityResumed && !isFinishing() && this.authenticationInProgress.compareAndSet(false, true)) {
            int incrementAndGet = this.authenticationAttemptGeneration.incrementAndGet();
            try {
                authenticate(new zp(incrementAndGet, 1, this, z));
            } catch (Exception e) {
                if (this.authenticationAttemptGeneration.get() == incrementAndGet) {
                    this.authenticationInProgress.set(false);
                }
                handlePasswordManagerStorageFailure(e);
            }
        }
    }

    public boolean requireAuthenticatedSession() {
        try {
        } catch (Exception e) {
            handlePasswordManagerStorageFailure(e);
        }
        if (this.authenticated.get() && PasswordManagerAuth.isPinSetUp(this) && PasswordManagerAuth.isAuthenticationValid(this)) {
            scheduleAuthenticationExpiry();
            return true;
        }
        expireAuthenticatedSession(true);
        return false;
    }

    public boolean requireCredentialGeneration(long j, Dialog dialog) {
        long j2 = rz0.f13245.f11413;
        if (j >= 0 && j == j2) {
            return true;
        }
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        handleCredentialMutation(j2);
        d43.m4315(this, getString(R.string.pm_credentials_changed_retry), 1);
        return false;
    }

    public boolean requireCurrentCredentialUi() {
        return requireCredentialGeneration(this.displayedCredentialMutationGeneration, null);
    }

    public static InputStream requirePasswordTransferInput(Context context, lx0 lx0Var) {
        FileInputStream m7012 = lx0Var.m7012();
        if (m7012 != null) {
            return m7012;
        }
        vk0.m9708(context.getString(R.string.invalid_file));
        return null;
    }

    public static lx0 requireReadablePasswordTransferFile(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            lx0 lx0Var = new lx0(str);
            if (!lx0Var.m7023()) {
                return lx0Var;
            }
        }
        vk0.m9708(context.getString(R.string.invalid_file));
        return null;
    }

    private void resetPasswordManagerAfterKeyFailure(mi1 mi1Var) {
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.1
            final /* synthetic */ mi1 val$dialog;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(mi1 mi1Var2, mi1 mi1Var22) {
                super(mi1Var22);
                r3 = mi1Var22;
            }

            @Override // i.xg0
            public Void doInBackground() {
                Context applicationContext = PasswordManagerActivity.this.getApplicationContext();
                LinkedHashMap linkedHashMap = rz0.O;
                Context applicationContext2 = applicationContext.getApplicationContext();
                synchronized (rz0.f13247) {
                    try {
                        PasswordDatabase.getInstance(applicationContext2).resetVaultAfterKeyFailure();
                        PasswordManagerAuth.resetAfterKeyFailure(applicationContext2);
                        rz0.m9055(rz0.f13245.f11413 + 1, Collections.EMPTY_LIST);
                    } catch (PasswordManagerStorageException e) {
                        rz0.m9033(e);
                        throw e;
                    }
                }
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r3) {
                r3.dismiss();
                PasswordManagerActivity.this.markCredentialsChanged();
                PasswordManagerActivity.this.clearPendingFileAction();
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(R.string.pm_reset_complete), 1);
                PasswordManagerActivity.this.recreate();
            }
        }.execute();
    }

    private void savePassword(PasswordEntry passwordEntry, String str, boolean z, mi1 mi1Var, MaterialEditText materialEditText, long j) {
        if (rejectPasswordMutationIfBlocked() || !requireAuthenticatedSession()) {
            return;
        }
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.15
            final /* synthetic */ mi1 val$dialog;
            final /* synthetic */ MaterialEditText val$duplicateUsernameInput;
            final /* synthetic */ PasswordEntry val$entry;
            final /* synthetic */ long val$expectedMutationGeneration;
            final /* synthetic */ boolean val$isEdit;
            final /* synthetic */ String val$password;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass15(mi1 mi1Var2, PasswordEntry passwordEntry2, long j2, String str2, boolean z2, mi1 mi1Var22, MaterialEditText materialEditText2) {
                super(mi1Var22);
                r3 = passwordEntry2;
                r4 = j2;
                r6 = str2;
                r7 = z2;
                r8 = mi1Var22;
                r9 = materialEditText2;
            }

            @Override // i.xg0
            public PasswordEntry doInBackground() {
                Context applicationContext;
                ly0 ly0Var;
                PasswordEntry findPassword;
                PasswordEntry passwordEntry2 = r3;
                long j2 = r4;
                passwordEntry2.setDecryptedPassword(r6);
                if (!r7 && TextUtils.isEmpty(passwordEntry2.getUsername())) {
                    long j22 = rz0.f13245.f11413;
                    Context applicationContext2 = PasswordManagerActivity.this.getApplicationContext();
                    String domain = passwordEntry2.getDomain();
                    String username = passwordEntry2.getUsername();
                    synchronized (rz0.f13247) {
                        try {
                            findPassword = PasswordDatabase.getInstance(applicationContext2.getApplicationContext()).findPassword(domain, username);
                        } catch (PasswordManagerStorageException e) {
                            rz0.m9033(e);
                            throw e;
                        }
                    }
                    if (findPassword != null) {
                        PasswordEntry copyForUpdate = findPassword.copyForUpdate();
                        copyForUpdate.setDomain(passwordEntry2.getDomain());
                        copyForUpdate.setUsername(passwordEntry2.getUsername());
                        copyForUpdate.setDecryptedPassword(passwordEntry2.getDecryptedPassword());
                        copyForUpdate.setNotes(passwordEntry2.getNotes());
                        copyForUpdate.setHttpsOnly(passwordEntry2.isHttpsOnly());
                        copyForUpdate.setModifiedTime(passwordEntry2.getModifiedTime());
                        passwordEntry2 = copyForUpdate;
                        j2 = j22;
                    }
                }
                if (r7) {
                    applicationContext = PasswordManagerActivity.this.getApplicationContext();
                    ly0Var = new ly0(0, passwordEntry2);
                } else {
                    long id = passwordEntry2.getId();
                    applicationContext = PasswordManagerActivity.this.getApplicationContext();
                    if (id <= 0) {
                        passwordEntry2.setId(((Long) rz0.m9034(applicationContext, -1L, new ly0(1, passwordEntry2))).longValue());
                        return passwordEntry2;
                    }
                    ly0Var = new ly0(0, passwordEntry2);
                }
                return passwordEntry2;
            }

            @Override // i.bb1
            public void onError2(Throwable th) {
                MaterialEditText materialEditText2;
                if (PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                    return;
                }
                if (th instanceof PasswordCredentialChangedException) {
                    PasswordManagerActivity.this.handleCredentialChangedAction(r8);
                } else if (!(th instanceof PasswordDuplicateCredentialException) || (materialEditText2 = r9) == null) {
                    super.onError2(th);
                } else {
                    PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                    passwordManagerActivity.setPasswordFieldError(materialEditText2, passwordManagerActivity.getString(R.string.record_already_exists));
                }
            }

            @Override // i.bb1
            public void onSuccess2(PasswordEntry passwordEntry2) {
                r8.dismiss();
                PasswordManagerActivity.this.markCredentialsChanged();
                PasswordManagerActivity.this.dataReloadRequired = true;
                if (PasswordManagerActivity.this.isAuthenticatedAndResumed()) {
                    PasswordManagerActivity.this.dismissCredentialBoundDialogs();
                    PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                    d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(R.string.success_action), 1);
                    PasswordManagerActivity.this.reloadDataIfRequired(false);
                }
            }
        }.execute();
    }

    public void scheduleAuthenticationExpiry() {
        this.authenticationHandler.removeCallbacks(this.authenticationExpiryRunnable);
        if (this.authenticated.get()) {
            try {
                long authenticationRemainingMs = PasswordManagerAuth.getAuthenticationRemainingMs(this);
                if (authenticationRemainingMs <= 0) {
                    expireAuthenticatedSession(true);
                } else {
                    this.authenticationHandler.postDelayed(this.authenticationExpiryRunnable, authenticationRemainingMs);
                }
            } catch (Exception e) {
                handlePasswordManagerStorageFailure(e);
            }
        }
    }

    public static void schedulePasswordClipboardClear(Context context, String str) {
        pendingClipboardOperationId = str;
        pendingClipboardExpiresAt = SystemClock.elapsedRealtime() + CLIPBOARD_CLEAR_DELAY_MS;
        new Handler(Looper.getMainLooper()).postDelayed(new y7(context.getApplicationContext(), 15), CLIPBOARD_CLEAR_DELAY_MS);
    }

    public void setAuthenticatedUiVisible(boolean z) {
        View view = this.passwordManagerContent;
        if (view != null) {
            view.setVisibility(z ? 0 : 4);
        }
        EFloatingActionButton eFloatingActionButton = this.fabAdd;
        if (eFloatingActionButton != null) {
            eFloatingActionButton.setVisibility(z ? 0 : 8);
        }
        if (!z) {
            this.dataLoadedForSession = false;
            clearAndCollapseCredentialSearch();
            closeOptionsMenu();
            Toolbar toolbar = this.toolbar;
            if (toolbar != null) {
                toolbar.dismissPopupMenus();
            }
        }
        updateLoadingUi();
        refreshOptionsMenu();
    }

    private void setMaterialEditTextLabel(MaterialEditText materialEditText, CharSequence charSequence) {
        materialEditText.setFloatingLabelText(charSequence);
    }

    public void setPasswordFieldError(MaterialEditText materialEditText, String str) {
        materialEditText.setError(str);
        materialEditText.requestFocus();
    }

    private void setPasswordFieldVisible(MaterialEditText materialEditText, boolean z) {
        boolean z2 = materialEditText.getKeyListener() == null;
        boolean isCursorVisible = materialEditText.isCursorVisible();
        boolean isLongClickable = materialEditText.isLongClickable();
        boolean isTextSelectable = materialEditText.isTextSelectable();
        Typeface typeface = materialEditText.getTypeface();
        int selectionEnd = materialEditText.getSelectionEnd();
        materialEditText.setInputType((z ? 144 : 128) | 524289);
        if (z2) {
            materialEditText.setKeyListener(null);
        }
        materialEditText.setTypeface(typeface);
        materialEditText.setCursorVisible(isCursorVisible);
        materialEditText.setLongClickable(isLongClickable);
        materialEditText.setTextIsSelectable(isTextSelectable);
        updatePasswordVisibilityToggle(materialEditText);
        if (materialEditText.getText() == null || selectionEnd < 0) {
            return;
        }
        materialEditText.setSelection(Math.min(selectionEnd, materialEditText.getText().length()));
    }

    private void setupPasswordVisibilityToggle(MaterialEditText materialEditText, ImageView imageView) {
        materialEditText.setTag(R.id.btn_password_visibility, imageView);
        imageView.setOnClickListener(new su1(this, materialEditText, 1));
        protectSensitiveAction(imageView);
        updatePasswordVisibilityToggle(materialEditText);
    }

    public static boolean shouldShowBiometricErrorBeforePin(int i2) {
        return (i2 == 13 || i2 == 10) ? false : true;
    }

    public static boolean shouldShowClipboardCopyFeedback() {
        return Build.VERSION.SDK_INT <= 32;
    }

    private void showAddEditDialog(PasswordEntry passwordEntry) {
        if (rejectPasswordMutationIfBlocked() || !requireAuthenticatedSession()) {
            return;
        }
        if (passwordEntry == null || requireCurrentCredentialUi()) {
            long j = passwordEntry == null ? -1L : this.displayedCredentialMutationGeneration;
            if (passwordEntry != null) {
                new bb1(this) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.13
                    final /* synthetic */ PasswordEntry val$existing;
                    final /* synthetic */ long val$expectedMutationGeneration;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass13(c01 this, PasswordEntry passwordEntry2, long j2) {
                        super(this);
                        r3 = passwordEntry2;
                        r4 = j2;
                    }

                    @Override // i.xg0
                    public String doInBackground() {
                        if (!r3.hasStoredPassword()) {
                            return "";
                        }
                        if (r3.hasDecryptedPassword()) {
                            return r3.getDecryptedPassword();
                        }
                        return null;
                    }

                    @Override // i.bb1
                    public void onSuccess2(String str) {
                        if (!PasswordManagerActivity.this.rejectPasswordMutationIfBlocked() && PasswordManagerActivity.this.requireAuthenticatedSession() && PasswordManagerActivity.this.requireCredentialGeneration(r4, null)) {
                            PasswordManagerActivity.this.showAddEditDialogInternal(r3, str, r4);
                        }
                    }
                }.execute();
            } else {
                showAddEditDialogInternal(null, null, -1L);
            }
        }
    }

    public void showAddEditDialogInternal(PasswordEntry passwordEntry, String str, long j) {
        mi1 mi1Var;
        if (rejectPasswordMutationIfBlocked() || !requireAuthenticatedSession()) {
            return;
        }
        boolean z = true;
        boolean z2 = passwordEntry != null;
        View inflate = getLayoutInflater().inflate(R.layout.dialog_add_edit_password, (ViewGroup) null);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.input_domain);
        MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.input_username);
        PasswordManagerPasswordEditText passwordManagerPasswordEditText = (PasswordManagerPasswordEditText) inflate.findViewById(R.id.input_password);
        passwordManagerPasswordEditText.setSensitiveClipboardHandler(new pu1(this, 2));
        MaterialEditText materialEditText3 = (MaterialEditText) inflate.findViewById(R.id.input_notes);
        ESwitch eSwitch = (ESwitch) inflate.findViewById(R.id.switch_https_only);
        if (passwordEntry != null && !passwordEntry.isHttpsOnly()) {
            z = false;
        }
        eSwitch.setChecked(z);
        protectSensitiveAction(eSwitch);
        TextView textView = (TextView) inflate.findViewById(R.id.btn_generate_password);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.btn_copy_domain);
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.btn_copy_username);
        setupPasswordVisibilityToggle(passwordManagerPasswordEditText, (ImageView) inflate.findViewById(R.id.btn_password_visibility));
        if (z2) {
            materialEditText.setText(passwordEntry.getDomain());
            materialEditText2.setText(passwordEntry.getUsername());
            if (str != null) {
                passwordManagerPasswordEditText.setText(str);
            }
            materialEditText3.setText(passwordEntry.getNotes());
        }
        configureGeneratePasswordButton(textView, passwordManagerPasswordEditText);
        mi1 build = new ei1(this).title(z2 ? R.string.pm_edit_password : R.string.pm_add_password).customView(inflate, false).cancelable(false).positiveText(R.string.action_save).negativeText(R.string.action_cancel).onPositive(new zw0(this, passwordEntry, materialEditText, materialEditText2, passwordManagerPasswordEditText, materialEditText3, eSwitch, j)).onNegative(new ao1(15)).autoDismiss(false).build();
        trackCredentialEditorDialog(build, passwordManagerPasswordEditText, z2);
        if (z2) {
            mi1Var = build;
            configureCredentialFieldCopyAction(materialEditText, imageView, j, mi1Var);
            configureCredentialFieldCopyAction(materialEditText2, imageView2, j, mi1Var);
        } else {
            mi1Var = build;
        }
        mi1Var.show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x019b, code lost:
    
        if (r0.getBoolean("has_iris", r2) != false) goto L154;
     */
    /* JADX WARN: Type inference failed for: r1v3, types: [i.uh, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void showBiometricPrompt(Runnable runnable) {
        String str;
        int i2 = this.authenticationAttemptGeneration.get();
        String string = getString(R.string.password_manager);
        String string2 = getString(R.string.pm_biometric_subtitle);
        String string3 = getString(R.string.pm_use_pin);
        if (TextUtils.isEmpty(string)) {
            str = "Title must be set and non-empty.";
        } else {
            if (!qk0.m8588(15)) {
                throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": BIOMETRIC_STRONG");
            }
            t80 t80Var = new t80(string, string2, string3, 4);
            Executor mainExecutor = ContextCompat.getMainExecutor(this);
            AnonymousClass2 anonymousClass2 = new rh() { // from class: acr.browser.lightning.activity.PasswordManagerActivity.2
                final /* synthetic */ int val$attemptGeneration;
                final /* synthetic */ Runnable val$onSuccess;

                public AnonymousClass2(int i22, Runnable runnable2) {
                    r2 = i22;
                    r3 = runnable2;
                }

                @Override // i.rh
                public void onAuthenticationError(int i22, CharSequence charSequence) {
                    if (PasswordManagerActivity.this.isCurrentAuthenticationAttempt(r2)) {
                        PasswordManagerActivity.this.activeBiometricPrompt = null;
                        if (PasswordManagerActivity.shouldShowBiometricErrorBeforePin(i22)) {
                            d43.m4315(PasswordManagerActivity.this, charSequence.toString(), 1);
                        }
                        PasswordManagerActivity.this.showPinDialog(r3);
                    }
                }

                @Override // i.rh
                public void onAuthenticationFailed() {
                }

                @Override // i.rh
                public void onAuthenticationSucceeded(sh shVar) {
                    if (PasswordManagerActivity.this.isCurrentAuthenticationAttempt(r2)) {
                        PasswordManagerActivity.this.activeBiometricPrompt = null;
                        r3.run();
                    }
                }
            };
            ?? obj = new Object();
            if (mainExecutor != null) {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                y63 viewModelStore = getViewModelStore();
                w63 defaultViewModelProviderFactory = getDefaultViewModelProviderFactory();
                jy m9995 = y21.m9995(this);
                viewModelStore.getClass();
                defaultViewModelProviderFactory.getClass();
                m9995.getClass();
                p7 p7Var = new p7(viewModelStore, defaultViewModelProviderFactory, m9995);
                KClass orCreateKotlinClass = a42.f2510.getOrCreateKotlinClass(wh.class);
                orCreateKotlinClass.getClass();
                String qualifiedName = orCreateKotlinClass.getQualifiedName();
                if (qualifiedName != null) {
                    wh whVar = (wh) p7Var.m8105(orCreateKotlinClass, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
                    obj.f14690 = true;
                    obj.f14691 = supportFragmentManager;
                    whVar.f15770 = mainExecutor;
                    whVar.f15771 = anonymousClass2;
                    this.activeBiometricPrompt = obj;
                    if (supportFragmentManager == null || supportFragmentManager.isStateSaved()) {
                        return;
                    }
                    oh ohVar = (oh) obj.f14691.findFragmentByTag("i.oh");
                    if (ohVar == null) {
                        boolean z = obj.f14690;
                        oh ohVar2 = new oh();
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("host_activity", z);
                        ohVar2.setArguments(bundle);
                        obj.f14691.beginTransaction().add(ohVar2, "i.oh").commitAllowingStateLoss();
                        obj.f14691.executePendingTransactions();
                        ohVar = ohVar2;
                    }
                    wh whVar2 = ohVar.f10722;
                    whVar2.f15765 = t80Var;
                    whVar2.m9799();
                    wh whVar3 = ohVar.f10722;
                    BiometricManager m8209 = ph.m8209(ohVar.requireContext().getApplicationContext());
                    if (Build.VERSION.SDK_INT >= 35 && m8209 != null) {
                        try {
                            qh.m8548(m8209, 65536);
                        } catch (SecurityException unused) {
                        }
                    }
                    whVar3.getClass();
                    whVar3.m9799();
                    wh whVar4 = ohVar.f10722;
                    whVar4.f15763 = null;
                    if (Build.VERSION.SDK_INT < 30) {
                        whVar4.f15765.getClass();
                        int i3 = 1;
                        while (true) {
                            if (i3 > 15) {
                                break;
                            }
                            if (i3 == 15) {
                                whVar4.f15763 = gi.m5575();
                                break;
                            }
                            i3 = (i3 << 1) | 1;
                        }
                    }
                    whVar4.m9799();
                    boolean m7659 = ohVar.m7659();
                    wh whVar5 = ohVar.f10722;
                    if (m7659) {
                        whVar5.f15767 = ohVar.getString(R.string.confirm_device_credential_password);
                    } else {
                        whVar5.f15767 = null;
                    }
                    Context context = ohVar.getContext();
                    if (Build.VERSION.SDK_INT == 29) {
                        Bundle arguments = ohVar.getArguments();
                        Context context2 = ohVar.getContext();
                        boolean z2 = false;
                        if (!arguments.getBoolean("has_fingerprint", (context2 == null || context2.getPackageManager() == null || !context2.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) ? false : true)) {
                            Bundle arguments2 = ohVar.getArguments();
                            Context context3 = ohVar.getContext();
                            if (!arguments2.getBoolean("has_face", (context3 == null || context3.getPackageManager() == null || !context3.getPackageManager().hasSystemFeature("android.hardware.biometrics.face")) ? false : true)) {
                                Bundle arguments3 = ohVar.getArguments();
                                Context context4 = ohVar.getContext();
                                if (context4 != null && context4.getPackageManager() != null && context4.getPackageManager().hasSystemFeature("android.hardware.biometrics.iris")) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    if (!ohVar.m7659() || new p7(new yr0(context, 2)).m8086(255) == 0) {
                        if (ohVar.f10722.f15762) {
                            ohVar.f10723.postDelayed(new nh(ohVar), 600L);
                            return;
                        } else {
                            ohVar.m7661();
                            return;
                        }
                    }
                    ohVar.f10722.f15757 = true;
                    ohVar.m7658();
                    return;
                }
                str = "Local and anonymous classes can not be ViewModels";
            } else {
                str = "Executor must not be null.";
            }
        }
        jk.m6316(str);
    }

    private void showChangePinDialog() {
        if (requireAuthenticatedSession()) {
            try {
                showSetupOrChangePinDialog(true, null);
            } catch (Exception e) {
                handlePasswordManagerStorageFailure(e);
            }
        }
    }

    public void showCredentialGroupBottomSheet(String str, List<PasswordEntry> list) {
        if (requireAuthenticatedSession() && requireCurrentCredentialUi() && !list.isEmpty()) {
            new CredentialGroupBottomSheet(this, str, new ArrayList(list)).show(this);
        }
    }

    private void showEncryptedExportPasswordDialog(String str) {
        if (!requireAuthenticatedSession() || this.fileActionPromptShowing) {
            return;
        }
        View inflate = getLayoutInflater().inflate(R.layout.dialog_password_export_password, (ViewGroup) null);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.input_export_password);
        MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.input_export_password_confirm);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.btn_export_password_visibility);
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.btn_export_password_confirm_visibility);
        setupPasswordVisibilityToggle(materialEditText, imageView);
        setupPasswordVisibilityToggle(materialEditText2, imageView2);
        mi1 build = new ei1(this).title(R.string.pm_export_encrypted).customView(inflate, false).cancelable(false).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).autoDismiss(false).onPositive(new g4(this, materialEditText, materialEditText2, str, 17)).onNegative(new ma1(this, materialEditText, materialEditText2, 13)).build();
        build.setOnDismissListener(new vu1(this, materialEditText, materialEditText2, build, 1));
        this.fileActionPromptShowing = true;
        trackOperationalDialog(build);
        build.show();
    }

    public void showGeneratedPasswordRecoveries() {
        if (isPasswordMutationBlocked() || !requireAuthenticatedSession()) {
            return;
        }
        new bb1(this) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.9
            public AnonymousClass9(c01 this) {
                super(this);
            }

            @Override // i.xg0
            public List<GeneratedPasswordRecovery> doInBackground() {
                return rz0.m8970(PasswordManagerActivity.this.getApplicationContext());
            }

            @Override // i.bb1
            public void onError2(Throwable th) {
                if (!PasswordManagerActivity.this.isAuthenticatedAndResumed() || PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                    return;
                }
                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                d43.m4315(passwordManagerActivity, passwordManagerActivity.getString(R.string.pm_generated_recovery_load_failed), 1);
            }

            @Override // i.bb1
            public void onSuccess2(List<GeneratedPasswordRecovery> list) {
                if (PasswordManagerActivity.this.isAuthenticatedAndResumed() && PasswordManagerActivity.this.requireAuthenticatedSession()) {
                    PasswordManagerActivity.this.showGeneratedPasswordRecoveryListDialog(list);
                }
            }
        }.execute();
    }

    public void showGeneratedPasswordRecoveryChanged(Dialog dialog) {
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        d43.m4315(this, getString(R.string.pm_generated_recovery_changed), 1);
        if (isAuthenticatedAndResumed() && requireAuthenticatedSession()) {
            showGeneratedPasswordRecoveries();
        }
    }

    private void showGeneratedPasswordRecoveryDetails(final GeneratedPasswordRecovery generatedPasswordRecovery) {
        if (requireAuthenticatedSession()) {
            View inflate = getLayoutInflater().inflate(R.layout.dialog_add_edit_password, (ViewGroup) null);
            MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.input_domain);
            MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.input_username);
            PasswordManagerPasswordEditText passwordManagerPasswordEditText = (PasswordManagerPasswordEditText) inflate.findViewById(R.id.input_password);
            MaterialEditText materialEditText3 = (MaterialEditText) inflate.findViewById(R.id.input_notes);
            ESwitch eSwitch = (ESwitch) inflate.findViewById(R.id.switch_https_only);
            TextView textView = (TextView) inflate.findViewById(R.id.btn_generate_password);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.btn_copy_domain);
            ImageView imageView2 = (ImageView) inflate.findViewById(R.id.btn_copy_username);
            ImageView imageView3 = (ImageView) inflate.findViewById(R.id.btn_password_visibility);
            materialEditText.setText(generatedPasswordRecovery.getTarget());
            final int i2 = 0;
            materialEditText.setEnabled(false);
            materialEditText2.setText(generatedPasswordRecovery.getUsername());
            materialEditText2.setEnabled(false);
            passwordManagerPasswordEditText.setText(generatedPasswordRecovery.getPassword());
            setupPasswordVisibilityToggle(passwordManagerPasswordEditText, imageView3);
            setPasswordFieldVisible(passwordManagerPasswordEditText, false);
            passwordManagerPasswordEditText.setKeyListener(null);
            passwordManagerPasswordEditText.setCursorVisible(false);
            passwordManagerPasswordEditText.setLongClickable(false);
            passwordManagerPasswordEditText.setTextIsSelectable(false);
            materialEditText3.setText(getString(R.string.pm_generated_recovery_description) + "\n" + formatGeneratedPasswordRecoveryExpiry(generatedPasswordRecovery));
            materialEditText3.setEnabled(false);
            eSwitch.setChecked(generatedPasswordRecovery.isHttpsOnly());
            eSwitch.setEnabled(false);
            textView.setVisibility(8);
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
            final int i3 = 1;
            ei1 onNeutral = new ei1(this).title(R.string.pm_generated_recovery).customView(inflate, false).canceledOnTouchOutside(false).autoDismiss(false).positiveText(R.string.pm_generated_recovery_save).neutralText(R.string.pm_copy_password).negativeText(R.string.action_delete).onPositive(new li1(this) { // from class: i.wu1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ PasswordManagerActivity f15912;

                {
                    this.f15912 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i4 = i2;
                    GeneratedPasswordRecovery generatedPasswordRecovery2 = generatedPasswordRecovery;
                    PasswordManagerActivity passwordManagerActivity = this.f15912;
                    if (i4 == 0) {
                        passwordManagerActivity.lambda$showGeneratedPasswordRecoveryDetails$22(generatedPasswordRecovery2, mi1Var, m30Var);
                    } else if (i4 != 1) {
                        passwordManagerActivity.lambda$showGeneratedPasswordRecoveryDetails$24(generatedPasswordRecovery2, mi1Var, m30Var);
                    } else {
                        passwordManagerActivity.lambda$showGeneratedPasswordRecoveryDetails$23(generatedPasswordRecovery2, mi1Var, m30Var);
                    }
                }
            }).onNeutral(new li1(this) { // from class: i.wu1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ PasswordManagerActivity f15912;

                {
                    this.f15912 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i4 = i3;
                    GeneratedPasswordRecovery generatedPasswordRecovery2 = generatedPasswordRecovery;
                    PasswordManagerActivity passwordManagerActivity = this.f15912;
                    if (i4 == 0) {
                        passwordManagerActivity.lambda$showGeneratedPasswordRecoveryDetails$22(generatedPasswordRecovery2, mi1Var, m30Var);
                    } else if (i4 != 1) {
                        passwordManagerActivity.lambda$showGeneratedPasswordRecoveryDetails$24(generatedPasswordRecovery2, mi1Var, m30Var);
                    } else {
                        passwordManagerActivity.lambda$showGeneratedPasswordRecoveryDetails$23(generatedPasswordRecovery2, mi1Var, m30Var);
                    }
                }
            });
            final int i4 = 2;
            mi1 build = onNeutral.onNegative(new li1(this) { // from class: i.wu1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ PasswordManagerActivity f15912;

                {
                    this.f15912 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i42 = i4;
                    GeneratedPasswordRecovery generatedPasswordRecovery2 = generatedPasswordRecovery;
                    PasswordManagerActivity passwordManagerActivity = this.f15912;
                    if (i42 == 0) {
                        passwordManagerActivity.lambda$showGeneratedPasswordRecoveryDetails$22(generatedPasswordRecovery2, mi1Var, m30Var);
                    } else if (i42 != 1) {
                        passwordManagerActivity.lambda$showGeneratedPasswordRecoveryDetails$24(generatedPasswordRecovery2, mi1Var, m30Var);
                    } else {
                        passwordManagerActivity.lambda$showGeneratedPasswordRecoveryDetails$23(generatedPasswordRecovery2, mi1Var, m30Var);
                    }
                }
            }).build();
            trackCredentialEditorDialog(build, passwordManagerPasswordEditText, false);
            build.show();
        }
    }

    public void showGeneratedPasswordRecoveryListDialog(List<GeneratedPasswordRecovery> list) {
        ei1 negativeText;
        if (requireAuthenticatedSession()) {
            if (list.isEmpty()) {
                negativeText = new ei1(this).title(R.string.pm_generated_recovery).content(R.string.pm_generated_recovery_empty).positiveText(R.string.action_ok);
            } else {
                CharSequence[] charSequenceArr = new CharSequence[list.size()];
                DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(2, 3, Locale.getDefault());
                for (int i2 = 0; i2 < list.size(); i2++) {
                    charSequenceArr[i2] = formatGeneratedPasswordRecovery(list.get(i2), dateTimeInstance);
                }
                negativeText = new ei1(this).title(R.string.pm_generated_recovery).content(R.string.pm_generated_recovery_description).items(charSequenceArr).itemsCallback(new hu0(27, this, list)).negativeText(R.string.action_cancel);
            }
            mi1 build = negativeText.build();
            trackGeneratedRecoveryDialog(build);
            build.show();
        }
    }

    private void showGeneratedPasswordRecoverySaveDialog(GeneratedPasswordRecovery generatedPasswordRecovery) {
        if (rejectPasswordMutationIfBlocked() || !requireAuthenticatedSession()) {
            return;
        }
        long j = this.displayedCredentialMutationGeneration;
        if (requireCredentialGeneration(j, null)) {
            View inflate = getLayoutInflater().inflate(R.layout.dialog_add_edit_password, (ViewGroup) null);
            MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.input_domain);
            MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.input_username);
            PasswordManagerPasswordEditText passwordManagerPasswordEditText = (PasswordManagerPasswordEditText) inflate.findViewById(R.id.input_password);
            MaterialEditText materialEditText3 = (MaterialEditText) inflate.findViewById(R.id.input_notes);
            ESwitch eSwitch = (ESwitch) inflate.findViewById(R.id.switch_https_only);
            TextView textView = (TextView) inflate.findViewById(R.id.btn_generate_password);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.btn_copy_domain);
            ImageView imageView2 = (ImageView) inflate.findViewById(R.id.btn_copy_username);
            ImageView imageView3 = (ImageView) inflate.findViewById(R.id.btn_password_visibility);
            materialEditText.setText(generatedPasswordRecovery.getTarget());
            materialEditText.setEnabled(false);
            materialEditText2.setText(generatedPasswordRecovery.getUsername());
            passwordManagerPasswordEditText.setText(generatedPasswordRecovery.getPassword());
            setupPasswordVisibilityToggle(passwordManagerPasswordEditText, imageView3);
            setPasswordFieldVisible(passwordManagerPasswordEditText, false);
            passwordManagerPasswordEditText.setKeyListener(null);
            passwordManagerPasswordEditText.setCursorVisible(false);
            passwordManagerPasswordEditText.setLongClickable(false);
            passwordManagerPasswordEditText.setTextIsSelectable(false);
            materialEditText3.setVisibility(8);
            eSwitch.setChecked(generatedPasswordRecovery.isHttpsOnly());
            textView.setVisibility(8);
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
            protectSensitiveAction(eSwitch);
            mi1 build = new ei1(this).title(R.string.pm_generated_recovery_save).customView(inflate, false).cancelable(false).autoDismiss(false).positiveText(R.string.action_save).negativeText(R.string.action_cancel).onPositive(new vr0(this, generatedPasswordRecovery, materialEditText2, passwordManagerPasswordEditText, eSwitch, j)).onNegative(new ao1(11)).build();
            trackCredentialEditorDialog(build, passwordManagerPasswordEditText, true);
            build.show();
        }
    }

    public void showImportPasswordDialog(String str) {
        if (!requireAuthenticatedSession() || this.fileActionPromptShowing) {
            return;
        }
        this.pendingFilePath = null;
        View inflate = getLayoutInflater().inflate(R.layout.dialog_password_export_password, (ViewGroup) null);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.input_export_password);
        MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.input_export_password_confirm);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.btn_export_password_visibility);
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.btn_export_password_confirm_visibility);
        setMaterialEditTextLabel(materialEditText, getString(R.string.pm_import_password));
        materialEditText2.setVisibility(8);
        imageView2.setVisibility(8);
        setupPasswordVisibilityToggle(materialEditText, imageView);
        mi1 build = new ei1(this).title(R.string.pm_import_password).customView(inflate, false).cancelable(false).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).autoDismiss(false).onPositive(new ma1(this, materialEditText, str, 12)).onNegative(new hu0(28, this, materialEditText)).build();
        build.setOnDismissListener(new xu1(this, materialEditText, build, 1));
        this.fileActionPromptShowing = true;
        trackOperationalDialog(build);
        build.show();
    }

    public void showItemActionsPopup(View view, PasswordEntry passwordEntry) {
        if (requireAuthenticatedSession() && requireCurrentCredentialUi()) {
            List<Integer> credentialActionIds = credentialActionIds(passwordEntry);
            PopupMenu popupMenu = new PopupMenu(this, view);
            for (int i2 = 0; i2 < credentialActionIds.size(); i2++) {
                int intValue = credentialActionIds.get(i2).intValue();
                popupMenu.getMenu().add(0, intValue, i2, credentialActionLabel(intValue));
            }
            popupMenu.setOnMenuItemClickListener(new ma1(this, credentialActionIds, passwordEntry, 11));
            popupMenu.show();
        }
    }

    public void showPasswordDetails(PasswordEntry passwordEntry) {
        if (requireAuthenticatedSession() && requireCurrentCredentialUi()) {
            new bb1(this) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.21
                final /* synthetic */ PasswordEntry val$entry;
                final /* synthetic */ long val$expectedMutationGeneration;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass21(c01 this, PasswordEntry passwordEntry2, long j) {
                    super(this);
                    r3 = passwordEntry2;
                    r4 = j;
                }

                @Override // i.xg0
                public String doInBackground() {
                    if (!r3.hasStoredPassword()) {
                        return "";
                    }
                    if (r3.hasDecryptedPassword()) {
                        return r3.getDecryptedPassword();
                    }
                    return null;
                }

                @Override // i.bb1
                public void onSuccess2(String str) {
                    if (PasswordManagerActivity.this.requireAuthenticatedSession() && PasswordManagerActivity.this.requireCredentialGeneration(r4, null)) {
                        PasswordManagerActivity.this.showPasswordDetailsDialog(r3, str, r4);
                    }
                }
            }.execute();
        }
    }

    public void showPasswordDetailsDialog(final PasswordEntry passwordEntry, final String str, final long j) {
        long j2;
        if (requireAuthenticatedSession()) {
            View inflate = getLayoutInflater().inflate(R.layout.dialog_add_edit_password, (ViewGroup) null);
            final MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.input_domain);
            final MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.input_username);
            final PasswordManagerPasswordEditText passwordManagerPasswordEditText = (PasswordManagerPasswordEditText) inflate.findViewById(R.id.input_password);
            passwordManagerPasswordEditText.setSensitiveClipboardHandler(new pu1(this, 2));
            final MaterialEditText materialEditText3 = (MaterialEditText) inflate.findViewById(R.id.input_notes);
            final ESwitch eSwitch = (ESwitch) inflate.findViewById(R.id.switch_https_only);
            eSwitch.setChecked(passwordEntry.isHttpsOnly());
            eSwitch.setEnabled(false);
            protectSensitiveAction(eSwitch);
            final TextView textView = (TextView) inflate.findViewById(R.id.btn_generate_password);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.btn_copy_domain);
            ImageView imageView2 = (ImageView) inflate.findViewById(R.id.btn_copy_username);
            final ImageView imageView3 = (ImageView) inflate.findViewById(R.id.btn_password_visibility);
            setupPasswordVisibilityToggle(passwordManagerPasswordEditText, imageView3);
            final KeyListener keyListener = passwordManagerPasswordEditText.getKeyListener();
            final int inputType = passwordManagerPasswordEditText.getInputType();
            configureGeneratePasswordButton(textView, passwordManagerPasswordEditText);
            boolean hasStoredPassword = passwordEntry.hasStoredPassword();
            bindPasswordDetailsReadOnly(passwordEntry, str, materialEditText, materialEditText2, passwordManagerPasswordEditText, materialEditText3, textView, imageView3);
            final boolean[] zArr = {false};
            ei1 onPositive = new ei1(this).title(passwordEntry.getDomain()).customView(inflate, false).canceledOnTouchOutside(false).autoDismiss(false).positiveText(R.string.action_edit).negativeText(R.string.action_cancel).onNegative(new ao1(10)).onPositive(new li1() { // from class: i.mu1
                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    PasswordManagerActivity.this.lambda$showPasswordDetailsDialog$51(j, zArr, passwordEntry, str, materialEditText, materialEditText2, passwordManagerPasswordEditText, materialEditText3, eSwitch, textView, imageView3, keyListener, inputType, mi1Var, m30Var);
                }
            });
            if (!hasStoredPassword || str == null) {
                j2 = j;
            } else {
                j2 = j;
                onPositive.neutralText(R.string.pm_copy_password).onNeutral(new oc0(this, j2, str));
            }
            mi1 build = onPositive.build();
            long j3 = j2;
            configureCredentialFieldCopyAction(materialEditText, imageView, j3, build);
            configureCredentialFieldCopyAction(materialEditText2, imageView2, j3, build);
            trackCredentialEditorDialog(build, passwordManagerPasswordEditText, true);
            build.show();
        }
    }

    private void showPasswordManagerResetDialog() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        mi1 build = new ei1(this).title(R.string.pm_reset_password_manager_title).content(R.string.pm_reset_password_manager_message).cancelable(false).positiveText(R.string.reset).negativeText(R.string.close).onPositive(new pu1(this, 4)).onNegative(new pu1(this, 5)).autoDismiss(false).build();
        build.setOnDismissListener(new qu1(this, build, 2));
        trackOperationalDialog(build);
        build.show();
    }

    private void showPasswordManagerSettingsDialog() {
        if (requireAuthenticatedSession()) {
            View inflate = getLayoutInflater().inflate(R.layout.dialog_password_manager_settings, (ViewGroup) null);
            ESwitch eSwitch = (ESwitch) inflate.findViewById(R.id.switch_password_manager_enabled);
            ESwitch eSwitch2 = (ESwitch) inflate.findViewById(R.id.switch_system_autofill_enabled);
            ESwitch eSwitch3 = (ESwitch) inflate.findViewById(R.id.switch_password_manager_biometric);
            ESwitch eSwitch4 = (ESwitch) inflate.findViewById(R.id.switch_password_manager_lock_on_pause);
            eSwitch.setChecked(d43.m4567(getApplicationContext()).f11206);
            final int i2 = 0;
            eSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.nu1

                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                public final /* synthetic */ PasswordManagerActivity f10377;

                {
                    this.f10377 = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i3 = i2;
                    PasswordManagerActivity passwordManagerActivity = this.f10377;
                    if (i3 == 0) {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$17(compoundButton, z);
                        return;
                    }
                    if (i3 == 1) {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$18(compoundButton, z);
                    } else if (i3 != 2) {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$20(compoundButton, z);
                    } else {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$19(compoundButton, z);
                    }
                }
            });
            eSwitch2.setChecked(d43.m4567(getApplicationContext()).f11203);
            final int i3 = 1;
            eSwitch2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.nu1

                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                public final /* synthetic */ PasswordManagerActivity f10377;

                {
                    this.f10377 = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i32 = i3;
                    PasswordManagerActivity passwordManagerActivity = this.f10377;
                    if (i32 == 0) {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$17(compoundButton, z);
                        return;
                    }
                    if (i32 == 1) {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$18(compoundButton, z);
                    } else if (i32 != 2) {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$20(compoundButton, z);
                    } else {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$19(compoundButton, z);
                    }
                }
            });
            boolean isBiometricAvailable = isBiometricAvailable();
            eSwitch3.setVisibility(isBiometricAvailable ? 0 : 8);
            if (isBiometricAvailable) {
                try {
                    eSwitch3.setChecked(PasswordManagerAuth.isBiometricEnabled(getApplicationContext()));
                } catch (Exception e) {
                    handlePasswordManagerStorageFailure(e);
                    return;
                }
            }
            eSwitch4.setChecked(PasswordManagerAuth.isLockOnPauseEnabled(getApplicationContext()));
            final int i4 = 2;
            eSwitch3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.nu1

                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                public final /* synthetic */ PasswordManagerActivity f10377;

                {
                    this.f10377 = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i32 = i4;
                    PasswordManagerActivity passwordManagerActivity = this.f10377;
                    if (i32 == 0) {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$17(compoundButton, z);
                        return;
                    }
                    if (i32 == 1) {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$18(compoundButton, z);
                    } else if (i32 != 2) {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$20(compoundButton, z);
                    } else {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$19(compoundButton, z);
                    }
                }
            });
            protectSensitiveAction(eSwitch3);
            final int i5 = 3;
            eSwitch4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.nu1

                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                public final /* synthetic */ PasswordManagerActivity f10377;

                {
                    this.f10377 = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i32 = i5;
                    PasswordManagerActivity passwordManagerActivity = this.f10377;
                    if (i32 == 0) {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$17(compoundButton, z);
                        return;
                    }
                    if (i32 == 1) {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$18(compoundButton, z);
                    } else if (i32 != 2) {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$20(compoundButton, z);
                    } else {
                        passwordManagerActivity.lambda$showPasswordManagerSettingsDialog$19(compoundButton, z);
                    }
                }
            });
            mi1 build = new ei1(this).title(R.string.settings).customView(inflate, false).positiveText(R.string.action_ok).build();
            trackOperationalDialog(build);
            build.show();
        }
    }

    public void showPinDialog(Runnable runnable) {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_pin_entry, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.title);
        TextView textView2 = (TextView) inflate.findViewById(R.id.subtitle);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.input_pin);
        MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.input_pin_confirm);
        TextView textView3 = (TextView) inflate.findViewById(R.id.btn_use_biometric);
        View findViewById = inflate.findViewById(R.id.switch_biometric);
        textView.setText(R.string.pm_enter_pin);
        textView2.setText(R.string.pm_enter_your_pin);
        textView2.setVisibility(0);
        setMaterialEditTextLabel(materialEditText, getString(R.string.pm_pin_hint));
        materialEditText2.setVisibility(8);
        findViewById.setVisibility(8);
        clearPinFieldErrors(materialEditText);
        try {
            if (PasswordManagerAuth.isBiometricEnabled(this) && isBiometricAvailable()) {
                textView3.setVisibility(0);
            } else {
                textView3.setVisibility(8);
            }
            mi1 build = new ei1(this).customView(inflate, false).cancelable(false).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).onPositive(new ma1(this, materialEditText, runnable, 10)).onNegative(new pu1(this, 3)).autoDismiss(false).build();
            textView3.setOnClickListener(new k4(this, build, runnable, 19));
            protectSensitiveAction(textView3);
            build.setOnDismissListener(new xu1(this, materialEditText, build, 0));
            trackOperationalDialog(build);
            build.show();
        } catch (Exception e) {
            handlePasswordManagerStorageFailure(e);
        }
    }

    private void showPlaintextExportWarning(String str) {
        if (!requireAuthenticatedSession() || this.fileActionPromptShowing) {
            return;
        }
        mi1 build = new ei1(this).title(R.string.pm_export_warning_title).content(R.string.pm_export_warning_message).cancelable(false).positiveText(R.string.pm_export_unencrypted).negativeText(R.string.action_cancel).onPositive(new hu0(26, this, str)).onNegative(new pu1(this, 1)).build();
        build.setOnDismissListener(new qu1(this, build, 1));
        this.fileActionPromptShowing = true;
        trackOperationalDialog(build);
        build.show();
    }

    private void showSetupOrChangePinDialog(final boolean z, final Runnable runnable) {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_pin_entry, (ViewGroup) null);
        final TextView textView = (TextView) inflate.findViewById(R.id.title);
        final TextView textView2 = (TextView) inflate.findViewById(R.id.subtitle);
        final MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.input_pin);
        final MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.input_pin_confirm);
        TextView textView3 = (TextView) inflate.findViewById(R.id.btn_use_biometric);
        final ESwitch eSwitch = (ESwitch) inflate.findViewById(R.id.switch_biometric);
        textView3.setVisibility(8);
        final boolean isBiometricAvailable = isBiometricAvailable();
        try {
            eSwitch.setChecked(isBiometricAvailable && PasswordManagerAuth.isBiometricEnabled(this));
            final AtomicBoolean atomicBoolean = new AtomicBoolean(z);
            final AtomicReference atomicReference = new AtomicReference();
            final int i2 = this.authenticationAttemptGeneration.get();
            updatePinSetupOrChangeDialogUi(z, atomicBoolean.get(), textView, textView2, materialEditText, materialEditText2, eSwitch, isBiometricAvailable);
            mi1 build = new ei1(this).customView(inflate, false).cancelable(false).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).onPositive(new li1() { // from class: i.uu1
                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    PasswordManagerActivity.this.lambda$showSetupOrChangePinDialog$14(materialEditText, materialEditText2, atomicBoolean, i2, atomicReference, textView, textView2, eSwitch, isBiometricAvailable, z, runnable, mi1Var, m30Var);
                }
            }).onNegative(new me(2, this, z)).autoDismiss(false).build();
            build.setOnDismissListener(new vu1(this, materialEditText, materialEditText2, build, 0));
            trackOperationalDialog(build);
            build.show();
        } catch (Exception e) {
            handlePasswordManagerStorageFailure(e);
        }
    }

    public static void sortPasswordEntriesForUi(List<PasswordEntry> list) {
        Collections.sort(list, PasswordEntryComparator.BY_HOST_AND_USERNAME);
    }

    public static void sortPasswordGroupEntriesForUi(List<PasswordEntry> list) {
        Collections.sort(list, PasswordEntryComparator.BY_USERNAME);
    }

    private void startExport() {
        if (this.dataLoading || isPasswordMutationBlocked() || !requireAuthenticatedSession()) {
            return;
        }
        PasswordListAdapter passwordListAdapter = this.adapter;
        if (passwordListAdapter == null || passwordListAdapter.getItemOriginalCount() == 0) {
            d43.m4244(this, getString(R.string.nothing_to_export), 1);
            return;
        }
        mi1 build = new ei1(this).title(R.string.pm_export_format_title).items(getString(R.string.pm_export_encrypted), getString(R.string.pm_export_plaintext_tsv)).itemsCallbackSingleChoice(0, new ao1(13)).positiveText(R.string.action_ok).negativeText(R.string.action_cancel).onPositive(new pu1(this, 0)).build();
        trackOperationalDialog(build);
        build.show();
    }

    private void startImport() {
        if (this.dataLoading || isPasswordMutationBlocked() || !requireAuthenticatedSession()) {
            return;
        }
        beginPendingPickerRequest(1, 0, new long[0]);
        try {
            startActivityForResult(new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipForegroundColor).putExtra("extra_file_extensions", new String[]{"1dmpw", "tsv", "csv"}), 129);
        } catch (Throwable th) {
            clearPendingFileAction();
            throw th;
        }
    }

    private void submitGeneratedPasswordRecovery(GeneratedPasswordRecovery generatedPasswordRecovery, MaterialEditText materialEditText, MaterialEditText materialEditText2, ESwitch eSwitch, mi1 mi1Var, long j) {
        int i2;
        if (!rejectPasswordMutationIfBlocked() && requireAuthenticatedSession() && requireCredentialGeneration(j, mi1Var)) {
            materialEditText.setError(null);
            String m9734 = materialEditText.getText() == null ? "" : vs1.m9734(materialEditText);
            if (m9734.length() > 500 || !PasswordCredentialLimits.isWellFormedUtf16(m9734)) {
                i2 = R.string.pm_username_invalid_text;
            } else {
                if (findCredentialByDomainAndUsername(generatedPasswordRecovery.getTarget(), m9734) == null) {
                    if (!TextUtils.equals(materialEditText2.getText() == null ? "" : materialEditText2.getText().toString(), generatedPasswordRecovery.getPassword())) {
                        d43.m4315(this, getString(R.string.pm_generated_recovery_password_mismatch), 1);
                        mi1Var.dismiss();
                        return;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    PasswordEntry passwordEntry = new PasswordEntry();
                    passwordEntry.setDomain(generatedPasswordRecovery.getTarget());
                    passwordEntry.setUsername(m9734);
                    passwordEntry.setDecryptedPassword(generatedPasswordRecovery.getPassword());
                    passwordEntry.setNotes("");
                    passwordEntry.setHttpsOnly(eSwitch.isChecked());
                    passwordEntry.setCreatedTime(currentTimeMillis);
                    passwordEntry.setModifiedTime(currentTimeMillis);
                    new bb1(mi1Var) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.11
                        final /* synthetic */ PasswordEntry val$destination;
                        final /* synthetic */ mi1 val$dialog;
                        final /* synthetic */ long val$expectedMutationGeneration;
                        final /* synthetic */ MaterialEditText val$inputUsername;
                        final /* synthetic */ GeneratedPasswordRecovery val$recovery;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass11(mi1 mi1Var2, GeneratedPasswordRecovery generatedPasswordRecovery2, PasswordEntry passwordEntry2, long j2, mi1 mi1Var22, MaterialEditText materialEditText3) {
                            super(mi1Var22);
                            r3 = generatedPasswordRecovery2;
                            r4 = passwordEntry2;
                            r5 = j2;
                            r7 = mi1Var22;
                            r8 = materialEditText3;
                        }

                        @Override // i.xg0
                        public Long doInBackground() {
                            return (Long) rz0.m9034(PasswordManagerActivity.this.getApplicationContext(), r5, new oc0(r3.getId(), r3.getBindingId(), r4));
                        }

                        @Override // i.bb1
                        public void onError2(Throwable th) {
                            if (!PasswordManagerActivity.this.isAuthenticatedAndResumed() || PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                                return;
                            }
                            if (th instanceof PasswordCredentialChangedException) {
                                PasswordManagerActivity.this.showGeneratedPasswordRecoveryChanged(r7);
                                return;
                            }
                            if (th instanceof PasswordDuplicateCredentialException) {
                                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                                passwordManagerActivity.setPasswordFieldError(r8, passwordManagerActivity.getString(R.string.record_already_exists));
                            } else {
                                if (!(th instanceof GeneratedPasswordRecoveryMismatchException)) {
                                    super.onError2(th);
                                    return;
                                }
                                r7.dismiss();
                                PasswordManagerActivity passwordManagerActivity2 = PasswordManagerActivity.this;
                                d43.m4315(passwordManagerActivity2, passwordManagerActivity2.getString(R.string.pm_generated_recovery_password_mismatch), 1);
                            }
                        }

                        @Override // i.bb1
                        public void onSuccess2(Long l) {
                            r7.dismiss();
                            PasswordManagerActivity.this.markCredentialsChanged();
                            PasswordManagerActivity.this.dataReloadRequired = true;
                            if (PasswordManagerActivity.this.isAuthenticatedAndResumed()) {
                                PasswordManagerActivity.this.dismissCredentialBoundDialogs();
                                PasswordManagerActivity passwordManagerActivity = PasswordManagerActivity.this;
                                d43.m4244(passwordManagerActivity, passwordManagerActivity.getString(R.string.success_action), 1);
                                PasswordManagerActivity.this.reloadDataIfRequired(false);
                            }
                        }
                    }.execute();
                    return;
                }
                i2 = R.string.record_already_exists;
            }
            setPasswordFieldError(materialEditText3, getString(i2));
        }
    }

    private void submitPasswordDialogEntry(PasswordEntry passwordEntry, MaterialEditText materialEditText, MaterialEditText materialEditText2, MaterialEditText materialEditText3, MaterialEditText materialEditText4, ESwitch eSwitch, mi1 mi1Var, long j) {
        int i2;
        String string;
        int i3;
        if (rejectPasswordMutationIfBlocked() || !requireAuthenticatedSession()) {
            return;
        }
        boolean z = passwordEntry != null;
        if (!z || requireCredentialGeneration(j, mi1Var)) {
            String m9734 = materialEditText.getText() != null ? vs1.m9734(materialEditText) : "";
            String m97342 = materialEditText2.getText() != null ? vs1.m9734(materialEditText2) : "";
            String obj = materialEditText3.getText() != null ? materialEditText3.getText().toString() : "";
            String m97343 = materialEditText4.getText() != null ? vs1.m9734(materialEditText4) : "";
            clearPasswordFieldErrors(materialEditText, materialEditText2, materialEditText3, materialEditText4);
            if (!TextUtils.isEmpty(m9734)) {
                if (TextUtils.isEmpty(m97342) && TextUtils.isEmpty(obj)) {
                    i2 = R.string.pm_username_or_password_required;
                } else if (m97342.length() > 500 || !PasswordCredentialLimits.isWellFormedUtf16(m97342)) {
                    i2 = R.string.pm_username_invalid_text;
                } else {
                    if (obj.length() > 500 || !PasswordCredentialLimits.isWellFormedUtf16(obj)) {
                        setPasswordFieldError(materialEditText3, getString(R.string.pm_password_invalid_text));
                        return;
                    }
                    if (m97343.length() > 10000 || !PasswordCredentialLimits.isWellFormedUtf16(m97343)) {
                        string = getString(R.string.pm_notes_invalid_text);
                        materialEditText = materialEditText4;
                        setPasswordFieldError(materialEditText, string);
                    }
                    if (!z || !TextUtils.equals(m9734, passwordEntry.getDomain())) {
                        m9734 = PasswordCredentialTarget.normalizeUserInput(m9734);
                    }
                    if (m9734 == null) {
                        i3 = R.string.pm_invalid_domain;
                    } else {
                        if (z || TextUtils.isEmpty(m97342) || findCredentialByDomainAndUsername(m9734, m97342) == null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            PasswordEntry copyForUpdate = z ? passwordEntry.copyForUpdate() : new PasswordEntry();
                            copyForUpdate.setDomain(m9734);
                            copyForUpdate.setUsername(m97342);
                            copyForUpdate.setNotes(m97343);
                            copyForUpdate.setHttpsOnly(eSwitch.isChecked());
                            copyForUpdate.setModifiedTime(currentTimeMillis);
                            if (z) {
                                copyForUpdate.setCreatedTime(passwordEntry.getCreatedTime());
                            } else {
                                copyForUpdate.setCreatedTime(currentTimeMillis);
                            }
                            savePassword(copyForUpdate, obj, z, mi1Var, materialEditText2, j);
                            return;
                        }
                        i2 = R.string.record_already_exists;
                    }
                }
                setPasswordFieldError(materialEditText2, getString(i2));
                return;
            }
            i3 = R.string.pm_domain_required;
            string = getString(i3);
            setPasswordFieldError(materialEditText, string);
        }
    }

    private void switchPasswordDetailsDialogToEdit(mi1 mi1Var, PasswordEntry passwordEntry, String str, MaterialEditText materialEditText, MaterialEditText materialEditText2, MaterialEditText materialEditText3, MaterialEditText materialEditText4, ESwitch eSwitch, TextView textView, ImageView imageView, KeyListener keyListener, int i2) {
        if (requireAuthenticatedSession()) {
            mi1Var.setTitle(R.string.pm_edit_password);
            mi1Var.m7280(m30.f9336, mi1Var.getContext().getText(R.string.action_save));
            mi1Var.m7280(m30.f9337, null);
            clearPasswordFieldErrors(materialEditText, materialEditText2, materialEditText3, materialEditText4);
            materialEditText.setEnabled(true);
            materialEditText2.setEnabled(true);
            materialEditText3.setVisibility(0);
            imageView.setVisibility(0);
            materialEditText3.setEnabled(true);
            materialEditText3.setKeyListener(keyListener);
            setPasswordFieldVisible(materialEditText3, (i2 & 144) == 144);
            if (str == null) {
                str = "";
            }
            materialEditText3.setText(str);
            materialEditText3.setCursorVisible(true);
            materialEditText3.setLongClickable(true);
            materialEditText3.setTextIsSelectable(false);
            materialEditText3.setSelection(materialEditText3.length());
            materialEditText4.setEnabled(true);
            eSwitch.setEnabled(true);
            textView.setVisibility(0);
        }
    }

    private static List<PasswordTsvCodec.Record> toPasswordTransferRecords(List<PasswordEntry> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (PasswordEntry passwordEntry : list) {
            String normalizeStoredTarget = PasswordCredentialTarget.normalizeStoredTarget(passwordEntry.getDomain());
            if (normalizeStoredTarget == null) {
                jw0.m6367("Password export encountered an invalid credential target");
                return null;
            }
            String username = passwordEntry.getUsername();
            String str = "";
            String decryptedPassword = passwordEntry.hasStoredPassword() ? passwordEntry.getDecryptedPassword() : "";
            if (passwordEntry.getNotes() != null) {
                str = passwordEntry.getNotes();
            }
            arrayList.add(new PasswordTsvCodec.Record(normalizeStoredTarget, username, decryptedPassword, str, passwordEntry.isHttpsOnly()));
        }
        return arrayList;
    }

    public void toggleMultiSelect() {
        PasswordListAdapter passwordListAdapter;
        if (this.toolbar == null || (passwordListAdapter = this.adapter) == null) {
            return;
        }
        int selectedCount = passwordListAdapter.getSelectedCount();
        this.toolbar.setTitle(selectedCount > 0 ? getString(R.string.x_selected, Integer.valueOf(selectedCount)) : getString(R.string.password_manager));
    }

    public <T extends Dialog> T trackCredentialBoundDialog(T t) {
        T t2 = (T) trackOperationalDialog(t);
        this.credentialBoundDialogs.add(t);
        return t2;
    }

    private void trackCredentialEditorDialog(mi1 mi1Var, PasswordManagerPasswordEditText passwordManagerPasswordEditText, boolean z) {
        if (z) {
            trackCredentialBoundDialog(mi1Var);
        } else {
            trackOperationalDialog(mi1Var);
        }
        mi1Var.setOnDismissListener(new t40(this, passwordManagerPasswordEditText, mi1Var, 1));
    }

    private void trackGeneratedRecoveryDialog(mi1 mi1Var) {
        trackOperationalDialog(mi1Var);
        mi1Var.setOnDismissListener(new qu1(this, mi1Var, 0));
    }

    private <T extends Dialog> T trackOperationalDialog(T t) {
        if (t instanceof mi1) {
            mi1 mi1Var = (mi1) t;
            protectSensitiveAction(mi1Var.m7293(m30.f9336));
            protectSensitiveAction(mi1Var.m7293(m30.f9339));
            protectSensitiveAction(mi1Var.m7293(m30.f9337));
            protectSensitiveAction(mi1Var.f9642);
        }
        this.operationalDialogs.add(t);
        return t;
    }

    public static void updateCredentialFieldCopyAction(MaterialEditText materialEditText, ImageView imageView) {
        imageView.setVisibility(TextUtils.isEmpty(materialEditText.getText() == null ? "" : vs1.m9734(materialEditText)) ? 8 : 0);
    }

    public void updateLoadingUi() {
        if (this.busyOverlay != null) {
            boolean z = this.transferOperationBusy;
            boolean z2 = this.authenticated.get() && (this.dataLoading || z);
            boolean z3 = this.busyOverlay.getVisibility() == 0;
            int i2 = z2 ? 0 : 8;
            this.busyOverlay.setVisibility(i2);
            MaterialProgressBar materialProgressBar = this.mProgressBar;
            if (materialProgressBar != null) {
                materialProgressBar.setVisibility(i2);
            }
            TextView textView = this.busyStatus;
            if (textView != null) {
                textView.setVisibility((z2 && z) ? 0 : 8);
            }
            this.busyOverlay.setContentDescription(getString(z ? R.string.pm_transfer_in_progress : R.string.loading));
            View view = this.passwordManagerContent;
            if (view != null) {
                view.setVisibility((!this.authenticated.get() || z2) ? 4 : 0);
                this.passwordManagerContent.setImportantForAccessibility(z2 ? 4 : 0);
            }
            Toolbar toolbar = this.toolbar;
            if (toolbar != null) {
                toolbar.setVisibility(z2 ? 4 : 0);
            }
            EFloatingActionButton eFloatingActionButton = this.fabAdd;
            if (eFloatingActionButton != null) {
                eFloatingActionButton.setVisibility((!this.authenticated.get() || z2) ? 8 : 0);
                this.fabAdd.setEnabled(!z2);
            }
            if (!z2) {
                if (z3) {
                    this.busyOverlay.clearFocus();
                }
            } else {
                if (z3) {
                    return;
                }
                this.busyOverlay.requestFocus();
                View view2 = this.busyOverlay;
                view2.announceForAccessibility(view2.getContentDescription());
            }
        }
    }

    private void updatePasswordVisibilityToggle(MaterialEditText materialEditText) {
        ImageView passwordVisibilityToggle = passwordVisibilityToggle(materialEditText);
        if (passwordVisibilityToggle != null) {
            boolean isPasswordFieldVisible = isPasswordFieldVisible(materialEditText);
            passwordVisibilityToggle.setImageDrawable(DrawableUtils.resolveDrawableAttribute(this, isPasswordFieldVisible ? R.attr.visibilityOffIcon : R.attr.visibilityIcon));
            passwordVisibilityToggle.setContentDescription(getString(isPasswordFieldVisible ? R.string.pm_hide_password : R.string.pm_show_password));
        }
    }

    public void updatePinSetupOrChangeDialogUi(boolean z, boolean z2, TextView textView, TextView textView2, MaterialEditText materialEditText, MaterialEditText materialEditText2, ESwitch eSwitch, boolean z3) {
        clearPinFieldErrors(materialEditText, materialEditText2);
        materialEditText.setText("");
        materialEditText2.setText("");
        textView.setText(z ? R.string.pm_change_pin : R.string.pm_setup_pin);
        textView2.setVisibility(0);
        if (z2) {
            textView2.setText(R.string.pm_change_pin_verify_subtitle);
            setMaterialEditTextLabel(materialEditText, getString(R.string.pm_current_pin));
            materialEditText2.setVisibility(4);
            materialEditText2.setEnabled(false);
            if (z3) {
                eSwitch.setVisibility(4);
            } else {
                eSwitch.setVisibility(8);
            }
            eSwitch.setEnabled(false);
        } else {
            textView2.setText(z ? R.string.pm_change_pin_new_subtitle : R.string.pm_setup_pin_subtitle);
            setMaterialEditTextLabel(materialEditText, getString(z ? R.string.pm_new_pin : R.string.pm_pin_hint));
            materialEditText2.setVisibility(0);
            materialEditText2.setEnabled(true);
            eSwitch.setVisibility(z3 ? 0 : 8);
            eSwitch.setEnabled(z3);
        }
        materialEditText.requestFocus();
    }

    private void verifyFreshAuthenticationStateBeforeSetup(Runnable runnable) {
        new bb1(this) { // from class: acr.browser.lightning.activity.PasswordManagerActivity.6
            final /* synthetic */ int val$attemptGeneration;
            final /* synthetic */ Runnable val$onSuccess;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(c01 this, int i2, Runnable runnable2) {
                super(this);
                r3 = i2;
                r4 = runnable2;
            }

            @Override // i.xg0
            public Void doInBackground() {
                PasswordDatabase.getInstance(PasswordManagerActivity.this.getApplicationContext()).prepareAuthenticationStorageForSetup();
                return null;
            }

            @Override // i.bb1
            public void onError2(Throwable th) {
                if (!PasswordManagerActivity.this.isCurrentAuthenticationAttempt(r3) || !PasswordManagerActivity.this.activityResumed || PasswordManagerActivity.this.isFinishing() || PasswordManagerActivity.this.handlePasswordManagerStorageFailure(th)) {
                    return;
                }
                super.onError2(th);
            }

            @Override // i.bb1
            public void onSuccess2(Void r2) {
                if (PasswordManagerActivity.this.isCurrentAuthenticationAttempt(r3) && PasswordManagerActivity.this.activityResumed && !PasswordManagerActivity.this.isFinishing()) {
                    PasswordManagerActivity.this.authenticate(r4);
                }
            }
        }.execute();
    }

    public static void wipePassword(char[] cArr) {
        if (cArr != null) {
            Arrays.fill(cArr, (char) 0);
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        int i4;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 129) {
            i4 = 1;
        } else if (i2 != 128) {
            return;
        } else {
            i4 = 2;
        }
        if (this.pickerRequestPending && this.pendingFileAction == i4) {
            this.pickerRequestPending = false;
            if (i3 == -1) {
                String stringExtra = intent == null ? null : intent.getStringExtra("result");
                if (TextUtils.isEmpty(stringExtra)) {
                    clearPendingFileAction();
                    d43.m4315(this, getString(i4 == 1 ? R.string.invalid_file : R.string.invalid_path), 1);
                    return;
                } else {
                    this.pendingFilePath = stringExtra;
                    if (reloadDataIfRequired()) {
                        return;
                    }
                    continuePendingFileActionIfReady();
                    return;
                }
            }
        }
        clearPendingFileAction();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, android.app.Activity
    public void onBackPressed() {
        PasswordListAdapter passwordListAdapter = this.adapter;
        if (passwordListAdapter == null || passwordListAdapter.getSelectedCount() <= 0) {
            super.onBackPressed();
        } else {
            this.adapter.clearSelection();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i2 = 1;
        if (Build.VERSION.SDK_INT >= 31) {
            Api31Impl.setHideOverlayWindows(this, true);
        }
        setContentView(R.layout.activity_password_manager);
        this.toolbar = (Toolbar) findViewById(R.id.toolbar);
        Integer m7872 = d43.m4567(getApplicationContext()).m7872(null);
        if (m7872 != null) {
            findViewById(R.id.password_manager_app_bar).setBackgroundColor(m7872.intValue());
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list);
        this.mProgressBar = (MaterialProgressBar) findViewById(R.id.progressWheel);
        this.busyOverlay = findViewById(R.id.password_manager_busy_overlay);
        this.busyStatus = (TextView) findViewById(R.id.password_manager_busy_status);
        this.noRecord = (TextView) findViewById(R.id.noRecord);
        this.passwordManagerContent = findViewById(R.id.password_manager_content);
        this.fabAdd = (EFloatingActionButton) findViewById(R.id.fab_add);
        final int i3 = 0;
        if (bundle != null) {
            this.pendingFileAction = bundle.getInt(STATE_PENDING_FILE_ACTION, 0);
            this.pendingExportMode = bundle.getInt(STATE_PENDING_EXPORT_MODE, 0);
            long[] longArray = bundle.getLongArray(STATE_PENDING_EXPORT_IDS);
            if (longArray == null) {
                longArray = new long[0];
            }
            this.pendingExportIds = longArray;
            boolean z = bundle.getBoolean(STATE_PICKER_REQUEST_PENDING, false);
            this.pickerRequestPending = z;
            if (!z || this.pendingFileAction == 0) {
                clearPendingFileAction();
            }
            this.dataReloadRequired = bundle.getBoolean(STATE_DATA_RELOAD_REQUIRED, false);
            boolean z2 = bundle.getBoolean(STATE_CREDENTIALS_CHANGED, false);
            this.credentialsChanged = z2;
            if (z2) {
                setResult(-1, new Intent().putExtra(EXTRA_CREDENTIALS_CHANGED, true));
            }
        }
        this.toolbar.setTitle(getString(R.string.password_manager));
        setSupportActionBar(this.toolbar);
        Drawable mutate = getResources().getDrawable(R.drawable.ic_action_back_arrow, getTheme()).mutate();
        mutate.setAutoMirrored(true);
        this.toolbar.setNavigationIcon(mutate);
        this.toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.yu1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ PasswordManagerActivity f16991;

            {
                this.f16991 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                PasswordManagerActivity passwordManagerActivity = this.f16991;
                if (i4 != 0) {
                    passwordManagerActivity.lambda$onCreate$2(view);
                } else {
                    passwordManagerActivity.lambda$onCreate$1(view);
                }
            }
        });
        this.adapter = new PasswordListAdapter(new ArrayList());
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.adapter);
        this.fabAdd.setOnClickListener(new View.OnClickListener(this) { // from class: i.yu1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ PasswordManagerActivity f16991;

            {
                this.f16991 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                PasswordManagerActivity passwordManagerActivity = this.f16991;
                if (i4 != 0) {
                    passwordManagerActivity.lambda$onCreate$2(view);
                } else {
                    passwordManagerActivity.lambda$onCreate$1(view);
                }
            }
        });
        protectSensitiveAction(this.fabAdd);
        setAuthenticatedUiVisible(false);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_password_manager, menu);
        menu.add(0, ACTION_GENERATED_PASSWORD_RECOVERY, 7, R.string.pm_generated_recovery).setShowAsAction(0);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        MenuItem findItem2 = menu.findItem(R.id.action_password_manager_settings);
        if (m7873 != null) {
            rz0.m9062(findItem, m7873.intValue());
            if (findItem2 != null) {
                rz0.m9062(findItem2, m7873.intValue());
            }
        }
        ESearchView eSearchView = (ESearchView) findItem.getActionView();
        EditText editText = (EditText) eSearchView.findViewById(R.id.search_src_text);
        Integer m7844 = d43.m4567(getApplicationContext()).m7844(null);
        if (m7844 != null) {
            d43.m4226(editText, m7844.intValue());
        }
        if (m7873 != null) {
            ImageView imageView = (ImageView) eSearchView.findViewById(R.id.search_close_btn);
            if (imageView != null) {
                imageView.setColorFilter(m7873.intValue());
            }
            if (editText != null) {
                editText.setTextColor(m7873.intValue());
                editText.setHintTextColor(m7873.intValue() & (-2130706433));
            }
        }
        if (editText != null && m7873 == null) {
            editText.setHintTextColor(editText.getCurrentTextColor() & (-2130706433));
        }
        if (editText != null) {
            editText.setHint(R.string.pm_search_hint);
        } else {
            eSearchView.setQueryHint(getString(R.string.pm_search_hint));
        }
        eSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: acr.browser.lightning.activity.PasswordManagerActivity.7
            final /* synthetic */ ESearchView val$searchView;

            public AnonymousClass7(ESearchView eSearchView2) {
                r2 = eSearchView2;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String str) {
                if (!r2.isProgrammaticCollapse() && !d43.m4681(str, PasswordManagerActivity.this.lastSearchString)) {
                    PasswordManagerActivity.this.lastSearchString = str;
                    PasswordManagerActivity.this.adapter.search(PasswordManagerActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String str) {
                if (!r2.isProgrammaticCollapse() && !d43.m4681(str, PasswordManagerActivity.this.lastSearchString)) {
                    PasswordManagerActivity.this.lastSearchString = str;
                    PasswordManagerActivity.this.adapter.search(PasswordManagerActivity.this.lastSearchString);
                }
                return true;
            }
        });
        findItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: acr.browser.lightning.activity.PasswordManagerActivity.8
            final /* synthetic */ ESearchView val$searchView;

            public AnonymousClass8(ESearchView eSearchView2) {
                r2 = eSearchView2;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem) {
                if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(PasswordManagerActivity.this.lastSearchString)) {
                    PasswordManagerActivity.this.lastSearchString = "";
                    PasswordManagerActivity.this.adapter.search(PasswordManagerActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem) {
                if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(PasswordManagerActivity.this.lastSearchString)) {
                    PasswordManagerActivity.this.lastSearchString = "";
                    PasswordManagerActivity.this.adapter.search(PasswordManagerActivity.this.lastSearchString);
                }
                return true;
            }
        });
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.authenticationHandler.removeCallbacks(this.authenticationExpiryRunnable);
        invalidateAuthenticationAttempt();
        dismissOperationalDialogs();
        super.onDestroy();
        PasswordListAdapter passwordListAdapter = this.adapter;
        if (passwordListAdapter != null) {
            passwordListAdapter.destroy();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int i2;
        if (this.dataLoading || isPasswordMutationBlocked() || !requireAuthenticatedSession()) {
            return true;
        }
        if (menuItem.getItemId() == R.id.action_password_manager_settings) {
            showPasswordManagerSettingsDialog();
            return true;
        }
        if (menuItem.getItemId() == ACTION_GENERATED_PASSWORD_RECOVERY) {
            showGeneratedPasswordRecoveries();
            return true;
        }
        if (menuItem.getItemId() == R.id.action_password_manager_delete) {
            performPasswordManagerAction(1);
            return true;
        }
        if (menuItem.getItemId() == R.id.action_password_manager_import) {
            i2 = 2;
        } else if (menuItem.getItemId() == R.id.action_password_manager_export) {
            i2 = 3;
        } else if (menuItem.getItemId() == R.id.action_password_manager_change_pin) {
            i2 = 4;
        } else {
            if (menuItem.getItemId() != R.id.action_password_manager_lock_now) {
                return super.onOptionsItemSelected(menuItem);
            }
            i2 = 6;
        }
        performPasswordManagerAction(i2);
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.activityResumed = false;
        lockAuthenticatedSession();
        super.onPause();
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        boolean z = this.authenticated.get() && !isPasswordMutationBlocked();
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (findItem != null) {
            findItem.setVisible(z);
        }
        MenuItem findItem2 = menu.findItem(R.id.action_password_manager_settings);
        if (findItem2 != null) {
            findItem2.setVisible(z);
        }
        int[] iArr = {R.id.action_password_manager_delete, R.id.action_password_manager_import, R.id.action_password_manager_export, R.id.action_password_manager_change_pin, R.id.action_password_manager_lock_now};
        for (int i2 = 0; i2 < 5; i2++) {
            MenuItem findItem3 = menu.findItem(iArr[i2]);
            if (findItem3 != null) {
                findItem3.setVisible(z);
            }
        }
        MenuItem findItem4 = menu.findItem(ACTION_GENERATED_PASSWORD_RECOVERY);
        if (findItem4 != null) {
            findItem4.setVisible(z);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.activityResumed = true;
        markCredentialReloadIfGenerationChanged();
        ensureAuthenticatedSession();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, i.st, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt(STATE_PENDING_FILE_ACTION, this.pendingFileAction);
        bundle.putInt(STATE_PENDING_EXPORT_MODE, this.pendingExportMode);
        bundle.putLongArray(STATE_PENDING_EXPORT_IDS, this.pendingExportIds);
        bundle.putBoolean(STATE_PICKER_REQUEST_PENDING, this.pickerRequestPending);
        bundle.putBoolean(STATE_DATA_RELOAD_REQUIRED, this.dataReloadRequired);
        bundle.putBoolean(STATE_CREDENTIALS_CHANGED, this.credentialsChanged);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onTopResumedActivityChanged(boolean z) {
        getApi29SuperCaller().onTopResumedActivityChanged(z);
        if (z) {
            ensureAuthenticatedSession();
        } else {
            lockAuthenticatedSession();
        }
    }
}
