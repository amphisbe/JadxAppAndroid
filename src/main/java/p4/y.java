package p4;

import E4.l0;
import K9.F;
import b4.AbstractC0904i2;
import com.applovin.impl.N;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.data.DramaData;
import com.example.shortsky.data.HomeRecommendData;
import e4.C3353a;
import h1.C3578c;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4201B f36021b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(C4201B c4201b, N9.d dVar) {
        super(2, dVar);
        this.f36021b = c4201b;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new y(this.f36021b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f36020a;
        C4201B c4201b = this.f36021b;
        if (i7 == 0) {
            I4.d.u(obj);
            c4201b.getClass();
            w wVar = new w(c4201b, 5);
            F.x();
            K9.x xVar = K9.x.f4883a;
            K9.w wVar2 = K9.w.f4882a;
            tc.f fVarK = AbstractC4549a.k("/mobile.recommend/", new Object[0], true, V3.b.b(), xVar);
            Type typeP = N.p(fVarK, "", wVar2, HomeRecommendData.class, "type");
            Type type = wc.d.c(typeP);
            if (type == null) {
                type = typeP;
            }
            Intrinsics.checkNotNullParameter(type, "type");
            uc.a aVar2 = new V3.a(new Type[]{type});
            if (!Intrinsics.areEqual(type, typeP)) {
                aVar2 = new C4227c(aVar2, 6);
            }
            C3578c c3578cZ = M4.l.z(P4.f.J(fVarK, aVar2), 2L);
            W3.b bVar = new W3.b(1, wVar);
            this.f36020a = 1;
            obj = M4.l.J(c3578cZ, bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        HomeRecommendData homeRecommendData = (HomeRecommendData) obj;
        if (homeRecommendData != null) {
            List<DramaData> shortDramaList = homeRecommendData.getShortDramaList();
            ArrayList models = new ArrayList(K9.q.k0(shortDramaList, 10));
            Iterator<T> it = shortDramaList.iterator();
            while (it.hasNext()) {
                models.add(((DramaData) it.next()).toVideoModel());
            }
            l0.f2296d.setValue(models);
            C3353a c3353a = c4201b.H;
            if (c3353a != null) {
                Intrinsics.checkNotNullParameter(models, "models");
                Intrinsics.checkNotNullParameter(models, "<this>");
                List listE1 = K9.t.e1(models);
                Collections.shuffle(listE1);
                c3353a.f31413s = listE1;
                c3353a.notifyDataSetChanged();
            }
            PageRefreshLayout.I(((AbstractC0904i2) c4201b.m()).f11319s, false, 3);
            c4201b.f35974J = false;
        }
        c4201b.getClass();
        return J9.A.f4453a;
    }
}
