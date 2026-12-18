package i;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import com.aspsine.multithreaddownload.WebArchive;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Archive;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j9 extends androidx.recyclerview.widget.y {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ k9 f7636;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ImageView f7637;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final TextView f7638;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final LinearLayout f7639;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final TextView f7640;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9(k9 k9Var, View view) {
        super(view);
        this.f7636 = k9Var;
        this.f7637 = (ImageView) view.findViewById(R.id.icon);
        this.f7638 = (TextView) view.findViewById(R.id.domain);
        this.f7640 = (TextView) view.findViewById(R.id.title);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.moreLayout);
        this.f7639 = linearLayout;
        final int i2 = 0;
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: i.h9

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ j9 f6519;

            {
                this.f6519 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                j9 j9Var = this.f6519;
                if (i3 == 0) {
                    k9 k9Var2 = j9Var.f7636;
                    Archive archive = (Archive) k9Var2.f8277;
                    PopupMenu popupMenu = new PopupMenu(archive, view2);
                    archive.getMenuInflater().inflate(R.menu.menu_archive_row, popupMenu.getMenu());
                    int adapterPosition = j9Var.getAdapterPosition();
                    if (adapterPosition != -1) {
                        popupMenu.setOnMenuItemClickListener(new i9(j9Var, adapterPosition, (WebArchive) ((ArrayList) k9Var2.f8276).get(adapterPosition), 0));
                        popupMenu.show();
                        return;
                    }
                    return;
                }
                k9 k9Var3 = j9Var.f7636;
                int adapterPosition2 = j9Var.getAdapterPosition();
                if (adapterPosition2 != -1) {
                    ArrayList arrayList = (ArrayList) k9Var3.f8276;
                    Archive archive2 = (Archive) k9Var3.f8277;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) k9Var3.f8278;
                    WebArchive webArchive = (WebArchive) arrayList.get(adapterPosition2);
                    if (linkedHashMap.size() <= 0) {
                        Archive.m10476(R.id.action_view, adapterPosition2, webArchive, archive2);
                        return;
                    }
                    if (linkedHashMap.containsKey(Integer.valueOf(webArchive.getId()))) {
                        linkedHashMap.remove(Integer.valueOf(webArchive.getId()));
                    } else {
                        linkedHashMap.put(Integer.valueOf(webArchive.getId()), webArchive);
                    }
                    if (linkedHashMap.size() > 0) {
                        k9Var3.notifyItemChanged(adapterPosition2);
                    } else {
                        k9Var3.notifyDataSetChanged();
                    }
                    Archive.m10477(archive2);
                }
            }
        });
        final int i3 = 1;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: i.h9

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ j9 f6519;

            {
                this.f6519 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i3;
                j9 j9Var = this.f6519;
                if (i32 == 0) {
                    k9 k9Var2 = j9Var.f7636;
                    Archive archive = (Archive) k9Var2.f8277;
                    PopupMenu popupMenu = new PopupMenu(archive, view2);
                    archive.getMenuInflater().inflate(R.menu.menu_archive_row, popupMenu.getMenu());
                    int adapterPosition = j9Var.getAdapterPosition();
                    if (adapterPosition != -1) {
                        popupMenu.setOnMenuItemClickListener(new i9(j9Var, adapterPosition, (WebArchive) ((ArrayList) k9Var2.f8276).get(adapterPosition), 0));
                        popupMenu.show();
                        return;
                    }
                    return;
                }
                k9 k9Var3 = j9Var.f7636;
                int adapterPosition2 = j9Var.getAdapterPosition();
                if (adapterPosition2 != -1) {
                    ArrayList arrayList = (ArrayList) k9Var3.f8276;
                    Archive archive2 = (Archive) k9Var3.f8277;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) k9Var3.f8278;
                    WebArchive webArchive = (WebArchive) arrayList.get(adapterPosition2);
                    if (linkedHashMap.size() <= 0) {
                        Archive.m10476(R.id.action_view, adapterPosition2, webArchive, archive2);
                        return;
                    }
                    if (linkedHashMap.containsKey(Integer.valueOf(webArchive.getId()))) {
                        linkedHashMap.remove(Integer.valueOf(webArchive.getId()));
                    } else {
                        linkedHashMap.put(Integer.valueOf(webArchive.getId()), webArchive);
                    }
                    if (linkedHashMap.size() > 0) {
                        k9Var3.notifyItemChanged(adapterPosition2);
                    } else {
                        k9Var3.notifyDataSetChanged();
                    }
                    Archive.m10477(archive2);
                }
            }
        });
        view.setOnLongClickListener(new c4(this, i3));
    }
}
