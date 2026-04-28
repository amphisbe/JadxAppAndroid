package d6;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f31098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f31099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f31100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f31101d;

    public n(m mVar) {
        this.f31098a = mVar.f31078a;
        this.f31099b = mVar;
        this.f31100c = mVar.getContext();
        this.f31101d = mVar.f31084g;
    }

    public void a() {
    }

    public void b() {
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public com.ss.ttvideoengine.strategy.f h() {
        return null;
    }

    public boolean i(int i7) {
        return true;
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return this instanceof i;
    }

    public boolean l() {
        return false;
    }

    public void m(EditText editText) {
    }

    public void n(N.i iVar) {
    }

    public void o(AccessibilityEvent accessibilityEvent) {
    }

    public void p(boolean z3) {
    }

    public final void q() {
        this.f31099b.f(false);
    }

    public void r() {
    }

    public void s() {
    }
}
