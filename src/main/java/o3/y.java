package o3;

import J9.A;
import androidx.recyclerview.widget.DiffUtil;
import d3.C3302c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends DiffUtil.ItemCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f35430a = new y();

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        C3302c oldItem = (C3302c) obj;
        C3302c newItem = (C3302c) obj2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem, newItem);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areItemsTheSame(Object obj, Object obj2) {
        C3302c oldItem = (C3302c) obj;
        C3302c newItem = (C3302c) obj2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return oldItem.f30996a == newItem.f30996a;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final Object getChangePayload(Object obj, Object obj2) {
        C3302c oldItem = (C3302c) obj;
        C3302c newItem = (C3302c) obj2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return A.f4453a;
    }
}
