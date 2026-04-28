package Tb;

import K9.w;
import Pb.AbstractC0616y;
import Pb.C0593a;
import Pb.F;
import Pb.InterfaceC0602j;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0593a f7686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V6.c f7687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0602j f7688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0616y f7689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f7690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f7692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f7693h;

    public p(C0593a address, V6.c routeDatabase, InterfaceC0602j call, AbstractC0616y eventListener) {
        List<Proxy> listK;
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(routeDatabase, "routeDatabase");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.f7686a = address;
        this.f7687b = routeDatabase;
        this.f7688c = call;
        this.f7689d = eventListener;
        w wVar = w.f4882a;
        this.f7690e = wVar;
        this.f7692g = wVar;
        this.f7693h = new ArrayList();
        F f5 = address.f6555h;
        eventListener.proxySelectStart(call, f5);
        URI uriI = f5.i();
        if (uriI.getHost() == null) {
            listK = Qb.c.k(Proxy.NO_PROXY);
        } else {
            List<Proxy> proxiesOrNull = address.f6554g.select(uriI);
            List<Proxy> list = proxiesOrNull;
            if (list == null || list.isEmpty()) {
                listK = Qb.c.k(Proxy.NO_PROXY);
            } else {
                Intrinsics.checkNotNullExpressionValue(proxiesOrNull, "proxiesOrNull");
                listK = Qb.c.w(proxiesOrNull);
            }
        }
        this.f7690e = listK;
        this.f7691f = 0;
        eventListener.proxySelectEnd(call, f5, listK);
    }

    public final boolean a() {
        return this.f7691f < this.f7690e.size() || !this.f7693h.isEmpty();
    }
}
