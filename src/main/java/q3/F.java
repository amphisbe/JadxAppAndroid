package q3;

import android.widget.ImageButton;
import android.widget.LinearLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class F extends G {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final androidx.viewpager.widget.b f36184t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Gb.k f36185u;

    /* JADX WARN: Illegal instructions before constructor call */
    public F(androidx.viewpager.widget.b copyBinding, Gb.k onCopyBodyListener) {
        Intrinsics.checkNotNullParameter(copyBinding, "copyBinding");
        Intrinsics.checkNotNullParameter(onCopyBodyListener, "onCopyBodyListener");
        LinearLayout linearLayout = (LinearLayout) copyBinding.f10326b;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "getRoot(...)");
        super(linearLayout);
        this.f36184t = copyBinding;
        this.f36185u = onCopyBodyListener;
    }

    @Override // q3.G
    public final void a(D item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof C4252A) {
            androidx.viewpager.widget.b bVar = this.f36184t;
            ((ImageButton) bVar.f10327c).setVisibility(0);
            ((ImageButton) bVar.f10327c).setOnClickListener(new B4.e(this, 15));
        }
    }
}
