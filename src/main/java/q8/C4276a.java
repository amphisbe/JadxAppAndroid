package q8;

import J9.n;
import a2.f;
import a5.AbstractC0702b;
import android.content.Context;
import com.example.shortsky.App;
import com.loongwind.ardf.mock.MockData;
import com.ss.ttvideoengine.DataLoaderHelper;
import io.objectbox.BoxStore;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: q8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4276a extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f36393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f36394f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4276a(int i7, f fVar) {
        super(0);
        this.f36393e = i7;
        this.f36394f = fVar;
    }

    @Override // W9.a
    public final Object invoke() {
        D9.a aVar;
        switch (this.f36393e) {
            case 0:
                Object value = ((n) this.f36394f.f9077c).getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-store>(...)");
                BoxStore boxStore = (BoxStore) value;
                D9.a aVar2 = (D9.a) boxStore.f33276h.get(MockData.class);
                if (aVar2 != null) {
                    return aVar2;
                }
                if (!boxStore.f33271c.containsKey(MockData.class)) {
                    throw new IllegalArgumentException(MockData.class + " is not a known entity. Please add it and trigger generation again.");
                }
                synchronized (boxStore.f33276h) {
                    try {
                        aVar = (D9.a) boxStore.f33276h.get(MockData.class);
                        if (aVar == null) {
                            aVar = new D9.a(boxStore);
                            boxStore.f33276h.put(MockData.class, aVar);
                        }
                    } finally {
                    }
                    break;
                }
                return aVar;
            default:
                D9.d dVar = new D9.d();
                dVar.f1538c = 1;
                dVar.f1541f = 5172460746068588172L;
                dVar.f1539d = 1;
                dVar.f1542g = 7787385794289289793L;
                dVar.f1540e = 0;
                dVar.f1543h = 0L;
                C7.d dVar2 = new C7.d(dVar);
                dVar2.b();
                dVar2.f990g = 1;
                dVar2.f987d = 5172460746068588172L;
                dVar2.b();
                dVar2.f988e = 9;
                dVar2.f989f = 5900810909504530092L;
                D9.c cVarC = dVar2.c(6, "id");
                cVarC.b(1, 4608192635327466312L);
                cVarC.a();
                cVarC.f1532f = 1;
                D9.c cVarC2 = dVar2.c(9, "uuid");
                cVarC2.b(8, 7484772242772991053L);
                cVarC2.a();
                cVarC2.f1532f = 2080;
                cVarC2.a();
                cVarC2.f1535i = 1;
                cVarC2.j = 7787385794289289793L;
                dVar2.c(9, "name").b(2, 153341863991086719L);
                dVar2.c(9, "url").b(3, 7209374142107610572L);
                dVar2.c(9, "response").b(4, 7249608718808850372L);
                dVar2.c(1, "enabled").b(9, 5900810909504530092L);
                dVar2.c(13, "queryParams").b(5, 6098400822754802889L);
                dVar2.c(13, "formatParams").b(6, 6795684655044324409L);
                dVar2.c(13, "jsonParams").b(7, 2117022169430270252L);
                dVar2.b();
                dVar2.a();
                dVar2.j = true;
                String str = (String) dVar2.f984a;
                E9.b bVar = (E9.b) dVar.f1536a;
                int iE = bVar.e(str);
                int iB = dVar.b((ArrayList) dVar2.f985b);
                ArrayList arrayList = (ArrayList) dVar2.f986c;
                int iB2 = arrayList.isEmpty() ? 0 : dVar.b(arrayList);
                bVar.l(7);
                bVar.b(1, iE);
                bVar.b(2, iB);
                if (iB2 != 0) {
                    bVar.b(4, iB2);
                }
                if (((Integer) dVar2.f990g) != null && ((Long) dVar2.f987d) != null) {
                    bVar.d(0, AbstractC0702b.l(bVar, r5.intValue(), ((Long) dVar2.f987d).longValue()));
                }
                if (((Integer) dVar2.f988e) != null) {
                    bVar.d(3, AbstractC0702b.l(bVar, r5.intValue(), ((Long) dVar2.f989f).longValue()));
                }
                ArrayList arrayList2 = (ArrayList) dVar.f1537b;
                arrayList2.add(Integer.valueOf(bVar.f()));
                int iE2 = bVar.e(DataLoaderHelper.PRELOAD_DEFAULT_SCENE);
                int iB3 = dVar.b(arrayList2);
                bVar.l(9);
                bVar.b(1, iE2);
                bVar.a(0, (int) 2);
                boolean z3 = bVar.f2386l;
                bVar.h(8, 0);
                ByteBuffer byteBuffer = bVar.f2377a;
                int i7 = bVar.f2378b - 8;
                bVar.f2378b = i7;
                byteBuffer.putLong(i7, 1L);
                bVar.k(2);
                bVar.b(3, iB3);
                if (((Integer) dVar.f1538c) != null) {
                    bVar.d(4, AbstractC0702b.l(bVar, r4.intValue(), ((Long) dVar.f1541f).longValue()));
                }
                if (((Integer) dVar.f1539d) != null) {
                    bVar.d(5, AbstractC0702b.l(bVar, r4.intValue(), ((Long) dVar.f1542g).longValue()));
                }
                if (((Integer) dVar.f1540e) != null) {
                    bVar.d(7, AbstractC0702b.l(bVar, r4.intValue(), ((Long) dVar.f1543h).longValue()));
                }
                int iF = bVar.f();
                bVar.h(bVar.f2379c, 4);
                bVar.h(4, 0);
                bVar.i((bVar.g() - iF) + 4);
                bVar.f2377a.position(bVar.f2378b);
                bVar.f2383g = true;
                A5.e eVar = new A5.e(bVar.j());
                ((ArrayList) eVar.f194f).add(d.f36396b);
                Context applicationContext = ((App) this.f36394f.f9076b).getApplicationContext();
                if (applicationContext == null) {
                    throw new NullPointerException("Context may not be null");
                }
                try {
                    eVar.f193e = applicationContext.getClass().getMethod("getApplicationContext", null).invoke(applicationContext, null);
                    try {
                        Method method = applicationContext.getClass().getMethod("getFilesDir", null);
                        File file = (File) method.invoke(applicationContext, null);
                        if (file == null) {
                            System.err.println("getFilesDir() returned null - retrying once...");
                            file = (File) method.invoke(applicationContext, null);
                            break;
                        }
                        if (file == null) {
                            throw new IllegalStateException("Android files dir is null");
                        }
                        if (!file.exists()) {
                            throw new IllegalStateException("Android files dir does not exist");
                        }
                        File file2 = new File(file, "objectbox");
                        if (!file2.exists()) {
                            file2.mkdir();
                            if (!file2.exists()) {
                                throw new RuntimeException("Could not init Android base dir at " + file2.getAbsolutePath());
                            }
                        }
                        if (!file2.isDirectory()) {
                            throw new RuntimeException("Android base dir is not a dir: " + file2.getAbsolutePath());
                        }
                        if (((File) eVar.f191c) == null) {
                            String str2 = (String) eVar.f192d;
                            String str3 = str2 != null ? str2 : "objectbox";
                            eVar.f192d = str3;
                            eVar.f191c = new File(file2, str3);
                        }
                        return new BoxStore(eVar);
                    } catch (Exception e2) {
                        throw new RuntimeException("Could not init with given Android context (must be sub class of android.content.Context)", e2);
                    }
                } catch (Exception e10) {
                    throw new RuntimeException("context must be a valid Android Context", e10);
                }
        }
    }
}
