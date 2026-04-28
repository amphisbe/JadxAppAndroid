package com.kwai.network.a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class cg extends vf {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Paint f21876A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Map<le, List<bd>> f21877B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final de f21878C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final pc f21879D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final nc f21880E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    @Nullable
    public qd<Integer, Integer> f21881F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    @Nullable
    public qd<Integer, Integer> f21882G;

    @Nullable
    public qd<Float, Float> H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    @Nullable
    public qd<Float, Float> f21883I;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final char[] f21884w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RectF f21885x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Matrix f21886y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Paint f21887z;

    public class a extends Paint {
        public a(cg cgVar, int i7) {
            super(i7);
            setStyle(Paint.Style.FILL);
        }
    }

    public class b extends Paint {
        public b(cg cgVar, int i7) {
            super(i7);
            setStyle(Paint.Style.STROKE);
        }
    }

    public cg(pc pcVar, yf yfVar) {
        re reVar;
        re reVar2;
        qe qeVar;
        qe qeVar2;
        super(pcVar, yfVar);
        this.f21884w = new char[1];
        this.f21885x = new RectF();
        this.f21886y = new Matrix();
        this.f21887z = new a(this, 1);
        this.f21876A = new b(this, 1);
        this.f21877B = new HashMap();
        this.f21879D = pcVar;
        this.f21880E = yfVar.a();
        de deVarA = yfVar.i().a();
        this.f21878C = deVarA;
        deVarA.a(this);
        a(deVarA);
        af afVarJ = yfVar.j();
        if (afVarJ != null && (qeVar2 = afVarJ.f21741a) != null) {
            qd<Integer, Integer> qdVarA = qeVar2.a();
            this.f21881F = qdVarA;
            qdVarA.a(this);
            a(this.f21881F);
        }
        if (afVarJ != null && (qeVar = afVarJ.f21742b) != null) {
            qd<Integer, Integer> qdVarA2 = qeVar.a();
            this.f21882G = qdVarA2;
            qdVarA2.a(this);
            a(this.f21882G);
        }
        if (afVarJ != null && (reVar2 = afVarJ.f21743c) != null) {
            qd<Float, Float> qdVarA3 = reVar2.a();
            this.H = qdVarA3;
            qdVarA3.a(this);
            a(this.H);
        }
        if (afVarJ == null || (reVar = afVarJ.f21744d) == null) {
            return;
        }
        qd<Float, Float> qdVarA4 = reVar.a();
        this.f21883I = qdVarA4;
        qdVarA4.a(this);
        a(this.f21883I);
    }

    public final void a(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.kwai.network.a.vf
    public void b(Canvas canvas, Matrix matrix, int i7) {
        Paint paint;
        float fA;
        ge geVar;
        Typeface typefaceCreate;
        String strB;
        List<bd> list;
        Paint paint2;
        canvas.save();
        pc pcVar = this.f21879D;
        if (pcVar.k != null || pcVar.f22992b.f22838f.f36577c <= 0) {
            canvas.setMatrix(matrix);
        }
        je jeVarF = this.f21878C.f();
        ke keVar = this.f21880E.f22837e.get(jeVarF.f22431b);
        if (keVar == null) {
            canvas.restore();
            return;
        }
        qd<Integer, Integer> qdVar = this.f21881F;
        if (qdVar != null) {
            this.f21887z.setColor(qdVar.f().intValue());
        } else {
            this.f21887z.setColor(jeVarF.f22437h);
        }
        qd<Integer, Integer> qdVar2 = this.f21882G;
        if (qdVar2 != null) {
            this.f21876A.setColor(qdVar2.f().intValue());
        } else {
            this.f21876A.setColor(jeVarF.f22438i);
        }
        int iIntValue = (this.f23498u.f22013f.f().intValue() * 255) / 100;
        this.f21887z.setAlpha(iIntValue);
        this.f21876A.setAlpha(iIntValue);
        qd<Float, Float> qdVar3 = this.H;
        if (qdVar3 != null) {
            paint = this.f21876A;
            fA = qdVar3.f().floatValue();
        } else {
            float fA2 = xg.a(matrix);
            paint = this.f21876A;
            fA = (float) (jeVarF.j * ((double) xg.a()) * ((double) fA2));
        }
        paint.setStrokeWidth(fA);
        pc pcVar2 = this.f21879D;
        Integer num = null;
        if (pcVar2.k != null || pcVar2.f22992b.f22838f.f36577c <= 0) {
            float fA3 = xg.a(matrix);
            pc pcVar3 = this.f21879D;
            ?? r62 = keVar.f22514a;
            ?? r32 = keVar.f22516c;
            if (pcVar3.getCallback() == null) {
                geVar = null;
            } else {
                if (pcVar3.f22999i == null) {
                    pcVar3.f22999i = new ge(pcVar3.getCallback(), pcVar3.j);
                }
                geVar = pcVar3.f22999i;
            }
            if (geVar != null) {
                pe<String> peVar = geVar.f22168a;
                peVar.f23027a = r62;
                peVar.f23028b = r32;
                typefaceCreate = geVar.f22169b.get(peVar);
                if (typefaceCreate == null) {
                    typefaceCreate = geVar.f22170c.get(r62);
                    if (typefaceCreate == null) {
                        ic icVar = geVar.f22172e;
                        typefaceCreate = icVar != 0 ? icVar.a(r62) : null;
                        ic icVar2 = geVar.f22172e;
                        if (icVar2 != 0 && typefaceCreate == null && (strB = icVar2.b(r62)) != null) {
                            typefaceCreate = Typeface.createFromAsset(geVar.f22171d, strB);
                        }
                        if (typefaceCreate == null) {
                            typefaceCreate = Typeface.createFromAsset(geVar.f22171d, "fonts/" + ((String) r62) + geVar.f22173f);
                        }
                        geVar.f22170c.put(r62, typefaceCreate);
                    }
                    boolean zContains = r32.contains("Italic");
                    boolean zContains2 = r32.contains("Bold");
                    int i9 = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
                    if (typefaceCreate.getStyle() != i9) {
                        typefaceCreate = Typeface.create(typefaceCreate, i9);
                    }
                    geVar.f22169b.put(geVar.f22168a, typefaceCreate);
                }
            } else {
                typefaceCreate = null;
            }
            if (typefaceCreate != null) {
                String str = jeVarF.f22430a;
                yc ycVar = this.f21879D.k;
                if (ycVar != null) {
                    if (ycVar.f23802d && ycVar.f23799a.containsKey(str)) {
                        str = ycVar.f23799a.get(str);
                    } else if (ycVar.f23802d) {
                        ycVar.f23799a.put(str, str);
                    }
                }
                this.f21887z.setTypeface(typefaceCreate);
                this.f21887z.setTextSize((float) (jeVarF.f22432c * ((double) xg.a())));
                this.f21876A.setTypeface(this.f21887z.getTypeface());
                this.f21876A.setTextSize(this.f21887z.getTextSize());
                for (int i10 = 0; i10 < str.length(); i10++) {
                    char cCharAt = str.charAt(i10);
                    char[] cArr = this.f21884w;
                    cArr[0] = cCharAt;
                    if (jeVarF.k) {
                        a(cArr, this.f21887z, canvas);
                        a(this.f21884w, this.f21876A, canvas);
                    } else {
                        a(cArr, this.f21876A, canvas);
                        a(this.f21884w, this.f21887z, canvas);
                    }
                    char[] cArr2 = this.f21884w;
                    cArr2[0] = cCharAt;
                    float fMeasureText = this.f21887z.measureText(cArr2, 0, 1);
                    float fFloatValue = jeVarF.f22434e / 10.0f;
                    qd<Float, Float> qdVar4 = this.f21883I;
                    if (qdVar4 != null) {
                        fFloatValue += qdVar4.f().floatValue();
                    }
                    canvas.translate((fFloatValue * fA3) + fMeasureText, 0.0f);
                }
            }
        } else {
            float f5 = ((float) jeVarF.f22432c) / 100.0f;
            float fA4 = xg.a(matrix);
            String str2 = jeVarF.f22430a;
            int i11 = 0;
            while (i11 < str2.length()) {
                le leVar = (le) this.f21880E.f22838f.b(le.a(str2.charAt(i11), keVar.f22514a, keVar.f22516c), num);
                if (leVar != null) {
                    if (this.f21877B.containsKey(leVar)) {
                        list = this.f21877B.get(leVar);
                    } else {
                        List<rf> list2 = leVar.f22627a;
                        int size = list2.size();
                        ArrayList arrayList = new ArrayList(size);
                        for (int i12 = 0; i12 < size; i12++) {
                            arrayList.add(new bd(this.f21879D, this, list2.get(i12)));
                        }
                        this.f21877B.put(leVar, arrayList);
                        list = arrayList;
                    }
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        Path pathB = list.get(i13).b();
                        pathB.computeBounds(this.f21885x, false);
                        this.f21886y.set(matrix);
                        this.f21886y.preTranslate(0.0f, xg.a() * ((float) (-jeVarF.f22436g)));
                        this.f21886y.preScale(f5, f5);
                        pathB.transform(this.f21886y);
                        if (jeVarF.k) {
                            a(pathB, this.f21887z, canvas);
                            paint2 = this.f21876A;
                        } else {
                            a(pathB, this.f21876A, canvas);
                            paint2 = this.f21887z;
                        }
                        a(pathB, paint2, canvas);
                    }
                    float fA5 = xg.a() * ((float) leVar.f22629c) * f5 * fA4;
                    float fFloatValue2 = jeVarF.f22434e / 10.0f;
                    qd<Float, Float> qdVar5 = this.f21883I;
                    if (qdVar5 != null) {
                        fFloatValue2 += qdVar5.f().floatValue();
                    }
                    canvas.translate((fFloatValue2 * fA4) + fA5, 0.0f);
                }
                i11++;
                num = null;
            }
        }
        canvas.restore();
    }

    public final void a(char[] cArr, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(cArr, 0, 1, 0.0f, 0.0f, paint);
    }

    @Override // com.kwai.network.a.vf, com.kwai.network.a.ne
    public <T> void a(T t10, @Nullable ah<T> ahVar) {
        qd<Float, Float> qdVar;
        qd qdVar2;
        this.f23498u.a(t10, ahVar);
        if ((t10 == tc.f23301a && (qdVar2 = this.f21881F) != null) || ((t10 == tc.f23302b && (qdVar2 = this.f21882G) != null) || (t10 == tc.k && (qdVar2 = this.H) != null))) {
            qdVar2.a(ahVar);
        } else {
            if (t10 != tc.f23310l || (qdVar = this.f21883I) == null) {
                return;
            }
            qdVar.a((ah<Float>) ahVar);
        }
    }
}
