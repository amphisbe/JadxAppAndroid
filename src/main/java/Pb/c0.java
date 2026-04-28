package Pb;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0593a f6560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Proxy f6561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f6562c;

    public c0(C0593a address, Proxy proxy, InetSocketAddress socketAddress) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(socketAddress, "socketAddress");
        this.f6560a = address;
        this.f6561b = proxy;
        this.f6562c = socketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (Intrinsics.areEqual(c0Var.f6560a, this.f6560a) && Intrinsics.areEqual(c0Var.f6561b, this.f6561b) && Intrinsics.areEqual(c0Var.f6562c, this.f6562c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6562c.hashCode() + ((this.f6561b.hashCode() + ((this.f6560a.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f6562c + '}';
    }
}
