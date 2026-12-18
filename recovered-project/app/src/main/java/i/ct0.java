package i;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.aspsine.multithreaddownload.Peer;
import com.aspsine.multithreaddownload.Tracker;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MyTextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ct0 extends androidx.recyclerview.widget.m {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3844 = 2;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f3845;

    public /* synthetic */ ct0() {
    }

    public ct0(et0 et0Var) {
        this.f3845 = et0Var;
    }

    public ct0(List list) {
        this.f3845 = list;
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        List list;
        int i2 = this.f3844;
        Object obj = this.f3845;
        if (i2 == 0) {
            list = ((et0) obj).mAdapterData;
        } else {
            if (i2 != 1) {
                return ((ArrayList) obj).size();
            }
            list = (List) obj;
        }
        return list.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if (r3 == (r0.size() - 1)) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        return -99998;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002c, code lost:
    
        if (r3 == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if (r3 == (r0.size() - 1)) goto L20;
     */
    @Override // androidx.recyclerview.widget.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getItemViewType(int i2) {
        dt0 dt0Var;
        dt0 dt0Var2;
        dt0 dt0Var3;
        List list;
        List list2;
        if (this.f3844 != 0) {
            return super.getItemViewType(i2);
        }
        et0 et0Var = (et0) this.f3845;
        dt0Var = et0Var.mType;
        if (dt0Var == dt0.f4602) {
            if (i2 != 0) {
                list2 = et0Var.mAdapterData;
            }
            return -99999;
        }
        dt0Var2 = et0Var.mType;
        if (dt0Var2 != dt0.f4603) {
            dt0Var3 = et0Var.mType;
            if (dt0Var3 == dt0.f4605) {
                list = et0Var.mAdapterData;
            }
        }
        return et0.access$200(et0Var, i2);
    }

    @Override // androidx.recyclerview.widget.m
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (this.f3844 != 0) {
            super.onAttachedToRecyclerView(recyclerView);
        } else {
            ((et0) this.f3845).onAttachedToRecyclerView(recyclerView);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
    
        if (r0 == i.dt0.f4603) goto L32;
     */
    @Override // androidx.recyclerview.widget.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        dt0 dt0Var;
        dt0 dt0Var2;
        MyTextView myTextView;
        CharSequence progressAndSpeedText;
        int i3 = this.f3844;
        if (i3 == 0) {
            et0 et0Var = (et0) this.f3845;
            if (yVar instanceof ht0) {
                gt0 gt0Var = ((ht0) yVar).f6842;
                dt0Var = et0Var.mType;
                if (dt0Var != dt0.f4602) {
                    dt0Var2 = et0Var.mType;
                }
                i2--;
                et0Var.onBindViewHolder(et0Var, gt0Var, i2);
                return;
            }
            return;
        }
        if (i3 != 1) {
            as2 as2Var = (as2) yVar;
            Tracker tracker = (Tracker) ((ArrayList) this.f3845).get(i2);
            if (tracker.isNonTracker()) {
                MyTextView myTextView2 = as2Var.f2838;
                if (myTextView2.getVisibility() != 8) {
                    myTextView2.setVisibility(8);
                }
                MyTextView myTextView3 = as2Var.f2839;
                if (myTextView3.getVisibility() != 0) {
                    myTextView3.setVisibility(0);
                }
            } else {
                MyTextView myTextView4 = as2Var.f2838;
                if (myTextView4.getVisibility() != 0) {
                    myTextView4.setVisibility(0);
                }
                MyTextView myTextView5 = as2Var.f2839;
                if (myTextView5.getVisibility() != 8) {
                    myTextView5.setVisibility(8);
                }
            }
            as2Var.f2838.setText(tracker.getAnnounceUrl());
            as2Var.f2839.setText(tracker.getAnnounceUrl());
            myTextView = as2Var.f2840;
            progressAndSpeedText = tracker.getStateText(myTextView.getContext());
        } else {
            xr2 xr2Var = (xr2) yVar;
            Peer peer = (Peer) ((List) this.f3845).get(i2);
            xr2Var.f16372.setText(peer.getIp());
            MyTextView myTextView6 = xr2Var.f16374;
            yr2.m10213(d43.m4749(peer.getClient()) ? 8 : 0, myTextView6);
            myTextView6.setText(peer.getClient());
            myTextView = xr2Var.f16373;
            progressAndSpeedText = peer.getProgressAndSpeedText();
        }
        myTextView.setText(progressAndSpeedText);
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.recyclerview.widget.y, i.xr2] */
    /* JADX WARN: Type inference failed for: r2v11, types: [i.as2, androidx.recyclerview.widget.y] */
    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        dt0 dt0Var;
        ht0 ht0Var;
        androidx.recyclerview.widget.y yVar;
        int i3 = this.f3844;
        if (i3 == 0) {
            et0 et0Var = (et0) this.f3845;
            LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
            if (i2 == -99999) {
                yVar = new androidx.recyclerview.widget.y(et0Var.getHeaderView(et0Var, from, viewGroup));
            } else {
                if (i2 != -99998) {
                    gt0 onCreateViewHolder = et0Var.onCreateViewHolder(et0Var, viewGroup, i2);
                    dt0Var = et0Var.mType;
                    ht0Var = gt0.access$300(onCreateViewHolder, dt0Var).mViewHolder;
                    return ht0Var;
                }
                yVar = new androidx.recyclerview.widget.y(et0Var.getFooterView(et0Var, from, viewGroup));
            }
            return yVar;
        }
        if (i3 != 1) {
            View m10442 = zw1.m10442(viewGroup, R.layout.tab_torrent_trackers_row, viewGroup, false);
            ?? yVar2 = new androidx.recyclerview.widget.y(m10442);
            yVar2.f2838 = (MyTextView) m10442.findViewById(R.id.url);
            yVar2.f2839 = (MyTextView) m10442.findViewById(R.id.url1);
            yVar2.f2840 = (MyTextView) m10442.findViewById(R.id.state);
            return yVar2;
        }
        View m104422 = zw1.m10442(viewGroup, R.layout.tab_torrent_peers_row, viewGroup, false);
        ?? yVar3 = new androidx.recyclerview.widget.y(m104422);
        yVar3.f16372 = (MyTextView) m104422.findViewById(R.id.ip);
        yVar3.f16373 = (MyTextView) m104422.findViewById(R.id.progressText);
        MyTextView myTextView = (MyTextView) m104422.findViewById(R.id.client);
        yVar3.f16374 = myTextView;
        myTextView.setTextColor(d43.m4485(myTextView.getContext()));
        return yVar3;
    }

    @Override // androidx.recyclerview.widget.m
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        if (this.f3844 != 0) {
            super.onDetachedFromRecyclerView(recyclerView);
        } else {
            ((et0) this.f3845).onDetachedFromRecyclerView(recyclerView);
        }
    }
}
