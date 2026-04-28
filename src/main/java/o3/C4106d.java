package o3;

import J9.A;
import R0.G;
import android.content.Context;
import android.util.LongSparseArray;
import com.chuckerteam.chucker.internal.support.ClearDatabaseService;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: o3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4106d extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ClearDatabaseService f35382b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4106d(ClearDatabaseService clearDatabaseService, N9.d dVar) {
        super(2, dVar);
        this.f35382b = clearDatabaseService;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C4106d(this.f35382b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C4106d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f35381a;
        if (i7 == 0) {
            I4.d.u(obj);
            G g10 = com.facebook.appevents.i.f19518c;
            if (g10 == null) {
                throw new IllegalStateException("You can't access the transaction repository if you don't initialize it!");
            }
            this.f35381a = 1;
            if (g10.g(this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        LongSparseArray longSparseArray = o.f35404c;
        synchronized (longSparseArray) {
            longSparseArray.clear();
            o.f35405d.clear();
        }
        Context applicationContext = this.f35382b.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        new o(applicationContext).f35407b.cancel(1138);
        return A.f4453a;
    }
}
