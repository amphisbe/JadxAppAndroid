package p3;

import C1.C0357c;
import C1.C0358d;
import C1.F;
import C1.z;
import R0.G;
import android.os.CancellationSignal;
import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import androidx.view.Transformations;
import androidx.view.ViewModel;
import com.chuckerteam.chucker.internal.data.room.ChuckerDatabase;
import com.chuckerteam.chucker.internal.data.room.ChuckerDatabase_Impl;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import n3.C4015c;
import n3.CallableC4013a;
import ob.AbstractC4133C;
import ob.AbstractC4167w;
import ob.C4136a0;
import ob.C4155k;
import ob.X;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f35968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LiveData f35969b;

    public p() {
        MutableLiveData mutableLiveData = new MutableLiveData("");
        this.f35968a = mutableLiveData;
        this.f35969b = Transformations.switchMap(mutableLiveData, new X(1));
    }

    public static Object a(P9.c frame) {
        G g10 = com.facebook.appevents.i.f19518c;
        if (g10 == null) {
            throw new IllegalStateException("You can't access the transaction repository if you don't initialize it!");
        }
        C4015c c4015cP = ((ChuckerDatabase) g10.f6803b).p();
        c4015cP.getClass();
        z zVarA = z.a(0, "SELECT * FROM transactions");
        CancellationSignal cancellationSignal = new CancellationSignal();
        CallableC4013a callableC4013a = new CallableC4013a(c4015cP, zVarA, 2);
        ChuckerDatabase_Impl chuckerDatabase_Impl = (ChuckerDatabase_Impl) c4015cP.f34895b;
        if (chuckerDatabase_Impl.l() && chuckerDatabase_Impl.g().getWritableDatabase().n()) {
            return callableC4013a.call();
        }
        if (frame.getContext().get(F.f743a) != null) {
            throw new ClassCastException();
        }
        Map map = chuckerDatabase_Impl.k;
        Object objN = map.get("QueryDispatcher");
        if (objN == null) {
            Executor executor = chuckerDatabase_Impl.f817b;
            if (executor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
                executor = null;
            }
            objN = AbstractC4133C.n(executor);
            map.put("QueryDispatcher", objN);
        }
        Intrinsics.checkNotNull(objN, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        C4155k c4155k = new C4155k(1, fc.a.t(frame));
        c4155k.s();
        c4155k.u(new C0357c(0, cancellationSignal, AbstractC4133C.w(C4136a0.f35607a, (AbstractC4167w) objN, null, new C0358d(callableC4013a, c4155k, null), 2)));
        Object objR = c4155k.r();
        if (objR == O9.a.f6161a) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }
}
