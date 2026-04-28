package com.bytedance.sdk.shortplay.a.b;

import Pb.C;
import Pb.G;
import Pb.H;
import Pb.O;
import Pb.Q;
import Pb.X;
import Pb.b0;
import Ub.g;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.shortplay.a.k;
import com.bytedance.sdk.shortplay.a.l;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.video.bt.component.e;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, C0156a> f18747a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f18748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18749c;

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.b.a$a, reason: collision with other inner class name */
    public static class C0156a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f18753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f18754b;

        public C0156a(JSONObject jSONObject) {
            this.f18753a = jSONObject.optLong("expire_time", 0L) * 1000;
            this.f18754b = jSONObject.optInt(MetricsSQLiteCacheKt.METRICS_COUNT, 0);
        }

        public final String toString() {
            return super.toString();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static a f18755a = new a();
    }

    public static a a() {
        return b.f18755a;
    }

    private void b() {
        String strA = com.bytedance.sdk.shortplay.a.d.a.a("req_cache_strategy", "");
        String str = this.f18749c;
        if (str == null || !str.equals(strA)) {
            this.f18749c = strA;
            this.f18747a.clear();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strA);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.f18747a.put(next, new C0156a(jSONObject.getJSONObject(next)));
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // Pb.H
    @NonNull
    public final X intercept(@NonNull G g10) throws IOException {
        File fileA;
        Q request = ((g) g10).f7891e;
        request.getClass();
        Intrinsics.checkNotNullParameter(com.bytedance.sdk.shortplay.a.b.b.class, "type");
        com.bytedance.sdk.shortplay.a.b.b bVar = (com.bytedance.sdk.shortplay.a.b.b) com.bytedance.sdk.shortplay.a.b.b.class.cast(request.f6508e.get(com.bytedance.sdk.shortplay.a.b.b.class));
        if (bVar != null) {
            b();
            C0156a c0156a = this.f18747a.get(bVar.f18756a);
            if (c0156a != null && c0156a.f18754b > 0 && c0156a.f18753a > 0 && (fileA = a(bVar.a())) != null && fileA.exists()) {
                if (fileA.lastModified() + c0156a.f18753a > System.currentTimeMillis()) {
                    C c5 = new C(0);
                    Intrinsics.checkNotNullParameter(request, "request");
                    O protocol = O.HTTP_1_1;
                    Intrinsics.checkNotNullParameter(protocol, "protocol");
                    Intrinsics.checkNotNullParameter("OK", PglCryptUtils.KEY_MESSAGE);
                    Intrinsics.checkNotNullParameter("X-From-Cache", "name");
                    Intrinsics.checkNotNullParameter("1", AppMeasurementSdk.ConditionalUserProperty.VALUE);
                    c5.a("X-From-Cache", "1");
                    return new X(request, protocol, "OK", 200, null, c5.e(), b0.create(U8.b.d(U8.b.P(new FileInputStream(fileA))), k.f18887a, fileA.length()), null, null, null, 0L, 0L, null);
                }
                fileA.delete();
            }
        }
        try {
            return ((g) g10).b(((g) g10).f7891e);
        } catch (Throwable th) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException(th);
        }
    }

    @Nullable
    private File a(@Nullable String str) {
        Context contextA;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.f18748b == null && (contextA = l.a()) != null) {
            this.f18748b = new File(contextA.getCacheDir(), e.i(new StringBuilder("pssdk"), File.separator, "rq"));
        }
        File file = this.f18748b;
        if (file == null) {
            return null;
        }
        if (!file.exists()) {
            this.f18748b.mkdirs();
        }
        return new File(this.f18748b, str);
    }

    public final void a(X x3, String str) {
        File fileA;
        File[] fileArrListFiles;
        if (x3.f6537l == 0 || TextUtils.isEmpty(com.bytedance.sdk.shortplay.a.g.k())) {
            return;
        }
        Q q10 = x3.f6528a;
        q10.getClass();
        Intrinsics.checkNotNullParameter(com.bytedance.sdk.shortplay.a.b.b.class, "type");
        final com.bytedance.sdk.shortplay.a.b.b bVar = (com.bytedance.sdk.shortplay.a.b.b) com.bytedance.sdk.shortplay.a.b.b.class.cast(q10.f6508e.get(com.bytedance.sdk.shortplay.a.b.b.class));
        if (bVar == null) {
            return;
        }
        b();
        C0156a c0156a = this.f18747a.get(bVar.f18756a);
        if (c0156a == null || c0156a.f18754b <= 0 || c0156a.f18753a <= 0 || (fileA = a(bVar.a())) == null) {
            return;
        }
        File parentFile = fileA.getParentFile();
        if (parentFile != null && parentFile.exists() && parentFile.isDirectory() && (fileArrListFiles = parentFile.listFiles(new FilenameFilter() { // from class: com.bytedance.sdk.shortplay.a.b.a.1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith(bVar.f18756a);
            }
        })) != null && fileArrListFiles.length >= c0156a.f18754b) {
            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.bytedance.sdk.shortplay.a.b.a.2
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(File file, File file2) {
                    return Long.compare(file.lastModified(), file2.lastModified());
                }
            });
            for (int i7 = 0; i7 < fileArrListFiles.length && fileArrListFiles.length - i7 >= c0156a.f18754b; i7++) {
                fileArrListFiles[i7].delete();
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileA);
            fileOutputStream.write(str.getBytes());
            fileOutputStream.close();
        } catch (IOException unused) {
        }
    }
}
