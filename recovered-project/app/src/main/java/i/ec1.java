package i;

import acr.browser.lightning.view.CircularTextView;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ec1 extends androidx.recyclerview.widget.y {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final TextView f4985;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final TextView f4986;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final TextView f4987;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ImageView f4988;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final CircularTextView f4989;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final TextView f4990;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final TextView f4991;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final ETextView f4992;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ xb1 f4993;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec1(xb1 xb1Var, View view) {
        super(view);
        this.f4993 = xb1Var;
        fc1 fc1Var = xb1Var.f16182;
        int parseColor = Color.parseColor(d43.m4482(fc1Var.f5518));
        CircularTextView circularTextView = (CircularTextView) view.findViewById(R.id.match);
        this.f4989 = circularTextView;
        this.f4990 = (TextView) view.findViewById(R.id.name);
        TextView textView = (TextView) view.findViewById(R.id.no_audio);
        this.f4986 = textView;
        TextView textView2 = (TextView) view.findViewById(R.id.link_note);
        this.f4987 = textView2;
        this.f4992 = (ETextView) view.findViewById(R.id.additional_info);
        this.f4985 = (TextView) view.findViewById(R.id.size);
        this.f4991 = (TextView) view.findViewById(R.id.link);
        this.f4988 = (ImageView) view.findViewById(R.id.icon);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.moreLayout);
        textView.setTextColor(parseColor);
        textView2.setTextColor(parseColor);
        final int i2 = 1;
        circularTextView.setStrokeWidth(1);
        ox0 m4567 = d43.m4567(fc1Var.f5518);
        int m4593 = d43.m4593(m4567.m7864(m4567.m7838(null)));
        circularTextView.setStrokeColor(m4593);
        circularTextView.setSolidColor(m4593);
        final int i3 = 0;
        this.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: i.ac1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ec1 f2667;

            {
                this.f2667 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                xb1 xb1Var2;
                int i4 = i3;
                ec1 ec1Var = this.f2667;
                if (i4 != 0) {
                    xb1Var2 = ec1Var.f4993;
                    ArrayList arrayList = xb1Var2.f16180;
                    int adapterPosition = ec1Var.getAdapterPosition();
                    if (adapterPosition >= 0) {
                        fc1 fc1Var2 = xb1Var2.f16182;
                        if (adapterPosition < arrayList.size()) {
                            vb1 vb1Var = (vb1) arrayList.get(adapterPosition);
                            PopupMenu popupMenu = new PopupMenu(fc1Var2.f5518, view2);
                            fc1Var2.f5518.getMenuInflater().inflate(R.menu.captured_download_row, popupMenu.getMenu());
                            if (fc1Var2.f5503) {
                                popupMenu.getMenu().findItem(R.id.action_copy_link).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_share_link).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_show_link).setVisible(false);
                                MenuItem findItem = popupMenu.getMenu().findItem(R.id.action_preview);
                                findItem.setVisible(true);
                                if (vb1Var.f15135 && !vb1Var.f15144) {
                                    MenuItem findItem2 = popupMenu.getMenu().findItem(R.id.action_preview_audio);
                                    findItem2.setVisible(true);
                                    findItem.setTitle(TextUtils.concat(fc1Var2.f5518.getString(R.string.preview), " ", fc1Var2.f5518.getString(R.string.video)));
                                    findItem2.setTitle(TextUtils.concat(fc1Var2.f5518.getString(R.string.preview), " ", fc1Var2.f5518.getString(R.string.audio)));
                                }
                            } else {
                                MenuItem findItem3 = popupMenu.getMenu().findItem(R.id.action_stream);
                                MenuItem findItem4 = popupMenu.getMenu().findItem(R.id.action_preview);
                                if (vb1Var.m9630(false) != 3) {
                                    findItem3.setVisible(true);
                                }
                                findItem4.setVisible(true);
                                if (vb1Var.f15135 && !vb1Var.f15144) {
                                    MenuItem findItem5 = popupMenu.getMenu().findItem(R.id.action_stream_audio);
                                    MenuItem findItem6 = popupMenu.getMenu().findItem(R.id.action_preview_audio);
                                    findItem5.setVisible(true);
                                    findItem6.setVisible(true);
                                    findItem3.setTitle(TextUtils.concat(fc1Var2.f5518.getString(R.string.action_stream), " ", fc1Var2.f5518.getString(R.string.video)));
                                    findItem5.setTitle(TextUtils.concat(fc1Var2.f5518.getString(R.string.action_stream), " ", fc1Var2.f5518.getString(R.string.audio)));
                                    findItem4.setTitle(TextUtils.concat(fc1Var2.f5518.getString(R.string.preview), " ", fc1Var2.f5518.getString(R.string.video)));
                                    findItem6.setTitle(TextUtils.concat(fc1Var2.f5518.getString(R.string.preview), " ", fc1Var2.f5518.getString(R.string.audio)));
                                }
                            }
                            popupMenu.setOnMenuItemClickListener(new dc1(ec1Var, vb1Var, adapterPosition));
                            popupMenu.show();
                            return;
                        }
                    }
                } else {
                    xb1Var2 = ec1Var.f4993;
                    wb1 wb1Var = xb1Var2.f16181;
                    ArrayList arrayList2 = xb1Var2.f16180;
                    if (wb1Var == null) {
                        return;
                    }
                    int adapterPosition2 = ec1Var.getAdapterPosition();
                    if (adapterPosition2 >= 0 && adapterPosition2 < arrayList2.size()) {
                        xb1Var2.f16181.onItemClick(adapterPosition2, (vb1) arrayList2.get(adapterPosition2));
                        return;
                    }
                }
                xb1Var2.notifyDataSetChanged();
            }
        });
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: i.ac1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ec1 f2667;

            {
                this.f2667 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                xb1 xb1Var2;
                int i4 = i2;
                ec1 ec1Var = this.f2667;
                if (i4 != 0) {
                    xb1Var2 = ec1Var.f4993;
                    ArrayList arrayList = xb1Var2.f16180;
                    int adapterPosition = ec1Var.getAdapterPosition();
                    if (adapterPosition >= 0) {
                        fc1 fc1Var2 = xb1Var2.f16182;
                        if (adapterPosition < arrayList.size()) {
                            vb1 vb1Var = (vb1) arrayList.get(adapterPosition);
                            PopupMenu popupMenu = new PopupMenu(fc1Var2.f5518, view2);
                            fc1Var2.f5518.getMenuInflater().inflate(R.menu.captured_download_row, popupMenu.getMenu());
                            if (fc1Var2.f5503) {
                                popupMenu.getMenu().findItem(R.id.action_copy_link).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_share_link).setVisible(false);
                                popupMenu.getMenu().findItem(R.id.action_show_link).setVisible(false);
                                MenuItem findItem = popupMenu.getMenu().findItem(R.id.action_preview);
                                findItem.setVisible(true);
                                if (vb1Var.f15135 && !vb1Var.f15144) {
                                    MenuItem findItem2 = popupMenu.getMenu().findItem(R.id.action_preview_audio);
                                    findItem2.setVisible(true);
                                    findItem.setTitle(TextUtils.concat(fc1Var2.f5518.getString(R.string.preview), " ", fc1Var2.f5518.getString(R.string.video)));
                                    findItem2.setTitle(TextUtils.concat(fc1Var2.f5518.getString(R.string.preview), " ", fc1Var2.f5518.getString(R.string.audio)));
                                }
                            } else {
                                MenuItem findItem3 = popupMenu.getMenu().findItem(R.id.action_stream);
                                MenuItem findItem4 = popupMenu.getMenu().findItem(R.id.action_preview);
                                if (vb1Var.m9630(false) != 3) {
                                    findItem3.setVisible(true);
                                }
                                findItem4.setVisible(true);
                                if (vb1Var.f15135 && !vb1Var.f15144) {
                                    MenuItem findItem5 = popupMenu.getMenu().findItem(R.id.action_stream_audio);
                                    MenuItem findItem6 = popupMenu.getMenu().findItem(R.id.action_preview_audio);
                                    findItem5.setVisible(true);
                                    findItem6.setVisible(true);
                                    findItem3.setTitle(TextUtils.concat(fc1Var2.f5518.getString(R.string.action_stream), " ", fc1Var2.f5518.getString(R.string.video)));
                                    findItem5.setTitle(TextUtils.concat(fc1Var2.f5518.getString(R.string.action_stream), " ", fc1Var2.f5518.getString(R.string.audio)));
                                    findItem4.setTitle(TextUtils.concat(fc1Var2.f5518.getString(R.string.preview), " ", fc1Var2.f5518.getString(R.string.video)));
                                    findItem6.setTitle(TextUtils.concat(fc1Var2.f5518.getString(R.string.preview), " ", fc1Var2.f5518.getString(R.string.audio)));
                                }
                            }
                            popupMenu.setOnMenuItemClickListener(new dc1(ec1Var, vb1Var, adapterPosition));
                            popupMenu.show();
                            return;
                        }
                    }
                } else {
                    xb1Var2 = ec1Var.f4993;
                    wb1 wb1Var = xb1Var2.f16181;
                    ArrayList arrayList2 = xb1Var2.f16180;
                    if (wb1Var == null) {
                        return;
                    }
                    int adapterPosition2 = ec1Var.getAdapterPosition();
                    if (adapterPosition2 >= 0 && adapterPosition2 < arrayList2.size()) {
                        xb1Var2.f16181.onItemClick(adapterPosition2, (vb1) arrayList2.get(adapterPosition2));
                        return;
                    }
                }
                xb1Var2.notifyDataSetChanged();
            }
        });
    }
}
