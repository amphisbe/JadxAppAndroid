package n;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: renamed from: n.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3998x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f34837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o7.h f34838b;

    public C3998x(TextView textView) {
        this.f34837a = textView;
        this.f34838b = new o7.h(textView);
    }

    public final void a(AttributeSet attributeSet, int i7) {
        TypedArray typedArrayObtainStyledAttributes = this.f34837a.getContext().obtainStyledAttributes(attributeSet, h.a.f32485i, i7, 0);
        try {
            boolean z3 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            c(z3);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(boolean z3) {
        ((android.support.v4.media.session.a) this.f34838b.f35541b).N(z3);
    }

    public final void c(boolean z3) {
        ((android.support.v4.media.session.a) this.f34838b.f35541b).O(z3);
    }
}
