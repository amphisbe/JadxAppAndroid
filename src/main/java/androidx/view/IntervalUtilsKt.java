package androidx.view;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import y3.f;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ly3/f;", "Landroidx/lifecycle/ViewModel;", "viewModel", "life", "(Ly3/f;Landroidx/lifecycle/ViewModel;)Ly3/f;", "interval_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class IntervalUtilsKt {
    public static final f life(f fVar, ViewModel viewModel) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        viewModel.setTagIfAbsent(fVar.toString(), fVar);
        return fVar;
    }
}
