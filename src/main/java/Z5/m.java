package Z5;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u[] f8826a = new u[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f8827b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f8828c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f8829d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f8830e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f8831f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f8832g = new u();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f8833h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f8834i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f8835l = true;

    public m() {
        for (int i7 = 0; i7 < 4; i7++) {
            this.f8826a[i7] = new u();
            this.f8827b[i7] = new Matrix();
            this.f8828c[i7] = new Matrix();
        }
    }

    public final void a(k kVar, float f5, RectF rectF, V6.c cVar, Path path) {
        Matrix[] matrixArr;
        Matrix[] matrixArr2;
        u[] uVarArr;
        int i7;
        float[] fArr;
        int i9;
        m mVar = this;
        path.rewind();
        Path path2 = mVar.f8830e;
        path2.rewind();
        Path path3 = mVar.f8831f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i10 = 0;
        while (true) {
            matrixArr = mVar.f8828c;
            matrixArr2 = mVar.f8827b;
            uVarArr = mVar.f8826a;
            i7 = 4;
            fArr = mVar.f8833h;
            if (i10 >= 4) {
                break;
            }
            c cVar2 = i10 != 1 ? i10 != 2 ? i10 != 3 ? kVar.f8820f : kVar.f8819e : kVar.f8822h : kVar.f8821g;
            Yb.d dVar = i10 != 1 ? i10 != 2 ? i10 != 3 ? kVar.f8816b : kVar.f8815a : kVar.f8818d : kVar.f8817c;
            u uVar = uVarArr[i10];
            dVar.getClass();
            dVar.Z(uVar, f5, cVar2.a(rectF));
            int i11 = i10 + 1;
            float f10 = (i11 % 4) * 90;
            matrixArr2[i10].reset();
            PointF pointF = mVar.f8829d;
            if (i10 == 1) {
                i9 = i11;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i10 == 2) {
                i9 = i11;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i10 != 3) {
                i9 = i11;
                pointF.set(rectF.right, rectF.top);
            } else {
                i9 = i11;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i10].setTranslate(pointF.x, pointF.y);
            matrixArr2[i10].preRotate(f10);
            u uVar2 = uVarArr[i10];
            fArr[0] = uVar2.f8855b;
            fArr[1] = uVar2.f8856c;
            matrixArr2[i10].mapPoints(fArr);
            matrixArr[i10].reset();
            matrixArr[i10].setTranslate(fArr[0], fArr[1]);
            matrixArr[i10].preRotate(f10);
            i10 = i9;
        }
        int i12 = 0;
        while (i12 < i7) {
            u uVar3 = uVarArr[i12];
            uVar3.getClass();
            fArr[0] = 0.0f;
            fArr[1] = uVar3.f8854a;
            matrixArr2[i12].mapPoints(fArr);
            if (i12 == 0) {
                path.moveTo(fArr[0], fArr[1]);
            } else {
                path.lineTo(fArr[0], fArr[1]);
            }
            uVarArr[i12].b(matrixArr2[i12], path);
            if (cVar != null) {
                u uVar4 = uVarArr[i12];
                Matrix matrix = matrixArr2[i12];
                g gVar = (g) cVar.f7952b;
                BitSet bitSet = gVar.f8786d;
                uVar4.getClass();
                bitSet.set(i12, false);
                uVar4.a(uVar4.f8858e);
                gVar.f8784b[i12] = new n(new ArrayList(uVar4.f8860g), new Matrix(matrix));
            }
            int i13 = i12 + 1;
            int i14 = i13 % 4;
            u uVar5 = uVarArr[i12];
            fArr[0] = uVar5.f8855b;
            fArr[1] = uVar5.f8856c;
            matrixArr2[i12].mapPoints(fArr);
            u uVar6 = uVarArr[i14];
            uVar6.getClass();
            float[] fArr2 = mVar.f8834i;
            fArr2[0] = 0.0f;
            fArr2[1] = uVar6.f8854a;
            matrixArr2[i14].mapPoints(fArr2);
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            u uVar7 = uVarArr[i12];
            fArr[0] = uVar7.f8855b;
            fArr[1] = uVar7.f8856c;
            matrixArr2[i12].mapPoints(fArr);
            if (i12 == 1 || i12 == 3) {
                Math.abs(rectF.centerX() - fArr[0]);
            } else {
                Math.abs(rectF.centerY() - fArr[1]);
            }
            u uVar8 = mVar.f8832g;
            uVar8.d(0.0f, 270.0f, 0.0f);
            (i12 != 1 ? i12 != 2 ? i12 != 3 ? kVar.j : kVar.f8823i : kVar.f8824l : kVar.k).getClass();
            uVar8.c(fMax, 0.0f);
            Path path4 = mVar.j;
            path4.reset();
            uVar8.b(matrixArr[i12], path4);
            if (mVar.f8835l && (mVar.b(path4, i12) || mVar.b(path4, i14))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = 0.0f;
                fArr[1] = uVar8.f8854a;
                matrixArr[i12].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                uVar8.b(matrixArr[i12], path2);
            } else {
                uVar8.b(matrixArr[i12], path);
            }
            if (cVar != null) {
                Matrix matrix2 = matrixArr[i12];
                g gVar2 = (g) cVar.f7952b;
                gVar2.f8786d.set(i12 + 4, false);
                uVar8.a(uVar8.f8858e);
                gVar2.f8785c[i12] = new n(new ArrayList(uVar8.f8860g), new Matrix(matrix2));
            }
            i7 = 4;
            mVar = this;
            i12 = i13;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean b(Path path, int i7) {
        Path path2 = this.k;
        path2.reset();
        this.f8826a[i7].b(this.f8827b[i7], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
