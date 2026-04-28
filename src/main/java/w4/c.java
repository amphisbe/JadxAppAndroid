package W4;

import K9.C;
import K9.t;
import Yb.d;
import aa.C0709e;
import com.facebook.internal.L;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f8099a = new AtomicBoolean(false);

    public static final void a() {
        File[] fileArrListFiles;
        if (Y4.a.b(c.class)) {
            return;
        }
        try {
            if (L.B()) {
                return;
            }
            File fileA0 = d.a0();
            if (fileA0 == null) {
                fileArrListFiles = new File[0];
            } else {
                fileArrListFiles = fileA0.listFiles(new B6.b(3));
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
            }
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file : fileArrListFiles) {
                arrayList.add(U8.b.z(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((V4.d) obj).a()) {
                    arrayList2.add(obj);
                }
            }
            List listY0 = t.Y0(new B6.a(8), arrayList2);
            JSONArray jSONArray = new JSONArray();
            Iterator it = S3.b.O(0, Math.min(listY0.size(), 5)).iterator();
            while (((C0709e) it).f9131c) {
                jSONArray.put(listY0.get(((C) it).nextInt()));
            }
            d.k0("anr_reports", jSONArray, new b(listY0, 0));
        } catch (Throwable th) {
            Y4.a.a(c.class, th);
        }
    }
}
