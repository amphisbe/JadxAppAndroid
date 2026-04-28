package O3;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f6117a = new LinkedHashMap();

    public static void a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LinkedHashMap linkedHashMap = f6117a;
        if (linkedHashMap.containsKey(key)) {
            N3.c cVar = (N3.c) linkedHashMap.get(key);
            if (cVar != null) {
                cVar.destroy();
            }
            linkedHashMap.remove(key);
        }
    }
}
