package com.kwai.network.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.JsonReader;
import android.util.Log;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class oc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<String, wc<nc>> f22924a = new HashMap();

    public static class a implements rc<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22925a;

        public a(String str) {
            this.f22925a = str;
        }

        @Override // com.kwai.network.a.rc
        public void a(Throwable th) {
            oc.f22924a.remove(this.f22925a);
        }
    }

    public static class b implements Callable<uc<nc>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f22926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f22927b;

        public b(Context context, String str) {
            this.f22926a = context;
            this.f22927b = str;
        }

        @Override // java.util.concurrent.Callable
        public uc<nc> call() {
            Context context = this.f22926a;
            String str = this.f22927b;
            try {
                String str2 = "asset_" + str;
                return str.endsWith(".zip") ? oc.a(new ZipInputStream(context.getAssets().open(str)), str2) : oc.a(context.getAssets().open(str), str2, true);
            } catch (IOException e2) {
                return new uc<>((Throwable) e2);
            }
        }
    }

    public static class c implements Callable<uc<nc>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f22928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f22929b;

        public c(Context context, int i7) {
            this.f22928a = context;
            this.f22929b = i7;
        }

        @Override // java.util.concurrent.Callable
        public uc<nc> call() {
            Context context = this.f22928a;
            int i7 = this.f22929b;
            try {
                return oc.a(context.getResources().openRawResource(i7), "rawRes_" + i7, true);
            } catch (Resources.NotFoundException e2) {
                return new uc<>((Throwable) e2);
            }
        }
    }

    public static class d implements Callable<uc<nc>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JsonReader f22930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f22931b;

        public d(JsonReader jsonReader, String str) {
            this.f22930a = jsonReader;
            this.f22931b = str;
        }

        @Override // java.util.concurrent.Callable
        public uc<nc> call() {
            JsonReader jsonReader = this.f22930a;
            String str = this.f22931b;
            try {
                nc ncVarA = ig.a(jsonReader);
                oe.f22938b.a(str, ncVarA);
                return new uc<>(ncVarA);
            } catch (Exception e2) {
                return new uc<>((Throwable) e2);
            }
        }
    }

    public static class e implements Callable<uc<nc>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ nc f22932a;

        public e(nc ncVar) {
            this.f22932a = ncVar;
        }

        @Override // java.util.concurrent.Callable
        public uc<nc> call() {
            Log.d("Gabe", "call\treturning from cache");
            return new uc<>(this.f22932a);
        }
    }

    public static class f implements rc<nc> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22933a;

        public f(String str) {
            this.f22933a = str;
        }

        @Override // com.kwai.network.a.rc
        public void a(nc ncVar) {
            nc ncVar2 = ncVar;
            String str = this.f22933a;
            if (str != null) {
                oe.f22938b.a(str, ncVar2);
            }
            oc.f22924a.remove(this.f22933a);
        }
    }

    public static uc<nc> a(ZipInputStream zipInputStream, @Nullable String str) {
        try {
            return b(zipInputStream, str);
        } finally {
            C3139f.a(zipInputStream);
        }
    }

    public static wc<nc> b(Context context, String str) {
        return new wc<>(new fg(new gg(context, str)), false);
    }

    public static wc<nc> a(Context context, String str) {
        return a(str, new b(context.getApplicationContext(), str));
    }

    public static wc<nc> a(JsonReader jsonReader, @Nullable String str) {
        return a(str, new d(jsonReader, str));
    }

    public static wc<nc> a(@Nullable String str, Callable<uc<nc>> callable) {
        oe oeVar = oe.f22938b;
        oeVar.getClass();
        nc ncVar = str == null ? null : (nc) oeVar.f22939a.get(str);
        if (ncVar != null) {
            return new wc<>(new e(ncVar), false);
        }
        Map<String, wc<nc>> map = f22924a;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        wc<nc> wcVar = new wc<>(callable, false);
        wcVar.b(new f(str));
        wcVar.a(new a(str));
        map.put(str, wcVar);
        return wcVar;
    }

    public static uc<nc> b(ZipInputStream zipInputStream, @Nullable String str) {
        qc next;
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            nc ncVar = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (!name.contains("../")) {
                    if (!name.contains("__MACOSX")) {
                        if (name.contains(".json")) {
                            ncVar = a(zipInputStream, str, false).f23391a;
                        } else if (name.contains(".png")) {
                            map.put(nextEntry.getName().split("/")[r1.length - 1], BitmapFactory.decodeStream(zipInputStream));
                        }
                        nextEntry = zipInputStream.getNextEntry();
                    }
                    zipInputStream.closeEntry();
                    nextEntry = zipInputStream.getNextEntry();
                }
            }
            if (ncVar == null) {
                return new uc<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Iterator<qc> it = ncVar.f22836d.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.f23098b.equals(str2)) {
                        break;
                    }
                }
                if (next != null) {
                    next.f23099c = (Bitmap) entry.getValue();
                }
            }
            for (Map.Entry<String, qc> entry2 : ncVar.f22836d.entrySet()) {
                if (entry2.getValue().f23099c == null) {
                    return new uc<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().f23098b));
                }
            }
            oe.f22938b.a(str, ncVar);
            return new uc<>(ncVar);
        } catch (IOException e2) {
            return new uc<>((Throwable) e2);
        }
    }

    public static uc<nc> a(InputStream inputStream, @Nullable String str, boolean z3) {
        uc<nc> ucVar;
        try {
            try {
                nc ncVarA = ig.a(new JsonReader(new InputStreamReader(inputStream)));
                oe.f22938b.a(str, ncVarA);
                ucVar = new uc<>(ncVarA);
            } catch (Exception e2) {
                ucVar = new uc<>(e2);
            }
            return ucVar;
        } finally {
            if (z3) {
                C3139f.a(inputStream);
            }
        }
    }

    public static wc<nc> a(Context context, int i7) {
        return a(AbstractC3879d.k(i7, "rawRes_"), new c(context.getApplicationContext(), i7));
    }
}
