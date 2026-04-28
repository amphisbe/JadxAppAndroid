package com.kwai.network.a;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.just.agentweb.DefaultWebClient;
import com.kwai.network.a.g3;
import com.kwai.network.a.rj;
import com.kwai.network.a.uj;
import com.kwai.network.a.v2;
import com.kwai.network.a.vi;
import com.ss.texturerender.TextureRenderKeys;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class u8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f23375a;

    public static float a(float f5) {
        return f5 <= 0.04045f ? f5 / 12.92f : (float) Math.pow((f5 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float b(float f5) {
        return f5 <= 0.0031308f ? f5 * 12.92f : (float) ((Math.pow(f5, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    @Nullable
    public static TextUtils.TruncateAt c(int i7) {
        if (i7 == 1) {
            return TextUtils.TruncateAt.START;
        }
        if (i7 == 2) {
            return TextUtils.TruncateAt.MIDDLE;
        }
        if (i7 != 3) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    public static void d(@Nullable bl blVar, String str) {
        if (blVar != null) {
            blVar.c("ADRenderLogger", str);
        } else {
            Log.w("ADRenderLogger", str);
        }
    }

    public static cf<PointF, PointF> e(JsonReader jsonReader, nc ncVar) throws IOException {
        jsonReader.beginObject();
        ue ueVarM54a = null;
        re reVarA = null;
        re reVarA2 = null;
        boolean z3 = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "k":
                    ueVarM54a = m54a(jsonReader, ncVar);
                    continue;
                    break;
                case "x":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        reVarA = a(jsonReader, ncVar, true);
                        break;
                    } else {
                        break;
                    }
                    break;
                case "y":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        reVarA2 = a(jsonReader, ncVar, true);
                        break;
                    } else {
                        break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    continue;
                    break;
            }
            jsonReader.skipValue();
            z3 = true;
        }
        jsonReader.endObject();
        if (z3) {
            ncVar.a("Lottie doesn't support expressions.");
        }
        return ueVarM54a != null ? ueVarM54a : new ye(reVarA, reVarA2);
    }

    public static float a(float f5, float f10, float f11) {
        return AbstractC3879d.e(f10, f5, f11, f5);
    }

    public static float b(JsonReader jsonReader) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        int i7 = ng.f22853a[jsonTokenPeek.ordinal()];
        if (i7 == 1) {
            return (float) jsonReader.nextDouble();
        }
        if (i7 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + jsonTokenPeek);
        }
        jsonReader.beginArray();
        float fNextDouble = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endArray();
        return fNextDouble;
    }

    public static String c(@Nullable List<? extends AbstractC3138e> list) {
        if (list == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<? extends AbstractC3138e> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray.toString();
    }

    public static void d(String str) {
        gc.f("ADBrowserLogger", str);
    }

    public static int a(float f5, int i7, int i9) {
        float f10 = ((i7 >> 24) & 255) / 255.0f;
        float f11 = ((i9 >> 24) & 255) / 255.0f;
        float fA = a(((i7 >> 16) & 255) / 255.0f);
        float fA2 = a(((i7 >> 8) & 255) / 255.0f);
        float fA3 = a((i7 & 255) / 255.0f);
        float fA4 = a(((i9 >> 16) & 255) / 255.0f);
        float fA5 = a(((i9 >> 8) & 255) / 255.0f);
        float fA6 = a((i9 & 255) / 255.0f);
        float fE = AbstractC3879d.e(f11, f10, f5, f10);
        float fE2 = AbstractC3879d.e(fA4, fA, f5, fA);
        float fE3 = AbstractC3879d.e(fA5, fA2, f5, fA2);
        float fE4 = AbstractC3879d.e(fA6, fA3, f5, fA3);
        float fB = b(fE2) * 255.0f;
        float fB2 = b(fE3) * 255.0f;
        return Math.round(b(fE4) * 255.0f) | (Math.round(fB) << 16) | (Math.round(fE * 255.0f) << 24) | (Math.round(fB2) << 8);
    }

    public static int b(int i7, int i9) {
        return Math.max(Math.min(i7, i9), 0);
    }

    public static void c(@Nullable bl blVar, String str) {
        if (blVar != null) {
            blVar.a("ADRenderLogger", str);
        } else {
            Log.i("ADRenderLogger", str);
        }
    }

    public static ve d(JsonReader jsonReader, nc ncVar) {
        return new ve(a(jsonReader, ncVar, xg.a(), qg.f23111a));
    }

    public static int a(int i7, int i9) {
        return Math.max(Math.min(i7, i9), 0);
    }

    public static int b(@NonNull Context context, float f5) {
        return f5 < 0.0f ? (int) f5 : a(context, f5);
    }

    public static final boolean c(String str) {
        if (str == null || str.length() <= 7) {
            return false;
        }
        String strSubstring = str.substring(0, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return mb.u.J(strSubstring, DefaultWebClient.HTTPS_SCHEME);
    }

    public static int a(int i7, int i9, int i10) {
        if (i7 != -1) {
            i10 = b(i7) ? Math.min(i7, i10) : Math.min(i9, i10);
        }
        return Math.max(i10, 0);
    }

    @Nullable
    public static mj b(wi wiVar, @NonNull Context context, @NonNull l2 l2Var) {
        if (l2Var.f22569f == null) {
            return null;
        }
        mj mjVar = new mj();
        mjVar.f22743d = a(wiVar, l2Var.f22569f.f21906c, hl.f22314a);
        mjVar.f22741b = a(context, l2Var.f22569f.f21904a);
        mjVar.f22742c = a(context, l2Var.f22569f.f21905b);
        mjVar.f22740a = a(context, l2Var.f22569f.f21907d);
        m2 m2Var = l2Var.f22565b;
        if (m2Var != null) {
            a(wiVar, context, mjVar.f22744e, m2Var);
        }
        return mjVar;
    }

    public static te c(JsonReader jsonReader, nc ncVar) {
        return new te(a(jsonReader, ncVar, 1.0f, mg.f22731a));
    }

    public static int a(Context context, float f5) {
        return (int) ((f5 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final Object b(Object obj, String str) {
        List listD0;
        if (str != null && (listD0 = mb.u.d0(str, new String[]{"."}, 0, 6)) != null) {
            if (listD0.isEmpty()) {
                listD0 = null;
            }
            if (listD0 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listD0) {
                    if (((String) obj2).length() > 0) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    obj = a(obj, (String) it.next());
                    if (obj == null) {
                        return null;
                    }
                }
                return obj;
            }
        }
        return null;
    }

    public static int a(JsonReader jsonReader) throws IOException {
        jsonReader.beginArray();
        int iNextDouble = (int) (jsonReader.nextDouble() * 255.0d);
        int iNextDouble2 = (int) (jsonReader.nextDouble() * 255.0d);
        int iNextDouble3 = (int) (jsonReader.nextDouble() * 255.0d);
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endArray();
        return Color.argb(255, iNextDouble, iNextDouble2, iNextDouble3);
    }

    public static List<PointF> b(JsonReader jsonReader, float f5) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            arrayList.add(a(jsonReader, f5));
            jsonReader.endArray();
        }
        jsonReader.endArray();
        return arrayList;
    }

    public static int a(@Nullable g3.a aVar) {
        if (aVar == null) {
            return 8388659;
        }
        int iE = hl.e(aVar.f22132a);
        int i7 = aVar.f22133b;
        if (i7 != 1 && i7 != 2 && i7 != 3) {
            i7 = 1;
        }
        int i9 = iE != 2 ? iE != 3 ? 8388611 : 8388613 : 1;
        return i7 != 2 ? i7 != 3 ? i9 | 48 : i9 | 80 : i9 | 16;
    }

    public static void b(@NonNull View view) {
        view.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
    }

    public static int a(@Nullable wi wiVar, String str, int i7) {
        if (wiVar != null && str != null && str.startsWith("$")) {
            zk zkVar = (zk) ((yk) wiVar).a(zk.class);
            String strA = zkVar != null ? a(zkVar, str) : "";
            if (!TextUtils.isEmpty(strA)) {
                str = strA;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                return Color.parseColor(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return i7;
    }

    public static /* synthetic */ void b(ViewGroup.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        layoutParams.height = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.setLayoutParams(layoutParams);
    }

    public static long a(int i7, int i9, @NonNull qj<?> qjVar) {
        bl blVarA = a(qjVar);
        fl flVar = (fl) ((yk) qjVar.f23119c.f23132h).a(fl.class);
        if (i9 != 1 || flVar == null) {
            return 0L;
        }
        qj<?> qjVarA = flVar.a(i7);
        if (qjVarA instanceof wj) {
            cl clVar = (cl) ((yk) ((wj) qjVarA).f23119c.f23132h).a(cl.class);
            if (clVar != null) {
                return clVar.g();
            }
            return 0L;
        }
        b(blVarA, "key = " + i7 + " key doesn't match the node type");
        return 0L;
    }

    public static /* synthetic */ void b(FrameLayout.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        layoutParams.topMargin = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.setLayoutParams(layoutParams);
    }

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static void b(@NonNull RelativeLayout.LayoutParams layoutParams) {
        layoutParams.removeRule(6);
        layoutParams.removeRule(8);
        layoutParams.removeRule(10);
        layoutParams.removeRule(12);
        layoutParams.removeRule(2);
        layoutParams.removeRule(3);
        layoutParams.removeRule(15);
        layoutParams.removeRule(13);
    }

    @NonNull
    public static ImageView.ScaleType a(int i7) {
        int iD = hl.d(i7);
        return iD != 1 ? iD != 2 ? iD != 3 ? iD != 4 ? iD != 5 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.CENTER : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_XY;
    }

    public static void b(@Nullable bl blVar, String str) {
        if (blVar != null) {
            blVar.b("ADRenderLogger", str);
        } else {
            Log.e("ADRenderLogger", str);
        }
    }

    @Nullable
    public static bl a(@Nullable qj<?> qjVar) {
        if (qjVar != null) {
            return (bl) ((yk) qjVar.f23119c.f23132h).a(bl.class);
        }
        return null;
    }

    public static void b(List<? extends yg<?>> list) {
        int i7;
        int size = list.size();
        int i9 = 0;
        while (true) {
            i7 = size - 1;
            if (i9 >= i7) {
                break;
            }
            yg<?> ygVar = list.get(i9);
            i9++;
            ygVar.f23845f = Float.valueOf(list.get(i9).f23844e);
        }
        yg<?> ygVar2 = list.get(i7);
        if (ygVar2.f23841b == 0) {
            list.remove(ygVar2);
        }
    }

    @Nullable
    public static ej a(@Nullable s2 s2Var) {
        if (s2Var == null) {
            return null;
        }
        ej ejVar = new ej();
        ejVar.f22027a = a(s2Var.f23228a);
        ejVar.f22029c = a(s2Var.f23230c);
        ejVar.f22028b = a(s2Var.f23229b);
        return ejVar;
    }

    public static boolean b() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    @Nullable
    public static jj a(@Nullable a3 a3Var) {
        int[] iArr;
        if (a3Var == null || (iArr = a3Var.f21710a) == null || iArr.length <= 0) {
            return null;
        }
        jj jjVar = new jj();
        jjVar.f22451a = iArr;
        return jjVar;
    }

    public static boolean b(int i7) {
        return i7 >= 0;
    }

    @Nullable
    public static rj.a a(@NonNull Context context, @NonNull wi wiVar, @NonNull rj.a aVar, @Nullable g2 g2Var) {
        String strA;
        int i7;
        if (g2Var == null) {
            return null;
        }
        if (g2Var.f22112a == null && g2Var.f22114c == null) {
            return null;
        }
        rj.a aVar2 = new rj.a();
        a(wiVar, context, aVar, aVar2, g2Var);
        t2 t2Var = g2Var.f22114c;
        boolean z3 = t2Var != null;
        yk ykVar = (yk) wiVar;
        zk zkVar = (zk) ykVar.a(zk.class);
        if (!z3 || TextUtils.isEmpty(t2Var.f23283a)) {
            strA = aVar.f23204f;
        } else {
            strA = t2Var.f23283a;
            if (zkVar != null) {
                strA = a(zkVar, strA);
            }
        }
        aVar2.f23204f = strA;
        aVar2.f23205g = (!z3 || TextUtils.isEmpty(t2Var.f23284b)) ? aVar.f23205g : zkVar != null ? a(zkVar, t2Var.f23284b) : t2Var.f23284b;
        aVar2.f23206h = (!z3 || (i7 = t2Var.f23285c) == 0) ? aVar.f23206h : a(i7);
        aVar2.f23207i = (!z3 || TextUtils.isEmpty(t2Var.f23288f)) ? aVar.f23207i : a(ykVar, t2Var.f23288f, 0);
        return aVar2;
    }

    public static final boolean b(String str) {
        if (str == null || str.length() <= 6) {
            return false;
        }
        String strSubstring = str.substring(0, 7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return mb.u.J(strSubstring, DefaultWebClient.HTTP_SCHEME);
    }

    public static sb a() {
        return new sb();
    }

    @Nullable
    public static Animator b(@NonNull vi viVar, long j) {
        final int i7 = 1;
        final int i9 = 0;
        AnimatorSet animatorSet = new AnimatorSet();
        final View viewD = viVar.d();
        vi.a aVarB = viVar.b();
        vi.a aVarC = viVar.c();
        if (viewD == null || aVarC == null) {
            gc.c("ADBrowserLogger", "ADShareViewAnimationBuilder view为空或showingViewInfo为空");
            return null;
        }
        final ViewGroup.LayoutParams layoutParams = viewD.getLayoutParams();
        nj njVarA = aVarB.a();
        nj njVarA2 = aVarC.a();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(njVarA.f22859a, njVarA2.f22859a);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.E
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i9) {
                    case 0:
                        u8.a(layoutParams, viewD, valueAnimator);
                        break;
                    default:
                        u8.b(layoutParams, viewD, valueAnimator);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(njVarA.f22860b, njVarA2.f22860b);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.E
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i7) {
                    case 0:
                        u8.a(layoutParams, viewD, valueAnimator);
                        break;
                    default:
                        u8.b(layoutParams, viewD, valueAnimator);
                        break;
                }
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(j);
        return animatorSet;
    }

    @Nullable
    public static uj.a a(@NonNull Context context, @NonNull wi wiVar, @NonNull nj njVar, @NonNull uj.a aVar, @Nullable g2 g2Var) {
        String strA;
        int i7;
        j2 j2Var;
        int i9;
        p2 p2Var;
        p2 p2Var2;
        j2 j2Var2;
        g3.a aVar2;
        u2 u2Var;
        p2 p2Var3;
        if (g2Var == null) {
            return null;
        }
        if (g2Var.f22112a == null && g2Var.f22113b == null) {
            return null;
        }
        uj.a aVar3 = new uj.a();
        a(wiVar, context, aVar, aVar3, g2Var);
        g3 g3Var = g2Var.f22113b;
        int i10 = 1;
        boolean z3 = g3Var != null;
        if (!z3 || TextUtils.isEmpty(g3Var.f22120a)) {
            strA = aVar.f23407h;
        } else {
            strA = g2Var.f22113b.f22120a;
            zk zkVar = (zk) ((yk) wiVar).a(zk.class);
            if (zkVar != null) {
                strA = a(zkVar, strA);
            }
        }
        aVar3.f23407h = strA;
        aVar3.f23406g = (!z3 || (p2Var3 = g3Var.f22121b) == null) ? aVar.f23406g : p2Var3.f22975a;
        aVar3.f23405f = (!z3 || TextUtils.isEmpty(g3Var.f22123d)) ? aVar.f23405f : a(wiVar, g3Var.f22123d, aVar.f23405f);
        aVar3.f23408i = (!z3 || (u2Var = g3Var.f22124e) == null) ? aVar.f23408i : u2Var.f23360a;
        aVar3.k = (!z3 || (aVar2 = g3Var.f22126g) == null) ? aVar.k : a(aVar2);
        aVar3.f23409l = (!z3 || (j2Var2 = g3Var.f22127h) == null) ? aVar.f23409l : j2Var2.f22407a;
        aVar3.f23411n = (!z3 || TextUtils.isEmpty(g3Var.f22122c)) ? aVar.f23411n : g3Var.f22122c;
        aVar3.f23412o = (!z3 || (p2Var2 = g3Var.k) == null) ? aVar.f23412o : a(context, p2Var2.f22975a);
        aVar3.f23413p = (!z3 || (p2Var = g3Var.f22131n) == null) ? aVar.f23413p : a(context, p2Var.f22975a);
        aVar3.f23414q = (!z3 || TextUtils.isEmpty(g3Var.f22129l)) ? aVar.f23414q : Integer.valueOf(a(wiVar, g3Var.f22129l, aVar.f23414q.intValue()));
        aVar3.f23415r = (!z3 || (i9 = g3Var.f22125f) == 0) ? aVar.f23415r : c(i9);
        aVar3.f23416s = (z3 && a(g3Var.f22130m)) ? a(context, wiVar, Arrays.asList(g3Var.f22130m)) : aVar.f23416s;
        aVar3.f23410m = (!z3 || (j2Var = g3Var.f22128i) == null) ? aVar.f23410m : j2Var.f22407a;
        if (!z3 || (i7 = g3Var.j) == 0) {
            aVar3.j = aVar.j;
        } else {
            if (i7 == 2) {
                i10 = 8;
            } else if (i7 == 3) {
                i10 = 16;
            }
            aVar3.j = i10;
        }
        return aVar3;
    }

    public static qe b(JsonReader jsonReader, nc ncVar) {
        return new qe(a(jsonReader, ncVar, 1.0f, hg.f22282a));
    }

    @Nullable
    public static vi a(int i7, @NonNull qj<?> qjVar) {
        fl flVar = (fl) ((yk) qjVar.f23119c.f23132h).a(fl.class);
        if (flVar != null) {
            return flVar.a(i7);
        }
        return null;
    }

    public static final Object a(Object obj, String str) {
        Field it;
        if (obj != null) {
            try {
                Field[] declaredFields = obj.getClass().getDeclaredFields();
                if (declaredFields == null) {
                    return null;
                }
                int length = declaredFields.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        it = null;
                        break;
                    }
                    it = declaredFields[i7];
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    it.setAccessible(true);
                    if (Intrinsics.areEqual(it.getName(), str)) {
                        break;
                    }
                    i7++;
                }
                if (it != null) {
                    return it.get(obj);
                }
                return null;
            } catch (Throwable th) {
                gc.c("findField", y6.u0.J(th));
                return null;
            }
        }
        return null;
    }

    public static String a(long j) {
        String strValueOf;
        String strValueOf2;
        long j9 = j / 60000;
        long j10 = (j - (60000 * j9)) / 1000;
        if (j9 < 10) {
            strValueOf = Z1.a.f(j9, "0");
        } else {
            strValueOf = String.valueOf(j9);
        }
        if (j10 < 10) {
            strValueOf2 = Z1.a.f(j10, "0");
        } else {
            strValueOf2 = String.valueOf(j10);
        }
        return AbstractC3879d.n(strValueOf, ":", strValueOf2);
    }

    public static String a(@Nullable AbstractC3138e abstractC3138e) {
        return abstractC3138e == null ? "" : abstractC3138e.toString();
    }

    public static String a(@Nullable zk zkVar, String str) {
        int i7;
        StringBuilder sb2 = new StringBuilder();
        if (str != null && str.trim().length() > 0) {
            int length = str.length();
            int i9 = 0;
            int i10 = 0;
            boolean z3 = false;
            while (i9 < length) {
                if (str.charAt(i9) == '$' && (i7 = i9 + 1) < length && str.charAt(i7) == '{') {
                    sb2.append((CharSequence) str, i10, i9);
                    z3 = true;
                    i10 = i9;
                    i9 += 2;
                } else if (str.charAt(i9) == '}' && z3) {
                    if (i9 - i10 > 2) {
                        String strTrim = str.substring(i10 + 2, i9).trim();
                        if (zkVar != null) {
                            strTrim = zkVar.a(strTrim);
                        }
                        if (TextUtils.isEmpty(strTrim)) {
                            strTrim = "";
                        }
                        sb2.append(strTrim);
                    }
                    i10 = i9 + 1;
                    z3 = false;
                    i9 = i10;
                } else {
                    i9++;
                }
            }
            if (i10 < length) {
                sb2.append((CharSequence) str, i10, length);
            }
        }
        return sb2.toString();
    }

    @Nullable
    public static List a(@NonNull Context context, @NonNull wi wiVar, @Nullable List list) {
        if (!a((List<?>) list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        zk zkVar = (zk) ((yk) wiVar).a(zk.class);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g3.b bVar = (g3.b) it.next();
            boolean zIsEmpty = TextUtils.isEmpty(bVar.f22135a);
            boolean z3 = bVar.f22136b != null;
            if (!zIsEmpty && z3) {
                kj kjVar = new kj();
                kjVar.f22538b = bVar.f22136b;
                String strA = bVar.f22135a;
                if (zkVar != null) {
                    strA = a(zkVar, strA);
                }
                kjVar.f22539c = strA;
                s2 s2Var = bVar.f22137c;
                kjVar.f22537a = s2Var != null ? a(s2Var) : null;
                kjVar.f22540d = hl.c(bVar.f22138d);
                arrayList.add(kjVar);
            }
        }
        return arrayList;
    }

    public static <T> List<yg<T>> a(JsonReader jsonReader, nc ncVar, float f5, tg<T> tgVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            ncVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (!strNextName.equals("k")) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(og.a(jsonReader, ncVar, f5, tgVar, false));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(og.a(jsonReader, ncVar, f5, tgVar, true));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(og.a(jsonReader, ncVar, f5, tgVar, false));
            }
        }
        jsonReader.endObject();
        b(arrayList);
        return arrayList;
    }

    public static /* synthetic */ void a(int i7, RelativeLayout.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        if (i7 == 1) {
            layoutParams.setMarginStart(iIntValue);
        } else if (i7 == 2) {
            layoutParams.topMargin = iIntValue;
        } else if (i7 == 3) {
            layoutParams.setMarginEnd(iIntValue);
        } else if (i7 == 4) {
            layoutParams.bottomMargin = iIntValue;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void a(@NonNull Context context, @NonNull cj cjVar, @Nullable v2.a aVar) {
        if (aVar != null) {
            cjVar.f21889a = a(context, aVar.f23464c);
            cjVar.f21892d = a(context, aVar.f23465d);
            cjVar.f21891c = a(context, aVar.f23462a);
            cjVar.f21890b = a(context, aVar.f23463b);
        }
    }

    public static void a(@Nullable View view) {
        if (view != null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public static void a(@Nullable View view, int i7, int i9) {
        if (view != null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(i7, i9));
        }
    }

    public static void a(@Nullable View view, int i7, int i9, int i10, int i11) {
        if (view == null || view.getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = i10;
            marginLayoutParams.bottomMargin = i11;
            marginLayoutParams.setMarginStart(i7);
            marginLayoutParams.setMarginEnd(i9);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static void a(@Nullable View view, @NonNull cj cjVar) {
        if (view != null) {
            view.setPaddingRelative(cjVar.f21891c, cjVar.f21889a, cjVar.f21890b, cjVar.f21892d);
        }
    }

    public static /* synthetic */ void a(ViewGroup.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        layoutParams.width = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ void a(FrameLayout.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        layoutParams.setMarginStart((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
        view.setLayoutParams(layoutParams);
    }

    public static void a(@NonNull RelativeLayout.LayoutParams layoutParams) {
        layoutParams.removeRule(7);
        layoutParams.removeRule(19);
        layoutParams.removeRule(20);
        layoutParams.removeRule(21);
        layoutParams.removeRule(16);
        layoutParams.removeRule(17);
        layoutParams.removeRule(14);
        layoutParams.removeRule(13);
    }

    public static void a(@Nullable bl blVar, String str) {
        if (blVar != null) {
            blVar.d("ADRenderLogger", str);
        } else {
            Log.d("ADRenderLogger", str);
        }
    }

    public static void a(@Nullable bl blVar, String str, Throwable th) {
        if (blVar != null) {
            blVar.a("ADRenderLogger", str, th);
        } else {
            Log.e("ADRenderLogger", str, th);
        }
    }

    public static /* synthetic */ void a(k0 k0Var, ViewGroup.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        if (k0Var.f22468a == 4) {
            layoutParams.width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        } else {
            layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        }
        view.setLayoutParams(layoutParams);
    }

    public static void a(me meVar, int i7, List<me> list, me meVar2, id idVar) {
        if (meVar.a(idVar.getName(), i7)) {
            list.add(meVar2.a(idVar.getName()).a(idVar));
        }
    }

    public static void a(@Nullable qj<?> qjVar, long j) {
        gl glVar;
        if (qjVar == null || (glVar = (gl) ((yk) qjVar.f23119c.f23132h).a(gl.class)) == null) {
            return;
        }
        glVar.a(j);
    }

    public static void a(@NonNull qj<?> qjVar, @NonNull ViewGroup viewGroup, @Nullable View view) {
        bl blVarA = a(qjVar);
        if (view != null) {
            if (view.getParent() != null) {
                b(blVarA, view.getClass().getName().concat("  view already has parent"));
                if (!(view.getParent() instanceof ViewGroup)) {
                    b(blVarA, view.getClass().getName().concat("  parent is not view group"));
                    return;
                }
                ((ViewGroup) view.getParent()).removeView(view);
            }
            viewGroup.addView(view);
        }
    }

    public static void a(@Nullable wi wiVar, @NonNull Context context, @NonNull aj ajVar, @NonNull aj ajVar2, @Nullable g2 g2Var) {
        p2 p2Var;
        boolean z3 = (g2Var == null || g2Var.f22112a == null) ? false : true;
        ajVar2.f21748b = (!z3 || (p2Var = g2Var.f22112a.f22570g) == null) ? ajVar.f21748b : p2Var.f22975a;
        Drawable drawableA = z3 ? a(wiVar, context, g2Var.f22112a) : null;
        mj mjVarB = z3 ? b(wiVar, context, g2Var.f22112a) : null;
        m2 m2Var = z3 ? g2Var.f22112a.f22565b : null;
        if (drawableA == null) {
            drawableA = ajVar.f21750d;
        }
        ajVar2.f21750d = drawableA;
        if (mjVarB == null) {
            mjVarB = ajVar.f21749c;
        }
        ajVar2.f21749c = mjVarB;
        bj bjVar = new bj();
        ajVar2.f21747a = bjVar;
        if (m2Var == null) {
            ajVar2.f21747a = ajVar.f21747a;
        } else {
            a(wiVar, context, bjVar, m2Var);
        }
    }

    public static void a(wi wiVar, @NonNull Context context, @NonNull bj bjVar, @Nullable m2 m2Var) {
        if (m2Var != null) {
            boolean zB = b();
            int iA = a(context, m2Var.f22681c);
            int iA2 = a(context, m2Var.f22679a);
            int iA3 = a(context, m2Var.f22682d);
            int iA4 = a(context, m2Var.f22680b);
            bjVar.f21835a = zB ? iA2 : iA;
            if (!zB) {
                iA = iA2;
            }
            bjVar.f21836b = iA;
            bjVar.f21837c = zB ? iA4 : iA3;
            if (!zB) {
                iA3 = iA4;
            }
            bjVar.f21838d = iA3;
        }
    }

    public static void a(String str) {
        gc.a("ADBrowserLogger", str);
    }

    public static void a(Throwable th, String str) {
        try {
            qp.a(th);
            gc.a("SDKInitHelper", "onInitError revert errorMag:" + str);
        } catch (Exception e2) {
            gc.a("SDKInitHelper", "onInitError revert exception=" + e2 + "e = " + th + " errorMag = " + str);
        }
    }

    public static final void a(JSONObject addAll, JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(addAll, "$this$addAll");
        if (jSONObject == null || (itKeys = jSONObject.keys()) == null) {
            return;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            addAll.put(next, jSONObject.get(next));
        }
    }

    public static boolean a(InputStream inputStream, OutputStream outputStream, ja jaVar, int i7) throws IOException {
        int iAvailable = inputStream.available();
        if (iAvailable <= 0) {
            iAvailable = 512000;
        }
        byte[] bArr = new byte[i7];
        if (a(jaVar, 0, iAvailable)) {
            return false;
        }
        int i9 = 0;
        do {
            int i10 = inputStream.read(bArr, 0, i7);
            if (i10 == -1) {
                outputStream.flush();
                return true;
            }
            outputStream.write(bArr, 0, i10);
            i9 += i10;
        } while (!a(jaVar, i9, iAvailable));
        return false;
    }

    public static boolean a(List<?> list) {
        return list != null && list.size() > 0;
    }

    public static boolean a(Map<?, ?> map) {
        return (map == null || map.isEmpty()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(boolean r4, float r5, float r6, int r7, int r8) {
        /*
            r0 = 0
            r1 = 1
            r2 = 3
            r3 = 2
            switch(r8) {
                case 1: goto L55;
                case 2: goto L46;
                case 3: goto L37;
                case 4: goto L28;
                case 5: goto L19;
                case 6: goto L9;
                default: goto L7;
            }
        L7:
            goto L67
        L9:
            if (r7 == r3) goto L13
            if (r7 != r2) goto Le
            goto L13
        Le:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 < 0) goto L5f
            goto L5e
        L13:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 < 0) goto L66
            goto L65
        L19:
            if (r7 == r3) goto L23
            if (r7 != r2) goto L1e
            goto L23
        L1e:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 > 0) goto L5f
            goto L5e
        L23:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 > 0) goto L66
            goto L65
        L28:
            if (r7 == r3) goto L32
            if (r7 != r2) goto L2d
            goto L32
        L2d:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L5f
            goto L5e
        L32:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L66
            goto L65
        L37:
            if (r7 == r3) goto L41
            if (r7 != r2) goto L3c
            goto L41
        L3c:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 >= 0) goto L5f
            goto L5e
        L41:
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 >= 0) goto L66
            goto L65
        L46:
            if (r7 == r3) goto L50
            if (r7 != r2) goto L4b
            goto L50
        L4b:
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 == 0) goto L5f
            goto L5e
        L50:
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 == 0) goto L66
            goto L65
        L55:
            if (r7 == r3) goto L61
            if (r7 != r2) goto L5a
            goto L61
        L5a:
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L5f
        L5e:
            r0 = r1
        L5f:
            r4 = r4 | r0
            goto L67
        L61:
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L66
        L65:
            r0 = r1
        L66:
            r4 = r4 & r0
        L67:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.u8.a(boolean, float, float, int, int):boolean");
    }

    public static boolean a(@NonNull float[] fArr, @NonNull n2 n2Var) {
        float f5 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[2];
        int i7 = n2Var.f22784b;
        boolean zA = i7 != 1;
        for (o2 o2Var : n2Var.f22783a) {
            int i9 = o2Var.f22888a;
            if (i9 == 1) {
                zA = a(zA, o2Var.f22889b, f5, i7, o2Var.f22890c);
            } else if (i9 == 2) {
                zA = a(zA, o2Var.f22889b, f10, i7, o2Var.f22890c);
            } else if (i9 == 3) {
                zA = a(zA, o2Var.f22889b, f11, i7, o2Var.f22890c);
            }
        }
        return i7 == 3 ? !zA : zA;
    }

    public static <T> boolean a(T[] tArr) {
        return tArr != null && tArr.length > 0;
    }

    @Nullable
    public static ValueAnimator a(@NonNull final View view, @NonNull final RelativeLayout.LayoutParams layoutParams, final int i7, int i9, long j) {
        int marginStart;
        if (i7 == 1) {
            marginStart = layoutParams.getMarginStart();
        } else if (i7 == 2) {
            marginStart = layoutParams.topMargin;
        } else if (i7 == 3) {
            marginStart = layoutParams.getMarginEnd();
        } else {
            if (i7 != 4) {
                gc.c("ADBrowserLogger", "ADMarginValueAnimationBuilder 不支持 marginType: " + i7);
                return null;
            }
            marginStart = layoutParams.bottomMargin;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(marginStart, i9);
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.D
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                u8.a(i7, layoutParams, view, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    @SuppressLint({"SwitchIntDef"})
    public static RelativeLayout.LayoutParams a(@NonNull Context context, @NonNull RelativeLayout.LayoutParams layoutParams, @NonNull n1 n1Var) {
        int i7 = n1Var.f22781d;
        if (i7 != 0) {
            if (i7 == 1) {
                layoutParams.setMarginStart(a(context, n1Var.f22780c));
            } else if (i7 == 2) {
                layoutParams.topMargin = a(context, n1Var.f22780c);
            } else if (i7 == 3) {
                layoutParams.setMarginEnd(a(context, n1Var.f22780c));
            } else if (i7 != 4) {
                gc.c("ADBrowserLogger", "RelativeLayoutParamBuilder buildLayoutMargin 提供了不支持的边 sourceEdge：" + n1Var.f22781d);
            } else {
                layoutParams.bottomMargin = a(context, n1Var.f22780c);
            }
        }
        return layoutParams;
    }

    @SuppressLint({"SwitchIntDef"})
    public static RelativeLayout.LayoutParams a(@NonNull RelativeLayout.LayoutParams layoutParams, @NonNull n1 n1Var, int i7) {
        int i9;
        int i10;
        int i11 = n1Var.f22781d;
        if (i11 != 0) {
            int i12 = 3;
            if (i11 != 1) {
                int i13 = 2;
                if (i11 == 2) {
                    b(layoutParams);
                    int i14 = n1Var.f22782e;
                    if (i14 == 2) {
                        if (i7 != -6661) {
                            i12 = 6;
                            layoutParams.addRule(i12, i7);
                        }
                        layoutParams.addRule(10, -1);
                    } else if (i14 != 4) {
                        gc.c("ADBrowserLogger", "Relation 发生了冲突，source的top匹配了target非纵向的边 targetEdge:" + n1Var.f22782e);
                    } else {
                        if (i7 == -6661) {
                            gc.c("ADBrowserLogger", "Relation 发生了冲突，source的top要求与canvas的bottom齐平，不支持，已兼容top-top");
                        }
                        if (i7 == -6661) {
                            layoutParams.addRule(10, -1);
                        } else {
                            layoutParams.addRule(i12, i7);
                        }
                    }
                } else if (i11 == 3) {
                    a(layoutParams);
                    int i15 = n1Var.f22782e;
                    if (i15 == 1) {
                        if (i7 == -6661) {
                            gc.c("ADBrowserLogger", "Relation 发生了冲突，source的end要求与canvas的start齐平，不支持，已兼容end-end");
                        }
                        if (i7 != -6661) {
                            i10 = 16;
                            layoutParams.addRule(i10, i7);
                        }
                        layoutParams.addRule(21, -1);
                    } else if (i15 != 3) {
                        gc.c("ADBrowserLogger", "Relation 发生了冲突，source的end匹配了target非横向的边 targetEdge:" + n1Var.f22782e);
                    } else {
                        if (i7 != -6661) {
                            i10 = 19;
                            layoutParams.addRule(i10, i7);
                        }
                        layoutParams.addRule(21, -1);
                    }
                } else if (i11 != 4) {
                    gc.c("ADBrowserLogger", "RelativeLayoutParamBuilder buildLayoutParam 提供了不支持的边 sourceEdge：" + n1Var.f22781d);
                } else {
                    b(layoutParams);
                    int i16 = n1Var.f22782e;
                    if (i16 == 2) {
                        if (i7 == -6661) {
                            gc.c("ADBrowserLogger", "Relation 发生了冲突，source的bottom要求与canvas的top齐平，不支持，已兼容bottom-bottom");
                        }
                        if (i7 == -6661) {
                            layoutParams.addRule(12, -1);
                        } else {
                            layoutParams.addRule(i13, i7);
                        }
                    } else if (i16 != 4) {
                        gc.c("ADBrowserLogger", "Relation 发生了冲突，source的bottom匹配了target非纵向的边 targetEdge:" + n1Var.f22782e);
                    } else {
                        if (i7 != -6661) {
                            i13 = 8;
                            layoutParams.addRule(i13, i7);
                        }
                        layoutParams.addRule(12, -1);
                    }
                }
            } else {
                a(layoutParams);
                int i17 = n1Var.f22782e;
                if (i17 == 1) {
                    if (i7 != -6661) {
                        i9 = 18;
                        layoutParams.addRule(i9, i7);
                    }
                    layoutParams.addRule(20, -1);
                } else if (i17 != 3) {
                    gc.c("ADBrowserLogger", "Relation 发生了冲突，source的start匹配了target非横向的边 targetEdge:" + n1Var.f22782e);
                } else {
                    if (i7 == -6661) {
                        gc.c("ADBrowserLogger", "Relation 发生了冲突，source的start要求与canvas的end齐平，不支持，已兼容start-start");
                    }
                    if (i7 != -6661) {
                        i9 = 17;
                        layoutParams.addRule(i9, i7);
                    }
                    layoutParams.addRule(20, -1);
                }
            }
        }
        return layoutParams;
    }

    public static void a(int i7, @NonNull View view, @Nullable xh xhVar, @NonNull k0 k0Var, AnimatorSet animatorSet, String str, float[] fArr) {
        gc.a("ADBrowserLogger", "ADViewPropertyAnimationBuilder 执行的是单属性动画 viewProperty：" + str);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, str, fArr);
        objectAnimatorOfFloat.setDuration(k0Var.f22469b);
        int i9 = k0Var.f22470c;
        if (i9 == -1) {
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(1);
        } else if (i9 > 1) {
            objectAnimatorOfFloat.setRepeatCount(i9);
        }
        objectAnimatorOfFloat.addListener(new sm(xhVar, fArr, str, i7));
        animatorSet.playTogether(objectAnimatorOfFloat);
    }

    @Nullable
    public static Animator a(@NonNull vi viVar, long j) {
        final int i7 = 1;
        final int i9 = 0;
        AnimatorSet animatorSet = new AnimatorSet();
        final View viewD = viVar.d();
        vi.a aVarB = viVar.b();
        vi.a aVarC = viVar.c();
        if (viewD == null || aVarC == null) {
            gc.c("ADBrowserLogger", "ADShareViewAnimationBuilder view为空或showingViewInfo为空");
            return null;
        }
        if (!(viewD.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            gc.c("ADBrowserLogger", "ADShareViewAnimationBuilder view的LayoutParams不是FrameLayout.LayoutParams");
            return null;
        }
        final FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewD.getLayoutParams();
        Rect rectC = aVarB.c();
        Rect rectC2 = aVarC.c();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(rectC.left, rectC2.left);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.F
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i9) {
                    case 0:
                        u8.a(layoutParams, viewD, valueAnimator);
                        break;
                    default:
                        u8.b(layoutParams, viewD, valueAnimator);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(rectC.top, rectC2.top);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.F
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i7) {
                    case 0:
                        u8.a(layoutParams, viewD, valueAnimator);
                        break;
                    default:
                        u8.b(layoutParams, viewD, valueAnimator);
                        break;
                }
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(j);
        return animatorSet;
    }

    public static boolean a(@NonNull final View view, @NonNull final k0 k0Var, AnimatorSet animatorSet, float[] fArr) {
        gc.a("ADBrowserLogger", "ADViewPropertyAnimationBuilder 执行的是宽高改变的动画");
        if (fArr.length != 2) {
            gc.c("ADBrowserLogger", "ADObjectAnimationBuilder 动画配置错误 value.length!=2 adAnimationModel：" + k0Var.toString());
            return true;
        }
        final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gc.c("ADBrowserLogger", "ADObjectAnimationBuilder view.getLayoutParams()为空");
            return true;
        }
        int[] iArr = new int[2];
        for (int i7 = 0; i7 < fArr.length; i7++) {
            if (fArr[i7] == -1.0f) {
                iArr[i7] = k0Var.f22468a == 4 ? view.getMeasuredWidth() : view.getMeasuredHeight();
            } else {
                iArr[i7] = a(view.getContext(), fArr[i7]);
            }
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        valueAnimatorOfInt.setDuration(k0Var.f22469b);
        int i9 = k0Var.f22470c;
        if (i9 == -1) {
            valueAnimatorOfInt.setRepeatCount(-1);
            valueAnimatorOfInt.setRepeatMode(1);
        } else if (i9 > 1) {
            valueAnimatorOfInt.setRepeatCount(i9);
        }
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwai.network.a.G
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                u8.a(k0Var, layoutParams, view, valueAnimator);
            }
        });
        animatorSet.playTogether(valueAnimatorOfInt);
        return false;
    }

    @Nullable
    public static Drawable a(wi wiVar, @NonNull Context context, @Nullable l2 l2Var) {
        GradientDrawable.Orientation orientation;
        int i7 = 0;
        if (l2Var == null || l2Var.f22564a == 0) {
            return null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        m2 m2Var = l2Var.f22565b;
        if (m2Var != null) {
            boolean zB = b();
            int iA = a(context, m2Var.f22681c);
            int iA2 = a(context, m2Var.f22679a);
            int iA3 = a(context, m2Var.f22682d);
            int iA4 = a(context, m2Var.f22680b);
            int i9 = zB ? iA2 : iA;
            if (!zB) {
                iA = iA2;
            }
            int i10 = zB ? iA4 : iA3;
            if (!zB) {
                iA3 = iA4;
            }
            float f5 = iA;
            float f10 = i9;
            float f11 = i10;
            float f12 = iA3;
            gradientDrawable.setCornerRadii(new float[]{f5, f5, f10, f10, f11, f11, f12, f12});
        }
        if (!TextUtils.isEmpty(l2Var.f22566c)) {
            gradientDrawable.setColor(a(wiVar, l2Var.f22566c, hl.f22314a));
        }
        e3 e3Var = l2Var.f22568e;
        if (e3Var != null) {
            gradientDrawable.setStroke(a(context, e3Var.f21982a), a(wiVar, l2Var.f22568e.f21983b, hl.f22314a), a(context, l2Var.f22568e.f21984c), a(context, l2Var.f22568e.f21985d));
        }
        r2 r2Var = l2Var.f22567d;
        if (r2Var != null && r2Var.f23163a != 0) {
            gradientDrawable.setGradientType(0);
            if (a(r2Var.f23165c)) {
                int[] iArr = new int[r2Var.f23165c.length];
                while (true) {
                    String[] strArr = r2Var.f23165c;
                    if (i7 >= strArr.length) {
                        break;
                    }
                    iArr[i7] = a(wiVar, strArr[i7], hl.f22314a);
                    i7++;
                }
                gradientDrawable.setColors(iArr);
            }
            switch (hl.a(r2Var.f23164b)) {
                case 2:
                    orientation = GradientDrawable.Orientation.BL_TR;
                    break;
                case 3:
                    orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                    break;
                case 4:
                    orientation = GradientDrawable.Orientation.BR_TL;
                    break;
                case 5:
                    orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                    break;
                case 6:
                    orientation = GradientDrawable.Orientation.TR_BL;
                    break;
                case 7:
                    orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    break;
                case 8:
                    orientation = GradientDrawable.Orientation.TL_BR;
                    break;
                default:
                    orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                    break;
            }
            gradientDrawable.setOrientation(orientation);
        }
        return gradientDrawable;
    }

    public static Executor a(int i7, int i9, kb kbVar) {
        return new ThreadPoolExecutor(i7, i7, 0L, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) (kbVar == kb.LIFO ? new nb() : new LinkedBlockingQueue()), new ua(i9, "uil-pool-"));
    }

    public static int a(float f5, float f10) {
        int i7 = (int) f5;
        int i9 = (int) f10;
        int i10 = i7 / i9;
        int i11 = i7 % i9;
        if (!((i7 ^ i9) >= 0) && i11 != 0) {
            i10--;
        }
        return i7 - (i9 * i10);
    }

    @NonNull
    public static Rect a(@NonNull Rect rect, @Nullable mj mjVar) {
        Rect rect2 = new Rect();
        rect2.top = rect.top;
        rect2.left = rect.left;
        rect2.right = rect.right;
        rect2.bottom = rect.bottom;
        if (mjVar != null) {
            int iA = jl.a(mjVar);
            int iAbs = Math.abs(mjVar.f22742c) + mjVar.f22740a;
            int i7 = rect.right - rect.left;
            int i9 = rect.bottom - rect.top;
            int i10 = rect2.top - iAbs;
            rect2.top = i10;
            int i11 = rect2.left - iA;
            rect2.left = i11;
            rect2.right = (iA * 2) + i11 + i7;
            rect2.bottom = (iAbs * 2) + i10 + i9;
        }
        return rect2;
    }

    @NonNull
    public static nj a(@NonNull nj njVar, @Nullable mj mjVar) {
        nj njVar2 = new nj();
        int i7 = njVar.f22859a;
        njVar2.f22859a = i7;
        njVar2.f22860b = njVar.f22860b;
        if (mjVar != null) {
            njVar2.f22859a = (jl.a(mjVar) * 2) + i7;
            njVar2.f22860b = ((Math.abs(mjVar.f22742c) + mjVar.f22740a) * 2) + njVar2.f22860b;
        }
        return njVar2;
    }

    public static PointF a(JsonReader jsonReader, float f5) throws IOException {
        int i7 = ng.f22853a[jsonReader.peek().ordinal()];
        if (i7 == 1) {
            float fNextDouble = (float) jsonReader.nextDouble();
            float fNextDouble2 = (float) jsonReader.nextDouble();
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            return new PointF(fNextDouble * f5, fNextDouble2 * f5);
        }
        if (i7 == 2) {
            jsonReader.beginArray();
            float fNextDouble3 = (float) jsonReader.nextDouble();
            float fNextDouble4 = (float) jsonReader.nextDouble();
            while (jsonReader.peek() != JsonToken.END_ARRAY) {
                jsonReader.skipValue();
            }
            jsonReader.endArray();
            return new PointF(fNextDouble3 * f5, fNextDouble4 * f5);
        }
        if (i7 == 3) {
            jsonReader.beginObject();
            float fB = 0.0f;
            float fB2 = 0.0f;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.getClass();
                if (strNextName.equals(TextureRenderKeys.KEY_IS_Y)) {
                    fB = b(jsonReader);
                } else if (strNextName.equals(TextureRenderKeys.KEY_IS_X)) {
                    fB2 = b(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            return new PointF(fB2 * f5, fB * f5);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.peek());
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static ue m54a(JsonReader jsonReader, nc ncVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(new xd(ncVar, og.a(jsonReader, ncVar, xg.a(), pg.f23032a, jsonReader.peek() == JsonToken.BEGIN_OBJECT)));
            }
            jsonReader.endArray();
            b(arrayList);
        } else {
            arrayList.add(new yg(a(jsonReader, xg.a())));
        }
        return new ue(arrayList);
    }

    public static bf a(JsonReader jsonReader, nc ncVar) throws IOException {
        boolean z3 = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z3) {
            jsonReader.beginObject();
        }
        ue ueVar = null;
        we weVar = null;
        te teVar = null;
        cf<PointF, PointF> cfVarE = null;
        re reVarA = null;
        re reVarA2 = null;
        re reVarA3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "a":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("k")) {
                            ueVar = m54a(jsonReader, ncVar);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    continue;
                    break;
                case "o":
                    teVar = c(jsonReader, ncVar);
                    continue;
                    break;
                case "p":
                    cfVarE = e(jsonReader, ncVar);
                    continue;
                    break;
                case "r":
                    break;
                case "s":
                    weVar = new we((List<yg<bh>>) a(jsonReader, ncVar, 1.0f, rg.f23194a));
                    continue;
                    break;
                case "eo":
                    reVarA3 = a(jsonReader, ncVar, false);
                    continue;
                    break;
                case "rz":
                    ncVar.a("Lottie doesn't support 3D layers.");
                    break;
                case "so":
                    reVarA2 = a(jsonReader, ncVar, false);
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    continue;
                    break;
            }
            reVarA = a(jsonReader, ncVar, false);
        }
        if (z3) {
            jsonReader.endObject();
        }
        if (ueVar == null) {
            Log.w("LOTTIE", "Layer has no transform property. You may be using an unsupported layer type such as a camera.");
            ueVar = new ue();
        }
        if (weVar == null) {
            weVar = new we(new bh(1.0f, 1.0f));
        }
        we weVar2 = weVar;
        if (teVar == null) {
            teVar = new te();
        }
        return new bf(ueVar, cfVarE, weVar2, reVarA, teVar, reVarA2, reVarA3);
    }

    public static re a(JsonReader jsonReader, nc ncVar, boolean z3) {
        return new re(a(jsonReader, ncVar, z3 ? xg.a() : 1.0f, kg.f22524a));
    }

    public static void a(Throwable th, w8 w8Var, String str, String str2, Set<Throwable> set) {
        if (set.contains(th)) {
            ((x8) w8Var).f23682a.println((Object) ("\t[CIRCULAR REFERENCE:" + th + "]"));
            return;
        }
        set.add(th);
        StackTraceElement[] stackTrace = th.getStackTrace();
        x8 x8Var = (x8) w8Var;
        x8Var.f23682a.println((Object) (str2 + str + th));
        for (StackTraceElement stackTraceElement : stackTrace) {
            x8Var.f23682a.println((Object) (str2 + "\tat " + stackTraceElement));
        }
        for (Throwable th2 : th.getSuppressed()) {
            a(th2, w8Var, "Suppressed: ", AbstractC3879d.m(str2, "\t"), set);
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            a(cause, w8Var, "Caused by: ", str2, set);
        }
    }

    public static void a(Throwable th, w8 w8Var) {
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.add(th);
        synchronized (((x8) w8Var).f23682a) {
            try {
                ((x8) w8Var).f23682a.println(th);
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    ((x8) w8Var).f23682a.println((Object) ("\tat " + stackTraceElement));
                }
                for (Throwable th2 : th.getSuppressed()) {
                    a(th2, w8Var, "Suppressed: ", "\t", (Set<Throwable>) setNewSetFromMap);
                }
                Throwable cause = th.getCause();
                if (cause != null) {
                    a(cause, w8Var, "Caused by: ", "", (Set<Throwable>) setNewSetFromMap);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public static void a(@NonNull fp fpVar, @NonNull Map<String, String> map) {
        fpVar.a(map);
        bp bpVar = bp.f21841b;
        List<fp> listSingletonList = Collections.singletonList(fpVar);
        bpVar.getClass();
        if (listSingletonList == null || listSingletonList.size() == 0) {
            return;
        }
        for (fp fpVar2 : listSingletonList) {
            if (fpVar2 != null && !TextUtils.isEmpty(fpVar2.a())) {
                bpVar.f21842a.a(new gp(fpVar2, null));
            }
        }
        bpVar.a();
    }

    public static void a(@NonNull String str, @Nullable dl dlVar, long j) {
        if (dlVar != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration_ms", j);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            dlVar.a(str, jSONObject);
        }
    }

    public static void a(View view, Rect rect, @Nullable mj mjVar) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int iA = rect.left;
                int iAbs = rect.top;
                int iAbs2 = rect.right;
                int iAbs3 = rect.bottom;
                if (mjVar != null) {
                    iA -= jl.a(mjVar);
                    iAbs2 += Math.abs(mjVar.f22741b) + mjVar.f22740a;
                    iAbs -= Math.abs(mjVar.f22742c) + mjVar.f22740a;
                    iAbs3 += Math.abs(mjVar.f22742c) + mjVar.f22740a;
                }
                marginLayoutParams.topMargin = iAbs;
                marginLayoutParams.bottomMargin = iAbs3;
                marginLayoutParams.setMarginStart(iA);
                marginLayoutParams.setMarginEnd(iAbs2);
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static boolean a(ja jaVar, int i7, int i9) {
        if (jaVar != null) {
            db dbVar = (db) jaVar;
            if (!dbVar.f21938p) {
                if (dbVar.d() || dbVar.e()) {
                    if ((i7 * 100) / i9 < 75) {
                        return true;
                    }
                } else if (dbVar.f21937o != null) {
                    db.a(new cb(dbVar, i7, i9), false, dbVar.f21927c, dbVar.f21925a);
                }
            }
        }
        return false;
    }
}
