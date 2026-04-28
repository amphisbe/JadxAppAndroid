package J4;

import A0.p;
import android.os.Bundle;
import android.view.View;
import com.facebook.v;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f4354a = new c();

    public static Bundle b(K4.c cVar, View rootView, View hostView) {
        ArrayList arrayListK;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        Bundle bundle = new Bundle();
        List<K4.d> listUnmodifiableList = Collections.unmodifiableList(cVar.f4687c);
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(parameters)");
        if (listUnmodifiableList != null) {
            for (K4.d dVar : listUnmodifiableList) {
                String str = dVar.f4690b;
                String str2 = dVar.f4689a;
                if (str == null || str.length() <= 0) {
                    ArrayList arrayList = dVar.f4691c;
                    if (arrayList.size() > 0) {
                        if (Intrinsics.areEqual(dVar.f4692d, "relative")) {
                            String simpleName = hostView.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "hostView.javaClass.simpleName");
                            arrayListK = AbstractC3777b.k(hostView, arrayList, 0, -1, simpleName);
                        } else {
                            String simpleName2 = rootView.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName2, "rootView.javaClass.simpleName");
                            arrayListK = AbstractC3777b.k(rootView, arrayList, 0, -1, simpleName2);
                        }
                        Iterator it = arrayListK.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                e eVar = (e) it.next();
                                if (eVar.a() != null) {
                                    K4.g gVar = K4.g.f4702a;
                                    String strI = K4.g.i(eVar.a());
                                    if (strI.length() > 0) {
                                        bundle.putString(str2, strI);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    bundle.putString(str2, dVar.f4690b);
                }
            }
        }
        return bundle;
    }

    public static final void c(K4.c mapping, View rootView, View hostView) {
        if (Y4.a.b(c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            String str = mapping.f4685a;
            Bundle bundleB = b(mapping, rootView, hostView);
            f4354a.d(bundleB);
            v.c().execute(new p(10, str, bundleB));
        } catch (Throwable th) {
            Y4.a.a(c.class, th);
        }
    }

    public synchronized g a() {
        g gVar;
        g gVar2;
        try {
            gVar = null;
            if (Y4.a.b(g.class)) {
                gVar2 = null;
            } else {
                try {
                    gVar2 = g.f4370g;
                } catch (Throwable th) {
                    Y4.a.a(g.class, th);
                    gVar2 = null;
                }
            }
            if (gVar2 == null) {
                g gVar3 = new g();
                if (!Y4.a.b(g.class)) {
                    try {
                        g.f4370g = gVar3;
                    } catch (Throwable th2) {
                        Y4.a.a(g.class, th2);
                    }
                }
            }
            if (!Y4.a.b(g.class)) {
                try {
                    gVar = g.f4370g;
                } catch (Throwable th3) {
                    Y4.a.a(g.class, th3);
                }
            }
            if (gVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return gVar;
    }

    public void d(Bundle parameters) {
        Locale locale;
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            String string = parameters.getString("_valueToSum");
            if (string != null) {
                double dDoubleValue = 0.0d;
                try {
                    Matcher matcher = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(string);
                    if (matcher.find()) {
                        String strGroup = matcher.group(0);
                        try {
                            locale = v.a().getResources().getConfiguration().locale;
                        } catch (Exception unused) {
                            locale = null;
                        }
                        if (locale == null) {
                            locale = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                        }
                        dDoubleValue = NumberFormat.getNumberInstance(locale).parse(strGroup).doubleValue();
                    }
                } catch (ParseException unused2) {
                }
                parameters.putDouble("_valueToSum", dDoubleValue);
            }
            parameters.putString("_is_fb_codeless", "1");
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
