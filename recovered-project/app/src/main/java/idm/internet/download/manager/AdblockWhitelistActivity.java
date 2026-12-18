package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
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
import i.a4;
import i.d43;
import i.e4;
import i.ei1;
import i.q3;
import i.rz0;
import i.s3;
import i.u3;
import i.v3;
import i.vs1;
import idm.internet.download.manager.AdblockWhitelistActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AdblockWhitelistActivity extends MyAppCompatActivity {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ int f17534 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String f17535;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public Toolbar f17536;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public e4 f17537;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public View f17538;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public TextView f17539;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public View f17540;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m10462(AdblockWhitelistActivity adblockWhitelistActivity) {
        e4 e4Var;
        if (adblockWhitelistActivity.f17536 == null || (e4Var = adblockWhitelistActivity.f17537) == null) {
            return;
        }
        int size = ((LinkedHashMap) e4Var.f4833).size();
        adblockWhitelistActivity.f17536.setTitle(size > 0 ? adblockWhitelistActivity.getString(R.string.x_selected, Integer.valueOf(size)) : adblockWhitelistActivity.getString(R.string.manage_website_whitelist));
    }

    public final void deleteRecords(Collection collection, boolean z) {
        new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(z ? R.string.q_delete_this_record : R.string.q_delete_selected_records).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new s3(this, collection, z, 0)).show();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, android.app.Activity
    public final void onBackPressed() {
        e4 e4Var = this.f17537;
        if (e4Var == null || ((LinkedHashMap) e4Var.f4833).size() <= 0) {
            super.onBackPressed();
        } else {
            this.f17537.clearSelection();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_adblock_whitelist);
        this.f17536 = (Toolbar) findViewById(R.id.toolbar);
        TextView textView = (TextView) findViewById(R.id.noRecords);
        this.f17539 = textView;
        textView.setTextColor(d43.m4483(getApplicationContext()));
        this.f17538 = findViewById(R.id.progressWheel);
        this.f17540 = findViewById(R.id.fab);
        this.f17536.setTitle(getString(R.string.manage_website_whitelist));
        try {
            setSupportActionBar(this.f17536);
        } catch (Exception unused) {
        }
        this.f17536.setNavigationIcon(R.drawable.ic_action_back_arrow);
        final int i2 = 0;
        this.f17536.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.r3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ AdblockWhitelistActivity f12686;

            {
                this.f12686 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                AdblockWhitelistActivity adblockWhitelistActivity = this.f12686;
                if (i3 == 0) {
                    int i4 = AdblockWhitelistActivity.f17534;
                    try {
                        e4 e4Var = adblockWhitelistActivity.f17537;
                        if (e4Var == null || ((LinkedHashMap) e4Var.f4833).size() <= 0) {
                            adblockWhitelistActivity.finish();
                        } else {
                            adblockWhitelistActivity.f17537.clearSelection();
                        }
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                int i5 = AdblockWhitelistActivity.f17534;
                new ei1(adblockWhitelistActivity).autoDismiss(false).title(adblockWhitelistActivity.getString(R.string.add_website_whitelist) + "!").inputType(16).inputMatchParent(true).lineCount(8).maxLineCount(8).input((CharSequence) (adblockWhitelistActivity.getString(R.string.website_address) + "(" + adblockWhitelistActivity.getString(R.string.one_per_line) + ")"), (CharSequence) "", false, (hi1) new z0(17)).positiveText(R.string.add).negativeText(adblockWhitelistActivity.getString(R.string.action_cancel)).onNegative(new z0(18)).showKeyboard(false).onPositive(new q3(adblockWhitelistActivity, 1)).show();
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list);
        this.f17537 = new e4(this, new ArrayList());
        recyclerView.setFocusable(false);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.f17537);
        final int i3 = 1;
        this.f17540.setOnClickListener(new View.OnClickListener(this) { // from class: i.r3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ AdblockWhitelistActivity f12686;

            {
                this.f12686 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                AdblockWhitelistActivity adblockWhitelistActivity = this.f12686;
                if (i32 == 0) {
                    int i4 = AdblockWhitelistActivity.f17534;
                    try {
                        e4 e4Var = adblockWhitelistActivity.f17537;
                        if (e4Var == null || ((LinkedHashMap) e4Var.f4833).size() <= 0) {
                            adblockWhitelistActivity.finish();
                        } else {
                            adblockWhitelistActivity.f17537.clearSelection();
                        }
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                int i5 = AdblockWhitelistActivity.f17534;
                new ei1(adblockWhitelistActivity).autoDismiss(false).title(adblockWhitelistActivity.getString(R.string.add_website_whitelist) + "!").inputType(16).inputMatchParent(true).lineCount(8).maxLineCount(8).input((CharSequence) (adblockWhitelistActivity.getString(R.string.website_address) + "(" + adblockWhitelistActivity.getString(R.string.one_per_line) + ")"), (CharSequence) "", false, (hi1) new z0(17)).positiveText(R.string.add).negativeText(adblockWhitelistActivity.getString(R.string.action_cancel)).onNegative(new z0(18)).showKeyboard(false).onPositive(new q3(adblockWhitelistActivity, 1)).show();
            }
        });
        new a4(this).execute();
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
        eSearchView.setOnQueryTextListener(new u3(this, eSearchView));
        findItem.setOnActionExpandListener(new v3(0, this, eSearchView));
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        e4 e4Var = this.f17537;
        if (e4Var != null) {
            e4Var.f4832.clear();
            ((ArrayList) e4Var.f4834).clear();
            ((LinkedHashMap) e4Var.f4833).clear();
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_delete) {
            if (((ArrayList) this.f17537.f4834).size() > 0) {
                int i2 = 0;
                if (((LinkedHashMap) this.f17537.f4833).size() > 0) {
                    deleteRecords(((LinkedHashMap) this.f17537.f4833).values(), false);
                } else {
                    new ei1(this).title(getString(R.string.confirm)).content(getString(R.string.delete_all_records)).positiveText(getString(R.string.action_delete)).negativeText(getString(R.string.action_cancel)).onPositive(new q3(this, i2)).show();
                }
            } else {
                d43.m4315(this, getString(R.string.nothing_to_delete), 1);
            }
        }
        return true;
    }
}
