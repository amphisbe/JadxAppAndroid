package v4;

import androidx.recyclerview.widget.GridLayoutManager;
import b4.p3;
import com.example.shortsky.model.CollectRecommendModel;
import com.hjq.shape.layout.ShapeRecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends GridLayoutManager.SpanSizeLookup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f38168a;

    public s(x xVar) {
        this.f38168a = xVar;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i7) {
        ShapeRecyclerView rv = ((p3) this.f38168a.m()).f11478s;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        ArrayList arrayList = fc.a.n(rv).f36885A;
        return (arrayList != null ? K9.t.F0(i7, arrayList) : null) instanceof CollectRecommendModel ? 3 : 1;
    }
}
