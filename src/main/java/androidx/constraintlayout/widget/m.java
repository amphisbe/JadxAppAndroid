package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import u.AbstractC4479a;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final SparseIntArray j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f9620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9621i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        j = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f9649f);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            switch (j.get(index)) {
                case 1:
                    this.f9617e = typedArrayObtainStyledAttributes.getFloat(index, this.f9617e);
                    break;
                case 2:
                    this.f9615c = typedArrayObtainStyledAttributes.getInt(index, this.f9615c);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        String str = AbstractC4479a.f37710a[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f9613a = p.f(typedArrayObtainStyledAttributes, index, this.f9613a);
                    break;
                case 6:
                    this.f9614b = typedArrayObtainStyledAttributes.getInteger(index, this.f9614b);
                    break;
                case 7:
                    this.f9616d = typedArrayObtainStyledAttributes.getFloat(index, this.f9616d);
                    break;
                case 8:
                    this.f9619g = typedArrayObtainStyledAttributes.getInteger(index, this.f9619g);
                    break;
                case 9:
                    this.f9618f = typedArrayObtainStyledAttributes.getFloat(index, this.f9618f);
                    break;
                case 10:
                    int i9 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i9 == 1) {
                        this.f9621i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    } else if (i9 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f9620h = string;
                        if (string.indexOf("/") > 0) {
                            this.f9621i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        }
                    } else {
                        typedArrayObtainStyledAttributes.getInteger(index, this.f9621i);
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
