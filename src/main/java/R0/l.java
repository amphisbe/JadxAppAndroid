package R0;

import e1.C3349d;
import f1.C3423d;
import h1.C3580e;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import r1.C4311C;
import r1.C4315a;
import r1.C4317c;
import r1.C4318d;
import s1.C4404d;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f6873a = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Constructor f6874b;

    static {
        Constructor constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                constructor = Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(n.class).getConstructor(Integer.TYPE);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e2) {
            throw new RuntimeException("Error instantiating FLAC extension", e2);
        }
        f6874b = constructor;
    }

    public static void a(int i7, ArrayList arrayList) {
        switch (i7) {
            case 0:
                arrayList.add(new C4315a());
                return;
            case 1:
                arrayList.add(new C4317c());
                return;
            case 2:
                arrayList.add(new C4318d());
                return;
            case 3:
                arrayList.add(new S0.a());
                return;
            case 4:
                Constructor constructor = f6874b;
                if (constructor == null) {
                    arrayList.add(new T0.b());
                    return;
                }
                try {
                    arrayList.add((n) constructor.newInstance(0));
                    return;
                } catch (Exception e2) {
                    throw new IllegalStateException("Unexpected error creating FLAC extractor", e2);
                }
            case 5:
                arrayList.add(new U0.b());
                return;
            case 6:
                arrayList.add(new C3349d());
                return;
            case 7:
                arrayList.add(new C3423d());
                return;
            case 8:
                arrayList.add(new g1.i());
                arrayList.add(new g1.l());
                return;
            case 9:
                arrayList.add(new C3580e());
                return;
            case 10:
                arrayList.add(new r1.y());
                return;
            case 11:
                arrayList.add(new C4311C());
                return;
            case 12:
                C4404d c4404d = new C4404d();
                c4404d.f37221d = -1;
                c4404d.f37222e = -1L;
                arrayList.add(c4404d);
                return;
            case 13:
            default:
                return;
            case 14:
                arrayList.add(new V0.a());
                return;
        }
    }
}
