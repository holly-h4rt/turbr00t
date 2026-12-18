package i;

import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.view.Barcode;
import android.R;
import android.content.Context;
import android.text.Html;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import idm.internet.download.manager.HostsManagement;
import idm.internet.download.manager.MyTextView;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f5 extends ArrayAdapter {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5393 = 2;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f5394;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f5395;

    public /* synthetic */ f5(Context context, List list, int i2) {
        super(context, i2, list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(j5 j5Var, ContextThemeWrapper contextThemeWrapper, int i2, CharSequence[] charSequenceArr, AlertController$RecycleListView alertController$RecycleListView) {
        super(contextThemeWrapper, i2, R.id.text1, charSequenceArr);
        this.f5395 = j5Var;
        this.f5394 = alertController$RecycleListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(HostsManagement hostsManagement, ArrayList arrayList) {
        super(hostsManagement, 0, arrayList);
        this.f5395 = hostsManagement;
        this.f5394 = hostsManagement.getFilesDir().getAbsolutePath();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m5307(f5 f5Var, File file) {
        FileOutputStream fileOutputStream;
        InputStream open;
        InputStream inputStream = null;
        r1 = null;
        FileOutputStream fileOutputStream2 = null;
        inputStream = null;
        try {
            open = ((HostsManagement) f5Var.f5395).getAssets().open(AdBlock.BLOCKED_DOMAINS_LIST_FILE_NAME);
        } catch (Exception e) {
            e = e;
            fileOutputStream = null;
        } catch (Throwable th) {
            th = th;
            fileOutputStream = null;
        }
        try {
            fileOutputStream2 = new lx0(file).m7025(null);
            byte[] bArr = new byte[Barcode.UPC_E];
            while (true) {
                int read = open.read(bArr);
                if (read == -1) {
                    break;
                } else {
                    fileOutputStream2.write(bArr, 0, read);
                }
            }
            fileOutputStream2.flush();
            try {
                open.close();
            } catch (Exception unused) {
            }
            try {
                fileOutputStream2.close();
            } catch (Exception unused2) {
            }
        } catch (Exception e2) {
            e = e2;
            FileOutputStream fileOutputStream3 = fileOutputStream2;
            inputStream = open;
            fileOutputStream = fileOutputStream3;
            try {
                throw e;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                if (fileOutputStream != null) {
                    throw th;
                }
                try {
                    fileOutputStream.close();
                    throw th;
                } catch (Exception unused4) {
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            FileOutputStream fileOutputStream4 = fileOutputStream2;
            inputStream = open;
            fileOutputStream = fileOutputStream4;
            if (inputStream != null) {
            }
            if (fileOutputStream != null) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.Object, i.qh1] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, i.yt0] */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        View view2;
        View view3;
        yt0 yt0Var;
        StringBuilder sb;
        qh1 qh1Var;
        View view4;
        int i3 = this.f5393;
        if (i3 == 0) {
            View view5 = super.getView(i2, view, viewGroup);
            boolean[] zArr = ((j5) this.f5395).f7586;
            view2 = view5;
            if (zArr != null) {
                view2 = view5;
                if (zArr[i2]) {
                    ((AlertController$RecycleListView) this.f5394).setItemChecked(i2, true);
                    view2 = view5;
                }
            }
        } else {
            if (i3 != 1) {
                String obj = getItem(i2).toString();
                if (view == null) {
                    View inflate = LayoutInflater.from((UserScriptLogActivity) this.f5394).inflate(com.turbr00t.idm.R.layout.simple_row, (ViewGroup) null, false);
                    ?? obj2 = new Object();
                    TextView textView = (TextView) inflate.findViewById(com.turbr00t.idm.R.id.text1);
                    obj2.f12323 = textView;
                    Integer num = (Integer) this.f5395;
                    if (num != null) {
                        textView.setTextColor(num.intValue());
                    }
                    inflate.setTag(obj2);
                    view4 = inflate;
                    qh1Var = obj2;
                } else {
                    qh1 qh1Var2 = (qh1) view.getTag();
                    view4 = view;
                    qh1Var = qh1Var2;
                }
                qh1Var.f12323.setText(obj);
                return view4;
            }
            HostsManagement hostsManagement = (HostsManagement) this.f5395;
            qt0 qt0Var = (qt0) getItem(i2);
            if (view == null) {
                View inflate2 = hostsManagement.getLayoutInflater().inflate(com.turbr00t.idm.R.layout.hosts_row, (ViewGroup) null, false);
                ?? obj3 = new Object();
                obj3.f16976 = (MyTextView) inflate2.findViewById(com.turbr00t.idm.R.id.serial);
                obj3.f16972 = (MyTextView) inflate2.findViewById(com.turbr00t.idm.R.id.added);
                obj3.f16975 = (MyTextView) inflate2.findViewById(com.turbr00t.idm.R.id.name);
                obj3.f16974 = (MyTextView) inflate2.findViewById(com.turbr00t.idm.R.id.count);
                obj3.f16977 = (MyTextView) inflate2.findViewById(com.turbr00t.idm.R.id.path);
                obj3.f16973 = (LinearLayout) inflate2.findViewById(com.turbr00t.idm.R.id.moreLayout);
                inflate2.setTag(obj3);
                yt0Var = obj3;
                view3 = inflate2;
            } else {
                yt0Var = (yt0) view.getTag();
                view3 = view;
            }
            yt0Var.f16976.setText(String.valueOf(i2 + 1));
            MyTextView myTextView = yt0Var.f16975;
            String str = qt0Var.f12508;
            String str2 = qt0Var.f12510;
            myTextView.setText(Html.fromHtml(str));
            MyTextView myTextView2 = yt0Var.f16972;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(hostsManagement.getString(com.turbr00t.idm.R.string.added));
            String str3 = ": <b>";
            sb2.append(": <b>");
            sb2.append(d43.m4246(qt0Var.f12505, false));
            sb2.append("</b>");
            myTextView2.setText(Html.fromHtml(sb2.toString()));
            int i4 = qt0Var.f12506;
            MyTextView myTextView3 = yt0Var.f16977;
            if (i4 == 2) {
                sb = new StringBuilder();
                sb.append(hostsManagement.getString(com.turbr00t.idm.R.string.path));
            } else {
                sb = new StringBuilder();
                sb.append(hostsManagement.getString(com.turbr00t.idm.R.string.path));
                sb.append(": <b>");
                sb.append((String) this.f5394);
                str3 = "/";
            }
            sb.append(str3);
            sb.append(str2);
            sb.append("</b>");
            myTextView3.setText(Html.fromHtml(sb.toString()));
            yt0Var.f16974.setText(Html.fromHtml(hostsManagement.getString(com.turbr00t.idm.R.string.total_domains, "<b>" + qt0Var.f12507 + "</b>")));
            yt0Var.f16973.setOnClickListener(new xt0(this, qt0Var));
            view2 = view3;
        }
        return view2;
    }
}
