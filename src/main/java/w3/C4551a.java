package w3;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: w3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4551a extends ItemTouchHelper.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r3.b f38451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r3.b f38452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f38453d;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.clearView(recyclerView, viewHolder);
        View viewFindViewWithTag = viewHolder.itemView.findViewWithTag("swipe");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setTranslationX(0.0f);
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof r3.b) {
            ((r3.b) viewHolder).r();
        }
        return ItemTouchHelper.Callback.makeMovementFlags(0, 0);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final float getSwipeThreshold(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return 1.0f;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onChildDraw(Canvas c5, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f5, float f10, int i7, boolean z3) {
        Intrinsics.checkNotNullParameter(c5, "c");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (i7 != 1) {
            super.onChildDraw(c5, recyclerView, viewHolder, f5, f10, i7, z3);
            return;
        }
        View viewFindViewWithTag = viewHolder.itemView.findViewWithTag("swipe");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setTranslationX(f5);
        } else {
            super.onChildDraw(c5, recyclerView, viewHolder, f5, f10, i7, z3);
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder source, RecyclerView.ViewHolder target) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        r3.d dVarN = fc.a.n(recyclerView);
        int childLayoutPosition = recyclerView.getChildLayoutPosition(source.itemView);
        int childLayoutPosition2 = recyclerView.getChildLayoutPosition(target.itemView);
        ArrayList arrayList = dVarN.f36885A;
        if (!TypeIntrinsics.isMutableList(arrayList)) {
            arrayList = null;
        }
        if (arrayList == null || !(source instanceof r3.b) || !(target instanceof r3.b) || dVarN.l(childLayoutPosition2) || dVarN.k(childLayoutPosition2)) {
            return false;
        }
        int size = childLayoutPosition - dVarN.f36904y.size();
        int size2 = childLayoutPosition2 - dVarN.f36904y.size();
        Object obj = arrayList.get(size);
        arrayList.remove(size);
        arrayList.add(size2, obj);
        dVarN.notifyItemMoved(childLayoutPosition, childLayoutPosition2);
        if (this.f38453d == null) {
            this.f38453d = Integer.valueOf(((r3.b) source).getBindingAdapterPosition());
        }
        this.f38451b = (r3.b) source;
        this.f38452c = (r3.b) target;
        return true;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i7) {
        if (i7 != 0) {
            this.f38450a = i7;
            return;
        }
        r3.b source = this.f38451b;
        r3.b target = this.f38452c;
        if (this.f38450a == 2 && source != null && target != null) {
            Integer num = this.f38453d;
            int bindingAdapterPosition = target.getBindingAdapterPosition();
            if (num == null || num.intValue() != bindingAdapterPosition) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(target, "target");
            }
        }
        this.f38453d = null;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i7) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> bindingAdapter = viewHolder.getBindingAdapter();
        r3.d dVar = bindingAdapter instanceof r3.d ? (r3.d) bindingAdapter : null;
        if (dVar == null) {
            return;
        }
        int layoutPosition = viewHolder.getLayoutPosition();
        int size = dVar.f36904y.size();
        if (layoutPosition >= size) {
            ArrayList arrayList = dVar.f36885A;
            ArrayList arrayList2 = TypeIntrinsics.isMutableList(arrayList) ? arrayList : null;
            if (arrayList2 != null) {
                arrayList2.remove(layoutPosition - size);
                dVar.notifyItemRemoved(layoutPosition);
                return;
            }
            return;
        }
        Integer numValueOf = Integer.valueOf(layoutPosition);
        if (dVar.f36904y.size() != 0) {
            ArrayList arrayList3 = dVar.f36904y;
            if (arrayList3.contains(numValueOf)) {
                int iIndexOf = arrayList3.indexOf(numValueOf);
                TypeIntrinsics.asMutableList(arrayList3).remove(numValueOf);
                dVar.notifyItemRemoved(iIndexOf);
            }
        }
    }
}
