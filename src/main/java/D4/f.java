package D4;

import J9.A;
import K9.F;
import W9.q;
import com.applovin.impl.N;
import com.example.shortsky.data.AccountDetailData;
import com.example.shortsky.model.WithdrawItemModel;
import com.example.shortsky.model.WithdrawModel;
import com.example.shortsky.modules.withdraw.WithdrawActivity;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Map;
import k4.w;
import kotlin.jvm.internal.Intrinsics;
import pa.C4227c;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends P9.j implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WithdrawActivity f1440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WithdrawItemModel f1442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f1443e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(WithdrawActivity withdrawActivity, String str, WithdrawItemModel withdrawItemModel, String str2, N9.d dVar) {
        super(3, dVar);
        this.f1440b = withdrawActivity;
        this.f1441c = str;
        this.f1442d = withdrawItemModel;
        this.f1443e = str2;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new f(this.f1440b, this.f1441c, this.f1442d, this.f1443e, (N9.d) obj3).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        boolean z3 = false;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f1439a;
        String str = this.f1441c;
        WithdrawActivity withdrawActivity = this.f1440b;
        if (i7 == 0) {
            I4.d.u(obj);
            w wVar = (w) withdrawActivity.f19382e.getValue();
            this.f1439a = 1;
            wVar.getClass();
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Map mapB = F.B(new J9.j("platform", lowerCase));
            K9.w wVar2 = K9.w.f4882a;
            nc.a aVarB = V3.b.b();
            W3.c cVar = W3.c.f8090a;
            tc.f fVarL = AbstractC4549a.l("/v1.account/detail", new Object[0], true, aVarB, mapB);
            Type typeP = N.p(fVarL, "", wVar2, AccountDetailData.class, "type");
            Type type = wc.d.c(typeP);
            if (type == null) {
                type = typeP;
            }
            Intrinsics.checkNotNullParameter(type, "type");
            uc.a aVar2 = new V3.a(new Type[]{type});
            if (!Intrinsics.areEqual(type, typeP)) {
                aVar2 = new C4227c(aVar2, 6);
            }
            obj = M4.l.J(M4.l.z(P4.f.J(fVarL, aVar2), 2L), new W3.b(1, cVar), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        WithdrawModel.Companion companion = WithdrawModel.INSTANCE;
        WithdrawItemModel withdrawItemModel = this.f1442d;
        WithdrawModel model = companion.create(withdrawItemModel.getPlatform(), str, this.f1443e, (AccountDetailData) obj);
        if (model != null) {
            int i9 = l4.c.f34128A;
            A4.h confirmFun = new A4.h(2, withdrawActivity, withdrawItemModel);
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(confirmFun, "confirmFun");
            if (model.getShowName() && model.getName().length() == 0) {
                z3 = true;
            }
            ((model.getId() == 0 || z3) ? new l4.c(model, confirmFun) : new l4.e(model, confirmFun)).q();
        }
        return A.f4453a;
    }
}
