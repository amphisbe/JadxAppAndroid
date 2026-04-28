package com.kwai.network.a;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public final class q6 implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f23064q = Pattern.compile("[a-z0-9_-]{1,64}");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final OutputStream f23065r = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f23066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f23067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f23068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f23069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f23071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f23073h;
    public Writer k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f23076m;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f23074i = 0;
    public int j = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap<String, e> f23075l = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f23077n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ThreadPoolExecutor f23078o = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a(this));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Callable<Void> f23079p = new b();

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f23080a = new AtomicInteger(1);

        public a(q6 q6Var) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ksad-DiskLruCache-" + this.f23080a.getAndIncrement());
        }
    }

    public class b implements Callable<Void> {
        public b() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            synchronized (q6.this) {
                try {
                    q6 q6Var = q6.this;
                    if (q6Var.k == null) {
                        return null;
                    }
                    q6Var.f();
                    q6.this.e();
                    if (q6.this.a()) {
                        q6.this.d();
                        q6.this.f23076m = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static class c extends OutputStream {
        @Override // java.io.OutputStream
        public void write(int i7) {
        }
    }

    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f23082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f23083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f23084c;

        public class a extends FilterOutputStream {
            public a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    d.this.f23084c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    d.this.f23084c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i7) {
                try {
                    ((FilterOutputStream) this).out.write(i7);
                } catch (IOException unused) {
                    d.this.f23084c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i7, int i9) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i7, i9);
                } catch (IOException unused) {
                    d.this.f23084c = true;
                }
            }
        }

        public d(e eVar) {
            this.f23082a = eVar;
            this.f23083b = eVar.f23089c ? null : new boolean[q6.this.f23073h];
        }

        public void b() {
            if (!this.f23084c) {
                q6.this.a(this, true);
            } else {
                q6.this.a(this, false);
                q6.this.c(this.f23082a.f23087a);
            }
        }

        public void a() {
            q6.this.a(this, false);
        }

        public OutputStream a(int i7) {
            FileOutputStream fileOutputStream;
            a aVar;
            synchronized (q6.this) {
                try {
                    e eVar = this.f23082a;
                    if (eVar.f23090d != this) {
                        throw new IllegalStateException();
                    }
                    if (!eVar.f23089c) {
                        this.f23083b[i7] = true;
                    }
                    File fileB = eVar.b(i7);
                    try {
                        fileOutputStream = new FileOutputStream(fileB);
                    } catch (FileNotFoundException unused) {
                        q6.this.f23066a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileB);
                        } catch (FileNotFoundException unused2) {
                            return q6.f23065r;
                        }
                    }
                    aVar = new a(fileOutputStream);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }
    }

    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f23088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f23089c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public d f23090d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f23091e;

        public e(String str) {
            this.f23087a = str;
            this.f23088b = new long[q6.this.f23073h];
        }

        public String a() {
            StringBuilder sb2 = new StringBuilder();
            for (long j : this.f23088b) {
                sb2.append(' ');
                sb2.append(j);
            }
            return sb2.toString();
        }

        public File b(int i7) {
            return new File(q6.this.f23066a, this.f23087a + "" + i7 + com.kuaishou.weapon.p0.bg.k);
        }

        public File a(int i7) {
            return new File(q6.this.f23066a, this.f23087a + "" + i7);
        }
    }

    public final class f implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public File[] f23093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InputStream[] f23094b;

        public f(q6 q6Var, String str, long j, File[] fileArr, InputStream[] inputStreamArr, long[] jArr) {
            this.f23093a = fileArr;
            this.f23094b = inputStreamArr;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f23094b) {
                C3139f.a(inputStream);
            }
        }
    }

    public q6(File file, int i7, int i9, long j, int i10) {
        this.f23066a = file;
        this.f23070e = i7;
        this.f23067b = new File(file, "journal");
        this.f23068c = new File(file, "journal.tmp");
        this.f23069d = new File(file, "journal.bkp");
        this.f23073h = i9;
        this.f23071f = j;
        this.f23072g = i10;
    }

    public final void b() throws IOException {
        a(this.f23068c);
        Iterator<e> it = this.f23075l.values().iterator();
        while (it.hasNext()) {
            e next = it.next();
            int i7 = 0;
            if (next.f23090d == null) {
                while (i7 < this.f23073h) {
                    this.f23074i += next.f23088b[i7];
                    this.j++;
                    i7++;
                }
            } else {
                next.f23090d = null;
                while (i7 < this.f23073h) {
                    a(next.a(i7));
                    a(next.b(i7));
                    i7++;
                }
                it.remove();
            }
        }
    }

    public final void c() {
        r6 r6Var = new r6(new FileInputStream(this.f23067b), 8192, e7.f21988a);
        try {
            String strB = r6Var.b();
            String strB2 = r6Var.b();
            String strB3 = r6Var.b();
            String strB4 = r6Var.b();
            String strB5 = r6Var.b();
            if (!"libcore.io.DiskLruCache".equals(strB) || !"1".equals(strB2) || !Integer.toString(this.f23070e).equals(strB3) || !Integer.toString(this.f23073h).equals(strB4) || !"".equals(strB5)) {
                throw new IOException("unexpected journal header: [" + strB + ", " + strB2 + ", " + strB4 + ", " + strB5 + "]");
            }
            int i7 = 0;
            while (true) {
                try {
                    b(r6Var.b());
                    i7++;
                } catch (EOFException unused) {
                    this.f23076m = i7 - this.f23075l.size();
                    C3139f.a(r6Var);
                    return;
                }
            }
        } catch (Throwable th) {
            C3139f.a(r6Var);
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.k == null) {
                return;
            }
            Iterator it = new ArrayList(this.f23075l.values()).iterator();
            while (it.hasNext()) {
                d dVar = ((e) it.next()).f23090d;
                if (dVar != null) {
                    dVar.a();
                }
            }
            f();
            e();
            C3139f.a(this.k);
            this.k = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d(String str) {
        if (!f23064q.matcher(str).matches()) {
            throw new IllegalArgumentException(AbstractC4549a.g("keys must match regex [a-z0-9_-]{1,64}: \"", str, "\""));
        }
    }

    public final void e() {
        while (this.j > this.f23072g) {
            c(this.f23075l.entrySet().iterator().next().getKey());
        }
    }

    public final void f() {
        while (this.f23074i > this.f23071f) {
            c(this.f23075l.entrySet().iterator().next().getKey());
        }
    }

    public static void a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void a(File file, File file2, boolean z3) throws IOException {
        if (z3) {
            a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public synchronized boolean c(String str) {
        try {
            if (this.k != null) {
                d(str);
                e eVar = this.f23075l.get(str);
                if (eVar != null && eVar.f23090d == null) {
                    for (int i7 = 0; i7 < this.f23073h; i7++) {
                        File fileA = eVar.a(i7);
                        if (fileA.exists() && !fileA.delete()) {
                            throw new IOException("failed to delete " + fileA);
                        }
                        long j = this.f23074i;
                        long[] jArr = eVar.f23088b;
                        this.f23074i = j - jArr[i7];
                        this.j--;
                        jArr[i7] = 0;
                    }
                    this.f23076m++;
                    this.k.append((CharSequence) ("REMOVE " + str + '\n'));
                    this.f23075l.remove(str);
                    if (a()) {
                        this.f23078o.submit(this.f23079p);
                    }
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("cache is closed");
        } finally {
        }
    }

    public final boolean a() {
        int i7 = this.f23076m;
        return i7 >= 2000 && i7 >= this.f23075l.size();
    }

    public final synchronized void a(d dVar, boolean z3) {
        e eVar = dVar.f23082a;
        if (eVar.f23090d != dVar) {
            throw new IllegalStateException();
        }
        if (z3 && !eVar.f23089c) {
            for (int i7 = 0; i7 < this.f23073h; i7++) {
                if (!dVar.f23083b[i7]) {
                    dVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i7);
                }
                if (!eVar.b(i7).exists()) {
                    dVar.a();
                    return;
                }
            }
        }
        for (int i9 = 0; i9 < this.f23073h; i9++) {
            File fileB = eVar.b(i9);
            if (!z3) {
                a(fileB);
            } else if (fileB.exists()) {
                File fileA = eVar.a(i9);
                fileB.renameTo(fileA);
                long j = eVar.f23088b[i9];
                long length = fileA.length();
                eVar.f23088b[i9] = length;
                this.f23074i = (this.f23074i - j) + length;
                this.j++;
            }
        }
        this.f23076m++;
        eVar.f23090d = null;
        if (eVar.f23089c | z3) {
            eVar.f23089c = true;
            this.k.write("CLEAN " + eVar.f23087a + eVar.a() + '\n');
            if (z3) {
                long j9 = this.f23077n;
                this.f23077n = 1 + j9;
                eVar.f23091e = j9;
            }
        } else {
            this.f23075l.remove(eVar.f23087a);
            this.k.write("REMOVE " + eVar.f23087a + '\n');
        }
        this.k.flush();
        if (this.f23074i > this.f23071f || this.j > this.f23072g || a()) {
            this.f23078o.submit(this.f23079p);
        }
    }

    public final void b(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i7 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i7);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i7);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f23075l.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i7, iIndexOf2);
        }
        e eVar = this.f23075l.get(strSubstring);
        if (eVar == null) {
            eVar = new e(strSubstring);
            this.f23075l.put(strSubstring, eVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            eVar.f23089c = true;
            eVar.f23090d = null;
            if (strArrSplit.length != q6.this.f23073h) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
            for (int i9 = 0; i9 < strArrSplit.length; i9++) {
                try {
                    eVar.f23088b[i9] = Long.parseLong(strArrSplit[i9]);
                } catch (NumberFormatException unused) {
                    throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
                }
            }
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            eVar.f23090d = new d(eVar);
        } else if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    public final synchronized void d() {
        try {
            Writer writer = this.k;
            if (writer != null) {
                C3139f.a(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f23068c), e7.f21988a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f23070e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f23073h));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (e eVar : this.f23075l.values()) {
                    bufferedWriter.write(eVar.f23090d != null ? "DIRTY " + eVar.f23087a + '\n' : "CLEAN " + eVar.f23087a + eVar.a() + '\n');
                }
                C3139f.a(bufferedWriter);
                if (this.f23067b.exists()) {
                    a(this.f23067b, this.f23069d, true);
                }
                a(this.f23068c, this.f23067b, false);
                this.f23069d.delete();
                this.k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f23067b, true), e7.f21988a));
            } catch (Throwable th) {
                C3139f.a(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized d a(String str, long j) {
        if (this.k != null) {
            d(str);
            e eVar = this.f23075l.get(str);
            if (j != -1 && (eVar == null || eVar.f23091e != j)) {
                return null;
            }
            if (eVar == null) {
                eVar = new e(str);
                this.f23075l.put(str, eVar);
            } else if (eVar.f23090d != null) {
                return null;
            }
            d dVar = new d(eVar);
            eVar.f23090d = dVar;
            this.k.write("DIRTY " + str + '\n');
            this.k.flush();
            return dVar;
        }
        throw new IllegalStateException("cache is closed");
    }

    public synchronized f a(String str) {
        InputStream inputStream;
        if (this.k == null) {
            return null;
        }
        d(str);
        e eVar = this.f23075l.get(str);
        if (eVar == null) {
            return null;
        }
        if (!eVar.f23089c) {
            return null;
        }
        int i7 = this.f23073h;
        File[] fileArr = new File[i7];
        InputStream[] inputStreamArr = new InputStream[i7];
        for (int i9 = 0; i9 < this.f23073h; i9++) {
            try {
                File fileA = eVar.a(i9);
                fileArr[i9] = fileA;
                inputStreamArr[i9] = new FileInputStream(fileA);
            } catch (FileNotFoundException unused) {
                for (int i10 = 0; i10 < this.f23073h && (inputStream = inputStreamArr[i10]) != null; i10++) {
                    C3139f.a(inputStream);
                }
                return null;
            }
        }
        this.f23076m++;
        this.k.append((CharSequence) ("READ " + str + '\n'));
        if (a()) {
            this.f23078o.submit(this.f23079p);
        }
        return new f(this, str, eVar.f23091e, fileArr, inputStreamArr, eVar.f23088b);
    }

    public static q6 a(File file, int i7, int i9, long j, int i10) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i10 <= 0) {
            throw new IllegalArgumentException("maxFileCount <= 0");
        }
        if (i9 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                a(file2, file3, false);
            }
        }
        q6 q6Var = new q6(file, i7, i9, j, i10);
        if (q6Var.f23067b.exists()) {
            try {
                q6Var.c();
                q6Var.b();
                q6Var.k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(q6Var.f23067b, true), e7.f21988a));
                return q6Var;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                q6Var.close();
                h7.c(q6Var.f23066a);
            }
        }
        file.mkdirs();
        q6 q6Var2 = new q6(file, i7, i9, j, i10);
        q6Var2.d();
        return q6Var2;
    }
}
