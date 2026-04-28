package D2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.applinks.a f1397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f1398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1399c;

    public z(Class cls, Class cls2, Class cls3, List list, com.facebook.applinks.a aVar) {
        this.f1397a = aVar;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f1398b = list;
        this.f1399c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final B a(int i7, int i9, A0.o oVar, B2.h hVar, com.bumptech.glide.load.data.g gVar) {
        com.facebook.applinks.a aVar = this.f1397a;
        List list = (List) aVar.c();
        try {
            List list2 = this.f1398b;
            int size = list2.size();
            B bA = null;
            for (int i10 = 0; i10 < size; i10++) {
                try {
                    bA = ((l) list2.get(i10)).a(i7, i9, oVar, hVar, gVar);
                } catch (w e2) {
                    list.add(e2);
                }
                if (bA != null) {
                    break;
                }
            }
            if (bA != null) {
                return bA;
            }
            throw new w(this.f1399c, new ArrayList(list));
        } finally {
            aVar.a(list);
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f1398b.toArray()) + '}';
    }
}
