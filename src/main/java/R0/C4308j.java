package r0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import p0.C4179h;

/* JADX INFO: renamed from: r0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4308j implements TransformationMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TransformationMethod f36597a;

    public C4308j(TransformationMethod transformationMethod) {
        this.f36597a = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f36597a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || C4179h.a().b() != 1) {
            return charSequence;
        }
        C4179h c4179hA = C4179h.a();
        c4179hA.getClass();
        return c4179hA.e(charSequence, 0, charSequence.length());
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z3, int i7, Rect rect) {
        TransformationMethod transformationMethod = this.f36597a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z3, i7, rect);
        }
    }
}
