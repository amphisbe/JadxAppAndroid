package M;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.formal.shortsky.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n.C3994v;

/* JADX INFO: renamed from: M.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0561e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap f5514a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f5515b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f5516c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f5517d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final M f5518e = new M();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O f5519f = new O();

    public static C0581o0 a(View view) {
        if (f5514a == null) {
            f5514a = new WeakHashMap();
        }
        C0581o0 c0581o0 = (C0581o0) f5514a.get(view);
        if (c0581o0 != null) {
            return c0581o0;
        }
        C0581o0 c0581o02 = new C0581o0(view);
        f5514a.put(view, c0581o02);
        return c0581o02;
    }

    public static L0 b(View view, L0 l0) {
        WindowInsets windowInsetsG = l0.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsA = P.a(view, windowInsetsG);
            if (!windowInsetsA.equals(windowInsetsG)) {
                return L0.h(view, windowInsetsA);
            }
        }
        return l0;
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = C0559d0.f5510d;
        C0559d0 c0559d0 = (C0559d0) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (c0559d0 == null) {
            c0559d0 = new C0559d0();
            c0559d0.f5511a = null;
            c0559d0.f5512b = null;
            c0559d0.f5513c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, c0559d0);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = c0559d0.f5511a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = C0559d0.f5510d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (c0559d0.f5511a == null) {
                            c0559d0.f5511a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = C0559d0.f5510d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                c0559d0.f5511a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    c0559d0.f5511a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View viewA = c0559d0.a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (c0559d0.f5512b == null) {
                    c0559d0.f5512b = new SparseArray();
                }
                c0559d0.f5512b.put(keyCode, new WeakReference(viewA));
            }
        }
        return viewA != null;
    }

    public static View.AccessibilityDelegate d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return Y.a(view);
        }
        if (f5516c) {
            return null;
        }
        if (f5515b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f5515b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f5516c = true;
                return null;
            }
        }
        try {
            Object obj = f5515b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f5516c = true;
            return null;
        }
    }

    public static CharSequence e(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = X.b(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] g(C3994v c3994v) {
        return Build.VERSION.SDK_INT >= 31 ? AbstractC0553a0.a(c3994v) : (String[]) c3994v.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static P0 h(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return Z.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new P0(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void i(int i7, View view) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z3 = e(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z3) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z3 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i7);
                if (z3) {
                    accessibilityEventObtain.getText().add(e(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i7 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i7);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i7);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(e(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static L0 j(View view, L0 l0) {
        WindowInsets windowInsetsG = l0.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsB = P.b(view, windowInsetsG);
            if (!windowInsetsB.equals(windowInsetsG)) {
                return L0.h(view, windowInsetsB);
            }
        }
        return l0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0562f k(View view, C0562f c0562f) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c0562f + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC0553a0.b(view, c0562f);
        }
        A a3 = (A) view.getTag(R.id.tag_on_receive_content_listener);
        B b8 = f5518e;
        if (a3 == null) {
            if (view instanceof B) {
                b8 = (B) view;
            }
            return b8.onReceiveContent(c0562f);
        }
        C0562f c0562fA = ((S.q) a3).a(view, c0562f);
        if (c0562fA == null) {
            return null;
        }
        if (view instanceof B) {
            b8 = (B) view;
        }
        return b8.onReceiveContent(c0562fA);
    }

    public static void l(int i7, View view) {
        ArrayList arrayListF = f(view);
        for (int i9 = 0; i9 < arrayListF.size(); i9++) {
            if (((N.d) arrayListF.get(i9)).a() == i7) {
                arrayListF.remove(i9);
                return;
            }
        }
    }

    public static void m(View view, t8.f fVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            X.e(view, fVar);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null) {
            return;
        }
        arrayList.remove(fVar);
        if (arrayList.size() != 0) {
            return;
        }
        synchronized (C0559d0.f5510d) {
            int i7 = 0;
            while (true) {
                try {
                    ArrayList arrayList2 = C0559d0.f5510d;
                    if (i7 >= arrayList2.size()) {
                        return;
                    }
                    if (((WeakReference) arrayList2.get(i7)).get() == view) {
                        arrayList2.remove(i7);
                        return;
                    }
                    i7++;
                } finally {
                }
            }
        }
    }

    public static void n(View view, N.d dVar, N.t tVar) {
        if (tVar == null) {
            l(dVar.a(), view);
            i(0, view);
            return;
        }
        N.d dVar2 = new N.d(null, dVar.f5839b, null, tVar, dVar.f5840c);
        View.AccessibilityDelegate accessibilityDelegateD = d(view);
        C0554b c0554b = accessibilityDelegateD == null ? null : accessibilityDelegateD instanceof C0552a ? ((C0552a) accessibilityDelegateD).f5502a : new C0554b(accessibilityDelegateD);
        if (c0554b == null) {
            c0554b = new C0554b();
        }
        p(view, c0554b);
        l(dVar2.a(), view);
        f(view).add(dVar2);
        i(0, view);
    }

    public static void o(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i7) {
        if (Build.VERSION.SDK_INT >= 29) {
            Y.d(view, context, iArr, attributeSet, typedArray, i7, 0);
        }
    }

    public static void p(View view, C0554b c0554b) {
        if (c0554b == null && (d(view) instanceof C0552a)) {
            c0554b = new C0554b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c0554b == null ? null : c0554b.getBridge());
    }

    public static void q(View view, CharSequence charSequence) {
        new N(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).i(view, charSequence);
        O o9 = f5519f;
        if (charSequence == null) {
            o9.f5493a.remove(view);
            view.removeOnAttachStateChangeListener(o9);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(o9);
        } else {
            o9.f5493a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(o9);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(o9);
            }
        }
    }
}
