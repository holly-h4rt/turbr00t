package i;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.TorrentFile;
import com.frostwire.jlibtorrent.Priority;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.MyTextView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ur2 extends androidx.recyclerview.widget.m implements sh1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String f14832;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f14833;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f14834;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final List f14835;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final lr2 f14836;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final List f14837;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final s70 f14838;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ int f14839;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ Object f14840;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public TextView f14841;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final boolean f14842;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public MaterialEditText f14843;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ur2(wr2 wr2Var, List list, MaterialEditText materialEditText, TextView textView, lr2 lr2Var, int i2) {
        this(list, false, materialEditText, textView, lr2Var);
        this.f14839 = i2;
        this.f14840 = wr2Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ur2(List list, MaterialEditText materialEditText, TextView textView, lr2 lr2Var, DownloadInfo downloadInfo) {
        this(list, true, materialEditText, textView, lr2Var);
        this.f14839 = 4;
        this.f14840 = downloadInfo;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [i.s70, java.lang.Object] */
    public ur2(List list, boolean z, MaterialEditText materialEditText, TextView textView, lr2 lr2Var) {
        this.f14832 = "";
        this.f14833 = false;
        this.f14834 = false;
        List arrayList = materialEditText != null ? new ArrayList(list) : list;
        this.f14835 = arrayList;
        ?? obj = new Object();
        obj.f13380 = arrayList;
        this.f14838 = obj;
        this.f14842 = z;
        this.f14843 = materialEditText;
        this.f14841 = textView;
        this.f14837 = materialEditText == null ? null : list;
        this.f14836 = lr2Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m9535(ur2 ur2Var, View view, int i2) {
        String m4572;
        String name;
        String str;
        List list = ur2Var.f14837;
        lr2 lr2Var = ur2Var.f14836;
        List list2 = ur2Var.f14835;
        if (i2 < 0 || i2 >= list2.size()) {
            ur2Var.notifyDataSetChanged();
            return;
        }
        TorrentFile torrentFile = (TorrentFile) list2.get(i2);
        if (torrentFile.getName().equals("../")) {
            if (ur2Var.f14832.contains("/")) {
                String str2 = ur2Var.f14832;
                str = str2.substring(0, str2.lastIndexOf(47));
            } else {
                str = "";
            }
            ur2Var.f14832 = str;
            ur2Var.m9543();
            ur2Var.m9542();
            if (ur2Var.f14832.length() > 0) {
                TorrentFile torrentFile2 = new TorrentFile(-1, "../", "../", 0L, 0L, Priority.NORMAL);
                list2.add(torrentFile2);
                if (list != null) {
                    list.add(torrentFile2);
                }
            }
            ur2Var.addAll(ur2Var.m9538().getTorrent().getFilesListForPath(ur2Var.f14832, lr2Var));
            ur2Var.m9537();
            return;
        }
        Context context = view.getContext();
        try {
            if (ur2Var.f14833 && torrentFile.isDir()) {
                if (ur2Var.f14832.length() > 0) {
                    name = ur2Var.f14832 + "/" + torrentFile.getName();
                } else {
                    name = torrentFile.getName();
                }
                List<TorrentFile> filesListForPath = ur2Var.m9538().getTorrent().getFilesListForPath(name, lr2Var);
                if (filesListForPath.size() > 0) {
                    ur2Var.f14832 = name;
                    ur2Var.m9543();
                    ur2Var.m9542();
                    TorrentFile torrentFile3 = new TorrentFile(-1, "../", "../", 0L, 0L, Priority.NORMAL);
                    list2.add(torrentFile3);
                    if (list != null) {
                        list.add(torrentFile3);
                    }
                    ur2Var.addAll(filesListForPath);
                    ur2Var.m9537();
                    return;
                }
                return;
            }
            if (ur2Var.f14842) {
                boolean z = !torrentFile.isSelected();
                torrentFile.setSelected(z);
                if (ur2Var.f14833) {
                    ur2Var.m9538().getTorrent().selectFiles(ur2Var.f14832, torrentFile, z);
                }
                ur2Var.notifyItemChanged(i2);
                return;
            }
            String str3 = ur2Var.m9538().getDir() + "/" + d43.m4251(torrentFile.getFullpath(), "/");
            if (!torrentFile.isFinished()) {
                if (!ur2Var.m9538().getTorrent().isSequential()) {
                    return;
                }
                lx0 lx0Var = new lx0(str3);
                if (!lx0Var.m7014() || (m4572 = d43.m4572(context, lx0Var.m7017(), lx0Var.f9191.getName(), 0)) == null) {
                    return;
                }
                if (!m4572.contains("audio/") && !m4572.contains("video/")) {
                    return;
                }
            }
            try {
                d43.m4304(context, str3);
            } catch (Throwable th) {
                d43.m4315(context, th.getMessage(), 1);
            }
        } catch (Throwable unused) {
        }
    }

    public final void addAll(Collection collection) {
        this.f14835.addAll(collection);
        List list = this.f14837;
        if (list != null) {
            list.addAll(collection);
        }
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        return this.f14835.size();
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemViewType(int i2) {
        if (((TorrentFile) this.f14835.get(i2)).getName().equals("../")) {
            return 1;
        }
        return super.getItemViewType(i2);
    }

    @Override // i.sh1
    public final boolean isDisablePopup(View view) {
        if (this.f14842 || !m9538().isTorrentFileSelectionLocked()) {
            return false;
        }
        d43.m4315(view.getContext(), view.getContext().getString(R.string.err_pause_torrent), 1);
        return true;
    }

    @Override // androidx.recyclerview.widget.m
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        TorrentFile torrentFile = (TorrentFile) this.f14835.get(i2);
        if (yVar instanceof qr2) {
            qr2 qr2Var = (qr2) yVar;
            ProgressBar progressBar = qr2Var.f12491;
            MyTextView myTextView = qr2Var.f12490;
            MyTextView myTextView2 = qr2Var.f12489;
            MaterialBetterSpinner materialBetterSpinner = qr2Var.f12485;
            myTextView2.setText(torrentFile.getName());
            qr2Var.f12488.setImageResource(rz0.m9005(torrentFile.getType(), d43.m4716(myTextView2.getContext()), torrentFile.isDir(), false));
            if (this.f14842) {
                myTextView.setText(d43.m4674(torrentFile.getSize(), false));
            } else if (torrentFile.isSelected() || !torrentFile.isDir()) {
                myTextView.setText(torrentFile.getProgressText());
                progressBar.setProgress(torrentFile.getProgress());
            } else {
                myTextView.setText(d43.m4674(torrentFile.getSize(), false));
                progressBar.setProgress(0);
            }
            String priorityText = torrentFile.getPriorityText(myTextView2.getContext());
            if (!d43.m4273(priorityText, materialBetterSpinner.getText())) {
                materialBetterSpinner.setSelectedText(priorityText);
            }
            qr2Var.f12486.setChecked(torrentFile.isSelected());
            materialBetterSpinner.setEnabled(torrentFile.isSelected());
            progressBar.setEnabled(torrentFile.isSelected());
            materialBetterSpinner.setClickable(torrentFile.isSelected());
        }
    }

    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        return i2 == 1 ? new or2(this, from.inflate(R.layout.tab_torrent_files_row_up, viewGroup, false)) : new qr2(this, from.inflate(R.layout.tab_torrent_files_row, viewGroup, false));
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final List m9536() {
        HashMap hashMap = d43.O;
        List list = this.f14837;
        return list == null ? this.f14835 : list;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m9537() {
        TextView textView = this.f14841;
        int i2 = this.f14835.size() > 0 ? 8 : 0;
        if (textView != null && textView.getVisibility() != i2) {
            textView.setVisibility(i2);
        }
        notifyDataSetChanged();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        if (r2.m9834() == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        return r2.m9834().f18019;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return r2.f15888;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0021, code lost:
    
        if (r2.m9834() == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x002a, code lost:
    
        if (r2.m9834() == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0033, code lost:
    
        if (r2.m9834() == null) goto L22;
     */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DownloadInfo m9538() {
        wr2 wr2Var;
        int i2 = this.f14839;
        Object obj = this.f14840;
        if (i2 == 0) {
            wr2Var = (wr2) obj;
        } else if (i2 == 1) {
            wr2Var = (wr2) obj;
        } else if (i2 == 2) {
            wr2Var = (wr2) obj;
        } else {
            if (i2 != 3) {
                return (DownloadInfo) obj;
            }
            wr2Var = (wr2) obj;
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean m9539(Context context, boolean z) {
        if (!this.f14842) {
            if (m9538().isTorrentFileSelectionLocked()) {
                d43.m4315(context, context.getString(R.string.err_pause_torrent), 1);
                return false;
            }
            m9538().getTorrent().setKeepUserFileSettings(true);
        }
        this.f14834 = z;
        HashMap hashMap = d43.O;
        List list = this.f14835;
        List list2 = this.f14837;
        List list3 = list2 != null ? list2 : list;
        for (int i2 = 0; i2 < list3.size(); i2++) {
            ((TorrentFile) list3.get(i2)).setSelected(z);
        }
        if (this.f14833) {
            m9538().getTorrent().selectAllFiles(z);
            m9543();
            m9542();
            if (this.f14832.length() > 0) {
                TorrentFile torrentFile = new TorrentFile(-1, "../", "../", 0L, 0L, Priority.NORMAL);
                list.add(torrentFile);
                if (list2 != null) {
                    list2.add(torrentFile);
                }
            }
            addAll(m9538().getTorrent().getFilesListForPath(this.f14832, this.f14836));
        } else if (list2 != null && list2.size() != list.size()) {
            m9542();
            m9544(null);
            return true;
        }
        m9537();
        return true;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m9540(Activity activity, DialogInterface dialogInterface, boolean z) {
        if ((activity instanceof c01) || (dialogInterface instanceof c01)) {
            Object obj = activity;
            if (dialogInterface instanceof c01) {
                obj = dialogInterface;
            }
            new mr2(this, (c01) obj, z).execute();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v27, types: [i.w60, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [i.v60, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v39, types: [i.w60, java.lang.Object] */
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m9541() {
        s70 s70Var;
        int i2;
        int i3;
        ArrayList arrayList;
        int i4;
        int i5;
        int i6;
        w60 w60Var;
        int i7;
        w60 w60Var2;
        w60 w60Var3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        s70 s70Var2 = this.f14838;
        int size = s70Var2.f13380.size();
        int size2 = s70Var2.f13380.size();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ?? obj = new Object();
        int i16 = 0;
        obj.f15026 = 0;
        obj.f15025 = size;
        obj.f15027 = 0;
        obj.f15024 = size2;
        arrayList3.add(obj);
        int i17 = size + size2;
        int i18 = 1;
        int i19 = 2;
        int i20 = (((i17 + 1) / 2) << 1) + 1;
        int[] iArr = new int[i20];
        int i21 = i20 / 2;
        int[] iArr2 = new int[i20];
        ArrayList arrayList4 = new ArrayList();
        while (!arrayList3.isEmpty()) {
            v60 v60Var = (v60) arrayList3.remove(arrayList3.size() - i18);
            if (v60Var.m9613() >= i18 && v60Var.m9614() >= i18) {
                int m9614 = ((v60Var.m9614() + v60Var.m9613()) + i18) / i19;
                int i22 = i18 + i21;
                iArr[i22] = v60Var.f15026;
                iArr2[i22] = v60Var.f15025;
                int i23 = i16;
                while (i23 < m9614) {
                    int i24 = Math.abs(v60Var.m9613() - v60Var.m9614()) % i19 == i18 ? i18 : i16;
                    int m9613 = v60Var.m9613() - v60Var.m9614();
                    int i25 = -i23;
                    i5 = i19;
                    int i26 = i25;
                    while (true) {
                        if (i26 > i23) {
                            i6 = i21;
                            i7 = m9614;
                            w60Var2 = null;
                            break;
                        }
                        if (i26 == i25 || (i26 != i23 && iArr[i26 + 1 + i21] > iArr[(i26 - 1) + i21])) {
                            i12 = iArr[i26 + 1 + i21];
                            i13 = i12;
                        } else {
                            i12 = iArr[(i26 - 1) + i21];
                            i13 = i12 + 1;
                        }
                        int i27 = i26;
                        int i28 = ((i13 - v60Var.f15026) + v60Var.f15027) - i27;
                        if (i23 == 0 || i13 != i12) {
                            i14 = i28;
                        } else {
                            i14 = i28;
                            i28--;
                        }
                        int i29 = i21;
                        int i30 = i13;
                        int i31 = i14;
                        i6 = i29;
                        i7 = m9614;
                        while (i30 < v60Var.f15025 && i31 < v60Var.f15024 && i30 == i31) {
                            i30++;
                            i31++;
                        }
                        iArr[i27 + i6] = i30;
                        if (i24 != 0) {
                            int i32 = m9613 - i27;
                            i15 = i24;
                            if (i32 >= i25 + 1 && i32 <= i23 - 1 && iArr2[i32 + i6] <= i30) {
                                ?? obj2 = new Object();
                                obj2.f15580 = i12;
                                obj2.f15579 = i28;
                                obj2.f15581 = i30;
                                obj2.f15578 = i31;
                                obj2.f15577 = false;
                                w60Var2 = obj2;
                                break;
                            }
                        } else {
                            i15 = i24;
                        }
                        i26 = i27 + 2;
                        i21 = i6;
                        m9614 = i7;
                        i24 = i15;
                    }
                    if (w60Var2 != null) {
                        w60Var = w60Var2;
                        break;
                    }
                    boolean z = (v60Var.m9613() - v60Var.m9614()) % 2 == 0;
                    int m96132 = v60Var.m9613() - v60Var.m9614();
                    int i33 = i25;
                    while (true) {
                        if (i33 > i23) {
                            w60Var3 = null;
                            break;
                        }
                        if (i33 == i25 || (i33 != i23 && iArr2[i33 + 1 + i6] < iArr2[(i33 - 1) + i6])) {
                            i8 = iArr2[i33 + 1 + i6];
                            i9 = i8;
                        } else {
                            i8 = iArr2[(i33 - 1) + i6];
                            i9 = i8 - 1;
                        }
                        boolean z2 = z;
                        int i34 = v60Var.f15024 - ((v60Var.f15025 - i9) - i33);
                        int i35 = (i23 == 0 || i9 != i8) ? i34 : i34 + 1;
                        int i36 = m96132;
                        while (i9 > v60Var.f15026 && i34 > v60Var.f15027) {
                            int i37 = i9 - 1;
                            i10 = i33;
                            int i38 = i34 - 1;
                            if (i37 != i38) {
                                break;
                            }
                            i9 = i37;
                            i34 = i38;
                            i33 = i10;
                        }
                        i10 = i33;
                        iArr2[i10 + i6] = i9;
                        if (z2 && (i11 = i36 - i10) >= i25 && i11 <= i23 && iArr[i11 + i6] >= i9) {
                            ?? obj3 = new Object();
                            obj3.f15580 = i9;
                            obj3.f15579 = i34;
                            obj3.f15581 = i8;
                            obj3.f15578 = i35;
                            obj3.f15577 = true;
                            w60Var3 = obj3;
                            break;
                        }
                        i33 = i10 + 2;
                        z = z2;
                        m96132 = i36;
                    }
                    if (w60Var3 != null) {
                        w60Var = w60Var3;
                        break;
                    }
                    i23++;
                    i19 = i5;
                    i21 = i6;
                    m9614 = i7;
                    i18 = 1;
                    i16 = 0;
                }
            }
            i5 = i19;
            i6 = i21;
            w60Var = null;
            if (w60Var != null) {
                if (w60Var.m9774() > 0) {
                    int i39 = w60Var.f15578;
                    int i40 = w60Var.f15579;
                    int i41 = i39 - i40;
                    int i42 = w60Var.f15581;
                    int i43 = w60Var.f15580;
                    int i44 = i42 - i43;
                    arrayList2.add(i41 != i44 ? w60Var.f15577 ? new s60(i43, i40, w60Var.m9774()) : i41 > i44 ? new s60(i43, i40 + 1, w60Var.m9774()) : new s60(i43 + 1, i40, w60Var.m9774()) : new s60(i43, i40, i44));
                }
                v60 obj4 = arrayList4.isEmpty() ? new Object() : (v60) arrayList4.remove(arrayList4.size() - 1);
                obj4.f15026 = v60Var.f15026;
                obj4.f15027 = v60Var.f15027;
                obj4.f15025 = w60Var.f15580;
                obj4.f15024 = w60Var.f15579;
                arrayList3.add(obj4);
                v60Var.f15025 = v60Var.f15025;
                v60Var.f15024 = v60Var.f15024;
                v60Var.f15026 = w60Var.f15581;
                v60Var.f15027 = w60Var.f15578;
                arrayList3.add(v60Var);
            } else {
                arrayList4.add(v60Var);
            }
            i19 = i5;
            i21 = i6;
            i18 = 1;
            i16 = 0;
        }
        int i45 = i19;
        Collections.sort(arrayList2, b23.f2967);
        t60 t60Var = new t60(s70Var2, arrayList2, iArr, iArr2);
        vg vgVar = new vg(new mz(this, 3));
        ArrayDeque arrayDeque = new ArrayDeque();
        int size3 = arrayList2.size() - 1;
        int i46 = t60Var.f13836;
        int i47 = t60Var.f13833;
        int i48 = i46;
        while (size3 >= 0) {
            s60 s60Var = (s60) arrayList2.get(size3);
            int i49 = s60Var.f13369;
            int i50 = s60Var.f13370;
            int i51 = i49 + i50;
            int i52 = s60Var.f13368;
            int i53 = i52 + i50;
            while (true) {
                s70Var = t60Var.f13834;
                if (i48 <= i51) {
                    break;
                }
                int i54 = i48 - 1;
                int i55 = iArr[i54];
                if ((i55 & 12) != 0) {
                    int i56 = i55 >> 4;
                    i3 = size3;
                    arrayList = arrayList2;
                    u60 m9234 = t60.m9234(arrayDeque, i56, false);
                    if (m9234 != null) {
                        int i57 = (i46 - m9234.f14467) - 1;
                        vgVar.m9697(i54, i57);
                        if ((i55 & 4) != 0) {
                            vgVar.m9695(i57, 1, s70Var.f13380.get(i56));
                        }
                    } else {
                        arrayDeque.add(new u60(i54, (i46 - i54) - 1, true));
                    }
                } else {
                    i3 = size3;
                    arrayList = arrayList2;
                    if (vgVar.f15239 != i45 || (i4 = vgVar.f15241) < i54 || i4 > i48) {
                        vgVar.m9696();
                        vgVar.f15241 = i54;
                        vgVar.f15238 = 1;
                        vgVar.f15239 = 2;
                    } else {
                        vgVar.f15238++;
                        vgVar.f15241 = i54;
                    }
                    i46--;
                }
                size3 = i3;
                i48 = i54;
                arrayList2 = arrayList;
                i45 = 2;
            }
            int i58 = size3;
            ArrayList arrayList5 = arrayList2;
            while (i47 > i53) {
                i47--;
                int i59 = t60Var.f13835[i47];
                if ((i59 & 12) != 0) {
                    u60 m92342 = t60.m9234(arrayDeque, i59 >> 4, true);
                    if (m92342 == null) {
                        arrayDeque.add(new u60(i47, i46 - i48, false));
                    } else {
                        vgVar.m9697((i46 - m92342.f14467) - 1, i48);
                        if ((i59 & 4) != 0) {
                            vgVar.m9695(i48, 1, s70Var.f13380.get(i47));
                        }
                    }
                } else {
                    if (vgVar.f15239 == 1 && i48 >= (i2 = vgVar.f15241)) {
                        int i60 = vgVar.f15238;
                        if (i48 <= i2 + i60) {
                            vgVar.f15238 = i60 + 1;
                            vgVar.f15241 = Math.min(i48, i2);
                            i46++;
                        }
                    }
                    vgVar.m9696();
                    vgVar.f15241 = i48;
                    vgVar.f15238 = 1;
                    vgVar.f15239 = 1;
                    i46++;
                }
            }
            int i61 = i52;
            int i62 = i49;
            for (int i63 = 0; i63 < i50; i63++) {
                if ((iArr[i62] & 15) == 2) {
                    vgVar.m9695(i62, 1, s70Var.f13380.get(i61));
                }
                i62++;
                i61++;
            }
            size3 = i58 - 1;
            i47 = i52;
            i48 = i49;
            i45 = 2;
            arrayList2 = arrayList5;
        }
        vgVar.m9696();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m9542() {
        MaterialEditText materialEditText = this.f14843;
        if (materialEditText != null) {
            materialEditText.setTextProgrammatically(null);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9543() {
        List list = this.f14835;
        int size = list.size();
        list.clear();
        List list2 = this.f14837;
        if (list2 != null) {
            list2.clear();
        }
        if (size > 0) {
            notifyItemRangeRemoved(0, size);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m9544(String str) {
        List<TorrentFile> list = this.f14837;
        if (list != null) {
            List list2 = this.f14835;
            int size = list2.size();
            list2.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (TextUtils.isEmpty(str)) {
                list2.addAll(list);
            } else {
                String lowerCase = str.toLowerCase(this.f14843.getResources().getConfiguration().locale);
                for (TorrentFile torrentFile : list) {
                    if (torrentFile.getName() != null && torrentFile.getName().toLowerCase(this.f14843.getResources().getConfiguration().locale).contains(lowerCase)) {
                        list2.add(torrentFile);
                    }
                }
            }
            m9537();
        }
    }
}
