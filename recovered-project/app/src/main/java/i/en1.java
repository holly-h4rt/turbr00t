package i;

import android.content.SharedPreferences;
import android.support.v4.media.session.PlaybackStateCompat;
import com.dropbox.core.util.IOUtil;
import i.ab2;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class en1 implements Closeable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final FileChannel f5153;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final FileLock f5154;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final File f5155;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long f5156;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final RandomAccessFile f5157;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final File f5158;

    public en1(File file, File file2) {
        file.getPath();
        file2.getPath();
        this.f5155 = file;
        this.f5158 = file2;
        this.f5156 = m5182(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f5157 = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f5153 = channel;
            try {
                file3.getPath();
                this.f5154 = channel.lock();
                file3.getPath();
            } catch (IOException | Error | RuntimeException e) {
                try {
                    this.f5153.close();
                } catch (IOException unused) {
                }
                throw e;
            }
        } catch (IOException | Error | RuntimeException e2) {
            try {
                this.f5157.close();
            } catch (IOException unused2) {
            }
            throw e2;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static long m5182(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            ug0 m3614 = b23.m3614(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j = m3614.f14676;
            randomAccessFile.seek(m3614.f14677);
            int min = (int) Math.min(PlaybackStateCompat.ACTION_PREPARE, j);
            byte[] bArr = new byte[IOUtil.DEFAULT_COPY_BUFFER_SIZE];
            int read = randomAccessFile.read(bArr, 0, min);
            while (read != -1) {
                crc32.update(bArr, 0, read);
                j -= read;
                if (j == 0) {
                    break;
                }
                read = randomAccessFile.read(bArr, 0, (int) Math.min(PlaybackStateCompat.ACTION_PREPARE, j));
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            return value == -1 ? value - 1 : value;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m5183(ZipFile zipFile, ZipEntry zipEntry, dn1 dn1Var, String str) {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile("tmp-".concat(str), ".zip", dn1Var.getParentFile());
        createTempFile.getPath();
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[IOUtil.DEFAULT_COPY_BUFFER_SIZE];
                for (int read = inputStream.read(bArr); read != -1; read = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, read);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!createTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + dn1Var.getAbsolutePath() + "\")");
                }
                dn1Var.getPath();
                if (createTempFile.renameTo(dn1Var)) {
                    return;
                }
                throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + dn1Var.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            createTempFile.delete();
        }
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static void m5184(bn1 bn1Var, long j, long j2, ArrayList arrayList) {
        SharedPreferences.Editor edit = bn1Var.getSharedPreferences("multidex.version", 4).edit();
        edit.putLong("timestamp", j);
        edit.putLong("crc", j2);
        edit.putInt("dex.number", arrayList.size() + 1);
        Iterator it = arrayList.iterator();
        int i2 = 2;
        while (it.hasNext()) {
            dn1 dn1Var = (dn1) it.next();
            edit.putLong(f30.m5276(i2, "dex.crc."), dn1Var.f4546);
            edit.putLong("dex.time." + i2, dn1Var.lastModified());
            i2++;
        }
        edit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f5154.release();
        this.f5153.close();
        this.f5157.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.FileFilter, java.lang.Object] */
    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final ArrayList m5185() {
        StringBuilder sb = new StringBuilder();
        File file = this.f5155;
        sb.append(file.getName());
        sb.append(".classes");
        String sb2 = sb.toString();
        ?? obj = new Object();
        File file2 = this.f5158;
        File[] listFiles = file2.listFiles((FileFilter) obj);
        if (listFiles == null) {
            file2.getPath();
        } else {
            for (File file3 : listFiles) {
                file3.getPath();
                file3.length();
                file3.delete();
                file3.getPath();
            }
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(file);
        try {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("classes");
            int i2 = 2;
            sb3.append(2);
            sb3.append(".dex");
            ZipEntry entry = zipFile.getEntry(sb3.toString());
            while (entry != null) {
                dn1 dn1Var = new dn1(file2, sb2 + i2 + ".zip");
                arrayList.add(dn1Var);
                dn1Var.toString();
                int i3 = 0;
                boolean z = false;
                while (i3 < 3 && !z) {
                    i3++;
                    m5183(zipFile, entry, dn1Var, sb2);
                    try {
                        dn1Var.f4546 = m5182(dn1Var);
                        z = true;
                    } catch (IOException unused) {
                        dn1Var.getAbsolutePath();
                        z = false;
                    }
                    dn1Var.getAbsolutePath();
                    dn1Var.length();
                    if (!z) {
                        dn1Var.delete();
                        if (dn1Var.exists()) {
                            dn1Var.getPath();
                        }
                    }
                }
                if (!z) {
                    throw new IOException("Could not create zip file " + dn1Var.getAbsolutePath() + " for secondary dex (" + i2 + ")");
                }
                i2++;
                entry = zipFile.getEntry("classes" + i2 + ".dex");
            }
            return arrayList;
        } finally {
            try {
                zipFile.close();
            } catch (IOException unused2) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r5 != (-1)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        r1 = r5;
        r5 = r12;
        m5184(r11, r1, r10.f5156, r5);
        r10 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        r5 = r5 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (r5 == (-1)) goto L20;
     */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList m5186(bn1 bn1Var, boolean z) {
        ArrayList m5185;
        long lastModified;
        ArrayList arrayList;
        File file = this.f5155;
        file.getPath();
        if (!this.f5154.isValid()) {
            jk.m6318("MultiDexExtractor was closed");
            return null;
        }
        if (!z) {
            SharedPreferences sharedPreferences = bn1Var.getSharedPreferences("multidex.version", 4);
            long j = sharedPreferences.getLong("timestamp", -1L);
            long lastModified2 = file.lastModified();
            if (lastModified2 == -1) {
                lastModified2--;
            }
            if (j == lastModified2 && sharedPreferences.getLong("crc", -1L) == this.f5156) {
                try {
                    arrayList = m5187(bn1Var);
                } catch (IOException unused) {
                    m5185 = this.m5185();
                    lastModified = file.lastModified();
                }
                arrayList.size();
                return arrayList;
            }
        }
        m5185 = m5185();
        lastModified = file.lastModified();
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ArrayList m5187(bn1 bn1Var) {
        String str = this.f5155.getName() + ".classes";
        SharedPreferences sharedPreferences = bn1Var.getSharedPreferences("multidex.version", 4);
        int i2 = sharedPreferences.getInt("dex.number", 1);
        ArrayList arrayList = new ArrayList(i2 - 1);
        for (int i3 = 2; i3 <= i2; i3++) {
            dn1 dn1Var = new dn1(this.f5158, str + i3 + ".zip");
            if (!dn1Var.isFile()) {
                throw new IOException(ab2.AnonymousClass0.m("Missing extracted secondary dex file '", dn1Var.getPath(), "'"));
            }
            dn1Var.f4546 = m5182(dn1Var);
            long j = sharedPreferences.getLong("dex.crc." + i3, -1L);
            long j2 = sharedPreferences.getLong("dex.time." + i3, -1L);
            long lastModified = dn1Var.lastModified();
            if (j2 != lastModified || j != dn1Var.f4546) {
                StringBuilder sb = new StringBuilder("Invalid extracted dex: ");
                sb.append(dn1Var);
                long j3 = dn1Var.f4546;
                sb.append(" (key \"\"), expected modification time: ");
                sb.append(j2);
                sb.append(", modification time: ");
                sb.append(lastModified);
                sb.append(", expected crc: ");
                sb.append(j);
                sb.append(", file crc: ");
                sb.append(j3);
                throw new IOException(sb.toString());
            }
            arrayList.add(dn1Var);
        }
        return arrayList;
    }
}
