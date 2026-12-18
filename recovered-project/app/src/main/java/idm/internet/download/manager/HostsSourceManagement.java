package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aspsine.multithreaddownload.HostSource;
import com.turbr00t.idm.R;
import i.au0;
import i.bu0;
import i.d43;
import i.dg;
import i.ei1;
import i.fu0;
import i.hi1;
import i.rz0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class HostsSourceManagement extends MyAppCompatActivity {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ int f17829 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public dg f17830;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public fu0 f17831;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public View f17832;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public RecyclerView f17833;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public TextView f17834;

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_hosts_source_management);
        TextView textView = (TextView) findViewById(R.id.noRecords);
        this.f17834 = textView;
        textView.setTextColor(d43.m4483(getApplicationContext()));
        this.f17832 = findViewById(R.id.progressWheel);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setTitle(getString(R.string.hosts_sources));
        try {
            setSupportActionBar(toolbar);
        } catch (Exception unused) {
        }
        toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        toolbar.setNavigationOnClickListener(new i.c2(this, 4));
        this.f17833 = (RecyclerView) findViewById(R.id.hosts_list);
        this.f17831 = new fu0(this, new ArrayList(), 0);
        this.f17833.setFocusable(false);
        this.f17833.setLayoutManager(new LinearLayoutManager());
        this.f17833.setAdapter(this.f17831);
        dg dgVar = new dg();
        dgVar.f4433 = new WeakReference(this);
        this.f17832.setVisibility(0);
        this.f17834.setVisibility(8);
        this.f17830 = dgVar;
        dgVar.execute();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.hosts_sources, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        if (m7873 != null) {
            rz0.m9062(menu.findItem(R.id.action_add_host), m7873.intValue());
        }
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        dg dgVar = this.f17830;
        if (dgVar != null) {
            dgVar.cancel();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_add_host) {
            m10725(-1, null, true);
        }
        return true;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m10725(int i2, HostSource hostSource, boolean z) {
        String string;
        byte b = 0;
        ei1 autoDismiss = new ei1(this).autoDismiss(false);
        StringBuilder sb = new StringBuilder();
        sb.append(hostSource != null ? getString(R.string.action_edit) : getString(R.string.add));
        sb.append("!");
        ei1 maxLineCount = autoDismiss.title(sb.toString()).inputType(16).inputMatchParent(z).lineCount(8).maxLineCount(8);
        if (z) {
            string = getString(R.string.hosts_source_url) + "(" + getString(R.string.one_per_line) + ")";
        } else {
            string = getString(R.string.hosts_source_url);
        }
        maxLineCount.input((CharSequence) string, (CharSequence) (hostSource != null ? hostSource.getUrl() : ""), false, (hi1) new bu0(1, b)).positiveText(hostSource != null ? getString(R.string.action_edit) : getString(R.string.add)).negativeText(getString(R.string.action_cancel)).onNegative(new bu0(b, b)).showKeyboard(false).onPositive(new au0(this, z, hostSource, i2)).show();
    }
}
