package com.applovin.impl;

import android.os.Process;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PriorityBlockingQueue f15290a = new PriorityBlockingQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f15291b;

    public static class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BlockingQueue f15292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.applovin.impl.sdk.k f15293b;

        private void a() {
            b((c) this.f15292a.take());
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    a();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        private b(BlockingQueue blockingQueue, int i7, com.applovin.impl.sdk.k kVar) {
            super("AppLovinSdk:network");
            if (blockingQueue == null) {
                throw new IllegalArgumentException("No request queue specified");
            }
            if (kVar == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.f15292a = blockingQueue;
            this.f15293b = kVar;
            setPriority(((Integer) kVar.a(l4.f14373Q)).intValue());
        }

        /* JADX WARN: Removed duplicated region for block: B:59:0x00d3 A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #13 {all -> 0x00df, blocks: (B:57:0x00bb, B:59:0x00d3, B:81:0x0106, B:64:0x00e4, B:67:0x00f0, B:80:0x0105, B:79:0x0102, B:75:0x00fc, B:65:0x00e8), top: B:110:0x00bb, inners: #6 }] */
        /* JADX WARN: Removed duplicated region for block: B:99:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void b(com.applovin.impl.q3.c r17) {
            /*
                Method dump skipped, instruction units count: 347
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.q3.b.b(com.applovin.impl.q3$c):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(c cVar, d dVar) {
            cVar.f15300f.accept(dVar);
        }

        private HttpURLConnection a(c cVar) throws ProtocolException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(cVar.f15295a).openConnection();
            httpURLConnection.setRequestMethod(cVar.f15296b);
            httpURLConnection.setConnectTimeout(cVar.f15299e);
            httpURLConnection.setReadTimeout(cVar.f15299e);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoInput(true);
            if (!cVar.f15297c.isEmpty()) {
                for (Map.Entry entry : cVar.f15297c.entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return httpURLConnection;
        }
    }

    public static class c implements Comparable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final AtomicInteger f15294i = new AtomicInteger();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f15295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f15296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f15297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final byte[] f15298d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f15299e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final L.a f15300f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Executor f15301g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f15302h;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f15303a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f15304b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Map f15305c = new HashMap();

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private byte[] f15306d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f15307e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private L.a f15308f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private Executor f15309g;

            public a a(String str) {
                this.f15303a = str;
                return this;
            }

            public a b(String str) {
                this.f15304b = str;
                return this;
            }

            public a a(Map map) {
                if (map == null) {
                    map = new HashMap();
                }
                this.f15305c = map;
                return this;
            }

            public a a(String str, String str2) {
                this.f15305c.put(str, str2);
                return this;
            }

            public a a(byte[] bArr) {
                this.f15306d = bArr;
                return this;
            }

            public a a(int i7) {
                this.f15307e = i7;
                return this;
            }

            public a a(L.a aVar) {
                this.f15308f = aVar;
                return this;
            }

            public a a(Executor executor) {
                this.f15309g = executor;
                return this;
            }

            public c a() {
                return new c(this);
            }
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return this.f15302h - cVar.f15302h;
        }

        private c(a aVar) {
            this.f15295a = aVar.f15303a;
            this.f15296b = aVar.f15304b;
            this.f15297c = aVar.f15305c != null ? aVar.f15305c : Collections.emptyMap();
            this.f15298d = aVar.f15306d;
            this.f15299e = aVar.f15307e;
            this.f15300f = aVar.f15308f;
            this.f15301g = aVar.f15309g;
            this.f15302h = f15294i.incrementAndGet();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f15310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f15311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f15312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f15313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Throwable f15314e;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f15315a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private byte[] f15316b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private byte[] f15317c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private long f15318d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Throwable f15319e;

            public a a(int i7) {
                this.f15315a = i7;
                return this;
            }

            public a b(byte[] bArr) {
                this.f15317c = bArr;
                return this;
            }

            public a a(byte[] bArr) {
                this.f15316b = bArr;
                return this;
            }

            public a a(Throwable th) {
                this.f15319e = th;
                return this;
            }

            public a a(long j) {
                this.f15318d = j;
                return this;
            }

            public d a() {
                return new d(this);
            }
        }

        public static a a() {
            return new a();
        }

        public int b() {
            return this.f15310a;
        }

        public int c() throws Throwable {
            Throwable th = this.f15314e;
            if (th == null) {
                return this.f15310a;
            }
            throw th;
        }

        public byte[] d() throws Throwable {
            Throwable th = this.f15314e;
            if (th == null) {
                return this.f15311b;
            }
            throw th;
        }

        public long e() {
            return this.f15313d;
        }

        public byte[] f() {
            return this.f15312c;
        }

        private d(a aVar) {
            this.f15310a = aVar.f15315a;
            this.f15311b = aVar.f15316b;
            this.f15312c = aVar.f15317c;
            this.f15313d = aVar.f15318d;
            this.f15314e = aVar.f15319e;
        }
    }

    public q3(com.applovin.impl.sdk.k kVar) {
        this.f15291b = kVar;
    }

    public void a() {
        for (int i7 = 0; i7 < ((Integer) this.f15291b.a(l4.f14366P)).intValue(); i7++) {
            new b(this.f15290a, i7, this.f15291b).start();
        }
    }

    public void a(c cVar) {
        if (cVar != null) {
            this.f15290a.add(cVar);
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }
}
