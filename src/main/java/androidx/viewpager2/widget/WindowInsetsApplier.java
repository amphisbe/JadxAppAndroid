package androidx.viewpager2.widget;

import M.AbstractC0561e0;
import M.InterfaceC0592z;
import M.L0;
import M.S;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsApplier implements InterfaceC0592z {
    private WindowInsetsApplier() {
    }

    private L0 consumeAllInsets(L0 l0) {
        L0 l02 = L0.f5488b;
        return l02.g() != null ? l02 : l0.f5489a.c().f5489a.b();
    }

    public static boolean install(ViewPager2 viewPager2) {
        ApplicationInfo applicationInfo = viewPager2.getContext().getApplicationInfo();
        if (Build.VERSION.SDK_INT >= 30 && applicationInfo.targetSdkVersion >= 30) {
            return false;
        }
        WindowInsetsApplier windowInsetsApplier = new WindowInsetsApplier();
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        S.u(viewPager2, windowInsetsApplier);
        return true;
    }

    @Override // M.InterfaceC0592z
    public L0 onApplyWindowInsets(View view, L0 l0) {
        ViewPager2 viewPager2 = (ViewPager2) view;
        L0 l0J = AbstractC0561e0.j(viewPager2, l0);
        if (l0J.f5489a.n()) {
            return l0J;
        }
        RecyclerView recyclerView = viewPager2.mRecyclerView;
        int childCount = recyclerView.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            AbstractC0561e0.b(recyclerView.getChildAt(i7), new L0(l0J));
        }
        return consumeAllInsets(l0J);
    }
}
