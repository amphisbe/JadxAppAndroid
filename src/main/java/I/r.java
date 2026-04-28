package i;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;
import l.AbstractC3833b;
import m.MenuC3888m;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Window.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Window.Callback f33066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public R0.G f33067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f33071f;

    public r(v vVar, Window.Callback callback) {
        this.f33071f = vVar;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f33066a = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.f33068c = true;
            callback.onContentChanged();
        } finally {
            this.f33068c = false;
        }
    }

    public final boolean b(int i7, Menu menu) {
        return this.f33066a.onMenuOpened(i7, menu);
    }

    public final void c(int i7, Menu menu) {
        this.f33066a.onPanelClosed(i7, menu);
    }

    public final void d(List list, Menu menu, int i7) {
        l.n.a(this.f33066a, list, menu, i7);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f33066a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z3 = this.f33069d;
        Window.Callback callback = this.f33066a;
        return z3 ? callback.dispatchKeyEvent(keyEvent) : this.f33071f.u(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (this.f33066a.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        v vVar = this.f33071f;
        vVar.B();
        AbstractC3647a abstractC3647a = vVar.f33129o;
        if (abstractC3647a != null && abstractC3647a.i(keyCode, keyEvent)) {
            return true;
        }
        u uVar = vVar.f33105M;
        if (uVar != null && vVar.G(uVar, keyEvent.getKeyCode(), keyEvent)) {
            u uVar2 = vVar.f33105M;
            if (uVar2 == null) {
                return true;
            }
            uVar2.f33085l = true;
            return true;
        }
        if (vVar.f33105M == null) {
            u uVarA = vVar.A(0);
            vVar.H(uVarA, keyEvent);
            boolean zG = vVar.G(uVarA, keyEvent.getKeyCode(), keyEvent);
            uVarA.k = false;
            if (zG) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f33066a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f33066a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f33066a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f33066a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f33066a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f33066a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f33068c) {
            this.f33066a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i7, Menu menu) {
        if (i7 != 0 || (menu instanceof MenuC3888m)) {
            return this.f33066a.onCreatePanelMenu(i7, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i7) {
        R0.G g10 = this.f33067b;
        if (g10 != null) {
            View view = i7 == 0 ? new View(((C3641C) g10.f6803b).f32956a.f34780a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.f33066a.onCreatePanelView(i7);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f33066a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i7, MenuItem menuItem) {
        return this.f33066a.onMenuItemSelected(i7, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i7, Menu menu) {
        b(i7, menu);
        v vVar = this.f33071f;
        if (i7 == 108) {
            vVar.B();
            AbstractC3647a abstractC3647a = vVar.f33129o;
            if (abstractC3647a != null) {
                abstractC3647a.c(true);
            }
        } else {
            vVar.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i7, Menu menu) {
        if (this.f33070e) {
            this.f33066a.onPanelClosed(i7, menu);
            return;
        }
        c(i7, menu);
        v vVar = this.f33071f;
        if (i7 == 108) {
            vVar.B();
            AbstractC3647a abstractC3647a = vVar.f33129o;
            if (abstractC3647a != null) {
                abstractC3647a.c(false);
                return;
            }
            return;
        }
        if (i7 != 0) {
            vVar.getClass();
            return;
        }
        u uVarA = vVar.A(i7);
        if (uVarA.f33086m) {
            vVar.s(uVarA, false);
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z3) {
        l.o.a(this.f33066a, z3);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i7, View view, Menu menu) {
        MenuC3888m menuC3888m = menu instanceof MenuC3888m ? (MenuC3888m) menu : null;
        if (i7 == 0 && menuC3888m == null) {
            return false;
        }
        if (menuC3888m != null) {
            menuC3888m.f34388x = true;
        }
        R0.G g10 = this.f33067b;
        if (g10 != null && i7 == 0) {
            C3641C c3641c = (C3641C) g10.f6803b;
            if (!c3641c.f32959d) {
                c3641c.f32956a.f34789l = true;
                c3641c.f32959d = true;
            }
        }
        boolean zOnPreparePanel = this.f33066a.onPreparePanel(i7, view, menu);
        if (menuC3888m != null) {
            menuC3888m.f34388x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i7) {
        MenuC3888m menuC3888m = this.f33071f.A(0).f33083h;
        if (menuC3888m != null) {
            d(list, menuC3888m, i7);
        } else {
            d(list, menu, i7);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return l.m.a(this.f33066a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f33066a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z3) {
        this.f33066a.onWindowFocusChanged(z3);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i7) {
        v vVar = this.f33071f;
        vVar.getClass();
        if (i7 != 0) {
            return l.m.b(this.f33066a, callback, i7);
        }
        Y1.h hVar = new Y1.h(vVar.k, callback);
        AbstractC3833b abstractC3833bM = vVar.m(hVar);
        if (abstractC3833bM != null) {
            return hVar.r(abstractC3833bM);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f33066a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
