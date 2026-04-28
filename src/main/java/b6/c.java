package B6;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.work.r;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import v6.i;
import w1.AbstractC4549a;
import y6.K0;
import z6.C4745a;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f536e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f537f = 15;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C4745a f538g = new C4745a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f539h = new a(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f540i = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f541a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D6.e f543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f544d;

    public c(e eVar, D6.e eVar2, i iVar) {
        this.f542b = eVar;
        this.f543c = eVar2;
        this.f544d = iVar;
    }

    public static void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String e(File file) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i7 = fileInputStream.read(bArr);
                if (i7 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f536e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i7);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static void f(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f536e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        e eVar = this.f542b;
        arrayList.addAll(e.e(((File) eVar.f551f).listFiles()));
        arrayList.addAll(e.e(((File) eVar.f552g).listFiles()));
        a aVar = f539h;
        Collections.sort(arrayList, aVar);
        List listE = e.e(((File) eVar.f550e).listFiles());
        Collections.sort(listE, aVar);
        arrayList.addAll(listE);
        return arrayList;
    }

    public final NavigableSet c() {
        return new TreeSet(e.e(((File) this.f542b.f549d).list())).descendingSet();
    }

    public final void d(K0 k02, String str, boolean z3) {
        e eVar = this.f542b;
        r rVar = this.f543c.h().f1480a;
        f538g.getClass();
        try {
            f(eVar.b(str, AbstractC4549a.g(NotificationCompat.CATEGORY_EVENT, String.format(Locale.US, "%010d", Integer.valueOf(this.f541a.getAndIncrement())), z3 ? "_" : "")), C4745a.f39938a.B(k02));
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        b bVar = new b(1);
        eVar.getClass();
        File file = new File((File) eVar.f549d, str);
        file.mkdirs();
        List<File> listE = e.e(file.listFiles(bVar));
        Collections.sort(listE, new a(1));
        int size = listE.size();
        for (File file2 : listE) {
            if (size <= rVar.f10429a) {
                return;
            }
            e.d(file2);
            size--;
        }
    }
}
