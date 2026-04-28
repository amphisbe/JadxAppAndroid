package d4;

import J9.A;
import K9.p;
import W9.l;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0853E;
import com.example.shortsky.model.ClassifyTabModel;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d4.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3310h extends S3.c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f31028y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final B4.c f31029z;

    public C3310h(ArrayList list, B4.c onSelectedListener) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(onSelectedListener, "onSelectedListener");
        this.f31028y = list;
        this.f31029z = onSelectedListener;
        r(new W3.a(19));
    }

    @Override // S3.c
    public int getLayoutId() {
        return R.layout.classify_select_dialog;
    }

    public final List<ClassifyTabModel> getList() {
        return this.f31028y;
    }

    public final l getOnSelectedListener() {
        return this.f31029z;
    }

    @Override // S3.c
    public final void s() {
        ImageView close = ((AbstractC0853E) getBinding()).f10637r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i7 = 0;
        fc.a.A(close, new l(this) { // from class: d4.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C3310h f31027b;

            {
                this.f31027b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i7) {
                    case 0:
                        C3310h this$0 = this.f31027b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        C3310h this$02 = this.f31027b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        RecyclerView rv = ((AbstractC0853E) this$02.getBinding()).f10639t;
                        Intrinsics.checkNotNullExpressionValue(rv, "rv");
                        fc.a.n(rv).c(false);
                        break;
                    default:
                        C3310h this$03 = this.f31027b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        RecyclerView rv2 = ((AbstractC0853E) this$03.getBinding()).f10639t;
                        Intrinsics.checkNotNullExpressionValue(rv2, "rv");
                        this$03.f31029z.invoke(fc.a.n(rv2).f());
                        this$03.c();
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeTextView reset = ((AbstractC0853E) getBinding()).f10638s;
        Intrinsics.checkNotNullExpressionValue(reset, "reset");
        final int i9 = 1;
        fc.a.A(reset, new l(this) { // from class: d4.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C3310h f31027b;

            {
                this.f31027b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i9) {
                    case 0:
                        C3310h this$0 = this.f31027b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        C3310h this$02 = this.f31027b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        RecyclerView rv = ((AbstractC0853E) this$02.getBinding()).f10639t;
                        Intrinsics.checkNotNullExpressionValue(rv, "rv");
                        fc.a.n(rv).c(false);
                        break;
                    default:
                        C3310h this$03 = this.f31027b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        RecyclerView rv2 = ((AbstractC0853E) this$03.getBinding()).f10639t;
                        Intrinsics.checkNotNullExpressionValue(rv2, "rv");
                        this$03.f31029z.invoke(fc.a.n(rv2).f());
                        this$03.c();
                        break;
                }
                return A.f4453a;
            }
        });
        ShapeTextView submit = ((AbstractC0853E) getBinding()).f10640u;
        Intrinsics.checkNotNullExpressionValue(submit, "submit");
        final int i10 = 2;
        fc.a.A(submit, new l(this) { // from class: d4.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C3310h f31027b;

            {
                this.f31027b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                View it = (View) obj;
                switch (i10) {
                    case 0:
                        C3310h this$0 = this.f31027b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        this$0.c();
                        break;
                    case 1:
                        C3310h this$02 = this.f31027b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        RecyclerView rv = ((AbstractC0853E) this$02.getBinding()).f10639t;
                        Intrinsics.checkNotNullExpressionValue(rv, "rv");
                        fc.a.n(rv).c(false);
                        break;
                    default:
                        C3310h this$03 = this.f31027b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        RecyclerView rv2 = ((AbstractC0853E) this$03.getBinding()).f10639t;
                        Intrinsics.checkNotNullExpressionValue(rv2, "rv");
                        this$03.f31029z.invoke(fc.a.n(rv2).f());
                        this$03.c();
                        break;
                }
                return A.f4453a;
            }
        });
        RecyclerView rv = ((AbstractC0853E) getBinding()).f10639t;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.s(rv, 4, 14);
        fc.a.m(rv, new W3.a(18));
        r3.d dVarC = fc.a.C(rv, new B4.d(11));
        ArrayList arrayList = this.f31028y;
        dVarC.q(arrayList);
        int i11 = 0;
        for (Object obj : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                p.j0();
                throw null;
            }
            RecyclerView rv2 = ((AbstractC0853E) getBinding()).f10639t;
            Intrinsics.checkNotNullExpressionValue(rv2, "rv");
            fc.a.n(rv2).p(i11, ((ClassifyTabModel) obj).getChecked());
            i11 = i12;
        }
    }
}
