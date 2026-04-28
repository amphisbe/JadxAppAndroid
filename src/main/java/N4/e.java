package N4;

import J9.n;
import android.os.Bundle;
import com.facebook.internal.A;
import com.facebook.internal.x;
import com.facebook.v;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f5935b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static HashSet f5937d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f5934a = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f5936c = C8.a.l(d.f5933e);

    public static final void b(Bundle bundle) {
        if (Y4.a.b(e.class)) {
            return;
        }
        try {
            if (f5935b && bundle != null && !bundle.isEmpty() && f5937d != null) {
                ArrayList arrayList = new ArrayList();
                Set<String> setKeySet = bundle.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "parameters.keySet()");
                for (String param : setKeySet) {
                    HashSet hashSet = f5937d;
                    Intrinsics.checkNotNull(hashSet);
                    if (!hashSet.contains(param)) {
                        Intrinsics.checkNotNullExpressionValue(param, "param");
                        arrayList.add(param);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bundle.remove((String) it.next());
                }
                bundle.putString("pm", "1");
            }
        } catch (Throwable th) {
            Y4.a.a(e.class, th);
        }
    }

    public final void a() {
        HashSet hashSet;
        if (Y4.a.b(this)) {
            return;
        }
        try {
            A a3 = A.f19612a;
            int i7 = 0;
            x xVarH = A.h(v.b(), false);
            if (xVarH == null) {
                return;
            }
            JSONArray jSONArray = xVarH.f19762m;
            HashSet hashSet2 = null;
            if (Y4.a.b(this) || jSONArray == null) {
                hashSet = null;
            } else {
                try {
                    if (jSONArray.length() != 0) {
                        hashSet = new HashSet();
                        int length = jSONArray.length();
                        if (length > 0) {
                            while (true) {
                                int i9 = i7 + 1;
                                String string = jSONArray.getString(i7);
                                Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                                hashSet.add(string);
                                if (i9 >= length) {
                                    break;
                                } else {
                                    i7 = i9;
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    Y4.a.a(this, th);
                }
                hashSet = null;
            }
            if (hashSet == null) {
                if (!Y4.a.b(this)) {
                    try {
                        hashSet2 = (HashSet) f5936c.getValue();
                    } catch (Throwable th2) {
                        Y4.a.a(this, th2);
                    }
                }
                hashSet = hashSet2;
            }
            f5937d = hashSet;
        } catch (Throwable th3) {
            Y4.a.a(this, th3);
        }
    }
}
