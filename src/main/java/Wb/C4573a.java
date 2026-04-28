package wb;

import J9.A;
import W9.q;
import com.bytedance.applog.game.GameReportHelper;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: renamed from: wb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4573a extends FunctionReferenceImpl implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4573a f38630a = new C4573a(3, C4574b.class, GameReportHelper.REGISTER, "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C4574b c4574b = (C4574b) obj;
        InterfaceC4578f interfaceC4578f = (InterfaceC4578f) obj2;
        long j = c4574b.f38631a;
        A a3 = A.f4453a;
        if (j <= 0) {
            ((C4577e) interfaceC4578f).f38650e = a3;
        } else {
            j6.b bVar = new j6.b(17, interfaceC4578f, c4574b);
            Intrinsics.checkNotNull(interfaceC4578f, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            C4577e c4577e = (C4577e) interfaceC4578f;
            N9.i iVar = c4577e.f38646a;
            c4577e.f38648c = AbstractC4133C.o(iVar).e(j, bVar, iVar);
        }
        return a3;
    }
}
