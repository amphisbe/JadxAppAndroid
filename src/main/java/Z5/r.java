package Z5;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8850c;

    @Override // Z5.s
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f8851a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f8849b, this.f8850c);
        path.transform(matrix);
    }
}
