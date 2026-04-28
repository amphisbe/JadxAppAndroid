package q3;

import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.formal.shortsky.R;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;
import ob.M;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f36238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HttpTransaction f36239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f36240d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(y yVar, HttpTransaction httpTransaction, boolean z3, N9.d dVar) {
        super(2, dVar);
        this.f36238b = yVar;
        this.f36239c = httpTransaction;
        this.f36240d = z3;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new u(this.f36238b, this.f36239c, this.f36240d, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f36237a;
        D9.d dVar = null;
        y yVar = this.f36238b;
        if (i7 == 0) {
            I4.d.u(obj);
            D9.d dVar2 = yVar.H;
            if (dVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payloadBinding");
                dVar2 = null;
            }
            ((CircularProgressIndicator) dVar2.f1538c).setVisibility(0);
            EnumC4255a enumC4255aL = yVar.l();
            this.f36237a = 1;
            obj = AbstractC4133C.G(M.f35587a, new v(enumC4255aL, this.f36239c, this.f36240d, yVar, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        List bodyItems = (List) obj;
        if (bodyItems.isEmpty()) {
            D9.d dVar3 = yVar.H;
            if (dVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payloadBinding");
                dVar3 = null;
            }
            ((TextView) dVar3.f1536a).setText(yVar.l() == EnumC4255a.f36195b ? yVar.getString(R.string.chucker_response_is_empty) : yVar.getString(R.string.chucker_request_is_empty));
            ((Group) dVar3.f1537b).setVisibility(0);
            ((RecyclerView) dVar3.f1539d).setVisibility(8);
        } else {
            n nVar = yVar.f36259I;
            nVar.getClass();
            Intrinsics.checkNotNullParameter(bodyItems, "bodyItems");
            ArrayList arrayList = nVar.j;
            int size = arrayList.size();
            arrayList.clear();
            arrayList.addAll(bodyItems);
            nVar.notifyItemRangeRemoved(0, size);
            nVar.notifyItemRangeInserted(0, arrayList.size());
            D9.d dVar4 = yVar.H;
            if (dVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payloadBinding");
                dVar4 = null;
            }
            ((Group) dVar4.f1537b).setVisibility(8);
            ((RecyclerView) dVar4.f1539d).setVisibility(0);
        }
        yVar.requireActivity().invalidateOptionsMenu();
        D9.d dVar5 = yVar.H;
        if (dVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payloadBinding");
        } else {
            dVar = dVar5;
        }
        ((CircularProgressIndicator) dVar.f1538c).setVisibility(8);
        return J9.A.f4453a;
    }
}
