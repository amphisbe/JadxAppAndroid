package v3;

import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.layoutmanager.HoverLinearLayoutManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends RecyclerView.AdapterDataObserver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoverLinearLayoutManager f38111b;

    public e(HoverLinearLayoutManager hoverLinearLayoutManager) {
        this.f38111b = hoverLinearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onChanged() {
        HoverLinearLayoutManager hoverLinearLayoutManager = this.f38111b;
        hoverLinearLayoutManager.f19175b.clear();
        int itemCount = hoverLinearLayoutManager.f19174a.getItemCount();
        for (int i7 = 0; i7 < itemCount; i7++) {
            hoverLinearLayoutManager.f19174a.m(i7);
        }
        if (hoverLinearLayoutManager.f19177d == null || hoverLinearLayoutManager.f19175b.contains(Integer.valueOf(hoverLinearLayoutManager.f19178e))) {
            return;
        }
        hoverLinearLayoutManager.q(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeInserted(int i7, int i9) {
        HoverLinearLayoutManager hoverLinearLayoutManager = this.f38111b;
        int size = hoverLinearLayoutManager.f19175b.size();
        if (size > 0) {
            for (int iK = HoverLinearLayoutManager.k(hoverLinearLayoutManager, i7); iK != -1 && iK < size; iK++) {
                ArrayList arrayList = hoverLinearLayoutManager.f19175b;
                arrayList.set(iK, Integer.valueOf(((Integer) arrayList.get(iK)).intValue() + i9));
            }
        }
        for (int i10 = i7; i10 < i7 + i9; i10++) {
            hoverLinearLayoutManager.f19174a.m(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeMoved(int i7, int i9, int i10) {
        int i11;
        HoverLinearLayoutManager hoverLinearLayoutManager = this.f38111b;
        int size = hoverLinearLayoutManager.f19175b.size();
        if (size > 0) {
            for (int iK = HoverLinearLayoutManager.k(hoverLinearLayoutManager, Math.min(i7, i9)); iK != -1 && iK < size; iK++) {
                int iIntValue = ((Integer) hoverLinearLayoutManager.f19175b.get(iK)).intValue();
                if (iIntValue >= i7 && iIntValue < i7 + i10) {
                    i11 = (i9 - i7) + iIntValue;
                } else if (i7 < i9 && iIntValue >= i7 + i10 && iIntValue <= i9) {
                    i11 = iIntValue - i10;
                } else if (i7 <= i9 || iIntValue < i9 || iIntValue > i7) {
                    return;
                } else {
                    i11 = iIntValue + i10;
                }
                if (i11 == iIntValue) {
                    return;
                }
                hoverLinearLayoutManager.f19175b.set(iK, Integer.valueOf(i11));
                Integer num = (Integer) hoverLinearLayoutManager.f19175b.remove(iK);
                int iK2 = HoverLinearLayoutManager.k(hoverLinearLayoutManager, num.intValue());
                ArrayList arrayList = hoverLinearLayoutManager.f19175b;
                if (iK2 != -1) {
                    arrayList.add(iK2, num);
                } else {
                    arrayList.add(num);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeRemoved(int i7, int i9) {
        HoverLinearLayoutManager hoverLinearLayoutManager = this.f38111b;
        int size = hoverLinearLayoutManager.f19175b.size();
        if (size > 0) {
            int i10 = i7 + i9;
            for (int i11 = i10 - 1; i11 >= i7; i11--) {
                int iN = hoverLinearLayoutManager.n(i11);
                if (iN != -1) {
                    hoverLinearLayoutManager.f19175b.remove(iN);
                    size--;
                }
            }
            if (hoverLinearLayoutManager.f19177d != null && !hoverLinearLayoutManager.f19175b.contains(Integer.valueOf(hoverLinearLayoutManager.f19178e))) {
                hoverLinearLayoutManager.q(null);
            }
            for (int iK = HoverLinearLayoutManager.k(hoverLinearLayoutManager, i10); iK != -1 && iK < size; iK++) {
                ArrayList arrayList = hoverLinearLayoutManager.f19175b;
                arrayList.set(iK, Integer.valueOf(((Integer) arrayList.get(iK)).intValue() - i9));
            }
        }
    }
}
