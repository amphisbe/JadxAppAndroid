package Ub;

import Pb.G;
import Pb.H;
import Pb.Q;
import Pb.X;
import Tb.j;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f7887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f7888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Tb.e f7890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q f7891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7895i;

    public g(j call, ArrayList interceptors, int i7, Tb.e eVar, Q request, int i9, int i10, int i11) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(request, "request");
        this.f7887a = call;
        this.f7888b = interceptors;
        this.f7889c = i7;
        this.f7890d = eVar;
        this.f7891e = request;
        this.f7892f = i9;
        this.f7893g = i10;
        this.f7894h = i11;
    }

    public static g a(g gVar, int i7, Tb.e eVar, Q q10, int i9) {
        if ((i9 & 1) != 0) {
            i7 = gVar.f7889c;
        }
        int i10 = i7;
        if ((i9 & 2) != 0) {
            eVar = gVar.f7890d;
        }
        Tb.e eVar2 = eVar;
        if ((i9 & 4) != 0) {
            q10 = gVar.f7891e;
        }
        Q request = q10;
        int i11 = gVar.f7892f;
        int i12 = gVar.f7893g;
        int i13 = gVar.f7894h;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        return new g(gVar.f7887a, gVar.f7888b, i10, eVar2, request, i11, i12, i13);
    }

    public final X b(Q request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ArrayList arrayList = this.f7888b;
        int size = arrayList.size();
        int i7 = this.f7889c;
        if (i7 >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.f7895i++;
        Tb.e eVar = this.f7890d;
        if (eVar != null) {
            if (!eVar.f7629c.b(request.f6504a)) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i7 - 1) + " must retain the same host and port").toString());
            }
            if (this.f7895i != 1) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i7 - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i9 = i7 + 1;
        g gVarA = a(this, i9, null, request, 58);
        H h9 = (H) arrayList.get(i7);
        X xIntercept = h9.intercept(gVarA);
        if (xIntercept == null) {
            throw new NullPointerException("interceptor " + h9 + " returned null");
        }
        if (eVar != null && i9 < arrayList.size() && gVarA.f7895i != 1) {
            throw new IllegalStateException(("network interceptor " + h9 + " must call proceed() exactly once").toString());
        }
        if (xIntercept.f6534g != null) {
            return xIntercept;
        }
        throw new IllegalStateException(("interceptor " + h9 + " returned a response with no body").toString());
    }
}
