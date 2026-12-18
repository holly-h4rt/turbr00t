package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.view.ESearchView;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.turbr00t.idm.R;
import i.an0;
import i.bn0;
import i.cn0;
import i.d43;
import i.ee;
import i.ei1;
import i.gn0;
import i.hi1;
import i.ja0;
import i.jn0;
import i.lx0;
import i.ox0;
import i.p7;
import i.rz0;
import i.v3;
import i.vk0;
import i.ym0;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.MyTextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class FolderPicker extends MyAppCompatActivity {

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static final /* synthetic */ int f17791 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public gn0 f17792;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public LinearLayout f17793;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public TextView f17794;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Toolbar f17795;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ListView f17796;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public TextView f17798;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public String[] f17799;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public String f17801;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public Serializable f17803;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public String[] f17806;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public ExecutorService f17807;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public MaterialProgressBar f17815;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public FloatingActionButton f17816;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public int f17818;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public long f17819;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String f17797 = "";

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public boolean f17810 = false;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f17808 = false;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public boolean f17809 = false;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public boolean f17813 = false;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public boolean f17814 = false;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public boolean f17811 = false;
    public boolean O = true;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f17812 = true;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public boolean f17804 = true;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public boolean f17805 = false;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public String f17802 = "";

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public int f17800 = 0;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public final AtomicInteger f17817 = new AtomicInteger();

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m10721(Context context, long j, long j2) {
        if (j2 <= 0 || j <= j2) {
            return;
        }
        vk0.m9708(context.getString(R.string.file_too_big_maximum, d43.m4674(j2, false)));
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        try {
            if (i2 == 141) {
                if (i3 == -1) {
                    Uri data = intent.getData();
                    getContentResolver().takePersistableUriPermission(data, intent.getFlags() & 3);
                    d43.m4447(getApplicationContext());
                    Intent intent2 = new Intent();
                    intent2.putExtra("result", lx0.m6954(getApplicationContext(), data, true));
                    if (d43.m4749(this.f17802)) {
                        Serializable serializable = this.f17803;
                        if (serializable != null) {
                            intent2.putExtra("extra_return_object", serializable);
                        }
                    } else {
                        intent2.putExtra("extra_data", this.f17802);
                    }
                    setResult(-1, intent2);
                    finish();
                    return;
                }
                d43.m4315(getApplicationContext(), getString(R.string.write_access_denied_use_other_location), 1);
            }
            if (i2 != 126) {
                if (i2 == 152 && i3 == -1) {
                    Intent intent3 = new Intent(intent);
                    intent3.putExtra("result", intent.getDataString());
                    if (d43.m4749(this.f17802)) {
                        Serializable serializable2 = this.f17803;
                        if (serializable2 != null) {
                            intent3.putExtra("extra_return_object", serializable2);
                        }
                    } else {
                        intent3.putExtra("extra_data", this.f17802);
                    }
                    m10722(intent3);
                    return;
                }
                return;
            }
            if (i3 == -1) {
                Uri data2 = intent.getData();
                getContentResolver().takePersistableUriPermission(data2, intent.getFlags() & 3);
                d43.m4447(getApplicationContext());
                String m6954 = lx0.m6954(getApplicationContext(), data2, true);
                if (!d43.m4749(m6954) && m6954.startsWith("/")) {
                    if (!d43.m4271(getApplicationContext(), m6954)) {
                        d43.m4567(getApplicationContext()).f11085 = m6954;
                        d43.m4567(getApplicationContext()).f11084 = new lx0(m6954).m7005();
                        d43.m4566(getApplicationContext()).m7590("external_card_path", m6954);
                    }
                    ox0 m4567 = d43.m4567(getApplicationContext());
                    m4567.f11081 = m6954;
                    m4567.f11093 = true;
                    d43.m4566(getApplicationContext()).m7590("download_folder_new", m6954);
                    d43.m4566(getApplicationContext()).m7591("download_folder_strict", true);
                    try {
                        sendBroadcast(new Intent("intent.action.ACTION_DOWNLOAD_LOCATION_SELECTED"));
                    } catch (Throwable unused) {
                    }
                    Intent intent4 = new Intent();
                    if (d43.m4749(this.f17802)) {
                        Serializable serializable3 = this.f17803;
                        if (serializable3 != null) {
                            intent4.putExtra("extra_return_object", serializable3);
                        }
                    } else {
                        intent4.putExtra("extra_data", this.f17802);
                    }
                    setResult(-1, intent4);
                    finish();
                    return;
                }
            }
            d43.m4315(getApplicationContext(), getString(R.string.write_access_denied_use_other_location), 1);
        } catch (Throwable unused2) {
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        CharSequence fromHtml;
        super.onCreate(bundle);
        setContentView(R.layout.activity_folder_picker);
        final int i2 = 0;
        final int i3 = 1;
        if (getIntent() != null) {
            this.f17802 = getIntent().getStringExtra("extra_data");
            this.f17803 = getIntent().getSerializableExtra("extra_return_object");
            this.f17806 = getIntent().getStringArrayExtra("extra_file_extensions");
            this.f17819 = getIntent().getLongExtra("extra_max_file_size", 0L);
            if (!d43.m4749(getIntent().getStringExtra("path"))) {
                this.f17797 = getIntent().getStringExtra("path");
            }
            int intExtra = getIntent().getIntExtra("type", -1);
            if (intExtra == 114) {
                this.f17810 = true;
            } else if (intExtra == 115) {
                this.f17808 = true;
            } else {
                if (intExtra == 116) {
                    this.f17811 = true;
                } else if (intExtra == 117) {
                    this.f17809 = true;
                } else if (intExtra == 118) {
                    this.f17813 = true;
                } else if (intExtra == 119) {
                    this.f17814 = true;
                } else if (intExtra == 140) {
                    this.f17805 = true;
                }
                this.f17812 = this.O;
            }
            this.O = false;
            this.f17812 = this.O;
        }
        if (d43.m4749(this.f17797)) {
            this.f17797 = d43.m4541();
        }
        this.f17793 = (LinearLayout) findViewById(R.id.folder_list_container);
        this.f17815 = (MaterialProgressBar) findViewById(R.id.progressWheel);
        this.f17793.setVisibility(8);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f17795 = toolbar;
        toolbar.setTitle(getString((this.f17809 || this.f17810 || this.f17808 || this.f17813 || this.f17814) ? R.string.select_file : R.string.select_folder));
        try {
            setSupportActionBar(this.f17795);
        } catch (Exception unused) {
        }
        this.f17795.setNavigationIcon(R.drawable.ic_action_back_arrow);
        this.f17795.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.xm0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ FolderPicker f16334;

            {
                this.f16334 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x00d4, code lost:
            
                if (r0 != null) goto L41;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x01e3, code lost:
            
                r15.putExtra("extra_return_object", r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x015d, code lost:
            
                if (r0 != null) goto L41;
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x01e1, code lost:
            
                if (r0 != null) goto L41;
             */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                Intent intent;
                Serializable serializable;
                ei1 negativeText;
                li1 li1Var;
                int i4 = i2;
                final FolderPicker folderPicker = this.f16334;
                if (i4 == 0) {
                    int i5 = FolderPicker.f17791;
                    try {
                        folderPicker.finish();
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                final int i6 = 1;
                final int i7 = 0;
                if (folderPicker.f17811) {
                    final lx0 lx0Var = new lx0(folderPicker.f17797);
                    if (!lx0Var.m7005()) {
                        View inflate = folderPicker.getLayoutInflater().inflate(R.layout.sdcard_tutorial, (ViewGroup) null);
                        ((MyTextView) inflate.findViewById(R.id.tut_1)).setText(folderPicker.getString(R.string.sdcard_tutorial_1, folderPicker.getString(R.string.my_app_name)));
                        ((MyTextView) inflate.findViewById(R.id.tut_5)).setText(folderPicker.getString(R.string.sdcard_tutorial_5, folderPicker.getString(R.string.my_app_name)));
                        negativeText = new ei1(folderPicker).cancelable(false).title(folderPicker.getString(R.string.write_access_required)).customView(inflate, false).positiveText(folderPicker.getString(R.string.action_ok)).negativeText(folderPicker.getString(R.string.action_cancel));
                        li1Var = new li1() { // from class: i.zm0
                            @Override // i.li1
                            public final void onClick(mi1 mi1Var, m30 m30Var) {
                                int i8;
                                int i9 = i7;
                                lx0 lx0Var2 = lx0Var;
                                FolderPicker folderPicker2 = folderPicker;
                                if (i9 != 0) {
                                    int i10 = FolderPicker.f17791;
                                    i8 = 141;
                                } else {
                                    int i11 = FolderPicker.f17791;
                                    i8 = me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowNoTitle;
                                }
                                rz0.m9039(folderPicker2, lx0Var2, i8);
                            }
                        };
                        negativeText.onPositive(li1Var).show();
                        return;
                    }
                    String m4642 = d43.m4642(folderPicker.getApplicationContext(), false);
                    if (!d43.m4271(folderPicker.getApplicationContext(), folderPicker.f17797) && (d43.m4749(m4642) || d43.m4326(folderPicker.getApplicationContext(), folderPicker.f17797))) {
                        String str = d43.m4567(folderPicker.getApplicationContext()).f11085;
                        if (d43.m4749(str) || !new lx0(str).m7005()) {
                            d43.m4567(folderPicker.getApplicationContext()).f11085 = folderPicker.f17797;
                            d43.m4566(folderPicker.getApplicationContext()).m7590("external_card_path", folderPicker.f17797);
                            d43.m4567(folderPicker.getApplicationContext()).f11084 = true;
                        }
                    }
                    ox0 m4567 = d43.m4567(folderPicker.getApplicationContext());
                    m4567.f11081 = folderPicker.f17797;
                    m4567.f11093 = true;
                    d43.m4566(folderPicker.getApplicationContext()).m7590("download_folder_new", folderPicker.f17797);
                    d43.m4566(folderPicker.getApplicationContext()).m7591("download_folder_strict", true);
                    intent = new Intent();
                    if (d43.m4749(folderPicker.f17802)) {
                        serializable = folderPicker.f17803;
                    }
                    intent.putExtra("extra_data", folderPicker.f17802);
                } else if (folderPicker.f17805) {
                    final lx0 lx0Var2 = new lx0(folderPicker.f17797);
                    if (!lx0Var2.m7005()) {
                        View inflate2 = folderPicker.getLayoutInflater().inflate(R.layout.sdcard_tutorial, (ViewGroup) null);
                        ((MyTextView) inflate2.findViewById(R.id.tut_1)).setText(folderPicker.getString(R.string.sdcard_tutorial_1, folderPicker.getString(R.string.my_app_name)));
                        ((MyTextView) inflate2.findViewById(R.id.tut_5)).setText(folderPicker.getString(R.string.sdcard_tutorial_5, folderPicker.getString(R.string.my_app_name)));
                        negativeText = new ei1(folderPicker).cancelable(false).title(folderPicker.getString(R.string.write_access_required)).customView(inflate2, false).positiveText(folderPicker.getString(R.string.action_ok)).negativeText(folderPicker.getString(R.string.action_cancel));
                        li1Var = new li1() { // from class: i.zm0
                            @Override // i.li1
                            public final void onClick(mi1 mi1Var, m30 m30Var) {
                                int i8;
                                int i9 = i6;
                                lx0 lx0Var22 = lx0Var2;
                                FolderPicker folderPicker2 = folderPicker;
                                if (i9 != 0) {
                                    int i10 = FolderPicker.f17791;
                                    i8 = 141;
                                } else {
                                    int i11 = FolderPicker.f17791;
                                    i8 = me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowNoTitle;
                                }
                                rz0.m9039(folderPicker2, lx0Var22, i8);
                            }
                        };
                        negativeText.onPositive(li1Var).show();
                        return;
                    }
                    intent = new Intent();
                    intent.putExtra("result", folderPicker.f17797);
                    if (d43.m4749(folderPicker.f17802)) {
                        serializable = folderPicker.f17803;
                    }
                    intent.putExtra("extra_data", folderPicker.f17802);
                } else {
                    intent = new Intent();
                    intent.putExtra("result", folderPicker.f17797);
                    if (d43.m4749(folderPicker.f17802)) {
                        serializable = folderPicker.f17803;
                    }
                    intent.putExtra("extra_data", folderPicker.f17802);
                }
                folderPicker.setResult(-1, intent);
                folderPicker.finish();
            }
        });
        this.f17816 = (FloatingActionButton) findViewById(R.id.fab);
        this.f17796 = (ListView) findViewById(R.id.folder_list);
        this.f17798 = (TextView) findViewById(R.id.folderPath);
        TextView textView = (TextView) findViewById(R.id.note_info);
        this.f17794 = textView;
        textView.setTextColor(getResources().getColor(R.color.white));
        boolean z = this.f17811;
        TextView textView2 = this.f17794;
        if (z) {
            fromHtml = getString(R.string.folder_non_writable);
        } else {
            fromHtml = Html.fromHtml(getString(R.string.war_folder_non_writable, "<b>" + getString(R.string.download) + "</b>"));
        }
        textView2.setText(fromHtml);
        this.f17816.setOnClickListener(new View.OnClickListener(this) { // from class: i.xm0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ FolderPicker f16334;

            {
                this.f16334 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x00d4, code lost:
            
                if (r0 != null) goto L41;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x01e3, code lost:
            
                r15.putExtra("extra_return_object", r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x015d, code lost:
            
                if (r0 != null) goto L41;
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x01e1, code lost:
            
                if (r0 != null) goto L41;
             */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                Intent intent;
                Serializable serializable;
                ei1 negativeText;
                li1 li1Var;
                int i4 = i3;
                final FolderPicker folderPicker = this.f16334;
                if (i4 == 0) {
                    int i5 = FolderPicker.f17791;
                    try {
                        folderPicker.finish();
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                final int i6 = 1;
                final int i7 = 0;
                if (folderPicker.f17811) {
                    final lx0 lx0Var = new lx0(folderPicker.f17797);
                    if (!lx0Var.m7005()) {
                        View inflate = folderPicker.getLayoutInflater().inflate(R.layout.sdcard_tutorial, (ViewGroup) null);
                        ((MyTextView) inflate.findViewById(R.id.tut_1)).setText(folderPicker.getString(R.string.sdcard_tutorial_1, folderPicker.getString(R.string.my_app_name)));
                        ((MyTextView) inflate.findViewById(R.id.tut_5)).setText(folderPicker.getString(R.string.sdcard_tutorial_5, folderPicker.getString(R.string.my_app_name)));
                        negativeText = new ei1(folderPicker).cancelable(false).title(folderPicker.getString(R.string.write_access_required)).customView(inflate, false).positiveText(folderPicker.getString(R.string.action_ok)).negativeText(folderPicker.getString(R.string.action_cancel));
                        li1Var = new li1() { // from class: i.zm0
                            @Override // i.li1
                            public final void onClick(mi1 mi1Var, m30 m30Var) {
                                int i8;
                                int i9 = i7;
                                lx0 lx0Var22 = lx0Var;
                                FolderPicker folderPicker2 = folderPicker;
                                if (i9 != 0) {
                                    int i10 = FolderPicker.f17791;
                                    i8 = 141;
                                } else {
                                    int i11 = FolderPicker.f17791;
                                    i8 = me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowNoTitle;
                                }
                                rz0.m9039(folderPicker2, lx0Var22, i8);
                            }
                        };
                        negativeText.onPositive(li1Var).show();
                        return;
                    }
                    String m4642 = d43.m4642(folderPicker.getApplicationContext(), false);
                    if (!d43.m4271(folderPicker.getApplicationContext(), folderPicker.f17797) && (d43.m4749(m4642) || d43.m4326(folderPicker.getApplicationContext(), folderPicker.f17797))) {
                        String str = d43.m4567(folderPicker.getApplicationContext()).f11085;
                        if (d43.m4749(str) || !new lx0(str).m7005()) {
                            d43.m4567(folderPicker.getApplicationContext()).f11085 = folderPicker.f17797;
                            d43.m4566(folderPicker.getApplicationContext()).m7590("external_card_path", folderPicker.f17797);
                            d43.m4567(folderPicker.getApplicationContext()).f11084 = true;
                        }
                    }
                    ox0 m4567 = d43.m4567(folderPicker.getApplicationContext());
                    m4567.f11081 = folderPicker.f17797;
                    m4567.f11093 = true;
                    d43.m4566(folderPicker.getApplicationContext()).m7590("download_folder_new", folderPicker.f17797);
                    d43.m4566(folderPicker.getApplicationContext()).m7591("download_folder_strict", true);
                    intent = new Intent();
                    if (d43.m4749(folderPicker.f17802)) {
                        serializable = folderPicker.f17803;
                    }
                    intent.putExtra("extra_data", folderPicker.f17802);
                } else if (folderPicker.f17805) {
                    final lx0 lx0Var2 = new lx0(folderPicker.f17797);
                    if (!lx0Var2.m7005()) {
                        View inflate2 = folderPicker.getLayoutInflater().inflate(R.layout.sdcard_tutorial, (ViewGroup) null);
                        ((MyTextView) inflate2.findViewById(R.id.tut_1)).setText(folderPicker.getString(R.string.sdcard_tutorial_1, folderPicker.getString(R.string.my_app_name)));
                        ((MyTextView) inflate2.findViewById(R.id.tut_5)).setText(folderPicker.getString(R.string.sdcard_tutorial_5, folderPicker.getString(R.string.my_app_name)));
                        negativeText = new ei1(folderPicker).cancelable(false).title(folderPicker.getString(R.string.write_access_required)).customView(inflate2, false).positiveText(folderPicker.getString(R.string.action_ok)).negativeText(folderPicker.getString(R.string.action_cancel));
                        li1Var = new li1() { // from class: i.zm0
                            @Override // i.li1
                            public final void onClick(mi1 mi1Var, m30 m30Var) {
                                int i8;
                                int i9 = i6;
                                lx0 lx0Var22 = lx0Var2;
                                FolderPicker folderPicker2 = folderPicker;
                                if (i9 != 0) {
                                    int i10 = FolderPicker.f17791;
                                    i8 = 141;
                                } else {
                                    int i11 = FolderPicker.f17791;
                                    i8 = me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowNoTitle;
                                }
                                rz0.m9039(folderPicker2, lx0Var22, i8);
                            }
                        };
                        negativeText.onPositive(li1Var).show();
                        return;
                    }
                    intent = new Intent();
                    intent.putExtra("result", folderPicker.f17797);
                    if (d43.m4749(folderPicker.f17802)) {
                        serializable = folderPicker.f17803;
                    }
                    intent.putExtra("extra_data", folderPicker.f17802);
                } else {
                    intent = new Intent();
                    intent.putExtra("result", folderPicker.f17797);
                    if (d43.m4749(folderPicker.f17802)) {
                        serializable = folderPicker.f17803;
                    }
                    intent.putExtra("extra_data", folderPicker.f17802);
                }
                folderPicker.setResult(-1, intent);
                folderPicker.finish();
            }
        });
        if (this.f17810 || this.f17808 || this.f17809 || this.f17813 || this.f17814) {
            this.f17816.setVisibility(8);
        }
        this.f17796.setOnItemClickListener(new an0(this));
        gn0 gn0Var = new gn0(this, this, new ArrayList());
        this.f17792 = gn0Var;
        this.f17796.setAdapter((ListAdapter) gn0Var);
        ox0 m4567 = d43.m4567(getApplicationContext());
        this.f17800 = m10723() ? m4567.f11295 : m4567.f11294;
        m10724(this.f17797, false);
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        MenuItem menuItem;
        MenuItem menuItem2;
        menu.clear();
        getMenuInflater().inflate(R.menu.folder_picker, menu);
        if (m10723()) {
            menuItem = menu.findItem(R.id.action_file_chooser);
            if (menuItem != null) {
                try {
                    if (!d43.m4567(getApplicationContext()).f11356) {
                        this.f17795.postDelayed(new ym0(this, 0), 50L);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                menuItem.setVisible(true);
            }
        } else {
            menuItem = null;
        }
        if (this.f17810 || this.f17808 || this.f17811 || this.f17809 || this.f17813 || this.f17814) {
            menuItem2 = null;
        } else {
            menuItem2 = menu.findItem(R.id.action_create_folder);
            if (menuItem2 != null) {
                menuItem2.setVisible(true);
            }
        }
        MenuItem findItem = menu.findItem(R.id.action_search);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        if (m7873 != null) {
            rz0.m9062(menuItem, m7873.intValue());
            rz0.m9062(menuItem2, m7873.intValue());
            rz0.m9062(findItem, m7873.intValue());
            rz0.m9062(menu.findItem(R.id.action_sort), m7873.intValue());
        }
        int i2 = this.f17800;
        int i3 = 3;
        MenuItem findItem2 = menu.findItem(i2 == 1 ? R.id.date_asc : i2 == 2 ? R.id.name_desc : i2 == 3 ? R.id.name_asc : i2 == 4 ? R.id.size_desc : i2 == 5 ? R.id.size_asc : R.id.date_desc);
        if (findItem2 != null) {
            findItem2.setChecked(true);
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
                editText.setHintTextColor((-2130706433) & editText.getCurrentTextColor());
            }
        } else {
            eSearchView.setQueryHint(getString(R.string.search_hint));
        }
        eSearchView.setOnQueryTextListener(new bn0(this, eSearchView));
        findItem.setOnActionExpandListener(new v3(i3, this, eSearchView));
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f17818++;
        this.f17817.incrementAndGet();
        try {
            ExecutorService executorService = this.f17807;
            if (executorService != null) {
                executorService.shutdownNow();
            }
        } catch (Throwable unused) {
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        this.f17818++;
        int i2 = 3;
        int i3 = 0;
        if (menuItem.getGroupId() == R.id.action_sort_group) {
            if (menuItem.getItemId() == R.id.date_asc) {
                i2 = 1;
            } else if (menuItem.getItemId() == R.id.name_desc) {
                i2 = 2;
            } else if (menuItem.getItemId() != R.id.name_asc) {
                i2 = menuItem.getItemId() == R.id.size_desc ? 4 : menuItem.getItemId() == R.id.size_asc ? 5 : 0;
            }
            menuItem.setChecked(!menuItem.isChecked());
            if (i2 != this.f17800) {
                this.f17800 = i2;
                if (this.f17815.getVisibility() == 0) {
                    d43.m4567(getApplicationContext()).m7967(this.f17800, m10723(), false);
                    m10724(this.f17797, false);
                    return true;
                }
                d43.m4567(getApplicationContext()).m7967(this.f17800, m10723(), true);
                gn0 gn0Var = this.f17792;
                final int i4 = this.f17800;
                gn0Var.getClass();
                final AlphanumComparator alphanumComparator = new AlphanumComparator();
                Collections.sort(gn0Var.f6254, new Comparator() { // from class: i.fn0
                    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
                    
                        if (r13 != false) goto L28;
                     */
                    @Override // java.util.Comparator
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final int compare(Object obj, Object obj2) {
                        int i5;
                        en0 en0Var = (en0) obj;
                        en0 en0Var2 = (en0) obj2;
                        try {
                            String str = en0Var.f5151;
                            long j = en0Var.f5149;
                            long j2 = en0Var.f5152;
                            if (!str.equals("../")) {
                                String str2 = en0Var2.f5151;
                                long j3 = en0Var2.f5149;
                                long j4 = en0Var2.f5152;
                                i5 = 1;
                                if (!str2.equals("../")) {
                                    boolean z = en0Var.f5150;
                                    if (z == en0Var2.f5150) {
                                        int i6 = i4;
                                        if (i6 != 1) {
                                            AlphanumComparator alphanumComparator2 = alphanumComparator;
                                            i5 = i6 != 2 ? i6 != 3 ? i6 != 4 ? i6 != 5 ? Long.compare(j4, j2) : Long.compare(j, j3) : Long.compare(j3, j) : alphanumComparator2.compare(str, str2) : alphanumComparator2.compare(str2, str);
                                        } else {
                                            i5 = Long.compare(j2, j4);
                                        }
                                    }
                                }
                                return i5;
                            }
                            i5 = -1;
                            return i5;
                        } catch (Exception unused) {
                            return 0;
                        }
                    }
                });
                gn0Var.notifyDataSetChanged();
            }
        } else if (menuItem.getItemId() == R.id.action_create_folder) {
            new ei1(this).title(getString(R.string.create_folder) + "!").input((CharSequence) getString(R.string.folder_name), (CharSequence) "", false, (hi1) new vk0(3)).maxLineCount(8).positiveText(getString(R.string.action_ok)).negativeText(getString(R.string.action_cancel)).callback(new cn0(this, i3)).show();
        } else if (menuItem.getItemId() == R.id.action_file_chooser) {
            rz0.m9038(152, this, "*/*");
        }
        return true;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m10722(Intent intent) {
        int i2 = this.f17818 + 1;
        this.f17818 = i2;
        if (this.f17819 <= 0) {
            setResult(-1, intent);
            finish();
        } else {
            AtomicLong atomicLong = new AtomicLong(0L);
            p7.m8078().m8116(new ja0(3, atomicLong, intent), new ee(this, i2, atomicLong, intent, 2));
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean m10723() {
        return this.f17809 || this.f17810 || this.f17808 || this.f17813 || this.f17814;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m10724(String str, boolean z) {
        try {
            MenuItem findItem = this.f17795.getMenu().findItem(R.id.action_search);
            ESearchView eSearchView = (ESearchView) findItem.getActionView();
            if (findItem.isActionViewExpanded()) {
                eSearchView.setProgrammaticCollapse(true);
                findItem.collapseActionView();
                eSearchView.setProgrammaticCollapse(false);
            }
        } catch (Exception unused) {
        }
        jn0 jn0Var = new jn0(this, str, z, this.f17817.incrementAndGet(), this.f17800);
        ExecutorService executorService = this.f17807;
        if (executorService == null || executorService.isShutdown() || this.f17807.isTerminated()) {
            this.f17807 = Executors.newSingleThreadExecutor();
        }
        jn0Var.execute(this.f17807);
    }
}
