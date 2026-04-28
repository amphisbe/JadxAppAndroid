package t1;

import android.content.SharedPreferences;
import android.util.Log;
import com.example.shortsky.App;
import com.facebook.appevents.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import ec.e;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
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
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f37418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f37419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f37420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RandomAccessFile f37421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FileChannel f37422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FileLock f37423f;

    public d(File file, File file2) throws Throwable {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f37418a = file;
        this.f37420c = file2;
        this.f37419b = d(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f37421d = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f37422e = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.f37423f = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e2) {
                e = e2;
                a(this.f37422e);
                throw e;
            } catch (Error e10) {
                e = e10;
                a(this.f37422e);
                throw e;
            } catch (RuntimeException e11) {
                e = e11;
                a(this.f37422e);
                throw e;
            }
        } catch (IOException e12) {
            e = e12;
            a(this.f37421d);
            throw e;
        } catch (Error e13) {
            e = e13;
            a(this.f37421d);
            throw e;
        } catch (RuntimeException e14) {
            e = e14;
            a(this.f37421d);
            throw e;
        }
    }

    public static void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e2) {
            Log.w("MultiDex", "Failed to close resource", e2);
        }
    }

    public static void c(ZipFile zipFile, ZipEntry zipEntry, c cVar, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile(Z1.a.l("tmp-", str), ".zip", cVar.getParentFile());
        Log.i("MultiDex", "Extracting " + fileCreateTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                for (int i7 = inputStream.read(bArr); i7 != -1; i7 = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, i7);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + cVar.getAbsolutePath() + "\")");
                }
                Log.i("MultiDex", "Renaming to " + cVar.getPath());
                if (fileCreateTempFile.renameTo(cVar)) {
                    a(inputStream);
                    fileCreateTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + cVar.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            a(inputStream);
            fileCreateTempFile.delete();
            throw th2;
        }
    }

    public static long d(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            e eVarN = n.n(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j = eVarN.f31650b;
            randomAccessFile.seek(eVarN.f31649a);
            byte[] bArr = new byte[16384];
            int i7 = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j));
            while (i7 != -1) {
                crc32.update(bArr, 0, i7);
                j -= (long) i7;
                if (j == 0) {
                    break;
                }
                i7 = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j));
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            return value == -1 ? value - 1 : value;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    public static void i(App app, long j, long j9, ArrayList arrayList) {
        SharedPreferences.Editor editorEdit = app.getSharedPreferences("multidex.version", 4).edit();
        editorEdit.putLong(CampaignEx.JSON_KEY_TIMESTAMP, j);
        editorEdit.putLong("crc", j9);
        editorEdit.putInt("dex.number", arrayList.size() + 1);
        Iterator it = arrayList.iterator();
        int i7 = 2;
        while (it.hasNext()) {
            c cVar = (c) it.next();
            editorEdit.putLong(AbstractC3879d.k(i7, "dex.crc."), cVar.f37417a);
            editorEdit.putLong("dex.time." + i7, cVar.lastModified());
            i7++;
        }
        editorEdit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f37423f.release();
        this.f37422e.close();
        this.f37421d.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList e(com.example.shortsky.App r14, boolean r15) throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MultiDexExtractor.load("
            r0.<init>(r1)
            java.io.File r1 = r13.f37418a
            java.lang.String r2 = r1.getPath()
            r0.append(r2)
            java.lang.String r2 = ", "
            r0.append(r2)
            r0.append(r15)
            java.lang.String r2 = ", )"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "MultiDex"
            android.util.Log.i(r2, r0)
            java.nio.channels.FileLock r0 = r13.f37423f
            boolean r0 = r0.isValid()
            if (r0 == 0) goto Lbb
            r3 = 1
            r5 = -1
            if (r15 != 0) goto L7d
            java.lang.String r0 = "multidex.version"
            r7 = 4
            android.content.SharedPreferences r0 = r14.getSharedPreferences(r0, r7)
            java.lang.String r7 = "timestamp"
            long r7 = r0.getLong(r7, r5)
            long r9 = r1.lastModified()
            int r11 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r11 != 0) goto L4a
            long r9 = r9 - r3
        L4a:
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L7d
            java.lang.String r7 = "crc"
            long r7 = r0.getLong(r7, r5)
            long r9 = r13.f37419b
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 == 0) goto L5b
            goto L7d
        L5b:
            java.util.ArrayList r14 = r13.f(r14)     // Catch: java.io.IOException -> L60
            goto La0
        L60:
            r15 = move-exception
            java.lang.String r0 = "Failed to reload existing extracted secondary dex files, falling back to fresh extraction"
            android.util.Log.w(r2, r0, r15)
            java.util.ArrayList r15 = r13.h()
            long r0 = r1.lastModified()
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 != 0) goto L73
            long r0 = r0 - r3
        L73:
            r8 = r0
            long r10 = r13.f37419b
            r7 = r14
            r12 = r15
            i(r7, r8, r10, r12)
        L7b:
            r14 = r15
            goto La0
        L7d:
            if (r15 == 0) goto L85
            java.lang.String r15 = "Forced extraction must be performed."
            android.util.Log.i(r2, r15)
            goto L8a
        L85:
            java.lang.String r15 = "Detected that extraction must be performed."
            android.util.Log.i(r2, r15)
        L8a:
            java.util.ArrayList r15 = r13.h()
            long r0 = r1.lastModified()
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 != 0) goto L97
            long r0 = r0 - r3
        L97:
            r8 = r0
            long r10 = r13.f37419b
            r7 = r14
            r12 = r15
            i(r7, r8, r10, r12)
            goto L7b
        La0:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r0 = "load found "
            r15.<init>(r0)
            int r0 = r14.size()
            r15.append(r0)
            java.lang.String r0 = " secondary dex files"
            r15.append(r0)
            java.lang.String r15 = r15.toString()
            android.util.Log.i(r2, r15)
            return r14
        Lbb:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "MultiDexExtractor was closed"
            r14.<init>(r15)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: t1.d.e(com.example.shortsky.App, boolean):java.util.ArrayList");
    }

    public final ArrayList f(App app) throws IOException {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str = this.f37418a.getName() + ".classes";
        SharedPreferences sharedPreferences = app.getSharedPreferences("multidex.version", 4);
        int i7 = sharedPreferences.getInt("dex.number", 1);
        ArrayList arrayList = new ArrayList(i7 - 1);
        for (int i9 = 2; i9 <= i7; i9++) {
            c cVar = new c(this.f37420c, str + i9 + ".zip");
            if (!cVar.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + cVar.getPath() + "'");
            }
            cVar.f37417a = d(cVar);
            long j = sharedPreferences.getLong("dex.crc." + i9, -1L);
            long j9 = sharedPreferences.getLong("dex.time." + i9, -1L);
            long jLastModified = cVar.lastModified();
            if (j9 != jLastModified || j != cVar.f37417a) {
                StringBuilder sb2 = new StringBuilder("Invalid extracted dex: ");
                sb2.append(cVar);
                sb2.append(" (key \"\"), expected modification time: ");
                sb2.append(j9);
                AbstractC4549a.p(sb2, ", modification time: ", jLastModified, ", expected crc: ");
                sb2.append(j);
                sb2.append(", file crc: ");
                sb2.append(cVar.f37417a);
                throw new IOException(sb2.toString());
            }
            arrayList.add(cVar);
        }
        return arrayList;
    }

    public final ArrayList h() throws Throwable {
        Throwable th;
        int i7;
        ZipEntry entry;
        boolean z3;
        StringBuilder sb2 = new StringBuilder();
        File file = this.f37418a;
        sb2.append(file.getName());
        sb2.append(".classes");
        String string = sb2.toString();
        C4433b c4433b = new C4433b();
        File file2 = this.f37420c;
        File[] fileArrListFiles = file2.listFiles(c4433b);
        String str = "MultiDex";
        if (fileArrListFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + file2.getPath() + ").");
        } else {
            for (File file3 : fileArrListFiles) {
                Log.i("MultiDex", "Trying to delete old file " + file3.getPath() + " of size " + file3.length());
                if (file3.delete()) {
                    Log.i("MultiDex", "Deleted old file " + file3.getPath());
                } else {
                    Log.w("MultiDex", "Failed to delete old file " + file3.getPath());
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(file);
        try {
            i7 = 2;
            entry = zipFile.getEntry("classes2.dex");
        } catch (Throwable th2) {
            th = th2;
        }
        while (entry != null) {
            c cVar = new c(file2, string + i7 + ".zip");
            arrayList.add(cVar);
            Log.i(str, "Extraction is needed for file " + cVar);
            int i9 = 0;
            boolean z7 = false;
            while (i9 < 3 && !z7) {
                int i10 = i9 + 1;
                c(zipFile, entry, cVar, string);
                String str2 = str;
                try {
                    cVar.f37417a = d(cVar);
                    z3 = true;
                    str = str2;
                } catch (IOException e2) {
                    try {
                        str = str2;
                        Log.w(str, "Failed to read crc from " + cVar.getAbsolutePath(), e2);
                        z3 = false;
                    } catch (Throwable th3) {
                        th = th3;
                        str = str2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str = str2;
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Extraction ");
                sb3.append(z3 ? "succeeded" : "failed");
                sb3.append(" '");
                sb3.append(cVar.getAbsolutePath());
                sb3.append("': length ");
                ZipEntry zipEntry = entry;
                String str3 = string;
                sb3.append(cVar.length());
                sb3.append(" - crc: ");
                sb3.append(cVar.f37417a);
                Log.i(str, sb3.toString());
                if (!z3) {
                    cVar.delete();
                    if (cVar.exists()) {
                        Log.w(str, "Failed to delete corrupted secondary dex '" + cVar.getPath() + "'");
                    }
                }
                string = str3;
                entry = zipEntry;
                z7 = z3;
                i9 = i10;
            }
            String str4 = string;
            if (!z7) {
                throw new IOException("Could not create zip file " + cVar.getAbsolutePath() + " for secondary dex (" + i7 + ")");
            }
            i7++;
            entry = zipFile.getEntry("classes" + i7 + ".dex");
            string = str4;
            th = th;
            try {
                zipFile.close();
                throw th;
            } catch (IOException e10) {
                Log.w(str, "Failed to close resource", e10);
                throw th;
            }
        }
        try {
            zipFile.close();
        } catch (IOException e11) {
            Log.w(str, "Failed to close resource", e11);
        }
        return arrayList;
    }
}
