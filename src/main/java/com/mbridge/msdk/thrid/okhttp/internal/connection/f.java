package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.q;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okhttp.a f28280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f28281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okhttp.d f28282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f28283d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f28285f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<Proxy> f28284e = Collections.emptyList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<InetSocketAddress> f28286g = Collections.emptyList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<a0> f28287h = new ArrayList();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<a0> f28288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f28289b = 0;

        public a(List<a0> list) {
            this.f28288a = list;
        }

        public List<a0> a() {
            return new ArrayList(this.f28288a);
        }

        public boolean b() {
            return this.f28289b < this.f28288a.size();
        }

        public a0 c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List<a0> list = this.f28288a;
            int i7 = this.f28289b;
            this.f28289b = i7 + 1;
            return list.get(i7);
        }
    }

    public f(com.mbridge.msdk.thrid.okhttp.a aVar, d dVar, com.mbridge.msdk.thrid.okhttp.d dVar2, n nVar) {
        this.f28280a = aVar;
        this.f28281b = dVar;
        this.f28282c = dVar2;
        this.f28283d = nVar;
        a(aVar.k(), aVar.f());
    }

    private boolean b() {
        return this.f28285f < this.f28284e.size();
    }

    private Proxy d() throws IOException {
        if (!b()) {
            throw new SocketException("No route to " + this.f28280a.k().g() + "; exhausted proxy configurations: " + this.f28284e);
        }
        List<Proxy> list = this.f28284e;
        int i7 = this.f28285f;
        this.f28285f = i7 + 1;
        Proxy proxy = list.get(i7);
        a(proxy);
        return proxy;
    }

    public boolean a() {
        return b() || !this.f28287h.isEmpty();
    }

    public a c() throws IOException {
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (b()) {
            Proxy proxyD = d();
            int size = this.f28286g.size();
            for (int i7 = 0; i7 < size; i7++) {
                a0 a0Var = new a0(this.f28280a, proxyD, this.f28286g.get(i7));
                if (this.f28281b.c(a0Var)) {
                    this.f28287h.add(a0Var);
                } else {
                    arrayList.add(a0Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.f28287h);
            this.f28287h.clear();
        }
        return new a(arrayList);
    }

    public void a(a0 a0Var, IOException iOException) {
        if (a0Var.b().type() != Proxy.Type.DIRECT && this.f28280a.h() != null) {
            this.f28280a.h().connectFailed(this.f28280a.k().m(), a0Var.b().address(), iOException);
        }
        this.f28281b.b(a0Var);
    }

    private void a(q qVar, Proxy proxy) {
        List<Proxy> listA;
        if (proxy != null) {
            this.f28284e = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.f28280a.h().select(qVar.m());
            if (listSelect != null && !listSelect.isEmpty()) {
                listA = com.mbridge.msdk.thrid.okhttp.internal.c.a(listSelect);
            } else {
                listA = com.mbridge.msdk.thrid.okhttp.internal.c.a(Proxy.NO_PROXY);
            }
            this.f28284e = listA;
        }
        this.f28285f = 0;
    }

    private void a(Proxy proxy) throws IOException {
        String strG;
        int iJ;
        this.f28286g = new ArrayList();
        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.SOCKS) {
            SocketAddress socketAddressAddress = proxy.address();
            if (socketAddressAddress instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                strG = a(inetSocketAddress);
                iJ = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
        } else {
            strG = this.f28280a.k().g();
            iJ = this.f28280a.k().j();
        }
        if (iJ >= 1 && iJ <= 65535) {
            if (proxy.type() == Proxy.Type.SOCKS) {
                this.f28286g.add(InetSocketAddress.createUnresolved(strG, iJ));
                return;
            }
            this.f28283d.dnsStart(this.f28282c, strG);
            List<InetAddress> listA = this.f28280a.c().a(strG);
            if (!listA.isEmpty()) {
                this.f28283d.dnsEnd(this.f28282c, strG, listA);
                int size = listA.size();
                for (int i7 = 0; i7 < size; i7++) {
                    this.f28286g.add(new InetSocketAddress(listA.get(i7), iJ));
                }
                return;
            }
            throw new UnknownHostException(this.f28280a.c() + " returned no addresses for " + strG);
        }
        throw new SocketException("No route to " + strG + ":" + iJ + "; port is out of range");
    }

    public static String a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }
}
