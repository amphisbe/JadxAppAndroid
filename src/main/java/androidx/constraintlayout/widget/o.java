package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final SparseIntArray f9626n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9635i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9636l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9637m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9626n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f9652i);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            switch (f9626n.get(index)) {
                case 1:
                    this.f9627a = typedArrayObtainStyledAttributes.getFloat(index, this.f9627a);
                    break;
                case 2:
                    this.f9628b = typedArrayObtainStyledAttributes.getFloat(index, this.f9628b);
                    break;
                case 3:
                    this.f9629c = typedArrayObtainStyledAttributes.getFloat(index, this.f9629c);
                    break;
                case 4:
                    this.f9630d = typedArrayObtainStyledAttributes.getFloat(index, this.f9630d);
                    break;
                case 5:
                    this.f9631e = typedArrayObtainStyledAttributes.getFloat(index, this.f9631e);
                    break;
                case 6:
                    this.f9632f = typedArrayObtainStyledAttributes.getDimension(index, this.f9632f);
                    break;
                case 7:
                    this.f9633g = typedArrayObtainStyledAttributes.getDimension(index, this.f9633g);
                    break;
                case 8:
                    this.f9635i = typedArrayObtainStyledAttributes.getDimension(index, this.f9635i);
                    break;
                case 9:
                    this.j = typedArrayObtainStyledAttributes.getDimension(index, this.j);
                    break;
                case 10:
                    this.k = typedArrayObtainStyledAttributes.getDimension(index, this.k);
                    break;
                case 11:
                    this.f9636l = true;
                    this.f9637m = typedArrayObtainStyledAttributes.getDimension(index, this.f9637m);
                    break;
                case 12:
                    this.f9634h = p.f(typedArrayObtainStyledAttributes, index, this.f9634h);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
