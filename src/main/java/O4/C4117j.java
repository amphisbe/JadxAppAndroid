package o4;

import J9.A;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import b4.X2;
import com.example.shortsky.model.FeedbackImageModel;
import com.example.shortsky.modules.help.SubmitFeedbackActivity;
import com.formal.shortsky.R;
import i4.C3674e;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import n6.C4034b;

/* JADX INFO: renamed from: o4.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4117j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SubmitFeedbackActivity f35453b;

    public /* synthetic */ C4117j(SubmitFeedbackActivity submitFeedbackActivity, int i7) {
        this.f35452a = i7;
        this.f35453b = submitFeedbackActivity;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        A a3 = A.f4453a;
        SubmitFeedbackActivity this$0 = this.f35453b;
        switch (this.f35452a) {
            case 0:
                r3.d dVar = (r3.d) obj;
                C4034b c4034b = SubmitFeedbackActivity.f19331f;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (Z1.a.z(dVar, "$this$setup", (RecyclerView) obj2, "it", FeedbackImageModel.class)) {
                    dVar.f36898s.put(Reflection.typeOf(FeedbackImageModel.class), new C3674e(2, 18));
                } else {
                    dVar.f36897r.put(Reflection.typeOf(FeedbackImageModel.class), new C3674e(2, 19));
                }
                dVar.n(R.id.delIcon, new C4117j(this$0, 1));
                break;
            default:
                r3.b onClick = (r3.b) obj;
                ((Integer) obj2).getClass();
                C4034b c4034b2 = SubmitFeedbackActivity.f19331f;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
                FeedbackImageModel feedbackImageModel = (FeedbackImageModel) onClick.r();
                ArrayList arrayList = this$0.l().f35473d;
                arrayList.remove(feedbackImageModel);
                RecyclerView rv = ((X2) this$0.j()).f11063u;
                Intrinsics.checkNotNullExpressionValue(rv, "rv");
                fc.a.n(rv).q(arrayList);
                ImageView add = ((X2) this$0.j()).f11060r;
                Intrinsics.checkNotNullExpressionValue(add, "add");
                add.setVisibility(0);
                break;
        }
        return a3;
    }
}
