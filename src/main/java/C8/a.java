package C8;

import A0.f;
import B.AbstractC0333j;
import B.AbstractC0334k;
import J4.i;
import J9.B;
import J9.g;
import J9.h;
import J9.m;
import J9.n;
import J9.w;
import K9.AbstractC0520d;
import K9.AbstractC0528l;
import S3.b;
import W9.l;
import aa.C0709e;
import aa.C0710f;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import ba.InterfaceC1010o;
import com.bumptech.glide.c;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IAppLogInstance;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.google.android.gms.ads.mediation.MediationAdConfiguration;
import com.mbridge.msdk.video.bt.component.e;
import ea.o0;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ka.InterfaceC3809d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import mb.j;
import mb.k;
import mb.u;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Class f993a;

    public static void A(PAGRequest pAGRequest, String str, MediationAdConfiguration mediationAdConfiguration) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String watermark = mediationAdConfiguration.getWatermark();
        if (TextUtils.isEmpty(watermark)) {
            return;
        }
        Map<String, Object> extraInfo = pAGRequest.getExtraInfo();
        if (extraInfo == null) {
            extraInfo = new HashMap<>();
        }
        extraInfo.put("admob_watermark", watermark);
        pAGRequest.setExtraInfo(extraInfo);
    }

    public static void B(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException(Z1.a.i(cls, "Unable to instantiate GlideModule implementation for "), reflectiveOperationException);
    }

    public static SpannableStringBuilder b(CharSequence charSequence, String text, C3.a aVar) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(text, "<this>");
        CharSequence charSequenceW = w(text, aVar, 0, text.length(), 33);
        if (charSequence instanceof SpannableStringBuilder) {
            SpannableStringBuilder spannableStringBuilderAppend = ((SpannableStringBuilder) charSequence).append(charSequenceW);
            Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(spannable)");
            return spannableStringBuilderAppend;
        }
        SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder(charSequence).append(charSequenceW);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend2, "SpannableStringBuilder(this).append(spannable)");
        return spannableStringBuilderAppend2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(int r9, android.graphics.Rect r10, android.graphics.Rect r11, android.graphics.Rect r12) {
        /*
            boolean r0 = d(r9, r10, r11)
            boolean r1 = d(r9, r10, r12)
            r2 = 0
            if (r1 != 0) goto L78
            if (r0 != 0) goto Lf
            goto L78
        Lf:
            java.lang.String r0 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1 = 130(0x82, float:1.82E-43)
            r3 = 33
            r4 = 66
            r5 = 17
            r6 = 1
            if (r9 == r5) goto L3d
            if (r9 == r3) goto L36
            if (r9 == r4) goto L2f
            if (r9 != r1) goto L29
            int r7 = r10.bottom
            int r8 = r12.top
            if (r7 > r8) goto L77
            goto L43
        L29:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r0)
            throw r9
        L2f:
            int r7 = r10.right
            int r8 = r12.left
            if (r7 > r8) goto L77
            goto L43
        L36:
            int r7 = r10.top
            int r8 = r12.bottom
            if (r7 < r8) goto L77
            goto L43
        L3d:
            int r7 = r10.left
            int r8 = r12.right
            if (r7 < r8) goto L77
        L43:
            if (r9 == r5) goto L77
            if (r9 != r4) goto L48
            goto L77
        L48:
            int r11 = m(r9, r10, r11)
            if (r9 == r5) goto L6a
            if (r9 == r3) goto L65
            if (r9 == r4) goto L60
            if (r9 != r1) goto L5a
            int r9 = r12.bottom
            int r10 = r10.bottom
        L58:
            int r9 = r9 - r10
            goto L6f
        L5a:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r0)
            throw r9
        L60:
            int r9 = r12.right
            int r10 = r10.right
            goto L58
        L65:
            int r9 = r10.top
            int r10 = r12.top
            goto L58
        L6a:
            int r9 = r10.left
            int r10 = r12.left
            goto L58
        L6f:
            int r9 = java.lang.Math.max(r6, r9)
            if (r11 >= r9) goto L76
            r2 = r6
        L76:
            return r2
        L77:
            return r6
        L78:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: C8.a.c(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    public static boolean d(int i7, Rect rect, Rect rect2) {
        if (i7 != 17) {
            if (i7 != 33) {
                if (i7 != 66) {
                    if (i7 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static int e(Context context, String str) {
        int iC;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) == -1) {
            return -1;
        }
        String strD = AbstractC0333j.d(str);
        if (strD != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int iMyUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                AppOpsManager appOpsManagerC = AbstractC0334k.c(context);
                iC = AbstractC0334k.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                if (iC == 0) {
                    iC = AbstractC0334k.a(appOpsManagerC, strD, iMyUid, AbstractC0334k.b(context));
                }
            } else {
                iC = AbstractC0333j.c((AppOpsManager) AbstractC0333j.a(context, AppOpsManager.class), strD, packageName);
            }
            if (iC != 0) {
                return -2;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static pa.C4226b g(java.lang.Class r14) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: C8.a.g(java.lang.Class):pa.b");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean h(o0 o0Var) {
        Intrinsics.checkNotNullParameter(o0Var, "<this>");
        if (o0Var instanceof InterfaceC1010o) {
            Field fieldI = i.i(o0Var);
            if (!(fieldI != null ? fieldI.isAccessible() : true)) {
                return false;
            }
            Intrinsics.checkNotNullParameter(o0Var, "<this>");
            Method methodJ = i.j(o0Var.getGetter());
            if (!(methodJ != null ? methodJ.isAccessible() : true)) {
                return false;
            }
            InterfaceC1010o interfaceC1010o = (InterfaceC1010o) o0Var;
            Intrinsics.checkNotNullParameter(interfaceC1010o, "<this>");
            Method methodJ2 = i.j(interfaceC1010o.getSetter());
            if (!(methodJ2 != null ? methodJ2.isAccessible() : true)) {
                return false;
            }
        } else {
            Field fieldI2 = i.i(o0Var);
            if (!(fieldI2 != null ? fieldI2.isAccessible() : true)) {
                return false;
            }
            Intrinsics.checkNotNullParameter(o0Var, "<this>");
            Method methodJ3 = i.j(o0Var.getGetter());
            if (!(methodJ3 != null ? methodJ3.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }

    public static boolean i() {
        Class cls;
        try {
            synchronized (a.class) {
                try {
                    if (f993a == null) {
                        IAppLogInstance iAppLogInstance = AppLog.f17258a;
                        f993a = AppLog.class;
                    }
                    cls = f993a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return cls != null;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean j(int i7, Rect rect, Rect rect2) {
        if (i7 == 17) {
            int i9 = rect.right;
            int i10 = rect2.right;
            return (i9 > i10 || rect.left >= i10) && rect.left > rect2.left;
        }
        if (i7 == 33) {
            int i11 = rect.bottom;
            int i12 = rect2.bottom;
            return (i11 > i12 || rect.top >= i12) && rect.top > rect2.top;
        }
        if (i7 == 66) {
            int i13 = rect.left;
            int i14 = rect2.left;
            return (i13 < i14 || rect.right <= i14) && rect.right < rect2.right;
        }
        if (i7 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i15 = rect.top;
        int i16 = rect2.top;
        return (i15 < i16 || rect.bottom <= i16) && rect.bottom < rect2.bottom;
    }

    public static g k(h mode, W9.a initializer) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        int iOrdinal = mode.ordinal();
        if (iOrdinal == 0) {
            return new n(initializer);
        }
        w wVar = w.f4493a;
        if (iOrdinal == 1) {
            Intrinsics.checkNotNullParameter(initializer, "initializer");
            m mVar = new m();
            mVar.f4476a = initializer;
            mVar.f4477b = wVar;
            return mVar;
        }
        if (iOrdinal != 2) {
            throw new f();
        }
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        B b8 = new B();
        b8.f4454a = initializer;
        b8.f4455b = wVar;
        return b8;
    }

    public static n l(W9.a initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return new n(initializer);
    }

    public static int m(int i7, Rect rect, Rect rect2) {
        int i9;
        int i10;
        if (i7 == 17) {
            i9 = rect.left;
            i10 = rect2.right;
        } else if (i7 == 33) {
            i9 = rect.top;
            i10 = rect2.bottom;
        } else if (i7 == 66) {
            i9 = rect2.left;
            i10 = rect.right;
        } else {
            if (i7 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i9 = rect2.top;
            i10 = rect.bottom;
        }
        return Math.max(0, i9 - i10);
    }

    public static Typeface n(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, android.support.v4.media.session.a.j(configuration.fontWeightAdjustment + typeface.getWeight(), 1, 1000), typeface.isItalic());
    }

    public static int o(int i7, Rect rect, Rect rect2) {
        if (i7 != 17) {
            if (i7 != 33) {
                if (i7 != 66) {
                    if (i7 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static void p(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static Pb.C0600h q(Pb.D r25) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: C8.a.q(Pb.D):Pb.h");
    }

    public static void r(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                throw new RuntimeException(e.g(cls.getDeclaredConstructor(null).newInstance(null), "Expected instanceof GlideModule, but found: "));
            } catch (IllegalAccessException e2) {
                B(cls, e2);
                throw null;
            } catch (InstantiationException e10) {
                B(cls, e10);
                throw null;
            } catch (NoSuchMethodException e11) {
                B(cls, e11);
                throw null;
            } catch (InvocationTargetException e12) {
                B(cls, e12);
                throw null;
            }
        } catch (ClassNotFoundException e13) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e13);
        }
    }

    public static Ia.f s(Ia.f fVar, String str, String str2, int i7) {
        char cCharAt;
        char cCharAt2;
        Object next;
        boolean z3 = (i7 & 4) != 0;
        if ((i7 & 8) != 0) {
            str2 = null;
        }
        if (!fVar.f4116b) {
            String strC = fVar.c();
            Intrinsics.checkNotNullExpressionValue(strC, "getIdentifier(...)");
            if (u.g0(strC, str, false) && strC.length() != str.length() && ('a' > (cCharAt = strC.charAt(str.length())) || cCharAt >= '{')) {
                if (str2 != null) {
                    StringBuilder sbB = AbstractC4428f.b(str2);
                    sbB.append(u.X(strC, str));
                    return Ia.f.e(sbB.toString());
                }
                if (!z3) {
                    return fVar;
                }
                String strX = u.X(strC, str);
                Intrinsics.checkNotNullParameter(strX, "<this>");
                if (strX.length() != 0 && c.q(0, strX)) {
                    if (strX.length() == 1 || !c.q(1, strX)) {
                        Intrinsics.checkNotNullParameter(strX, "<this>");
                        if (strX.length() != 0 && 'A' <= (cCharAt2 = strX.charAt(0)) && cCharAt2 < '[') {
                            char lowerCase = Character.toLowerCase(cCharAt2);
                            String strSubstring = strX.substring(1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            strX = lowerCase + strSubstring;
                        }
                    } else {
                        Intrinsics.checkNotNullParameter(strX, "<this>");
                        Iterator it = new C0710f(0, strX.length() - 1, 1).iterator();
                        while (true) {
                            if (!((C0709e) it).f9131c) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (!c.q(((Number) next).intValue(), strX)) {
                                break;
                            }
                        }
                        Integer num = (Integer) next;
                        if (num != null) {
                            int iIntValue = num.intValue() - 1;
                            StringBuilder sb2 = new StringBuilder();
                            String strSubstring2 = strX.substring(0, iIntValue);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            sb2.append(c.v(strSubstring2));
                            String strSubstring3 = strX.substring(iIntValue);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            sb2.append(strSubstring3);
                            strX = sb2.toString();
                        } else {
                            strX = c.v(strX);
                        }
                    }
                }
                if (Ia.f.f(strX)) {
                    return Ia.f.e(strX);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [W9.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.text.Spannable, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static CharSequence t(CharSequence charSequence, String literal, boolean z3, l replacement, int i7) {
        j regex;
        if ((i7 & 2) != 0) {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(literal, "oldValue");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        if (z3) {
            Intrinsics.checkNotNullParameter(literal, "literal");
            String pattern = Pattern.quote(literal);
            Intrinsics.checkNotNullExpressionValue(pattern, "quote(...)");
            k kVar = k.f34552a;
            k option = k.f34552a;
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Intrinsics.checkNotNullParameter(option, "option");
            Pattern patternCompile = Pattern.compile(pattern, 66);
            Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
            regex = new j(patternCompile);
        } else {
            Intrinsics.checkNotNullParameter(literal, "literal");
            String strQuote = Pattern.quote(literal);
            Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
            regex = new j(strQuote);
        }
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(regex, "regex");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        U9.h hVarA = regex.a(charSequence, 0);
        if (lb.k.L(hVarA) != 0) {
            charSequence = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableStringBuilder(charSequence);
            lb.h hVar = new lb.h(hVarA);
            int length = 0;
            while (hVar.hasNext()) {
                mb.f match = (mb.f) ((mb.e) hVar.next());
                Matcher matcher = match.f34542a;
                C0710f c0710fO = b.O(matcher.start(), matcher.end());
                ?? Invoke = replacement.invoke(match);
                if (Invoke != 0) {
                    if (Invoke instanceof List) {
                        for (Object obj : (List) Invoke) {
                            if (obj != null) {
                                w(charSequence, obj, c0710fO.f9126a, c0710fO.f9127b + 1, 33);
                            }
                        }
                    } else if (Invoke instanceof Object[]) {
                        for (Object obj2 : (Object[]) Invoke) {
                            if (obj2 != null) {
                                w(charSequence, obj2, c0710fO.f9126a, c0710fO.f9127b + 1, 33);
                            }
                        }
                    } else if (Invoke instanceof CharSequence) {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = Invoke;
                        Intrinsics.checkNotNullParameter(match, "match");
                        ((AbstractC0520d) match.a()).subList(1, ((AbstractC0520d) match.a()).b());
                        String strGroup = match.f34542a.group();
                        Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                        int length2 = strGroup.length();
                        boolean z7 = charSequence instanceof SpannableStringBuilder;
                        charSequence = charSequence;
                        if (!z7) {
                            charSequence = new SpannableStringBuilder(charSequence);
                        }
                        int i9 = c0710fO.f9126a + length;
                        ((SpannableStringBuilder) charSequence).replace(i9, i9 + length2, (CharSequence) objectRef.element);
                        length += ((CharSequence) objectRef.element).length() - length2;
                    } else {
                        w(charSequence, Invoke, c0710fO.f9126a, c0710fO.f9127b + 1, 33);
                    }
                }
            }
        }
        return charSequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.text.Spannable, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [W9.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static CharSequence u(String input, String literal, l replacement) {
        Intrinsics.checkNotNullParameter(input, "<this>");
        Intrinsics.checkNotNullParameter(literal, "oldValue");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        Intrinsics.checkNotNullParameter(literal, "literal");
        String strQuote = Pattern.quote(literal);
        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
        j regex = new j(strQuote);
        Intrinsics.checkNotNullParameter(input, "<this>");
        Intrinsics.checkNotNullParameter(regex, "regex");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        Intrinsics.checkNotNullParameter(input, "input");
        Matcher matcher = regex.f34551a.matcher(input);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        mb.f match = !matcher.find(0) ? null : new mb.f(matcher, input);
        if (match != null) {
            input = input instanceof Spannable ? (Spannable) input : new SpannableStringBuilder(input);
            Matcher matcher2 = match.f34542a;
            C0710f c0710fO = b.O(matcher2.start(), matcher2.end());
            ?? Invoke = replacement.invoke(match);
            if (Invoke != 0) {
                if (Invoke instanceof List) {
                    for (Object obj : (List) Invoke) {
                        if (obj != null) {
                            w(input, obj, c0710fO.f9126a, c0710fO.f9127b + 1, 33);
                        }
                    }
                } else if (Invoke instanceof Object[]) {
                    for (Object obj2 : (Object[]) Invoke) {
                        if (obj2 != null) {
                            w(input, obj2, c0710fO.f9126a, c0710fO.f9127b + 1, 33);
                        }
                    }
                } else if (Invoke instanceof CharSequence) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = Invoke;
                    Intrinsics.checkNotNullParameter(match, "match");
                    ((AbstractC0520d) match.a()).subList(1, ((AbstractC0520d) match.a()).b());
                    String strGroup = matcher2.group();
                    Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                    int length = strGroup.length();
                    boolean z3 = input instanceof SpannableStringBuilder;
                    input = input;
                    if (!z3) {
                        input = new SpannableStringBuilder(input);
                    }
                    int i7 = c0710fO.f9126a;
                    ((SpannableStringBuilder) input).replace(i7, length + i7, (CharSequence) objectRef.element);
                } else {
                    w(input, Invoke, c0710fO.f9126a, c0710fO.f9127b + 1, 33);
                }
            }
        }
        return input;
    }

    public static final CharSequence w(CharSequence charSequence, Object obj, int i7, int i9, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (obj == null) {
            return charSequence;
        }
        Spannable spannableStringBuilder = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableStringBuilder(charSequence);
        if (obj instanceof Object[]) {
            for (Object obj2 : (Object[]) obj) {
                if (obj2 != null) {
                    Object[] spans = spannableStringBuilder.getSpans(i7, i9, obj2.getClass());
                    Intrinsics.checkNotNullExpressionValue(spans, "str.getSpans(start, end, it::class.java)");
                    Object objW0 = AbstractC0528l.w0(0, spans);
                    if (objW0 == null) {
                        spannableStringBuilder.setSpan(obj2, i7, i9, i10);
                    } else if (spannableStringBuilder.getSpanStart(objW0) != i7 || spannableStringBuilder.getSpanEnd(objW0) != i9) {
                        spannableStringBuilder.removeSpan(objW0);
                        spannableStringBuilder.setSpan(obj2, i7, i9, i10);
                    }
                }
            }
        } else if (obj instanceof List) {
            for (Object obj3 : (Iterable) obj) {
                if (obj3 != null) {
                    Object[] spans2 = spannableStringBuilder.getSpans(i7, i9, obj3.getClass());
                    Intrinsics.checkNotNullExpressionValue(spans2, "str.getSpans(start, end, it::class.java)");
                    Object objW02 = AbstractC0528l.w0(0, spans2);
                    if (objW02 == null) {
                        spannableStringBuilder.setSpan(obj3, i7, i9, i10);
                    } else if (spannableStringBuilder.getSpanStart(objW02) != i7 || spannableStringBuilder.getSpanEnd(objW02) != i9) {
                        spannableStringBuilder.removeSpan(objW02);
                        spannableStringBuilder.setSpan(obj3, i7, i9, i10);
                    }
                }
            }
        } else {
            Object[] spans3 = spannableStringBuilder.getSpans(i7, i9, obj.getClass());
            Intrinsics.checkNotNullExpressionValue(spans3, "str.getSpans(start, end, what::class.java)");
            Object objW03 = AbstractC0528l.w0(0, spans3);
            if (objW03 == null) {
                spannableStringBuilder.setSpan(obj, i7, i9, i10);
            } else if (spannableStringBuilder.getSpanStart(objW03) != i7 || spannableStringBuilder.getSpanEnd(objW03) != i9) {
                spannableStringBuilder.removeSpan(objW03);
                spannableStringBuilder.setSpan(obj, i7, i9, i10);
            }
        }
        return spannableStringBuilder;
    }

    public static CharSequence x(CharSequence charSequence, Object obj) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return w(charSequence, obj, 0, charSequence.length(), 33);
    }

    public static void z(Drawable drawable, int i7) {
        F.a.g(drawable, i7);
    }

    public abstract void a(InterfaceC3809d interfaceC3809d);

    public abstract void f(InterfaceC3809d interfaceC3809d, InterfaceC3809d interfaceC3809d2);

    public void v(InterfaceC3809d member, Collection overridden) {
        Intrinsics.checkNotNullParameter(member, "member");
        Intrinsics.checkNotNullParameter(overridden, "overridden");
        member.l0(overridden);
    }
}
