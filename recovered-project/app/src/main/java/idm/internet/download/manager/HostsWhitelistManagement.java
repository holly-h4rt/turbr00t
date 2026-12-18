package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.utils.AdBlockWhitelistRefreshEvent;
import acr.browser.lightning.view.ESearchView;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aspsine.multithreaddownload.HostSource;
import com.turbr00t.idm.R;
import i.d43;
import i.dg;
import i.e4;
import i.ei1;
import i.h80;
import i.hi1;
import i.hu0;
import i.j60;
import i.ju0;
import i.li1;
import i.rz0;
import i.v3;
import i.vk0;
import i.vs1;
import i.xg0;
import i.z80;
import idm.internet.download.manager.HostsWhitelistManagement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class HostsWhitelistManagement extends MyAppCompatActivity {

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static final /* synthetic */ int f17835 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String f17836;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Toolbar f17837;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final AtomicBoolean f17838 = new AtomicBoolean(false);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public e4 f17839;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public View f17840;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public TextView f17841;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public View f17842;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m10726(HostsWhitelistManagement hostsWhitelistManagement) {
        e4 e4Var;
        if (hostsWhitelistManagement.f17837 == null || (e4Var = hostsWhitelistManagement.f17839) == null) {
            return;
        }
        int size = ((LinkedHashMap) e4Var.f4833).size();
        hostsWhitelistManagement.f17837.setTitle(size > 0 ? hostsWhitelistManagement.getString(R.string.x_selected, Integer.valueOf(size)) : hostsWhitelistManagement.getString(R.string.manage_hosts_whitelist));
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        String stringExtra;
        xg0 j60Var;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 129) {
            if (i3 == -1) {
                stringExtra = intent != null ? intent.getStringExtra("result") : null;
                if (!d43.m4749(stringExtra)) {
                    j60Var = new h80(this, this, stringExtra);
                    j60Var.execute();
                    return;
                }
                d43.m4315(getApplicationContext(), getString(R.string.invalid_path), 1);
            }
            return;
        }
        if (i2 == 128 && i3 == -1) {
            stringExtra = intent != null ? intent.getStringExtra("result") : null;
            if (!d43.m4749(stringExtra)) {
                j60Var = new j60(this, this, stringExtra);
                j60Var.execute();
                return;
            }
            d43.m4315(getApplicationContext(), getString(R.string.invalid_path), 1);
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, android.app.Activity
    public final void onBackPressed() {
        e4 e4Var = this.f17839;
        if (e4Var == null || ((LinkedHashMap) e4Var.f4833).size() <= 0) {
            super.onBackPressed();
        } else {
            this.f17839.clearSelection();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_hosts_whitelist);
        this.f17837 = (Toolbar) findViewById(R.id.toolbar);
        TextView textView = (TextView) findViewById(R.id.noRecord);
        this.f17841 = textView;
        textView.setTextColor(d43.m4483(getApplicationContext()));
        this.f17840 = findViewById(R.id.progressWheel);
        this.f17842 = findViewById(R.id.fab);
        this.f17837.setTitle(getString(R.string.manage_hosts_whitelist));
        try {
            setSupportActionBar(this.f17837);
        } catch (Exception unused) {
        }
        this.f17837.setNavigationIcon(R.drawable.ic_action_back_arrow);
        final int i2 = 0;
        this.f17837.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.gu0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ HostsWhitelistManagement f6321;

            {
                this.f6321 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                HostsWhitelistManagement hostsWhitelistManagement = this.f6321;
                if (i3 != 0) {
                    int i4 = HostsWhitelistManagement.f17835;
                    hostsWhitelistManagement.m10728(-1, null, true);
                    return;
                }
                int i5 = HostsWhitelistManagement.f17835;
                try {
                    e4 e4Var = hostsWhitelistManagement.f17839;
                    if (e4Var == null || ((LinkedHashMap) e4Var.f4833).size() <= 0) {
                        hostsWhitelistManagement.finish();
                    } else {
                        hostsWhitelistManagement.f17839.clearSelection();
                    }
                } catch (Exception unused2) {
                }
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list);
        this.f17839 = new e4(this, new ArrayList());
        recyclerView.setFocusable(false);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.f17839);
        final int i3 = 1;
        this.f17842.setOnClickListener(new View.OnClickListener(this) { // from class: i.gu0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ HostsWhitelistManagement f6321;

            {
                this.f6321 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                HostsWhitelistManagement hostsWhitelistManagement = this.f6321;
                if (i32 != 0) {
                    int i4 = HostsWhitelistManagement.f17835;
                    hostsWhitelistManagement.m10728(-1, null, true);
                    return;
                }
                int i5 = HostsWhitelistManagement.f17835;
                try {
                    e4 e4Var = hostsWhitelistManagement.f17839;
                    if (e4Var == null || ((LinkedHashMap) e4Var.f4833).size() <= 0) {
                        hostsWhitelistManagement.finish();
                    } else {
                        hostsWhitelistManagement.f17839.clearSelection();
                    }
                } catch (Exception unused2) {
                }
            }
        });
        new dg(this).execute();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.hosts_whitelist_sources, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (m7873 != null) {
            rz0.m9062(vs1.m9741(m7873, findItem, menu, R.id.action_delete_all), m7873.intValue());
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
        eSearchView.setOnQueryTextListener(new ju0(this, eSearchView));
        findItem.setOnActionExpandListener(new v3(4, this, eSearchView));
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        e4 e4Var = this.f17839;
        if (e4Var != null) {
            e4Var.f4832.clear();
            ((ArrayList) e4Var.f4834).clear();
            ((LinkedHashMap) e4Var.f4833).clear();
        }
        if (this.f17838.get()) {
            rz0.m9086(getApplicationContext(), new AdBlockWhitelistRefreshEvent());
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intent putExtra;
        int i2;
        if (menuItem.getItemId() != R.id.action_delete_all) {
            if (menuItem.getItemId() == R.id.action_import) {
                putExtra = new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipForegroundColor);
                i2 = 129;
            } else if (menuItem.getItemId() == R.id.action_export) {
                if (((ArrayList) this.f17839.f4834).size() == 0) {
                    d43.m4315(getApplicationContext(), getString(R.string.nothing_to_export), 1);
                } else {
                    putExtra = new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", 140);
                    i2 = 128;
                }
            }
            startActivityForResult(putExtra, i2);
        } else if (((ArrayList) this.f17839.f4834).size() <= 0) {
            d43.m4315(this, getString(R.string.nothing_to_delete), 1);
        } else {
            if (((LinkedHashMap) this.f17839.f4833).size() > 0) {
                m10727(((LinkedHashMap) this.f17839.f4833).values(), false);
                return true;
            }
            new ei1(this).title(getString(R.string.confirm)).content(getString(R.string.delete_all_records)).positiveText(getString(R.string.action_delete)).negativeText(getString(R.string.action_cancel)).onPositive(new z80(this, 17)).show();
        }
        return true;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m10727(Collection collection, boolean z) {
        new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(z ? R.string.q_delete_this_record : R.string.q_delete_selected_records).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new hu0(0, this, collection)).show();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m10728(final int i2, final HostSource hostSource, final boolean z) {
        String string;
        ei1 autoDismiss = new ei1(this).autoDismiss(false);
        StringBuilder sb = new StringBuilder();
        sb.append(hostSource != null ? getString(R.string.action_edit) : getString(R.string.add));
        sb.append("!");
        ei1 maxLineCount = autoDismiss.title(sb.toString()).inputType(16).inputMatchParent(z).lineCount(8).maxLineCount(8);
        if (z) {
            string = getString(R.string.title_domain) + "(" + getString(R.string.one_per_line) + ")";
        } else {
            string = getString(R.string.title_domain);
        }
        maxLineCount.input((CharSequence) string, (CharSequence) (hostSource != null ? hostSource.getUrl() : ""), false, (hi1) new vk0(28)).positiveText(hostSource != null ? getString(R.string.action_edit) : getString(R.string.add)).negativeText(getString(R.string.action_cancel)).onNegative(new vk0(29)).showKeyboard(false).onPositive(new li1() { // from class: i.iu0
            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                int i3 = HostsWhitelistManagement.f17835;
                String trimmedText = MyAppCompatActivity.getTrimmedText(mi1Var.f9660);
                int length = trimmedText.length();
                HostsWhitelistManagement hostsWhitelistManagement = HostsWhitelistManagement.this;
                if (length <= 0) {
                    new ei1(hostsWhitelistManagement).title(hostsWhitelistManagement.getString(R.string.title_error) + "!").content(hostsWhitelistManagement.getString(R.string.invalid_url)).positiveText(hostsWhitelistManagement.getString(R.string.action_ok)).show();
                    return;
                }
                HashSet hashSet = new HashSet(Arrays.asList(z ? trimmedText.split("\r?\n") : new String[]{trimmedText}));
                HostSource hostSource2 = hostSource;
                if (hostSource2 == null || !d43.m4431(trimmedText, hostSource2.getUrl())) {
                    new ku0(hostsWhitelistManagement, mi1Var, hostSource2, hashSet, trimmedText, mi1Var, i2).execute();
                } else {
                    mi1Var.dismiss();
                }
            }
        }).show();
    }
}
