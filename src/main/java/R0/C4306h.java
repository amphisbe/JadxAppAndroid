package r0;

import android.widget.EditText;
import java.lang.ref.WeakReference;
import p0.AbstractC4177f;

/* JADX INFO: renamed from: r0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4306h extends AbstractC4177f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f36593a;

    public C4306h(EditText editText) {
        this.f36593a = new WeakReference(editText);
    }

    @Override // p0.AbstractC4177f
    public final void a() {
        C4307i.a((EditText) this.f36593a.get(), 1);
    }
}
