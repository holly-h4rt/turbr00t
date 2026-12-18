package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.media3.ui.PlayerControlView;
import com.aspsine.multithreaddownload.WebArchive;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Archive;
import idm.internet.download.manager.ColorSelection;
import idm.internet.download.manager.CustomColor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class k9 extends androidx.recyclerview.widget.m {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8275;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Object f8276;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f8277;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f8278;

    public k9(PlayerControlView playerControlView, String[] strArr, float[] fArr) {
        this.f8275 = 2;
        this.f8277 = playerControlView;
        this.f8276 = strArr;
        this.f8278 = fArr;
    }

    public k9(Archive archive, ArrayList arrayList) {
        this.f8275 = 0;
        this.f8277 = archive;
        this.f8278 = new LinkedHashMap();
        this.f8276 = arrayList;
    }

    public k9(ColorSelection colorSelection, ArrayList arrayList) {
        this.f8275 = 1;
        this.f8277 = colorSelection;
        this.f8276 = new ArrayList(arrayList);
        this.f8278 = arrayList;
    }

    public void clearSelection() {
        Archive archive = (Archive) this.f8277;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f8278;
        if (linkedHashMap.size() > 0) {
            linkedHashMap.clear();
            notifyDataSetChanged();
            Archive.m10477(archive);
        }
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        int i2 = this.f8275;
        Object obj = this.f8276;
        return (i2 == 0 || i2 == 1) ? ((ArrayList) obj).size() : ((String[]) obj).length;
    }

    @Override // androidx.recyclerview.widget.m
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        Integer num;
        int i3 = this.f8275;
        KeyEvent.Callback callback = this.f8277;
        Object obj = this.f8276;
        if (i3 == 0) {
            j9 j9Var = (j9) yVar;
            Archive archive = (Archive) callback;
            WebArchive webArchive = (WebArchive) ((ArrayList) obj).get(i2);
            if (webArchive.getIconBitmap() != null) {
                j9Var.f7637.setImageBitmap(webArchive.getIconBitmap());
            } else {
                j9Var.f7637.setImageResource(R.drawable.ic_webpage);
            }
            j9Var.f7638.setText(d43.m4508(webArchive.getUrl()));
            j9Var.f7640.setText(webArchive.getDisplay());
            MyAppCompatActivity.setVisibility(j9Var.f7639, ((LinkedHashMap) archive.f17560.f8278).size() <= 0 ? 0 : 4);
            boolean containsKey = ((LinkedHashMap) archive.f17560.f8278).containsKey(Integer.valueOf(webArchive.getId()));
            View view = j9Var.itemView;
            if (containsKey) {
                view.setBackgroundResource(archive.isDarkTheme() ? R.color.selection_overlay_dark : R.color.selection_overlay_light);
                return;
            } else {
                view.setBackgroundResource(0);
                return;
            }
        }
        int i4 = 1;
        if (i3 != 1) {
            vv1 vv1Var = (vv1) yVar;
            String[] strArr = (String[]) obj;
            if (i2 < strArr.length) {
                vv1Var.f15451.setText(strArr[i2]);
            }
            View view2 = vv1Var.itemView;
            if (i2 == 0) {
                view2.setSelected(true);
                vv1Var.f15452.setVisibility(0);
            } else {
                view2.setSelected(false);
                vv1Var.f15452.setVisibility(4);
            }
            vv1Var.itemView.setOnClickListener(new bk(i2, i4, this));
            return;
        }
        ms msVar = (ms) yVar;
        CustomColor customColor = (CustomColor) ((ArrayList) obj).get(i2);
        msVar.f9828.setText(customColor.f17601);
        msVar.f9830.setText(customColor.f17603);
        View view3 = msVar.f9829;
        ColorSelection colorSelection = (ColorSelection) callback;
        int i5 = customColor.f17598;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        int m4383 = d43.m4383(colorSelection.getApplicationContext(), 48);
        gradientDrawable.setSize(m4383, m4383);
        gradientDrawable.setColor(i5);
        gradientDrawable.setStroke(1, (Color.alpha(i5) != 0 || (num = colorSelection.f17595) == null ? !d43.m4712(i5, false) : !d43.m4712(num.intValue(), false)) ? -16777216 : -1);
        view3.setBackgroundDrawable(gradientDrawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        j9 j9Var;
        int i3 = this.f8275;
        KeyEvent.Callback callback = this.f8277;
        final int i4 = 0;
        if (i3 != 0) {
            final int i5 = 1;
            if (i3 != 1) {
                return new vv1(LayoutInflater.from(((PlayerControlView) callback).getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
            }
            final ms msVar = new ms(zw1.m10442(viewGroup, R.layout.color_selection_row, viewGroup, false));
            msVar.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: i.js

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ k9 f7968;

                {
                    this.f7968 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = i4;
                    ms msVar2 = msVar;
                    k9 k9Var = this.f7968;
                    if (i6 != 0) {
                        int adapterPosition = msVar2.getAdapterPosition();
                        if (adapterPosition >= 0) {
                            CustomColor customColor = (CustomColor) ((ArrayList) k9Var.f8276).get(adapterPosition);
                            ColorSelection colorSelection = (ColorSelection) k9Var.f8277;
                            int i7 = customColor.f17600;
                            int i8 = ColorSelection.f17589;
                            customColor.f17598 = colorSelection.m10504(i7, true);
                            customColor.f17604 = false;
                            k9Var.notifyItemChanged(adapterPosition);
                            return;
                        }
                        return;
                    }
                    ColorSelection colorSelection2 = (ColorSelection) k9Var.f8277;
                    int adapterPosition2 = msVar2.getAdapterPosition();
                    if (adapterPosition2 >= 0) {
                        CustomColor customColor2 = (CustomColor) ((ArrayList) k9Var.f8276).get(adapterPosition2);
                        as m3822 = bs.m3822();
                        int i9 = customColor2.f17600;
                        m3822.f2822 = i9;
                        m3822.f2823 = i9 != 3;
                        m3822.f2824 = customColor2.f17598;
                        m3822.m3546().show(colorSelection2.getFragmentManager(), "color-picker-dialog");
                        try {
                            EditText editText = colorSelection2.f17592;
                            if (editText != null) {
                                editText.clearFocus();
                                rz0.m9020(colorSelection2.f17592);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
            msVar.f9827.setOnClickListener(new View.OnClickListener(this) { // from class: i.js

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ k9 f7968;

                {
                    this.f7968 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = i5;
                    ms msVar2 = msVar;
                    k9 k9Var = this.f7968;
                    if (i6 != 0) {
                        int adapterPosition = msVar2.getAdapterPosition();
                        if (adapterPosition >= 0) {
                            CustomColor customColor = (CustomColor) ((ArrayList) k9Var.f8276).get(adapterPosition);
                            ColorSelection colorSelection = (ColorSelection) k9Var.f8277;
                            int i7 = customColor.f17600;
                            int i8 = ColorSelection.f17589;
                            customColor.f17598 = colorSelection.m10504(i7, true);
                            customColor.f17604 = false;
                            k9Var.notifyItemChanged(adapterPosition);
                            return;
                        }
                        return;
                    }
                    ColorSelection colorSelection2 = (ColorSelection) k9Var.f8277;
                    int adapterPosition2 = msVar2.getAdapterPosition();
                    if (adapterPosition2 >= 0) {
                        CustomColor customColor2 = (CustomColor) ((ArrayList) k9Var.f8276).get(adapterPosition2);
                        as m3822 = bs.m3822();
                        int i9 = customColor2.f17600;
                        m3822.f2822 = i9;
                        m3822.f2823 = i9 != 3;
                        m3822.f2824 = customColor2.f17598;
                        m3822.m3546().show(colorSelection2.getFragmentManager(), "color-picker-dialog");
                        try {
                            EditText editText = colorSelection2.f17592;
                            if (editText != null) {
                                editText.clearFocus();
                                rz0.m9020(colorSelection2.f17592);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
            j9Var = msVar;
        } else {
            j9Var = new j9(this, ((Archive) callback).getLayoutInflater().inflate(R.layout.archive_row, viewGroup, false));
        }
        return j9Var;
    }

    public void replace(List list) {
        ArrayList arrayList = (ArrayList) this.f8276;
        int size = arrayList.size();
        ArrayList arrayList2 = (ArrayList) this.f8278;
        arrayList2.clear();
        arrayList.clear();
        if (size > 0) {
            notifyItemRangeRemoved(0, size);
        }
        if (list != null) {
            ArrayList arrayList3 = (ArrayList) list;
            if (arrayList3.size() > 0) {
                arrayList2.addAll(list);
                arrayList.addAll(list);
                notifyItemRangeInserted(0, arrayList3.size());
            }
        }
        MyAppCompatActivity.setVisibility(((ColorSelection) this.f8277).f17590, ((ArrayList) list).size() != 0 ? 8 : 0);
    }

    public void search(String str) {
        String str2;
        String str3;
        String str4;
        ColorSelection colorSelection = (ColorSelection) this.f8277;
        ArrayList arrayList = (ArrayList) this.f8278;
        ArrayList arrayList2 = (ArrayList) this.f8276;
        int size = arrayList2.size();
        arrayList2.clear();
        if (size > 0) {
            notifyItemRangeRemoved(0, size);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList2.addAll(arrayList);
        } else {
            Locale locale = colorSelection.getResources().getConfiguration().locale;
            String lowerCase = str.toLowerCase(Locale.ENGLISH);
            String lowerCase2 = str.toLowerCase(locale);
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CustomColor customColor = (CustomColor) it.next();
                String str5 = customColor.f17601;
                if ((str5 != null && str5.toLowerCase(locale).contains(lowerCase2)) || (((str2 = customColor.f17602) != null && str2.toLowerCase(Locale.ENGLISH).contains(lowerCase)) || (((str3 = customColor.f17603) != null && str3.toLowerCase(locale).contains(lowerCase2)) || ((str4 = customColor.f17597) != null && str4.toLowerCase(Locale.ENGLISH).contains(lowerCase))))) {
                    arrayList3.add(customColor);
                }
            }
            arrayList2.addAll(arrayList3);
            arrayList3.clear();
        }
        if (arrayList2.size() > 0) {
            notifyItemRangeInserted(0, arrayList2.size());
        }
        MyAppCompatActivity.setVisibility(colorSelection.f17590, arrayList2.size() != 0 ? 8 : 0);
    }
}
