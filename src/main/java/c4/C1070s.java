package c4;

import E4.C0404b;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0878d0;
import com.example.shortsky.Config;
import com.example.shortsky.modules.help.SubmitFeedbackActivity;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import n6.C4034b;

/* JADX INFO: renamed from: c4.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1070s extends S3.d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f12121y;

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.evaluation_dialog;
    }

    public final int getStartIndex() {
        return this.f12121y;
    }

    public final void setStartIndex(int i7) {
        this.f12121y = i7;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((AbstractC0878d0) getBinding()).f11173r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new W9.l(this) { // from class: c4.q

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1070s f12118b;

            {
                this.f12118b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        C1070s this$0 = this.f12118b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        C1070s this$02 = this.f12118b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Config.INSTANCE.setShowEvaluationCount(2);
                        if (this$02.f12121y < 3) {
                            C4034b c4034b = SubmitFeedbackActivity.f19331f;
                            Context context = this$02.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            c4034b.getClass();
                            C4034b.b(context, 0);
                        } else {
                            C0404b.l();
                        }
                        this$02.c();
                        break;
                }
                return J9.A.f4453a;
            }
        });
        RecyclerView rv = ((AbstractC0878d0) getBinding()).f11174s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.v(rv, 10);
        r3.d dVarC = fc.a.C(rv, new A4.f(this, 4));
        ArrayList arrayList = new ArrayList(5);
        for (int i9 = 0; i9 < 5; i9++) {
            arrayList.add(new r(i9));
        }
        dVarC.q(arrayList);
        ShapeTextView submit = ((AbstractC0878d0) getBinding()).f11175t;
        Intrinsics.checkNotNullExpressionValue(submit, "submit");
        final int i10 = 1;
        fc.a.A(submit, new W9.l(this) { // from class: c4.q

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C1070s f12118b;

            {
                this.f12118b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        C1070s this$0 = this.f12118b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    default:
                        C1070s this$02 = this.f12118b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        Config.INSTANCE.setShowEvaluationCount(2);
                        if (this$02.f12121y < 3) {
                            C4034b c4034b = SubmitFeedbackActivity.f19331f;
                            Context context = this$02.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            c4034b.getClass();
                            C4034b.b(context, 0);
                        } else {
                            C0404b.l();
                        }
                        this$02.c();
                        break;
                }
                return J9.A.f4453a;
            }
        });
    }
}
