package i;

import com.dropbox.core.util.IOUtil;
import com.dropbox.core.util.ProgressOutputStream;
import com.dropbox.core.v2.DbxClientV2;
import com.dropbox.core.v2.files.FileMetadata;
import com.dropbox.core.v2.files.UploadUploader;
import com.dropbox.core.v2.files.WriteMode;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final /* synthetic */ class bd0 implements ed0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ String f3166;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ long f3167;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ aj0 f3168;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3169 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ fd0 f3170;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ lx0 f3171;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f3172;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ je f3173;

    public /* synthetic */ bd0(fd0 fd0Var, String str, ArrayList arrayList, td tdVar, lx0 lx0Var, long j, je jeVar) {
        this.f3170 = fd0Var;
        this.f3166 = str;
        this.f3172 = arrayList;
        this.f3168 = tdVar;
        this.f3171 = lx0Var;
        this.f3167 = j;
        this.f3173 = jeVar;
    }

    public /* synthetic */ bd0(fd0 fd0Var, ArrayList arrayList, ue ueVar, lx0 lx0Var, String str, je jeVar, long j) {
        this.f3170 = fd0Var;
        this.f3172 = arrayList;
        this.f3168 = ueVar;
        this.f3171 = lx0Var;
        this.f3166 = str;
        this.f3173 = jeVar;
        this.f3167 = j;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [com.dropbox.core.DbxUploader, com.dropbox.core.v2.files.UploadUploader] */
    @Override // i.ed0
    public final Object execute() {
        int i2 = this.f3169;
        String str = this.f3166;
        lx0 lx0Var = this.f3171;
        aj0 aj0Var = this.f3168;
        ArrayList arrayList = this.f3172;
        fd0 fd0Var = this.f3170;
        if (i2 != 0) {
            ue ueVar = (ue) aj0Var;
            je jeVar = this.f3173;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                d43.m4387((OutputStream) it.next());
            }
            arrayList.clear();
            ueVar.m3507();
            FileOutputStream m7025 = lx0Var.m7025(null);
            arrayList.add(m7025);
            DbxClientV2 m5357 = fd0Var.m5357();
            ueVar.m3507();
            m5357.files().downloadBuilder(str).download(new ProgressOutputStream(m7025, new oc0(ueVar, jeVar, this.f3167, 1)));
            ueVar.m3507();
            m7025.flush();
            d43.m4387(m7025);
            return null;
        }
        final td tdVar = (td) aj0Var;
        final je jeVar2 = this.f3173;
        DbxClientV2 m53572 = fd0Var.m5357();
        String m5292 = f30.m5292("/1DMP_Settings_Backups/", str);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            d43.m4387((InputStream) it2.next());
        }
        arrayList.clear();
        tdVar.m3507();
        FileInputStream m7012 = lx0Var.m7012();
        arrayList.add(m7012);
        tdVar.m3507();
        final ?? start = m53572.files().uploadBuilder(m5292).withMode(WriteMode.OVERWRITE).withAutorename(Boolean.FALSE).withMute(Boolean.TRUE).start();
        try {
            fd0.m5355(start, tdVar);
            final long j = this.f3167;
            FileMetadata fileMetadata = (FileMetadata) start.uploadAndFinish(m7012, j > 0 ? j : -1L, new IOUtil.ProgressListener() { // from class: i.cd0
                @Override // com.dropbox.core.util.IOUtil.ProgressListener
                public final void onProgress(long j2) {
                    UploadUploader uploadUploader = UploadUploader.this;
                    td tdVar2 = tdVar;
                    fd0.m5355(uploadUploader, tdVar2);
                    je jeVar3 = jeVar2;
                    if (jeVar3 != null) {
                        jeVar3.m6244(j2, j);
                    }
                    fd0.m5355(uploadUploader, tdVar2);
                }
            });
            d43.m4387(m7012);
            String pathDisplay = fileMetadata.getPathDisplay();
            start.close();
            return pathDisplay;
        } finally {
        }
    }
}
