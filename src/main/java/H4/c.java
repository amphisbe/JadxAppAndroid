package H4;

import K4.g;
import Yb.l;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f3832a = new c();

    public static final ArrayList a(View view) {
        if (Y4.a.b(c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroupH = g.h(view);
            if (viewGroupH != null) {
                for (View view2 : g.a(viewGroupH)) {
                    if (view != view2) {
                        arrayList.addAll(f3832a.c(view2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            Y4.a.a(c.class, th);
            return null;
        }
    }

    public static final ArrayList b(View view) {
        List listX;
        if (Y4.a.b(c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            ArrayList<String> arrayList = new ArrayList();
            arrayList.add(g.g(view));
            Object tag = view.getTag();
            if (tag != null) {
                arrayList.add(tag.toString());
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription != null) {
                arrayList.add(contentDescription.toString());
            }
            try {
                if (view.getId() != -1) {
                    String input = view.getResources().getResourceName(view.getId());
                    Intrinsics.checkNotNullExpressionValue(input, "resourceName");
                    Intrinsics.checkNotNullParameter("/", "pattern");
                    Pattern nativePattern = Pattern.compile("/");
                    Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
                    Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
                    Intrinsics.checkNotNullParameter(input, "input");
                    u.b0(0);
                    Matcher matcher = nativePattern.matcher(input);
                    if (matcher.find()) {
                        ArrayList arrayList2 = new ArrayList(10);
                        int iEnd = 0;
                        do {
                            arrayList2.add(input.subSequence(iEnd, matcher.start()).toString());
                            iEnd = matcher.end();
                        } while (matcher.find());
                        arrayList2.add(input.subSequence(iEnd, input.length()).toString());
                        listX = arrayList2;
                    } else {
                        listX = l.X(input.toString());
                    }
                    Object[] array = listX.toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr = (String[]) array;
                    if (strArr.length == 2) {
                        arrayList.add(strArr[1]);
                    }
                }
            } catch (Resources.NotFoundException unused) {
            }
            ArrayList arrayList3 = new ArrayList();
            for (String str : arrayList) {
                if (str.length() > 0 && str.length() <= 100) {
                    String lowerCase = str.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                    arrayList3.add(lowerCase);
                }
            }
            return arrayList3;
        } catch (Throwable th) {
            Y4.a.a(c.class, th);
            return null;
        }
    }

    public static final boolean d(ArrayList indicators, ArrayList keys) {
        if (Y4.a.b(c.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(indicators, "indicators");
            Intrinsics.checkNotNullParameter(keys, "keys");
            Iterator it = indicators.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                c cVar = f3832a;
                if (!Y4.a.b(cVar)) {
                    try {
                        Iterator it2 = keys.iterator();
                        while (it2.hasNext()) {
                            if (u.F(str, (String) it2.next(), false)) {
                                return true;
                            }
                        }
                    } catch (Throwable th) {
                        Y4.a.a(cVar, th);
                    }
                }
            }
            return false;
        } catch (Throwable th2) {
            Y4.a.a(c.class, th2);
            return false;
        }
    }

    public static final boolean e(String input, String pattern) {
        if (Y4.a.b(c.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(input, "text");
            Intrinsics.checkNotNullParameter(pattern, "rule");
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Pattern nativePattern = Pattern.compile(pattern);
            Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
            Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
            Intrinsics.checkNotNullParameter(input, "input");
            return nativePattern.matcher(input).matches();
        } catch (Throwable th) {
            Y4.a.a(c.class, th);
            return false;
        }
    }

    public final ArrayList c(View view) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof EditText) {
                return arrayList;
            }
            if (!(view instanceof TextView)) {
                Iterator it = g.a(view).iterator();
                while (it.hasNext()) {
                    arrayList.addAll(c((View) it.next()));
                }
                return arrayList;
            }
            String string = ((TextView) view).getText().toString();
            if (string.length() > 0 && string.length() < 100) {
                String lowerCase = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                arrayList.add(lowerCase);
            }
            return arrayList;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }
}
