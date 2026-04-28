package y6;

import M.AbstractC0561e0;
import Za.AbstractC0664c;
import Za.AbstractC0685y;
import aa.C0709e;
import aa.C0710f;
import ab.InterfaceC0714d;
import android.content.ContentResolver;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.mbridge.msdk.foundation.tools.SameMD5;
import dc.C3340k;
import fb.C3489a;
import fb.C3492d;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.WeakHashMap;
import k6.AbstractC3777b;
import ka.AbstractC3822q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.EnumC3812g;
import ka.InterfaceC3787B;
import ka.InterfaceC3800O;
import ka.InterfaceC3803S;
import ka.InterfaceC3807b;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import la.C3859f;
import la.C3860g;
import la.InterfaceC3861h;
import na.AbstractC4064b;
import na.C4051G;
import na.C4052H;
import na.C4053I;
import na.C4054J;
import na.C4061Q;
import na.C4082t;
import r6.C4350b;
import va.C4538e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f39749a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f39750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f39751c;

    public static Cursor B(ContentResolver contentResolver, Uri uri, String[] strArr, I.e eVar) throws Exception {
        CancellationSignal cancellationSignal;
        if (eVar != null) {
            synchronized (eVar) {
                try {
                    if (((CancellationSignal) eVar.f3872d) == null) {
                        CancellationSignal cancellationSignal2 = new CancellationSignal();
                        eVar.f3872d = cancellationSignal2;
                        if (eVar.f3869a) {
                            cancellationSignal2.cancel();
                        }
                    }
                    cancellationSignal = (CancellationSignal) eVar.f3872d;
                } finally {
                }
            }
        } else {
            cancellationSignal = null;
        }
        try {
            return contentResolver.query(uri, strArr, null, null, null, cancellationSignal);
        } catch (Exception e2) {
            if (e2 instanceof OperationCanceledException) {
                throw new I.o();
            }
            throw e2;
        }
    }

    public static Ea.a C(InputStream stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        DataInputStream dataInputStream = new DataInputStream(stream);
        C0710f c0710f = new C0710f(1, dataInputStream.readInt(), 1);
        ArrayList arrayList = new ArrayList(K9.q.k0(c0710f, 10));
        Iterator it = c0710f.iterator();
        while (((C0709e) it).f9131c) {
            ((K9.C) it).nextInt();
            arrayList.add(Integer.valueOf(dataInputStream.readInt()));
        }
        int[] iArrB1 = K9.t.b1(arrayList);
        return new Ea.a(Arrays.copyOf(iArrB1, iArrB1.length));
    }

    public static int D(dc.D source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            long jH = source.h();
            String strP = source.p(Long.MAX_VALUE);
            if (jH >= 0 && jH <= 2147483647L && strP.length() <= 0) {
                return (int) jH;
            }
            throw new IOException("expected an int but was \"" + jH + strP + '\"');
        } catch (NumberFormatException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public static void E(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        F.a.h(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final Za.AbstractC0685y F(Za.AbstractC0685y r7, java.util.ArrayList r8) {
        /*
            java.util.List r0 = r7.b0()
            r0.size()
            r8.size()
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = K9.q.k0(r8, r1)
            r0.<init>(r1)
            java.util.Iterator r8 = r8.iterator()
        L19:
            boolean r1 = r8.hasNext()
            r2 = 0
            if (r1 == 0) goto L9b
            java.lang.Object r1 = r8.next()
            fb.d r1 = (fb.C3492d) r1
            r1.getClass()
            ab.l r3 = ab.InterfaceC0714d.f9136a
            Za.y r4 = r1.f31989b
            Za.y r5 = r1.f31990c
            r3.b(r4, r5)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r3 != 0) goto L91
            ka.W r1 = r1.f31988a
            Za.f0 r3 = r1.getVariance()
            Za.f0 r6 = Za.f0.f8985d
            if (r3 != r6) goto L43
            goto L91
        L43:
            boolean r3 = ha.i.E(r4)
            if (r3 == 0) goto L5f
            Za.f0 r3 = r1.getVariance()
            if (r3 == r6) goto L5f
            Za.G r2 = new Za.G
            Za.f0 r3 = Za.f0.f8986e
            Za.f0 r1 = r1.getVariance()
            if (r3 != r1) goto L5b
            Za.f0 r3 = Za.f0.f8984c
        L5b:
            r2.<init>(r5, r3)
            goto L96
        L5f:
            if (r5 == 0) goto L8b
            boolean r2 = ha.i.x(r5)
            if (r2 == 0) goto L7b
            boolean r2 = r5.m0()
            if (r2 == 0) goto L7b
            Za.G r2 = new Za.G
            Za.f0 r1 = r1.getVariance()
            if (r6 != r1) goto L77
            Za.f0 r6 = Za.f0.f8984c
        L77:
            r2.<init>(r4, r6)
            goto L96
        L7b:
            Za.G r2 = new Za.G
            Za.f0 r3 = Za.f0.f8986e
            Za.f0 r1 = r1.getVariance()
            if (r3 != r1) goto L87
            Za.f0 r3 = Za.f0.f8984c
        L87:
            r2.<init>(r5, r3)
            goto L96
        L8b:
            r7 = 141(0x8d, float:1.98E-43)
            ha.i.a(r7)
            throw r2
        L91:
            Za.G r2 = new Za.G
            r2.<init>(r4)
        L96:
            r0.add(r2)
            goto L19
        L9b:
            r8 = 6
            Za.y r7 = Za.AbstractC0664c.q(r7, r0, r2, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y6.u0.F(Za.y, java.util.ArrayList):Za.y");
    }

    public static void G(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z3 = onLongClickListener != null;
        boolean z7 = zHasOnClickListeners || z3;
        checkableImageButton.setFocusable(z7);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z3);
        checkableImageButton.setImportantForAccessibility(z7 ? 1 : 2);
    }

    public static String J(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final J9.s K(String str) {
        int i7;
        Intrinsics.checkNotNullParameter(str, "<this>");
        AbstractC3777b.g(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i9 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            i7 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i7 = 0;
        }
        int iDivideUnsigned = 119304647;
        while (i7 < length) {
            int iDigit = Character.digit((int) str.charAt(i7), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i9, iDivideUnsigned) > 0) {
                if (iDivideUnsigned == 119304647) {
                    iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                    if (Integer.compareUnsigned(i9, iDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            int i10 = i9 * 10;
            int i11 = iDigit + i10;
            if (Integer.compareUnsigned(i11, i10) < 0) {
                return null;
            }
            i7++;
            i9 = i11;
        }
        return new J9.s(i9);
    }

    public static final J9.u L(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        AbstractC3777b.g(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i7 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            i7 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = 10;
        long j9 = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i7 < length) {
            int iDigit = Character.digit((int) str.charAt(i7), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j9, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, j);
                if (Long.compareUnsigned(j9, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j10 = j9 * j;
            long j11 = (((long) iDigit) & 4294967295L) + j10;
            if (Long.compareUnsigned(j11, j10) < 0) {
                return null;
            }
            i7++;
            j9 = j11;
        }
        return new J9.u(j9);
    }

    public static final Class M(ClassLoader classLoader, String fqName) {
        Intrinsics.checkNotNullParameter(classLoader, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static Set N(Pb.D d9) {
        int size = d9.size();
        TreeSet treeSet = null;
        for (int i7 = 0; i7 < size; i7++) {
            if ("Vary".equalsIgnoreCase(d9.g(i7))) {
                String strJ = d9.j(i7);
                if (treeSet == null) {
                    Intrinsics.checkNotNullParameter(StringCompanionObject.INSTANCE, "<this>");
                    Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
                    Intrinsics.checkNotNullExpressionValue(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
                    treeSet = new TreeSet(CASE_INSENSITIVE_ORDER);
                }
                Iterator it = mb.u.e0(strJ, new char[]{','}).iterator();
                while (it.hasNext()) {
                    treeSet.add(mb.u.s0((String) it.next()).toString());
                }
            }
        }
        return treeSet == null ? K9.y.f4884a : treeSet;
    }

    public static /* synthetic */ void a(int i7) {
        String str = (i7 == 12 || i7 == 23 || i7 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 12 || i7 == 23 || i7 == 25) ? 2 : 3];
        switch (i7) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i7 == 12) {
            objArr[1] = "createSetter";
        } else if (i7 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i7 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i7) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 12 && i7 != 23 && i7 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static void b(Throwable cause, Throwable exception) {
        Intrinsics.checkNotNullParameter(cause, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (cause != exception) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            Intrinsics.checkNotNullParameter(exception, "exception");
            Integer num = S9.a.f7329a;
            if (num == null || num.intValue() >= 19) {
                cause.addSuppressed(exception);
                return;
            }
            Intrinsics.checkNotNullParameter(cause, "cause");
            Intrinsics.checkNotNullParameter(exception, "exception");
            Method method = R9.a.f7076a;
            if (method != null) {
                method.invoke(cause, exception);
            }
        }
    }

    public static void c(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                F.a.h(drawable, colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                F.a.h(drawable, ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                F.a.i(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static final C3489a d(AbstractC0685y type) {
        Object objF;
        C3492d c3492d;
        Intrinsics.checkNotNullParameter(type, "type");
        if (AbstractC0664c.l(type)) {
            C3489a c3489aD = d(AbstractC0664c.m(type));
            C3489a c3489aD2 = d(AbstractC0664c.F(type));
            return new C3489a(AbstractC0664c.i(AbstractC0664c.f(AbstractC0664c.m((AbstractC0685y) c3489aD.f31985a), AbstractC0664c.F((AbstractC0685y) c3489aD2.f31985a)), type), AbstractC0664c.i(AbstractC0664c.f(AbstractC0664c.m((AbstractC0685y) c3489aD.f31986b), AbstractC0664c.F((AbstractC0685y) c3489aD2.f31986b)), type));
        }
        Za.P pH0 = type.h0();
        Intrinsics.checkNotNullParameter(type, "<this>");
        boolean z3 = true;
        if (type.h0() instanceof Ma.b) {
            Intrinsics.checkNotNull(pH0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            Za.U uA = ((Ma.b) pH0).a();
            AbstractC0685y abstractC0685yB = uA.b();
            Intrinsics.checkNotNullExpressionValue(abstractC0685yB, "getType(...)");
            AbstractC0685y abstractC0685yH = Za.c0.h(abstractC0685yB, type.m0());
            Intrinsics.checkNotNullExpressionValue(abstractC0685yH, "makeNullableIfNeeded(...)");
            int iOrdinal = uA.a().ordinal();
            if (iOrdinal == 1) {
                return new C3489a(abstractC0685yH, com.bumptech.glide.e.n(type).o());
            }
            if (iOrdinal != 2) {
                throw new AssertionError("Only nontrivial projections should have been captured, not: " + uA);
            }
            Za.B bN = com.bumptech.glide.e.n(type).n();
            Intrinsics.checkNotNullExpressionValue(bN, "getNothingType(...)");
            AbstractC0685y abstractC0685yH2 = Za.c0.h(bN, type.m0());
            Intrinsics.checkNotNullExpressionValue(abstractC0685yH2, "makeNullableIfNeeded(...)");
            return new C3489a(abstractC0685yH2, abstractC0685yH);
        }
        if (type.b0().isEmpty() || type.b0().size() != pH0.getParameters().size()) {
            return new C3489a(type, type);
        }
        ArrayList<C3492d> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listB0 = type.b0();
        List parameters = pH0.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        for (J9.j jVar : K9.t.i1(listB0, parameters)) {
            Za.U u10 = (Za.U) jVar.f4471a;
            ka.W w9 = (ka.W) jVar.f4472b;
            Intrinsics.checkNotNull(w9);
            Za.f0 variance = w9.getVariance();
            if (variance == null) {
                Za.Z.a(35);
                throw null;
            }
            if (u10 == null) {
                Za.Z.a(36);
                throw null;
            }
            Za.Z z7 = Za.Z.f8961b;
            int iOrdinal2 = (u10.c() ? Za.f0.f8986e : Za.Z.b(variance, u10.a())).ordinal();
            if (iOrdinal2 == 0) {
                AbstractC0685y abstractC0685yB2 = u10.b();
                Intrinsics.checkNotNullExpressionValue(abstractC0685yB2, "getType(...)");
                AbstractC0685y abstractC0685yB3 = u10.b();
                Intrinsics.checkNotNullExpressionValue(abstractC0685yB3, "getType(...)");
                c3492d = new C3492d(w9, abstractC0685yB2, abstractC0685yB3);
            } else if (iOrdinal2 == 1) {
                AbstractC0685y abstractC0685yB4 = u10.b();
                Intrinsics.checkNotNullExpressionValue(abstractC0685yB4, "getType(...)");
                Za.B bO = Pa.e.e(w9).o();
                Intrinsics.checkNotNullExpressionValue(bO, "getNullableAnyType(...)");
                c3492d = new C3492d(w9, abstractC0685yB4, bO);
            } else {
                if (iOrdinal2 != 2) {
                    throw new A0.f();
                }
                Za.B bN2 = Pa.e.e(w9).n();
                Intrinsics.checkNotNullExpressionValue(bN2, "getNothingType(...)");
                AbstractC0685y abstractC0685yB5 = u10.b();
                Intrinsics.checkNotNullExpressionValue(abstractC0685yB5, "getType(...)");
                c3492d = new C3492d(w9, bN2, abstractC0685yB5);
            }
            if (u10.c()) {
                arrayList.add(c3492d);
                arrayList2.add(c3492d);
            } else {
                C3489a c3489aD3 = d(c3492d.f31989b);
                AbstractC0685y abstractC0685y = (AbstractC0685y) c3489aD3.f31985a;
                AbstractC0685y abstractC0685y2 = (AbstractC0685y) c3489aD3.f31986b;
                C3489a c3489aD4 = d(c3492d.f31990c);
                AbstractC0685y abstractC0685y3 = (AbstractC0685y) c3489aD4.f31985a;
                AbstractC0685y abstractC0685y4 = (AbstractC0685y) c3489aD4.f31986b;
                ka.W w10 = c3492d.f31988a;
                C3492d c3492d2 = new C3492d(w10, abstractC0685y2, abstractC0685y3);
                C3492d c3492d3 = new C3492d(w10, abstractC0685y, abstractC0685y4);
                arrayList.add(c3492d2);
                arrayList2.add(c3492d3);
            }
        }
        if (arrayList.isEmpty()) {
            z3 = false;
        } else {
            for (C3492d c3492d4 : arrayList) {
                c3492d4.getClass();
                if (!InterfaceC0714d.f9136a.b(c3492d4.f31989b, c3492d4.f31990c)) {
                    break;
                }
            }
            z3 = false;
        }
        if (z3) {
            objF = com.bumptech.glide.e.n(type).n();
            Intrinsics.checkNotNullExpressionValue(objF, "getNothingType(...)");
        } else {
            objF = F(type, arrayList);
        }
        return new C3489a(objF, F(type, arrayList2));
    }

    public static final void e(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                b(th, th2);
            }
        }
    }

    public static ImageView.ScaleType f(int i7) {
        return i7 != 0 ? i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 5 ? i7 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    public static AdError g(int i7, String str) {
        return new AdError(i7, str, "com.google.ads.mediation.pangle");
    }

    public static AdError h() {
        return new AdError(103, "MobileAds.getRequestConfiguration() indicates the user is a child. Pangle SDK V71 or higher does not support child users.", "com.google.ads.mediation.pangle");
    }

    public static C4082t i(InterfaceC3807b interfaceC3807b, AbstractC0685y abstractC0685y, Ia.f fVar, InterfaceC3861h interfaceC3861h, int i7) {
        if (interfaceC3861h == null) {
            a(33);
            throw null;
        }
        if (abstractC0685y == null) {
            return null;
        }
        return new C4082t(interfaceC3807b, new Ta.a(interfaceC3807b, abstractC0685y, fVar), interfaceC3861h, Ia.g.a(i7));
    }

    public static C4052H j(InterfaceC3800O interfaceC3800O, InterfaceC3861h interfaceC3861h) {
        if (interfaceC3800O != null) {
            return p(interfaceC3800O, interfaceC3861h, true, interfaceC3800O.getSource());
        }
        a(13);
        throw null;
    }

    public static C4053I k(InterfaceC3800O interfaceC3800O, InterfaceC3861h interfaceC3861h) {
        C3859f c3859f = C3860g.f34179a;
        if (interfaceC3800O == null) {
            a(0);
            throw null;
        }
        InterfaceC3803S source = interfaceC3800O.getSource();
        if (source != null) {
            return r(interfaceC3800O, interfaceC3861h, c3859f, true, interfaceC3800O.getVisibility(), source);
        }
        a(6);
        throw null;
    }

    public static C4051G l(AbstractC4064b abstractC4064b) {
        if (abstractC4064b == null) {
            a(26);
            throw null;
        }
        InterfaceC3787B moduleDescriptor = La.e.d(abstractC4064b);
        D6.b bVar = La.q.f5435a;
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        InterfaceC3811f interfaceC3811fR = Yb.l.R(moduleDescriptor, Ia.i.f4146w);
        if (interfaceC3811fR == null) {
            return null;
        }
        C3859f c3859f = C3860g.f34179a;
        EnumC3786A enumC3786A = EnumC3786A.f33962b;
        C3821p c3821p = AbstractC3822q.f34021e;
        Ia.f fVar = ha.p.f32916b;
        EnumC3808c enumC3808c = EnumC3808c.f33993d;
        C4051G c4051gG0 = C4051G.G0(abstractC4064b, enumC3786A, c3821p, false, fVar, enumC3808c, abstractC4064b.getSource());
        C4052H c4052h = new C4052H(c4051gG0, c3859f, enumC3786A, c3821p, false, false, false, enumC3808c, null, abstractC4064b.getSource());
        c4051gG0.J0(c4052h, null, null, null);
        Za.K.f8938b.getClass();
        Za.K attributes = Za.K.f8939c;
        Za.P constructor = interfaceC3811fR.l();
        List arguments = Collections.singletonList(new Za.G(abstractC4064b.f()));
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        c4051gG0.M0(AbstractC0664c.v(attributes, constructor, arguments, false), Collections.emptyList(), null, null, Collections.emptyList());
        c4052h.I0(c4051gG0.getReturnType());
        return c4051gG0;
    }

    public static C4054J m(AbstractC4064b abstractC4064b) {
        if (abstractC4064b == null) {
            a(24);
            throw null;
        }
        C3859f c3859f = C3860g.f34179a;
        C4054J c4054jQ0 = C4054J.Q0(abstractC4064b, ha.p.f32917c, EnumC3808c.f33993d, abstractC4064b.getSource());
        return c4054jQ0.K0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.singletonList(new C4061Q(c4054jQ0, null, 0, c3859f, Ia.f.e(AppMeasurementSdk.ConditionalUserProperty.VALUE), Pa.e.e(abstractC4064b).u(), false, false, false, null, abstractC4064b.getSource())), abstractC4064b.f(), EnumC3786A.f33962b, AbstractC3822q.f34021e);
    }

    public static C4054J n(AbstractC4064b abstractC4064b) {
        if (abstractC4064b == null) {
            a(22);
            throw null;
        }
        C4054J c4054jQ0 = C4054J.Q0(abstractC4064b, ha.p.f32915a, EnumC3808c.f33993d, abstractC4064b.getSource());
        List listEmptyList = Collections.emptyList();
        List listEmptyList2 = Collections.emptyList();
        List listEmptyList3 = Collections.emptyList();
        ha.i iVarE = Pa.e.e(abstractC4064b);
        Za.f0 f0Var = Za.f0.f8984c;
        return c4054jQ0.K0(null, null, listEmptyList, listEmptyList2, listEmptyList3, iVarE.g(abstractC4064b.f()), EnumC3786A.f33962b, AbstractC3822q.f34021e);
    }

    public static C4082t o(InterfaceC3807b interfaceC3807b, AbstractC0685y abstractC0685y, InterfaceC3861h interfaceC3861h) {
        if (abstractC0685y == null) {
            return null;
        }
        return new C4082t(interfaceC3807b, new Ta.b(interfaceC3807b, abstractC0685y), interfaceC3861h);
    }

    public static C4052H p(InterfaceC3800O interfaceC3800O, InterfaceC3861h interfaceC3861h, boolean z3, InterfaceC3803S interfaceC3803S) {
        if (interfaceC3800O == null) {
            a(17);
            throw null;
        }
        if (interfaceC3861h == null) {
            a(18);
            throw null;
        }
        if (interfaceC3803S != null) {
            return new C4052H(interfaceC3800O, interfaceC3861h, interfaceC3800O.h(), interfaceC3800O.getVisibility(), z3, false, false, EnumC3808c.f33990a, null, interfaceC3803S);
        }
        a(19);
        throw null;
    }

    public static AdError q(int i7, String str) {
        return new AdError(i7, str, "com.pangle.ads");
    }

    public static C4053I r(InterfaceC3800O interfaceC3800O, InterfaceC3861h interfaceC3861h, InterfaceC3861h interfaceC3861h2, boolean z3, C3821p c3821p, InterfaceC3803S interfaceC3803S) {
        if (interfaceC3800O == null) {
            a(7);
            throw null;
        }
        if (interfaceC3861h == null) {
            a(8);
            throw null;
        }
        if (interfaceC3861h2 == null) {
            a(9);
            throw null;
        }
        if (c3821p == null) {
            a(10);
            throw null;
        }
        if (interfaceC3803S == null) {
            a(11);
            throw null;
        }
        C4053I c4053i = new C4053I(interfaceC3800O, interfaceC3861h, interfaceC3800O.h(), c3821p, z3, false, false, EnumC3808c.f33990a, null, interfaceC3803S);
        c4053i.f35078m = C4053I.H0(c4053i, interfaceC3800O.getType(), interfaceC3861h2);
        return c4053i;
    }

    public static boolean s(InterfaceC3807b superDescriptor, InterfaceC3807b subDescriptor) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        if ((subDescriptor instanceof C4538e) && (superDescriptor instanceof InterfaceC3827v)) {
            C4538e c4538e = (C4538e) subDescriptor;
            c4538e.w().size();
            InterfaceC3827v interfaceC3827v = (InterfaceC3827v) superDescriptor;
            interfaceC3827v.w().size();
            List listW = c4538e.a().w();
            Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
            List listW2 = interfaceC3827v.a().w();
            Intrinsics.checkNotNullExpressionValue(listW2, "getValueParameters(...)");
            for (J9.j jVar : K9.t.i1(listW, listW2)) {
                C4061Q c4061q = (C4061Q) jVar.f4471a;
                C4061Q c4061q2 = (C4061Q) jVar.f4472b;
                Intrinsics.checkNotNull(c4061q);
                boolean z3 = y((InterfaceC3827v) subDescriptor, c4061q) instanceof Ba.k;
                Intrinsics.checkNotNull(c4061q2);
                if (z3 != (y(interfaceC3827v, c4061q2) instanceof Ba.k)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int u(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        return (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) ? 14 : -1;
    }

    public static boolean v() {
        RequestConfiguration requestConfiguration = MobileAds.getRequestConfiguration();
        return requestConfiguration.getTagForChildDirectedTreatment() == 1 || requestConfiguration.getTagForUnderAgeOfConsent() == 1;
    }

    public static boolean w(InterfaceC3827v interfaceC3827v) {
        if (interfaceC3827v.getKind() == EnumC3808c.f33993d) {
            InterfaceC3817l interfaceC3817lD = interfaceC3827v.d();
            int i7 = La.e.f5410a;
            if (La.e.n(interfaceC3817lD, EnumC3812g.f34004c)) {
                return true;
            }
        }
        return false;
    }

    public static String x(Pb.F url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C3340k c3340k = C3340k.f31224d;
        return C4350b.r(url.f6421i).c(SameMD5.TAG).e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0119, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(Pa.e.g(r2), Pa.e.g(r0)) == false) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static Ba.l y(ka.InterfaceC3827v r7, na.C4061Q r8) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y6.u0.y(ka.v, na.Q):Ba.l");
    }

    public abstract void A(Typeface typeface, boolean z3);

    public void H(View view, float f5) {
        if (f39749a) {
            try {
                androidx.transition.M.b(view, f5);
                return;
            } catch (NoSuchMethodError unused) {
                f39749a = false;
            }
        }
        view.setAlpha(f5);
    }

    public void I(View view, int i7) {
        if (!f39751c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f39750b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f39751c = true;
        }
        Field field = f39750b;
        if (field != null) {
            try {
                f39750b.setInt(view, i7 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public float t(View view) {
        if (f39749a) {
            try {
                return androidx.transition.M.a(view);
            } catch (NoSuchMethodError unused) {
                f39749a = false;
            }
        }
        return view.getAlpha();
    }

    public abstract void z(int i7);
}
