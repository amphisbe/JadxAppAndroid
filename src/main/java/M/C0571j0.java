package M;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: M.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0571j0 extends Lambda implements W9.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0571j0 f5531e = new C0571j0(1);

    @Override // W9.l
    public final Object invoke(Object obj) {
        View view = (View) obj;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            return new C0573k0(viewGroup);
        }
        return null;
    }
}
