package i;

import acr.browser.lightning.utils.RemoteFile;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Comparator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i6 implements Comparator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7035;

    public /* synthetic */ i6(int i2) {
        this.f7035 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x016f, code lost:
    
        if (r11 != false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01e3, code lost:
    
        if (i.y21.m10004(r4, r5) < 0) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x01f3, code lost:
    
        if (r11 < r12) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r13.f12506 == 3) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002d, code lost:
    
        if (r13.f12506 != 3) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0090, code lost:
    
        if (r11 == null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009a, code lost:
    
        if (r11 != false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fe, code lost:
    
        if (r12.isHasNoAudio() != false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0123, code lost:
    
        if (r5 > 10485760) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0133, code lost:
    
        if (r3 > 10485760) goto L128;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0005. Please report as an issue. */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int i2;
        int i3;
        double m9640;
        long m96402;
        double d;
        double d2;
        Comparable comparable;
        Comparable comparable2;
        boolean z = false;
        switch (this.f7035) {
            case 0:
                i2 = ((int[]) obj)[0];
                i3 = ((int[]) obj2)[0];
                return i2 - i3;
            case 1:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                int min = Math.min(str.length(), str2.length());
                for (int i4 = 4; i4 < min; i4++) {
                    char charAt = str.charAt(i4);
                    char charAt2 = str2.charAt(i4);
                    if (charAt != charAt2) {
                        break;
                    }
                }
                int length = str.length();
                int length2 = str2.length();
                if (length == length2) {
                    return 0;
                }
                break;
            case 2:
                i2 = ((qr) obj2).m8691();
                i3 = ((qr) obj).m8691();
                return i2 - i3;
            case 3:
                u53 u53Var = i63.f7043;
                float m10327 = z53.m10327((View) obj);
                float m103272 = z53.m10327((View) obj2);
                if (m10327 <= m103272) {
                    if (m10327 >= m103272) {
                        return 0;
                    }
                    return 1;
                }
                return -1;
            case 4:
                vb1 vb1Var = (vb1) obj;
                vb1 vb1Var2 = (vb1) obj2;
                if (vb1Var == null || vb1Var2 == null) {
                    return 0;
                }
                if (vb1Var.m9630(false) != 2 || vb1Var2.m9630(false) != 2) {
                    if (vb1Var2.m9630(false) != 2) {
                        if (vb1Var.m9630(false) != 2) {
                            m9640 = vb1Var2.m9640();
                            m96402 = vb1Var.m9640();
                            return Double.compare(m9640, m96402);
                        }
                        return -1;
                    }
                    return 1;
                }
                boolean z2 = vb1Var.f15127;
                if (z2 == vb1Var2.f15127) {
                    m96402 = vb1Var.m9640();
                    m9640 = vb1Var2.m9640();
                    return Double.compare(m9640, m96402);
                }
                break;
            case 5:
                RemoteFile remoteFile = (RemoteFile) obj;
                RemoteFile remoteFile2 = (RemoteFile) obj2;
                if (remoteFile == null || remoteFile2 == null) {
                    return 0;
                }
                if (remoteFile.getOrder() == remoteFile2.getOrder()) {
                    if (!remoteFile.isVideo() || !remoteFile2.isVideo()) {
                        if (!remoteFile2.isVideo()) {
                            if (!remoteFile.isVideo()) {
                                m9640 = remoteFile2.getLengthOrApproxLength();
                                m96402 = remoteFile.getLengthOrApproxLength();
                                return Double.compare(m9640, m96402);
                            }
                            return -1;
                        }
                        return 1;
                    }
                    if (remoteFile.isM3u8() && remoteFile2.isM3u8()) {
                        z = true;
                    }
                    if (z && remoteFile.isHasNoAudio() != remoteFile2.isHasNoAudio()) {
                        break;
                    } else {
                        long lengthOrApproxLength = remoteFile.getLengthOrApproxLength();
                        long lengthOrApproxLength2 = remoteFile2.getLengthOrApproxLength();
                        if ((lengthOrApproxLength <= 0 || lengthOrApproxLength2 <= 0) && !z) {
                            if (remoteFile.isM3u8()) {
                                if (lengthOrApproxLength <= 0) {
                                    break;
                                }
                                return -1;
                            }
                            if (remoteFile2.isM3u8()) {
                                if (lengthOrApproxLength2 <= 0) {
                                    break;
                                }
                                return 1;
                            }
                        }
                        d = lengthOrApproxLength2;
                        d2 = lengthOrApproxLength;
                    }
                } else {
                    d = remoteFile.getOrder();
                    d2 = remoteFile2.getOrder();
                }
                return Double.compare(d, d2);
            case 6:
                i2 = ((s60) obj).f13369;
                i3 = ((s60) obj2).f13369;
                return i2 - i3;
            case 7:
                yq0 yq0Var = (yq0) obj;
                yq0 yq0Var2 = (yq0) obj2;
                RecyclerView recyclerView = yq0Var.f16919;
                if ((recyclerView == null) == (yq0Var2.f16919 == null)) {
                    boolean z3 = yq0Var.f16921;
                    if (z3 == yq0Var2.f16921) {
                        int i5 = yq0Var2.f16920 - yq0Var.f16920;
                        if (i5 == 0 && (i5 = yq0Var.f16922 - yq0Var2.f16922) == 0) {
                            return 0;
                        }
                        return i5;
                    }
                }
                break;
            case 8:
                return Integer.compare(((c71) obj).f3593, ((c71) obj2).f3593);
            case 9:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 10:
                i2 = ((eg2) obj).f5034;
                i3 = ((eg2) obj2).f5034;
                return i2 - i3;
            case 11:
            case 12:
                comparable = (Integer) ((Map.Entry) obj).getKey();
                comparable2 = (Integer) ((Map.Entry) obj2).getKey();
                return gi.m5584(comparable, comparable2);
            case 13:
                comparable = ((nl2) obj).f10298;
                comparable2 = ((nl2) obj2).f10298;
                return gi.m5584(comparable, comparable2);
            case 14:
                comparable = ((pl2) obj).f11741;
                comparable2 = ((pl2) obj2).f11741;
                return gi.m5584(comparable, comparable2);
            case 15:
                qt0 qt0Var = (qt0) obj;
                qt0 qt0Var2 = (qt0) obj2;
                int i6 = qt0Var.f12506;
                long j = qt0Var.f12505;
                if (i6 == 3) {
                    break;
                } else {
                    break;
                }
                d = j;
                d2 = qt0Var2.f12505;
                return Double.compare(d, d2);
            case 16:
                i2 = ((g73) obj).f5991;
                i3 = ((g73) obj2).f5991;
                return i2 - i3;
            default:
                comparable = ((me3) obj).f9593;
                comparable2 = ((me3) obj2).f9593;
                return gi.m5584(comparable, comparable2);
        }
    }
}
