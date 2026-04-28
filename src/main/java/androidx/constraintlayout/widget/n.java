package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9625d;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.f9650g);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 1) {
                this.f9624c = typedArrayObtainStyledAttributes.getFloat(index, this.f9624c);
            } else if (index == 0) {
                int i9 = typedArrayObtainStyledAttributes.getInt(index, this.f9622a);
                this.f9622a = i9;
                this.f9622a = p.f9638d[i9];
            } else if (index == 4) {
                this.f9623b = typedArrayObtainStyledAttributes.getInt(index, this.f9623b);
            } else if (index == 3) {
                this.f9625d = typedArrayObtainStyledAttributes.getFloat(index, this.f9625d);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
