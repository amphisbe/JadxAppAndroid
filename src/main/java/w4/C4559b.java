package w4;

import E4.C0420s;
import E4.b0;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.model.PointRaceTaskModel;
import com.example.shortsky.modules.invite.InviteFriendsActivity;
import com.example.shortsky.modules.point.PointRaceActivity;
import com.example.shortsky.modules.point.PointTaskActivity;
import com.formal.shortsky.R;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import n4.C4019d;
import ob.AbstractC4133C;
import q4.C4268e;

/* JADX INFO: renamed from: w4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4559b implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PointRaceActivity f38479b;

    public /* synthetic */ C4559b(PointRaceActivity pointRaceActivity, int i7) {
        this.f38478a = i7;
        this.f38479b = pointRaceActivity;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        int i7 = 2;
        J9.A a3 = J9.A.f4453a;
        PointRaceActivity this$0 = this.f38479b;
        switch (this.f38478a) {
            case 0:
                StateLayout onRefresh = (StateLayout) obj;
                int i9 = PointRaceActivity.f19356e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new C4562e(this$0, null), 3);
                break;
            case 1:
                r3.d dVar = (r3.d) obj;
                int i10 = PointRaceActivity.f19356e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", PointRaceTaskModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(PointRaceTaskModel.class), new C4268e(2, 28));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(PointRaceTaskModel.class), new C4268e(2, 29));
                }
                dVar.o(new int[]{R.id.receive}, new C4559b(this$0, i7));
                break;
            default:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).getClass();
                int i11 = PointRaceActivity.f19356e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                PointRaceTaskModel pointRaceTaskModel = (PointRaceTaskModel) onClick.r();
                if (!pointRaceTaskModel.isDone()) {
                    String type = pointRaceTaskModel.getType();
                    if (Intrinsics.areEqual(type, "invite")) {
                        J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[0], 0);
                        Intent intent = new Intent(this$0, (Class<?>) InviteFriendsActivity.class);
                        if (jVarArr.length != 0) {
                            com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                        }
                        if (this$0 == null) {
                            com.bumptech.glide.d.f0(intent);
                        }
                        this$0.startActivity(intent);
                    } else if (Intrinsics.areEqual(type, PointRaceTaskModel.TYPE_TASK)) {
                        C4019d c4019d = PointTaskActivity.f19362g;
                        long j = this$0.l().f38509i;
                        c4019d.getClass();
                        Intrinsics.checkNotNullParameter(this$0, "context");
                        J9.j[] jVarArr2 = (J9.j[]) Arrays.copyOf(new J9.j[]{new J9.j("reTime", Long.valueOf(j))}, 1);
                        Intent intent2 = new Intent(this$0, (Class<?>) PointTaskActivity.class);
                        if (jVarArr2.length != 0) {
                            com.bumptech.glide.d.A0(intent2, (J9.j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
                        }
                        this$0.startActivity(intent2);
                    }
                } else {
                    b0.p(new C0420s(9, this$0, pointRaceTaskModel));
                }
                break;
        }
        return a3;
    }
}
