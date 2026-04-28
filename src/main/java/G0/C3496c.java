package g0;

import N.i;
import android.graphics.Rect;
import java.util.Comparator;

/* JADX INFO: renamed from: g0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3496c implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f32004a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f32005b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B8.c f32007d;

    public C3496c(boolean z3, B8.c cVar) {
        this.f32006c = z3;
        this.f32007d = cVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.f32007d.getClass();
        Rect rect = this.f32004a;
        ((i) obj).f(rect);
        Rect rect2 = this.f32005b;
        ((i) obj2).f(rect2);
        int i7 = rect.top;
        int i9 = rect2.top;
        if (i7 < i9) {
            return -1;
        }
        if (i7 > i9) {
            return 1;
        }
        int i10 = rect.left;
        int i11 = rect2.left;
        boolean z3 = this.f32006c;
        if (i10 < i11) {
            return z3 ? 1 : -1;
        }
        if (i10 > i11) {
            return z3 ? -1 : 1;
        }
        int i12 = rect.bottom;
        int i13 = rect2.bottom;
        if (i12 < i13) {
            return -1;
        }
        if (i12 > i13) {
            return 1;
        }
        int i14 = rect.right;
        int i15 = rect2.right;
        if (i14 < i15) {
            return z3 ? 1 : -1;
        }
        if (i14 > i15) {
            return z3 ? -1 : 1;
        }
        return 0;
    }
}
