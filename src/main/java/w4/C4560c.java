package w4;

import android.content.Intent;
import android.view.View;
import androidx.view.MutableLiveData;
import b4.U1;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.data.PointRaceData;
import com.example.shortsky.model.PointRuleInfoModel;
import com.example.shortsky.modules.point.PointInfoActivity;
import com.example.shortsky.modules.point.PointRaceActivity;
import com.example.shortsky.modules.point.PointRuleActivity;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import n7.C4041c;

/* JADX INFO: renamed from: w4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4560c implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PointRaceActivity f38481b;

    public /* synthetic */ C4560c(PointRaceActivity pointRaceActivity, int i7) {
        this.f38480a = i7;
        this.f38481b = pointRaceActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W9.l
    public final Object invoke(Object obj) {
        PointRaceData.RecordInfo recordData;
        J9.A a3 = J9.A.f4453a;
        PointRaceActivity this$0 = this.f38481b;
        switch (this.f38480a) {
            case 0:
                int i7 = PointRaceActivity.f19356e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (!((List) obj).isEmpty()) {
                    StateLayout.g(((U1) this$0.j()).f10996t);
                } else {
                    StateLayout.h(((U1) this$0.j()).f10996t);
                }
                break;
            case 1:
                View it = (View) obj;
                int i9 = PointRaceActivity.f19356e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                C4041c c4041c = PointRuleActivity.f19358f;
                PointRuleInfoModel model = this$0.l().f38517s;
                c4041c.getClass();
                Intrinsics.checkNotNullParameter(this$0, "context");
                Intrinsics.checkNotNullParameter(model, "model");
                C4041c.n(this$0, 0, model);
                break;
            case 2:
                View it2 = (View) obj;
                int i10 = PointRaceActivity.f19356e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                PointRuleActivity.f19358f.getClass();
                Intrinsics.checkNotNullParameter(this$0, "context");
                C4041c.n(this$0, 1, null);
                break;
            case 3:
                View it3 = (View) obj;
                int i11 = PointRaceActivity.f19356e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it3, "it");
                PointRaceData pointRaceData = this$0.l().f38503c;
                if (pointRaceData != null && (recordData = pointRaceData.getRecord()) != null) {
                    PointInfoActivity.f19353e.getClass();
                    Intrinsics.checkNotNullParameter(this$0, "context");
                    Intrinsics.checkNotNullParameter(recordData, "recordData");
                    J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[]{new J9.j("recordData", recordData)}, 1);
                    Intent intent = new Intent(this$0, (Class<?>) PointInfoActivity.class);
                    if (jVarArr.length != 0) {
                        com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                    }
                    this$0.startActivity(intent);
                }
                break;
            default:
                View it4 = (View) obj;
                int i12 = PointRaceActivity.f19356e;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it4, "it");
                l lVarL = this$0.l();
                boolean zAreEqual = Intrinsics.areEqual(lVarL.f38512n.getValue(), Boolean.TRUE);
                MutableLiveData mutableLiveData = lVarL.f38504d;
                if (!zAreEqual) {
                    T value = mutableLiveData.getValue();
                    Intrinsics.checkNotNull(value);
                    new x4.e(lVarL.f38514p, (String) value, lVarL.f38513o, !lVarL.f38508h).q();
                } else {
                    T value2 = mutableLiveData.getValue();
                    Intrinsics.checkNotNull(value2);
                    new x4.b((String) value2).q();
                }
                break;
        }
        return a3;
    }
}
