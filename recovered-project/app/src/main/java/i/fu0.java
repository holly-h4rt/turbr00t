package i;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.HostSource;
import com.rengwuxian.materialedittext.EImageView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.HostsSourceManagement;
import idm.internet.download.manager.userscript.UserScriptWebsiteSource;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fu0 extends androidx.recyclerview.widget.m {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5777;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f5778;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f5779;

    public fu0(Context context, ArrayList arrayList) {
        this.f5777 = 1;
        this.f5779 = context;
        this.f5778 = arrayList;
    }

    public /* synthetic */ fu0(c01 c01Var, ArrayList arrayList, int i2) {
        this.f5777 = i2;
        this.f5779 = c01Var;
        this.f5778 = arrayList;
    }

    public void addAll(Collection collection) {
        if (collection != null) {
            ArrayList arrayList = (ArrayList) collection;
            if (arrayList.size() > 0) {
                ArrayList arrayList2 = this.f5778;
                int size = arrayList2.size();
                arrayList2.addAll(collection);
                notifyItemRangeInserted(size, arrayList.size());
                ((HostsSourceManagement) this.f5779).f17834.setVisibility(8);
            }
        }
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        return this.f5778.size();
    }

    @Override // androidx.recyclerview.widget.m
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        int i3;
        int i4;
        int i5 = this.f5777;
        ArrayList arrayList = this.f5778;
        if (i5 == 0) {
            eu0 eu0Var = (eu0) yVar;
            HostSource hostSource = (HostSource) arrayList.get(i2);
            eu0Var.f5208.setText(hostSource.getUrl());
            eu0Var.f5208.setChecked(hostSource.isSelection());
            return;
        }
        final int i6 = 1;
        if (i5 == 1) {
            pz0 pz0Var = (pz0) yVar;
            qz0 qz0Var = (qz0) arrayList.get(i2);
            pz0Var.f11910.setImageDrawable(qz0Var.f12615);
            pz0Var.f11911.setText(qz0Var.f12613);
            pz0Var.f11913.setText(qz0Var.f12614);
            TextView textView = pz0Var.f11912;
            Context context = (Context) this.f5779;
            textView.setText(context.getString(R.string.file_picker_handler_app_type_x, context.getString(qz0Var.f12612 ? R.string.system : R.string.user)));
            pz0Var.f11909.setOnClickListener(new r60(12, this, qz0Var));
            return;
        }
        final qz2 qz2Var = (qz2) yVar;
        final rz2 rz2Var = (rz2) arrayList.get(i2);
        EImageView eImageView = qz2Var.f12630;
        sz2 sz2Var = (sz2) qz2Var.f12627.f5779;
        EImageView eImageView2 = qz2Var.f12626;
        EImageView eImageView3 = qz2Var.f12628;
        TextView textView2 = qz2Var.f12629;
        String rz2Var2 = rz2Var.toString();
        int i7 = rz2Var.f13252;
        textView2.setText(rz2Var2);
        String str = rz2Var.f13253;
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView3 = qz2Var.f12631;
        if (isEmpty) {
            textView3.setText((CharSequence) null);
            textView3.setVisibility(8);
        } else {
            textView3.setText(str);
            textView3.setVisibility(0);
        }
        if (i7 == 4) {
            i3 = R.drawable.ic_action_browser_light;
            i4 = R.drawable.ic_action_browser_dark;
        } else if (i7 == 3) {
            i3 = R.drawable.ic_action_plus_light;
            i4 = R.drawable.ic_action_plus_dark;
        } else {
            i3 = R.drawable.ic_action_web_light;
            i4 = R.drawable.ic_action_web_dark;
        }
        sz2Var.m9220(eImageView3, sz2Var.m9216(i3, i4));
        qz2Var.itemView.setOnClickListener(new View.OnClickListener() { // from class: i.pz2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                sz2 sz2Var2;
                fd1 fd1Var;
                UserScriptWebsiteSource userScriptWebsiteSource;
                int i8 = r3;
                rz2 rz2Var3 = rz2Var;
                qz2 qz2Var2 = qz2Var;
                if (i8 == 0) {
                    sz2Var2 = (sz2) qz2Var2.f12627.f5779;
                    int i9 = rz2Var3.f13252;
                    if (i9 == 1 || i9 == 2) {
                        sz2Var2.m9214(rz2Var3.f13253);
                        return;
                    }
                    if (i9 != 3) {
                        if (i9 != 4 || (fd1Var = sz2Var2.f13689) == null) {
                            return;
                        }
                        UserScriptListActivity userScriptListActivity = (UserScriptListActivity) fd1Var.f5531;
                        int i10 = UserScriptListActivity.f18279;
                        userScriptListActivity.startActivityForResult(new Intent(userScriptListActivity.getApplicationContext(), (Class<?>) rz0.m8960(userScriptListActivity.getApplicationContext(), false)).putExtra("reordered", true).putExtra("extra_called_from_within_app", true).addFlags(131072), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor);
                        return;
                    }
                    userScriptWebsiteSource = null;
                } else if (i8 != 1) {
                    sz2 sz2Var3 = (sz2) qz2Var2.f12627.f5779;
                    idm.internet.download.manager.a.m10846(sz2Var3.getSheetActivity(), sz2Var3.getString(R.string.q_delete_this_record), new bt1(21, qz2Var2, rz2Var3), true);
                    return;
                } else {
                    sz2Var2 = (sz2) qz2Var2.f12627.f5779;
                    userScriptWebsiteSource = rz2Var3.f13250;
                }
                sz2Var2.m9218(userScriptWebsiteSource);
            }
        });
        final int i8 = 2;
        boolean z = i7 == 2 && rz2Var.f13250 != null;
        eImageView.setVisibility(z ? 0 : 8);
        eImageView2.setVisibility(z ? 0 : 8);
        if (z) {
            eImageView.setOnClickListener(new View.OnClickListener() { // from class: i.pz2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    sz2 sz2Var2;
                    fd1 fd1Var;
                    UserScriptWebsiteSource userScriptWebsiteSource;
                    int i82 = i6;
                    rz2 rz2Var3 = rz2Var;
                    qz2 qz2Var2 = qz2Var;
                    if (i82 == 0) {
                        sz2Var2 = (sz2) qz2Var2.f12627.f5779;
                        int i9 = rz2Var3.f13252;
                        if (i9 == 1 || i9 == 2) {
                            sz2Var2.m9214(rz2Var3.f13253);
                            return;
                        }
                        if (i9 != 3) {
                            if (i9 != 4 || (fd1Var = sz2Var2.f13689) == null) {
                                return;
                            }
                            UserScriptListActivity userScriptListActivity = (UserScriptListActivity) fd1Var.f5531;
                            int i10 = UserScriptListActivity.f18279;
                            userScriptListActivity.startActivityForResult(new Intent(userScriptListActivity.getApplicationContext(), (Class<?>) rz0.m8960(userScriptListActivity.getApplicationContext(), false)).putExtra("reordered", true).putExtra("extra_called_from_within_app", true).addFlags(131072), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor);
                            return;
                        }
                        userScriptWebsiteSource = null;
                    } else if (i82 != 1) {
                        sz2 sz2Var3 = (sz2) qz2Var2.f12627.f5779;
                        idm.internet.download.manager.a.m10846(sz2Var3.getSheetActivity(), sz2Var3.getString(R.string.q_delete_this_record), new bt1(21, qz2Var2, rz2Var3), true);
                        return;
                    } else {
                        sz2Var2 = (sz2) qz2Var2.f12627.f5779;
                        userScriptWebsiteSource = rz2Var3.f13250;
                    }
                    sz2Var2.m9218(userScriptWebsiteSource);
                }
            });
            eImageView2.setOnClickListener(new View.OnClickListener() { // from class: i.pz2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    sz2 sz2Var2;
                    fd1 fd1Var;
                    UserScriptWebsiteSource userScriptWebsiteSource;
                    int i82 = i8;
                    rz2 rz2Var3 = rz2Var;
                    qz2 qz2Var2 = qz2Var;
                    if (i82 == 0) {
                        sz2Var2 = (sz2) qz2Var2.f12627.f5779;
                        int i9 = rz2Var3.f13252;
                        if (i9 == 1 || i9 == 2) {
                            sz2Var2.m9214(rz2Var3.f13253);
                            return;
                        }
                        if (i9 != 3) {
                            if (i9 != 4 || (fd1Var = sz2Var2.f13689) == null) {
                                return;
                            }
                            UserScriptListActivity userScriptListActivity = (UserScriptListActivity) fd1Var.f5531;
                            int i10 = UserScriptListActivity.f18279;
                            userScriptListActivity.startActivityForResult(new Intent(userScriptListActivity.getApplicationContext(), (Class<?>) rz0.m8960(userScriptListActivity.getApplicationContext(), false)).putExtra("reordered", true).putExtra("extra_called_from_within_app", true).addFlags(131072), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor);
                            return;
                        }
                        userScriptWebsiteSource = null;
                    } else if (i82 != 1) {
                        sz2 sz2Var3 = (sz2) qz2Var2.f12627.f5779;
                        idm.internet.download.manager.a.m10846(sz2Var3.getSheetActivity(), sz2Var3.getString(R.string.q_delete_this_record), new bt1(21, qz2Var2, rz2Var3), true);
                        return;
                    } else {
                        sz2Var2 = (sz2) qz2Var2.f12627.f5779;
                        userScriptWebsiteSource = rz2Var3.f13250;
                    }
                    sz2Var2.m9218(userScriptWebsiteSource);
                }
            });
        } else {
            eImageView.setOnClickListener(null);
            eImageView2.setOnClickListener(null);
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [i.eu0, androidx.recyclerview.widget.y, java.lang.Object] */
    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        int i3 = this.f5777;
        Object obj = this.f5779;
        if (i3 != 0) {
            return i3 != 1 ? new qz2(this, ((sz2) obj).getSheetLayoutInflater().inflate(R.layout.row_userscript_website_source, viewGroup, false)) : new pz0(zw1.m10442(viewGroup, R.layout.row_disabled_picker_handler, viewGroup, false));
        }
        View inflate = ((HostsSourceManagement) obj).getLayoutInflater().inflate(R.layout.hosts_source_row, viewGroup, false);
        ?? yVar = new androidx.recyclerview.widget.y(inflate);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.selection);
        yVar.f5208 = checkBox;
        View findViewById = inflate.findViewById(R.id.moreLayout);
        checkBox.setOnClickListener(new r60(10, this, yVar));
        findViewById.setOnClickListener(new du0(this, yVar));
        return yVar;
    }
}
