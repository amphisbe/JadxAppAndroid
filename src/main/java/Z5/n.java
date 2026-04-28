package Z5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f8837d;

    public n(ArrayList arrayList, Matrix matrix) {
        this.f8836c = arrayList;
        this.f8837d = matrix;
    }

    @Override // Z5.t
    public final void a(Matrix matrix, Y5.a aVar, int i7, Canvas canvas) {
        Iterator it = this.f8836c.iterator();
        while (it.hasNext()) {
            ((t) it.next()).a(this.f8837d, aVar, i7, canvas);
        }
    }
}
