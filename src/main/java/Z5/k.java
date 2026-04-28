package Z5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Yb.d f8815a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Yb.d f8816b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Yb.d f8817c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Yb.d f8818d = new i();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f8819e = new a(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f8820f = new a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f8821g = new a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f8822h = new a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f8823i = new e(0);
    public e j = new e(0);
    public e k = new e(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f8824l = new e(0);

    public static j a(Context context, int i7, int i9, a aVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i7);
        if (i9 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i9);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(C5.a.f919B);
        try {
            int i10 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i11 = typedArrayObtainStyledAttributes.getInt(3, i10);
            int i12 = typedArrayObtainStyledAttributes.getInt(4, i10);
            int i13 = typedArrayObtainStyledAttributes.getInt(2, i10);
            int i14 = typedArrayObtainStyledAttributes.getInt(1, i10);
            c cVarC = c(typedArrayObtainStyledAttributes, 5, aVar);
            c cVarC2 = c(typedArrayObtainStyledAttributes, 8, cVarC);
            c cVarC3 = c(typedArrayObtainStyledAttributes, 9, cVarC);
            c cVarC4 = c(typedArrayObtainStyledAttributes, 7, cVarC);
            c cVarC5 = c(typedArrayObtainStyledAttributes, 6, cVarC);
            j jVar = new j();
            Yb.d dVarN = Yb.l.N(i11);
            jVar.f8805a = dVarN;
            j.b(dVarN);
            jVar.f8809e = cVarC2;
            Yb.d dVarN2 = Yb.l.N(i12);
            jVar.f8806b = dVarN2;
            j.b(dVarN2);
            jVar.f8810f = cVarC3;
            Yb.d dVarN3 = Yb.l.N(i13);
            jVar.f8807c = dVarN3;
            j.b(dVarN3);
            jVar.f8811g = cVarC4;
            Yb.d dVarN4 = Yb.l.N(i14);
            jVar.f8808d = dVarN4;
            j.b(dVarN4);
            jVar.f8812h = cVarC5;
            return jVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static j b(Context context, AttributeSet attributeSet, int i7, int i9) {
        a aVar = new a(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5.a.f945v, i7, i9);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    public static c c(TypedArray typedArray, int i7, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i7);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i9 = typedValuePeekValue.type;
        return i9 == 5 ? new a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics())) : i9 == 6 ? new h(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public final boolean d(RectF rectF) {
        boolean z3 = this.f8824l.getClass().equals(e.class) && this.j.getClass().equals(e.class) && this.f8823i.getClass().equals(e.class) && this.k.getClass().equals(e.class);
        float fA = this.f8819e.a(rectF);
        return z3 && ((this.f8820f.a(rectF) > fA ? 1 : (this.f8820f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f8822h.a(rectF) > fA ? 1 : (this.f8822h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f8821g.a(rectF) > fA ? 1 : (this.f8821g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f8816b instanceof i) && (this.f8815a instanceof i) && (this.f8817c instanceof i) && (this.f8818d instanceof i));
    }

    public final j e() {
        j jVar = new j();
        jVar.f8805a = this.f8815a;
        jVar.f8806b = this.f8816b;
        jVar.f8807c = this.f8817c;
        jVar.f8808d = this.f8818d;
        jVar.f8809e = this.f8819e;
        jVar.f8810f = this.f8820f;
        jVar.f8811g = this.f8821g;
        jVar.f8812h = this.f8822h;
        jVar.f8813i = this.f8823i;
        jVar.j = this.j;
        jVar.k = this.k;
        jVar.f8814l = this.f8824l;
        return jVar;
    }
}
