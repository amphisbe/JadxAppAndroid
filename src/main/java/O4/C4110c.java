package o4;

import J9.A;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.model.FeedbackHistoryModel;
import com.example.shortsky.modules.help.FeedbackDetailsActivity;
import com.example.shortsky.modules.help.FeedbackHistoryActivity;
import com.formal.shortsky.R;
import i4.C3674e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import n7.C4041c;

/* JADX INFO: renamed from: o4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4110c implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FeedbackHistoryActivity f35437b;

    public /* synthetic */ C4110c(FeedbackHistoryActivity feedbackHistoryActivity, int i7) {
        this.f35436a = i7;
        this.f35437b = feedbackHistoryActivity;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        A a3 = A.f4453a;
        FeedbackHistoryActivity this$0 = this.f35437b;
        switch (this.f35436a) {
            case 0:
                r3.d dVar = (r3.d) obj;
                int i7 = FeedbackHistoryActivity.f19325d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", FeedbackHistoryModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(FeedbackHistoryModel.class), new C3674e(2, 12));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(FeedbackHistoryModel.class), new C3674e(2, 13));
                }
                dVar.o(new int[]{R.id.item}, new C4110c(this$0, 1));
                break;
            default:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).getClass();
                int i9 = FeedbackHistoryActivity.f19325d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                FeedbackHistoryModel feedbackHistoryModel = (FeedbackHistoryModel) onClick.r();
                C4041c c4041c = FeedbackDetailsActivity.f19322e;
                int id = feedbackHistoryModel.getId();
                c4041c.getClass();
                C4041c.m(this$0, id);
                break;
        }
        return a3;
    }
}
