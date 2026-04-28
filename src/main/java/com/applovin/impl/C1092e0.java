package com.applovin.impl;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinMediationProvider;

/* JADX INFO: renamed from: com.applovin.impl.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1092e0 extends View {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f13823w = Color.rgb(66, 145, 241);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f13824x = Color.rgb(66, 145, 241);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f13825y = Color.rgb(66, 145, 241);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f13826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f13827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Paint f13828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paint f13829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RectF f13830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f13831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f13833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13834i;
    private int j;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f13835l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f13836m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f13837n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f13838o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f13839p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f13840q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f13841r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f13842s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final float f13843t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f13844u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f13845v;

    /* JADX INFO: renamed from: com.applovin.impl.e0$a */
    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static float c(Resources resources, float f5) {
            return (f5 * resources.getDisplayMetrics().density) + 0.5f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static float d(Resources resources, float f5) {
            return f5 * resources.getDisplayMetrics().scaledDensity;
        }
    }

    public C1092e0(Context context) {
        this(context, null);
    }

    private float getProgressAngle() {
        return (getProgress() / this.j) * 360.0f;
    }

    public void a() {
        this.k = f13823w;
        this.f13832g = f13824x;
        this.f13831f = this.f13843t;
        setMax(100);
        setProgress(0);
        this.f13835l = this.f13842s;
        this.f13836m = 0;
        this.f13839p = this.f13844u;
        this.f13833h = f13825y;
    }

    public void b() {
        TextPaint textPaint = new TextPaint();
        this.f13828c = textPaint;
        textPaint.setColor(this.f13832g);
        this.f13828c.setTextSize(this.f13831f);
        this.f13828c.setAntiAlias(true);
        TextPaint textPaint2 = new TextPaint();
        this.f13829d = textPaint2;
        textPaint2.setColor(this.f13833h);
        this.f13829d.setTextSize(this.f13839p);
        this.f13829d.setAntiAlias(true);
        Paint paint = new Paint();
        this.f13826a = paint;
        paint.setColor(this.k);
        this.f13826a.setStyle(Paint.Style.STROKE);
        this.f13826a.setAntiAlias(true);
        this.f13826a.setStrokeWidth(this.f13835l);
        Paint paint2 = new Paint();
        this.f13827b = paint2;
        paint2.setColor(this.f13836m);
        this.f13827b.setAntiAlias(true);
    }

    public int getFinishedStrokeColor() {
        return this.k;
    }

    public float getFinishedStrokeWidth() {
        return this.f13835l;
    }

    public int getInnerBackgroundColor() {
        return this.f13836m;
    }

    public String getInnerBottomText() {
        return this.f13840q;
    }

    public int getInnerBottomTextColor() {
        return this.f13833h;
    }

    public float getInnerBottomTextSize() {
        return this.f13839p;
    }

    public int getMax() {
        return this.j;
    }

    public String getPrefixText() {
        return this.f13837n;
    }

    public int getProgress() {
        return this.f13834i;
    }

    public String getSuffixText() {
        return this.f13838o;
    }

    public int getTextColor() {
        return this.f13832g;
    }

    public float getTextSize() {
        return this.f13831f;
    }

    @Override // android.view.View
    public void invalidate() {
        b();
        super.invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f5 = this.f13835l;
        this.f13830e.set(f5, f5, getWidth() - f5, getHeight() - f5);
        float width = getWidth();
        float f10 = this.f13835l;
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((width - f10) + f10) / 2.0f, this.f13827b);
        canvas.drawArc(this.f13830e, 270.0f, -getProgressAngle(), false, this.f13826a);
        String str = this.f13837n + this.f13834i + this.f13838o;
        if (!TextUtils.isEmpty(str)) {
            canvas.drawText(str, (getWidth() - this.f13828c.measureText(str)) / 2.0f, (getWidth() - (this.f13828c.ascent() + this.f13828c.descent())) / 2.0f, this.f13828c);
        }
        if (TextUtils.isEmpty(getInnerBottomText())) {
            return;
        }
        this.f13829d.setTextSize(this.f13839p);
        canvas.drawText(getInnerBottomText(), (getWidth() - this.f13829d.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.f13841r) - ((this.f13828c.ascent() + this.f13828c.descent()) / 2.0f), this.f13829d);
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        setMeasuredDimension(a(i7), a(i9));
        this.f13841r = getHeight() - ((getHeight() * 3) / 4);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f13832g = bundle.getInt("text_color");
        this.f13831f = bundle.getFloat("text_size");
        this.f13839p = bundle.getFloat("inner_bottom_text_size");
        this.f13840q = bundle.getString("inner_bottom_text");
        this.f13833h = bundle.getInt("inner_bottom_text_color");
        this.k = bundle.getInt("finished_stroke_color");
        this.f13835l = bundle.getFloat("finished_stroke_width");
        this.f13836m = bundle.getInt("inner_background_color");
        b();
        setMax(bundle.getInt(AppLovinMediationProvider.MAX));
        setProgress(bundle.getInt(NotificationCompat.CATEGORY_PROGRESS));
        this.f13837n = bundle.getString("prefix");
        this.f13838o = bundle.getString("suffix");
        super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getTextSize());
        bundle.putFloat("inner_bottom_text_size", getInnerBottomTextSize());
        bundle.putFloat("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putString("inner_bottom_text", getInnerBottomText());
        bundle.putInt("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putInt(AppLovinMediationProvider.MAX, getMax());
        bundle.putInt(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putString("suffix", getSuffixText());
        bundle.putString("prefix", getPrefixText());
        bundle.putFloat("finished_stroke_width", getFinishedStrokeWidth());
        bundle.putInt("inner_background_color", getInnerBackgroundColor());
        return bundle;
    }

    public void setFinishedStrokeColor(int i7) {
        this.k = i7;
        invalidate();
    }

    public void setFinishedStrokeWidth(float f5) {
        this.f13835l = f5;
        invalidate();
    }

    public void setInnerBackgroundColor(int i7) {
        this.f13836m = i7;
        invalidate();
    }

    public void setInnerBottomText(String str) {
        this.f13840q = str;
        invalidate();
    }

    public void setInnerBottomTextColor(int i7) {
        this.f13833h = i7;
        invalidate();
    }

    public void setInnerBottomTextSize(float f5) {
        this.f13839p = f5;
        invalidate();
    }

    public void setMax(int i7) {
        if (i7 > 0) {
            this.j = i7;
            invalidate();
        }
    }

    public void setPrefixText(String str) {
        this.f13837n = str;
        invalidate();
    }

    public void setProgress(int i7) {
        this.f13834i = i7;
        if (i7 > getMax()) {
            this.f13834i %= getMax();
        }
        invalidate();
    }

    public void setSuffixText(String str) {
        this.f13838o = str;
        invalidate();
    }

    public void setTextColor(int i7) {
        this.f13832g = i7;
        invalidate();
    }

    public void setTextSize(float f5) {
        this.f13831f = f5;
        invalidate();
    }

    public C1092e0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C1092e0(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f13830e = new RectF();
        this.f13834i = 0;
        this.f13837n = "";
        this.f13838o = "";
        this.f13840q = "";
        this.f13843t = a.d(getResources(), 14.0f);
        this.f13845v = (int) a.c(getResources(), 100.0f);
        this.f13842s = a.c(getResources(), 4.0f);
        this.f13844u = a.d(getResources(), 18.0f);
        a();
        b();
    }

    private int a(int i7) {
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        if (mode == 1073741824) {
            return size;
        }
        int i9 = this.f13845v;
        return mode == Integer.MIN_VALUE ? Math.min(i9, size) : i9;
    }
}
