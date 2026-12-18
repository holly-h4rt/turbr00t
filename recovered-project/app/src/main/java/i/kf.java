package i;

import android.text.TextUtils;
import android.view.ViewGroup;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kf extends androidx.recyclerview.widget.m {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean f8388;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final bi1 f8389;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f8390;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public z4 f8394;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ BackupRestoreActivity f8395;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ArrayList f8391 = new ArrayList();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final HashSet f8393 = new HashSet();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final SimpleDateFormat f8392 = new SimpleDateFormat("d MMM, HH:mm", Locale.getDefault());

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final SimpleDateFormat f8387 = new SimpleDateFormat("d MMM yyyy, HH:mm", Locale.getDefault());

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public String f8397 = "";

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public int f8398 = 0;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f8396 = 0;

    public kf(BackupRestoreActivity backupRestoreActivity, List list, boolean z, bi1 bi1Var) {
        this.f8395 = backupRestoreActivity;
        this.f8390 = new ArrayList(list);
        this.f8388 = z;
        this.f8389 = bi1Var;
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        return this.f8391.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0097  */
    @Override // androidx.recyclerview.widget.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        CharSequence format;
        String str;
        jf jfVar = (jf) yVar;
        mc mcVar = (mc) this.f8391.get(i2);
        ETextView eTextView = jfVar.f7781;
        CheckBox checkBox = jfVar.f7780;
        eTextView.setText(mcVar.f9549);
        long j = mcVar.f9547;
        int i3 = 1;
        if (j <= 0) {
            format = "?";
        } else {
            Date date = new Date(j);
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j);
            format = (calendar.get(1) == calendar2.get(1) ? this.f8392 : this.f8387).format(date);
        }
        if (j > 0) {
            long currentTimeMillis = System.currentTimeMillis() - j;
            if (currentTimeMillis >= 3600000) {
                BackupRestoreActivity backupRestoreActivity = this.f8395;
                if (currentTimeMillis < 86400000) {
                    int i4 = (int) (currentTimeMillis / 3600000);
                    str = backupRestoreActivity.getResources().getQuantityString(R.plurals.backup_hours_ago, i4, Integer.valueOf(i4));
                } else {
                    int i5 = (int) (currentTimeMillis / 86400000);
                    str = backupRestoreActivity.getResources().getQuantityString(R.plurals.backup_days_ago, i5, Integer.valueOf(i5));
                }
                String m4704 = d43.m4704(mcVar.f9550, null, 1, false);
                jfVar.f7783.setVisibility(!mcVar.f9546 ? 0 : 8);
                ETextView eTextView2 = jfVar.f7782;
                if (str != null) {
                    format = TextUtils.concat(format, " (", str, ")");
                }
                eTextView2.setText(format);
                jfVar.f7784.setText(TextUtils.concat("• ", m4704));
                boolean contains = this.f8393.contains(d43.m4429(mcVar.f9548, ""));
                checkBox.setVisibility(this.f8388 ? 0 : 8);
                checkBox.setChecked(contains);
                jfVar.itemView.setSelected(contains);
                jfVar.itemView.setOnClickListener(new r60(i3, this, mcVar));
            }
        }
        str = null;
        String m47042 = d43.m4704(mcVar.f9550, null, 1, false);
        jfVar.f7783.setVisibility(!mcVar.f9546 ? 0 : 8);
        ETextView eTextView22 = jfVar.f7782;
        if (str != null) {
        }
        eTextView22.setText(format);
        jfVar.f7784.setText(TextUtils.concat("• ", m47042));
        boolean contains2 = this.f8393.contains(d43.m4429(mcVar.f9548, ""));
        checkBox.setVisibility(this.f8388 ? 0 : 8);
        checkBox.setChecked(contains2);
        jfVar.itemView.setSelected(contains2);
        jfVar.itemView.setOnClickListener(new r60(i3, this, mcVar));
    }

    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new jf(this.f8395.getLayoutInflater().inflate(R.layout.row_backup_file, viewGroup, false));
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6527() {
        final ArrayList arrayList = new ArrayList(this.f8390);
        final String str = this.f8397;
        final int i2 = this.f8398;
        final int i3 = this.f8396;
        final ArrayList arrayList2 = new ArrayList();
        p7.m8078().m8116(new gf(i2, i3, this, str, arrayList, arrayList2), new Runnable() { // from class: i.hf
            @Override // java.lang.Runnable
            public final void run() {
                kf kfVar = this;
                if (kfVar.f8390.size() == arrayList.size() && TextUtils.equals(kfVar.f8397, str) && kfVar.f8398 == i2 && kfVar.f8396 == i3) {
                    kfVar.f8391 = arrayList2;
                    kfVar.notifyDataSetChanged();
                    z4 z4Var = kfVar.f8394;
                    if (z4Var != null) {
                        z4Var.run();
                    }
                }
            }
        });
    }
}
