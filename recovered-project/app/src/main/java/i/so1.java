package i;

import android.text.TextUtils;
import android.view.View;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class so1 extends androidx.recyclerview.widget.y {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ETextView f13570;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final EImageView f13571;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ to1 f13572;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so1(to1 to1Var, View view) {
        super(view);
        this.f13572 = to1Var;
        ETextView eTextView = (ETextView) view.findViewById(R.id.title);
        this.f13570 = eTextView;
        EImageView eImageView = (EImageView) view.findViewById(R.id.icon);
        this.f13571 = eImageView;
        final int i2 = 0;
        eTextView.setOnClickListener(new View.OnClickListener(this) { // from class: i.ro1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ so1 f12990;

            {
                this.f12990 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                so1 so1Var = this.f12990;
                if (i3 != 0) {
                    int adapterPosition = so1Var.getAdapterPosition();
                    if (adapterPosition >= 0) {
                        to1 to1Var2 = so1Var.f13572;
                        uo1 uo1Var = (uo1) to1Var2.f14205.get(adapterPosition);
                        MainActivity mainActivity = to1Var2.f14208;
                        if (mainActivity == null || !"nav_download_location_selection".equals(uo1Var.f14795)) {
                            return;
                        }
                        try {
                            d43.m4304(mainActivity, d43.m4567(mainActivity.getApplicationContext()).m7897());
                            return;
                        } catch (Exception e) {
                            d43.m4315(mainActivity, e.getMessage(), 1);
                            return;
                        }
                    }
                    return;
                }
                int adapterPosition2 = so1Var.getAdapterPosition();
                if (adapterPosition2 >= 0) {
                    to1 to1Var3 = so1Var.f13572;
                    uo1 uo1Var2 = (uo1) to1Var3.f14205.get(adapterPosition2);
                    MainActivity mainActivity2 = to1Var3.f14208;
                    if (mainActivity2 != null) {
                        String str = uo1Var2.f14795;
                        int i4 = MainActivity.f17890;
                        int i5 = 0;
                        if (!TextUtils.isEmpty(str)) {
                            str.getClass();
                            char c = 65535;
                            switch (str.hashCode()) {
                                case -2022413149:
                                    if (str.equals("nav_photo_selection")) {
                                        c = 0;
                                        break;
                                    }
                                    break;
                                case -1985040383:
                                    if (str.equals("nav_other_selection")) {
                                        c = 1;
                                        break;
                                    }
                                    break;
                                case -1506883727:
                                    if (str.equals("nav_month_selection")) {
                                        c = 2;
                                        break;
                                    }
                                    break;
                                case -1386510682:
                                    if (str.equals("nav_year_selection")) {
                                        c = 3;
                                        break;
                                    }
                                    break;
                                case -970261526:
                                    if (str.equals("nav_compressed_selection")) {
                                        c = 4;
                                        break;
                                    }
                                    break;
                                case -781403220:
                                    if (str.equals("nav_video_selection")) {
                                        c = 5;
                                        break;
                                    }
                                    break;
                                case -601307455:
                                    if (str.equals("nav_subtitle_selection")) {
                                        c = 6;
                                        break;
                                    }
                                    break;
                                case -165304931:
                                    if (str.equals("nav_week_selection")) {
                                        c = 7;
                                        break;
                                    }
                                    break;
                                case 17408257:
                                    if (str.equals("nav_torrent_selection")) {
                                        c = '\b';
                                        break;
                                    }
                                    break;
                                case 94512132:
                                    if (str.equals("nav_document_selection")) {
                                        c = '\t';
                                        break;
                                    }
                                    break;
                                case 230642258:
                                    if (str.equals("nav_all_selection")) {
                                        c = '\n';
                                        break;
                                    }
                                    break;
                                case 454100722:
                                    if (str.equals("nav_today_selection")) {
                                        c = 11;
                                        break;
                                    }
                                    break;
                                case 557387156:
                                    if (str.equals("nav_all_time_selection")) {
                                        c = '\f';
                                        break;
                                    }
                                    break;
                                case 1197401461:
                                    if (str.equals("nav_program_selection")) {
                                        c = '\r';
                                        break;
                                    }
                                    break;
                                case 1557596374:
                                    if (str.equals("nav_music_selection")) {
                                        c = 14;
                                        break;
                                    }
                                    break;
                            }
                            switch (c) {
                                case 0:
                                case 1:
                                case 4:
                                case 5:
                                case 6:
                                case '\b':
                                case '\t':
                                case '\n':
                                case '\r':
                                case 14:
                                    i5 = 1;
                                    break;
                                case 2:
                                case 3:
                                case 7:
                                case 11:
                                case '\f':
                                    i5 = 2;
                                    break;
                            }
                        }
                        mainActivity2.m10781(str, i5, true, true);
                    }
                }
            }
        });
        final int i3 = 1;
        eImageView.setOnClickListener(new View.OnClickListener(this) { // from class: i.ro1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ so1 f12990;

            {
                this.f12990 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i3;
                so1 so1Var = this.f12990;
                if (i32 != 0) {
                    int adapterPosition = so1Var.getAdapterPosition();
                    if (adapterPosition >= 0) {
                        to1 to1Var2 = so1Var.f13572;
                        uo1 uo1Var = (uo1) to1Var2.f14205.get(adapterPosition);
                        MainActivity mainActivity = to1Var2.f14208;
                        if (mainActivity == null || !"nav_download_location_selection".equals(uo1Var.f14795)) {
                            return;
                        }
                        try {
                            d43.m4304(mainActivity, d43.m4567(mainActivity.getApplicationContext()).m7897());
                            return;
                        } catch (Exception e) {
                            d43.m4315(mainActivity, e.getMessage(), 1);
                            return;
                        }
                    }
                    return;
                }
                int adapterPosition2 = so1Var.getAdapterPosition();
                if (adapterPosition2 >= 0) {
                    to1 to1Var3 = so1Var.f13572;
                    uo1 uo1Var2 = (uo1) to1Var3.f14205.get(adapterPosition2);
                    MainActivity mainActivity2 = to1Var3.f14208;
                    if (mainActivity2 != null) {
                        String str = uo1Var2.f14795;
                        int i4 = MainActivity.f17890;
                        int i5 = 0;
                        if (!TextUtils.isEmpty(str)) {
                            str.getClass();
                            char c = 65535;
                            switch (str.hashCode()) {
                                case -2022413149:
                                    if (str.equals("nav_photo_selection")) {
                                        c = 0;
                                        break;
                                    }
                                    break;
                                case -1985040383:
                                    if (str.equals("nav_other_selection")) {
                                        c = 1;
                                        break;
                                    }
                                    break;
                                case -1506883727:
                                    if (str.equals("nav_month_selection")) {
                                        c = 2;
                                        break;
                                    }
                                    break;
                                case -1386510682:
                                    if (str.equals("nav_year_selection")) {
                                        c = 3;
                                        break;
                                    }
                                    break;
                                case -970261526:
                                    if (str.equals("nav_compressed_selection")) {
                                        c = 4;
                                        break;
                                    }
                                    break;
                                case -781403220:
                                    if (str.equals("nav_video_selection")) {
                                        c = 5;
                                        break;
                                    }
                                    break;
                                case -601307455:
                                    if (str.equals("nav_subtitle_selection")) {
                                        c = 6;
                                        break;
                                    }
                                    break;
                                case -165304931:
                                    if (str.equals("nav_week_selection")) {
                                        c = 7;
                                        break;
                                    }
                                    break;
                                case 17408257:
                                    if (str.equals("nav_torrent_selection")) {
                                        c = '\b';
                                        break;
                                    }
                                    break;
                                case 94512132:
                                    if (str.equals("nav_document_selection")) {
                                        c = '\t';
                                        break;
                                    }
                                    break;
                                case 230642258:
                                    if (str.equals("nav_all_selection")) {
                                        c = '\n';
                                        break;
                                    }
                                    break;
                                case 454100722:
                                    if (str.equals("nav_today_selection")) {
                                        c = 11;
                                        break;
                                    }
                                    break;
                                case 557387156:
                                    if (str.equals("nav_all_time_selection")) {
                                        c = '\f';
                                        break;
                                    }
                                    break;
                                case 1197401461:
                                    if (str.equals("nav_program_selection")) {
                                        c = '\r';
                                        break;
                                    }
                                    break;
                                case 1557596374:
                                    if (str.equals("nav_music_selection")) {
                                        c = 14;
                                        break;
                                    }
                                    break;
                            }
                            switch (c) {
                                case 0:
                                case 1:
                                case 4:
                                case 5:
                                case 6:
                                case '\b':
                                case '\t':
                                case '\n':
                                case '\r':
                                case 14:
                                    i5 = 1;
                                    break;
                                case 2:
                                case 3:
                                case 7:
                                case 11:
                                case '\f':
                                    i5 = 2;
                                    break;
                            }
                        }
                        mainActivity2.m10781(str, i5, true, true);
                    }
                }
            }
        });
    }
}
