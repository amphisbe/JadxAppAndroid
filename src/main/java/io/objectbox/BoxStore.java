package io.objectbox;

import A5.e;
import D9.f;
import E9.b;
import F9.c;
import H0.x;
import com.loongwind.ardf.mock.MockData;
import ic.a;
import io.objectbox.converter.PropertyConverter;
import io.objectbox.exception.DbException;
import io.objectbox.exception.DbSchemaException;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import m.AbstractC3879d;
import q8.d;

/* JADX INFO: loaded from: classes4.dex */
public class BoxStore implements Closeable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Object f33266n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final HashSet f33267o = new HashSet();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile Thread f33268p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f33271c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f33272d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f33273e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f33274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f33275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f33276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set f33277i;
    public final c j;
    public final ThreadLocal k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f33278l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f33279m;

    public BoxStore(e eVar) {
        a aVar = new a();
        aVar.f33262b = 16;
        aVar.f33263c = 21;
        aVar.f33261a = new x[16];
        this.f33274f = aVar;
        this.f33276h = new ConcurrentHashMap();
        this.f33277i = Collections.newSetFromMap(new WeakHashMap());
        this.j = new c(this);
        this.k = new ThreadLocal();
        f33266n = eVar.f193e;
        int i7 = F9.a.f3023a;
        File file = (File) eVar.f191c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new DbException("Is not a directory: " + file.getAbsolutePath());
            }
        } else if (!file.mkdirs()) {
            throw new DbException("Could not create directory: " + file.getAbsolutePath());
        }
        try {
            String canonicalPath = file.getCanonicalPath();
            this.f33269a = canonicalPath;
            HashSet hashSet = f33267o;
            synchronized (hashSet) {
                f(canonicalPath);
                if (!hashSet.add(canonicalPath)) {
                    throw new DbException("Another BoxStore is still open for this directory: " + canonicalPath + ". Hint: for most apps it's recommended to keep a BoxStore for the app's life time.");
                }
            }
            try {
                b bVar = new b();
                bVar.f2386l = true;
                int iE = bVar.e(canonicalPath);
                bVar.l(15);
                bVar.b(0, iE);
                bVar.h(8, 0);
                ByteBuffer byteBuffer = bVar.f2377a;
                int i9 = bVar.f2378b - 8;
                bVar.f2378b = i9;
                byteBuffer.putLong(i9, 1048576L);
                bVar.k(2);
                int i10 = 0;
                bVar.a(3, i10);
                bVar.a(4, i10);
                int iF = bVar.f();
                bVar.h(bVar.f2379c, 4);
                bVar.h(4, 0);
                bVar.i((bVar.g() - iF) + 4);
                bVar.f2377a.position(bVar.f2378b);
                bVar.f2383g = true;
                long jNativeCreateWithFlatOptions = nativeCreateWithFlatOptions(bVar.j(), (byte[]) eVar.f190b);
                this.f33270b = jNativeCreateWithFlatOptions;
                if (jNativeCreateWithFlatOptions == 0) {
                    throw new DbException("Could not create native store");
                }
                for (d dVar : (ArrayList) eVar.f194f) {
                    try {
                        HashMap map = this.f33271c;
                        dVar.getClass();
                        map.put(MockData.class, "MockData");
                        int iNativeRegisterEntityClass = nativeRegisterEntityClass(this.f33270b, "MockData", MockData.class);
                        this.f33272d.put(MockData.class, Integer.valueOf(iNativeRegisterEntityClass));
                        this.f33274f.a(iNativeRegisterEntityClass);
                        this.f33273e.put(MockData.class, dVar);
                        f[] fVarArr = d.f36397c;
                        for (int i11 = 0; i11 < 9; i11++) {
                            f fVar = fVarArr[i11];
                            Class cls = fVar.f1548e;
                            if (cls != null) {
                                Class cls2 = fVar.f1547d;
                                if (cls2 == null) {
                                    throw new RuntimeException("No converter class for custom type of " + fVar);
                                }
                                nativeRegisterCustomType(this.f33270b, iNativeRegisterEntityClass, 0, fVar.f1546c, cls2, cls);
                            }
                        }
                    } catch (RuntimeException e2) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Could not setup up entity ");
                        dVar.getClass();
                        sb2.append(MockData.class);
                        throw new RuntimeException(sb2.toString(), e2);
                    }
                }
                int i12 = this.f33274f.f33264d;
                this.f33275g = new int[i12];
                a aVar2 = this.f33274f;
                long[] jArr = new long[aVar2.f33264d];
                int i13 = 0;
                for (x xVar : aVar2.f33261a) {
                    while (xVar != null) {
                        jArr[i13] = xVar.f3696a;
                        xVar = (x) xVar.f3697b;
                        i13++;
                    }
                }
                for (int i14 = 0; i14 < i12; i14++) {
                    this.f33275g[i14] = (int) jArr[i14];
                }
                new C6.c(this);
                Math.max(0, 1);
            } catch (RuntimeException e10) {
                close();
                throw e10;
            }
        } catch (IOException e11) {
            throw new DbException("Could not verify dir", e11);
        }
    }

    public static void f(String str) {
        HashSet hashSet = f33267o;
        synchronized (hashSet) {
            try {
                if (hashSet.contains(str)) {
                    Thread thread = f33268p;
                    if (thread != null && thread.isAlive()) {
                        h(str, false);
                        return;
                    }
                    Thread thread2 = new Thread(new D9.b(str, 0));
                    thread2.setDaemon(true);
                    f33268p = thread2;
                    thread2.start();
                    try {
                        thread2.join(500L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                    HashSet hashSet2 = f33267o;
                    synchronized (hashSet2) {
                        hashSet2.contains(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean h(String str, boolean z3) {
        boolean zContains;
        synchronized (f33267o) {
            int i7 = 0;
            while (i7 < 5) {
                try {
                    HashSet hashSet = f33267o;
                    if (!hashSet.contains(str)) {
                        break;
                    }
                    i7++;
                    System.gc();
                    if (z3 && i7 > 1) {
                        System.runFinalization();
                    }
                    System.gc();
                    if (z3 && i7 > 1) {
                        System.runFinalization();
                    }
                    try {
                        hashSet.wait(100L);
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            zContains = f33267o.contains(str);
        }
        return zContains;
    }

    public static native long nativeBeginReadTx(long j);

    public static native long nativeCreateWithFlatOptions(byte[] bArr, byte[] bArr2);

    public static native void nativeDelete(long j);

    public static native void nativeRegisterCustomType(long j, int i7, int i9, String str, Class<? extends PropertyConverter> cls, Class<?> cls2);

    public static native int nativeRegisterEntityClass(long j, String str, Class<?> cls);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z3;
        ArrayList arrayList;
        synchronized (this) {
            try {
                z3 = this.f33278l;
                if (!this.f33278l) {
                    this.f33278l = true;
                    synchronized (this.f33277i) {
                        arrayList = new ArrayList(this.f33277i);
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Transaction) it.next()).close();
                    }
                    long j = this.f33270b;
                    if (j != 0) {
                        nativeDelete(j);
                    }
                    this.j.shutdown();
                    d();
                }
            } finally {
            }
        }
        if (z3) {
            return;
        }
        HashSet hashSet = f33267o;
        synchronized (hashSet) {
            hashSet.remove(this.f33269a);
            hashSet.notifyAll();
        }
    }

    public final void d() {
        try {
            if (this.j.awaitTermination(1L, TimeUnit.SECONDS)) {
                return;
            }
            int iActiveCount = Thread.activeCount();
            System.err.println("Thread pool not terminated in time; printing stack traces...");
            Thread[] threadArr = new Thread[iActiveCount + 2];
            int iEnumerate = Thread.enumerate(threadArr);
            for (int i7 = 0; i7 < iEnumerate; i7++) {
                System.err.println("Thread: " + threadArr[i7].getName());
                Thread.dumpStack();
            }
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
    }

    public final Class e(int i7) {
        Class<MockData> cls;
        long j = i7;
        a aVar = this.f33274f;
        x xVar = aVar.f33261a[((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % aVar.f33262b];
        while (true) {
            if (xVar == null) {
                cls = null;
                break;
            }
            if (xVar.f3696a == j) {
                cls = MockData.class;
                break;
            }
            xVar = (x) xVar.f3697b;
        }
        if (cls != null) {
            return cls;
        }
        throw new DbSchemaException(AbstractC3879d.k(i7, "No entity registered for type ID "));
    }

    public final void finalize() throws Throwable {
        close();
        super.finalize();
    }
}
