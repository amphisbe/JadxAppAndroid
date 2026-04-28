package E4;

import com.example.shortsky.data.FireflyTaskInfoData;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class K extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W9.a f2176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P9.j f2177e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public K(String str, String str2, W9.a aVar, W9.l lVar, N9.d dVar) {
        super(3, dVar);
        this.f2174b = str;
        this.f2175c = str2;
        this.f2176d = aVar;
        this.f2177e = (P9.j) lVar;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [P9.j, W9.l] */
    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = this.f2175c;
        ?? r42 = this.f2177e;
        return new K(this.f2174b, str, this.f2176d, r42, (N9.d) obj3).invokeSuspend(J9.A.f4453a);
    }

    /* JADX WARN: Type inference failed for: r7v7, types: [P9.j, W9.l] */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        FireflyTaskInfoData.FireflyTaskInfo fireflyTaskInfo;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f2173a;
        String str = this.f2174b;
        if (i7 == 0) {
            I4.d.u(obj);
            Map mapC = K9.F.C(new J9.j("firefly_task_id", str), new J9.j("type", this.f2175c));
            K9.w wVar = K9.w.f4882a;
            nc.a aVarB = V3.b.b();
            W3.c cVar = W3.c.f8090a;
            tc.f fVarL = AbstractC4549a.l("/mobile.renwu/firefly_task_status", new Object[0], true, aVarB, mapC);
            Type typeP = com.applovin.impl.N.p(fVarL, "", wVar, FireflyTaskInfoData.class, "type");
            Type type = wc.d.c(typeP);
            if (type == null) {
                type = typeP;
            }
            Intrinsics.checkNotNullParameter(type, "type");
            uc.a aVar2 = new V3.a(new Type[]{type});
            if (!Intrinsics.areEqual(type, typeP)) {
                aVar2 = new C4227c(aVar2, 6);
            }
            C3578c c3578cZ = M4.l.z(P4.f.J(fVarL, aVar2), 2L);
            W3.b bVar = new W3.b(1, cVar);
            this.f2173a = 1;
            obj = M4.l.J(c3578cZ, bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                if (i7 != 2 && i7 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
                return J9.A.f4453a;
            }
            I4.d.u(obj);
        }
        FireflyTaskInfoData fireflyTaskInfoData = (FireflyTaskInfoData) obj;
        W9.a aVar3 = this.f2176d;
        if (fireflyTaskInfoData == null || (fireflyTaskInfo = fireflyTaskInfoData.getFireflyTaskInfo()) == null) {
            aVar3.invoke();
        } else {
            int taskType = fireflyTaskInfo.getTaskType();
            ?? r7 = this.f2177e;
            if (taskType == 1) {
                this.f2173a = 2;
                if (C0404b.c(str, r7, this) == aVar) {
                    return aVar;
                }
            } else if (fireflyTaskInfo.getTaskCount() == fireflyTaskInfo.getTaskCompleteCount()) {
                this.f2173a = 3;
                if (C0404b.c(str, r7, this) == aVar) {
                    return aVar;
                }
            } else {
                aVar3.invoke();
            }
        }
        return J9.A.f4453a;
    }
}
