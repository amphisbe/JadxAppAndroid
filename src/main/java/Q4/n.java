package q4;

import J9.A;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.InviteKolSubsidiesModel;
import com.formal.shortsky.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import n7.C4040b;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f36297b;

    public /* synthetic */ n(s sVar, int i7) {
        this.f36296a = i7;
        this.f36297b = sVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        A a3 = A.f4453a;
        s this$0 = this.f36297b;
        switch (this.f36296a) {
            case 0:
                StateLayout onRefresh = (StateLayout) obj;
                C4040b c4040b = s.f36305I;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new p(this$0, null), 3);
                break;
            default:
                r3.d dVar = (r3.d) obj;
                C4040b c4040b2 = s.f36305I;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", InviteKolSubsidiesModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(InviteKolSubsidiesModel.class), new C4268e(2, 6));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(InviteKolSubsidiesModel.class), new C4268e(2, 7));
                }
                dVar.o(new int[]{R.id.item}, new A4.h(7, this$0, dVar));
                break;
        }
        return a3;
    }
}
