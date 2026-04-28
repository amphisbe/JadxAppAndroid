package O3;

import E4.b0;
import J9.A;
import K9.F;
import K9.w;
import M4.l;
import P9.j;
import W9.p;
import com.applovin.impl.N;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import pa.C4227c;
import tc.f;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J9.j[] f6106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J9.j[] f6107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f6111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f6112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f6113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f6114i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f6115l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f6116m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, double d9, String str2, String str3, String str4, String str5, String str6, String str7, N9.d dVar) {
        super(2, dVar);
        this.f6111f = str;
        this.f6112g = d9;
        this.f6113h = str2;
        this.f6114i = str3;
        this.j = str4;
        this.k = str5;
        this.f6115l = str6;
        this.f6116m = str7;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new b(this.f6111f, this.f6112g, this.f6113h, this.f6114i, this.j, this.k, this.f6115l, this.f6116m, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        J9.j[] jVarArr;
        String str;
        int i7;
        J9.j[] jVarArr2;
        int i9 = 6;
        O9.a aVar = O9.a.f6161a;
        int i10 = this.f6110e;
        double d9 = this.f6112g;
        if (i10 == 0) {
            I4.d.u(obj);
            jVarArr = new J9.j[10];
            jVarArr[0] = new J9.j("event_id", this.f6111f);
            jVarArr[1] = new J9.j("revenue", new Double(d9));
            jVarArr[2] = new J9.j("country_code", this.f6113h);
            jVarArr[3] = new J9.j("network_name", this.f6114i);
            jVarArr[4] = new J9.j("user_segment", this.j);
            jVarArr[5] = new J9.j("ad_unit_id", this.k);
            jVarArr[6] = new J9.j("ad_unit_name", this.f6115l);
            jVarArr[7] = new J9.j("format", this.f6116m);
            b0 b0Var = b0.f2232a;
            this.f6106a = jVarArr;
            this.f6107b = jVarArr;
            str = "idfa";
            this.f6108c = "idfa";
            i7 = 8;
            this.f6109d = 8;
            this.f6110e = 1;
            obj = b0.e(this);
            if (obj == aVar) {
                return aVar;
            }
            jVarArr2 = jVarArr;
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
                return A.f4453a;
            }
            i7 = this.f6109d;
            str = this.f6108c;
            jVarArr = this.f6107b;
            jVarArr2 = this.f6106a;
            I4.d.u(obj);
        }
        CharSequence charSequence = (CharSequence) obj;
        if (charSequence.length() == 0) {
            charSequence = "0";
        }
        jVarArr[i7] = new J9.j(str, charSequence);
        jVarArr2[9] = new J9.j("all_revenue", new Double(d9));
        Map mapC = F.C(jVarArr2);
        A4.e eVar = new A4.e(19);
        w wVar = w.f4882a;
        f fVarL = AbstractC4549a.l("/mobile.ad/watch_ad_revenue", new Object[0], true, V3.b.b(), mapC);
        Type typeP = N.p(fVarL, "", wVar, Object.class, "type");
        Type type = wc.d.c(typeP);
        if (type == null) {
            type = typeP;
        }
        Intrinsics.checkNotNullParameter(type, "type");
        uc.a aVar2 = new V3.a(new Type[]{type});
        if (!Intrinsics.areEqual(type, typeP)) {
            aVar2 = new C4227c(aVar2, i9);
        }
        C3578c c3578cZ = l.z(P4.f.J(fVarL, aVar2), 2L);
        W3.b bVar = new W3.b(1, eVar);
        this.f6106a = null;
        this.f6107b = null;
        this.f6108c = null;
        this.f6110e = 2;
        if (l.J(c3578cZ, bVar, this) == aVar) {
            return aVar;
        }
        return A.f4453a;
    }
}
