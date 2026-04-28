package android.support.v4.media.session;

import D.f;
import Gb.y;
import J9.j;
import K9.q;
import K9.t;
import Ka.i;
import Ka.m;
import La.e;
import M4.l;
import Ma.d;
import Pb.F;
import Pb.b0;
import Rb.h;
import Sa.k;
import Sa.n;
import Sa.o;
import Sb.c;
import W9.p;
import Za.AbstractC0685y;
import Za.C0683w;
import Za.C0686z;
import Za.G;
import Za.K;
import Za.U;
import Za.X;
import Za.f0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.C1135a;
import com.facebook.C2990f;
import com.facebook.EnumC2991g;
import com.facebook.internal.L;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import dc.C3337h;
import ha.C3634d;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import jb.g;
import k6.AbstractC3777b;
import ka.InterfaceC3811f;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import mb.u;
import ob.AbstractC4133C;
import ob.C4164t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libpag.PAGFile;
import org.libpag.PAGText;
import org.libpag.PAGView;
import tb.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f9203a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f9204b;

    public a() {
        new ConcurrentHashMap();
    }

    public static boolean D() {
        C1135a c1135a = C2990f.f19573f.F().f19577c;
        return (c1135a == null || new Date().after(c1135a.f19456a)) ? false : true;
    }

    public static final boolean G(InterfaceC3811f classDescriptor) {
        Intrinsics.checkNotNullParameter(C3634d.f32827a, "<this>");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (e.l(classDescriptor)) {
            LinkedHashSet linkedHashSet = C3634d.f32828b;
            Ia.b bVarF = Pa.e.f(classDescriptor);
            if (t.v0(linkedHashSet, bVarF != null ? bVarF.e() : null)) {
                return true;
            }
        }
        return false;
    }

    public static h J(File file, int i7, int i9, long j) {
        Xb.a aVar = Xb.a.f8578a;
        if (K("4.3.0") >= 0) {
            return new h(file, i7, i9, j, c.f7393h);
        }
        if (K("4.0.0") >= 0) {
            Rb.c cVar = h.f7103u;
            try {
                Class cls = Integer.TYPE;
                return (h) Rb.c.class.getDeclaredMethod("create", Xb.a.class, File.class, cls, cls, Long.TYPE).invoke(cVar, aVar, file, Integer.valueOf(i7), Integer.valueOf(i9), Long.valueOf(j));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            try {
                Class cls2 = Integer.TYPE;
                return (h) h.class.getDeclaredMethod("create", Xb.a.class, File.class, cls2, cls2, Long.TYPE).invoke(null, aVar, file, Integer.valueOf(i7), Integer.valueOf(i9), Long.valueOf(j));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        throw new RuntimeException("Please upgrade OkHttp to V3.12.0 or higher");
    }

    public static int K(String str) {
        String str2 = f9204b;
        if (str2 == null) {
            try {
                try {
                    byte[] bArr = Qb.c.f6778a;
                    String str3 = (String) Qb.c.class.getDeclaredField("userAgent").get(null);
                    f9204b = str3;
                    str2 = str3;
                } catch (Throwable th) {
                    th.printStackTrace();
                    str2 = "okhttp/x.x.x";
                    f9204b = "okhttp/x.x.x";
                }
            } catch (Throwable unused) {
                Class<?> cls = Class.forName("okhttp3.internal.Version");
                try {
                    String str4 = (String) cls.getDeclaredField("userAgent").get(null);
                    f9204b = str4;
                    str2 = str4;
                } catch (Exception unused2) {
                    str2 = (String) cls.getDeclaredMethod("userAgent", null).invoke(null, null);
                    f9204b = str2;
                }
            }
        }
        String[] strArrSplit = str2.split("/")[r0.length - 1].split("\\.");
        String[] strArrSplit2 = str.split("\\.");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        int iCompareTo = 0;
        for (int i7 = 0; i7 < iMin; i7++) {
            String str5 = strArrSplit[i7];
            String str6 = strArrSplit2[i7];
            int length = str5.length() - str6.length();
            iCompareTo = length == 0 ? str5.compareTo(str6) : length;
            if (iCompareTo != 0) {
                break;
            }
        }
        return iCompareTo != 0 ? iCompareTo : strArrSplit.length - strArrSplit2.length;
    }

    public static final void L(PAGView pagView, String str, boolean z3, int i7) {
        Intrinsics.checkNotNullParameter(pagView, "pagView");
        if (pagView.isPlaying() || TextUtils.isEmpty(str)) {
            return;
        }
        PAGFile pAGFileLoad = PAGFile.Load(pagView.getContext().getAssets(), str);
        ViewGroup.LayoutParams layoutParams = pagView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        int i9 = layoutParams.width;
        if (i9 > 0) {
            layoutParams.height = (int) (((double) i9) / (((double) pAGFileLoad.width()) / ((double) pAGFileLoad.height())));
        } else {
            layoutParams.width = (int) (((double) layoutParams.height) / (((double) pAGFileLoad.height()) / ((double) pAGFileLoad.width())));
        }
        if (!TextUtils.isEmpty(null)) {
            PAGText textData = pAGFileLoad.getTextData(0);
            Intrinsics.checkNotNullExpressionValue(textData, "getTextData(...)");
            textData.text = null;
            pAGFileLoad.replaceText(0, textData);
        }
        pagView.setLayoutParams(layoutParams);
        pagView.setComposition(pAGFileLoad);
        pagView.setRepeatCount(i7);
        if (z3) {
            pagView.play();
        }
    }

    public static Ub.h M(String str) throws IOException {
        if (K("4.0.0") >= 0) {
            return l.x(str);
        }
        try {
            return (Ub.h) Ub.h.class.getDeclaredMethod("parse", String.class).invoke(Ub.h.class, str);
        } catch (Exception e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public static final Object Q(x xVar, x xVar2, p pVar) throws Throwable {
        Object c4164t;
        Object objN;
        try {
            c4164t = !(pVar instanceof P9.a) ? fc.a.E(pVar, xVar2, xVar) : ((p) TypeIntrinsics.beforeCheckcastToFunctionOfArity(pVar, 2)).invoke(xVar2, xVar);
        } catch (Throwable th) {
            c4164t = new C4164t(false, th);
        }
        O9.a aVar = O9.a.f6161a;
        if (c4164t == aVar || (objN = xVar.N(c4164t)) == AbstractC4133C.f35563e) {
            return aVar;
        }
        if (objN instanceof C4164t) {
            throw ((C4164t) objN).f35658a;
        }
        return AbstractC4133C.F(objN);
    }

    public static i T(W9.l changeOptions) {
        Intrinsics.checkNotNullParameter(changeOptions, "changeOptions");
        m mVar = new m();
        changeOptions.invoke(mVar);
        mVar.f4960a = true;
        return new i(mVar);
    }

    public static X U(X x3) {
        Intrinsics.checkNotNullParameter(x3, "<this>");
        if (!(x3 instanceof C0683w)) {
            return new d(x3, true);
        }
        C0683w c0683w = (C0683w) x3;
        W[] other = c0683w.f9015b;
        U[] uArr = c0683w.f9016c;
        Intrinsics.checkNotNullParameter(uArr, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        int iMin = Math.min(uArr.length, other.length);
        ArrayList<j> arrayList = new ArrayList(iMin);
        for (int i7 = 0; i7 < iMin; i7++) {
            arrayList.add(new j(uArr[i7], other[i7]));
        }
        ArrayList arrayList2 = new ArrayList(q.k0(arrayList, 10));
        for (j jVar : arrayList) {
            arrayList2.add(m((U) jVar.f4471a, (W) jVar.f4472b));
        }
        return new C0683w(other, (U[]) arrayList2.toArray(new U[0]), true);
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static void c(v7.i iVar) {
        if (!iVar.f38339f) {
            throw new IllegalStateException("AdSession is not started");
        }
        e(iVar);
    }

    public static void e(v7.i iVar) {
        if (iVar.f38340g) {
            throw new IllegalStateException("AdSession is finished");
        }
    }

    public static b0 f(b0 b0Var) {
        C3337h c3337h = new C3337h();
        b0Var.source().t(c3337h);
        return b0.create(b0Var.contentType(), b0Var.contentLength(), c3337h);
    }

    public static float i(float f5, float f10, float f11) {
        return f5 < f10 ? f10 : f5 > f11 ? f11 : f5;
    }

    public static int j(int i7, int i9, int i10) {
        return i7 < i9 ? i9 : i7 > i10 ? i10 : i7;
    }

    public static void k(Closeable... closeableArr) {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                Qb.c.c(closeable);
            }
        }
    }

    public static o l(String debugName, Collection types) {
        Intrinsics.checkNotNullParameter(debugName, "message");
        Intrinsics.checkNotNullParameter(types, "types");
        Collection collection = types;
        ArrayList arrayList = new ArrayList(q.k0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC0685y) it.next()).v());
        }
        g scopes = AbstractC3777b.s(arrayList);
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        int i7 = scopes.f33519a;
        o aVar = i7 != 0 ? i7 != 1 ? new Sa.a(debugName, (o[]) scopes.toArray(new o[0])) : (o) scopes.get(0) : n.f7370b;
        return scopes.f33519a <= 1 ? aVar : new k(aVar);
    }

    public static final U m(U typeProjection, W w9) {
        if (w9 == null || typeProjection.a() == f0.f8984c) {
            return typeProjection;
        }
        if (w9.getVariance() != typeProjection.a()) {
            Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
            Ma.c cVar = new Ma.c(typeProjection);
            K.f8938b.getClass();
            return new G(new Ma.a(typeProjection, cVar, false, K.f8939c));
        }
        if (!typeProjection.c()) {
            return new G(typeProjection.b());
        }
        Ya.b NO_LOCKS = Ya.l.f8686e;
        Intrinsics.checkNotNullExpressionValue(NO_LOCKS, "NO_LOCKS");
        return new G(new C0686z(NO_LOCKS, new Ka.g(typeProjection, 1)));
    }

    public static C1135a p(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (jsonObject.getInt("version") > 1) {
            throw new com.facebook.p("Unknown AccessToken serialization format.");
        }
        String token = jsonObject.getString(BidResponsed.KEY_TOKEN);
        Date date = new Date(jsonObject.getLong("expires_at"));
        JSONArray permissionsArray = jsonObject.getJSONArray("permissions");
        JSONArray declinedPermissionsArray = jsonObject.getJSONArray("declined_permissions");
        JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("expired_permissions");
        Date date2 = new Date(jsonObject.getLong("last_refresh"));
        String string = jsonObject.getString("source");
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(SOURCE_KEY)");
        EnumC2991g enumC2991gValueOf = EnumC2991g.valueOf(string);
        String applicationId = jsonObject.getString("application_id");
        String userId = jsonObject.getString(TTVideoEngineInterface.PLAY_API_KEY_USERID);
        Date date3 = new Date(jsonObject.optLong("data_access_expiration_time", 0L));
        String strOptString = jsonObject.optString("graph_domain", null);
        Intrinsics.checkNotNullExpressionValue(token, "token");
        Intrinsics.checkNotNullExpressionValue(applicationId, "applicationId");
        Intrinsics.checkNotNullExpressionValue(userId, "userId");
        Intrinsics.checkNotNullExpressionValue(permissionsArray, "permissionsArray");
        ArrayList arrayListF = L.F(permissionsArray);
        Intrinsics.checkNotNullExpressionValue(declinedPermissionsArray, "declinedPermissionsArray");
        return new C1135a(token, applicationId, userId, arrayListF, L.F(declinedPermissionsArray), jSONArrayOptJSONArray == null ? new ArrayList() : L.F(jSONArrayOptJSONArray), enumC2991gValueOf, date, date2, date3, strOptString);
    }

    public static y s(F httpUrl, boolean z3) {
        y yVar;
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        if (z3) {
            String strJ0 = t.J0(httpUrl.c(), "/", null, null, null, 62);
            String strConcat = !u.R(strJ0) ? "/".concat(strJ0) : "";
            String strD = httpUrl.d();
            yVar = new y(httpUrl.f6417e, httpUrl.f6413a, httpUrl.f6416d, strConcat, strD == null ? "" : strD);
        } else {
            String strJ02 = t.J0(httpUrl.f6418f, "/", null, null, null, 62);
            String strConcat2 = !u.R(strJ02) ? "/".concat(strJ02) : "";
            String strG = httpUrl.g();
            yVar = new y(httpUrl.f6417e, httpUrl.f6413a, httpUrl.f6416d, strConcat2, strG == null ? "" : strG);
        }
        return yVar;
    }

    public static C1135a u() {
        return C2990f.f19573f.F().f19577c;
    }

    public abstract int A(View view);

    public abstract int B(CoordinatorLayout coordinatorLayout);

    public abstract int C();

    public abstract boolean E();

    public abstract boolean F(float f5);

    public abstract boolean H(View view);

    public abstract boolean I(float f5, float f10);

    public abstract void N(boolean z3);

    public abstract void O(boolean z3);

    public abstract boolean P(View view, float f5);

    public abstract void R(ViewGroup.MarginLayoutParams marginLayoutParams, int i7);

    public abstract void S(ViewGroup.MarginLayoutParams marginLayoutParams, int i7, int i9);

    public abstract String d();

    public abstract int g(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float h(int i7);

    public abstract Typeface n(Context context, f fVar, Resources resources, int i7);

    public abstract Typeface o(Context context, J.g[] gVarArr, int i7);

    public Typeface q(Context context, Resources resources, int i7, String str, int i9) {
        File fileB = S3.b.B(context);
        if (fileB == null) {
            return null;
        }
        try {
            if (S3.b.o(fileB, resources, i7)) {
                return Typeface.createFromFile(fileB.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileB.delete();
        }
    }

    public J.g r(J.g[] gVarArr, int i7) {
        int i9 = (i7 & 1) == 0 ? 400 : 700;
        boolean z3 = (i7 & 2) != 0;
        J.g gVar = null;
        int i10 = Integer.MAX_VALUE;
        for (J.g gVar2 : gVarArr) {
            int iAbs = (Math.abs(gVar2.f4179c - i9) * 2) + (gVar2.f4180d == z3 ? 0 : 1);
            if (gVar == null || i10 > iAbs) {
                gVar = gVar2;
                i10 = iAbs;
            }
        }
        return gVar;
    }

    public abstract int t(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int v();

    public abstract InputFilter[] w(InputFilter[] inputFilterArr);

    public abstract int x();

    public abstract int y();

    public abstract int z();
}
