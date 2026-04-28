package r3;

import J9.A;
import W9.p;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.applovin.impl.Q0;
import h0.AbstractC3574m;
import java.util.Map;
import k0.n;
import kotlin.jvm.internal.Intrinsics;
import w3.ViewOnClickListenerC4553c;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Context f36878t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final d f36879u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f36880v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public AbstractC3574m f36881w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ d f36882x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d this$0, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f36882x = this$0;
        Context context = this$0.f36896q;
        Intrinsics.checkNotNull(context);
        this.f36878t = context;
        this.f36879u = this$0;
        for (Map.Entry entry : this$0.f36899t.entrySet()) {
            View viewFindViewById = this.itemView.findViewById(((Number) entry.getKey()).intValue());
            if (viewFindViewById != null) {
                if (((Boolean) ((J9.j) entry.getValue()).f4472b).booleanValue()) {
                    viewFindViewById.setOnClickListener(new Q0(2, entry, this.f36882x, this));
                } else {
                    d dVar = this.f36882x;
                    long j = dVar.f36902w;
                    n block = new n(2, entry, dVar, this);
                    Intrinsics.checkNotNullParameter(viewFindViewById, "<this>");
                    Intrinsics.checkNotNullParameter(block, "block");
                    viewFindViewById.setOnClickListener(new ViewOnClickListenerC4553c(j, block));
                }
            }
        }
        for (final Map.Entry entry2 : this.f36882x.f36900u.entrySet()) {
            View viewFindViewById2 = this.itemView.findViewById(((Number) entry2.getKey()).intValue());
            if (viewFindViewById2 != null) {
                final d dVar2 = this.f36882x;
                viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: r3.a
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        b.b(entry2, dVar2, this, view);
                        return true;
                    }
                });
            }
        }
    }

    public static void a(Map.Entry clickListener, d this$0, b this$1, View view) {
        Intrinsics.checkNotNullParameter(clickListener, "$clickListener");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this$1, "this$1");
        p pVar = (p) ((J9.j) clickListener.getValue()).f4471a;
        if (pVar == null) {
            pVar = this$0.f36893n;
        }
        if (pVar == null) {
            return;
        }
        pVar.invoke(this$1, Integer.valueOf(view.getId()));
    }

    public static void b(Map.Entry longClickListener, d this$0, b this$1, View view) {
        Intrinsics.checkNotNullParameter(longClickListener, "$longClickListener");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this$1, "this$1");
        p pVar = (p) longClickListener.getValue();
        if (pVar == null) {
            J9.n nVar = d.f36884F;
            this$0.getClass();
            pVar = null;
        }
        if (pVar == null) {
            return;
        }
        pVar.invoke(this$1, Integer.valueOf(view.getId()));
    }

    public final int q() {
        return getLayoutPosition() - this.f36882x.f36904y.size();
    }

    public final Object r() {
        Object obj = this.f36880v;
        if (obj != null) {
            return obj;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_data");
        return A.f4453a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d this$0, AbstractC3574m viewBinding) {
        super(viewBinding.f32523d);
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.f36882x = this$0;
        Context context = this$0.f36896q;
        Intrinsics.checkNotNull(context);
        this.f36878t = context;
        this.f36879u = this$0;
        for (Map.Entry entry : this$0.f36899t.entrySet()) {
            View viewFindViewById = this.itemView.findViewById(((Number) entry.getKey()).intValue());
            if (viewFindViewById != null) {
                if (((Boolean) ((J9.j) entry.getValue()).f4472b).booleanValue()) {
                    viewFindViewById.setOnClickListener(new Q0(2, entry, this.f36882x, this));
                } else {
                    d dVar = this.f36882x;
                    long j = dVar.f36902w;
                    n block = new n(2, entry, dVar, this);
                    Intrinsics.checkNotNullParameter(viewFindViewById, "<this>");
                    Intrinsics.checkNotNullParameter(block, "block");
                    viewFindViewById.setOnClickListener(new ViewOnClickListenerC4553c(j, block));
                }
            }
        }
        for (final Map.Entry entry2 : this.f36882x.f36900u.entrySet()) {
            View viewFindViewById2 = this.itemView.findViewById(((Number) entry2.getKey()).intValue());
            if (viewFindViewById2 != null) {
                final d dVar2 = this.f36882x;
                viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: r3.a
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        b.b(entry2, dVar2, this, view);
                        return true;
                    }
                });
            }
        }
        this.f36881w = viewBinding;
    }
}
