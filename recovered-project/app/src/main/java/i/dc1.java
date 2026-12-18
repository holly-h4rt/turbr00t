package i;

import acr.browser.lightning.utils.Utils;
import android.app.Activity;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import com.turbr00t.idm.R;
import java.util.TreeMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dc1 implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ vb1 f4345;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f4346;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ec1 f4347;

    public dc1(ec1 ec1Var, vb1 vb1Var, int i2) {
        this.f4347 = ec1Var;
        this.f4345 = vb1Var;
        this.f4346 = i2;
    }

    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        ei1 ei1Var;
        StringBuilder sb;
        ei1 ei1Var2;
        xb1 xb1Var = this.f4347.f4993;
        int itemId = menuItem.getItemId();
        final vb1 vb1Var = this.f4345;
        final int i2 = 1;
        if (itemId == R.id.action_stream_audio) {
            Activity activity = xb1Var.f16182.f5518;
            String m9638 = vb1Var.m9638();
            int m9642 = vb1Var.m9642();
            String str = vb1Var.f15138;
            fc1 fc1Var = xb1Var.f16182;
            String str2 = fc1Var.f5512;
            String str3 = fc1Var.f5507;
            String str4 = fc1Var.f5519;
            TreeMap m4458 = d43.m4458(vb1Var.f15147);
            String string = xb1Var.f16182.f5518.getString(R.string.stream_using);
            xb1Var.f16182.f5518.getString(R.string.err_stream_app_not_found);
            d43.m4515(activity, m9638, m9642, str, str2, str3, str4, m4458, string, true);
            return true;
        }
        if (menuItem.getItemId() != R.id.action_preview_audio) {
            final int i3 = 0;
            if (menuItem.getItemId() == R.id.action_stream) {
                Activity activity2 = xb1Var.f16182.f5518;
                String m9631 = vb1Var.m9631();
                int m96422 = vb1Var.m9642();
                String str5 = vb1Var.f15138;
                fc1 fc1Var2 = xb1Var.f16182;
                String str6 = fc1Var2.f5512;
                String str7 = fc1Var2.f5507;
                String str8 = fc1Var2.f5519;
                TreeMap m44582 = d43.m4458(vb1Var.f15147);
                String string2 = xb1Var.f16182.f5518.getString(R.string.stream_using);
                xb1Var.f16182.f5518.getString(R.string.err_stream_app_not_found);
                d43.m4515(activity2, m9631, m96422, str5, str6, str7, str8, m44582, string2, vb1Var.m9630(false) == 1);
                return true;
            }
            if (menuItem.getItemId() == R.id.action_preview) {
                if (vb1Var.m9630(false) == 3) {
                    String m96312 = vb1Var.m9631();
                    if (!TextUtils.isEmpty(m96312)) {
                        byte[] bArr = (byte[]) xb1Var.f16182.f5501.get(m96312);
                        fc1 fc1Var3 = xb1Var.f16182;
                        if (bArr != null) {
                            Utils.showSubtitlePreView(fc1Var3.f5518, bArr, new ja0(24, this, vb1Var));
                            return true;
                        }
                        new cc1(this, fc1Var3.f5518, m96312, bArr).execute();
                        return true;
                    }
                } else {
                    try {
                        Activity activity3 = xb1Var.f16182.f5518;
                        String m96313 = vb1Var.m9631();
                        fc1 fc1Var4 = xb1Var.f16182;
                        String str9 = fc1Var4.f5512;
                        String str10 = fc1Var4.f5507;
                        String str11 = fc1Var4.f5519;
                        String str12 = vb1Var.f15150;
                        TreeMap m44583 = d43.m4458(vb1Var.f15147);
                        boolean z = vb1Var.m9630(false) == 1;
                        fc1 fc1Var5 = xb1Var.f16182;
                        idm.internet.download.manager.a.m10876(activity3, false, m96313, str9, str10, str11, str12, m44583, z, false, fc1Var5.f5517, fc1Var5.f5503, fc1Var5.f5510);
                        return true;
                    } catch (Throwable th) {
                        th = th;
                        ei1Var = new ei1(xb1Var.f16182.f5518);
                        sb = new StringBuilder();
                    }
                }
            } else {
                if (menuItem.getItemId() == R.id.action_download) {
                    xb1Var.f16182.m5347(vb1Var);
                    return true;
                }
                if (menuItem.getItemId() == R.id.action_delete) {
                    try {
                        int i4 = this.f4346;
                        xb1Var.f16180.remove(i4);
                        xb1Var.notifyItemRemoved(i4);
                        xb1Var.notifyDataSetChanged();
                        return true;
                    } catch (Exception e) {
                        d43.m4315(xb1Var.f16182.f5518, e.getMessage(), 1);
                        return true;
                    }
                }
                if (menuItem.getItemId() == R.id.action_copy_link) {
                    boolean m4371 = d43.m4371(xb1Var.f16182.f5518, vb1Var.m9632(true), false);
                    fc1 fc1Var6 = xb1Var.f16182;
                    if (m4371) {
                        Activity activity4 = fc1Var6.f5518;
                        d43.m4244(activity4, activity4.getString(R.string.download_link_copied), 1);
                        return true;
                    }
                    Activity activity5 = fc1Var6.f5518;
                    d43.m4315(activity5, activity5.getString(R.string.download_link_not_copied), 1);
                    return true;
                }
                if (menuItem.getItemId() == R.id.action_share_link) {
                    d43.m4235(xb1Var.f16182.f5518, vb1Var.m9632(true), null, false);
                    return true;
                }
                if (menuItem.getItemId() == R.id.action_show_link) {
                    View inflate = xb1Var.f16182.f5518.getLayoutInflater().inflate(R.layout.dialog_show_link, (ViewGroup) null);
                    TextView textView = (TextView) inflate.findViewById(R.id.primary);
                    TextView textView2 = (TextView) inflate.findViewById(R.id.secondary);
                    textView.setOnClickListener(new View.OnClickListener(this) { // from class: i.bc1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ dc1 f3163;

                        {
                            this.f3163 = this;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
                        
                            if (r4 != false) goto L9;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:4:0x001c, code lost:
                        
                            if (r4 != false) goto L9;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:5:0x003c, code lost:
                        
                            r3 = r3.f5518;
                            i.d43.m4315(r3, r3.getString(com.turbr00t.idm.R.string.download_link_not_copied), 1);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:6:0x0048, code lost:
                        
                            return;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
                        
                            r3 = r3.f5518;
                            i.d43.m4244(r3, r3.getString(com.turbr00t.idm.R.string.download_link_copied), 1);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
                        
                            return;
                         */
                        @Override // android.view.View.OnClickListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void onClick(View view) {
                            fc1 fc1Var7;
                            int i5 = i3;
                            vb1 vb1Var2 = vb1Var;
                            xb1 xb1Var2 = this.f3163.f4347.f4993;
                            if (i5 != 0) {
                                boolean m43712 = d43.m4371(xb1Var2.f16182.f5518, vb1Var2.m9638(), false);
                                fc1Var7 = xb1Var2.f16182;
                            } else {
                                boolean m43713 = d43.m4371(xb1Var2.f16182.f5518, vb1Var2.m9632(true), false);
                                fc1Var7 = xb1Var2.f16182;
                            }
                        }
                    });
                    textView2.setOnClickListener(new View.OnClickListener(this) { // from class: i.bc1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ dc1 f3163;

                        {
                            this.f3163 = this;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
                        
                            if (r4 != false) goto L9;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:4:0x001c, code lost:
                        
                            if (r4 != false) goto L9;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:5:0x003c, code lost:
                        
                            r3 = r3.f5518;
                            i.d43.m4315(r3, r3.getString(com.turbr00t.idm.R.string.download_link_not_copied), 1);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:6:0x0048, code lost:
                        
                            return;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
                        
                            r3 = r3.f5518;
                            i.d43.m4244(r3, r3.getString(com.turbr00t.idm.R.string.download_link_copied), 1);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
                        
                            return;
                         */
                        @Override // android.view.View.OnClickListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void onClick(View view) {
                            fc1 fc1Var7;
                            int i5 = i2;
                            vb1 vb1Var2 = vb1Var;
                            xb1 xb1Var2 = this.f3163.f4347.f4993;
                            if (i5 != 0) {
                                boolean m43712 = d43.m4371(xb1Var2.f16182.f5518, vb1Var2.m9638(), false);
                                fc1Var7 = xb1Var2.f16182;
                            } else {
                                boolean m43713 = d43.m4371(xb1Var2.f16182.f5518, vb1Var2.m9632(true), false);
                                fc1Var7 = xb1Var2.f16182;
                            }
                        }
                    });
                    if (!vb1Var.f15135 || vb1Var.f15144) {
                        textView.setText(vb1Var.m9632(true));
                    } else {
                        textView.setText(TextUtils.concat(d43.m4327(xb1Var.f16182.f5518.getString(R.string.video)), "\n", vb1Var.m9632(true)));
                        textView2.setText(TextUtils.concat(d43.m4327(xb1Var.f16182.f5518.getString(R.string.audio)), "\n", vb1Var.m9638()));
                        textView2.setVisibility(0);
                    }
                    ei1Var2 = new ei1(xb1Var.f16182.f5518).canceledOnTouchOutside(false).title(R.string.download_link).customView(inflate, false).positiveText(R.string.close).neutralText(R.string.action_download).onNeutral(new hu0(10, this, vb1Var));
                    ei1Var2.show();
                }
            }
            return true;
        }
        try {
            Activity activity6 = xb1Var.f16182.f5518;
            String m96382 = vb1Var.m9638();
            fc1 fc1Var7 = xb1Var.f16182;
            String str13 = fc1Var7.f5512;
            String str14 = fc1Var7.f5507;
            String str15 = fc1Var7.f5519;
            String str16 = vb1Var.f15150;
            TreeMap m44584 = d43.m4458(vb1Var.f15147);
            fc1 fc1Var8 = xb1Var.f16182;
            idm.internet.download.manager.a.m10876(activity6, false, m96382, str13, str14, str15, str16, m44584, true, false, fc1Var8.f5517, fc1Var8.f5503, fc1Var8.f5510);
            return true;
        } catch (Throwable th2) {
            th = th2;
            ei1Var = new ei1(xb1Var.f16182.f5518);
            sb = new StringBuilder();
        }
        sb.append(xb1Var.f16182.f5518.getString(R.string.title_error));
        sb.append("!");
        ei1Var2 = ei1Var.title(sb.toString()).content(th.getMessage()).positiveText(xb1Var.f16182.f5518.getString(R.string.action_ok));
        ei1Var2.show();
        return true;
    }
}
