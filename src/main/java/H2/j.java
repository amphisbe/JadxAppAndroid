package H2;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f3754b = Collections.unmodifiableMap(h.f3752a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Map f3755c;

    public final HashMap a() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f3754b.entrySet()) {
            List list = (List) entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                String str = ((i) list.get(i7)).f3753a;
                if (!TextUtils.isEmpty(str)) {
                    sb2.append(str);
                    if (i7 != list.size() - 1) {
                        sb2.append(',');
                    }
                }
            }
            String string = sb2.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put(entry.getKey(), string);
            }
        }
        return map;
    }

    public final Map b() {
        if (this.f3755c == null) {
            synchronized (this) {
                try {
                    if (this.f3755c == null) {
                        this.f3755c = Collections.unmodifiableMap(a());
                    }
                } finally {
                }
            }
        }
        return this.f3755c;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f3754b.equals(((j) obj).f3754b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3754b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f3754b + '}';
    }
}
