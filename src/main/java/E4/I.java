package E4;

import androidx.view.LifecycleOwner;
import b4.p3;
import b4.t3;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.data.JinbiInfoData;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.hjq.toast.Toaster;
import com.jeremyliao.liveeventbus.LiveEventBus;
import d.AbstractActivityC3295p;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import v4.C4520D;

/* JADX INFO: loaded from: classes2.dex */
public final class I extends P9.j implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LifecycleOwner f2166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2167f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(AbstractActivityC3295p abstractActivityC3295p, JinbiInfoData jinbiInfoData, x4.m mVar, W9.a aVar, N9.d dVar) {
        super(3, dVar);
        this.f2162a = 0;
        this.f2164c = abstractActivityC3295p;
        this.f2165d = jinbiInfoData;
        this.f2166e = mVar;
        this.f2167f = aVar;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f2162a) {
            case 0:
                return new I((AbstractActivityC3295p) this.f2164c, (JinbiInfoData) this.f2165d, (x4.m) this.f2166e, (W9.a) this.f2167f, (N9.d) obj3).invokeSuspend(J9.A.f4453a);
            case 1:
                t8.f fVar = (t8.f) this.f2167f;
                return new I((r3.d) this.f2165d, (v4.x) this.f2166e, fVar, (N9.d) obj3, 1).invokeSuspend(J9.A.f4453a);
            default:
                t8.f fVar2 = (t8.f) this.f2167f;
                return new I((r3.d) this.f2165d, (C4520D) this.f2166e, fVar2, (N9.d) obj3, 2).invokeSuspend(J9.A.f4453a);
        }
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.f2162a) {
            case 0:
                O9.a aVar = O9.a.f6161a;
                int i7 = this.f2163b;
                if (i7 == 0) {
                    I4.d.u(obj);
                    this.f2163b = 1;
                    if (C0404b.b((AbstractActivityC3295p) this.f2164c, (JinbiInfoData) this.f2165d, (x4.m) this.f2166e, (W9.a) this.f2167f, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                return J9.A.f4453a;
            case 1:
                O9.a aVar2 = O9.a.f6161a;
                int i9 = this.f2163b;
                if (i9 == 0) {
                    I4.d.u(obj);
                    ArrayList arrayListF = ((r3.d) this.f2165d).f();
                    l0 l0Var = l0.f2293a;
                    this.f2164c = arrayListF;
                    this.f2163b = 1;
                    Object objA = l0Var.a(arrayListF, this);
                    if (objA == aVar2) {
                        return aVar2;
                    }
                    arrayList = arrayListF;
                    obj = objA;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    arrayList = (ArrayList) this.f2164c;
                    I4.d.u(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    v4.x xVar = (v4.x) this.f2166e;
                    ShapeRecyclerView rv = ((p3) xVar.m()).f11478s;
                    Intrinsics.checkNotNullExpressionValue(rv, "rv");
                    fc.a.r(rv).removeAll(K9.t.g1(arrayList));
                    ShapeRecyclerView rv2 = ((p3) xVar.m()).f11478s;
                    Intrinsics.checkNotNullExpressionValue(rv2, "rv");
                    fc.a.n(rv2).notifyDataSetChanged();
                    xVar.w();
                    ((t8.f) this.f2167f).c();
                    Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("remove_success"));
                    xVar.t();
                    ShapeRecyclerView rv3 = ((p3) xVar.m()).f11478s;
                    Intrinsics.checkNotNullExpressionValue(rv3, "rv");
                    if (fc.a.r(rv3).isEmpty()) {
                        PageRefreshLayout.J(((p3) xVar.m()).f11477r);
                    }
                    LiveEventBus.get("collect_history").post(Boolean.TRUE);
                }
                return J9.A.f4453a;
            default:
                O9.a aVar3 = O9.a.f6161a;
                int i10 = this.f2163b;
                if (i10 == 0) {
                    I4.d.u(obj);
                    ArrayList arrayListF2 = ((r3.d) this.f2165d).f();
                    l0 l0Var2 = l0.f2293a;
                    this.f2164c = arrayListF2;
                    this.f2163b = 1;
                    Object objB = l0Var2.b(arrayListF2, this);
                    if (objB == aVar3) {
                        return aVar3;
                    }
                    arrayList2 = arrayListF2;
                    obj = objB;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    arrayList2 = (ArrayList) this.f2164c;
                    I4.d.u(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    C4520D c4520d = (C4520D) this.f2166e;
                    ShapeRecyclerView rv4 = ((t3) c4520d.m()).f11576s;
                    Intrinsics.checkNotNullExpressionValue(rv4, "rv");
                    fc.a.r(rv4).removeAll(K9.t.g1(arrayList2));
                    ShapeRecyclerView rv5 = ((t3) c4520d.m()).f11576s;
                    Intrinsics.checkNotNullExpressionValue(rv5, "rv");
                    fc.a.n(rv5).notifyDataSetChanged();
                    c4520d.u();
                    ((t8.f) this.f2167f).c();
                    Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("remove_success"));
                    c4520d.t();
                    ShapeRecyclerView rv6 = ((t3) c4520d.m()).f11576s;
                    Intrinsics.checkNotNullExpressionValue(rv6, "rv");
                    if (fc.a.r(rv6).isEmpty()) {
                        PageRefreshLayout.J(((t3) c4520d.m()).f11575r);
                    }
                    LiveEventBus.get("play_history").post(Boolean.TRUE);
                }
                return J9.A.f4453a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(r3.d dVar, P3.d dVar2, t8.f fVar, N9.d dVar3, int i7) {
        super(3, dVar3);
        this.f2162a = i7;
        this.f2165d = dVar;
        this.f2166e = dVar2;
        this.f2167f = fVar;
    }
}
