package i;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.TorrentFile;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.MyTextView;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qr2 extends androidx.recyclerview.widget.y {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final MaterialBetterSpinner f12485;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final CheckBox f12486;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ ur2 f12487;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ImageView f12488;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final MyTextView f12489;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final MyTextView f12490;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ProgressBar f12491;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr2(ur2 ur2Var, View view) {
        super(view);
        this.f12487 = ur2Var;
        this.f12488 = (ImageView) view.findViewById(R.id.icon);
        MyTextView myTextView = (MyTextView) view.findViewById(R.id.name);
        this.f12489 = myTextView;
        view.findViewById(R.id.margin10);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progress);
        this.f12491 = progressBar;
        this.f12490 = (MyTextView) view.findViewById(R.id.progressText);
        MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) view.findViewById(R.id.priority);
        this.f12485 = materialBetterSpinner;
        materialBetterSpinner.setAdapter(new rh1(materialBetterSpinner.getContext(), d43.m4567(materialBetterSpinner.getContext()).m7854(null), new String[]{materialBetterSpinner.getContext().getString(R.string.normal), materialBetterSpinner.getContext().getString(R.string.medium), materialBetterSpinner.getContext().getString(R.string.high)}));
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.selection);
        this.f12486 = checkBox;
        materialBetterSpinner.setMetTextColor(myTextView.getTextColors());
        boolean z = ur2Var.f14842;
        if (z) {
            progressBar.setVisibility(8);
        }
        final int i2 = 0;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: i.pr2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ qr2 f11800;

            {
                this.f11800 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                qr2 qr2Var = this.f11800;
                if (i3 == 0) {
                    ur2.m9535(qr2Var.f12487, view2, qr2Var.getAdapterPosition());
                    return;
                }
                ur2 ur2Var2 = qr2Var.f12487;
                List list = ur2Var2.f14835;
                int adapterPosition = qr2Var.getAdapterPosition();
                if (adapterPosition >= 0) {
                    boolean z2 = ur2Var2.f14842;
                    if (adapterPosition < list.size()) {
                        TorrentFile torrentFile = (TorrentFile) list.get(adapterPosition);
                        if (!z2) {
                            if (ur2Var2.m9538().isTorrentFileSelectionLocked()) {
                                ((CheckBox) view2).setChecked(torrentFile.isSelected());
                                d43.m4315(view2.getContext(), view2.getContext().getString(R.string.err_pause_torrent), 1);
                                return;
                            }
                            ur2Var2.m9538().getTorrent().setKeepUserFileSettings(true);
                        }
                        boolean isChecked = qr2Var.f12486.isChecked();
                        torrentFile.setSelected(isChecked);
                        if (ur2Var2.f14833) {
                            ur2Var2.m9538().getTorrent().selectFiles(ur2Var2.f14832, torrentFile, isChecked);
                        }
                        ur2Var2.notifyItemChanged(adapterPosition);
                        return;
                    }
                }
                ur2Var2.notifyDataSetChanged();
            }
        });
        final int i3 = 1;
        checkBox.setOnClickListener(new View.OnClickListener(this) { // from class: i.pr2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ qr2 f11800;

            {
                this.f11800 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i3;
                qr2 qr2Var = this.f11800;
                if (i32 == 0) {
                    ur2.m9535(qr2Var.f12487, view2, qr2Var.getAdapterPosition());
                    return;
                }
                ur2 ur2Var2 = qr2Var.f12487;
                List list = ur2Var2.f14835;
                int adapterPosition = qr2Var.getAdapterPosition();
                if (adapterPosition >= 0) {
                    boolean z2 = ur2Var2.f14842;
                    if (adapterPosition < list.size()) {
                        TorrentFile torrentFile = (TorrentFile) list.get(adapterPosition);
                        if (!z2) {
                            if (ur2Var2.m9538().isTorrentFileSelectionLocked()) {
                                ((CheckBox) view2).setChecked(torrentFile.isSelected());
                                d43.m4315(view2.getContext(), view2.getContext().getString(R.string.err_pause_torrent), 1);
                                return;
                            }
                            ur2Var2.m9538().getTorrent().setKeepUserFileSettings(true);
                        }
                        boolean isChecked = qr2Var.f12486.isChecked();
                        torrentFile.setSelected(isChecked);
                        if (ur2Var2.f14833) {
                            ur2Var2.m9538().getTorrent().selectFiles(ur2Var2.f14832, torrentFile, isChecked);
                        }
                        ur2Var2.notifyItemChanged(adapterPosition);
                        return;
                    }
                }
                ur2Var2.notifyDataSetChanged();
            }
        });
        if (!z) {
            materialBetterSpinner.setCallback(ur2Var);
        }
        materialBetterSpinner.setOnItemClickListener(new mx0(this, 3));
    }
}
