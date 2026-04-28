package B6;

import Ba.m;
import Ba.n;
import Na.g;
import Na.i;
import Na.q;
import Na.s;
import Tb.o;
import Y1.h;
import a2.f;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import d4.C3303a;
import d6.w;
import ga.AbstractC3523b;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import ka.C3802Q;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;
import la.C3856c;
import n7.C4039a;
import n7.C4040b;
import u5.C4498c;
import u5.C4501f;
import w5.InterfaceC4565c;
import x6.C4595d;
import x6.C4598g;
import y6.C4682a0;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements m, q5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f552g;

    public e(C3303a c3303a, I9.a aVar, I9.a aVar2, f fVar, I9.a aVar3, I9.a aVar4, I9.a aVar5) {
        this.f546a = c3303a;
        this.f547b = aVar;
        this.f548c = aVar2;
        this.f549d = fVar;
        this.f550e = aVar3;
        this.f551f = aVar4;
        this.f552g = aVar5;
    }

    public static synchronized void c(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                String str = "Unexpected non-directory file: " + file + "; deleting file and creating new directory.";
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                file.delete();
            }
            if (!file.mkdirs()) {
                Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean d(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                d(file2);
            }
        }
        return file.delete();
    }

    public static List e(Object[] objArr) {
        return objArr == null ? Collections.emptyList() : Arrays.asList(objArr);
    }

    public void a(String str) {
        File file = new File((File) this.f547b, str);
        if (file.exists() && d(file)) {
            String str2 = "Deleted previous Crashlytics file system: " + file.getPath();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
        }
    }

    public File b(String str, String str2) {
        File file = new File((File) this.f549d, str);
        file.mkdirs();
        return new File(file, str2);
    }

    public void f(String str) {
        G1.b bVar = (G1.b) this.f550e;
        synchronized (bVar) {
            try {
                if (((C4595d) ((AtomicMarkableReference) bVar.f3228c).getReference()).b(str)) {
                    AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) bVar.f3228c;
                    atomicMarkableReference.set((C4595d) atomicMarkableReference.getReference(), true);
                    w wVar = new w(bVar, 8);
                    AtomicReference atomicReference = (AtomicReference) bVar.f3229d;
                    while (!atomicReference.compareAndSet(null, wVar)) {
                        if (atomicReference.get() != null) {
                            return;
                        }
                    }
                    ((w6.e) ((e) bVar.f3230e).f548c).f38556b.a(wVar);
                }
            } finally {
            }
        }
    }

    public void g(Ia.f fVar, g value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((HashMap) this.f547b).put(fVar, value);
    }

    @Override // I9.a
    public Object get() {
        return new C4501f((Context) ((C3303a) this.f546a).f31009b, (p5.f) ((I9.a) this.f547b).get(), (v5.d) ((I9.a) this.f548c).get(), (C4498c) ((f) this.f549d).get(), (Executor) ((I9.a) this.f550e).get(), (InterfaceC4565c) ((I9.a) this.f551f).get(), new C4040b(), new C4039a(), (v5.c) ((I9.a) this.f552g).get());
    }

    @Override // Ba.m
    public void i() {
        HashMap arguments = (HashMap) this.f547b;
        Ba.d dVar = (Ba.d) this.f548c;
        dVar.getClass();
        Ia.b annotationClassId = (Ia.b) this.f550e;
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        boolean zC = false;
        if (Intrinsics.areEqual(annotationClassId, AbstractC3523b.f32390b)) {
            Object obj = arguments.get(Ia.f.e(AppMeasurementSdk.ConditionalUserProperty.VALUE));
            s sVar = obj instanceof s ? (s) obj : null;
            if (sVar != null) {
                Object obj2 = sVar.f5978a;
                q qVar = obj2 instanceof q ? (q) obj2 : null;
                if (qVar != null) {
                    zC = dVar.C(qVar.f5988a.f5976a);
                }
            }
        }
        if (zC || dVar.C(annotationClassId)) {
            return;
        }
        ((List) this.f551f).add(new C3856c(((InterfaceC3811f) this.f549d).f(), arguments, (InterfaceC3803S) this.f552g));
    }

    @Override // Ba.m
    public n j(Ia.f fVar) {
        return new h((Ba.d) this.f546a, fVar, this);
    }

    @Override // Ba.m
    public m k(Ia.b classId, Ia.f fVar) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        ArrayList arrayList = new ArrayList();
        C3802Q NO_SOURCE = InterfaceC3803S.f33984a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        e eVarD = ((Ba.d) this.f546a).D(classId, NO_SOURCE, arrayList);
        Intrinsics.checkNotNull(eVarD);
        return new A5.e(eVarD, this, fVar, arrayList);
    }

    @Override // Ba.m
    public void m(Ia.f fVar, Na.f value) {
        Intrinsics.checkNotNullParameter(value, "value");
        g(fVar, new s(value));
    }

    @Override // Ba.m
    public void s(Ia.f fVar, Object obj) {
        g(fVar, Ba.d.k((Ba.d) this.f546a, fVar, obj));
    }

    @Override // Ba.m
    public void u(Ia.f fVar, Ia.b enumClassId, Ia.f enumEntryName) {
        Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
        Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
        g(fVar, new i(enumClassId, enumEntryName));
    }

    public e(Context context) {
        String string;
        String strReplaceAll;
        String str = ((C4682a0) s6.b.f37254b.e(context)).f39570a;
        this.f546a = str;
        File filesDir = context.getFilesDir();
        this.f547b = filesDir;
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder(".crashlytics.v3");
            sb2.append(File.separator);
            if (str.length() > 40) {
                strReplaceAll = v6.g.h(str);
            } else {
                strReplaceAll = str.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb2.append(strReplaceAll);
            string = sb2.toString();
        } else {
            string = ".com.google.firebase.crashlytics.files.v1";
        }
        File file = new File(filesDir, string);
        c(file);
        this.f548c = file;
        File file2 = new File(file, "open-sessions");
        c(file2);
        this.f549d = file2;
        File file3 = new File(file, "reports");
        c(file3);
        this.f550e = file3;
        File file4 = new File(file, "priority-reports");
        c(file4);
        this.f551f = file4;
        File file5 = new File(file, "native-reports");
        c(file5);
        this.f552g = file5;
    }

    public e(String str, e eVar, w6.e eVar2) {
        this.f549d = new G1.b(this, false);
        this.f550e = new G1.b(this, true);
        this.f551f = new o();
        this.f552g = new AtomicMarkableReference(null, false);
        this.f546a = str;
        this.f547b = new C4598g(eVar);
        this.f548c = eVar2;
    }

    public e(Ba.d dVar, InterfaceC3811f interfaceC3811f, Ia.b bVar, List list, InterfaceC3803S interfaceC3803S) {
        this.f548c = dVar;
        this.f549d = interfaceC3811f;
        this.f550e = bVar;
        this.f551f = list;
        this.f552g = interfaceC3803S;
        this.f546a = dVar;
        this.f547b = new HashMap();
    }

    public e(G2.b bVar, G2.b bVar2, G2.b bVar3, G2.b bVar4, D2.o oVar, D2.o oVar2) {
        this.f552g = Y2.d.a(150, new R1.q(this, 6));
        this.f546a = bVar;
        this.f547b = bVar2;
        this.f548c = bVar3;
        this.f549d = bVar4;
        this.f550e = oVar;
        this.f551f = oVar2;
    }
}
