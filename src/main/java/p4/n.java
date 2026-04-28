package p4;

import android.view.View;
import android.view.ViewGroup;
import b4.W0;
import com.example.shortsky.model.RightFloatItemModel;
import com.formal.shortsky.R;
import h0.AbstractC3565d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends s9.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final A4.h f35996l;

    public n(A4.h onBindItem) {
        Intrinsics.checkNotNullParameter(onBindItem, "onBindItem");
        this.f35996l = onBindItem;
    }

    @Override // s9.c
    public final void a(s9.d holder, Object obj) {
        RightFloatItemModel data = (RightFloatItemModel) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        if (holder instanceof o) {
            o oVar = (o) holder;
            oVar.getClass();
            this.f35996l.invoke(oVar.f35997u, data);
        }
    }

    @Override // s9.c
    public final s9.d b(ViewGroup parent, View itemView) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        W0 w02 = (W0) AbstractC3565d.a(itemView);
        if (w02 != null) {
            return new o(w02);
        }
        throw new NullPointerException("binding is Null");
    }

    @Override // s9.c
    public final int c() {
        return R.layout.home_right_item;
    }
}
