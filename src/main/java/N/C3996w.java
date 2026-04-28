package n;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import d4.C3303a;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p0.C4179h;
import r0.C4300b;
import r0.C4303e;
import r0.C4306h;
import r0.C4307i;

/* JADX INFO: renamed from: n.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3996w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f34825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3303a f34826b;

    public C3996w(EditText editText) {
        this.f34825a = editText;
        this.f34826b = new C3303a(editText);
    }

    public final KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((Za.J) this.f34826b.f31009b).getClass();
        if (keyListener instanceof C4303e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new C4303e(keyListener);
    }

    public final void b(AttributeSet attributeSet, int i7) {
        TypedArray typedArrayObtainStyledAttributes = this.f34825a.getContext().obtainStyledAttributes(attributeSet, h.a.f32485i, i7, 0);
        try {
            boolean z3 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z3);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final C4300b c(InputConnection inputConnection, EditorInfo editorInfo) {
        C3303a c3303a = this.f34826b;
        if (inputConnection == null) {
            c3303a.getClass();
            inputConnection = null;
        } else {
            Za.J j = (Za.J) c3303a.f31009b;
            j.getClass();
            if (!(inputConnection instanceof C4300b)) {
                inputConnection = new C4300b((EditText) j.f8936b, inputConnection, editorInfo);
            }
        }
        return (C4300b) inputConnection;
    }

    public final void d(boolean z3) {
        C4307i c4307i = (C4307i) ((Za.J) this.f34826b.f31009b).f8937c;
        if (c4307i.f36596c != z3) {
            if (c4307i.f36595b != null) {
                C4179h c4179hA = C4179h.a();
                C4306h c4306h = c4307i.f36595b;
                c4179hA.getClass();
                L.f.d(c4306h, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = c4179hA.f35771a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    c4179hA.f35772b.remove(c4306h);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            c4307i.f36596c = z3;
            if (z3) {
                C4307i.a(c4307i.f36594a, C4179h.a().b());
            }
        }
    }
}
