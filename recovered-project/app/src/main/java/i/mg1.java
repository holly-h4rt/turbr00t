package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.content.Context;
import android.content.res.Resources;
import android.text.Html;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.util.Credential;
import com.aspsine.multithreaddownload.util.WebsiteLimit;
import com.codetroopers.betterpickers.calendardatepicker.TextViewWithCircularIndicator;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.MyTextView;
import idm.internet.download.manager.SavedPasswords;
import idm.internet.download.manager.WebsiteDownloadLimit;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mg1 extends ArrayAdapter {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9624;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f9625;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mg1(MyAppCompatActivity myAppCompatActivity, ArrayList arrayList, int i2) {
        super(myAppCompatActivity, 0, arrayList);
        this.f9624 = i2;
        this.f9625 = myAppCompatActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg1(ke3 ke3Var, Context context, ArrayList arrayList) {
        super(context, R.layout.calendar_year_label_text_view, arrayList);
        this.f9624 = 3;
        this.f9625 = ke3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg1(MainActivity mainActivity, Context context, ArrayList arrayList) {
        super(context, 0, arrayList);
        this.f9624 = 0;
        this.f9625 = mainActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [i.qa3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [i.db2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6, types: [i.ug1, java.lang.Object] */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        View view2;
        ug1 ug1Var;
        Resources resources;
        int i3;
        View view3;
        db2 db2Var;
        LinearLayout linearLayout;
        View.OnClickListener cb2Var;
        View view4;
        View view5;
        qa3 qa3Var;
        int i4 = this.f9624;
        KeyEvent.Callback callback = this.f9625;
        if (i4 == 0) {
            MainActivity mainActivity = (MainActivity) callback;
            lg1 lg1Var = (lg1) getItem(i2);
            if (view == null) {
                View inflate = mainActivity.getLayoutInflater().inflate(R.layout.torrent_picker_row, (ViewGroup) null, false);
                ?? obj = new Object();
                obj.f14679 = (MyTextView) inflate.findViewById(R.id.folderName);
                obj.f14678 = (ImageView) inflate.findViewById(R.id.folderIcon);
                CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.selection);
                obj.f14680 = checkBox;
                checkBox.setClickable(false);
                inflate.setTag(obj);
                ug1Var = obj;
                view2 = inflate;
            } else {
                ug1Var = (ug1) view.getTag();
                view2 = view;
            }
            MyTextView myTextView = ug1Var.f14679;
            String str = lg1Var.f8974;
            boolean z = lg1Var.f8975;
            myTextView.setText(str);
            CheckBox checkBox2 = ug1Var.f14680;
            if (z) {
                checkBox2.setVisibility(0);
            } else {
                checkBox2.setVisibility(8);
            }
            ug1Var.f14680.setChecked(lg1Var.f8972);
            boolean isDarkTheme = mainActivity.isDarkTheme();
            boolean equals = lg1Var.f8974.equals("../");
            ImageView imageView = ug1Var.f14678;
            if (isDarkTheme) {
                if (equals) {
                    resources = mainActivity.getResources();
                    i3 = R.drawable.folder_up_dark;
                } else {
                    resources = mainActivity.getResources();
                    i3 = z ? R.drawable.torrent_file_dark : R.drawable.folder_dark;
                }
            } else if (equals) {
                resources = mainActivity.getResources();
                i3 = R.drawable.folder_up_light;
            } else {
                resources = mainActivity.getResources();
                i3 = z ? R.drawable.torrent_file_light : R.drawable.folder_light;
            }
            imageView.setImageDrawable(resources.getDrawable(i3));
            return view2;
        }
        if (i4 == 1) {
            SavedPasswords savedPasswords = (SavedPasswords) callback;
            Credential credential = (Credential) getItem(i2);
            if (view == null) {
                View inflate2 = savedPasswords.getLayoutInflater().inflate(R.layout.password_row, (ViewGroup) null, false);
                ?? obj2 = new Object();
                obj2.f4325 = (MyTextView) inflate2.findViewById(R.id.serial);
                obj2.f4324 = (MyTextView) inflate2.findViewById(R.id.domain);
                obj2.f4326 = (MyTextView) inflate2.findViewById(R.id.username);
                obj2.f4323 = (MyTextView) inflate2.findViewById(R.id.password);
                obj2.f4322 = (LinearLayout) inflate2.findViewById(R.id.moreLayout);
                obj2.f4321 = (MyTextView) inflate2.findViewById(R.id.note);
                inflate2.setTag(obj2);
                db2Var = obj2;
                view3 = inflate2;
            } else {
                db2Var = (db2) view.getTag();
                view3 = view;
            }
            db2Var.f4325.setText(String.valueOf(i2 + 1));
            db2Var.f4324.setText(credential.getDomain());
            db2Var.f4326.setText(Html.fromHtml(savedPasswords.getString(R.string.hint_username) + ": <b>" + credential.getUsername() + "</b>"));
            db2Var.f4323.setText(Html.fromHtml(savedPasswords.getString(R.string.hint_password) + ": <b>" + credential.getPasswordMasked() + "</b>"));
            db2Var.f4321.setVisibility(credential.isUse4SubDomain() ? 0 : 8);
            linearLayout = db2Var.f4322;
            cb2Var = new cb2(this, credential);
            view4 = view3;
        } else {
            if (i4 != 2) {
                TextViewWithCircularIndicator textViewWithCircularIndicator = (TextViewWithCircularIndicator) super.getView(i2, view, viewGroup);
                textViewWithCircularIndicator.requestLayout();
                ke3 ke3Var = (ke3) callback;
                int intValue = Integer.valueOf(textViewWithCircularIndicator.getText().toString()).intValue();
                textViewWithCircularIndicator.setBackgroundColor(ke3Var.f8386);
                textViewWithCircularIndicator.setCircleColor(ke3Var.f8381);
                textViewWithCircularIndicator.setTextColor(ke3Var.f8380);
                boolean z2 = ke3Var.f8382.m9725().f1820 == intValue;
                textViewWithCircularIndicator.f1829 = z2;
                if (!z2) {
                    return textViewWithCircularIndicator;
                }
                ke3Var.f8379 = textViewWithCircularIndicator;
                return textViewWithCircularIndicator;
            }
            WebsiteDownloadLimit websiteDownloadLimit = (WebsiteDownloadLimit) callback;
            WebsiteLimit websiteLimit = (WebsiteLimit) getItem(i2);
            if (view == null) {
                View inflate3 = websiteDownloadLimit.getLayoutInflater().inflate(R.layout.website_limit_row, (ViewGroup) null, false);
                ?? obj3 = new Object();
                obj3.f12157 = (MyTextView) inflate3.findViewById(R.id.serial);
                obj3.f12156 = (MyTextView) inflate3.findViewById(R.id.domain);
                obj3.f12158 = (MyTextView) inflate3.findViewById(R.id.limit);
                obj3.f12155 = (MyTextView) inflate3.findViewById(R.id.download_link);
                obj3.f12153 = (MyTextView) inflate3.findViewById(R.id.referer_link);
                obj3.f12154 = (LinearLayout) inflate3.findViewById(R.id.moreLayout);
                inflate3.setTag(obj3);
                qa3Var = obj3;
                view5 = inflate3;
            } else {
                qa3Var = (qa3) view.getTag();
                view5 = view;
            }
            qa3Var.f12157.setText(String.valueOf(i2 + 1));
            qa3Var.f12156.setText(websiteLimit.getDomain());
            qa3Var.f12158.setText(Html.fromHtml(websiteDownloadLimit.getString(R.string.concurrent_download_limit) + ": <b>" + websiteLimit.getLimit() + "</b>"));
            MyTextView myTextView2 = qa3Var.f12155;
            StringBuilder sb = new StringBuilder();
            sb.append(websiteDownloadLimit.getString(R.string.download_link));
            sb.append(": <b>");
            sb.append(websiteLimit.isDownloadLink() ? websiteDownloadLimit.getString(R.string.action_yes) : websiteDownloadLimit.getString(R.string.action_no));
            sb.append("</b>");
            myTextView2.setText(Html.fromHtml(sb.toString()));
            MyTextView myTextView3 = qa3Var.f12153;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(websiteDownloadLimit.getString(R.string.download_page));
            sb2.append(": <b>");
            sb2.append(websiteLimit.isRefererLink() ? websiteDownloadLimit.getString(R.string.action_yes) : websiteDownloadLimit.getString(R.string.action_no));
            sb2.append("</b>");
            myTextView3.setText(Html.fromHtml(sb2.toString()));
            linearLayout = qa3Var.f12154;
            cb2Var = new sa3(this, websiteLimit);
            view4 = view5;
        }
        View view6 = view4;
        linearLayout.setOnClickListener(cb2Var);
        return view6;
    }
}
