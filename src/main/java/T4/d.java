package t4;

import E4.C0404b;
import J9.A;
import P9.j;
import W9.p;
import com.example.shortsky.model.RewardTaskModel;
import com.example.shortsky.model.RightFloatItemModel;
import d.AbstractActivityC3295p;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RightFloatItemModel f37441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC3295p f37442b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(RightFloatItemModel rightFloatItemModel, AbstractActivityC3295p abstractActivityC3295p, N9.d dVar) {
        super(2, dVar);
        this.f37441a = rightFloatItemModel;
        this.f37442b = abstractActivityC3295p;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new d(this.f37441a, this.f37442b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((InterfaceC4131A) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        dVar.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        ArrayList arrayList = h.f37455g;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(this.f37441a.getTaskKey(), ((RewardTaskModel) next).getTid())) {
                    break;
                }
            }
            RewardTaskModel rewardTaskModel = (RewardTaskModel) next;
            if (rewardTaskModel != null) {
                C0404b.g(this.f37442b, rewardTaskModel);
            }
        }
        return A.f4453a;
    }
}
