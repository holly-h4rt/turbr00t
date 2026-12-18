package i;

import com.aspsine.multithreaddownload.DownloadInfo;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface p80 {
    void onCancel();

    void onDismiss();

    void onFinish(boolean z);

    void showAddDialog(DownloadInfo downloadInfo, List list, String str, boolean z);
}
