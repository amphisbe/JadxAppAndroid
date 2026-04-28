package L1;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f5260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f5263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f5265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5268i;
    public final Matrix j;
    public String k;

    public i() {
        this.f5260a = new Matrix();
        this.f5261b = new ArrayList();
        this.f5262c = 0.0f;
        this.f5263d = 0.0f;
        this.f5264e = 0.0f;
        this.f5265f = 1.0f;
        this.f5266g = 1.0f;
        this.f5267h = 0.0f;
        this.f5268i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }

    @Override // L1.j
    public final boolean a() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f5261b;
            if (i7 >= arrayList.size()) {
                return false;
            }
            if (((j) arrayList.get(i7)).a()) {
                return true;
            }
            i7++;
        }
    }

    @Override // L1.j
    public final boolean b(int[] iArr) {
        int i7 = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.f5261b;
            if (i7 >= arrayList.size()) {
                return zB;
            }
            zB |= ((j) arrayList.get(i7)).b(iArr);
            i7++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.f5263d, -this.f5264e);
        matrix.postScale(this.f5265f, this.f5266g);
        matrix.postRotate(this.f5262c, 0.0f, 0.0f);
        matrix.postTranslate(this.f5267h + this.f5263d, this.f5268i + this.f5264e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.f5263d;
    }

    public float getPivotY() {
        return this.f5264e;
    }

    public float getRotation() {
        return this.f5262c;
    }

    public float getScaleX() {
        return this.f5265f;
    }

    public float getScaleY() {
        return this.f5266g;
    }

    public float getTranslateX() {
        return this.f5267h;
    }

    public float getTranslateY() {
        return this.f5268i;
    }

    public void setPivotX(float f5) {
        if (f5 != this.f5263d) {
            this.f5263d = f5;
            c();
        }
    }

    public void setPivotY(float f5) {
        if (f5 != this.f5264e) {
            this.f5264e = f5;
            c();
        }
    }

    public void setRotation(float f5) {
        if (f5 != this.f5262c) {
            this.f5262c = f5;
            c();
        }
    }

    public void setScaleX(float f5) {
        if (f5 != this.f5265f) {
            this.f5265f = f5;
            c();
        }
    }

    public void setScaleY(float f5) {
        if (f5 != this.f5266g) {
            this.f5266g = f5;
            c();
        }
    }

    public void setTranslateX(float f5) {
        if (f5 != this.f5267h) {
            this.f5267h = f5;
            c();
        }
    }

    public void setTranslateY(float f5) {
        if (f5 != this.f5268i) {
            this.f5268i = f5;
            c();
        }
    }

    public i(i iVar, r.e eVar) {
        k gVar;
        this.f5260a = new Matrix();
        this.f5261b = new ArrayList();
        this.f5262c = 0.0f;
        this.f5263d = 0.0f;
        this.f5264e = 0.0f;
        this.f5265f = 1.0f;
        this.f5266g = 1.0f;
        this.f5267h = 0.0f;
        this.f5268i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.f5262c = iVar.f5262c;
        this.f5263d = iVar.f5263d;
        this.f5264e = iVar.f5264e;
        this.f5265f = iVar.f5265f;
        this.f5266g = iVar.f5266g;
        this.f5267h = iVar.f5267h;
        this.f5268i = iVar.f5268i;
        String str = iVar.k;
        this.k = str;
        if (str != null) {
            eVar.put(str, this);
        }
        matrix.set(iVar.j);
        ArrayList arrayList = iVar.f5261b;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            Object obj = arrayList.get(i7);
            if (obj instanceof i) {
                this.f5261b.add(new i((i) obj, eVar));
            } else {
                if (obj instanceof h) {
                    h hVar = (h) obj;
                    h hVar2 = new h(hVar);
                    hVar2.f5252e = 0.0f;
                    hVar2.f5254g = 1.0f;
                    hVar2.f5255h = 1.0f;
                    hVar2.f5256i = 0.0f;
                    hVar2.j = 1.0f;
                    hVar2.k = 0.0f;
                    hVar2.f5257l = Paint.Cap.BUTT;
                    hVar2.f5258m = Paint.Join.MITER;
                    hVar2.f5259n = 4.0f;
                    hVar2.f5251d = hVar.f5251d;
                    hVar2.f5252e = hVar.f5252e;
                    hVar2.f5254g = hVar.f5254g;
                    hVar2.f5253f = hVar.f5253f;
                    hVar2.f5271c = hVar.f5271c;
                    hVar2.f5255h = hVar.f5255h;
                    hVar2.f5256i = hVar.f5256i;
                    hVar2.j = hVar.j;
                    hVar2.k = hVar.k;
                    hVar2.f5257l = hVar.f5257l;
                    hVar2.f5258m = hVar.f5258m;
                    hVar2.f5259n = hVar.f5259n;
                    gVar = hVar2;
                } else if (obj instanceof g) {
                    gVar = new g((g) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f5261b.add(gVar);
                Object obj2 = gVar.f5270b;
                if (obj2 != null) {
                    eVar.put(obj2, gVar);
                }
            }
        }
    }
}
