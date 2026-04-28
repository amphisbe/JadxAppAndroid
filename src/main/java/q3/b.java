package Q3;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final void a(RecyclerView rv, List list) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        if (rv.getAdapter() != null) {
            fc.a.n(rv).q(list);
        }
    }
}
