package q3;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import c3.C1034b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C1034b f36216t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Long f36217u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ l f36218v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, C1034b itemBinding) {
        super((ConstraintLayout) itemBinding.f11992a);
        Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
        this.f36218v = lVar;
        this.f36216t = itemBinding;
        this.itemView.setOnClickListener(new b6.g(1, this, lVar));
    }
}
