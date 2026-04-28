package P4;

import Da.C0401y;
import Da.G;
import Da.Q;
import Da.Z;
import Eb.g0;
import M.InterfaceC0583p0;
import S.m;
import S.n;
import S.o;
import S.p;
import Za.J;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.widget.TextView;
import ba.InterfaceC0999d;
import com.applovin.impl.N;
import com.kwai.network.framework.adCommon.activity.AllianceEmptyShellActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.ss.texturerender.effect.ICEffect.ICEffectKeys;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import m.AbstractC3879d;
import n.C3961e0;
import n3.C4015c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements InterfaceC0583p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f6349a = "https://api-ga.shortsky.me";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static J f6350b;

    public static final Q A(C0401y c0401y, Fa.g typeTable) {
        Intrinsics.checkNotNullParameter(c0401y, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c0401y.n()) {
            return c0401y.j;
        }
        if ((c0401y.f2010c & 64) == 64) {
            return typeTable.a(c0401y.k);
        }
        return null;
    }

    public static final void B(a x3) {
        if (Y4.a.b(f.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x3, "x");
            float[] fArr = x3.f6322c;
            int length = fArr.length - 1;
            if (length < 0) {
                return;
            }
            int i7 = 0;
            while (true) {
                int i9 = i7 + 1;
                if (fArr[i7] < 0.0f) {
                    fArr[i7] = 0.0f;
                }
                if (i9 > length) {
                    return;
                } else {
                    i7 = i9;
                }
            }
        } catch (Throwable th) {
            Y4.a.a(f.class, th);
        }
    }

    public static final Q C(C0401y c0401y, Fa.g typeTable) {
        Intrinsics.checkNotNullParameter(c0401y, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        int i7 = c0401y.f2010c;
        if ((i7 & 8) == 8) {
            Q q10 = c0401y.f2014g;
            Intrinsics.checkNotNullExpressionValue(q10, "getReturnType(...)");
            return q10;
        }
        if ((i7 & 16) == 16) {
            return typeTable.a(c0401y.f2015h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    public static final Q D(G g10, Fa.g typeTable) {
        Intrinsics.checkNotNullParameter(g10, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        int i7 = g10.f1596c;
        if ((i7 & 8) == 8) {
            Q q10 = g10.f1600g;
            Intrinsics.checkNotNullExpressionValue(q10, "getReturnType(...)");
            return q10;
        }
        if ((i7 & 16) == 16) {
            return typeTable.a(g10.f1601h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    public static final int E(int i7) {
        return ((i7 & 255) << 24) | (((-16777216) & i7) >>> 24) | ((16711680 & i7) >>> 8) | ((65280 & i7) << 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final Ab.c F(Z5.e r5, ba.InterfaceC0984A r6, boolean r7) {
        /*
            ba.d r0 = Eb.X.f(r6)
            boolean r1 = r6.isMarkedNullable()
            java.util.List r2 = r6.getArguments()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = K9.q.k0(r2, r4)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L1d:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L49
            java.lang.Object r4 = r2.next()
            ba.D r4 = (ba.C0987D) r4
            ba.A r4 = r4.f11828b
            if (r4 == 0) goto L31
            r3.add(r4)
            goto L1d
        L31:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Star projections in type arguments are not allowed, but had "
            r5.<init>(r7)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L49:
            boolean r6 = r3.isEmpty()
            java.lang.String r2 = "clazz"
            r4 = 0
            if (r6 == 0) goto L6b
            n3.c r6 = Ab.l.f339a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            if (r1 != 0) goto L64
            n3.c r6 = Ab.l.f339a
            Ab.c r6 = r6.I0(r0)
            if (r6 == 0) goto L62
            goto L96
        L62:
            r6 = r4
            goto L96
        L64:
            n3.c r6 = Ab.l.f340b
            Ab.c r6 = r6.I0(r0)
            goto L96
        L6b:
            n3.c r6 = Ab.l.f339a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            java.lang.String r6 = "types"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r6)
            if (r1 != 0) goto L7e
            qc.c r6 = Ab.l.f341c
            java.lang.Object r6 = r6.n(r0, r3)
            goto L84
        L7e:
            qc.c r6 = Ab.l.f342d
            java.lang.Object r6 = r6.n(r0, r3)
        L84:
            if (r7 == 0) goto L8e
            boolean r2 = r6 instanceof J9.k
            if (r2 == 0) goto L8b
            r6 = r4
        L8b:
            Ab.c r6 = (Ab.c) r6
            goto L96
        L8e:
            java.lang.Throwable r2 = J9.l.a(r6)
            if (r2 != 0) goto Lc7
            Ab.c r6 = (Ab.c) r6
        L96:
            if (r6 == 0) goto L99
            return r6
        L99:
            boolean r6 = r3.isEmpty()
            if (r6 == 0) goto La6
            K9.w r6 = K9.w.f4882a
            r5.u(r0, r6)
        La4:
            r7 = r4
            goto Lb7
        La6:
            java.util.ArrayList r6 = M4.l.E(r5, r3, r7)
            if (r6 != 0) goto Lad
            return r4
        Lad:
            Ab.c r7 = M4.l.w(r0, r3, r6)
            if (r7 != 0) goto Lb7
            r5.u(r0, r6)
            goto La4
        Lb7:
            if (r7 == 0) goto Lc7
            if (r1 == 0) goto Lc1
            Ab.c r5 = w2.AbstractC4550a.u(r7)
            r4 = r5
            goto Lc7
        Lc1:
            java.lang.String r5 = "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r5)
            r4 = r7
        Lc7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: P4.f.F(Z5.e, ba.A, boolean):Ab.c");
    }

    public static void G(TextView textView, int i7) {
        L.f.c(i7);
        if (Build.VERSION.SDK_INT >= 28) {
            o.d(textView, i7);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i9 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i7 > Math.abs(i9)) {
            textView.setPadding(textView.getPaddingLeft(), i7 + i9, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void H(TextView textView, int i7) {
        L.f.c(i7);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i9 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i7 > Math.abs(i9)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i7 - i9);
        }
    }

    public static final void I(a x3) {
        if (Y4.a.b(f.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x3, "x");
            int[] iArr = x3.f6320a;
            int i7 = 0;
            int i9 = iArr[0];
            int i10 = iArr[1];
            float[] fArr = x3.f6322c;
            if (i9 <= 0) {
                return;
            }
            while (true) {
                int i11 = i7 + 1;
                int i12 = i7 * i10;
                int i13 = i12 + i10;
                float f5 = Float.MIN_VALUE;
                if (i12 < i13) {
                    int i14 = i12;
                    while (true) {
                        int i15 = i14 + 1;
                        float f10 = fArr[i14];
                        if (f10 > f5) {
                            f5 = f10;
                        }
                        if (i15 >= i13) {
                            break;
                        } else {
                            i14 = i15;
                        }
                    }
                }
                float f11 = 0.0f;
                if (i12 < i13) {
                    int i16 = i12;
                    while (true) {
                        int i17 = i16 + 1;
                        float fExp = (float) Math.exp(fArr[i16] - f5);
                        fArr[i16] = fExp;
                        f11 += fExp;
                        if (i17 >= i13) {
                            break;
                        } else {
                            i16 = i17;
                        }
                    }
                }
                if (i12 < i13) {
                    while (true) {
                        int i18 = i12 + 1;
                        fArr[i12] = fArr[i12] / f11;
                        if (i18 >= i13) {
                            break;
                        } else {
                            i12 = i18;
                        }
                    }
                }
                if (i11 >= i9) {
                    return;
                } else {
                    i7 = i11;
                }
            }
        } catch (Throwable th) {
            Y4.a.a(f.class, th);
        }
    }

    public static final J J(tc.e eVar, uc.a parser) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(parser, "parser");
        return new J(eVar, parser);
    }

    public static final String K(byte b8) {
        char[] cArr = ec.b.f31643a;
        char[] cArr2 = {cArr[(b8 >> 4) & 15], cArr[b8 & 15]};
        Intrinsics.checkNotNullParameter(cArr2, "<this>");
        return new String(cArr2);
    }

    public static final a L(a x3) {
        if (Y4.a.b(f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x3, "x");
            int[] iArr = x3.f6320a;
            int i7 = iArr[0];
            int i9 = iArr[1];
            a aVar = new a(new int[]{i9, i7});
            float[] fArr = x3.f6322c;
            float[] fArr2 = aVar.f6322c;
            if (i7 > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    if (i9 > 0) {
                        int i12 = 0;
                        while (true) {
                            int i13 = i12 + 1;
                            fArr2[(i12 * i7) + i10] = fArr[(i10 * i9) + i12];
                            if (i13 >= i9) {
                                break;
                            }
                            i12 = i13;
                        }
                    }
                    if (i11 >= i7) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return aVar;
        } catch (Throwable th) {
            Y4.a.a(f.class, th);
            return null;
        }
    }

    public static final a M(a x3) {
        if (Y4.a.b(f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x3, "x");
            int[] iArr = x3.f6320a;
            int i7 = iArr[0];
            int i9 = iArr[1];
            int i10 = iArr[2];
            a aVar = new a(new int[]{i10, i9, i7});
            float[] fArr = x3.f6322c;
            float[] fArr2 = aVar.f6322c;
            if (i7 > 0) {
                int i11 = 0;
                while (true) {
                    int i12 = i11 + 1;
                    if (i9 > 0) {
                        int i13 = 0;
                        while (true) {
                            int i14 = i13 + 1;
                            if (i10 > 0) {
                                int i15 = 0;
                                while (true) {
                                    int i16 = i15 + 1;
                                    fArr2[(i13 * i7) + (i15 * i7 * i9) + i11] = fArr[(i13 * i10) + (i11 * i9 * i10) + i15];
                                    if (i16 >= i10) {
                                        break;
                                    }
                                    i15 = i16;
                                }
                            }
                            if (i14 >= i9) {
                                break;
                            }
                            i13 = i14;
                        }
                    }
                    if (i12 >= i7) {
                        break;
                    }
                    i11 = i12;
                }
            }
            return aVar;
        } catch (Throwable th) {
            Y4.a.a(f.class, th);
            return null;
        }
    }

    public static final Q N(Z z3, Fa.g typeTable) {
        Intrinsics.checkNotNullParameter(z3, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        int i7 = z3.f1752c;
        if ((i7 & 4) == 4) {
            Q q10 = z3.f1755f;
            Intrinsics.checkNotNullExpressionValue(q10, "getType(...)");
            return q10;
        }
        if ((i7 & 8) == 8) {
            return typeTable.a(z3.f1756g);
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }

    public static ActionMode.Callback O(ActionMode.Callback callback, TextView textView) {
        return (Build.VERSION.SDK_INT > 27 || (callback instanceof p) || callback == null) ? callback : new p(callback, textView);
    }

    public static void d(Activity activity, Class cls, Map map) {
        Set<Map.Entry> setEntrySet;
        if (activity != null) {
            AllianceEmptyShellActivity.f23943b = cls;
            Intent intent = new Intent(activity, (Class<?>) AllianceEmptyShellActivity.class);
            if (map != null && (setEntrySet = map.entrySet()) != null) {
                for (Map.Entry entry : setEntrySet) {
                    intent.putExtra((String) entry.getKey(), (Serializable) entry.getValue());
                }
            }
            activity.startActivity(intent);
        }
    }

    public static void e(SpannableStringBuilder spannableStringBuilder, Object obj, int i7, int i9) {
        for (Object obj2 : spannableStringBuilder.getSpans(i7, i9, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i7 && spannableStringBuilder.getSpanEnd(obj2) == i9 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i7, i9, 33);
    }

    public static final void f(a x3, a b8) {
        if (Y4.a.b(f.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x3, "x");
            Intrinsics.checkNotNullParameter(b8, "b");
            int[] iArr = x3.f6320a;
            int i7 = iArr[0];
            int i9 = iArr[1];
            int i10 = iArr[2];
            float[] fArr = x3.f6322c;
            float[] fArr2 = b8.f6322c;
            if (i7 <= 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i9 > 0) {
                    int i13 = 0;
                    while (true) {
                        int i14 = i13 + 1;
                        if (i10 > 0) {
                            int i15 = 0;
                            while (true) {
                                int i16 = i15 + 1;
                                int i17 = (i13 * i10) + (i11 * i9 * i10) + i15;
                                fArr[i17] = fArr[i17] + fArr2[i15];
                                if (i16 >= i10) {
                                    break;
                                } else {
                                    i15 = i16;
                                }
                            }
                        }
                        if (i14 >= i9) {
                            break;
                        } else {
                            i13 = i14;
                        }
                    }
                }
                if (i12 >= i7) {
                    return;
                } else {
                    i11 = i12;
                }
            }
        } catch (Throwable th) {
            Y4.a.a(f.class, th);
        }
    }

    public static void g(String key, StringBuilder sb2) {
        Intrinsics.checkNotNullParameter(sb2, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        sb2.append('\"');
        int length = key.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = key.charAt(i7);
            if (cCharAt == '\n') {
                sb2.append("%0A");
            } else if (cCharAt == '\r') {
                sb2.append("%0D");
            } else if (cCharAt == '\"') {
                sb2.append("%22");
            } else {
                sb2.append(cCharAt);
            }
        }
        sb2.append('\"');
    }

    public static final boolean h(byte[] a3, int i7, int i9, byte[] b8, int i10) {
        Intrinsics.checkNotNullParameter(a3, "a");
        Intrinsics.checkNotNullParameter(b8, "b");
        for (int i11 = 0; i11 < i10; i11++) {
            if (a3[i11 + i7] != b8[i11 + i9]) {
                return false;
            }
        }
        return true;
    }

    public static final void i(long j, long j9, long j10) {
        if ((j9 | j10) < 0 || j9 > j || j - j9 < j10) {
            StringBuilder sbR = AbstractC3879d.r(j, "size=", " offset=");
            sbR.append(j9);
            sbR.append(" byteCount=");
            sbR.append(j10);
            throw new ArrayIndexOutOfBoundsException(sbR.toString());
        }
    }

    public static final a j(a[] tensors) {
        int i7;
        if (Y4.a.b(f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(tensors, "tensors");
            int i9 = 0;
            int i10 = tensors[0].f6320a[0];
            int length = tensors.length - 1;
            if (length >= 0) {
                int i11 = 0;
                i7 = 0;
                while (true) {
                    int i12 = i11 + 1;
                    i7 += tensors[i11].f6320a[1];
                    if (i12 > length) {
                        break;
                    }
                    i11 = i12;
                }
            } else {
                i7 = 0;
            }
            a aVar = new a(new int[]{i10, i7});
            float[] fArr = aVar.f6322c;
            if (i10 > 0) {
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 1;
                    int i15 = i13 * i7;
                    int length2 = tensors.length - 1;
                    if (length2 >= 0) {
                        int i16 = i9;
                        while (true) {
                            int i17 = i16 + 1;
                            a aVar2 = tensors[i16];
                            float[] fArr2 = aVar2.f6322c;
                            int i18 = aVar2.f6320a[1];
                            System.arraycopy(fArr2, i13 * i18, fArr, i15, i18);
                            i15 += i18;
                            if (i17 > length2) {
                                break;
                            }
                            i16 = i17;
                        }
                    }
                    if (i14 >= i10) {
                        break;
                    }
                    i13 = i14;
                    i9 = 0;
                }
            }
            return aVar;
        } catch (Throwable th) {
            Y4.a.a(f.class, th);
            return null;
        }
    }

    public static final a k(a x3, a w9) {
        Class<f> cls;
        a aVar;
        Class<f> cls2 = f.class;
        if (Y4.a.b(cls2)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x3, "x");
            Intrinsics.checkNotNullParameter(w9, "w");
            int[] iArr = x3.f6320a;
            int i7 = 0;
            int i9 = iArr[0];
            int i10 = iArr[1];
            int i11 = iArr[2];
            int[] iArr2 = w9.f6320a;
            int i12 = iArr2[0];
            int i13 = (i10 - i12) + 1;
            int i14 = iArr2[2];
            a aVar2 = new a(new int[]{i9, i13, i14});
            float[] fArr = x3.f6322c;
            float[] fArr2 = aVar2.f6322c;
            float[] fArr3 = w9.f6322c;
            if (i9 <= 0) {
                return aVar2;
            }
            int i15 = 0;
            while (true) {
                int i16 = i15 + 1;
                if (i14 > 0) {
                    int i17 = i7;
                    while (true) {
                        int i18 = i17 + 1;
                        if (i13 > 0) {
                            int i19 = 0;
                            while (true) {
                                int i20 = i19 + 1;
                                float f5 = 0.0f;
                                if (i12 > 0) {
                                    int i21 = 0;
                                    while (true) {
                                        cls = cls2;
                                        int i22 = i21 + 1;
                                        if (i11 > 0) {
                                            int i23 = 0;
                                            while (true) {
                                                aVar = aVar2;
                                                int i24 = i23 + 1;
                                                try {
                                                    f5 = (fArr[((i21 + i19) * i11) + (i10 * i11 * i15) + i23] * fArr3[(((i21 * i11) + i23) * i14) + i17]) + f5;
                                                    if (i24 >= i11) {
                                                        break;
                                                    }
                                                    i23 = i24;
                                                    aVar2 = aVar;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    Y4.a.a(cls, th);
                                                    return null;
                                                }
                                            }
                                        } else {
                                            aVar = aVar2;
                                        }
                                        if (i22 >= i12) {
                                            break;
                                        }
                                        i21 = i22;
                                        cls2 = cls;
                                        aVar2 = aVar;
                                    }
                                } else {
                                    cls = cls2;
                                    aVar = aVar2;
                                }
                                fArr2[(i19 * i14) + (i13 * i14 * i15) + i17] = f5;
                                if (i20 >= i13) {
                                    break;
                                }
                                i19 = i20;
                                cls2 = cls;
                                aVar2 = aVar;
                            }
                        } else {
                            cls = cls2;
                            aVar = aVar2;
                        }
                        if (i18 >= i14) {
                            break;
                        }
                        i17 = i18;
                        cls2 = cls;
                        aVar2 = aVar;
                    }
                } else {
                    cls = cls2;
                    aVar = aVar2;
                }
                if (i16 >= i9) {
                    return aVar;
                }
                i15 = i16;
                cls2 = cls;
                aVar2 = aVar;
                i7 = 0;
            }
        } catch (Throwable th2) {
            th = th2;
            cls = cls2;
        }
    }

    public static final double l(double d9, nb.c sourceUnit, nb.c targetUnit) {
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        long jConvert = targetUnit.f35213a.convert(1L, sourceUnit.f35213a);
        return jConvert > 0 ? d9 * jConvert : d9 / sourceUnit.f35213a.convert(1L, targetUnit.f35213a);
    }

    public static final long m(long j, nb.c sourceUnit, nb.c targetUnit) {
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        return targetUnit.f35213a.convert(j, sourceUnit.f35213a);
    }

    public static final long n(long j, nb.c sourceUnit, nb.c targetUnit) {
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        return targetUnit.f35213a.convert(j, sourceUnit.f35213a);
    }

    public static final a o(a x3, a w9, a b8) {
        if (Y4.a.b(f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x3, "x");
            Intrinsics.checkNotNullParameter(w9, "w");
            Intrinsics.checkNotNullParameter(b8, "b");
            int i7 = x3.f6320a[0];
            int i9 = b8.f6320a[0];
            a aVarX = x(x3, w9);
            float[] fArr = b8.f6322c;
            float[] fArr2 = aVarX.f6322c;
            if (i7 > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    if (i9 > 0) {
                        int i12 = 0;
                        while (true) {
                            int i13 = i12 + 1;
                            int i14 = (i10 * i9) + i12;
                            fArr2[i14] = fArr2[i14] + fArr[i12];
                            if (i13 >= i9) {
                                break;
                            }
                            i12 = i13;
                        }
                    }
                    if (i11 >= i7) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return aVarX;
        } catch (Throwable th) {
            Y4.a.a(f.class, th);
            return null;
        }
    }

    public static final a p(String[] texts, a w9) {
        if (Y4.a.b(f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(texts, "texts");
            Intrinsics.checkNotNullParameter(w9, "w");
            int length = texts.length;
            int i7 = w9.f6320a[1];
            a aVar = new a(new int[]{length, 128, i7});
            float[] fArr = aVar.f6322c;
            float[] fArr2 = w9.f6322c;
            if (length > 0) {
                int i9 = 0;
                while (true) {
                    int i10 = i9 + 1;
                    int[] iArrD = g.f6351a.d(texts[i9]);
                    int i11 = 0;
                    while (true) {
                        int i12 = i11 + 1;
                        System.arraycopy(fArr2, iArrD[i11] * i7, fArr, (i11 * i7) + (i7 * 128 * i9), i7);
                        if (i12 >= 128) {
                            break;
                        }
                        i11 = i12;
                    }
                    if (i10 >= length) {
                        break;
                    }
                    i9 = i10;
                }
            }
            return aVar;
        } catch (Throwable th) {
            Y4.a.a(f.class, th);
            return null;
        }
    }

    public static final void q(a x3) {
        int i7;
        if (Y4.a.b(f.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x3, "x");
            int[] iArr = x3.f6320a;
            if (1 >= iArr.length) {
                return;
            }
            int length = iArr.length;
            if (1 < length) {
                int i9 = 1;
                i7 = 1;
                while (true) {
                    int i10 = i9 + 1;
                    i7 *= x3.f6320a[i9];
                    if (i10 >= length) {
                        break;
                    } else {
                        i9 = i10;
                    }
                }
            } else {
                i7 = 1;
            }
            int[] shape = {x3.f6320a[0], i7};
            Intrinsics.checkNotNullParameter(shape, "shape");
            x3.f6320a = shape;
            int iA = g.a(shape);
            float[] fArr = new float[iA];
            System.arraycopy(x3.f6322c, 0, fArr, 0, Math.min(x3.f6321b, iA));
            x3.f6322c = fArr;
            x3.f6321b = iA;
        } catch (Throwable th) {
            Y4.a.a(f.class, th);
        }
    }

    public static final InterfaceC0999d r(Cb.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        if (gVar instanceof Cb.b) {
            return ((Cb.b) gVar).f1066b;
        }
        if (gVar instanceof g0) {
            return r(((g0) gVar).f2501a);
        }
        return null;
    }

    public static K4.c s(JSONObject mapping) throws JSONException {
        int length;
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        String eventName = mapping.getString("event_name");
        String string = mapping.getString("method");
        Intrinsics.checkNotNullExpressionValue(string, "mapping.getString(\"method\")");
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String upperCase = string.toUpperCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        K4.b bVarValueOf = K4.b.valueOf(upperCase);
        String string2 = mapping.getString(ICEffectKeys.KEY_IS_IC_EFFECT_EVENT_TYPE);
        Intrinsics.checkNotNullExpressionValue(string2, "mapping.getString(\"event_type\")");
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String upperCase2 = string2.toUpperCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "(this as java.lang.String).toUpperCase(locale)");
        K4.a aVarValueOf = K4.a.valueOf(upperCase2);
        String appVersion = mapping.getString("app_version");
        JSONArray jSONArray = mapping.getJSONArray(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        ArrayList arrayList = new ArrayList();
        int length2 = jSONArray.length();
        int i7 = 0;
        if (length2 > 0) {
            int i9 = 0;
            while (true) {
                int i10 = i9 + 1;
                JSONObject jsonPath = jSONArray.getJSONObject(i9);
                Intrinsics.checkNotNullExpressionValue(jsonPath, "jsonPath");
                arrayList.add(new K4.e(jsonPath));
                if (i10 >= length2) {
                    break;
                }
                i9 = i10;
            }
        }
        String pathType = mapping.optString("path_type", "absolute");
        JSONArray jSONArrayOptJSONArray = mapping.optJSONArray("parameters");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            while (true) {
                int i11 = i7 + 1;
                JSONObject jsonParameter = jSONArrayOptJSONArray.getJSONObject(i7);
                Intrinsics.checkNotNullExpressionValue(jsonParameter, "jsonParameter");
                arrayList2.add(new K4.d(jsonParameter));
                if (i11 >= length) {
                    break;
                }
                i7 = i11;
            }
        }
        String componentId = mapping.optString("component_id");
        String activityName = mapping.optString("activity_name");
        Intrinsics.checkNotNullExpressionValue(eventName, "eventName");
        Intrinsics.checkNotNullExpressionValue(appVersion, "appVersion");
        Intrinsics.checkNotNullExpressionValue(componentId, "componentId");
        Intrinsics.checkNotNullExpressionValue(pathType, "pathType");
        Intrinsics.checkNotNullExpressionValue(activityName, "activityName");
        return new K4.c(eventName, bVarValueOf, aVarValueOf, appVersion, arrayList, arrayList2, componentId, pathType, activityName);
    }

    public static K.e v(C3961e0 c3961e0) {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 28) {
            return new K.e(o.c(c3961e0));
        }
        TextPaint textPaint = new TextPaint(c3961e0.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iA = m.a(c3961e0);
        int iD = m.d(c3961e0);
        if (c3961e0.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i7 < 28 || (c3961e0.getInputType() & 15) != 3) {
            boolean z3 = c3961e0.getLayoutDirection() == 1;
            switch (c3961e0.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z3) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(o.b(n.a(c3961e0.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new K.e(textPaint, textDirectionHeuristic, iA, iD);
    }

    public static final a w(a x3, int i7) {
        int i9;
        if (Y4.a.b(f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x3, "x");
            int[] iArr = x3.f6320a;
            int i10 = 0;
            int i11 = iArr[0];
            int i12 = iArr[1];
            int i13 = iArr[2];
            int i14 = (i12 - i7) + 1;
            a aVar = new a(new int[]{i11, i14, i13});
            float[] fArr = x3.f6322c;
            float[] fArr2 = aVar.f6322c;
            if (i11 > 0) {
                int i15 = 0;
                while (true) {
                    int i16 = i15 + 1;
                    if (i13 > 0) {
                        int i17 = i10;
                        while (true) {
                            int i18 = i17 + 1;
                            if (i14 > 0) {
                                int i19 = i10;
                                while (true) {
                                    int i20 = i19 + 1;
                                    int i21 = i19 * i13;
                                    int i22 = (i15 * i14 * i13) + i21 + i17;
                                    int i23 = (i15 * i12 * i13) + i21 + i17;
                                    fArr2[i22] = Float.MIN_VALUE;
                                    if (i7 > 0) {
                                        int i24 = 0;
                                        while (true) {
                                            int i25 = i24 + 1;
                                            i9 = i12;
                                            fArr2[i22] = Math.max(fArr2[i22], fArr[(i24 * i13) + i23]);
                                            if (i25 >= i7) {
                                                break;
                                            }
                                            i24 = i25;
                                            i12 = i9;
                                        }
                                    } else {
                                        i9 = i12;
                                    }
                                    if (i20 >= i14) {
                                        break;
                                    }
                                    i19 = i20;
                                    i12 = i9;
                                }
                            } else {
                                i9 = i12;
                            }
                            if (i18 >= i13) {
                                break;
                            }
                            i17 = i18;
                            i12 = i9;
                            i10 = 0;
                        }
                    } else {
                        i9 = i12;
                    }
                    if (i16 >= i11) {
                        break;
                    }
                    i15 = i16;
                    i12 = i9;
                    i10 = 0;
                }
            }
            return aVar;
        } catch (Throwable th) {
            Y4.a.a(f.class, th);
            return null;
        }
    }

    public static final a x(a x3, a w9) {
        if (Y4.a.b(f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x3, "x");
            Intrinsics.checkNotNullParameter(w9, "w");
            int i7 = 0;
            int i9 = x3.f6320a[0];
            int[] iArr = w9.f6320a;
            int i10 = iArr[0];
            int i11 = iArr[1];
            a aVar = new a(new int[]{i9, i11});
            float[] fArr = x3.f6322c;
            float[] fArr2 = w9.f6322c;
            float[] fArr3 = aVar.f6322c;
            if (i9 > 0) {
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    if (i11 > 0) {
                        int i14 = i7;
                        while (true) {
                            int i15 = i14 + 1;
                            int i16 = (i12 * i11) + i14;
                            fArr3[i16] = 0.0f;
                            if (i10 > 0) {
                                int i17 = i7;
                                while (true) {
                                    int i18 = i17 + 1;
                                    fArr3[i16] = (fArr[(i12 * i10) + i17] * fArr2[(i17 * i11) + i14]) + fArr3[i16];
                                    if (i18 >= i10) {
                                        break;
                                    }
                                    i17 = i18;
                                }
                            }
                            if (i15 >= i11) {
                                break;
                            }
                            i14 = i15;
                            i7 = 0;
                        }
                    }
                    if (i13 >= i9) {
                        break;
                    }
                    i12 = i13;
                    i7 = 0;
                }
            }
            return aVar;
        } catch (Throwable th) {
            Y4.a.a(f.class, th);
            return null;
        }
    }

    public static final Q y(Q q10, Fa.g typeTable) {
        Intrinsics.checkNotNullParameter(q10, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        int i7 = q10.f1677c;
        if ((i7 & 256) == 256) {
            return q10.f1685m;
        }
        if ((i7 & 512) == 512) {
            return typeTable.a(q10.f1686n);
        }
        return null;
    }

    public static tc.f z(String url, Object... formatArgs) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        Object[] objArrCopyOf = Arrays.copyOf(formatArgs, formatArgs.length);
        if (objArrCopyOf.length != 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
            url = N.m(url, "format(...)", objArrCopyOf2.length, objArrCopyOf2);
        }
        tc.b param = new tc.b(url, tc.c.f37703b);
        Intrinsics.checkNotNullExpressionValue(param, "postForm(...)");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(param, "param");
        return new tc.f(param);
    }

    @Override // M.InterfaceC0583p0
    public void a() {
    }

    @Override // M.InterfaceC0583p0
    public void b() {
    }

    public abstract void t(Context context, String str, X8.d dVar, A0.o oVar, C4015c c4015c);

    public abstract void u(Context context, X8.d dVar, A0.o oVar, C4015c c4015c);
}
