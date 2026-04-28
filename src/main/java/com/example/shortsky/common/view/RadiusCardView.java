package com.example.shortsky.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import com.example.shortsky.j;

/* JADX INFO: loaded from: classes2.dex */
public class RadiusCardView extends CardView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f19211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f19212i;
    public final float j;
    public final float k;

    public RadiusCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setRadius(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f19250a);
        this.f19211h = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.f19212i = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.j = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        this.k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        setBackground(new ColorDrawable());
    }

    private RectF getRectF() {
        Rect rect = new Rect();
        getDrawingRect(rect);
        return new RectF(rect);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Path path = new Path();
        RectF rectF = getRectF();
        float f5 = this.j;
        float f10 = this.k;
        float f11 = this.f19211h;
        float f12 = this.f19212i;
        path.addRoundRect(rectF, new float[]{f11, f11, f12, f12, f5, f5, f10, f10}, Path.Direction.CW);
        canvas.clipPath(path, Region.Op.INTERSECT);
        super.onDraw(canvas);
    }
}
