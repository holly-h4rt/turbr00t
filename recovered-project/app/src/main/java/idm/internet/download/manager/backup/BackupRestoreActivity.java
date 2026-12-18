package idm.internet.download.manager.backup;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.utils.DrawableUtils;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.dropbox.core.DbxRequestConfig;
import com.dropbox.core.android.Auth;
import com.dropbox.core.oauth.DbxCredential;
import com.google.android.gms.common.Scopes;
import com.rengwuxian.materialedittext.EButton;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.af;
import i.b23;
import i.bb;
import i.c5;
import i.cr;
import i.d43;
import i.db1;
import i.de;
import i.ei1;
import i.fd0;
import i.ff;
import i.g4;
import i.he;
import i.kf;
import i.ki2;
import i.lf;
import i.lt2;
import i.lx0;
import i.m1;
import i.mi1;
import i.nd0;
import i.nx0;
import i.ox0;
import i.p7;
import i.pe;
import i.qe;
import i.qk0;
import i.rh1;
import i.rz0;
import i.t81;
import i.vs1;
import i.w2;
import i.wd;
import i.x2;
import i.yr0;
import i.yy;
import i.z4;
import i.zc3;
import idm.internet.download.manager.MyToolbar;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import idm.internet.download.manager.backup.CustomRestServerConfig;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import me.zhanghai.android.materialprogressbar.IndeterminateHorizontalProgressDrawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class BackupRestoreActivity extends MyAppCompatActivity {

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public static final /* synthetic */ int f18095 = 0;
    public MaterialEditText O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public EButton f18096;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public EButton f18097;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public View f18098;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public MaterialBetterSpinner f18099;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ETextView f18100;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public ETextView f18101;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ETextView f18102;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public ETextView f18104;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public ImageView f18105;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public LinearLayout f18106;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public LinearLayout f18107;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public MaterialBetterSpinner f18108;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public LinearLayout f18109;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public LinearLayout f18110;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public ImageView f18111;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public View f18112;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public LinearLayout f18113;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public CheckBox f18114;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public ESwitch f18115;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public MaterialEditText f18116;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public MaterialEditText f18117;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public ESwitch f18118;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public View f18119;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public View f18120;

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public Integer[] f18121;

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public String f18122;

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public String f18123;

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public yy f18126;

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public ImageView f18127;

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public String[] f18128;

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public String f18129;

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public String[] f18130;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public MaterialEditText f18131;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public MaterialEditText f18132;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public MaterialEditText f18133;

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public EButton f18134;

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public EButton f18135;

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public MaterialEditText f18136;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public boolean f18138;

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public x2 f18139;

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public x2 f18141;

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public String[] f18143;

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public af f18144;

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public BackupImporter$ImportResult f18145;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public Boolean f18103 = null;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public boolean f18137 = false;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final ArrayList f18125 = new ArrayList();

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public boolean f18124 = false;

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public boolean f18140 = false;

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public final ConcurrentHashMap f18142 = new ConcurrentHashMap();

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static void m10918(BackupRestoreActivity backupRestoreActivity, EButton eButton, boolean z, kf kfVar) {
        float f;
        backupRestoreActivity.getClass();
        if (eButton != null) {
            if (z) {
                int size = kfVar == null ? 0 : kfVar.f8393.size();
                eButton.setText(size > 0 ? backupRestoreActivity.getString(R.string.backup_delete_selected_count, Integer.valueOf(size)) : backupRestoreActivity.getString(R.string.action_delete));
                eButton.setEnabled(size > 0);
                if (size <= 0) {
                    f = 0.45f;
                    eButton.setAlpha(f);
                }
            } else {
                eButton.setText(R.string.local_file);
                eButton.setEnabled(true);
            }
            f = 1.0f;
            eButton.setAlpha(f);
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m10919(BackupRestoreActivity backupRestoreActivity, boolean z, View[] viewArr) {
        backupRestoreActivity.getClass();
        for (View view : viewArr) {
            if (view != null) {
                view.setEnabled(z);
                view.setAlpha(1.0f);
            }
        }
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static String m10920(MaterialBetterSpinner materialBetterSpinner) {
        return (materialBetterSpinner == null || materialBetterSpinner.getText() == null) ? "" : materialBetterSpinner.getText().toString().trim();
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static String m10921(MaterialEditText materialEditText) {
        return (materialEditText == null || materialEditText.getText() == null) ? "" : vs1.m9734(materialEditText);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static String m10922(MaterialEditText materialEditText) {
        return (materialEditText == null || materialEditText.getText() == null) ? "" : materialEditText.getText().toString();
    }

    public final void O() {
        if (m10938()) {
            new ei1(this).title(R.string.unsaved_changes_title).content(R.string.unsaved_changes_message).neutralText(R.string.action_discard).positiveText(R.string.action_save).negativeText(R.string.action_cancel).onPositive(new wd(this, 3)).onNeutral(new wd(this, 5)).show();
        } else {
            finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0428 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x034c  */
    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        String decryptedBackupPassword;
        String[] strArr;
        int appAction;
        String str;
        boolean isEmpty;
        BackupImporter$ImportResult backupImporter$ImportResult;
        super.onCreate(bundle);
        setContentView(R.layout.activity_backup_restore);
        final int i2 = 1;
        this.f18141 = registerForActivityResult(new w2(i2), new wd(this, i2));
        final int i3 = 4;
        this.f18139 = registerForActivityResult(new w2(i2), new wd(this, i3));
        boolean z = false;
        z = false;
        z = false;
        if (bundle != null) {
            int[] intArray = bundle.getIntArray("pendingExportOptions");
            if (intArray != null) {
                int length = intArray.length;
                this.f18121 = new Integer[length];
                for (int i4 = 0; i4 < length; i4++) {
                    this.f18121[i4] = Integer.valueOf(intArray[i4]);
                }
            }
            this.f18122 = bundle.getString("pendingExportPassword");
            this.f18140 = bundle.getBoolean("pendingDropboxAuth", false);
            if (bundle.containsKey("customRestFieldsExpanded")) {
                this.f18103 = Boolean.valueOf(bundle.getBoolean("customRestFieldsExpanded"));
            }
            this.f18145 = (BackupImporter$ImportResult) bundle.getParcelable("pendingRestoreWarning");
        }
        this.f18143 = new String[]{getString(R.string.local_storage), getString(R.string.google_drive), getString(R.string.dropbox), getString(R.string.custom_rest_server)};
        this.f18126 = new yy(getApplicationContext());
        this.f18129 = d43.m4567(getApplicationContext()).f10951;
        MyToolbar myToolbar = (MyToolbar) findViewById(R.id.toolbar);
        myToolbar.setTitle(getString(R.string.backup_and_restore));
        try {
            setSupportActionBar(myToolbar);
        } catch (Exception unused) {
        }
        myToolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        final int i5 = 7;
        myToolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.zd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f17255;

            {
                this.f17255 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Exception exc;
                Boolean bool;
                df dfVar;
                int i6 = i5;
                BackupRestoreActivity backupRestoreActivity = this.f17255;
                int i7 = 0;
                switch (i6) {
                    case 0:
                        int i8 = BackupRestoreActivity.f18095;
                        int m10943 = backupRestoreActivity.m10943();
                        if (m10943 == 1) {
                            idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i7), null);
                            return;
                        }
                        int i9 = 2;
                        if (m10943 == 2) {
                            try {
                                backupRestoreActivity.f18140 = true;
                                Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                return;
                            } catch (Exception e) {
                                exc = e;
                                backupRestoreActivity.f18140 = false;
                            }
                        } else {
                            if (m10943 != 0) {
                                if (m10943 == 3) {
                                    bool = Boolean.TRUE;
                                    backupRestoreActivity.f18103 = bool;
                                    backupRestoreActivity.m10932();
                                    return;
                                }
                                return;
                            }
                            try {
                                rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i9), true, null);
                                return;
                            } catch (Exception e2) {
                                exc = e2;
                            }
                        }
                        d43.m4243(backupRestoreActivity, exc);
                        return;
                    case 1:
                        int i10 = BackupRestoreActivity.f18095;
                        cr m10931 = backupRestoreActivity.m10931();
                        String m10923 = backupRestoreActivity.m10923(m10931);
                        if (!TextUtils.isEmpty(m10923)) {
                            d43.m4315(backupRestoreActivity, m10923, 1);
                            return;
                        }
                        int mo4054 = m10931.mo4054();
                        ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                        if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                            backupRestoreActivity.m10953(m10931, efVar.f5009);
                            return;
                        } else {
                            p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                            return;
                        }
                    case 2:
                        int i11 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10940(null);
                        return;
                    case 3:
                        int i12 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                        return;
                    case 4:
                        int i13 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 5:
                        int i14 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 6:
                        int i15 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10956();
                        return;
                    case 7:
                        int i16 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.O();
                        return;
                    case 8:
                        bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                        backupRestoreActivity.f18103 = bool;
                        backupRestoreActivity.m10932();
                        return;
                    case 9:
                        int i17 = BackupRestoreActivity.f18095;
                        CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                        if (backupRestoreActivity.m10949()) {
                            p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                            return;
                        }
                        return;
                    case 10:
                        int i18 = BackupRestoreActivity.f18095;
                        d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                        return;
                    default:
                        backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                        ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                        boolean z2 = backupRestoreActivity.f18138;
                        m4567.f11163 = z2;
                        d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                        backupRestoreActivity.m10928();
                        return;
                }
            }
        });
        this.f18099 = (MaterialBetterSpinner) findViewById(R.id.spinnerProvider);
        this.f18100 = (ETextView) findViewById(R.id.tvProviderDetails);
        this.f18102 = (ETextView) findViewById(R.id.tvDataSummary);
        this.f18101 = (ETextView) findViewById(R.id.tvScheduleSummary);
        this.f18096 = (EButton) findViewById(R.id.btnConfigure);
        this.f18097 = (EButton) findViewById(R.id.btnSave);
        this.f18098 = findViewById(R.id.btnBackupNow);
        this.f18119 = findViewById(R.id.btnRestore);
        this.f18120 = findViewById(R.id.btnDeleteBackups);
        this.f18114 = (CheckBox) findViewById(R.id.cbSelectAll);
        this.f18112 = findViewById(R.id.dataPanelHeader);
        this.f18113 = (LinearLayout) findViewById(R.id.dataCheckboxContainer);
        this.f18117 = (MaterialEditText) findViewById(R.id.etBackupPassword);
        this.f18118 = (ESwitch) findViewById(R.id.switchSchedule);
        this.f18115 = (ESwitch) findViewById(R.id.switchWifiOnly);
        this.O = (MaterialEditText) findViewById(R.id.etFrequencyHours);
        this.f18116 = (MaterialEditText) findViewById(R.id.etMaxBackups);
        this.f18108 = (MaterialBetterSpinner) findViewById(R.id.spinnerAppAction);
        this.f18109 = (LinearLayout) findViewById(R.id.scheduleOptions);
        this.f18106 = (LinearLayout) findViewById(R.id.customRestSection);
        this.f18107 = (LinearLayout) findViewById(R.id.customRestFields);
        this.f18110 = (LinearLayout) findViewById(R.id.customRestHeader);
        this.f18111 = (ImageView) findViewById(R.id.ivRestToggle);
        this.f18127 = (ImageView) findViewById(R.id.ivDataToggle);
        this.f18104 = (ETextView) findViewById(R.id.tvLastBackup);
        this.f18105 = (ImageView) findViewById(R.id.ivStorageStats);
        this.f18132 = (MaterialEditText) findViewById(R.id.etApiBaseUrl);
        this.f18133 = (MaterialEditText) findViewById(R.id.etUsername);
        this.f18131 = (MaterialEditText) findViewById(R.id.etPassword);
        this.f18136 = (MaterialEditText) findViewById(R.id.etApiPrefix);
        this.f18135 = (EButton) findViewById(R.id.btnTestConnection);
        this.f18134 = (EButton) findViewById(R.id.btnRestHelp);
        m10933(this.f18117);
        m10933(this.f18131);
        ArrayList arrayList = this.f18125;
        arrayList.clear();
        nd0[] nd0VarArr = rz0.f13212;
        for (int i6 = 0; i6 < 17; i6++) {
            nd0 nd0Var = nd0VarArr[i6];
            CheckBox checkBox = (CheckBox) getLayoutInflater().inflate(R.layout.row_backup_data_category, (ViewGroup) this.f18113, false);
            checkBox.setText(nd0Var.f10206);
            this.f18113.addView(checkBox);
            arrayList.add(checkBox);
        }
        CheckBox checkBox2 = this.f18114;
        final int i7 = z ? 1 : 0;
        checkBox2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.ae

            /* renamed from: ۦۖۨ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f2677;

            {
                this.f2677 = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                int i8 = i7;
                BackupRestoreActivity backupRestoreActivity = this.f2677;
                if (i8 != 0) {
                    if (i8 != 1) {
                        backupRestoreActivity.f18109.setVisibility(z2 ? 0 : 8);
                        backupRestoreActivity.m10950();
                    } else if (backupRestoreActivity.f18137) {
                        return;
                    } else {
                        backupRestoreActivity.m10954();
                    }
                } else {
                    if (backupRestoreActivity.f18137) {
                        return;
                    }
                    backupRestoreActivity.f18137 = true;
                    try {
                        Iterator it = backupRestoreActivity.f18125.iterator();
                        while (it.hasNext()) {
                            ((CheckBox) it.next()).setChecked(z2);
                        }
                        backupRestoreActivity.f18137 = false;
                        backupRestoreActivity.m10957(backupRestoreActivity.m10944());
                    } catch (Throwable th) {
                        backupRestoreActivity.f18137 = false;
                        throw th;
                    }
                }
                backupRestoreActivity.m10956();
            }
        });
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((CheckBox) it.next()).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.ae

                /* renamed from: ۦۖۨ, reason: contains not printable characters */
                public final /* synthetic */ BackupRestoreActivity f2677;

                {
                    this.f2677 = this;
                }

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    int i8 = i2;
                    BackupRestoreActivity backupRestoreActivity = this.f2677;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            backupRestoreActivity.f18109.setVisibility(z2 ? 0 : 8);
                            backupRestoreActivity.m10950();
                        } else if (backupRestoreActivity.f18137) {
                            return;
                        } else {
                            backupRestoreActivity.m10954();
                        }
                    } else {
                        if (backupRestoreActivity.f18137) {
                            return;
                        }
                        backupRestoreActivity.f18137 = true;
                        try {
                            Iterator it2 = backupRestoreActivity.f18125.iterator();
                            while (it2.hasNext()) {
                                ((CheckBox) it2.next()).setChecked(z2);
                            }
                            backupRestoreActivity.f18137 = false;
                            backupRestoreActivity.m10957(backupRestoreActivity.m10944());
                        } catch (Throwable th) {
                            backupRestoreActivity.f18137 = false;
                            throw th;
                        }
                    }
                    backupRestoreActivity.m10956();
                }
            });
        }
        m10954();
        this.f18138 = d43.m4567(getApplicationContext()).f11163;
        final int i8 = 11;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: i.zd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f17255;

            {
                this.f17255 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Exception exc;
                Boolean bool;
                df dfVar;
                int i62 = i8;
                BackupRestoreActivity backupRestoreActivity = this.f17255;
                int i72 = 0;
                switch (i62) {
                    case 0:
                        int i82 = BackupRestoreActivity.f18095;
                        int m10943 = backupRestoreActivity.m10943();
                        if (m10943 == 1) {
                            idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                            return;
                        }
                        int i9 = 2;
                        if (m10943 == 2) {
                            try {
                                backupRestoreActivity.f18140 = true;
                                Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                return;
                            } catch (Exception e) {
                                exc = e;
                                backupRestoreActivity.f18140 = false;
                            }
                        } else {
                            if (m10943 != 0) {
                                if (m10943 == 3) {
                                    bool = Boolean.TRUE;
                                    backupRestoreActivity.f18103 = bool;
                                    backupRestoreActivity.m10932();
                                    return;
                                }
                                return;
                            }
                            try {
                                rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i9), true, null);
                                return;
                            } catch (Exception e2) {
                                exc = e2;
                            }
                        }
                        d43.m4243(backupRestoreActivity, exc);
                        return;
                    case 1:
                        int i10 = BackupRestoreActivity.f18095;
                        cr m10931 = backupRestoreActivity.m10931();
                        String m10923 = backupRestoreActivity.m10923(m10931);
                        if (!TextUtils.isEmpty(m10923)) {
                            d43.m4315(backupRestoreActivity, m10923, 1);
                            return;
                        }
                        int mo4054 = m10931.mo4054();
                        ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                        if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                            backupRestoreActivity.m10953(m10931, efVar.f5009);
                            return;
                        } else {
                            p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                            return;
                        }
                    case 2:
                        int i11 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10940(null);
                        return;
                    case 3:
                        int i12 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                        return;
                    case 4:
                        int i13 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 5:
                        int i14 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 6:
                        int i15 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10956();
                        return;
                    case 7:
                        int i16 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.O();
                        return;
                    case 8:
                        bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                        backupRestoreActivity.f18103 = bool;
                        backupRestoreActivity.m10932();
                        return;
                    case 9:
                        int i17 = BackupRestoreActivity.f18095;
                        CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                        if (backupRestoreActivity.m10949()) {
                            p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                            return;
                        }
                        return;
                    case 10:
                        int i18 = BackupRestoreActivity.f18095;
                        d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                        return;
                    default:
                        backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                        ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                        boolean z2 = backupRestoreActivity.f18138;
                        m4567.f11163 = z2;
                        d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                        backupRestoreActivity.m10928();
                        return;
                }
            }
        };
        View view = this.f18112;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
        ImageView imageView = this.f18127;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
        m10928();
        this.f18099.setAdapter(new rh1(this, d43.m4567(getApplicationContext()).m7854(null), this.f18143));
        int providerType = lt2.m6912(this).getProviderType();
        if (providerType >= 0) {
            String[] strArr2 = this.f18143;
            if (providerType < strArr2.length) {
                this.f18099.setText(strArr2[providerType]);
                m10932();
                MaterialBetterSpinner materialBetterSpinner = this.f18099;
                final int i9 = z ? 1 : 0;
                materialBetterSpinner.setOnItemClickListener(new AdapterView.OnItemClickListener(this) { // from class: i.yd

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BackupRestoreActivity f16707;

                    {
                        this.f16707 = this;
                    }

                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view2, int i10, long j) {
                        Boolean bool;
                        int i11 = i9;
                        BackupRestoreActivity backupRestoreActivity = this.f16707;
                        if (i11 != 0) {
                            int i12 = BackupRestoreActivity.f18095;
                            backupRestoreActivity.m10950();
                        } else {
                            if (i10 == 3) {
                                bool = (backupRestoreActivity.f18103 == null && backupRestoreActivity.f18126.m10265(3)) ? Boolean.FALSE : null;
                                backupRestoreActivity.m10932();
                                backupRestoreActivity.m10955();
                            }
                            backupRestoreActivity.f18103 = bool;
                            backupRestoreActivity.m10932();
                            backupRestoreActivity.m10955();
                        }
                        backupRestoreActivity.m10956();
                    }
                });
                EButton eButton = this.f18096;
                final int i10 = z ? 1 : 0;
                eButton.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BackupRestoreActivity f17255;

                    {
                        this.f17255 = this;
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Exception exc;
                        Boolean bool;
                        df dfVar;
                        int i62 = i10;
                        BackupRestoreActivity backupRestoreActivity = this.f17255;
                        int i72 = 0;
                        switch (i62) {
                            case 0:
                                int i82 = BackupRestoreActivity.f18095;
                                int m10943 = backupRestoreActivity.m10943();
                                if (m10943 == 1) {
                                    idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                                    return;
                                }
                                int i92 = 2;
                                if (m10943 == 2) {
                                    try {
                                        backupRestoreActivity.f18140 = true;
                                        Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                        return;
                                    } catch (Exception e) {
                                        exc = e;
                                        backupRestoreActivity.f18140 = false;
                                    }
                                } else {
                                    if (m10943 != 0) {
                                        if (m10943 == 3) {
                                            bool = Boolean.TRUE;
                                            backupRestoreActivity.f18103 = bool;
                                            backupRestoreActivity.m10932();
                                            return;
                                        }
                                        return;
                                    }
                                    try {
                                        rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i92), true, null);
                                        return;
                                    } catch (Exception e2) {
                                        exc = e2;
                                    }
                                }
                                d43.m4243(backupRestoreActivity, exc);
                                return;
                            case 1:
                                int i102 = BackupRestoreActivity.f18095;
                                cr m10931 = backupRestoreActivity.m10931();
                                String m10923 = backupRestoreActivity.m10923(m10931);
                                if (!TextUtils.isEmpty(m10923)) {
                                    d43.m4315(backupRestoreActivity, m10923, 1);
                                    return;
                                }
                                int mo4054 = m10931.mo4054();
                                ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                                if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                                    backupRestoreActivity.m10953(m10931, efVar.f5009);
                                    return;
                                } else {
                                    p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                                    return;
                                }
                            case 2:
                                int i11 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10940(null);
                                return;
                            case 3:
                                int i12 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                                return;
                            case 4:
                                int i13 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 5:
                                int i14 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 6:
                                int i15 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10956();
                                return;
                            case 7:
                                int i16 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.O();
                                return;
                            case 8:
                                bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                                backupRestoreActivity.f18103 = bool;
                                backupRestoreActivity.m10932();
                                return;
                            case 9:
                                int i17 = BackupRestoreActivity.f18095;
                                CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                                if (backupRestoreActivity.m10949()) {
                                    p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                                    return;
                                }
                                return;
                            case 10:
                                int i18 = BackupRestoreActivity.f18095;
                                d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                                return;
                            default:
                                backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                                ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                                boolean z2 = backupRestoreActivity.f18138;
                                m4567.f11163 = z2;
                                d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                                backupRestoreActivity.m10928();
                                return;
                        }
                    }
                });
                this.f18105.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BackupRestoreActivity f17255;

                    {
                        this.f17255 = this;
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Exception exc;
                        Boolean bool;
                        df dfVar;
                        int i62 = i2;
                        BackupRestoreActivity backupRestoreActivity = this.f17255;
                        int i72 = 0;
                        switch (i62) {
                            case 0:
                                int i82 = BackupRestoreActivity.f18095;
                                int m10943 = backupRestoreActivity.m10943();
                                if (m10943 == 1) {
                                    idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                                    return;
                                }
                                int i92 = 2;
                                if (m10943 == 2) {
                                    try {
                                        backupRestoreActivity.f18140 = true;
                                        Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                        return;
                                    } catch (Exception e) {
                                        exc = e;
                                        backupRestoreActivity.f18140 = false;
                                    }
                                } else {
                                    if (m10943 != 0) {
                                        if (m10943 == 3) {
                                            bool = Boolean.TRUE;
                                            backupRestoreActivity.f18103 = bool;
                                            backupRestoreActivity.m10932();
                                            return;
                                        }
                                        return;
                                    }
                                    try {
                                        rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i92), true, null);
                                        return;
                                    } catch (Exception e2) {
                                        exc = e2;
                                    }
                                }
                                d43.m4243(backupRestoreActivity, exc);
                                return;
                            case 1:
                                int i102 = BackupRestoreActivity.f18095;
                                cr m10931 = backupRestoreActivity.m10931();
                                String m10923 = backupRestoreActivity.m10923(m10931);
                                if (!TextUtils.isEmpty(m10923)) {
                                    d43.m4315(backupRestoreActivity, m10923, 1);
                                    return;
                                }
                                int mo4054 = m10931.mo4054();
                                ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                                if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                                    backupRestoreActivity.m10953(m10931, efVar.f5009);
                                    return;
                                } else {
                                    p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                                    return;
                                }
                            case 2:
                                int i11 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10940(null);
                                return;
                            case 3:
                                int i12 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                                return;
                            case 4:
                                int i13 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 5:
                                int i14 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 6:
                                int i15 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10956();
                                return;
                            case 7:
                                int i16 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.O();
                                return;
                            case 8:
                                bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                                backupRestoreActivity.f18103 = bool;
                                backupRestoreActivity.m10932();
                                return;
                            case 9:
                                int i17 = BackupRestoreActivity.f18095;
                                CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                                if (backupRestoreActivity.m10949()) {
                                    p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                                    return;
                                }
                                return;
                            case 10:
                                int i18 = BackupRestoreActivity.f18095;
                                d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                                return;
                            default:
                                backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                                ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                                boolean z2 = backupRestoreActivity.f18138;
                                m4567.f11163 = z2;
                                d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                                backupRestoreActivity.m10928();
                                return;
                        }
                    }
                });
                final int i11 = 2;
                this.f18097.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BackupRestoreActivity f17255;

                    {
                        this.f17255 = this;
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Exception exc;
                        Boolean bool;
                        df dfVar;
                        int i62 = i11;
                        BackupRestoreActivity backupRestoreActivity = this.f17255;
                        int i72 = 0;
                        switch (i62) {
                            case 0:
                                int i82 = BackupRestoreActivity.f18095;
                                int m10943 = backupRestoreActivity.m10943();
                                if (m10943 == 1) {
                                    idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                                    return;
                                }
                                int i92 = 2;
                                if (m10943 == 2) {
                                    try {
                                        backupRestoreActivity.f18140 = true;
                                        Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                        return;
                                    } catch (Exception e) {
                                        exc = e;
                                        backupRestoreActivity.f18140 = false;
                                    }
                                } else {
                                    if (m10943 != 0) {
                                        if (m10943 == 3) {
                                            bool = Boolean.TRUE;
                                            backupRestoreActivity.f18103 = bool;
                                            backupRestoreActivity.m10932();
                                            return;
                                        }
                                        return;
                                    }
                                    try {
                                        rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i92), true, null);
                                        return;
                                    } catch (Exception e2) {
                                        exc = e2;
                                    }
                                }
                                d43.m4243(backupRestoreActivity, exc);
                                return;
                            case 1:
                                int i102 = BackupRestoreActivity.f18095;
                                cr m10931 = backupRestoreActivity.m10931();
                                String m10923 = backupRestoreActivity.m10923(m10931);
                                if (!TextUtils.isEmpty(m10923)) {
                                    d43.m4315(backupRestoreActivity, m10923, 1);
                                    return;
                                }
                                int mo4054 = m10931.mo4054();
                                ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                                if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                                    backupRestoreActivity.m10953(m10931, efVar.f5009);
                                    return;
                                } else {
                                    p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                                    return;
                                }
                            case 2:
                                int i112 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10940(null);
                                return;
                            case 3:
                                int i12 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                                return;
                            case 4:
                                int i13 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 5:
                                int i14 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 6:
                                int i15 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10956();
                                return;
                            case 7:
                                int i16 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.O();
                                return;
                            case 8:
                                bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                                backupRestoreActivity.f18103 = bool;
                                backupRestoreActivity.m10932();
                                return;
                            case 9:
                                int i17 = BackupRestoreActivity.f18095;
                                CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                                if (backupRestoreActivity.m10949()) {
                                    p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                                    return;
                                }
                                return;
                            case 10:
                                int i18 = BackupRestoreActivity.f18095;
                                d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                                return;
                            default:
                                backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                                ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                                boolean z2 = backupRestoreActivity.f18138;
                                m4567.f11163 = z2;
                                d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                                backupRestoreActivity.m10928();
                                return;
                        }
                    }
                });
                final int i12 = 3;
                this.f18098.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BackupRestoreActivity f17255;

                    {
                        this.f17255 = this;
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Exception exc;
                        Boolean bool;
                        df dfVar;
                        int i62 = i12;
                        BackupRestoreActivity backupRestoreActivity = this.f17255;
                        int i72 = 0;
                        switch (i62) {
                            case 0:
                                int i82 = BackupRestoreActivity.f18095;
                                int m10943 = backupRestoreActivity.m10943();
                                if (m10943 == 1) {
                                    idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                                    return;
                                }
                                int i92 = 2;
                                if (m10943 == 2) {
                                    try {
                                        backupRestoreActivity.f18140 = true;
                                        Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                        return;
                                    } catch (Exception e) {
                                        exc = e;
                                        backupRestoreActivity.f18140 = false;
                                    }
                                } else {
                                    if (m10943 != 0) {
                                        if (m10943 == 3) {
                                            bool = Boolean.TRUE;
                                            backupRestoreActivity.f18103 = bool;
                                            backupRestoreActivity.m10932();
                                            return;
                                        }
                                        return;
                                    }
                                    try {
                                        rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i92), true, null);
                                        return;
                                    } catch (Exception e2) {
                                        exc = e2;
                                    }
                                }
                                d43.m4243(backupRestoreActivity, exc);
                                return;
                            case 1:
                                int i102 = BackupRestoreActivity.f18095;
                                cr m10931 = backupRestoreActivity.m10931();
                                String m10923 = backupRestoreActivity.m10923(m10931);
                                if (!TextUtils.isEmpty(m10923)) {
                                    d43.m4315(backupRestoreActivity, m10923, 1);
                                    return;
                                }
                                int mo4054 = m10931.mo4054();
                                ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                                if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                                    backupRestoreActivity.m10953(m10931, efVar.f5009);
                                    return;
                                } else {
                                    p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                                    return;
                                }
                            case 2:
                                int i112 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10940(null);
                                return;
                            case 3:
                                int i122 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                                return;
                            case 4:
                                int i13 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 5:
                                int i14 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 6:
                                int i15 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10956();
                                return;
                            case 7:
                                int i16 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.O();
                                return;
                            case 8:
                                bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                                backupRestoreActivity.f18103 = bool;
                                backupRestoreActivity.m10932();
                                return;
                            case 9:
                                int i17 = BackupRestoreActivity.f18095;
                                CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                                if (backupRestoreActivity.m10949()) {
                                    p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                                    return;
                                }
                                return;
                            case 10:
                                int i18 = BackupRestoreActivity.f18095;
                                d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                                return;
                            default:
                                backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                                ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                                boolean z2 = backupRestoreActivity.f18138;
                                m4567.f11163 = z2;
                                d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                                backupRestoreActivity.m10928();
                                return;
                        }
                    }
                });
                this.f18119.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BackupRestoreActivity f17255;

                    {
                        this.f17255 = this;
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Exception exc;
                        Boolean bool;
                        df dfVar;
                        int i62 = i3;
                        BackupRestoreActivity backupRestoreActivity = this.f17255;
                        int i72 = 0;
                        switch (i62) {
                            case 0:
                                int i82 = BackupRestoreActivity.f18095;
                                int m10943 = backupRestoreActivity.m10943();
                                if (m10943 == 1) {
                                    idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                                    return;
                                }
                                int i92 = 2;
                                if (m10943 == 2) {
                                    try {
                                        backupRestoreActivity.f18140 = true;
                                        Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                        return;
                                    } catch (Exception e) {
                                        exc = e;
                                        backupRestoreActivity.f18140 = false;
                                    }
                                } else {
                                    if (m10943 != 0) {
                                        if (m10943 == 3) {
                                            bool = Boolean.TRUE;
                                            backupRestoreActivity.f18103 = bool;
                                            backupRestoreActivity.m10932();
                                            return;
                                        }
                                        return;
                                    }
                                    try {
                                        rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i92), true, null);
                                        return;
                                    } catch (Exception e2) {
                                        exc = e2;
                                    }
                                }
                                d43.m4243(backupRestoreActivity, exc);
                                return;
                            case 1:
                                int i102 = BackupRestoreActivity.f18095;
                                cr m10931 = backupRestoreActivity.m10931();
                                String m10923 = backupRestoreActivity.m10923(m10931);
                                if (!TextUtils.isEmpty(m10923)) {
                                    d43.m4315(backupRestoreActivity, m10923, 1);
                                    return;
                                }
                                int mo4054 = m10931.mo4054();
                                ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                                if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                                    backupRestoreActivity.m10953(m10931, efVar.f5009);
                                    return;
                                } else {
                                    p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                                    return;
                                }
                            case 2:
                                int i112 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10940(null);
                                return;
                            case 3:
                                int i122 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                                return;
                            case 4:
                                int i13 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 5:
                                int i14 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 6:
                                int i15 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10956();
                                return;
                            case 7:
                                int i16 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.O();
                                return;
                            case 8:
                                bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                                backupRestoreActivity.f18103 = bool;
                                backupRestoreActivity.m10932();
                                return;
                            case 9:
                                int i17 = BackupRestoreActivity.f18095;
                                CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                                if (backupRestoreActivity.m10949()) {
                                    p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                                    return;
                                }
                                return;
                            case 10:
                                int i18 = BackupRestoreActivity.f18095;
                                d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                                return;
                            default:
                                backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                                ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                                boolean z2 = backupRestoreActivity.f18138;
                                m4567.f11163 = z2;
                                d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                                backupRestoreActivity.m10928();
                                return;
                        }
                    }
                });
                final int i13 = 5;
                this.f18120.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BackupRestoreActivity f17255;

                    {
                        this.f17255 = this;
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Exception exc;
                        Boolean bool;
                        df dfVar;
                        int i62 = i13;
                        BackupRestoreActivity backupRestoreActivity = this.f17255;
                        int i72 = 0;
                        switch (i62) {
                            case 0:
                                int i82 = BackupRestoreActivity.f18095;
                                int m10943 = backupRestoreActivity.m10943();
                                if (m10943 == 1) {
                                    idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                                    return;
                                }
                                int i92 = 2;
                                if (m10943 == 2) {
                                    try {
                                        backupRestoreActivity.f18140 = true;
                                        Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                        return;
                                    } catch (Exception e) {
                                        exc = e;
                                        backupRestoreActivity.f18140 = false;
                                    }
                                } else {
                                    if (m10943 != 0) {
                                        if (m10943 == 3) {
                                            bool = Boolean.TRUE;
                                            backupRestoreActivity.f18103 = bool;
                                            backupRestoreActivity.m10932();
                                            return;
                                        }
                                        return;
                                    }
                                    try {
                                        rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i92), true, null);
                                        return;
                                    } catch (Exception e2) {
                                        exc = e2;
                                    }
                                }
                                d43.m4243(backupRestoreActivity, exc);
                                return;
                            case 1:
                                int i102 = BackupRestoreActivity.f18095;
                                cr m10931 = backupRestoreActivity.m10931();
                                String m10923 = backupRestoreActivity.m10923(m10931);
                                if (!TextUtils.isEmpty(m10923)) {
                                    d43.m4315(backupRestoreActivity, m10923, 1);
                                    return;
                                }
                                int mo4054 = m10931.mo4054();
                                ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                                if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                                    backupRestoreActivity.m10953(m10931, efVar.f5009);
                                    return;
                                } else {
                                    p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                                    return;
                                }
                            case 2:
                                int i112 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10940(null);
                                return;
                            case 3:
                                int i122 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                                return;
                            case 4:
                                int i132 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 5:
                                int i14 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 6:
                                int i15 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10956();
                                return;
                            case 7:
                                int i16 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.O();
                                return;
                            case 8:
                                bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                                backupRestoreActivity.f18103 = bool;
                                backupRestoreActivity.m10932();
                                return;
                            case 9:
                                int i17 = BackupRestoreActivity.f18095;
                                CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                                if (backupRestoreActivity.m10949()) {
                                    p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                                    return;
                                }
                                return;
                            case 10:
                                int i18 = BackupRestoreActivity.f18095;
                                d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                                return;
                            default:
                                backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                                ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                                boolean z2 = backupRestoreActivity.f18138;
                                m4567.f11163 = z2;
                                d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                                backupRestoreActivity.m10928();
                                return;
                        }
                    }
                });
                BackupScheduleConfig m6912 = lt2.m6912(this);
                this.f18118.setChecked(m6912.isEnabled());
                final int i14 = 8;
                this.f18109.setVisibility(!m6912.isEnabled() ? 0 : 8);
                this.f18115.setChecked(m6912.isWifiOnly());
                final int i15 = 6;
                this.O.setText(String.valueOf(m6912.getIntervalHours() <= 0 ? m6912.getIntervalHours() : 6));
                this.f18116.setText(String.valueOf(m6912.getMaxBackupsToKeep()));
                m10929(m6912.getSelectedDataCategories());
                decryptedBackupPassword = m6912.getDecryptedBackupPassword();
                if (decryptedBackupPassword == null) {
                    decryptedBackupPassword = d43.m4567(this).f11171;
                }
                this.f18117.setText(decryptedBackupPassword);
                Integer m7854 = d43.m4567(getApplicationContext()).m7854(null);
                strArr = new String[]{getString(R.string.backup_periodically), getString(R.string.app_action_opened), getString(R.string.app_action_closed)};
                this.f18108.setAdapter(new rh1(this, m7854, strArr));
                appAction = m6912.getAppAction();
                if (appAction >= 0 || appAction >= 3) {
                    this.f18108.setText(strArr[0]);
                } else {
                    this.f18108.setText(strArr[appAction]);
                }
                this.f18108.setOnItemClickListener(new AdapterView.OnItemClickListener(this) { // from class: i.yd

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BackupRestoreActivity f16707;

                    {
                        this.f16707 = this;
                    }

                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view2, int i102, long j) {
                        Boolean bool;
                        int i112 = i2;
                        BackupRestoreActivity backupRestoreActivity = this.f16707;
                        if (i112 != 0) {
                            int i122 = BackupRestoreActivity.f18095;
                            backupRestoreActivity.m10950();
                        } else {
                            if (i102 == 3) {
                                bool = (backupRestoreActivity.f18103 == null && backupRestoreActivity.f18126.m10265(3)) ? Boolean.FALSE : null;
                                backupRestoreActivity.m10932();
                                backupRestoreActivity.m10955();
                            }
                            backupRestoreActivity.f18103 = bool;
                            backupRestoreActivity.m10932();
                            backupRestoreActivity.m10955();
                        }
                        backupRestoreActivity.m10956();
                    }
                });
                this.f18118.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.ae

                    /* renamed from: ۦۖۨ, reason: contains not printable characters */
                    public final /* synthetic */ BackupRestoreActivity f2677;

                    {
                        this.f2677 = this;
                    }

                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        int i82 = i11;
                        BackupRestoreActivity backupRestoreActivity = this.f2677;
                        if (i82 != 0) {
                            if (i82 != 1) {
                                backupRestoreActivity.f18109.setVisibility(z2 ? 0 : 8);
                                backupRestoreActivity.m10950();
                            } else if (backupRestoreActivity.f18137) {
                                return;
                            } else {
                                backupRestoreActivity.m10954();
                            }
                        } else {
                            if (backupRestoreActivity.f18137) {
                                return;
                            }
                            backupRestoreActivity.f18137 = true;
                            try {
                                Iterator it2 = backupRestoreActivity.f18125.iterator();
                                while (it2.hasNext()) {
                                    ((CheckBox) it2.next()).setChecked(z2);
                                }
                                backupRestoreActivity.f18137 = false;
                                backupRestoreActivity.m10957(backupRestoreActivity.m10944());
                            } catch (Throwable th) {
                                backupRestoreActivity.f18137 = false;
                                throw th;
                            }
                        }
                        backupRestoreActivity.m10956();
                    }
                });
                this.f18115.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BackupRestoreActivity f17255;

                    {
                        this.f17255 = this;
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Exception exc;
                        Boolean bool;
                        df dfVar;
                        int i62 = i15;
                        BackupRestoreActivity backupRestoreActivity = this.f17255;
                        int i72 = 0;
                        switch (i62) {
                            case 0:
                                int i82 = BackupRestoreActivity.f18095;
                                int m10943 = backupRestoreActivity.m10943();
                                if (m10943 == 1) {
                                    idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                                    return;
                                }
                                int i92 = 2;
                                if (m10943 == 2) {
                                    try {
                                        backupRestoreActivity.f18140 = true;
                                        Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                        return;
                                    } catch (Exception e) {
                                        exc = e;
                                        backupRestoreActivity.f18140 = false;
                                    }
                                } else {
                                    if (m10943 != 0) {
                                        if (m10943 == 3) {
                                            bool = Boolean.TRUE;
                                            backupRestoreActivity.f18103 = bool;
                                            backupRestoreActivity.m10932();
                                            return;
                                        }
                                        return;
                                    }
                                    try {
                                        rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i92), true, null);
                                        return;
                                    } catch (Exception e2) {
                                        exc = e2;
                                    }
                                }
                                d43.m4243(backupRestoreActivity, exc);
                                return;
                            case 1:
                                int i102 = BackupRestoreActivity.f18095;
                                cr m10931 = backupRestoreActivity.m10931();
                                String m10923 = backupRestoreActivity.m10923(m10931);
                                if (!TextUtils.isEmpty(m10923)) {
                                    d43.m4315(backupRestoreActivity, m10923, 1);
                                    return;
                                }
                                int mo4054 = m10931.mo4054();
                                ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                                if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                                    backupRestoreActivity.m10953(m10931, efVar.f5009);
                                    return;
                                } else {
                                    p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                                    return;
                                }
                            case 2:
                                int i112 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10940(null);
                                return;
                            case 3:
                                int i122 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                                return;
                            case 4:
                                int i132 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 5:
                                int i142 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 6:
                                int i152 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10956();
                                return;
                            case 7:
                                int i16 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.O();
                                return;
                            case 8:
                                bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                                backupRestoreActivity.f18103 = bool;
                                backupRestoreActivity.m10932();
                                return;
                            case 9:
                                int i17 = BackupRestoreActivity.f18095;
                                CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                                if (backupRestoreActivity.m10949()) {
                                    p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                                    return;
                                }
                                return;
                            case 10:
                                int i18 = BackupRestoreActivity.f18095;
                                d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                                return;
                            default:
                                backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                                ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                                boolean z2 = backupRestoreActivity.f18138;
                                m4567.f11163 = z2;
                                d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                                backupRestoreActivity.m10928();
                                return;
                        }
                    }
                });
                MaterialEditText materialEditText = this.f18117;
                materialEditText.addTextChangedListener(new bb(this, materialEditText, i2));
                MaterialEditText materialEditText2 = this.O;
                materialEditText2.addTextChangedListener(new pe(this, materialEditText2, 1));
                MaterialEditText materialEditText3 = this.f18116;
                materialEditText3.addTextChangedListener(new pe(this, materialEditText3, 0));
                m10954();
                m10950();
                str = d43.m4567(this).f11175;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        CustomRestServerConfig customRestServerConfig = (CustomRestServerConfig) d43.f4186.m10087(CustomRestServerConfig.class, str);
                        if (customRestServerConfig != null) {
                            this.f18132.setText(customRestServerConfig.getApiBaseUrl());
                            this.f18133.setText(customRestServerConfig.getUsername());
                            this.f18131.setText(customRestServerConfig.getPassword());
                            this.f18136.setText(customRestServerConfig.getApiPrefix());
                            z = customRestServerConfig.isValid();
                        }
                    } catch (Exception unused2) {
                    }
                }
                if (this.f18103 == null && z) {
                    this.f18103 = Boolean.FALSE;
                }
                m10932();
                View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: i.zd

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BackupRestoreActivity f17255;

                    {
                        this.f17255 = this;
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Exception exc;
                        Boolean bool;
                        df dfVar;
                        int i62 = i14;
                        BackupRestoreActivity backupRestoreActivity = this.f17255;
                        int i72 = 0;
                        switch (i62) {
                            case 0:
                                int i82 = BackupRestoreActivity.f18095;
                                int m10943 = backupRestoreActivity.m10943();
                                if (m10943 == 1) {
                                    idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                                    return;
                                }
                                int i92 = 2;
                                if (m10943 == 2) {
                                    try {
                                        backupRestoreActivity.f18140 = true;
                                        Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                        return;
                                    } catch (Exception e) {
                                        exc = e;
                                        backupRestoreActivity.f18140 = false;
                                    }
                                } else {
                                    if (m10943 != 0) {
                                        if (m10943 == 3) {
                                            bool = Boolean.TRUE;
                                            backupRestoreActivity.f18103 = bool;
                                            backupRestoreActivity.m10932();
                                            return;
                                        }
                                        return;
                                    }
                                    try {
                                        rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i92), true, null);
                                        return;
                                    } catch (Exception e2) {
                                        exc = e2;
                                    }
                                }
                                d43.m4243(backupRestoreActivity, exc);
                                return;
                            case 1:
                                int i102 = BackupRestoreActivity.f18095;
                                cr m10931 = backupRestoreActivity.m10931();
                                String m10923 = backupRestoreActivity.m10923(m10931);
                                if (!TextUtils.isEmpty(m10923)) {
                                    d43.m4315(backupRestoreActivity, m10923, 1);
                                    return;
                                }
                                int mo4054 = m10931.mo4054();
                                ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                                if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                                    backupRestoreActivity.m10953(m10931, efVar.f5009);
                                    return;
                                } else {
                                    p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                                    return;
                                }
                            case 2:
                                int i112 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10940(null);
                                return;
                            case 3:
                                int i122 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                                return;
                            case 4:
                                int i132 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 5:
                                int i142 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 6:
                                int i152 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10956();
                                return;
                            case 7:
                                int i16 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.O();
                                return;
                            case 8:
                                bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                                backupRestoreActivity.f18103 = bool;
                                backupRestoreActivity.m10932();
                                return;
                            case 9:
                                int i17 = BackupRestoreActivity.f18095;
                                CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                                if (backupRestoreActivity.m10949()) {
                                    p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                                    return;
                                }
                                return;
                            case 10:
                                int i18 = BackupRestoreActivity.f18095;
                                d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                                return;
                            default:
                                backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                                ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                                boolean z2 = backupRestoreActivity.f18138;
                                m4567.f11163 = z2;
                                d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                                backupRestoreActivity.m10928();
                                return;
                        }
                    }
                };
                this.f18110.setOnClickListener(onClickListener2);
                this.f18111.setOnClickListener(onClickListener2);
                final int i16 = 9;
                this.f18135.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BackupRestoreActivity f17255;

                    {
                        this.f17255 = this;
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Exception exc;
                        Boolean bool;
                        df dfVar;
                        int i62 = i16;
                        BackupRestoreActivity backupRestoreActivity = this.f17255;
                        int i72 = 0;
                        switch (i62) {
                            case 0:
                                int i82 = BackupRestoreActivity.f18095;
                                int m10943 = backupRestoreActivity.m10943();
                                if (m10943 == 1) {
                                    idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                                    return;
                                }
                                int i92 = 2;
                                if (m10943 == 2) {
                                    try {
                                        backupRestoreActivity.f18140 = true;
                                        Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                        return;
                                    } catch (Exception e) {
                                        exc = e;
                                        backupRestoreActivity.f18140 = false;
                                    }
                                } else {
                                    if (m10943 != 0) {
                                        if (m10943 == 3) {
                                            bool = Boolean.TRUE;
                                            backupRestoreActivity.f18103 = bool;
                                            backupRestoreActivity.m10932();
                                            return;
                                        }
                                        return;
                                    }
                                    try {
                                        rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i92), true, null);
                                        return;
                                    } catch (Exception e2) {
                                        exc = e2;
                                    }
                                }
                                d43.m4243(backupRestoreActivity, exc);
                                return;
                            case 1:
                                int i102 = BackupRestoreActivity.f18095;
                                cr m10931 = backupRestoreActivity.m10931();
                                String m10923 = backupRestoreActivity.m10923(m10931);
                                if (!TextUtils.isEmpty(m10923)) {
                                    d43.m4315(backupRestoreActivity, m10923, 1);
                                    return;
                                }
                                int mo4054 = m10931.mo4054();
                                ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                                if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                                    backupRestoreActivity.m10953(m10931, efVar.f5009);
                                    return;
                                } else {
                                    p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                                    return;
                                }
                            case 2:
                                int i112 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10940(null);
                                return;
                            case 3:
                                int i122 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                                return;
                            case 4:
                                int i132 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 5:
                                int i142 = BackupRestoreActivity.f18095;
                                dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                                dfVar.show(backupRestoreActivity);
                                return;
                            case 6:
                                int i152 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.m10956();
                                return;
                            case 7:
                                int i162 = BackupRestoreActivity.f18095;
                                backupRestoreActivity.O();
                                return;
                            case 8:
                                bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                                backupRestoreActivity.f18103 = bool;
                                backupRestoreActivity.m10932();
                                return;
                            case 9:
                                int i17 = BackupRestoreActivity.f18095;
                                CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                                if (backupRestoreActivity.m10949()) {
                                    p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                                    return;
                                }
                                return;
                            case 10:
                                int i18 = BackupRestoreActivity.f18095;
                                d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                                return;
                            default:
                                backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                                ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                                boolean z2 = backupRestoreActivity.f18138;
                                m4567.f11163 = z2;
                                d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                                backupRestoreActivity.m10928();
                                return;
                        }
                    }
                });
                isEmpty = TextUtils.isEmpty(d43.m4567(getApplicationContext()).f10986);
                EButton eButton2 = this.f18134;
                if (isEmpty) {
                    final int i17 = 10;
                    eButton2.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ BackupRestoreActivity f17255;

                        {
                            this.f17255 = this;
                        }

                        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            Exception exc;
                            Boolean bool;
                            df dfVar;
                            int i62 = i17;
                            BackupRestoreActivity backupRestoreActivity = this.f17255;
                            int i72 = 0;
                            switch (i62) {
                                case 0:
                                    int i82 = BackupRestoreActivity.f18095;
                                    int m10943 = backupRestoreActivity.m10943();
                                    if (m10943 == 1) {
                                        idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                                        return;
                                    }
                                    int i92 = 2;
                                    if (m10943 == 2) {
                                        try {
                                            backupRestoreActivity.f18140 = true;
                                            Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                            return;
                                        } catch (Exception e) {
                                            exc = e;
                                            backupRestoreActivity.f18140 = false;
                                        }
                                    } else {
                                        if (m10943 != 0) {
                                            if (m10943 == 3) {
                                                bool = Boolean.TRUE;
                                                backupRestoreActivity.f18103 = bool;
                                                backupRestoreActivity.m10932();
                                                return;
                                            }
                                            return;
                                        }
                                        try {
                                            rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i92), true, null);
                                            return;
                                        } catch (Exception e2) {
                                            exc = e2;
                                        }
                                    }
                                    d43.m4243(backupRestoreActivity, exc);
                                    return;
                                case 1:
                                    int i102 = BackupRestoreActivity.f18095;
                                    cr m10931 = backupRestoreActivity.m10931();
                                    String m10923 = backupRestoreActivity.m10923(m10931);
                                    if (!TextUtils.isEmpty(m10923)) {
                                        d43.m4315(backupRestoreActivity, m10923, 1);
                                        return;
                                    }
                                    int mo4054 = m10931.mo4054();
                                    ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                                    if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                                        backupRestoreActivity.m10953(m10931, efVar.f5009);
                                        return;
                                    } else {
                                        p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                                        return;
                                    }
                                case 2:
                                    int i112 = BackupRestoreActivity.f18095;
                                    backupRestoreActivity.m10940(null);
                                    return;
                                case 3:
                                    int i122 = BackupRestoreActivity.f18095;
                                    backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                                    return;
                                case 4:
                                    int i132 = BackupRestoreActivity.f18095;
                                    dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                                    dfVar.show(backupRestoreActivity);
                                    return;
                                case 5:
                                    int i142 = BackupRestoreActivity.f18095;
                                    dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                                    dfVar.show(backupRestoreActivity);
                                    return;
                                case 6:
                                    int i152 = BackupRestoreActivity.f18095;
                                    backupRestoreActivity.m10956();
                                    return;
                                case 7:
                                    int i162 = BackupRestoreActivity.f18095;
                                    backupRestoreActivity.O();
                                    return;
                                case 8:
                                    bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                                    backupRestoreActivity.f18103 = bool;
                                    backupRestoreActivity.m10932();
                                    return;
                                case 9:
                                    int i172 = BackupRestoreActivity.f18095;
                                    CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                                    if (backupRestoreActivity.m10949()) {
                                        p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                                        return;
                                    }
                                    return;
                                case 10:
                                    int i18 = BackupRestoreActivity.f18095;
                                    d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                                    return;
                                default:
                                    backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                                    ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                                    boolean z2 = backupRestoreActivity.f18138;
                                    m4567.f11163 = z2;
                                    d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                                    backupRestoreActivity.m10928();
                                    return;
                            }
                        }
                    });
                } else {
                    eButton2.setVisibility(8);
                }
                MaterialEditText materialEditText4 = this.f18132;
                materialEditText4.addTextChangedListener(new bb(this, materialEditText4, i2));
                MaterialEditText materialEditText5 = this.f18133;
                materialEditText5.addTextChangedListener(new bb(this, materialEditText5, i2));
                MaterialEditText materialEditText6 = this.f18131;
                materialEditText6.addTextChangedListener(new bb(this, materialEditText6, i2));
                MaterialEditText materialEditText7 = this.f18136;
                materialEditText7.addTextChangedListener(new bb(this, materialEditText7, i2));
                m10936();
                m10955();
                getOnBackPressedDispatcher().m4913(this, new qe(this));
                this.f18130 = m10924();
                this.f18128 = m10925();
                this.f18123 = this.f18129;
                m10956();
                backupImporter$ImportResult = this.f18145;
                if (backupImporter$ImportResult == null) {
                    m10958(backupImporter$ImportResult, null);
                    return;
                }
                return;
            }
        }
        this.f18099.setText(this.f18143[0]);
        m10932();
        MaterialBetterSpinner materialBetterSpinner2 = this.f18099;
        final int i92 = z ? 1 : 0;
        materialBetterSpinner2.setOnItemClickListener(new AdapterView.OnItemClickListener(this) { // from class: i.yd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f16707;

            {
                this.f16707 = this;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i102, long j) {
                Boolean bool;
                int i112 = i92;
                BackupRestoreActivity backupRestoreActivity = this.f16707;
                if (i112 != 0) {
                    int i122 = BackupRestoreActivity.f18095;
                    backupRestoreActivity.m10950();
                } else {
                    if (i102 == 3) {
                        bool = (backupRestoreActivity.f18103 == null && backupRestoreActivity.f18126.m10265(3)) ? Boolean.FALSE : null;
                        backupRestoreActivity.m10932();
                        backupRestoreActivity.m10955();
                    }
                    backupRestoreActivity.f18103 = bool;
                    backupRestoreActivity.m10932();
                    backupRestoreActivity.m10955();
                }
                backupRestoreActivity.m10956();
            }
        });
        EButton eButton3 = this.f18096;
        final int i102 = z ? 1 : 0;
        eButton3.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f17255;

            {
                this.f17255 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Exception exc;
                Boolean bool;
                df dfVar;
                int i62 = i102;
                BackupRestoreActivity backupRestoreActivity = this.f17255;
                int i72 = 0;
                switch (i62) {
                    case 0:
                        int i82 = BackupRestoreActivity.f18095;
                        int m10943 = backupRestoreActivity.m10943();
                        if (m10943 == 1) {
                            idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                            return;
                        }
                        int i922 = 2;
                        if (m10943 == 2) {
                            try {
                                backupRestoreActivity.f18140 = true;
                                Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                return;
                            } catch (Exception e) {
                                exc = e;
                                backupRestoreActivity.f18140 = false;
                            }
                        } else {
                            if (m10943 != 0) {
                                if (m10943 == 3) {
                                    bool = Boolean.TRUE;
                                    backupRestoreActivity.f18103 = bool;
                                    backupRestoreActivity.m10932();
                                    return;
                                }
                                return;
                            }
                            try {
                                rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i922), true, null);
                                return;
                            } catch (Exception e2) {
                                exc = e2;
                            }
                        }
                        d43.m4243(backupRestoreActivity, exc);
                        return;
                    case 1:
                        int i1022 = BackupRestoreActivity.f18095;
                        cr m10931 = backupRestoreActivity.m10931();
                        String m10923 = backupRestoreActivity.m10923(m10931);
                        if (!TextUtils.isEmpty(m10923)) {
                            d43.m4315(backupRestoreActivity, m10923, 1);
                            return;
                        }
                        int mo4054 = m10931.mo4054();
                        ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                        if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                            backupRestoreActivity.m10953(m10931, efVar.f5009);
                            return;
                        } else {
                            p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                            return;
                        }
                    case 2:
                        int i112 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10940(null);
                        return;
                    case 3:
                        int i122 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                        return;
                    case 4:
                        int i132 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 5:
                        int i142 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 6:
                        int i152 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10956();
                        return;
                    case 7:
                        int i162 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.O();
                        return;
                    case 8:
                        bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                        backupRestoreActivity.f18103 = bool;
                        backupRestoreActivity.m10932();
                        return;
                    case 9:
                        int i172 = BackupRestoreActivity.f18095;
                        CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                        if (backupRestoreActivity.m10949()) {
                            p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                            return;
                        }
                        return;
                    case 10:
                        int i18 = BackupRestoreActivity.f18095;
                        d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                        return;
                    default:
                        backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                        ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                        boolean z2 = backupRestoreActivity.f18138;
                        m4567.f11163 = z2;
                        d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                        backupRestoreActivity.m10928();
                        return;
                }
            }
        });
        this.f18105.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f17255;

            {
                this.f17255 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Exception exc;
                Boolean bool;
                df dfVar;
                int i62 = i2;
                BackupRestoreActivity backupRestoreActivity = this.f17255;
                int i72 = 0;
                switch (i62) {
                    case 0:
                        int i82 = BackupRestoreActivity.f18095;
                        int m10943 = backupRestoreActivity.m10943();
                        if (m10943 == 1) {
                            idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                            return;
                        }
                        int i922 = 2;
                        if (m10943 == 2) {
                            try {
                                backupRestoreActivity.f18140 = true;
                                Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                return;
                            } catch (Exception e) {
                                exc = e;
                                backupRestoreActivity.f18140 = false;
                            }
                        } else {
                            if (m10943 != 0) {
                                if (m10943 == 3) {
                                    bool = Boolean.TRUE;
                                    backupRestoreActivity.f18103 = bool;
                                    backupRestoreActivity.m10932();
                                    return;
                                }
                                return;
                            }
                            try {
                                rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i922), true, null);
                                return;
                            } catch (Exception e2) {
                                exc = e2;
                            }
                        }
                        d43.m4243(backupRestoreActivity, exc);
                        return;
                    case 1:
                        int i1022 = BackupRestoreActivity.f18095;
                        cr m10931 = backupRestoreActivity.m10931();
                        String m10923 = backupRestoreActivity.m10923(m10931);
                        if (!TextUtils.isEmpty(m10923)) {
                            d43.m4315(backupRestoreActivity, m10923, 1);
                            return;
                        }
                        int mo4054 = m10931.mo4054();
                        ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                        if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                            backupRestoreActivity.m10953(m10931, efVar.f5009);
                            return;
                        } else {
                            p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                            return;
                        }
                    case 2:
                        int i112 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10940(null);
                        return;
                    case 3:
                        int i122 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                        return;
                    case 4:
                        int i132 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 5:
                        int i142 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 6:
                        int i152 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10956();
                        return;
                    case 7:
                        int i162 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.O();
                        return;
                    case 8:
                        bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                        backupRestoreActivity.f18103 = bool;
                        backupRestoreActivity.m10932();
                        return;
                    case 9:
                        int i172 = BackupRestoreActivity.f18095;
                        CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                        if (backupRestoreActivity.m10949()) {
                            p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                            return;
                        }
                        return;
                    case 10:
                        int i18 = BackupRestoreActivity.f18095;
                        d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                        return;
                    default:
                        backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                        ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                        boolean z2 = backupRestoreActivity.f18138;
                        m4567.f11163 = z2;
                        d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                        backupRestoreActivity.m10928();
                        return;
                }
            }
        });
        final int i112 = 2;
        this.f18097.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f17255;

            {
                this.f17255 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Exception exc;
                Boolean bool;
                df dfVar;
                int i62 = i112;
                BackupRestoreActivity backupRestoreActivity = this.f17255;
                int i72 = 0;
                switch (i62) {
                    case 0:
                        int i82 = BackupRestoreActivity.f18095;
                        int m10943 = backupRestoreActivity.m10943();
                        if (m10943 == 1) {
                            idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                            return;
                        }
                        int i922 = 2;
                        if (m10943 == 2) {
                            try {
                                backupRestoreActivity.f18140 = true;
                                Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                return;
                            } catch (Exception e) {
                                exc = e;
                                backupRestoreActivity.f18140 = false;
                            }
                        } else {
                            if (m10943 != 0) {
                                if (m10943 == 3) {
                                    bool = Boolean.TRUE;
                                    backupRestoreActivity.f18103 = bool;
                                    backupRestoreActivity.m10932();
                                    return;
                                }
                                return;
                            }
                            try {
                                rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i922), true, null);
                                return;
                            } catch (Exception e2) {
                                exc = e2;
                            }
                        }
                        d43.m4243(backupRestoreActivity, exc);
                        return;
                    case 1:
                        int i1022 = BackupRestoreActivity.f18095;
                        cr m10931 = backupRestoreActivity.m10931();
                        String m10923 = backupRestoreActivity.m10923(m10931);
                        if (!TextUtils.isEmpty(m10923)) {
                            d43.m4315(backupRestoreActivity, m10923, 1);
                            return;
                        }
                        int mo4054 = m10931.mo4054();
                        ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                        if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                            backupRestoreActivity.m10953(m10931, efVar.f5009);
                            return;
                        } else {
                            p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                            return;
                        }
                    case 2:
                        int i1122 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10940(null);
                        return;
                    case 3:
                        int i122 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                        return;
                    case 4:
                        int i132 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 5:
                        int i142 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 6:
                        int i152 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10956();
                        return;
                    case 7:
                        int i162 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.O();
                        return;
                    case 8:
                        bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                        backupRestoreActivity.f18103 = bool;
                        backupRestoreActivity.m10932();
                        return;
                    case 9:
                        int i172 = BackupRestoreActivity.f18095;
                        CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                        if (backupRestoreActivity.m10949()) {
                            p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                            return;
                        }
                        return;
                    case 10:
                        int i18 = BackupRestoreActivity.f18095;
                        d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                        return;
                    default:
                        backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                        ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                        boolean z2 = backupRestoreActivity.f18138;
                        m4567.f11163 = z2;
                        d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                        backupRestoreActivity.m10928();
                        return;
                }
            }
        });
        final int i122 = 3;
        this.f18098.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f17255;

            {
                this.f17255 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Exception exc;
                Boolean bool;
                df dfVar;
                int i62 = i122;
                BackupRestoreActivity backupRestoreActivity = this.f17255;
                int i72 = 0;
                switch (i62) {
                    case 0:
                        int i82 = BackupRestoreActivity.f18095;
                        int m10943 = backupRestoreActivity.m10943();
                        if (m10943 == 1) {
                            idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                            return;
                        }
                        int i922 = 2;
                        if (m10943 == 2) {
                            try {
                                backupRestoreActivity.f18140 = true;
                                Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                return;
                            } catch (Exception e) {
                                exc = e;
                                backupRestoreActivity.f18140 = false;
                            }
                        } else {
                            if (m10943 != 0) {
                                if (m10943 == 3) {
                                    bool = Boolean.TRUE;
                                    backupRestoreActivity.f18103 = bool;
                                    backupRestoreActivity.m10932();
                                    return;
                                }
                                return;
                            }
                            try {
                                rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i922), true, null);
                                return;
                            } catch (Exception e2) {
                                exc = e2;
                            }
                        }
                        d43.m4243(backupRestoreActivity, exc);
                        return;
                    case 1:
                        int i1022 = BackupRestoreActivity.f18095;
                        cr m10931 = backupRestoreActivity.m10931();
                        String m10923 = backupRestoreActivity.m10923(m10931);
                        if (!TextUtils.isEmpty(m10923)) {
                            d43.m4315(backupRestoreActivity, m10923, 1);
                            return;
                        }
                        int mo4054 = m10931.mo4054();
                        ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                        if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                            backupRestoreActivity.m10953(m10931, efVar.f5009);
                            return;
                        } else {
                            p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                            return;
                        }
                    case 2:
                        int i1122 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10940(null);
                        return;
                    case 3:
                        int i1222 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                        return;
                    case 4:
                        int i132 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 5:
                        int i142 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 6:
                        int i152 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10956();
                        return;
                    case 7:
                        int i162 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.O();
                        return;
                    case 8:
                        bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                        backupRestoreActivity.f18103 = bool;
                        backupRestoreActivity.m10932();
                        return;
                    case 9:
                        int i172 = BackupRestoreActivity.f18095;
                        CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                        if (backupRestoreActivity.m10949()) {
                            p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                            return;
                        }
                        return;
                    case 10:
                        int i18 = BackupRestoreActivity.f18095;
                        d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                        return;
                    default:
                        backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                        ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                        boolean z2 = backupRestoreActivity.f18138;
                        m4567.f11163 = z2;
                        d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                        backupRestoreActivity.m10928();
                        return;
                }
            }
        });
        this.f18119.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f17255;

            {
                this.f17255 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Exception exc;
                Boolean bool;
                df dfVar;
                int i62 = i3;
                BackupRestoreActivity backupRestoreActivity = this.f17255;
                int i72 = 0;
                switch (i62) {
                    case 0:
                        int i82 = BackupRestoreActivity.f18095;
                        int m10943 = backupRestoreActivity.m10943();
                        if (m10943 == 1) {
                            idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                            return;
                        }
                        int i922 = 2;
                        if (m10943 == 2) {
                            try {
                                backupRestoreActivity.f18140 = true;
                                Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                return;
                            } catch (Exception e) {
                                exc = e;
                                backupRestoreActivity.f18140 = false;
                            }
                        } else {
                            if (m10943 != 0) {
                                if (m10943 == 3) {
                                    bool = Boolean.TRUE;
                                    backupRestoreActivity.f18103 = bool;
                                    backupRestoreActivity.m10932();
                                    return;
                                }
                                return;
                            }
                            try {
                                rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i922), true, null);
                                return;
                            } catch (Exception e2) {
                                exc = e2;
                            }
                        }
                        d43.m4243(backupRestoreActivity, exc);
                        return;
                    case 1:
                        int i1022 = BackupRestoreActivity.f18095;
                        cr m10931 = backupRestoreActivity.m10931();
                        String m10923 = backupRestoreActivity.m10923(m10931);
                        if (!TextUtils.isEmpty(m10923)) {
                            d43.m4315(backupRestoreActivity, m10923, 1);
                            return;
                        }
                        int mo4054 = m10931.mo4054();
                        ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                        if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                            backupRestoreActivity.m10953(m10931, efVar.f5009);
                            return;
                        } else {
                            p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                            return;
                        }
                    case 2:
                        int i1122 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10940(null);
                        return;
                    case 3:
                        int i1222 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                        return;
                    case 4:
                        int i132 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 5:
                        int i142 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 6:
                        int i152 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10956();
                        return;
                    case 7:
                        int i162 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.O();
                        return;
                    case 8:
                        bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                        backupRestoreActivity.f18103 = bool;
                        backupRestoreActivity.m10932();
                        return;
                    case 9:
                        int i172 = BackupRestoreActivity.f18095;
                        CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                        if (backupRestoreActivity.m10949()) {
                            p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                            return;
                        }
                        return;
                    case 10:
                        int i18 = BackupRestoreActivity.f18095;
                        d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                        return;
                    default:
                        backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                        ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                        boolean z2 = backupRestoreActivity.f18138;
                        m4567.f11163 = z2;
                        d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                        backupRestoreActivity.m10928();
                        return;
                }
            }
        });
        final int i132 = 5;
        this.f18120.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f17255;

            {
                this.f17255 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Exception exc;
                Boolean bool;
                df dfVar;
                int i62 = i132;
                BackupRestoreActivity backupRestoreActivity = this.f17255;
                int i72 = 0;
                switch (i62) {
                    case 0:
                        int i82 = BackupRestoreActivity.f18095;
                        int m10943 = backupRestoreActivity.m10943();
                        if (m10943 == 1) {
                            idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                            return;
                        }
                        int i922 = 2;
                        if (m10943 == 2) {
                            try {
                                backupRestoreActivity.f18140 = true;
                                Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                return;
                            } catch (Exception e) {
                                exc = e;
                                backupRestoreActivity.f18140 = false;
                            }
                        } else {
                            if (m10943 != 0) {
                                if (m10943 == 3) {
                                    bool = Boolean.TRUE;
                                    backupRestoreActivity.f18103 = bool;
                                    backupRestoreActivity.m10932();
                                    return;
                                }
                                return;
                            }
                            try {
                                rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i922), true, null);
                                return;
                            } catch (Exception e2) {
                                exc = e2;
                            }
                        }
                        d43.m4243(backupRestoreActivity, exc);
                        return;
                    case 1:
                        int i1022 = BackupRestoreActivity.f18095;
                        cr m10931 = backupRestoreActivity.m10931();
                        String m10923 = backupRestoreActivity.m10923(m10931);
                        if (!TextUtils.isEmpty(m10923)) {
                            d43.m4315(backupRestoreActivity, m10923, 1);
                            return;
                        }
                        int mo4054 = m10931.mo4054();
                        ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                        if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                            backupRestoreActivity.m10953(m10931, efVar.f5009);
                            return;
                        } else {
                            p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                            return;
                        }
                    case 2:
                        int i1122 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10940(null);
                        return;
                    case 3:
                        int i1222 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                        return;
                    case 4:
                        int i1322 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 5:
                        int i142 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 6:
                        int i152 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10956();
                        return;
                    case 7:
                        int i162 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.O();
                        return;
                    case 8:
                        bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                        backupRestoreActivity.f18103 = bool;
                        backupRestoreActivity.m10932();
                        return;
                    case 9:
                        int i172 = BackupRestoreActivity.f18095;
                        CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                        if (backupRestoreActivity.m10949()) {
                            p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                            return;
                        }
                        return;
                    case 10:
                        int i18 = BackupRestoreActivity.f18095;
                        d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                        return;
                    default:
                        backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                        ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                        boolean z2 = backupRestoreActivity.f18138;
                        m4567.f11163 = z2;
                        d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                        backupRestoreActivity.m10928();
                        return;
                }
            }
        });
        BackupScheduleConfig m69122 = lt2.m6912(this);
        this.f18118.setChecked(m69122.isEnabled());
        final int i142 = 8;
        this.f18109.setVisibility(!m69122.isEnabled() ? 0 : 8);
        this.f18115.setChecked(m69122.isWifiOnly());
        final int i152 = 6;
        this.O.setText(String.valueOf(m69122.getIntervalHours() <= 0 ? m69122.getIntervalHours() : 6));
        this.f18116.setText(String.valueOf(m69122.getMaxBackupsToKeep()));
        m10929(m69122.getSelectedDataCategories());
        decryptedBackupPassword = m69122.getDecryptedBackupPassword();
        if (decryptedBackupPassword == null) {
        }
        this.f18117.setText(decryptedBackupPassword);
        Integer m78542 = d43.m4567(getApplicationContext()).m7854(null);
        strArr = new String[]{getString(R.string.backup_periodically), getString(R.string.app_action_opened), getString(R.string.app_action_closed)};
        this.f18108.setAdapter(new rh1(this, m78542, strArr));
        appAction = m69122.getAppAction();
        if (appAction >= 0) {
        }
        this.f18108.setText(strArr[0]);
        this.f18108.setOnItemClickListener(new AdapterView.OnItemClickListener(this) { // from class: i.yd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f16707;

            {
                this.f16707 = this;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i1022, long j) {
                Boolean bool;
                int i1122 = i2;
                BackupRestoreActivity backupRestoreActivity = this.f16707;
                if (i1122 != 0) {
                    int i1222 = BackupRestoreActivity.f18095;
                    backupRestoreActivity.m10950();
                } else {
                    if (i1022 == 3) {
                        bool = (backupRestoreActivity.f18103 == null && backupRestoreActivity.f18126.m10265(3)) ? Boolean.FALSE : null;
                        backupRestoreActivity.m10932();
                        backupRestoreActivity.m10955();
                    }
                    backupRestoreActivity.f18103 = bool;
                    backupRestoreActivity.m10932();
                    backupRestoreActivity.m10955();
                }
                backupRestoreActivity.m10956();
            }
        });
        this.f18118.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.ae

            /* renamed from: ۦۖۨ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f2677;

            {
                this.f2677 = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                int i82 = i112;
                BackupRestoreActivity backupRestoreActivity = this.f2677;
                if (i82 != 0) {
                    if (i82 != 1) {
                        backupRestoreActivity.f18109.setVisibility(z2 ? 0 : 8);
                        backupRestoreActivity.m10950();
                    } else if (backupRestoreActivity.f18137) {
                        return;
                    } else {
                        backupRestoreActivity.m10954();
                    }
                } else {
                    if (backupRestoreActivity.f18137) {
                        return;
                    }
                    backupRestoreActivity.f18137 = true;
                    try {
                        Iterator it2 = backupRestoreActivity.f18125.iterator();
                        while (it2.hasNext()) {
                            ((CheckBox) it2.next()).setChecked(z2);
                        }
                        backupRestoreActivity.f18137 = false;
                        backupRestoreActivity.m10957(backupRestoreActivity.m10944());
                    } catch (Throwable th) {
                        backupRestoreActivity.f18137 = false;
                        throw th;
                    }
                }
                backupRestoreActivity.m10956();
            }
        });
        this.f18115.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f17255;

            {
                this.f17255 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Exception exc;
                Boolean bool;
                df dfVar;
                int i62 = i152;
                BackupRestoreActivity backupRestoreActivity = this.f17255;
                int i72 = 0;
                switch (i62) {
                    case 0:
                        int i82 = BackupRestoreActivity.f18095;
                        int m10943 = backupRestoreActivity.m10943();
                        if (m10943 == 1) {
                            idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                            return;
                        }
                        int i922 = 2;
                        if (m10943 == 2) {
                            try {
                                backupRestoreActivity.f18140 = true;
                                Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                return;
                            } catch (Exception e) {
                                exc = e;
                                backupRestoreActivity.f18140 = false;
                            }
                        } else {
                            if (m10943 != 0) {
                                if (m10943 == 3) {
                                    bool = Boolean.TRUE;
                                    backupRestoreActivity.f18103 = bool;
                                    backupRestoreActivity.m10932();
                                    return;
                                }
                                return;
                            }
                            try {
                                rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i922), true, null);
                                return;
                            } catch (Exception e2) {
                                exc = e2;
                            }
                        }
                        d43.m4243(backupRestoreActivity, exc);
                        return;
                    case 1:
                        int i1022 = BackupRestoreActivity.f18095;
                        cr m10931 = backupRestoreActivity.m10931();
                        String m10923 = backupRestoreActivity.m10923(m10931);
                        if (!TextUtils.isEmpty(m10923)) {
                            d43.m4315(backupRestoreActivity, m10923, 1);
                            return;
                        }
                        int mo4054 = m10931.mo4054();
                        ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                        if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                            backupRestoreActivity.m10953(m10931, efVar.f5009);
                            return;
                        } else {
                            p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                            return;
                        }
                    case 2:
                        int i1122 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10940(null);
                        return;
                    case 3:
                        int i1222 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                        return;
                    case 4:
                        int i1322 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 5:
                        int i1422 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 6:
                        int i1522 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10956();
                        return;
                    case 7:
                        int i162 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.O();
                        return;
                    case 8:
                        bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                        backupRestoreActivity.f18103 = bool;
                        backupRestoreActivity.m10932();
                        return;
                    case 9:
                        int i172 = BackupRestoreActivity.f18095;
                        CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                        if (backupRestoreActivity.m10949()) {
                            p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                            return;
                        }
                        return;
                    case 10:
                        int i18 = BackupRestoreActivity.f18095;
                        d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                        return;
                    default:
                        backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                        ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                        boolean z2 = backupRestoreActivity.f18138;
                        m4567.f11163 = z2;
                        d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                        backupRestoreActivity.m10928();
                        return;
                }
            }
        });
        MaterialEditText materialEditText8 = this.f18117;
        materialEditText8.addTextChangedListener(new bb(this, materialEditText8, i2));
        MaterialEditText materialEditText22 = this.O;
        materialEditText22.addTextChangedListener(new pe(this, materialEditText22, 1));
        MaterialEditText materialEditText32 = this.f18116;
        materialEditText32.addTextChangedListener(new pe(this, materialEditText32, 0));
        m10954();
        m10950();
        str = d43.m4567(this).f11175;
        if (!TextUtils.isEmpty(str)) {
        }
        if (this.f18103 == null) {
            this.f18103 = Boolean.FALSE;
        }
        m10932();
        View.OnClickListener onClickListener22 = new View.OnClickListener(this) { // from class: i.zd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f17255;

            {
                this.f17255 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Exception exc;
                Boolean bool;
                df dfVar;
                int i62 = i142;
                BackupRestoreActivity backupRestoreActivity = this.f17255;
                int i72 = 0;
                switch (i62) {
                    case 0:
                        int i82 = BackupRestoreActivity.f18095;
                        int m10943 = backupRestoreActivity.m10943();
                        if (m10943 == 1) {
                            idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                            return;
                        }
                        int i922 = 2;
                        if (m10943 == 2) {
                            try {
                                backupRestoreActivity.f18140 = true;
                                Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                return;
                            } catch (Exception e) {
                                exc = e;
                                backupRestoreActivity.f18140 = false;
                            }
                        } else {
                            if (m10943 != 0) {
                                if (m10943 == 3) {
                                    bool = Boolean.TRUE;
                                    backupRestoreActivity.f18103 = bool;
                                    backupRestoreActivity.m10932();
                                    return;
                                }
                                return;
                            }
                            try {
                                rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i922), true, null);
                                return;
                            } catch (Exception e2) {
                                exc = e2;
                            }
                        }
                        d43.m4243(backupRestoreActivity, exc);
                        return;
                    case 1:
                        int i1022 = BackupRestoreActivity.f18095;
                        cr m10931 = backupRestoreActivity.m10931();
                        String m10923 = backupRestoreActivity.m10923(m10931);
                        if (!TextUtils.isEmpty(m10923)) {
                            d43.m4315(backupRestoreActivity, m10923, 1);
                            return;
                        }
                        int mo4054 = m10931.mo4054();
                        ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                        if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                            backupRestoreActivity.m10953(m10931, efVar.f5009);
                            return;
                        } else {
                            p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                            return;
                        }
                    case 2:
                        int i1122 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10940(null);
                        return;
                    case 3:
                        int i1222 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                        return;
                    case 4:
                        int i1322 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 5:
                        int i1422 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 6:
                        int i1522 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10956();
                        return;
                    case 7:
                        int i162 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.O();
                        return;
                    case 8:
                        bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                        backupRestoreActivity.f18103 = bool;
                        backupRestoreActivity.m10932();
                        return;
                    case 9:
                        int i172 = BackupRestoreActivity.f18095;
                        CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                        if (backupRestoreActivity.m10949()) {
                            p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                            return;
                        }
                        return;
                    case 10:
                        int i18 = BackupRestoreActivity.f18095;
                        d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                        return;
                    default:
                        backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                        ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                        boolean z2 = backupRestoreActivity.f18138;
                        m4567.f11163 = z2;
                        d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                        backupRestoreActivity.m10928();
                        return;
                }
            }
        };
        this.f18110.setOnClickListener(onClickListener22);
        this.f18111.setOnClickListener(onClickListener22);
        final int i162 = 9;
        this.f18135.setOnClickListener(new View.OnClickListener(this) { // from class: i.zd

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BackupRestoreActivity f17255;

            {
                this.f17255 = this;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                Exception exc;
                Boolean bool;
                df dfVar;
                int i62 = i162;
                BackupRestoreActivity backupRestoreActivity = this.f17255;
                int i72 = 0;
                switch (i62) {
                    case 0:
                        int i82 = BackupRestoreActivity.f18095;
                        int m10943 = backupRestoreActivity.m10943();
                        if (m10943 == 1) {
                            idm.internet.download.manager.a.m10872(backupRestoreActivity, backupRestoreActivity.isDarkTheme(), Scopes.DRIVE_APPFOLDER, new ce(backupRestoreActivity, i72), null);
                            return;
                        }
                        int i922 = 2;
                        if (m10943 == 2) {
                            try {
                                backupRestoreActivity.f18140 = true;
                                Auth.startOAuth2PKCE(backupRestoreActivity, "556ccncdfuagpg7", DbxRequestConfig.newBuilder("1DM-Backup/1.0").build(), Arrays.asList("files.metadata.read", "files.content.read", "files.content.write", "account_info.read"));
                                return;
                            } catch (Exception e) {
                                exc = e;
                                backupRestoreActivity.f18140 = false;
                            }
                        } else {
                            if (m10943 != 0) {
                                if (m10943 == 3) {
                                    bool = Boolean.TRUE;
                                    backupRestoreActivity.f18103 = bool;
                                    backupRestoreActivity.m10932();
                                    return;
                                }
                                return;
                            }
                            try {
                                rz0.m9028(backupRestoreActivity, new wd(backupRestoreActivity, i922), true, null);
                                return;
                            } catch (Exception e2) {
                                exc = e2;
                            }
                        }
                        d43.m4243(backupRestoreActivity, exc);
                        return;
                    case 1:
                        int i1022 = BackupRestoreActivity.f18095;
                        cr m10931 = backupRestoreActivity.m10931();
                        String m10923 = backupRestoreActivity.m10923(m10931);
                        if (!TextUtils.isEmpty(m10923)) {
                            d43.m4315(backupRestoreActivity, m10923, 1);
                            return;
                        }
                        int mo4054 = m10931.mo4054();
                        ef efVar = (ef) backupRestoreActivity.f18142.get(Integer.valueOf(mo4054));
                        if (efVar != null && System.currentTimeMillis() - efVar.f5010 < 60000) {
                            backupRestoreActivity.m10953(m10931, efVar.f5009);
                            return;
                        } else {
                            p7.m8078().m8122(new ee(backupRestoreActivity, m10931, new ei1(backupRestoreActivity).title(R.string.please_wait).content(R.string.fetching_storage_info).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), mo4054, 0));
                            return;
                        }
                    case 2:
                        int i1122 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10940(null);
                        return;
                    case 3:
                        int i1222 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10959(false, null, backupRestoreActivity.m10947(), true, new wd(backupRestoreActivity, 6));
                        return;
                    case 4:
                        int i1322 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), false);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 5:
                        int i1422 = BackupRestoreActivity.f18095;
                        dfVar = new df(backupRestoreActivity, backupRestoreActivity.m10931(), true);
                        dfVar.show(backupRestoreActivity);
                        return;
                    case 6:
                        int i1522 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.m10956();
                        return;
                    case 7:
                        int i1622 = BackupRestoreActivity.f18095;
                        backupRestoreActivity.O();
                        return;
                    case 8:
                        bool = Boolean.valueOf(!Boolean.TRUE.equals(backupRestoreActivity.f18103));
                        backupRestoreActivity.f18103 = bool;
                        backupRestoreActivity.m10932();
                        return;
                    case 9:
                        int i172 = BackupRestoreActivity.f18095;
                        CustomRestServerConfig m10926 = backupRestoreActivity.m10926();
                        if (backupRestoreActivity.m10949()) {
                            p7.m8078().m8122(new o7(backupRestoreActivity, new yy(m10926), new ei1(backupRestoreActivity).title(R.string.test_connection).content(R.string.please_wait).progress(true, 0).positiveText(R.string.action_cancel).cancelable(false).show(), 4));
                            return;
                        }
                        return;
                    case 10:
                        int i18 = BackupRestoreActivity.f18095;
                        d43.m4319(backupRestoreActivity.getApplicationContext(), d43.m4567(backupRestoreActivity.getApplicationContext()).f10986, true);
                        return;
                    default:
                        backupRestoreActivity.f18138 = !backupRestoreActivity.f18138;
                        ox0 m4567 = d43.m4567(backupRestoreActivity.getApplicationContext());
                        boolean z2 = backupRestoreActivity.f18138;
                        m4567.f11163 = z2;
                        d43.m4566(d43.f4112).m7591("backup_data_categories_expanded", z2);
                        backupRestoreActivity.m10928();
                        return;
                }
            }
        });
        isEmpty = TextUtils.isEmpty(d43.m4567(getApplicationContext()).f10986);
        EButton eButton22 = this.f18134;
        if (isEmpty) {
        }
        MaterialEditText materialEditText42 = this.f18132;
        materialEditText42.addTextChangedListener(new bb(this, materialEditText42, i2));
        MaterialEditText materialEditText52 = this.f18133;
        materialEditText52.addTextChangedListener(new bb(this, materialEditText52, i2));
        MaterialEditText materialEditText62 = this.f18131;
        materialEditText62.addTextChangedListener(new bb(this, materialEditText62, i2));
        MaterialEditText materialEditText72 = this.f18136;
        materialEditText72.addTextChangedListener(new bb(this, materialEditText72, i2));
        m10936();
        m10955();
        getOnBackPressedDispatcher().m4913(this, new qe(this));
        this.f18130 = m10924();
        this.f18128 = m10925();
        this.f18123 = this.f18129;
        m10956();
        backupImporter$ImportResult = this.f18145;
        if (backupImporter$ImportResult == null) {
        }
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_backup_restore, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        if (m7873 != null) {
            rz0.m9062(menu.findItem(R.id.action_reset), m7873.intValue());
        }
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_reset) {
            return super.onOptionsItemSelected(menuItem);
        }
        new ei1(this).autoDismiss(false).title(R.string.reset_configurations_title).items(this.f18143).itemsCallbackMultiChoice(null, new wd(this, 0)).onNegative(new c5(9)).positiveText(android.R.string.ok).negativeText(android.R.string.cancel).show();
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("selectedDataCategories");
        if (integerArrayList != null) {
            m10929((Integer[]) integerArrayList.toArray(new Integer[0]));
        }
        if (bundle.containsKey("localBackupPath")) {
            this.f18129 = bundle.getString("localBackupPath");
        }
        m10932();
        this.f18109.setVisibility(this.f18118.isChecked() ? 0 : 8);
        m10950();
        m10955();
        m10956();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        m10936();
        this.f18142.clear();
        if (this.f18140) {
            this.f18140 = false;
            try {
                DbxCredential dbxCredential = Auth.getDbxCredential();
                if (dbxCredential != null) {
                    d43.m4567(this).m7970(dbxCredential.toString());
                    d43.m4244(this, getString(R.string.dropbox_token_saved), 1);
                }
            } catch (Exception unused) {
            }
        }
        m10955();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, i.st, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Integer[] numArr = this.f18121;
        if (numArr != null) {
            int[] iArr = new int[numArr.length];
            int i2 = 0;
            while (true) {
                Integer[] numArr2 = this.f18121;
                if (i2 >= numArr2.length) {
                    break;
                }
                iArr[i2] = numArr2[i2].intValue();
                i2++;
            }
            bundle.putIntArray("pendingExportOptions", iArr);
        }
        String str = this.f18122;
        if (str != null) {
            bundle.putString("pendingExportPassword", str);
        }
        bundle.putBoolean("pendingDropboxAuth", this.f18140);
        bundle.putIntegerArrayList("selectedDataCategories", new ArrayList<>(Arrays.asList(m10947())));
        bundle.putString("localBackupPath", this.f18129);
        Boolean bool = this.f18103;
        if (bool != null) {
            bundle.putBoolean("customRestFieldsExpanded", bool.booleanValue());
        }
        BackupImporter$ImportResult backupImporter$ImportResult = this.f18145;
        if (backupImporter$ImportResult != null) {
            bundle.putParcelable("pendingRestoreWarning", backupImporter$ImportResult);
        }
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final String m10923(cr crVar) {
        int m10942 = m10942(crVar);
        if (m10942 == 1) {
            return null;
        }
        return this.f18126.m10242(m10942);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final String[] m10924() {
        return new String[]{m10920(this.f18099), Arrays.toString(m10947()), m10922(this.f18117), Boolean.toString(this.f18118.isChecked()), m10921(this.O), m10921(this.f18116), Boolean.toString(this.f18115.isChecked()), m10920(this.f18108)};
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final String[] m10925() {
        return new String[]{m10921(this.f18132), m10921(this.f18136), m10921(this.f18133), m10922(this.f18131)};
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final CustomRestServerConfig m10926() {
        CustomRestServerConfig customRestServerConfig = new CustomRestServerConfig();
        customRestServerConfig.setApiBaseUrl(m10921(this.f18132));
        customRestServerConfig.setUsername(m10921(this.f18133));
        customRestServerConfig.setPassword(m10922(this.f18131));
        customRestServerConfig.setApiPrefix(m10921(this.f18136));
        return customRestServerConfig;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m10927(Integer[] numArr, String str, lf lfVar) {
        if (numArr != null) {
            int length = numArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                Integer num = numArr[i2];
                if (num == null || num.intValue() != 15) {
                    i2++;
                } else if (TextUtils.isEmpty(str)) {
                    p7.m8078().m8122(new z4(6, this, lfVar));
                    return;
                }
            }
        }
        lfVar.mo5474(false);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m10928() {
        int i2;
        int i3 = this.f18138 ? 0 : 8;
        CheckBox checkBox = this.f18114;
        if (checkBox != null) {
            checkBox.setVisibility(i3);
        }
        LinearLayout linearLayout = this.f18113;
        if (linearLayout != null) {
            linearLayout.setVisibility(i3);
        }
        ImageView imageView = this.f18127;
        int i4 = this.f18138 ? R.attr.collapseIcon : R.attr.expandIcon;
        if (imageView != null) {
            TypedValue typedValue = new TypedValue();
            if (!getTheme().resolveAttribute(i4, typedValue, true) || (i2 = typedValue.resourceId) == 0) {
                return;
            }
            imageView.setImageResource(i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
    
        ((carbon.widget.CheckBox) r0.get(r6)).setChecked(true);
     */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10929(Integer[] numArr) {
        ArrayList arrayList = this.f18125;
        if (numArr != null) {
            this.f18137 = true;
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((CheckBox) it.next()).setChecked(false);
                }
                for (Integer num : numArr) {
                    int intValue = num.intValue();
                    int i2 = 0;
                    while (true) {
                        nd0[] nd0VarArr = rz0.f13212;
                        if (i2 < 17) {
                            nd0 nd0Var = nd0VarArr[i2];
                            if (nd0Var.f10205 == intValue || nd0Var.f10206 == intValue) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
            } finally {
                this.f18137 = false;
            }
        }
        m10954();
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final cr m10930(int i2) {
        if (i2 != 0) {
            if (i2 == 1) {
                return yr0.m10202(this);
            }
            if (i2 == 2) {
                return fd0.m5354(this);
            }
            if (i2 != 3) {
                return null;
            }
            return yy.m10227(this);
        }
        String str = this.f18129;
        synchronized (db1.f4318) {
            if (str == null) {
                db1 db1Var = db1.f4319;
                if (db1Var == null) {
                    db1Var = new db1(d43.m4567(d43.f4112).f10951);
                    db1.f4319 = db1Var;
                }
                return db1Var;
            }
            if (db1.f4319 == null) {
                db1.f4319 = new db1(str);
            } else if (!TextUtils.isEmpty(str)) {
                db1.f4319.f4320 = str;
            }
            return db1.f4319;
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final cr m10931() {
        return m10943() == 0 ? new db1(this.f18129) : (m10943() == 3 && m10945()) ? new yy(m10926()) : m10930(m10943());
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m10932() {
        int i2;
        if (this.f18107 == null || this.f18111 == null) {
            return;
        }
        boolean z = m10943() == 3 && this.f18103 != null;
        boolean equals = Boolean.TRUE.equals(this.f18103);
        LinearLayout linearLayout = this.f18106;
        if (linearLayout != null) {
            linearLayout.setVisibility(z ? 0 : 8);
        }
        this.f18107.setVisibility(equals ? 0 : 8);
        ImageView imageView = this.f18111;
        int i3 = equals ? R.attr.collapseIcon : R.attr.expandIcon;
        if (imageView != null) {
            TypedValue typedValue = new TypedValue();
            if (!getTheme().resolveAttribute(i3, typedValue, true) || (i2 = typedValue.resourceId) == 0) {
                return;
            }
            imageView.setImageResource(i2);
        }
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final void m10933(final MaterialEditText materialEditText) {
        if (materialEditText != null) {
            m10934(materialEditText, (materialEditText.getInputType() & 144) == 144);
            materialEditText.setOnFocusChangeListener(new t81(this, materialEditText, 2));
            materialEditText.setOnTouchListener(new View.OnTouchListener() { // from class: i.be
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    int i2 = BackupRestoreActivity.f18095;
                    if (motionEvent.getAction() != 1) {
                        return false;
                    }
                    MaterialEditText materialEditText2 = materialEditText;
                    if (materialEditText2.getCompoundDrawables()[2] == null || motionEvent.getX() < (materialEditText2.getWidth() - materialEditText2.getPaddingRight()) - r3.getBounds().width()) {
                        return false;
                    }
                    Typeface typeface = materialEditText2.getTypeface();
                    boolean z = (materialEditText2.getInputType() & 144) == 144;
                    materialEditText2.setInputType((z ? 128 : 144) | 1);
                    materialEditText2.setTypeface(typeface);
                    if (materialEditText2.getText() != null) {
                        materialEditText2.setSelection(materialEditText2.getText().length());
                    }
                    BackupRestoreActivity.this.m10934(materialEditText2, !z);
                    view.performClick();
                    return true;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10934(MaterialEditText materialEditText, boolean z) {
        int i2;
        int i3;
        int primaryColor;
        Drawable resolveDrawableAttribute;
        int i4 = z ? R.attr.visibilityOffIcon : R.attr.visibilityIcon;
        int baseColor = materialEditText.getBaseColor();
        if (!materialEditText.isEnabled()) {
            i2 = 16777215 & baseColor;
            i3 = b23.m3639(baseColor) ? 1275068416 : 1107296256;
        } else {
            if (materialEditText.hasFocus()) {
                primaryColor = materialEditText.getPrimaryColor();
                resolveDrawableAttribute = DrawableUtils.resolveDrawableAttribute(this, i4);
                if (resolveDrawableAttribute != null) {
                    resolveDrawableAttribute = resolveDrawableAttribute.mutate();
                    resolveDrawableAttribute.setColorFilter(primaryColor, PorterDuff.Mode.SRC_IN);
                    resolveDrawableAttribute.setBounds(0, 0, resolveDrawableAttribute.getIntrinsicWidth(), resolveDrawableAttribute.getIntrinsicHeight());
                }
                if (resolveDrawableAttribute == null) {
                    materialEditText.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, resolveDrawableAttribute, (Drawable) null);
                    return;
                }
                return;
            }
            i2 = 16777215 & baseColor;
            i3 = b23.m3639(baseColor) ? -16777216 : -1979711488;
        }
        primaryColor = i3 | i2;
        resolveDrawableAttribute = DrawableUtils.resolveDrawableAttribute(this, i4);
        if (resolveDrawableAttribute != null) {
        }
        if (resolveDrawableAttribute == null) {
        }
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public final void m10935(String str, boolean z) {
        this.f18100.setText(d43.m4384(z ? d43.m4485(this) : d43.m4483(this), str));
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final void m10936() {
        ox0 m4567 = d43.m4567(this);
        m4567.getClass();
        nx0 m4566 = d43.m4566(this);
        m4567.f11173 = d43.m4247(m4566.m7603("last_backup_timestamp", "0"), 0L);
        m4567.f11170 = m4566.m7603("last_backup_provider", "");
        String m7603 = m4566.m7603("last_backup_error", "");
        long j = m4567.f11173;
        String str = m4567.f11170;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (j > 0) {
            spannableStringBuilder.append((CharSequence) getString(R.string.last_backup_at, new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(new Date(j))));
            if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.append((CharSequence) " (").append((CharSequence) str).append((CharSequence) ")");
            }
        }
        if (!TextUtils.isEmpty(m7603)) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            spannableStringBuilder.append(d43.m4384(d43.m4483(getApplicationContext()), getString(R.string.last_backup_error, m7603)));
        }
        this.f18104.setText(spannableStringBuilder);
        this.f18104.setVisibility(spannableStringBuilder.length() > 0 ? 0 : 8);
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final void m10937(lx0 lx0Var, List list, String str, boolean z, mi1 mi1Var, mi1 mi1Var2, Runnable runnable) {
        if (mi1Var != null) {
            runOnUiThread(new z4(5, this, mi1Var));
        }
        p7.m8078().m8122(new he(lx0Var, mi1Var, mi1Var2, this, runnable, str, list, z));
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final boolean m10938() {
        String[] strArr = this.f18130;
        return (strArr == null || (Arrays.equals(strArr, m10924()) && TextUtils.equals(this.f18123, this.f18129) && !m10945())) ? false : true;
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final void m10939(String str, Integer[] numArr) {
        this.f18121 = numArr;
        this.f18122 = str;
        x2 x2Var = this.f18139;
        Intent m8946 = rz0.m8946(null);
        try {
            x2Var.mo4195(m8946);
        } catch (Exception e) {
            if (!m8946.hasExtra("android.provider.extra.INITIAL_URI")) {
                rz0.m8990(this, m8946, e);
                return;
            }
            Intent m89462 = rz0.m8946(null);
            try {
                x2Var.mo4195(m89462);
            } catch (Exception e2) {
                rz0.m8990(this, m89462, e2);
            }
        }
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final void m10940(Runnable runnable) {
        if (m10948()) {
            Integer[] m10947 = m10947();
            String m10922 = m10922(this.f18117);
            m10927(m10947, TextUtils.isEmpty(m10922) ? null : m10922, new g4(this, m10947, m10922, runnable, 2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L8;
     */
    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m10941() {
        String string;
        if (!m10948()) {
            return false;
        }
        if (this.f18118.isChecked()) {
            string = m10923(m10931());
        }
        if (m10945()) {
            if (!m10949()) {
                return false;
            }
            String m10100 = d43.f4186.m10100(m10926());
            ox0 m4567 = d43.m4567(getApplicationContext());
            m4567.getClass();
            if (d43.m4566(d43.f4112).m7590("custom_rest_server_config", m10100)) {
                m4567.f11175 = m10100;
                this.f18142.remove(3);
                m10955();
            }
            string = getString(R.string.backup_settings_save_failed);
            d43.m4315(this, string, 1);
            return false;
        }
        if (!TextUtils.equals(this.f18123, this.f18129)) {
            ox0 m45672 = d43.m4567(this);
            String str = this.f18129;
            m45672.getClass();
            if (d43.m4566(d43.f4112).m7590("local_backup_path", str != null ? str : "")) {
                m45672.f10951 = str;
            }
            string = getString(R.string.backup_settings_save_failed);
            d43.m4315(this, string, 1);
            return false;
        }
        BackupScheduleConfig backupScheduleConfig = new BackupScheduleConfig();
        backupScheduleConfig.setEnabled(this.f18118.isChecked());
        backupScheduleConfig.setIntervalHours(Integer.parseInt(m10921(this.O)));
        backupScheduleConfig.setWifiOnly(this.f18115.isChecked());
        backupScheduleConfig.setMaxBackupsToKeep(Integer.parseInt(m10921(this.f18116)));
        String m10920 = m10920(this.f18108);
        String[] strArr = {getString(R.string.backup_periodically), getString(R.string.app_action_opened), getString(R.string.app_action_closed)};
        int i2 = 0;
        while (true) {
            if (i2 >= 3) {
                i2 = 0;
                break;
            }
            if (strArr[i2].equals(m10920)) {
                break;
            }
            i2++;
        }
        backupScheduleConfig.setAppAction(i2);
        String m10922 = m10922(this.f18117);
        if (TextUtils.isEmpty(m10922)) {
            m10922 = null;
        }
        backupScheduleConfig.setBackupPassword(m10922 != null ? d43.m4437(m10922) : null);
        ox0 m45673 = d43.m4567(this);
        m45673.getClass();
        if (d43.m4566(d43.f4112).m7590("backup_password", d43.m4437(m10922 != null ? m10922 : ""))) {
            m45673.f11171 = m10922;
            backupScheduleConfig.setProviderType(m10943());
            backupScheduleConfig.setSelectedDataCategories(m10947());
            backupScheduleConfig.setUnencryptedBrowserPasswordsConfirmed(this.f18124);
            ox0 m45674 = d43.m4567(this);
            String m101002 = d43.f4186.m10100(backupScheduleConfig);
            m45674.getClass();
            if (d43.m4566(d43.f4112).m7590("backup_schedule_config", m101002)) {
                m45674.f11169 = m101002;
                if (this.f18118.isChecked()) {
                    lt2.m6900(this, backupScheduleConfig);
                } else {
                    zc3.m10348(this).m10350("idm_scheduled_backup");
                }
                this.f18109.setVisibility(this.f18118.isChecked() ? 0 : 8);
                this.f18130 = m10924();
                this.f18128 = m10925();
                this.f18123 = this.f18129;
                m10956();
                m10955();
                d43.m4244(this, getString(R.string.backup_settings_saved), 1);
                return true;
            }
        }
        string = getString(R.string.backup_settings_save_failed);
        d43.m4315(this, string, 1);
        return false;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int m10942(cr crVar) {
        int m10943 = m10943();
        if (m10943 != 0 && m10943 != 3) {
            return this.f18126.m10243(m10943, crVar);
        }
        if (!(m10943 == 0 ? !TextUtils.isEmpty(this.f18129) : m10926().isValid()) || crVar == null) {
            return 2;
        }
        return crVar.mo4057() ? 1 : 3;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final int m10943() {
        int indexOf = Arrays.asList(this.f18143).indexOf(this.f18099.getText().toString());
        if (indexOf < 0) {
            return 0;
        }
        return indexOf;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final int m10944() {
        Iterator it = this.f18125.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((CheckBox) it.next()).isChecked()) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final boolean m10945() {
        String[] strArr = this.f18128;
        return (strArr == null || Arrays.equals(strArr, m10925())) ? false : true;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final StringBuilder m10946(ki2 ki2Var, boolean z) {
        String string = getString(R.string.unknown);
        long j = ki2Var.f8443;
        String m4673 = j >= 0 ? d43.m4673(j, null, 1, false, false) : string;
        if (ki2Var.f8441) {
            string = getString(R.string.max_backups_unlimited);
        } else {
            long j2 = ki2Var.f8442;
            if (j2 >= 0) {
                string = d43.m4673(j2, null, 1, false, false);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getString(z ? R.string.backup_size : R.string.used_space));
        sb.append(": ");
        sb.append(m4673);
        sb.append("\n");
        sb.append(getString(R.string.backup_storage_capacity));
        sb.append(": ");
        sb.append(string);
        return sb;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final Integer[] m10947() {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.f18125;
            if (i2 >= arrayList2.size()) {
                return (Integer[]) arrayList.toArray(new Integer[0]);
            }
            if (((CheckBox) arrayList2.get(i2)).isChecked()) {
                arrayList.add(Integer.valueOf(rz0.f13212[i2].f10205));
            }
            i2++;
        }
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public final boolean m10948() {
        if (m10947().length == 0) {
            d43.m4315(this, getString(R.string.no_option_selected), 1);
        } else {
            boolean m10951 = m10951(this.O, 1);
            boolean m109512 = m10951(this.f18116, 0);
            if (!m10951 || !m109512) {
                this.f18109.setVisibility(0);
                (m10951 ? this.f18116 : this.O).requestFocus();
            } else if (!m10945() || m10949()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final boolean m10949() {
        int i2 = TextUtils.isEmpty(m10921(this.f18132)) ? R.string.field_required : m10926().isValid() ? 0 : R.string.invalid_url;
        MaterialEditText materialEditText = this.f18132;
        if (i2 == 0) {
            materialEditText.setError(null);
            return true;
        }
        materialEditText.setError(getString(i2));
        if (m10943() == 3) {
            this.f18103 = Boolean.TRUE;
            m10932();
            this.f18132.requestFocus();
            return false;
        }
        d43.m4315(this, getString(R.string.custom_rest_server) + ": " + getString(i2), 1);
        return false;
    }

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final void m10950() {
        if (this.f18101 != null) {
            String m10920 = m10920(this.f18108);
            boolean z = TextUtils.equals(m10920, getString(R.string.app_action_opened)) || TextUtils.equals(m10920, getString(R.string.app_action_closed));
            findViewById(R.id.tvScheduleIntervalHelp).setVisibility(z ? 0 : 8);
            ESwitch eSwitch = this.f18118;
            if (eSwitch == null || !eSwitch.isChecked()) {
                this.f18101.setText(R.string.off);
                return;
            }
            String m10921 = m10921(this.O);
            if (TextUtils.isEmpty(m10921)) {
                m10921 = HomeTabInfo.ALL_FRAG_POS;
            }
            this.f18101.setText(z ? getString(R.string.backup_schedule_action_interval, m10920, m10921) : getString(R.string.backup_schedule_every_x_hours, m10921));
        }
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public final boolean m10951(MaterialEditText materialEditText, int i2) {
        int i3;
        String m10921 = m10921(materialEditText);
        if (!TextUtils.isEmpty(m10921)) {
            try {
            } catch (NumberFormatException unused) {
                i3 = R.string.invalid_number;
            }
            if (Integer.parseInt(m10921) < i2) {
                materialEditText.setError(getString(R.string.minimum_value_is_x, Integer.valueOf(i2)));
                return false;
            }
            materialEditText.setError(null);
            return true;
        }
        i3 = R.string.field_required;
        materialEditText.setError(getString(i3));
        return false;
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public final void m10952(mi1 mi1Var, int i2, boolean z) {
        if (mi1Var.isShowing()) {
            mi1Var.m7281(i2);
            if (z && !mi1Var.f9656.isIndeterminate()) {
                IndeterminateHorizontalProgressDrawable indeterminateHorizontalProgressDrawable = new IndeterminateHorizontalProgressDrawable(this);
                int m8594 = qk0.m8594(this, android.R.attr.colorAccent, 0);
                Integer m7844 = d43.m4567(this).m7844(null);
                if (m7844 != null) {
                    m8594 = m7844.intValue();
                }
                indeterminateHorizontalProgressDrawable.setTint(m8594);
                mi1Var.f9656.setIndeterminateDrawable(indeterminateHorizontalProgressDrawable);
            }
            mi1Var.f9656.setIndeterminate(z);
            mi1Var.f9645.findViewById(R.id.label).setVisibility(z ? 8 : 0);
        }
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final void m10953(cr crVar, ki2 ki2Var) {
        StringBuilder m10946 = m10946(ki2Var, crVar.mo4054() != 3);
        if (ki2Var.f8444 >= 0) {
            m10946.append("\n\n");
            m10946.append(getString(R.string.files_backed_up));
            m10946.append(": ");
            m10946.append(ki2Var.f8444);
        }
        new ei1(this).title(getString(R.string.storage_stats_title, crVar.mo4053())).content(m10946.toString()).positiveText(R.string.close).show();
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final void m10954() {
        int m10944 = m10944();
        ArrayList arrayList = this.f18125;
        boolean z = !arrayList.isEmpty() && m10944 == arrayList.size();
        CheckBox checkBox = this.f18114;
        if (checkBox != null && checkBox.isChecked() != z) {
            this.f18137 = true;
            try {
                this.f18114.setChecked(z);
            } finally {
                this.f18137 = false;
            }
        }
        m10957(m10944);
    }

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public final void m10955() {
        String string;
        if (this.f18100 != null) {
            int m10943 = m10943();
            findViewById(R.id.backupNetworkOptions).setVisibility(m10943 == 0 ? 8 : 0);
            this.f18100.setVisibility(0);
            int m10942 = m10942(m10931());
            if (m10942 != 1) {
                m10935(this.f18126.m10242(m10942), false);
                return;
            }
            if (m10943 == 0) {
                string = getString(R.string.provider_connected_to, this.f18129);
            } else if (m10943 == 1 || m10943 == 2) {
                string = getString(R.string.provider_authenticated);
            } else if (m10943 != 3) {
                return;
            } else {
                string = getString(R.string.provider_configured_at, m10921(this.f18132));
            }
            m10935(string, true);
        }
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public final void m10956() {
        if (this.f18097 != null) {
            boolean m10938 = m10938();
            this.f18097.setEnabled(m10938);
            this.f18097.setAlpha(m10938 ? 1.0f : 0.5f);
        }
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final void m10957(int i2) {
        ETextView eTextView = this.f18102;
        if (eTextView != null) {
            eTextView.setText(getString(R.string.total_selected, Integer.valueOf(i2), Integer.valueOf(this.f18125.size())));
        }
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public final void m10958(BackupImporter$ImportResult backupImporter$ImportResult, Runnable runnable) {
        this.f18145 = backupImporter$ImportResult;
        boolean z = backupImporter$ImportResult.f18092;
        CharSequence charSequence = backupImporter$ImportResult.f18089;
        int i2 = 3;
        if (z) {
            charSequence = TextUtils.concat(charSequence, "\n\n", getString(R.string.device_restart_required_message));
        }
        new ei1(this).title(R.string.title_warning).content(charSequence).positiveText(R.string.close).cancelable(false).onPositive(new m1(this, backupImporter$ImportResult, runnable, i2)).show();
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public final void m10959(boolean z, String str, Integer[] numArr, boolean z2, ff ffVar) {
        boolean z3;
        View inflate = getLayoutInflater().inflate(R.layout.dialog_backup_selection, (ViewGroup) null);
        ETextView eTextView = (ETextView) inflate.findViewById(R.id.tvConfirmRestore);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.dataCheckboxContainerDialog);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.etDialogPassword);
        m10933(materialEditText);
        if (!z || TextUtils.isEmpty(str)) {
            eTextView.setVisibility(8);
        } else {
            eTextView.setVisibility(0);
            eTextView.setText(getString(R.string.confirm_restore_backup, str));
        }
        if (z2) {
            materialEditText.setVisibility(0);
            String m10922 = m10922(this.f18117);
            if (!TextUtils.isEmpty(m10922)) {
                materialEditText.setText(m10922);
            }
        } else {
            materialEditText.setVisibility(8);
        }
        ArrayList arrayList = new ArrayList();
        nd0[] nd0VarArr = rz0.f13212;
        for (int i2 = 0; i2 < 17; i2++) {
            nd0 nd0Var = nd0VarArr[i2];
            CheckBox checkBox = (CheckBox) getLayoutInflater().inflate(R.layout.row_backup_data_category, (ViewGroup) linearLayout, false);
            checkBox.setText(nd0Var.f10206);
            if (numArr != null) {
                for (Integer num : numArr) {
                    if (num.intValue() != nd0Var.f10205) {
                    }
                }
                z3 = false;
                checkBox.setChecked(z3);
                linearLayout.addView(checkBox);
                arrayList.add(checkBox);
            }
            z3 = true;
            checkBox.setChecked(z3);
            linearLayout.addView(checkBox);
            arrayList.add(checkBox);
        }
        new ei1(this).autoDismiss(false).title(z ? R.string.restore_backup : R.string.backup).customView(inflate, false).positiveText(android.R.string.ok).negativeText(android.R.string.cancel).onNegative(new c5(10)).onPositive(new de(this, arrayList, z, materialEditText, ffVar, 0)).show();
    }
}
