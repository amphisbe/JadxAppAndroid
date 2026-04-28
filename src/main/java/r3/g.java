package r3;

import M4.l;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;
import t3.EnumC4439a;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f36911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EnumC4439a f36912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f36917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f36918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorDrawable f36919i;

    public g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f36911a = context;
        this.f36912b = EnumC4439a.f37430b;
        this.f36913c = true;
        this.f36914d = 1;
    }

    public static void c(g gVar, int i7, int i9, boolean z3, int i10) {
        if ((i10 & 4) != 0) {
            z3 = false;
        }
        gVar.f36917g = false;
        gVar.f36918h = false;
        if (!z3) {
            gVar.f36915e = i7;
            gVar.f36916f = i9;
        } else {
            float f5 = gVar.f36911a.getResources().getDisplayMetrics().density;
            gVar.f36915e = l.B(i7 * f5);
            gVar.f36916f = l.B(i9 * f5);
        }
    }

    public final void a(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof GridLayoutManager) && (layoutManager instanceof LinearLayoutManager)) {
            this.f36912b = ((LinearLayoutManager) layoutManager).getOrientation() == 1 ? EnumC4439a.f37430b : EnumC4439a.f37429a;
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            this.f36912b = EnumC4439a.f37431c;
        }
    }

    public final void b(int i7) {
        this.f36919i = new ColorDrawable(i7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x01c8, code lost:
    
        r7 = 0;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void getItemOffsets(android.graphics.Rect r19, android.view.View r20, androidx.recyclerview.widget.RecyclerView r21, androidx.recyclerview.widget.RecyclerView.State r22) {
        /*
            Method dump skipped, instruction units count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.g.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x028a  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDraw(android.graphics.Canvas r19, androidx.recyclerview.widget.RecyclerView r20, androidx.recyclerview.widget.RecyclerView.State r21) {
        /*
            Method dump skipped, instruction units count: 930
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.g.onDraw(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }
}
