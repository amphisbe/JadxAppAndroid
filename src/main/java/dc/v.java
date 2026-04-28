package dc;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class v extends n {
    @Override // dc.n
    public final void a(A path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File fileE = path.e();
        if (fileE.delete() || !fileE.exists()) {
            return;
        }
        throw new IOException("failed to delete " + path);
    }

    @Override // dc.n
    public final List d(A dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        File fileE = dir.e();
        String[] list = fileE.list();
        if (list == null) {
            if (fileE.exists()) {
                throw new IOException("failed to list " + dir);
            }
            throw new FileNotFoundException("no such file: " + dir);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            Intrinsics.checkNotNull(str);
            arrayList.add(dir.d(str));
        }
        K9.q.m0(arrayList);
        Intrinsics.checkNotNull(arrayList);
        return arrayList;
    }

    @Override // dc.n
    public C3342m f(A path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File fileE = path.e();
        boolean zIsFile = fileE.isFile();
        boolean zIsDirectory = fileE.isDirectory();
        long jLastModified = fileE.lastModified();
        long length = fileE.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !fileE.exists()) {
            return null;
        }
        return new C3342m(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    @Override // dc.n
    public final u g(A file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new u(new RandomAccessFile(file.e(), "r"));
    }

    @Override // dc.n
    public final H h(A file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return U8.b.N(file.e());
    }

    @Override // dc.n
    public final J i(A file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return U8.b.O(file.e());
    }

    public void j(A source, A target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        if (source.e().renameTo(target.e())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
