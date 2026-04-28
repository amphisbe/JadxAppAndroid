package n;

import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: n.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4002z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f34844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I.e f34845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34846c = 0;

    public C4002z(ImageView imageView) {
        this.f34844a = imageView;
    }

    public final void a() {
        I.e eVar;
        ImageView imageView = this.f34844a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            AbstractC3985q0.a(drawable);
        }
        if (drawable == null || (eVar = this.f34845b) == null) {
            return;
        }
        C3990t.e(drawable, eVar, imageView.getDrawableState());
    }

    public final void b(AttributeSet attributeSet, int i7) {
        int resourceId;
        ImageView imageView = this.f34844a;
        Context context = imageView.getContext();
        int[] iArr = h.a.f32482f;
        a2.f fVarZ = a2.f.z(context, attributeSet, iArr, i7);
        AbstractC0561e0.o(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) fVarZ.f9077c, i7);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) fVarZ.f9077c;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC4550a.o(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC3985q0.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                S.f.c(imageView, fVarZ.r(2));
            }
            if (typedArray.hasValue(3)) {
                S.f.d(imageView, AbstractC3985q0.b(typedArray.getInt(3, -1), null));
            }
            fVarZ.B();
        } catch (Throwable th) {
            fVarZ.B();
            throw th;
        }
    }
}
