package v7;

import android.view.View;
import u7.AbstractC4504a;

/* JADX INFO: renamed from: v7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4530b {
    public static i b(androidx.viewpager.widget.b bVar, D9.d dVar) {
        if (AbstractC4504a.f37845a.f27a) {
            return new i(bVar, dVar);
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public abstract void a(View view, e eVar);

    public abstract void c();

    public abstract void d(View view);

    public abstract void e();

    public abstract void f();
}
