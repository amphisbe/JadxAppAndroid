package L9;

import M.AbstractC0561e0;
import M.C0552a;
import M.C0554b;
import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import n6.C4034b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f5383d;

    public f() {
        if (C4034b.f35011a == null) {
            C4034b.f35011a = new C4034b();
        }
    }

    public int a(int i7) {
        if (i7 < this.f5382c) {
            return ((ByteBuffer) this.f5383d).getShort(this.f5381b + i7);
        }
        return 0;
    }

    public void b() {
        if (((g) this.f5383d).f5392h != this.f5382c) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object e(View view);

    public abstract void g(View view, Object obj);

    public void h() {
        while (true) {
            int i7 = this.f5380a;
            g gVar = (g) this.f5383d;
            if (i7 >= gVar.f5390f || gVar.f5387c[i7] >= 0) {
                return;
            } else {
                this.f5380a = i7 + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.f5380a < ((g) this.f5383d).f5390f;
    }

    public void i(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f5381b) {
            g(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f5381b) {
            tag = e(view);
        } else {
            tag = view.getTag(this.f5380a);
            if (!((Class) this.f5383d).isInstance(tag)) {
                tag = null;
            }
        }
        if (j(tag, obj)) {
            View.AccessibilityDelegate accessibilityDelegateD = AbstractC0561e0.d(view);
            C0554b c0554b = accessibilityDelegateD == null ? null : accessibilityDelegateD instanceof C0552a ? ((C0552a) accessibilityDelegateD).f5502a : new C0554b(accessibilityDelegateD);
            if (c0554b == null) {
                c0554b = new C0554b();
            }
            AbstractC0561e0.p(view, c0554b);
            view.setTag(this.f5380a, obj);
            AbstractC0561e0.i(this.f5382c, view);
        }
    }

    public abstract boolean j(Object obj, Object obj2);

    public void remove() {
        b();
        if (this.f5381b == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        g gVar = (g) this.f5383d;
        gVar.e();
        gVar.o(this.f5381b);
        this.f5381b = -1;
        this.f5382c = gVar.f5392h;
    }
}
