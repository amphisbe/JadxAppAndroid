package tc;

import M4.l;
import Pb.C;
import Pb.M;
import Pb.N;
import Pb.Q;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f37705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public nc.a f37706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N f37707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q f37708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public N f37709i;

    public e(a param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.f37705e = param;
        jc.f fVar = jc.f.f33539g;
        nc.a aVar = fVar.f33542c;
        Intrinsics.checkNotNullExpressionValue(aVar, "getConverter(...)");
        this.f37706f = aVar;
        if (fVar.f33540a == null) {
            fVar.f33540a = new N(new M());
        }
        N n10 = fVar.f33540a;
        Intrinsics.checkNotNullExpressionValue(n10, "getOkHttpClient(...)");
        this.f37707g = n10;
    }

    public final void M(Map headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        a aVar = this.f37705e;
        for (Map.Entry entry : headers.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (aVar.f37694b == null) {
                aVar.f37694b = new C(0);
            }
            aVar.f37694b.a(str, str2);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type R of rxhttp.wrapper.param.RxHttp");
    }

    public final void N(boolean z3) {
        this.f37705e.f37699g = z3;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type R of rxhttp.wrapper.param.RxHttp");
    }

    public final void O() {
        lc.e cacheMode = lc.e.f34282a;
        Intrinsics.checkNotNullParameter(cacheMode, "cacheMode");
        this.f37705e.f37696d.f34289c = cacheMode;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type R of rxhttp.wrapper.param.RxHttp");
    }

    public final void P(nc.a converter) {
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.f37706f = converter;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type R of rxhttp.wrapper.param.RxHttp");
    }
}
