package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.engine.b;
import com.mbridge.msdk.dycreator.engine.c;
import com.mbridge.msdk.foundation.tools.p0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class MBCusRoundImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Xfermode f24689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24690f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24691g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24692h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f24693i;
    private int j;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f24694l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f24695m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f24696n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float[] f24697o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float[] f24698p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private RectF f24699q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RectF f24700r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f24701s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f24702t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Path f24703u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Paint f24704v;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24705a;

        static {
            int[] iArr = new int[c.values().length];
            f24705a = iArr;
            try {
                iArr[c.id.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24705a[c.src.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24705a[c.background.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24705a[c.contentDescription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24705a[c.tag.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24705a[c.visibility.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24705a[c.scaleType.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f24705a[c.padding.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f24705a[c.paddingTop.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f24705a[c.paddingBottom.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f24705a[c.paddingLeft.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f24705a[c.paddingRight.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f24705a[c.layout_width.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f24705a[c.layout_height.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f24705a[c.gravity.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f24705a[c.layout_gravity.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    public MBCusRoundImageView(Context context) {
        this(context, null);
    }

    private void a(Canvas canvas) {
        a(canvas, this.f24695m, this.f24696n, this.f24700r, this.f24697o);
    }

    private void b() {
        int i7;
        int i9;
        int i10;
        try {
            if (this.f24697o == null || this.f24698p == null) {
                return;
            }
            int i11 = 0;
            while (true) {
                i7 = 2;
                if (i11 >= 2) {
                    break;
                }
                float[] fArr = this.f24697o;
                float f5 = this.f24693i;
                fArr[i11] = f5;
                this.f24698p[i11] = f5 - (this.f24695m / 2.0f);
                i11++;
            }
            while (true) {
                i9 = 4;
                if (i7 >= 4) {
                    break;
                }
                float[] fArr2 = this.f24697o;
                float f10 = this.j;
                fArr2[i7] = f10;
                this.f24698p[i7] = f10 - (this.f24695m / 2.0f);
                i7++;
            }
            while (true) {
                if (i9 >= 6) {
                    break;
                }
                float[] fArr3 = this.f24697o;
                float f11 = this.k;
                fArr3[i9] = f11;
                this.f24698p[i9] = f11 - (this.f24695m / 2.0f);
                i9++;
            }
            for (i10 = 6; i10 < 8; i10++) {
                float[] fArr4 = this.f24697o;
                float f12 = this.f24694l;
                fArr4[i10] = f12;
                this.f24698p[i10] = f12 - (this.f24695m / 2.0f);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void c() {
        RectF rectF = this.f24700r;
        if (rectF != null) {
            float f5 = this.f24695m / 2.0f;
            rectF.set(f5, f5, this.f24690f - f5, this.f24691g - f5);
        }
    }

    private void d() {
        RectF rectF = this.f24699q;
        if (rectF != null) {
            rectF.set(0.0f, 0.0f, this.f24690f, this.f24691g);
        }
    }

    public ViewGroup.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        HashMap<String, c> mapC = b.a().c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i7 = 0; i7 < attributeCount; i7++) {
            c cVar = mapC.get(attributeSet.getAttributeName(i7));
            if (cVar != null) {
                int i9 = AnonymousClass1.f24705a[cVar.ordinal()];
                if (i9 == 6) {
                    String attributeValue = attributeSet.getAttributeValue(i7);
                    if (!TextUtils.isEmpty(attributeValue)) {
                        if (attributeValue.equals("invisible")) {
                            setVisibility(4);
                        } else if (attributeValue.equalsIgnoreCase("gone")) {
                            setVisibility(8);
                        }
                    }
                } else if (i9 == 13) {
                    String attributeValue2 = attributeSet.getAttributeValue(i7);
                    if (attributeValue2.startsWith("f") || attributeValue2.startsWith(t.f21494m)) {
                        layoutParams.width = -1;
                    } else if (attributeValue2.startsWith("wrap")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.width = b.a().a(attributeValue2);
                    }
                } else if (i9 == 14) {
                    String attributeValue3 = attributeSet.getAttributeValue(i7);
                    if (attributeValue3.startsWith("f") || attributeValue3.startsWith(t.f21494m)) {
                        layoutParams.height = -1;
                    } else if (attributeValue3.startsWith("wrap")) {
                        layoutParams.height = -2;
                    } else {
                        layoutParams.height = b.a().a(attributeValue3);
                    }
                }
            }
        }
        return layoutParams;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        try {
            canvas.saveLayer(this.f24699q, null, 31);
            int i7 = this.f24690f;
            int i9 = this.f24695m * 2;
            float f5 = (i7 - i9) * 1.0f;
            float f10 = i7;
            float f11 = this.f24691g;
            canvas.scale(f5 / f10, ((r5 - i9) * 1.0f) / f11, f10 / 2.0f, f11 / 2.0f);
            super.onDraw(canvas);
            Paint paint = this.f24704v;
            if (paint != null) {
                paint.reset();
                this.f24704v.setAntiAlias(true);
                this.f24704v.setStyle(Paint.Style.FILL);
                this.f24704v.setXfermode(this.f24689e);
            }
            Path path = this.f24703u;
            if (path != null) {
                path.reset();
                this.f24703u.addRoundRect(this.f24699q, this.f24698p, Path.Direction.CCW);
            }
            canvas.drawPath(this.f24703u, this.f24704v);
            Paint paint2 = this.f24704v;
            if (paint2 != null) {
                paint2.setXfermode(null);
            }
            canvas.restore();
            if (this.f24701s) {
                a(canvas);
            }
        } catch (Exception e2) {
            p0.a("MBridgeImageView", e2.getMessage());
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        try {
            this.f24690f = i7;
            this.f24691g = i9;
            if (this.f24702t) {
                b();
            } else {
                a();
            }
            c();
            d();
        } catch (Exception e2) {
            p0.b("MBridgeImageView", e2.getMessage());
        }
    }

    public void setAttributeSet(AttributeSet attributeSet) {
        String[] strArrSplit;
        HashMap<String, c> mapC = b.a().c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i7 = 0; i7 < attributeCount; i7++) {
            c cVar = mapC.get(attributeSet.getAttributeName(i7));
            if (cVar != null) {
                switch (AnonymousClass1.f24705a[cVar.ordinal()]) {
                    case 1:
                        String attributeValue = attributeSet.getAttributeValue(i7);
                        if (attributeValue.startsWith("@+id/")) {
                            setId(attributeValue.substring(5).hashCode());
                        }
                        break;
                    case 2:
                        b.a().a(attributeSet.getAttributeValue(i7), this);
                        break;
                    case 3:
                        String attributeValue2 = attributeSet.getAttributeValue(i7);
                        if (attributeValue2.startsWith("#")) {
                            try {
                                strArrSplit = attributeValue2.split("-");
                            } catch (Exception unused) {
                                strArrSplit = null;
                            }
                            if (strArrSplit != null && strArrSplit.length <= 2) {
                                setBackgroundColor(b.a().d(attributeSet.getAttributeValue(i7)));
                            } else if (strArrSplit == null || strArrSplit.length != 3) {
                                setBackgroundColor(b.a().d(attributeSet.getAttributeValue(i7)));
                            } else {
                                try {
                                    GradientDrawable gradientDrawable = new GradientDrawable(GradientOrientationUtils.getOrientation(strArrSplit[2]), new int[]{Color.parseColor(strArrSplit[0]), Color.parseColor(strArrSplit[1])});
                                    gradientDrawable.setGradientType(0);
                                    setBackground(gradientDrawable);
                                } catch (Exception unused2) {
                                    setBackgroundColor(b.a().d(attributeSet.getAttributeValue(i7)));
                                }
                            }
                        } else {
                            if (attributeValue2.startsWith("@drawable/")) {
                                attributeValue2 = attributeValue2.substring(10);
                            }
                            setBackgroundResource(getResources().getIdentifier(attributeValue2, "drawable", getContext().getPackageName()));
                        }
                        break;
                    case 4:
                        String attributeValue3 = attributeSet.getAttributeValue(i7);
                        if (!TextUtils.isEmpty(attributeValue3)) {
                            CharSequence charSequence = (String) com.mbridge.msdk.dycreator.utils.b.f25037a.get(attributeValue3.substring(8));
                            if (!TextUtils.isEmpty(charSequence)) {
                                setContentDescription(charSequence);
                            }
                        }
                        break;
                    case 5:
                        String attributeValue4 = attributeSet.getAttributeValue(i7);
                        if (!TextUtils.isEmpty(attributeValue4)) {
                            String str = com.mbridge.msdk.dycreator.utils.b.f25037a.get(attributeValue4.substring(8));
                            if (!TextUtils.isEmpty(str)) {
                                setTag(str);
                            }
                        }
                        break;
                    case 6:
                        String attributeValue5 = attributeSet.getAttributeValue(i7);
                        if (!TextUtils.isEmpty(attributeValue5)) {
                            if (attributeValue5.equals("invisible")) {
                                setVisibility(4);
                            } else if (attributeValue5.equalsIgnoreCase("gone")) {
                                setVisibility(8);
                            }
                        }
                        break;
                    case 7:
                        String attributeValue6 = attributeSet.getAttributeValue(i7);
                        if (!TextUtils.isEmpty(attributeValue6)) {
                            if (attributeValue6.equals("fitXY")) {
                                setScaleType(ImageView.ScaleType.FIT_XY);
                            } else if (attributeValue6.equals("centerInside")) {
                                setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                            } else if (attributeValue6.equals("centerCrop")) {
                                setScaleType(ImageView.ScaleType.CENTER_CROP);
                            }
                        }
                        break;
                    case 8:
                        int iA = b.a().a(attributeSet.getAttributeValue(i7));
                        this.f24688d = iA;
                        this.f24687c = iA;
                        this.f24686b = iA;
                        this.f24685a = iA;
                        setPadding(iA, iA, iA, iA);
                        break;
                    case 9:
                        int iA2 = b.a().a(attributeSet.getAttributeValue(i7));
                        this.f24686b = iA2;
                        setPadding(this.f24685a, iA2, this.f24687c, this.f24688d);
                        break;
                    case 10:
                        int iA3 = b.a().a(attributeSet.getAttributeValue(i7));
                        this.f24688d = iA3;
                        setPadding(this.f24685a, this.f24686b, this.f24687c, iA3);
                        break;
                    case 11:
                        int iA4 = b.a().a(attributeSet.getAttributeValue(i7));
                        this.f24685a = iA4;
                        setPadding(iA4, this.f24686b, this.f24687c, this.f24688d);
                        break;
                    case 12:
                        int iA5 = b.a().a(attributeSet.getAttributeValue(i7));
                        this.f24687c = iA5;
                        setPadding(this.f24685a, this.f24686b, iA5, this.f24688d);
                        break;
                }
            }
        }
    }

    public void setBorder(int i7, int i9, int i10) {
        this.f24701s = true;
        this.f24695m = i9;
        this.f24696n = i10;
        this.f24692h = i7;
    }

    public void setCornerRadius(int i7) {
        this.f24692h = i7;
    }

    public void setCustomBorder(int i7, int i9, int i10, int i11, int i12, int i13) {
        this.f24701s = true;
        this.f24702t = true;
        this.f24695m = i12;
        this.f24696n = i13;
        this.f24693i = i7;
        this.k = i10;
        this.j = i9;
        this.f24694l = i11;
    }

    public MBCusRoundImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
        try {
            setAttributeSet(attributeSet);
            setLayoutParams(generateLayoutParams(context, attributeSet));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void a(Canvas canvas, int i7, int i9, RectF rectF, float[] fArr) {
        try {
            a(i7, i9);
            Path path = this.f24703u;
            if (path != null) {
                path.addRoundRect(rectF, fArr, Path.Direction.CCW);
            }
            if (canvas != null) {
                canvas.drawPath(this.f24703u, this.f24704v);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public MBCusRoundImageView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24703u = new Path();
        this.f24704v = new Paint();
        this.f24697o = new float[8];
        this.f24698p = new float[8];
        this.f24700r = new RectF();
        this.f24699q = new RectF();
        this.f24689e = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    private void a(int i7, int i9) {
        Path path = this.f24703u;
        if (path != null) {
            path.reset();
        }
        Paint paint = this.f24704v;
        if (paint != null) {
            paint.setStrokeWidth(i7);
            this.f24704v.setColor(i9);
            this.f24704v.setStyle(Paint.Style.STROKE);
        }
    }

    private void a() {
        if (this.f24697o == null || this.f24698p == null) {
            return;
        }
        int i7 = 0;
        while (true) {
            try {
                float[] fArr = this.f24697o;
                if (i7 >= fArr.length) {
                    return;
                }
                float f5 = this.f24692h;
                fArr[i7] = f5;
                this.f24698p[i7] = f5 - (this.f24695m / 2.0f);
                i7++;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
    }
}
