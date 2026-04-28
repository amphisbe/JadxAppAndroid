package g0;

import M.AbstractC0561e0;
import M.C0554b;
import N.i;
import N.k;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: g0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3495b extends C0554b {
    public static final Rect k = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final B8.c f31993l = new B8.c(25);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final N6.e f31994m = new N6.e(25);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AccessibilityManager f31999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Chip f32000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C3494a f32001g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f31995a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f31996b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f31997c = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f31998d = new int[2];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32002h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32003i = Integer.MIN_VALUE;
    public int j = Integer.MIN_VALUE;

    public AbstractC3495b(Chip chip) {
        if (chip == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f32000f = chip;
        this.f31999e = (AccessibilityManager) chip.getContext().getSystemService("accessibility");
        chip.setFocusable(true);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (chip.getImportantForAccessibility() == 0) {
            chip.setImportantForAccessibility(1);
        }
    }

    public final boolean a(int i7) {
        if (this.f32003i != i7) {
            return false;
        }
        this.f32003i = Integer.MIN_VALUE;
        M5.c cVar = (M5.c) this;
        if (i7 == 1) {
            Chip chip = cVar.f5698n;
            chip.f20186i = false;
            chip.refreshDrawableState();
        }
        h(i7, 8);
        return true;
    }

    public final i b(int i7) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        i iVar = new i(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        iVar.h("android.view.View");
        Rect rect = k;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        Chip chip = this.f32000f;
        accessibilityNodeInfoObtain.setParent(chip);
        f(i7, iVar);
        if (iVar.g() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f31996b;
        iVar.f(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(chip.getContext().getPackageName());
        iVar.f5844b = i7;
        accessibilityNodeInfoObtain.setSource(chip, i7);
        if (this.f32002h == i7) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            iVar.a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            iVar.a(64);
        }
        boolean z3 = this.f32003i == i7;
        if (z3) {
            iVar.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            iVar.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z3);
        int[] iArr = this.f31998d;
        chip.getLocationOnScreen(iArr);
        Rect rect3 = this.f31995a;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            iVar.f(rect3);
            rect3.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
        }
        Rect rect4 = this.f31997c;
        if (chip.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
            if (rect3.intersect(rect4)) {
                accessibilityNodeInfoObtain.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && chip.getWindowVisibility() == 0) {
                    Object parent = chip.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view = (View) parent;
                            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                                break;
                            }
                            parent = view.getParent();
                        } else if (parent != null) {
                            accessibilityNodeInfoObtain.setVisibleToUser(true);
                        }
                    }
                }
            }
        }
        return iVar;
    }

    public abstract void c(ArrayList arrayList);

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean d(int r20, android.graphics.Rect r21) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g0.AbstractC3495b.d(int, android.graphics.Rect):boolean");
    }

    public final i e(int i7) {
        if (i7 != -1) {
            return b(i7);
        }
        Chip chip = this.f32000f;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(chip);
        i iVar = new i(accessibilityNodeInfoObtain);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        chip.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        c(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            iVar.f5843a.addChild(chip, ((Integer) arrayList.get(i9)).intValue());
        }
        return iVar;
    }

    public abstract void f(int i7, i iVar);

    public final boolean g(int i7) {
        int i9;
        Chip chip = this.f32000f;
        if ((!chip.isFocused() && !chip.requestFocus()) || (i9 = this.f32003i) == i7) {
            return false;
        }
        if (i9 != Integer.MIN_VALUE) {
            a(i9);
        }
        if (i7 == Integer.MIN_VALUE) {
            return false;
        }
        this.f32003i = i7;
        M5.c cVar = (M5.c) this;
        if (i7 == 1) {
            Chip chip2 = cVar.f5698n;
            chip2.f20186i = true;
            chip2.refreshDrawableState();
        }
        h(i7, 8);
        return true;
    }

    @Override // M.C0554b
    public final k getAccessibilityNodeProvider(View view) {
        if (this.f32001g == null) {
            this.f32001g = new C3494a(this);
        }
        return this.f32001g;
    }

    public final void h(int i7, int i9) {
        View view;
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i7 == Integer.MIN_VALUE || !this.f31999e.isEnabled() || (parent = (view = this.f32000f).getParent()) == null) {
            return;
        }
        if (i7 != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i9);
            i iVarE = e(i7);
            accessibilityEventObtain.getText().add(iVarE.g());
            AccessibilityNodeInfo accessibilityNodeInfo = iVarE.f5843a;
            accessibilityEventObtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            accessibilityEventObtain.setScrollable(accessibilityNodeInfo.isScrollable());
            accessibilityEventObtain.setPassword(accessibilityNodeInfo.isPassword());
            accessibilityEventObtain.setEnabled(accessibilityNodeInfo.isEnabled());
            accessibilityEventObtain.setChecked(accessibilityNodeInfo.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEventObtain.setClassName(accessibilityNodeInfo.getClassName());
            accessibilityEventObtain.setSource(view, i7);
            accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i9);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }

    @Override // M.C0554b
    public final void onInitializeAccessibilityNodeInfo(View view, i iVar) {
        super.onInitializeAccessibilityNodeInfo(view, iVar);
        Chip chip = ((M5.c) this).f5698n;
        boolean zD = chip.d();
        AccessibilityNodeInfo accessibilityNodeInfo = iVar.f5843a;
        accessibilityNodeInfo.setCheckable(zD);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        iVar.h(chip.getAccessibilityClassName());
        accessibilityNodeInfo.setText(chip.getText());
    }
}
