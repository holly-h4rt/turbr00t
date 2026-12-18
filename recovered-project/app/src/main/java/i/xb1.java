package i;

import acr.browser.lightning.view.CircularTextView;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xb1 extends androidx.recyclerview.widget.m {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Activity f16178;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ fc1 f16179;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f16180;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public wb1 f16181;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ fc1 f16182;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f16183;

    public xb1(fc1 fc1Var, ArrayList arrayList, Activity activity) {
        this.f16179 = fc1Var;
        this.f16178 = activity;
        this.f16182 = fc1Var;
        this.f16180 = arrayList;
        this.f16183 = d43.m4383(fc1Var.f5518, 6);
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        return this.f16180.size();
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemViewType(int i2) {
        if (i2 == 0) {
            return 1;
        }
        return super.getItemViewType(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008b  */
    @Override // androidx.recyclerview.widget.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        long j;
        CharSequence concat;
        TextView textView;
        int i3;
        int i4;
        if (yVar instanceof ec1) {
            ec1 ec1Var = (ec1) yVar;
            TextView textView2 = ec1Var.f4985;
            TextView textView3 = ec1Var.f4986;
            ImageView imageView = ec1Var.f4988;
            vb1 vb1Var = (vb1) this.f16180.get(i2);
            ec1Var.f4990.setText(vb1Var.f15133);
            fc1 fc1Var = this.f16182;
            imageView.setImageDrawable(fc1Var.f5518.getResources().getDrawable(rz0.m9005(vb1Var.m9642(), d43.m4716(fc1Var.f5518), false, false)));
            boolean z = vb1Var.f15146;
            CircularTextView circularTextView = ec1Var.f4989;
            if (z) {
                circularTextView.setVisibility(0);
                int paddingTop = imageView.getPaddingTop();
                int i5 = this.f16183;
                if (paddingTop != i5) {
                    imageView.setPadding(0, i5, i5, 0);
                }
            } else {
                circularTextView.setVisibility(8);
                if (imageView.getPaddingTop() != 0) {
                    imageView.setPadding(0, 0, 0, 0);
                }
            }
            if (vb1Var.m9630(false) != 3) {
                if (vb1Var.f15127) {
                    i4 = R.string.no_audio;
                } else if (vb1Var.f15135) {
                    i4 = R.string.experimental;
                }
                textView3.setText(i4);
                textView3.setVisibility(0);
                ArrayList arrayList = vb1Var.f15139;
                int size = arrayList == null ? arrayList.size() : 0;
                j = vb1Var.f15136;
                if (j > 0) {
                    long m9645 = vb1Var.m9645(false);
                    if (m9645 > 0) {
                        concat = TextUtils.concat("~", d43.m4704(m9645, null, 1, false), "\n", fc1Var.f5518.getString(R.string.n_parts, Integer.valueOf(size)));
                    } else {
                        Activity activity = fc1Var.f5518;
                        concat = size > 0 ? TextUtils.concat(activity.getString(R.string.unknown), "\n", fc1Var.f5518.getString(R.string.n_parts, Integer.valueOf(size))) : activity.getString(R.string.unknown);
                    }
                } else {
                    concat = size > 0 ? TextUtils.concat("~", d43.m4704(j, null, 1, false), "\n", fc1Var.f5518.getString(R.string.n_parts, Integer.valueOf(size))) : d43.m4704(j, null, 1, false);
                }
                textView2.setText(concat);
                ec1Var.f4991.setText(!fc1Var.f5503 ? fc1Var.f5518.getString(R.string.this_is_secure_url) : vb1Var.m9632(true));
                textView = ec1Var.f4987;
                i3 = vb1Var.f15148 ? 0 : 8;
                if (textView != null && textView.getVisibility() != i3) {
                    textView.setVisibility(i3);
                }
                ec1Var.f4992.setTextWithVisibility(rz0.m8964(fc1Var.f5518, vb1Var.f15149, vb1Var.f15150, vb1Var.f15122));
            }
            textView3.setVisibility(8);
            ArrayList arrayList2 = vb1Var.f15139;
            if (arrayList2 == null) {
            }
            j = vb1Var.f15136;
            if (j > 0) {
            }
            textView2.setText(concat);
            ec1Var.f4991.setText(!fc1Var.f5503 ? fc1Var.f5518.getString(R.string.this_is_secure_url) : vb1Var.m9632(true));
            textView = ec1Var.f4987;
            if (vb1Var.f15148) {
            }
            if (textView != null) {
                textView.setVisibility(i3);
            }
            ec1Var.f4992.setTextWithVisibility(rz0.m8964(fc1Var.f5518, vb1Var.f15149, vb1Var.f15150, vb1Var.f15122));
        }
    }

    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        if (i2 != 1) {
            return new ec1(this, from.inflate(R.layout.download_link_row, viewGroup, false));
        }
        fc1 fc1Var = this.f16179;
        if (fc1Var.f5502 == null) {
            View inflate = from.inflate(R.layout.download_option_header, viewGroup, false);
            fc1Var.f5502 = inflate;
            TextView textView = (TextView) inflate.findViewById(R.id.head);
            Activity activity = this.f16178;
            textView.setText(activity.getString(R.string.select_file_download));
            if (d43.m4740(false)) {
                Iterator it = fc1Var.f5509.f16180.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((vb1) it.next()).m9627()) {
                        CheckBox checkBox = (CheckBox) fc1Var.f5502.findViewById(R.id.cbConvertTSFiles);
                        checkBox.setText(TextUtils.concat(activity.getString(R.string.convert_ts_files), " (", activity.getString(R.string.note_file_conversion_subtitle_out_of_sync), ")"));
                        checkBox.setVisibility(0);
                        checkBox.setChecked(d43.m4567(activity).f11166);
                        checkBox.setOnCheckedChangeListener(new a5(3, this, activity));
                        break;
                    }
                }
            }
            if (!d43.m4567(activity).f11053 && !d43.m4567(activity).f11093 && !d43.m4271(activity, d43.m4567(activity).m7897())) {
                CheckBox checkBox2 = (CheckBox) fc1Var.f5502.findViewById(R.id.cbM3u8DownloadOnPhoneStorage);
                checkBox2.setVisibility(0);
                checkBox2.setChecked(d43.m4567(activity).f11053);
                checkBox2.setOnCheckedChangeListener(new xh1(activity, 6));
            }
        }
        return new androidx.recyclerview.widget.y(fc1Var.f5502);
    }
}
