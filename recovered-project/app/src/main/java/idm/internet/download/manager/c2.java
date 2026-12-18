package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.text.Html;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.util.Resume;
import com.google.android.flexbox.FlexItem;
import com.turbr00t.idm.R;
import i.d43;
import i.rz0;
import i.zw1;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class c2 extends androidx.recyclerview.widget.m {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final LinkedHashMap f18151 = new LinkedHashMap();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f18152;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18153;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final boolean f18154;

    public c2(MainActivity.a aVar, ArrayList arrayList, boolean z) {
        this.f18153 = aVar;
        this.f18152 = arrayList;
        this.f18154 = z;
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        return this.f18152.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0161, code lost:
    
        if (r6 != r7) goto L67;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.util.SortedMap] */
    @Override // androidx.recyclerview.widget.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        Integer m7881;
        Map<Integer, Float> map;
        MyTextView myTextView;
        CharSequence m4429;
        String str;
        StringBuilder sb;
        String format;
        int i3;
        String format2;
        b2 b2Var = (b2) yVar;
        DownloadInfo downloadInfo = (DownloadInfo) this.f18152.get(i2);
        Object obj = this.f18151.get(downloadInfo.getUUID());
        boolean z = this.f18154;
        MainActivity.a aVar = this.f18153;
        if (obj != null) {
            ProgressView progressView = b2Var.f18078;
            progressView.setNumPart(1);
            progressView.setProgressPercent(0.0f);
            Integer m7880 = d43.m4567(aVar.getActivity()).m7880(null);
            progressView.setBackgroundColor(m7880 != null ? m7880.intValue() : ContextCompat.getColor(aVar.getActivity(), R.color.progressview_selection));
            b2Var.f18079.setImageResource(z ? R.drawable.ic_action_ic_done_dark : R.drawable.ic_action_ic_done_light);
            b2Var.f18077.setEnabled(false);
            b2Var.f18082.setEnabled(false);
        } else {
            ProgressView progressView2 = b2Var.f18078;
            FragmentActivity activity = aVar.getActivity();
            progressView2.getClass();
            Integer m7853 = d43.m4567(activity).m7853(null);
            if (m7853 != null) {
                progressView2.setBackgroundColor(m7853.intValue());
            } else {
                progressView2.setBackgroundResource(0);
            }
            if (downloadInfo.isError()) {
                progressView2.setNumPart(1);
                progressView2.setProgressPercent(1.0f);
                Integer m7887 = d43.m4567(aVar.getActivity()).m7887(null);
                progressView2.setProgressColor(m7887 != null ? m7887.intValue() : -682220);
            } else {
                int threadCount = downloadInfo.getThreadCount();
                if (!downloadInfo.isFinished() ? !(!downloadInfo.isPausedOrStopped() || (m7881 = d43.m4567(aVar.getActivity()).m7881(null)) == null) : (m7881 = d43.m4567(aVar.getActivity()).m7886(null)) != null) {
                    progressView2.f17980 = progressView2.f17979;
                } else {
                    progressView2.setProgressColor(m7881.intValue());
                }
                if (!d43.m4567(aVar.getActivity()).f11007 || downloadInfo.isTorrent()) {
                    progressView2.setNumPart(1);
                } else {
                    progressView2.setNumPart(threadCount);
                }
                if (downloadInfo.isFinished() || downloadInfo.isSeeding()) {
                    progressView2.setNumPart(1);
                    progressView2.setProgressPercent(1.0f);
                } else {
                    if (downloadInfo.isM3u8()) {
                        progressView2.setNumPart(1);
                    } else if (!downloadInfo.isTorrent() && threadCount > 1 && d43.m4567(aVar.getActivity()).f11007) {
                        if (downloadInfo.isAudioVideo()) {
                            Map<Integer, Float> percents = downloadInfo.getPercents();
                            int i4 = MainActivity.f17890;
                            map = percents;
                            if (percents != null) {
                                boolean isEmpty = percents.isEmpty();
                                map = percents;
                                if (!isEmpty) {
                                    TreeMap treeMap = percents instanceof SortedMap ? (SortedMap) percents : new TreeMap(percents);
                                    if (((Integer) treeMap.firstKey()).intValue() == 0) {
                                        int intValue = ((Integer) treeMap.lastKey()).intValue();
                                        int size = treeMap.size() - 1;
                                        map = treeMap;
                                    }
                                    HashMap hashMap = new HashMap(treeMap.size());
                                    Iterator it = treeMap.values().iterator();
                                    while (it.hasNext()) {
                                        hashMap.put(Integer.valueOf(hashMap.size()), (Float) it.next());
                                    }
                                    map = hashMap;
                                }
                            }
                        } else {
                            map = downloadInfo.getPercents();
                        }
                        progressView2.setListPercentThreadDownload(map);
                    }
                    progressView2.setProgressPercent(downloadInfo.getProgressFloat());
                }
            }
            b2Var.f18079.setImageResource(rz0.m9005(downloadInfo.getType(), z, false, false));
            b2Var.f18077.setEnabled(true);
            b2Var.f18082.setEnabled(true);
        }
        Resume resume = downloadInfo.getResume();
        if (d43.m4749(downloadInfo.getName())) {
            myTextView = b2Var.f18081;
            m4429 = d43.m4429(downloadInfo.getNameOrig(), downloadInfo.getNameTitle());
        } else if (downloadInfo.isTorrent() && d43.f4106.get()) {
            myTextView = b2Var.f18081;
            m4429 = downloadInfo.getName();
        } else {
            if (resume == Resume.NO) {
                myTextView = b2Var.f18081;
                sb = new StringBuilder();
                sb.append(downloadInfo.getName());
                sb.append(" (");
                sb.append(aVar.getString(R.string.resume));
                sb.append(": <b><font color='");
                if (z || downloadInfo.isError()) {
                    Integer m7858 = d43.m4567(aVar.getActivity().getApplicationContext()).m7858(null);
                    format2 = m7858 != null ? String.format("#%06X", Integer.valueOf(m7858.intValue() & FlexItem.MAX_SIZE)) : "#FF0000";
                } else {
                    format2 = d43.m4482(aVar.getActivity().getApplicationContext());
                }
                sb.append(format2);
                sb.append("'>");
                i3 = R.string.action_no;
            } else if (resume == Resume.YES) {
                myTextView = b2Var.f18081;
                sb = new StringBuilder();
                sb.append(downloadInfo.getName());
                sb.append(" (");
                sb.append(aVar.getString(R.string.resume));
                sb.append(": <b><font color='");
                if (z || downloadInfo.isError()) {
                    Integer m7884 = d43.m4567(aVar.getActivity().getApplicationContext()).m7884(null);
                    format = m7884 != null ? String.format("#%06X", Integer.valueOf(m7884.intValue() & FlexItem.MAX_SIZE)) : "#006400";
                } else {
                    format = d43.m4481(aVar.getActivity().getApplicationContext());
                }
                sb.append(format);
                sb.append("'>");
                i3 = R.string.action_yes;
            } else {
                myTextView = b2Var.f18081;
                str = downloadInfo.getName() + " (" + aVar.getString(R.string.resume) + ": <b>N/A</b>)";
                m4429 = Html.fromHtml(str);
            }
            sb.append(aVar.getString(i3));
            sb.append("</font></b>)");
            str = sb.toString();
            m4429 = Html.fromHtml(str);
        }
        myTextView.setText(m4429);
        TextView textView = b2Var.f18080;
        TextView textView2 = b2Var.f18075;
        ImageView imageView = b2Var.f18077;
        textView.setText(downloadInfo.getDownloadPerSize(aVar.getActivity()));
        textView2.setText(downloadInfo.getStatusText(aVar.getActivity(), false, false));
        b2Var.f18076.setText(downloadInfo.getEtaText(aVar.getActivity()));
        imageView.setImageResource(downloadInfo.isInProgress() ? z ? R.drawable.ic_action_pause_dark : R.drawable.ic_action_pause_light : z ? R.drawable.ic_action_start_dark : R.drawable.ic_action_start_light);
        boolean shouldShowMenuOption = downloadInfo.shouldShowMenuOption();
        ImageView imageView2 = b2Var.f18082;
        if (shouldShowMenuOption) {
            MyAppCompatActivity.setVisibility(imageView2, 0);
            MyAppCompatActivity.setVisibility(imageView, 8);
        } else {
            MyAppCompatActivity.setVisibility(imageView2, 8);
            MyAppCompatActivity.setVisibility(imageView, 0);
        }
        boolean z2 = downloadInfo.getExpandDetails() != 0 ? downloadInfo.getExpandDetails() == 1 ? true : d43.m4567(aVar.getActivity()).f11275 : false;
        MyTextView myTextView2 = b2Var.f18081;
        if (myTextView2.f17966 == z2) {
            boolean z3 = !z2;
            myTextView2.setSingleLine(z3);
            textView2.setSingleLine(z3);
        }
    }

    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new b2(this, zw1.m10442(viewGroup, R.layout.download_row_new, viewGroup, false));
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ArrayList m10961() {
        LinkedHashMap linkedHashMap = this.f18151;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (DownloadInfo downloadInfo : linkedHashMap.values()) {
            if (!downloadInfo.isTorrent() && !downloadInfo.isFinished() && !downloadInfo.isMergeStateAny(true, true) && !downloadInfo.isBlob() && !downloadInfo.isSecureUri() && !downloadInfo.isDecryptStateAny() && !downloadInfo.isMega() && !downloadInfo.isAudioVideo()) {
                arrayList.add(downloadInfo.clone(true));
            }
        }
        return arrayList;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final TreeMap m10962(boolean z) {
        TreeMap treeMap = z ? new TreeMap(Collections.reverseOrder()) : new TreeMap();
        for (int i2 = 0; i2 < this.f18152.size(); i2++) {
            Iterator it = this.f18151.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    String str = (String) it.next();
                    if (str.equals(m10963(i2).getUUID())) {
                        treeMap.put(Integer.valueOf(i2), str);
                        break;
                    }
                }
            }
        }
        return treeMap;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final DownloadInfo m10963(int i2) {
        return (DownloadInfo) this.f18152.get(i2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10964(DownloadInfo downloadInfo) {
        this.f18152.add(downloadInfo);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final int m10965(FragmentActivity fragmentActivity) {
        int i2 = 0;
        for (DownloadInfo downloadInfo : this.f18151.values()) {
            if (!downloadInfo.isFinished() && !downloadInfo.isBlob() && !downloadInfo.isMergeStateAny(true, true) && !downloadInfo.isTorrent() && !downloadInfo.isDecryptStateAny()) {
                int threadCountUser = downloadInfo.getThreadCountUser() > 0 ? downloadInfo.getThreadCountUser() : downloadInfo.getThreadnum();
                if (threadCountUser > i2) {
                    i2 = threadCountUser;
                }
            }
        }
        return i2 <= 0 ? d43.m4567(fragmentActivity).f11066 : i2;
    }
}
