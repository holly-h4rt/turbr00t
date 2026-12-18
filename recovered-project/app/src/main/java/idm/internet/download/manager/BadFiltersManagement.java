package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.utils.AdBlockBadFilterRefreshEvent;
import acr.browser.lightning.view.ESearchView;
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
import com.turbr00t.idm.R;
import i.ag;
import i.bi1;
import i.d43;
import i.dg;
import i.e4;
import i.ei1;
import i.n2;
import i.rz0;
import i.s4;
import i.v3;
import i.vs1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class BadFiltersManagement extends MyAppCompatActivity {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ int f17562 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Toolbar f17563;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final AtomicBoolean f17564 = new AtomicBoolean(false);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public e4 f17565;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public View f17566;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String f17567;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public TextView f17568;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m10481(BadFiltersManagement badFiltersManagement) {
        e4 e4Var;
        if (badFiltersManagement.f17563 == null || (e4Var = badFiltersManagement.f17565) == null) {
            return;
        }
        int size = ((LinkedHashMap) e4Var.f4833).size();
        badFiltersManagement.f17563.setTitle(size > 0 ? badFiltersManagement.getString(R.string.x_selected, Integer.valueOf(size)) : badFiltersManagement.getString(R.string.manage_disabled_filters));
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, android.app.Activity
    public final void onBackPressed() {
        e4 e4Var = this.f17565;
        if (e4Var == null || ((LinkedHashMap) e4Var.f4833).size() <= 0) {
            super.onBackPressed();
        } else {
            this.f17565.clearSelection();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_bad_filters_management);
        this.f17563 = (Toolbar) findViewById(R.id.toolbar);
        TextView textView = (TextView) findViewById(R.id.noRecords);
        this.f17568 = textView;
        textView.setTextColor(d43.m4483(getApplicationContext()));
        this.f17566 = findViewById(R.id.progressWheel);
        this.f17563.setTitle(getString(R.string.manage_disabled_filters));
        try {
            setSupportActionBar(this.f17563);
        } catch (Exception unused) {
        }
        this.f17563.setNavigationIcon(R.drawable.ic_action_back_arrow);
        this.f17563.setNavigationOnClickListener(new n2(this, 3));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list);
        this.f17565 = new e4(this, new ArrayList());
        recyclerView.setFocusable(false);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.f17565);
        new dg(this).execute();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_search_delete, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (m7873 != null) {
            rz0.m9062(vs1.m9741(m7873, findItem, menu, R.id.action_delete), m7873.intValue());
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
        eSearchView.setOnQueryTextListener(new ag(this, eSearchView));
        findItem.setOnActionExpandListener(new v3(1, this, eSearchView));
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        e4 e4Var = this.f17565;
        if (e4Var != null) {
            e4Var.f4832.clear();
            ((ArrayList) e4Var.f4834).clear();
            ((LinkedHashMap) e4Var.f4833).clear();
        }
        if (this.f17564.get()) {
            rz0.m9086(getApplicationContext(), new AdBlockBadFilterRefreshEvent());
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_delete) {
            if (((ArrayList) this.f17565.f4834).size() <= 0) {
                d43.m4315(this, getString(R.string.nothing_to_delete), 1);
            } else if (((LinkedHashMap) this.f17565.f4833).size() > 0) {
                m10482(((LinkedHashMap) this.f17565.f4833).values(), false);
            } else {
                new ei1(this).title(getString(R.string.confirm)).content(getString(R.string.delete_all_records)).positiveText(getString(R.string.action_delete)).negativeText(getString(R.string.action_cancel)).onPositive(new bi1(this, 12)).show();
            }
        }
        return true;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m10482(Collection collection, boolean z) {
        new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(z ? R.string.q_delete_this_record : R.string.q_delete_selected_records).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new s4(3, this, collection)).show();
    }
}
