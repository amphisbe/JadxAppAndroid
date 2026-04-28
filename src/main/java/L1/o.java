package L1;

import a5.AbstractC0702b;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.mbridge.msdk.MBridgeConstans;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class o extends E8.a {
    public static final PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f5297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuffColorFilter f5298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorFilter f5299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f5302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix f5303i;
    public final Rect j;

    public o() {
        super(1);
        this.f5301g = true;
        this.f5302h = new float[9];
        this.f5303i = new Matrix();
        this.j = new Rect();
        m mVar = new m();
        mVar.f5288c = null;
        mVar.f5289d = k;
        mVar.f5287b = new l();
        this.f5297c = mVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable == null) {
            return false;
        }
        F.a.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.j;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f5299e;
        if (colorFilter == null) {
            colorFilter = this.f5298d;
        }
        Matrix matrix = this.f5303i;
        canvas.getMatrix(matrix);
        float[] fArr = this.f5302h;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, (int) (rect.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && F.b.a(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        m mVar = this.f5297c;
        Bitmap bitmap = mVar.f5291f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != mVar.f5291f.getHeight()) {
            mVar.f5291f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            mVar.k = true;
        }
        if (this.f5301g) {
            m mVar2 = this.f5297c;
            if (mVar2.k || mVar2.f5292g != mVar2.f5288c || mVar2.f5293h != mVar2.f5289d || mVar2.j != mVar2.f5290e || mVar2.f5294i != mVar2.f5287b.getRootAlpha()) {
                m mVar3 = this.f5297c;
                mVar3.f5291f.eraseColor(0);
                Canvas canvas2 = new Canvas(mVar3.f5291f);
                l lVar = mVar3.f5287b;
                lVar.a(lVar.f5279g, l.f5272p, canvas2, iMin, iMin2);
                m mVar4 = this.f5297c;
                mVar4.f5292g = mVar4.f5288c;
                mVar4.f5293h = mVar4.f5289d;
                mVar4.f5294i = mVar4.f5287b.getRootAlpha();
                mVar4.j = mVar4.f5290e;
                mVar4.k = false;
            }
        } else {
            m mVar5 = this.f5297c;
            mVar5.f5291f.eraseColor(0);
            Canvas canvas3 = new Canvas(mVar5.f5291f);
            l lVar2 = mVar5.f5287b;
            lVar2.a(lVar2.f5279g, l.f5272p, canvas3, iMin, iMin2);
        }
        m mVar6 = this.f5297c;
        if (mVar6.f5287b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (mVar6.f5295l == null) {
                Paint paint2 = new Paint();
                mVar6.f5295l = paint2;
                paint2.setFilterBitmap(true);
            }
            mVar6.f5295l.setAlpha(mVar6.f5287b.getRootAlpha());
            mVar6.f5295l.setColorFilter(colorFilter);
            paint = mVar6.f5295l;
        }
        canvas.drawBitmap(mVar6.f5291f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.getAlpha() : this.f5297c.f5287b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f5297c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? F.a.c(drawable) : this.f5299e;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (((Drawable) this.f2369b) != null) {
            return new n(((Drawable) this.f2369b).getConstantState());
        }
        this.f5297c.f5286a = getChangingConfigurations();
        return this.f5297c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f5297c.f5287b.f5281i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f5297c.f5287b.f5280h;
    }

    @Override // E8.a, android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.isAutoMirrored() : this.f5297c.f5290e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            m mVar = this.f5297c;
            if (mVar != null) {
                l lVar = mVar.f5287b;
                if (lVar.f5284n == null) {
                    lVar.f5284n = Boolean.valueOf(lVar.f5279g.a());
                }
                if (lVar.f5284n.booleanValue() || ((colorStateList = this.f5297c.f5288c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f5300f && super.mutate() == this) {
            m mVar = this.f5297c;
            m mVar2 = new m();
            mVar2.f5288c = null;
            mVar2.f5289d = k;
            if (mVar != null) {
                mVar2.f5286a = mVar.f5286a;
                l lVar = new l(mVar.f5287b);
                mVar2.f5287b = lVar;
                if (mVar.f5287b.f5277e != null) {
                    lVar.f5277e = new Paint(mVar.f5287b.f5277e);
                }
                if (mVar.f5287b.f5276d != null) {
                    mVar2.f5287b.f5276d = new Paint(mVar.f5287b.f5276d);
                }
                mVar2.f5288c = mVar.f5288c;
                mVar2.f5289d = mVar.f5289d;
                mVar2.f5290e = mVar.f5290e;
            }
            this.f5297c = mVar2;
            this.f5300f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z3;
        PorterDuff.Mode mode;
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        m mVar = this.f5297c;
        ColorStateList colorStateList = mVar.f5288c;
        if (colorStateList == null || (mode = mVar.f5289d) == null) {
            z3 = false;
        } else {
            this.f5298d = a(colorStateList, mode);
            invalidateSelf();
            z3 = true;
        }
        l lVar = mVar.f5287b;
        if (lVar.f5284n == null) {
            lVar.f5284n = Boolean.valueOf(lVar.f5279g.a());
        }
        if (lVar.f5284n.booleanValue()) {
            boolean zB = mVar.f5287b.f5279g.b(iArr);
            mVar.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // E8.a, android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.setAlpha(i7);
        } else if (this.f5297c.f5287b.getRootAlpha() != i7) {
            this.f5297c.f5287b.setRootAlpha(i7);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z3) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.setAutoMirrored(z3);
        } else {
            this.f5297c.f5290e = z3;
        }
    }

    @Override // E8.a, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f5299e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i7) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            C8.a.z(drawable, i7);
        } else {
            setTintList(ColorStateList.valueOf(i7));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            F.a.h(drawable, colorStateList);
            return;
        }
        m mVar = this.f5297c;
        if (mVar.f5288c != colorStateList) {
            mVar.f5288c = colorStateList;
            this.f5298d = a(colorStateList, mVar.f5289d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            F.a.i(drawable, mode);
            return;
        }
        m mVar = this.f5297c;
        if (mVar.f5289d != mode) {
            mVar.f5289d = mode;
            this.f5298d = a(mVar.f5288c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z3, boolean z7) {
        Drawable drawable = (Drawable) this.f2369b;
        return drawable != null ? drawable.setVisible(z3, z7) : super.setVisible(z3, z7);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        l lVar;
        int i7;
        boolean z3;
        char c5;
        int i9;
        Paint.Cap cap;
        Drawable drawable = (Drawable) this.f2369b;
        if (drawable != null) {
            F.a.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        m mVar = this.f5297c;
        mVar.f5287b = new l();
        TypedArray typedArrayF = D.b.f(resources, theme, attributeSet, a.f5232a);
        m mVar2 = this.f5297c;
        l lVar2 = mVar2.f5287b;
        int i10 = !D.b.c(xmlPullParser, "tintMode") ? -1 : typedArrayF.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i11 = 3;
        if (i10 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i10 != 5) {
            if (i10 != 9) {
                switch (i10) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        mVar2.f5289d = mode;
        int i12 = 1;
        ColorStateList colorStateListA = null;
        boolean z7 = false;
        if (D.b.c(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            typedArrayF.getValue(1, typedValue);
            int i13 = typedValue.type;
            if (i13 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i13 >= 28 && i13 <= 31) {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = typedArrayF.getResources();
                int resourceId = typedArrayF.getResourceId(1, 0);
                ThreadLocal threadLocal = D.c.f1112a;
                try {
                    colorStateListA = D.c.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e2) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
                }
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            mVar2.f5288c = colorStateList;
        }
        boolean z10 = mVar2.f5290e;
        if (D.b.c(xmlPullParser, "autoMirrored")) {
            z10 = typedArrayF.getBoolean(5, z10);
        }
        mVar2.f5290e = z10;
        float f5 = lVar2.j;
        if (D.b.c(xmlPullParser, "viewportWidth")) {
            f5 = typedArrayF.getFloat(7, f5);
        }
        lVar2.j = f5;
        float f10 = lVar2.k;
        if (D.b.c(xmlPullParser, "viewportHeight")) {
            f10 = typedArrayF.getFloat(8, f10);
        }
        lVar2.k = f10;
        if (lVar2.j <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f10 > 0.0f) {
            lVar2.f5280h = typedArrayF.getDimension(3, lVar2.f5280h);
            float dimension = typedArrayF.getDimension(2, lVar2.f5281i);
            lVar2.f5281i = dimension;
            if (lVar2.f5280h <= 0.0f) {
                throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = lVar2.getAlpha();
                if (D.b.c(xmlPullParser, TextureRenderKeys.KEY_IS_ALPHA)) {
                    alpha = typedArrayF.getFloat(4, alpha);
                }
                lVar2.setAlpha(alpha);
                String string = typedArrayF.getString(0);
                if (string != null) {
                    lVar2.f5283m = string;
                    lVar2.f5285o.put(string, lVar2);
                }
                typedArrayF.recycle();
                mVar.f5286a = getChangingConfigurations();
                mVar.k = true;
                m mVar3 = this.f5297c;
                l lVar3 = mVar3.f5287b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(lVar3.f5279g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z11 = true;
                while (eventType != i12 && (xmlPullParser.getDepth() >= depth || eventType != i11)) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        i iVar = (i) arrayDeque.peek();
                        boolean zEquals = MBridgeConstans.DYNAMIC_VIEW_WX_PATH.equals(name);
                        r.e eVar = lVar3.f5285o;
                        lVar = lVar3;
                        if (zEquals) {
                            h hVar = new h();
                            hVar.f5252e = 0.0f;
                            hVar.f5254g = 1.0f;
                            hVar.f5255h = 1.0f;
                            hVar.f5256i = 0.0f;
                            hVar.j = 1.0f;
                            hVar.k = 0.0f;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            hVar.f5257l = cap2;
                            Paint.Join join = Paint.Join.MITER;
                            hVar.f5258m = join;
                            i7 = depth;
                            hVar.f5259n = 4.0f;
                            TypedArray typedArrayF2 = D.b.f(resources, theme, attributeSet, a.f5234c);
                            if (D.b.c(xmlPullParser, "pathData")) {
                                String string2 = typedArrayF2.getString(0);
                                if (string2 != null) {
                                    hVar.f5270b = string2;
                                }
                                String string3 = typedArrayF2.getString(2);
                                if (string3 != null) {
                                    hVar.f5269a = AbstractC0702b.m(string3);
                                }
                                hVar.f5253f = D.b.b(typedArrayF2, xmlPullParser, theme, "fillColor", 1);
                                float f11 = hVar.f5255h;
                                if (D.b.c(xmlPullParser, "fillAlpha")) {
                                    f11 = typedArrayF2.getFloat(12, f11);
                                }
                                hVar.f5255h = f11;
                                int i14 = !D.b.c(xmlPullParser, "strokeLineCap") ? -1 : typedArrayF2.getInt(8, -1);
                                Paint.Cap cap3 = hVar.f5257l;
                                if (i14 == 0) {
                                    cap = cap2;
                                } else if (i14 != 1) {
                                    cap = i14 != 2 ? cap3 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                hVar.f5257l = cap;
                                int i15 = !D.b.c(xmlPullParser, "strokeLineJoin") ? -1 : typedArrayF2.getInt(9, -1);
                                Paint.Join join2 = hVar.f5258m;
                                if (i15 != 0) {
                                    if (i15 != 1) {
                                        join = i15 != 2 ? join2 : Paint.Join.BEVEL;
                                    } else {
                                        join = Paint.Join.ROUND;
                                    }
                                }
                                hVar.f5258m = join;
                                float f12 = hVar.f5259n;
                                if (D.b.c(xmlPullParser, "strokeMiterLimit")) {
                                    f12 = typedArrayF2.getFloat(10, f12);
                                }
                                hVar.f5259n = f12;
                                hVar.f5251d = D.b.b(typedArrayF2, xmlPullParser, theme, "strokeColor", 3);
                                float f13 = hVar.f5254g;
                                if (D.b.c(xmlPullParser, "strokeAlpha")) {
                                    f13 = typedArrayF2.getFloat(11, f13);
                                }
                                hVar.f5254g = f13;
                                float f14 = hVar.f5252e;
                                if (D.b.c(xmlPullParser, "strokeWidth")) {
                                    f14 = typedArrayF2.getFloat(4, f14);
                                }
                                hVar.f5252e = f14;
                                float f15 = hVar.j;
                                if (D.b.c(xmlPullParser, "trimPathEnd")) {
                                    f15 = typedArrayF2.getFloat(6, f15);
                                }
                                hVar.j = f15;
                                float f16 = hVar.k;
                                if (D.b.c(xmlPullParser, "trimPathOffset")) {
                                    f16 = typedArrayF2.getFloat(7, f16);
                                }
                                hVar.k = f16;
                                float f17 = hVar.f5256i;
                                if (D.b.c(xmlPullParser, "trimPathStart")) {
                                    f17 = typedArrayF2.getFloat(5, f17);
                                }
                                hVar.f5256i = f17;
                                int i16 = hVar.f5271c;
                                if (D.b.c(xmlPullParser, "fillType")) {
                                    i16 = typedArrayF2.getInt(13, i16);
                                }
                                hVar.f5271c = i16;
                            }
                            typedArrayF2.recycle();
                            iVar.f5261b.add(hVar);
                            if (hVar.getPathName() != null) {
                                eVar.put(hVar.getPathName(), hVar);
                            }
                            mVar3.f5286a = mVar3.f5286a;
                            z3 = false;
                            c5 = '\b';
                            z11 = false;
                        } else {
                            i7 = depth;
                            c5 = '\b';
                            if ("clip-path".equals(name)) {
                                g gVar = new g();
                                if (D.b.c(xmlPullParser, "pathData")) {
                                    TypedArray typedArrayF3 = D.b.f(resources, theme, attributeSet, a.f5235d);
                                    String string4 = typedArrayF3.getString(0);
                                    if (string4 != null) {
                                        gVar.f5270b = string4;
                                    }
                                    String string5 = typedArrayF3.getString(1);
                                    if (string5 != null) {
                                        gVar.f5269a = AbstractC0702b.m(string5);
                                    }
                                    gVar.f5271c = !D.b.c(xmlPullParser, "fillType") ? 0 : typedArrayF3.getInt(2, 0);
                                    typedArrayF3.recycle();
                                }
                                iVar.f5261b.add(gVar);
                                if (gVar.getPathName() != null) {
                                    eVar.put(gVar.getPathName(), gVar);
                                }
                                mVar3.f5286a = mVar3.f5286a;
                            } else if (IPortraitService.TYPE_GROUP_PORTRAITS.equals(name)) {
                                i iVar2 = new i();
                                TypedArray typedArrayF4 = D.b.f(resources, theme, attributeSet, a.f5233b);
                                float f18 = iVar2.f5262c;
                                if (D.b.c(xmlPullParser, MediaFormat.KEY_ROTATION)) {
                                    f18 = typedArrayF4.getFloat(5, f18);
                                }
                                iVar2.f5262c = f18;
                                iVar2.f5263d = typedArrayF4.getFloat(1, iVar2.f5263d);
                                iVar2.f5264e = typedArrayF4.getFloat(2, iVar2.f5264e);
                                float f19 = iVar2.f5265f;
                                if (D.b.c(xmlPullParser, "scaleX")) {
                                    f19 = typedArrayF4.getFloat(3, f19);
                                }
                                iVar2.f5265f = f19;
                                float f20 = iVar2.f5266g;
                                if (D.b.c(xmlPullParser, "scaleY")) {
                                    f20 = typedArrayF4.getFloat(4, f20);
                                }
                                iVar2.f5266g = f20;
                                float f21 = iVar2.f5267h;
                                if (D.b.c(xmlPullParser, "translateX")) {
                                    f21 = typedArrayF4.getFloat(6, f21);
                                }
                                iVar2.f5267h = f21;
                                float f22 = iVar2.f5268i;
                                if (D.b.c(xmlPullParser, "translateY")) {
                                    f22 = typedArrayF4.getFloat(7, f22);
                                }
                                iVar2.f5268i = f22;
                                z3 = false;
                                String string6 = typedArrayF4.getString(0);
                                if (string6 != null) {
                                    iVar2.k = string6;
                                }
                                iVar2.c();
                                typedArrayF4.recycle();
                                iVar.f5261b.add(iVar2);
                                arrayDeque.push(iVar2);
                                if (iVar2.getGroupName() != null) {
                                    eVar.put(iVar2.getGroupName(), iVar2);
                                }
                                mVar3.f5286a = mVar3.f5286a;
                            }
                            z3 = false;
                        }
                        i11 = 3;
                        i9 = 1;
                    } else {
                        lVar = lVar3;
                        i7 = depth;
                        z3 = z7;
                        c5 = '\b';
                        i9 = i12;
                        i11 = 3;
                        if (eventType == 3 && IPortraitService.TYPE_GROUP_PORTRAITS.equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i12 = i9;
                    lVar3 = lVar;
                    z7 = z3;
                    depth = i7;
                }
                if (!z11) {
                    this.f5298d = a(mVar.f5288c, mVar.f5289d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public o(m mVar) {
        super(1);
        this.f5301g = true;
        this.f5302h = new float[9];
        this.f5303i = new Matrix();
        this.j = new Rect();
        this.f5297c = mVar;
        this.f5298d = a(mVar.f5288c, mVar.f5289d);
    }
}
