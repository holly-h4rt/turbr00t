package idm.internet.download.manager.userscript.activities;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.view.ESearchView;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.format.DateFormat;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.rengwuxian.materialedittext.ERecyclerView;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import i.a4;
import i.ab2;
import i.b90;
import i.c43;
import i.d13;
import i.d43;
import i.ei1;
import i.f03;
import i.f5;
import i.hi1;
import i.ht2;
import i.i03;
import i.j03;
import i.k13;
import i.l03;
import i.le1;
import i.nr2;
import i.rh1;
import i.rz0;
import i.sk;
import i.v3;
import i.vk;
import i.vm;
import i.vs1;
import i.yi;
import idm.internet.download.manager.MyTextView;
import idm.internet.download.manager.a;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.util.Calendar;
import java.util.concurrent.atomic.AtomicLong;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class UserScriptLogActivity extends MyAppCompatActivity {

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static final /* synthetic */ int f18282 = 0;
    public View O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public long f18283;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f18284;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f18285;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public long f18288;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public j03 f18289;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public String f18290;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public String f18296;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public d13 f18299;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public l03 f18300;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public MyTextView f18302;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public MaterialProgressBar f18303;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public MyTextView f18304;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public MyTextView f18305;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f18306;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f18307;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Handler f18286 = new Handler(Looper.getMainLooper());

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ht2 f18287 = new ht2(this, 2);

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f18301 = 100;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f18295 = -1;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public String f18293 = null;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public String f18294 = null;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public String f18297 = null;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public long f18298 = 0;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public long f18291 = 0;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public String f18292 = "All";

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        this.f18292 = getString(R.string.all);
        super.onCreate(bundle);
        setContentView(R.layout.activity_userscript_log);
        if (getIntent() != null) {
            this.f18290 = getIntent().getStringExtra("extra_script_id");
        }
        this.f18296 = this.f18290;
        this.f18303 = (MaterialProgressBar) findViewById(R.id.progressWheel);
        this.f18305 = (MyTextView) findViewById(R.id.total_count);
        this.f18302 = (MyTextView) findViewById(R.id.tvHeaderScriptName);
        this.O = findViewById(R.id.cvHeader);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        ERecyclerView eRecyclerView = (ERecyclerView) findViewById(R.id.list);
        this.f18304 = (MyTextView) findViewById(R.id.noRecord);
        this.f18300 = new l03(this);
        eRecyclerView.setLayoutManager(new LinearLayoutManager());
        eRecyclerView.setItemAnimator(null);
        eRecyclerView.setAdapter(this.f18300);
        toolbar.setTitle(R.string.userscript_logs);
        try {
            setSupportActionBar(toolbar);
        } catch (Exception unused) {
        }
        toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        toolbar.setNavigationOnClickListener(new nr2(this, 6));
        this.f18288 = 0L;
        m10990();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_userscript_log, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (m7873 != null) {
            rz0.m9062(vs1.m9741(m7873, vs1.m9741(m7873, findItem, menu, R.id.action_delete), menu, R.id.action_filter), m7873.intValue());
        }
        ESearchView eSearchView = (ESearchView) findItem.getActionView();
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
        eSearchView.setOnQueryTextListener(new i03(this, eSearchView));
        findItem.setOnActionExpandListener(new v3(6, this, eSearchView));
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f18286.removeCallbacks(this.f18287);
        j03 j03Var = this.f18289;
        if (j03Var != null) {
            j03Var.f7493.cancel();
            this.f18289.cancel();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        boolean z;
        int i2;
        long max;
        final int i3 = 0;
        if (menuItem.getItemId() == R.id.action_log_settings) {
            if (!this.f18307 || this.f18306) {
                return true;
            }
            new ei1(this).title(R.string.userscript_log_limit_mb).content(R.string.userscript_log_limit_description).inputType(2).autoDismiss(false).positiveText(R.string.action_save).negativeText(R.string.action_cancel).onNegative(new ab2(23)).input((CharSequence) "100", (CharSequence) String.valueOf(this.f18301), false, (hi1) new le1(this, 22)).show();
            return true;
        }
        if (menuItem.getItemId() == R.id.action_older_logs) {
            if (!this.f18285 && this.f18284) {
                max = this.f18288 + 500;
                this.f18288 = max;
                m10990();
                return true;
            }
            i2 = R.string.no_records_found;
        } else if (menuItem.getItemId() == R.id.action_newer_logs) {
            if (!this.f18285) {
                long j = this.f18288;
                if (j > 0) {
                    max = Math.max(0L, j - 500);
                    this.f18288 = max;
                    m10990();
                    return true;
                }
            }
            i2 = R.string.no_records_found;
        } else {
            if (menuItem.getItemId() != R.id.action_filter) {
                if (menuItem.getItemId() != R.id.action_delete) {
                    return super.onOptionsItemSelected(menuItem);
                }
                if (this.f18285 || this.f18306 || this.f18300.f8738.isEmpty()) {
                    z = true;
                    d43.m4315(this, getString(R.string.nothing_to_delete), 1);
                } else {
                    z = true;
                    a.m10846(this, getString(R.string.userscript_log_delete_matching), new b90(this, k13.m6389(getApplicationContext()), this.f18299, this.f18283, 2), true);
                }
                return z;
            }
            if (!this.f18285) {
                Integer m7854 = d43.m4567(this).m7854(null);
                View inflate = getLayoutInflater().inflate(R.layout.dialog_userscript_log_filter, (ViewGroup) null);
                MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) inflate.findViewById(R.id.spinnerScript);
                MaterialBetterSpinner materialBetterSpinner2 = (MaterialBetterSpinner) inflate.findViewById(R.id.spinnerLevel);
                MaterialBetterSpinner materialBetterSpinner3 = (MaterialBetterSpinner) inflate.findViewById(R.id.spinnerMethod);
                final TextView textView = (TextView) inflate.findViewById(R.id.tvTimeFrom);
                final TextView textView2 = (TextView) inflate.findViewById(R.id.tvTimeTo);
                f5 f5Var = new f5(this, this.f18300.f8741, i3);
                f5Var.f5395 = m7854;
                f5Var.f5394 = this;
                rh1 rh1Var = new rh1(this, m7854, this.f18300.f8740, 1);
                rh1 rh1Var2 = new rh1(this, m7854, this.f18300.f8735, 1);
                materialBetterSpinner.setAdapter(f5Var);
                materialBetterSpinner2.setAdapter(rh1Var);
                materialBetterSpinner3.setAdapter(rh1Var2);
                materialBetterSpinner.setSelectedIndexAndText(Math.max(0, this.f18295));
                materialBetterSpinner.setOnItemClickListener(new yi(materialBetterSpinner, 6));
                materialBetterSpinner2.setSelectedText(d43.m4429(this.f18294, this.f18292));
                materialBetterSpinner3.setSelectedText(d43.m4429(this.f18297, this.f18292));
                final AtomicLong atomicLong = new AtomicLong(this.f18298);
                final AtomicLong atomicLong2 = new AtomicLong(this.f18291);
                long j2 = this.f18298;
                if (j2 > 0) {
                    textView.setText(DateFormat.format("yyyy-MM-dd HH:mm", j2));
                } else {
                    textView.setText(R.string.select_time);
                }
                long j3 = this.f18291;
                if (j3 > 0) {
                    textView2.setText(DateFormat.format("yyyy-MM-dd HH:mm", j3));
                } else {
                    textView2.setText(R.string.select_time);
                }
                textView.setOnClickListener(new View.OnClickListener(this) { // from class: i.h03

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ UserScriptLogActivity f6411;

                    {
                        this.f6411 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        long j4;
                        f03 f03Var;
                        int i4 = i3;
                        TextView textView3 = textView;
                        AtomicLong atomicLong3 = atomicLong;
                        UserScriptLogActivity userScriptLogActivity = this.f6411;
                        if (i4 != 0) {
                            int i5 = UserScriptLogActivity.f18282;
                            j4 = atomicLong3.get();
                            f03Var = new f03(userScriptLogActivity, atomicLong3, textView3, 0);
                        } else {
                            int i6 = UserScriptLogActivity.f18282;
                            j4 = atomicLong3.get();
                            f03Var = new f03(userScriptLogActivity, atomicLong3, textView3, 1);
                        }
                        userScriptLogActivity.m10989(j4, f03Var);
                    }
                });
                final int i4 = 1;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: i.h03

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ UserScriptLogActivity f6411;

                    {
                        this.f6411 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        long j4;
                        f03 f03Var;
                        int i42 = i4;
                        TextView textView3 = textView2;
                        AtomicLong atomicLong3 = atomicLong2;
                        UserScriptLogActivity userScriptLogActivity = this.f6411;
                        if (i42 != 0) {
                            int i5 = UserScriptLogActivity.f18282;
                            j4 = atomicLong3.get();
                            f03Var = new f03(userScriptLogActivity, atomicLong3, textView3, 0);
                        } else {
                            int i6 = UserScriptLogActivity.f18282;
                            j4 = atomicLong3.get();
                            f03Var = new f03(userScriptLogActivity, atomicLong3, textView3, 1);
                        }
                        userScriptLogActivity.m10989(j4, f03Var);
                    }
                });
                new ei1(this).title(R.string.filter_logs).canceledOnTouchOutside(false).autoDismiss(false).customView(inflate, true).positiveText(R.string.apply).negativeText(R.string.action_cancel).neutralText(R.string.reset).onNeutral(new vk(this, atomicLong, atomicLong2, inflate, materialBetterSpinner, materialBetterSpinner2, materialBetterSpinner3, textView, textView2, 5)).onNegative(new ab2(24)).onPositive(new sk(this, atomicLong, atomicLong2, materialBetterSpinner, f5Var, materialBetterSpinner2, materialBetterSpinner3, 2)).show();
                return true;
            }
            i2 = R.string.please_wait;
        }
        d43.m4315(this, getString(i2), 1);
        return true;
    }

    @Override // android.app.Activity
    public final boolean onPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        menu.findItem(R.id.action_delete).setEnabled((this.f18285 || this.f18306 || this.f18300.f8738.isEmpty()) ? false : true);
        menu.findItem(R.id.action_filter).setEnabled(!this.f18285);
        menu.findItem(R.id.action_log_settings).setEnabled(this.f18307 && !this.f18306);
        menu.findItem(R.id.action_older_logs).setEnabled(!this.f18285 && this.f18284);
        MenuItem findItem = menu.findItem(R.id.action_newer_logs);
        if (!this.f18285 && this.f18288 > 0) {
            z = true;
        }
        findItem.setEnabled(z);
        return super.onPrepareOptionsMenu(menu);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m10988(Runnable runnable) {
        if (this.f18306 || isFinishing() || isDestroyed()) {
            return;
        }
        this.f18306 = true;
        invalidateOptionsMenu();
        this.f18303.setVisibility(0);
        new a4(this, runnable).execute();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m10989(long j, f03 f03Var) {
        Calendar calendar = Calendar.getInstance();
        if (j > 0) {
            calendar.setTimeInMillis(j);
        }
        vm vmVar = new vm();
        vmVar.f15350 = true;
        vmVar.f15349 = getString(R.string.reset);
        vmVar.m9721(calendar.get(1), calendar.get(2), calendar.get(5));
        vmVar.f15328 = new c43(this, calendar, f03Var);
        vmVar.show(getSupportFragmentManager(), "log_date_picker");
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m10990() {
        this.f18286.removeCallbacks(this.f18287);
        j03 j03Var = this.f18289;
        if (j03Var != null) {
            j03Var.f7493.cancel();
            this.f18289.cancel();
        }
        j03 j03Var2 = new j03(this);
        this.f18289 = j03Var2;
        j03Var2.execute();
    }
}
