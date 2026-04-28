package z4;

import J9.A;
import W9.p;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.modules.search.SearchActivity;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchActivity f39914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StateLayout f39915c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(SearchActivity searchActivity, StateLayout stateLayout, N9.d dVar) {
        super(2, dVar);
        this.f39914b = searchActivity;
        this.f39915c = stateLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new e(this.f39914b, this.f39915c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f39913a;
        SearchActivity searchActivity = this.f39914b;
        if (i7 == 0) {
            I4.d.u(obj);
            k kVarL = searchActivity.l();
            this.f39913a = 1;
            obj = kVarL.d(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StateLayout stateLayout = this.f39915c;
        if (zBooleanValue) {
            StateLayout.g(stateLayout);
            int i9 = SearchActivity.f19370e;
            searchActivity.u(false);
        } else {
            StateLayout.i(stateLayout);
        }
        return A.f4453a;
    }
}
