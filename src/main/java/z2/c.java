package z2;

import J4.j;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o7.h;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f39887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f39888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f39889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f39890d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f39892f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BufferedWriter f39895i;
    public int k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f39894h = 0;
    public final LinkedHashMap j = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f39896l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ThreadPoolExecutor f39897m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final j f39898n = new j(this, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39891e = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39893g = 1;

    public c(File file, long j) {
        this.f39887a = file;
        this.f39888b = new File(file, "journal");
        this.f39889c = new File(file, "journal.tmp");
        this.f39890d = new File(file, "journal.bkp");
        this.f39892f = j;
    }

    public static void a(c cVar, G1.b bVar, boolean z3) {
        synchronized (cVar) {
            b bVar2 = (b) bVar.f3228c;
            if (bVar2.f39885f != bVar) {
                throw new IllegalStateException();
            }
            if (z3 && !bVar2.f39884e) {
                for (int i7 = 0; i7 < cVar.f39893g; i7++) {
                    if (!((boolean[]) bVar.f3229d)[i7]) {
                        bVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i7);
                    }
                    if (!bVar2.f39883d[i7].exists()) {
                        bVar.a();
                        return;
                    }
                }
            }
            for (int i9 = 0; i9 < cVar.f39893g; i9++) {
                File file = bVar2.f39883d[i9];
                if (!z3) {
                    d(file);
                } else if (file.exists()) {
                    File file2 = bVar2.f39882c[i9];
                    file.renameTo(file2);
                    long j = bVar2.f39881b[i9];
                    long length = file2.length();
                    bVar2.f39881b[i9] = length;
                    cVar.f39894h = (cVar.f39894h - j) + length;
                }
            }
            cVar.k++;
            bVar2.f39885f = null;
            if (bVar2.f39884e || z3) {
                bVar2.f39884e = true;
                cVar.f39895i.append((CharSequence) "CLEAN");
                cVar.f39895i.append(' ');
                cVar.f39895i.append((CharSequence) bVar2.f39880a);
                cVar.f39895i.append((CharSequence) bVar2.a());
                cVar.f39895i.append('\n');
                if (z3) {
                    cVar.f39896l++;
                }
            } else {
                cVar.j.remove(bVar2.f39880a);
                cVar.f39895i.append((CharSequence) "REMOVE");
                cVar.f39895i.append(' ');
                cVar.f39895i.append((CharSequence) bVar2.f39880a);
                cVar.f39895i.append('\n');
            }
            f(cVar.f39895i);
            if (cVar.f39894h > cVar.f39892f || cVar.k()) {
                cVar.f39897m.submit(cVar.f39898n);
            }
        }
    }

    public static void c(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void d(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void f(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static c l(File file, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                q(file2, file3, false);
            }
        }
        c cVar = new c(file, j);
        if (cVar.f39888b.exists()) {
            try {
                cVar.n();
                cVar.m();
                return cVar;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                cVar.close();
                f.a(cVar.f39887a);
            }
        }
        file.mkdirs();
        c cVar2 = new c(file, j);
        cVar2.p();
        return cVar2;
    }

    public static void q(File file, File file2, boolean z3) throws IOException {
        if (z3) {
            d(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f39895i == null) {
                return;
            }
            Iterator it = new ArrayList(this.j.values()).iterator();
            while (it.hasNext()) {
                G1.b bVar = ((b) it.next()).f39885f;
                if (bVar != null) {
                    bVar.a();
                }
            }
            s();
            c(this.f39895i);
            this.f39895i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final G1.b e(String str) {
        synchronized (this) {
            try {
                if (this.f39895i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                b bVar = (b) this.j.get(str);
                if (bVar == null) {
                    bVar = new b(this, str);
                    this.j.put(str, bVar);
                } else if (bVar.f39885f != null) {
                    return null;
                }
                G1.b bVar2 = new G1.b(this, bVar);
                bVar.f39885f = bVar2;
                this.f39895i.append((CharSequence) "DIRTY");
                this.f39895i.append(' ');
                this.f39895i.append((CharSequence) str);
                this.f39895i.append('\n');
                f(this.f39895i);
                return bVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized h h(String str) {
        if (this.f39895i == null) {
            throw new IllegalStateException("cache is closed");
        }
        b bVar = (b) this.j.get(str);
        if (bVar == null) {
            return null;
        }
        if (!bVar.f39884e) {
            return null;
        }
        for (File file : bVar.f39882c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.k++;
        this.f39895i.append((CharSequence) "READ");
        this.f39895i.append(' ');
        this.f39895i.append((CharSequence) str);
        this.f39895i.append('\n');
        if (k()) {
            this.f39897m.submit(this.f39898n);
        }
        return new h(bVar.f39882c, 13);
    }

    public final boolean k() {
        int i7 = this.k;
        return i7 >= 2000 && i7 >= this.j.size();
    }

    public final void m() throws IOException {
        d(this.f39889c);
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            G1.b bVar2 = bVar.f39885f;
            int i7 = this.f39893g;
            int i9 = 0;
            if (bVar2 == null) {
                while (i9 < i7) {
                    this.f39894h += bVar.f39881b[i9];
                    i9++;
                }
            } else {
                bVar.f39885f = null;
                while (i9 < i7) {
                    d(bVar.f39882c[i9]);
                    d(bVar.f39883d[i9]);
                    i9++;
                }
                it.remove();
            }
        }
    }

    public final void n() {
        File file = this.f39888b;
        FileInputStream fileInputStream = new FileInputStream(file);
        Charset charset = f.f39904a;
        e eVar = new e(fileInputStream);
        try {
            String strD = eVar.d();
            String strD2 = eVar.d();
            String strD3 = eVar.d();
            String strD4 = eVar.d();
            String strD5 = eVar.d();
            if (!"libcore.io.DiskLruCache".equals(strD) || !"1".equals(strD2) || !Integer.toString(this.f39891e).equals(strD3) || !Integer.toString(this.f39893g).equals(strD4) || !"".equals(strD5)) {
                throw new IOException("unexpected journal header: [" + strD + ", " + strD2 + ", " + strD4 + ", " + strD5 + "]");
            }
            int i7 = 0;
            while (true) {
                try {
                    o(eVar.d());
                    i7++;
                } catch (EOFException unused) {
                    this.k = i7 - this.j.size();
                    if (eVar.f39903d == -1) {
                        p();
                    } else {
                        this.f39895i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), f.f39904a));
                    }
                    try {
                        eVar.close();
                        return;
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                eVar.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void o(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i7 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i7);
        LinkedHashMap linkedHashMap = this.j;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i7);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i7, iIndexOf2);
        }
        b bVar = (b) linkedHashMap.get(strSubstring);
        if (bVar == null) {
            bVar = new b(this, strSubstring);
            linkedHashMap.put(strSubstring, bVar);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                bVar.f39885f = new G1.b(this, bVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        bVar.f39884e = true;
        bVar.f39885f = null;
        if (strArrSplit.length != bVar.f39886g.f39893g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i9 = 0; i9 < strArrSplit.length; i9++) {
            try {
                bVar.f39881b[i9] = Long.parseLong(strArrSplit[i9]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    public final synchronized void p() {
        try {
            BufferedWriter bufferedWriter = this.f39895i;
            if (bufferedWriter != null) {
                c(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f39889c), f.f39904a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f39891e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f39893g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (b bVar : this.j.values()) {
                    if (bVar.f39885f != null) {
                        bufferedWriter2.write("DIRTY " + bVar.f39880a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + bVar.f39880a + bVar.a() + '\n');
                    }
                }
                c(bufferedWriter2);
                if (this.f39888b.exists()) {
                    q(this.f39888b, this.f39890d, true);
                }
                q(this.f39889c, this.f39888b, false);
                this.f39890d.delete();
                this.f39895i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f39888b, true), f.f39904a));
            } catch (Throwable th) {
                c(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void s() {
        while (this.f39894h > this.f39892f) {
            String str = (String) ((Map.Entry) this.j.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.f39895i == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    b bVar = (b) this.j.get(str);
                    if (bVar != null && bVar.f39885f == null) {
                        for (int i7 = 0; i7 < this.f39893g; i7++) {
                            File file = bVar.f39882c[i7];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j = this.f39894h;
                            long[] jArr = bVar.f39881b;
                            this.f39894h = j - jArr[i7];
                            jArr[i7] = 0;
                        }
                        this.k++;
                        this.f39895i.append((CharSequence) "REMOVE");
                        this.f39895i.append(' ');
                        this.f39895i.append((CharSequence) str);
                        this.f39895i.append('\n');
                        this.j.remove(str);
                        if (k()) {
                            this.f39897m.submit(this.f39898n);
                        }
                    }
                } finally {
                }
            }
        }
    }
}
