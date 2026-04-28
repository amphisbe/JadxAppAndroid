package S3;

import A0.u;
import J9.j;
import K9.F;
import K9.q;
import K9.t;
import K9.x;
import Na.w;
import W9.l;
import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.B;
import Za.U;
import Za.c0;
import aa.C0708d;
import aa.C0710f;
import android.content.Context;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import ba.AbstractC0993J;
import ba.C0987D;
import ba.C0991H;
import ba.C0992I;
import ba.C0994K;
import ba.C0995L;
import ba.C0996a;
import ba.EnumC0988E;
import ba.InterfaceC0984A;
import ba.InterfaceC0985B;
import ba.InterfaceC0999d;
import ba.InterfaceC1000e;
import com.applovin.impl.N;
import com.drake.brv.PageRefreshLayout;
import com.drake.statelayout.StateLayout;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import ea.j0;
import ea.o0;
import ha.o;
import ha.p;
import ia.C3690g;
import ia.C3693j;
import ia.k;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.logging.Logger;
import jb.m;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.KTypeBase;
import kotlin.jvm.internal.StringCompanionObject;
import la.C3860g;
import la.C3862i;
import la.C3863j;
import la.InterfaceC3855b;
import la.InterfaceC3861h;
import lb.i;
import m.AbstractC3879d;
import org.json.JSONObject;
import q9.InterfaceC4278a;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements InterfaceC4278a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f7259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f7260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f7261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f7262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f7263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f7264g;

    public /* synthetic */ b(l lVar, l lVar2, l lVar3, l lVar4, l lVar5, l lVar6, int i7) {
        this.f7258a = i7;
        this.f7259b = lVar;
        this.f7260c = lVar2;
        this.f7261d = lVar3;
        this.f7262e = lVar4;
        this.f7263f = lVar5;
        this.f7264g = lVar6;
    }

    public static final AbstractC0685y A(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        E(abstractC0685y);
        if (abstractC0685y.getAnnotations().d(o.f32904p) == null) {
            return null;
        }
        return ((U) abstractC0685y.b0().get(n(abstractC0685y))).b();
    }

    public static File B(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i7 = 0; i7 < 100; i7++) {
            File file = new File(cacheDir, str + i7);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static final List C(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        E(abstractC0685y);
        List listB0 = abstractC0685y.b0();
        int iN = n(abstractC0685y);
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        return listB0.subList(((!E(abstractC0685y) || abstractC0685y.getAnnotations().d(o.f32904p) == null) ? 0 : 1) + iN, listB0.size() - 1);
    }

    public static H1.c D(H1.d refHolder, SQLiteDatabase sqLiteDatabase) {
        Intrinsics.checkNotNullParameter(refHolder, "refHolder");
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        H1.c cVar = refHolder.f3705a;
        if (cVar != null) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            if (Intrinsics.areEqual(cVar.f3704a, sqLiteDatabase)) {
                return cVar;
            }
        }
        H1.c cVar2 = new H1.c(sqLiteDatabase);
        refHolder.f3705a = cVar2;
        return cVar2;
    }

    public static final boolean E(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
        if (interfaceC3814iD == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(interfaceC3814iD, "<this>");
        k kVarW = w(interfaceC3814iD);
        return Intrinsics.areEqual(kVarW, C3690g.f33250c) || Intrinsics.areEqual(kVarW, C3693j.f33253c);
    }

    public static final boolean F(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        InterfaceC3814i interfaceC3814iD = abstractC0685y.h0().d();
        return Intrinsics.areEqual(interfaceC3814iD != null ? w(interfaceC3814iD) : null, C3693j.f33253c);
    }

    public static MappedByteBuffer G(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static int H(Y9.d random, C0710f c0710f) {
        Intrinsics.checkNotNullParameter(c0710f, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return T8.a.q(random, c0710f);
        } catch (IllegalArgumentException e2) {
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    public static long I(u uVar, int i7, int i9) {
        uVar.y(i7);
        if (uVar.a() < 5) {
            return -9223372036854775807L;
        }
        int iD = uVar.d();
        if ((8388608 & iD) != 0 || ((2096896 & iD) >> 8) != i9 || (iD & 32) == 0 || uVar.o() < 7 || uVar.a() < 7 || (uVar.o() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        uVar.c(bArr, 0, 6);
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
    }

    public static final String J(Ia.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        String strB = fVar.b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        if (!Ka.o.f4985a.contains(strB)) {
            int i7 = 0;
            while (true) {
                if (i7 < strB.length()) {
                    char cCharAt = strB.charAt(i7);
                    if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                        break;
                    }
                    i7++;
                } else if (strB.length() != 0 && Character.isJavaIdentifierStart(strB.codePointAt(0))) {
                    String strB2 = fVar.b();
                    Intrinsics.checkNotNullExpressionValue(strB2, "asString(...)");
                    return strB2;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        String strB3 = fVar.b();
        Intrinsics.checkNotNullExpressionValue(strB3, "asString(...)");
        sb2.append("`" + strB3);
        sb2.append('`');
        return sb2.toString();
    }

    public static final String K(List pathSegments) {
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        StringBuilder sb2 = new StringBuilder();
        Iterator it = pathSegments.iterator();
        while (it.hasNext()) {
            Ia.f fVar = (Ia.f) it.next();
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(J(fVar));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String L(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        Intrinsics.checkNotNullParameter(lowerRendered, "lowerRendered");
        Intrinsics.checkNotNullParameter(lowerPrefix, "lowerPrefix");
        Intrinsics.checkNotNullParameter(upperRendered, "upperRendered");
        Intrinsics.checkNotNullParameter(upperPrefix, "upperPrefix");
        Intrinsics.checkNotNullParameter(foldedPrefix, "foldedPrefix");
        if (!mb.u.g0(lowerRendered, lowerPrefix, false) || !mb.u.g0(upperRendered, upperPrefix, false)) {
            return null;
        }
        String strSubstring = lowerRendered.substring(lowerPrefix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = upperRendered.substring(upperPrefix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strM = AbstractC3879d.m(foldedPrefix, strSubstring);
        if (Intrinsics.areEqual(strSubstring, strSubstring2)) {
            return strM;
        }
        if (!N(strSubstring, strSubstring2)) {
            return null;
        }
        return strM + '!';
    }

    public static C0708d M(C0710f c0710f, int i7) {
        Intrinsics.checkNotNullParameter(c0710f, "<this>");
        boolean z3 = i7 > 0;
        Integer step = Integer.valueOf(i7);
        Intrinsics.checkNotNullParameter(step, "step");
        if (z3) {
            int i9 = c0710f.f9126a;
            if (c0710f.f9128c <= 0) {
                i7 = -i7;
            }
            return new C0708d(i9, c0710f.f9127b, i7);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + '.');
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean N(java.lang.String r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "lower"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "upper"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = ""
            java.lang.String r1 = "?"
            java.lang.String r0 = mb.u.a0(r4, r1, r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L4f
            r0 = 0
            boolean r1 = mb.u.H(r4, r1, r0)
            if (r1 == 0) goto L36
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            r2 = 63
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L4f
        L36:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "("
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = ")?"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L50
        L4f:
            r0 = 1
        L50:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: S3.b.N(java.lang.String, java.lang.String):boolean");
    }

    public static C0710f O(int i7, int i9) {
        if (i9 > Integer.MIN_VALUE) {
            return new C0710f(i7, i9 - 1, 1);
        }
        C0710f c0710f = C0710f.f9133d;
        return C0710f.f9133d;
    }

    public static String a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010c  */
    /* JADX WARN: Type inference failed for: r1v34, types: [J9.g, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final fa.InterfaceC3487g c(ea.j0 r6, boolean r7) {
        /*
            Method dump skipped, instruction units count: 565
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: S3.b.c(ea.j0, boolean):fa.g");
    }

    public static final void d(Sb.a aVar, Sb.b bVar, String str) {
        Logger logger = Sb.c.f7394i;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(bVar.f7388b);
        sb2.append(' ');
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        sb2.append(str2);
        sb2.append(": ");
        sb2.append(aVar.f7383a);
        logger.fine(sb2.toString());
    }

    public static final String e(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            String name = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }
        i iVarT = lb.k.T(C0994K.f11844a, type);
        StringBuilder sb2 = new StringBuilder();
        Intrinsics.checkNotNullParameter(iVarT, "<this>");
        Iterator it = iVarT.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        sb2.append(((Class) next).getName());
        int iL = lb.k.L(iVarT);
        Intrinsics.checkNotNullParameter("[]", "<this>");
        if (iL < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + iL + '.').toString());
        }
        String string = "";
        if (iL != 0) {
            int i7 = 1;
            if (iL != 1) {
                int length = "[]".length();
                if (length != 0) {
                    if (length != 1) {
                        StringBuilder sb3 = new StringBuilder("[]".length() * iL);
                        if (1 <= iL) {
                            while (true) {
                                sb3.append((CharSequence) "[]");
                                if (i7 == iL) {
                                    break;
                                }
                                i7++;
                            }
                        }
                        string = sb3.toString();
                        Intrinsics.checkNotNull(string);
                    } else {
                        char cCharAt = "[]".charAt(0);
                        char[] cArr = new char[iL];
                        for (int i9 = 0; i9 < iL; i9++) {
                            cArr[i9] = cCharAt;
                        }
                        string = new String(cArr);
                    }
                }
            } else {
                string = "[]".toString();
            }
        }
        sb2.append(string);
        return sb2.toString();
    }

    public static final void f(int i7, int i9, int i10, int i11, SpannableStringBuilder spannableStringBuilder) {
        int i12 = i9 + i7;
        spannableStringBuilder.setSpan(new UnderlineSpan(), i7, i12, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i11), i7, i12, 33);
        spannableStringBuilder.setSpan(new BackgroundColorSpan(i10), i7, i12, 33);
    }

    public static final void h(PageRefreshLayout refreshLayout, P3.g gVar) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        StateLayout stateLayout = refreshLayout.getStateLayout();
        if (stateLayout != null) {
            P3.f fVar = gVar != null ? gVar.f6318a : null;
            int i7 = fVar == null ? -1 : Q3.a.f6683a[fVar.ordinal()];
            if (i7 == 1) {
                StateLayout.j(stateLayout, gVar.f6319b, false, false, 6);
                return;
            }
            if (i7 == 2) {
                StateLayout.g(stateLayout);
            } else if (i7 == 3) {
                stateLayout.k(D3.f.f1415b, gVar.f6319b);
            } else {
                if (i7 != 4) {
                    return;
                }
                stateLayout.k(D3.f.f1416c, gVar.f6319b);
            }
        }
    }

    public static void i(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static long j(long j, long j9, long j10) {
        if (j9 <= j10) {
            return j < j9 ? j9 : j > j10 ? j10 : j;
        }
        StringBuilder sbR = AbstractC3879d.r(j10, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbR.append(j9);
        sbR.append('.');
        throw new IllegalArgumentException(sbR.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final fa.x k(ea.j0 r5, boolean r6, java.lang.reflect.Field r7) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: S3.b.k(ea.j0, boolean, java.lang.reflect.Field):fa.x");
    }

    public static final boolean l(j0 j0Var) {
        return !c0.e(j0Var.k().f().getType());
    }

    public static final Type m(InterfaceC0984A interfaceC0984A, boolean z3) {
        InterfaceC1000e classifier = interfaceC0984A.getClassifier();
        if (classifier instanceof InterfaceC0985B) {
            return new C0992I((InterfaceC0985B) classifier);
        }
        if (!(classifier instanceof InterfaceC0999d)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + interfaceC0984A);
        }
        InterfaceC0999d interfaceC0999d = (InterfaceC0999d) classifier;
        Class clsZ = z3 ? com.bumptech.glide.d.z(interfaceC0999d) : com.bumptech.glide.d.y(interfaceC0999d);
        List arguments = interfaceC0984A.getArguments();
        if (arguments.isEmpty()) {
            return clsZ;
        }
        if (!clsZ.isArray()) {
            return r(clsZ, arguments);
        }
        if (clsZ.getComponentType().isPrimitive()) {
            return clsZ;
        }
        C0987D c0987d = (C0987D) t.V0(arguments);
        if (c0987d == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + interfaceC0984A);
        }
        EnumC0988E enumC0988E = c0987d.f11827a;
        int i7 = enumC0988E == null ? -1 : AbstractC0993J.f11843a[enumC0988E.ordinal()];
        if (i7 == -1 || i7 == 1) {
            return clsZ;
        }
        if (i7 != 2 && i7 != 3) {
            throw new A0.f();
        }
        InterfaceC0984A interfaceC0984A2 = c0987d.f11828b;
        Intrinsics.checkNotNull(interfaceC0984A2);
        Type typeM = m(interfaceC0984A2, false);
        return typeM instanceof Class ? clsZ : new C0996a(typeM);
    }

    public static final int n(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        InterfaceC3855b interfaceC3855bD = abstractC0685y.getAnnotations().d(o.f32905q);
        if (interfaceC3855bD == null) {
            return 0;
        }
        Na.g gVar = (Na.g) F.y(interfaceC3855bD.a(), p.f32919e);
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((Na.k) gVar).f5978a).intValue();
    }

    public static boolean o(File file, Resources resources, int i7) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i7);
        } catch (Throwable th) {
            th = th;
            inputStreamOpenRawResource = null;
        }
        try {
            boolean zP = p(inputStreamOpenRawResource, file);
            i(inputStreamOpenRawResource);
            return zP;
        } catch (Throwable th2) {
            th = th2;
            i(inputStreamOpenRawResource);
            throw th;
        }
    }

    public static boolean p(InputStream inputStream, File file) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i7 = inputStream.read(bArr);
                        if (i7 == -1) {
                            i(fileOutputStream2);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            return true;
                        }
                        fileOutputStream2.write(bArr, 0, i7);
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    i(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    i(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e10) {
            e = e10;
        }
    }

    public static final B q(ha.i builtIns, InterfaceC3861h interfaceC3861h, AbstractC0685y abstractC0685y, List contextReceiverTypes, ArrayList parameterTypes, AbstractC0685y returnType, boolean z3) {
        InterfaceC3811f interfaceC3811fJ;
        InterfaceC3861h annotations = interfaceC3861h;
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        ArrayList arrayList = new ArrayList(contextReceiverTypes.size() + parameterTypes.size() + (abstractC0685y != null ? 1 : 0) + 1);
        List list = contextReceiverTypes;
        ArrayList arrayList2 = new ArrayList(q.k0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(com.bumptech.glide.e.c((AbstractC0685y) it.next()));
        }
        arrayList.addAll(arrayList2);
        m.b(arrayList, abstractC0685y != null ? com.bumptech.glide.e.c(abstractC0685y) : null);
        Iterator it2 = parameterTypes.iterator();
        int i7 = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            InterfaceC3861h c3862i = C3860g.f34179a;
            if (!zHasNext) {
                arrayList.add(com.bumptech.glide.e.c(returnType));
                int size = contextReceiverTypes.size() + parameterTypes.size() + (abstractC0685y == null ? 0 : 1);
                Intrinsics.checkNotNullParameter(builtIns, "builtIns");
                if (z3) {
                    interfaceC3811fJ = builtIns.v(size);
                } else {
                    builtIns.getClass();
                    Ia.f fVar = p.f32915a;
                    interfaceC3811fJ = builtIns.j("Function" + size);
                }
                Intrinsics.checkNotNull(interfaceC3811fJ);
                if (abstractC0685y != null) {
                    Intrinsics.checkNotNullParameter(annotations, "<this>");
                    Intrinsics.checkNotNullParameter(builtIns, "builtIns");
                    Ia.c cVar = o.f32904p;
                    if (!annotations.f(cVar)) {
                        F.x();
                        ArrayList annotations2 = t.P0(annotations, new C3863j(builtIns, cVar, x.f4883a));
                        Intrinsics.checkNotNullParameter(annotations2, "annotations");
                        annotations = annotations2.isEmpty() ? c3862i : new C3862i(annotations2, 0);
                    }
                }
                if (!contextReceiverTypes.isEmpty()) {
                    int size2 = contextReceiverTypes.size();
                    Intrinsics.checkNotNullParameter(annotations, "<this>");
                    Intrinsics.checkNotNullParameter(builtIns, "builtIns");
                    Ia.c cVar2 = o.f32905q;
                    if (!annotations.f(cVar2)) {
                        ArrayList annotations3 = t.P0(annotations, new C3863j(builtIns, cVar2, F.B(new j(p.f32919e, new Na.k(size2)))));
                        Intrinsics.checkNotNullParameter(annotations3, "annotations");
                        if (!annotations3.isEmpty()) {
                            c3862i = new C3862i(annotations3, 0);
                        }
                        annotations = c3862i;
                    }
                }
                return AbstractC0664c.t(AbstractC0664c.D(annotations), interfaceC3811fJ, arrayList);
            }
            Object next = it2.next();
            int i9 = i7 + 1;
            if (i7 < 0) {
                K9.p.j0();
                throw null;
            }
            arrayList.add(com.bumptech.glide.e.c((AbstractC0685y) next));
            i7 = i9;
        }
    }

    public static final C0991H r(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(q.k0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(y((C0987D) it.next()));
            }
            return new C0991H(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List list3 = list;
            ArrayList arrayList2 = new ArrayList(q.k0(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(y((C0987D) it2.next()));
            }
            return new C0991H(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        C0991H c0991hR = r(declaringClass, list.subList(length, list.size()));
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(q.k0(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(y((C0987D) it3.next()));
        }
        return new C0991H(cls, c0991hR, arrayList3);
    }

    public static final Ia.f s(AbstractC0685y abstractC0685y) {
        String str;
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        InterfaceC3855b interfaceC3855bD = abstractC0685y.getAnnotations().d(o.f32906r);
        if (interfaceC3855bD == null) {
            return null;
        }
        Object objU0 = t.U0(interfaceC3855bD.a().values());
        w wVar = objU0 instanceof w ? (w) objU0 : null;
        if (wVar != null && (str = (String) wVar.f5978a) != null) {
            if (!Ia.f.f(str)) {
                str = null;
            }
            if (str != null) {
                return Ia.f.e(str);
            }
        }
        return null;
    }

    public static final String t(long j) {
        String strG;
        if (j <= -999500000) {
            strG = Z1.a.g((j - ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        } else if (j <= -999500) {
            strG = Z1.a.g((j - ((long) 500000)) / ((long) TTVideoEngineInterface.PLAYER_TIME_BASE), " ms", new StringBuilder());
        } else if (j <= 0) {
            strG = Z1.a.g((j - ((long) 500)) / ((long) 1000), " µs", new StringBuilder());
        } else if (j < 999500) {
            strG = Z1.a.g((j + ((long) 500)) / ((long) 1000), " µs", new StringBuilder());
        } else if (j < 999500000) {
            strG = Z1.a.g((j + ((long) 500000)) / ((long) TTVideoEngineInterface.PLAYER_TIME_BASE), " ms", new StringBuilder());
        } else {
            strG = Z1.a.g((j + ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return N.m("%6s", "format(format, *args)", 1, new Object[]{strG});
    }

    public static final Object u(j0 j0Var) {
        Intrinsics.checkNotNullParameter(j0Var, "<this>");
        o0 o0VarK = j0Var.k();
        return AbstractC4550a.f(o0VarK.j, o0VarK.f());
    }

    public static final List v(AbstractC0685y abstractC0685y) {
        Intrinsics.checkNotNullParameter(abstractC0685y, "<this>");
        E(abstractC0685y);
        int iN = n(abstractC0685y);
        if (iN == 0) {
            return K9.w.f4882a;
        }
        List listSubList = abstractC0685y.b0().subList(0, iN);
        ArrayList arrayList = new ArrayList(q.k0(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((U) it.next()).b());
        }
        return arrayList;
    }

    public static final k w(InterfaceC3814i interfaceC3814i) {
        Intrinsics.checkNotNullParameter(interfaceC3814i, "<this>");
        if (!(interfaceC3814i instanceof InterfaceC3811f) || !ha.i.H(interfaceC3814i)) {
            return null;
        }
        Ia.e eVarH = Pa.e.h(interfaceC3814i);
        if (!eVarH.d() || eVarH.f4111a.isEmpty()) {
            return null;
        }
        ia.m mVar = ia.m.f33258c;
        Ia.c packageFqName = eVarH.g().e();
        Intrinsics.checkNotNullExpressionValue(packageFqName, "parent(...)");
        String className = eVarH.f().b();
        Intrinsics.checkNotNullExpressionValue(className, "asString(...)");
        mVar.getClass();
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(className, "className");
        ia.l lVarA = mVar.a(packageFqName, className);
        if (lVarA != null) {
            return lVarA.f33256a;
        }
        return null;
    }

    public static final Type x(InterfaceC0984A interfaceC0984A) {
        Type javaType;
        Intrinsics.checkNotNullParameter(interfaceC0984A, "<this>");
        return (!(interfaceC0984A instanceof KTypeBase) || (javaType = ((KTypeBase) interfaceC0984A).getJavaType()) == null) ? m(interfaceC0984A, false) : javaType;
    }

    public static final Type y(C0987D c0987d) {
        EnumC0988E enumC0988E = c0987d.f11827a;
        if (enumC0988E == null) {
            return C0995L.f11845c;
        }
        InterfaceC0984A interfaceC0984A = c0987d.f11828b;
        Intrinsics.checkNotNull(interfaceC0984A);
        int iOrdinal = enumC0988E.ordinal();
        if (iOrdinal == 0) {
            return m(interfaceC0984A, true);
        }
        if (iOrdinal == 1) {
            return new C0995L(null, m(interfaceC0984A, true));
        }
        if (iOrdinal == 2) {
            return new C0995L(m(interfaceC0984A, true), null);
        }
        throw new A0.f();
    }

    public static String z(String name, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        if (jSONObject.has(name)) {
            return jSONObject.getString(name);
        }
        return null;
    }

    public final void g(t8.f fVar) {
        switch (this.f7258a) {
            case 0:
                this.f7263f.invoke(fVar);
                break;
            default:
                this.f7263f.invoke(fVar);
                break;
        }
    }
}
