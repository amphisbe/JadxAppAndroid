package p4;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b4.R0;
import com.example.shortsky.model.HomeListTitleModel;
import com.example.shortsky.model.HomeStyle1Model;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p4.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4207e extends GridLayoutManager.SpanSizeLookup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f35982a;

    public C4207e(m mVar) {
        this.f35982a = mVar;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i7) {
        RecyclerView rv = ((R0) this.f35982a.m()).f10941B;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        ArrayList arrayList = fc.a.n(rv).f36885A;
        Object objF0 = arrayList != null ? K9.t.F0(i7, arrayList) : null;
        return ((objF0 instanceof HomeStyle1Model) || (objF0 instanceof HomeListTitleModel)) ? 2 : 1;
    }
}
