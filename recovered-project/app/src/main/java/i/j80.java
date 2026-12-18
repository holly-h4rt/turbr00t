package i;

import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import com.aspsine.multithreaddownload.util.DomainPartLimit;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DomainPartLimitActivity;
import idm.internet.download.manager.MyTextView;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class j80 extends ArrayAdapter {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ DomainPartLimitActivity f7635;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j80(DomainPartLimitActivity domainPartLimitActivity, ArrayList arrayList) {
        super(domainPartLimitActivity, 0, arrayList);
        this.f7635 = domainPartLimitActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [i.k80, java.lang.Object] */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        View view2;
        k80 k80Var;
        DomainPartLimit domainPartLimit = (DomainPartLimit) getItem(i2);
        DomainPartLimitActivity domainPartLimitActivity = this.f7635;
        if (view == null) {
            View inflate = domainPartLimitActivity.getLayoutInflater().inflate(R.layout.domain_part_limit_row, (ViewGroup) null, false);
            ?? obj = new Object();
            obj.f8264 = (MyTextView) inflate.findViewById(R.id.serial);
            obj.f8263 = (MyTextView) inflate.findViewById(R.id.domain);
            obj.f8265 = (MyTextView) inflate.findViewById(R.id.limit);
            obj.f8262 = (MyTextView) inflate.findViewById(R.id.use4Subdomain);
            obj.f8261 = (LinearLayout) inflate.findViewById(R.id.moreLayout);
            inflate.setTag(obj);
            k80Var = obj;
            view2 = inflate;
        } else {
            k80Var = (k80) view.getTag();
            view2 = view;
        }
        k80Var.f8264.setText(String.valueOf(i2 + 1));
        k80Var.f8263.setText(domainPartLimit.getDomain());
        k80Var.f8265.setText(Html.fromHtml(domainPartLimitActivity.getString(R.string.number_parts) + " <b>" + domainPartLimit.getNumberOfParts() + "</b>"));
        MyTextView myTextView = k80Var.f8262;
        StringBuilder sb = new StringBuilder();
        sb.append(domainPartLimitActivity.getString(R.string.use_subdomains_aswell));
        sb.append(": <b>");
        sb.append(domainPartLimitActivity.getString(domainPartLimit.isUseForSubDomain() ? R.string.action_yes : R.string.action_no));
        sb.append("</b>");
        myTextView.setText(Html.fromHtml(sb.toString()));
        k80Var.f8261.setOnClickListener(new r60(8, this, domainPartLimit));
        return view2;
    }
}
