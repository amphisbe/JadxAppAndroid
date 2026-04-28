package z;

import M.AbstractC0561e0;
import M.InterfaceC0592z;
import M.J0;
import M.L0;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Objects;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: z.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4733a implements InterfaceC0592z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f39828a;

    public C4733a() {
        this.f39828a = new int[2];
    }

    public JSONObject a(View view) {
        if (view == null) {
            return B7.b.a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        int[] iArr = (int[]) this.f39828a;
        view.getLocationOnScreen(iArr);
        return B7.b.a(iArr[0], iArr[1], width, height);
    }

    @Override // M.InterfaceC0592z
    public L0 onApplyWindowInsets(View view, L0 l0) {
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f39828a;
        if (!Objects.equals(coordinatorLayout.f9671n, l0)) {
            coordinatorLayout.f9671n = l0;
            boolean z3 = l0.d() > 0;
            coordinatorLayout.f9672o = z3;
            coordinatorLayout.setWillNotDraw(!z3 && coordinatorLayout.getBackground() == null);
            J0 j02 = l0.f5489a;
            if (!j02.n()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = coordinatorLayout.getChildAt(i7);
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    if (childAt.getFitsSystemWindows() && ((f) childAt.getLayoutParams()).f39830a != null && j02.n()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return l0;
    }

    public C4733a(CoordinatorLayout coordinatorLayout) {
        this.f39828a = coordinatorLayout;
    }
}
