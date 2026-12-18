package i;

import java.io.FileNotFoundException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rp1 extends s61 {
    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public static Long m8883(FileTime fileTime) {
        long millis = fileTime.toMillis();
        Long valueOf = Long.valueOf(millis);
        if (millis == 0) {
            return null;
        }
        return valueOf;
    }

    @Override // i.s61
    public final String toString() {
        return "NioSystemFileSystem";
    }

    @Override // i.s61, i.wj0
    /* renamed from: ۦۖ۠ */
    public final void mo7184(zu1 zu1Var, zu1 zu1Var2) {
        StandardCopyOption standardCopyOption;
        zu1Var.getClass();
        zu1Var2.getClass();
        try {
            Path path = Paths.get(zu1Var.f17490.m9928(), new String[0]);
            path.getClass();
            Path path2 = Paths.get(zu1Var2.f17490.m9928(), new String[0]);
            path2.getClass();
            standardCopyOption = StandardCopyOption.REPLACE_EXISTING;
            Files.move(path, path2, StandardCopyOption.ATOMIC_MOVE, standardCopyOption);
        } catch (UnsupportedOperationException unused) {
            vk0.m9708("atomic move not supported");
        } catch (NoSuchFileException e) {
            throw new FileNotFoundException(e.getMessage());
        }
    }

    @Override // i.s61, i.wj0
    /* renamed from: ۦۗۦ */
    public final c30 mo7188(zu1 zu1Var) {
        zu1 zu1Var2;
        zu1Var.getClass();
        Path path = Paths.get(zu1Var.f17490.m9928(), new String[0]);
        path.getClass();
        try {
            BasicFileAttributes readAttributes = Files.readAttributes(path, (Class<BasicFileAttributes>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            Path readSymbolicLink = readAttributes.isSymbolicLink() ? Files.readSymbolicLink(path) : null;
            boolean isRegularFile = readAttributes.isRegularFile();
            boolean isDirectory = readAttributes.isDirectory();
            if (readSymbolicLink != null) {
                String str = zu1.f17489;
                zu1Var2 = bu0.m3837(readSymbolicLink.toString());
            } else {
                zu1Var2 = null;
            }
            Long valueOf = Long.valueOf(readAttributes.size());
            FileTime creationTime = readAttributes.creationTime();
            Long m8883 = creationTime != null ? m8883(creationTime) : null;
            FileTime lastModifiedTime = readAttributes.lastModifiedTime();
            Long m88832 = lastModifiedTime != null ? m8883(lastModifiedTime) : null;
            FileTime lastAccessTime = readAttributes.lastAccessTime();
            return new c30(isRegularFile, isDirectory, zu1Var2, valueOf, m8883, m88832, lastAccessTime != null ? m8883(lastAccessTime) : null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }
}
