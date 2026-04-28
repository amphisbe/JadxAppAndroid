package r0;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import n7.C4041c;

/* JADX INFO: renamed from: r0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4303e implements KeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyListener f36587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4041c f36588b;

    public C4303e(KeyListener keyListener) {
        C4041c c4041c = new C4041c();
        this.f36587a = keyListener;
        this.f36588b = c4041c;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i7) {
        this.f36587a.clearMetaKeyState(view, editable, i7);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f36587a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i7, KeyEvent keyEvent) {
        boolean z3;
        this.f36588b.getClass();
        if (i7 != 67 ? i7 != 112 ? false : androidx.viewpager.widget.b.k(editable, keyEvent, true) : androidx.viewpager.widget.b.k(editable, keyEvent, false)) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z3 = true;
        } else {
            z3 = false;
        }
        return z3 || this.f36587a.onKeyDown(view, editable, i7, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f36587a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i7, KeyEvent keyEvent) {
        return this.f36587a.onKeyUp(view, editable, i7, keyEvent);
    }
}
