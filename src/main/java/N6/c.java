package N6;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f5951b;

    public /* synthetic */ c(d dVar, int i7) {
        this.f5950a = i7;
        this.f5951b = dVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        switch (this.f5950a) {
            case 0:
                d dVar = this.f5951b;
                synchronized (dVar) {
                    try {
                        h hVar = (h) dVar.f5952a.get();
                        ArrayList arrayListC = hVar.c();
                        hVar.b();
                        JSONArray jSONArray = new JSONArray();
                        for (int i7 = 0; i7 < arrayListC.size(); i7++) {
                            a aVar = (a) arrayListC.get(i7);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", aVar.f5945a);
                            jSONObject.put("dates", new JSONArray((Collection) aVar.f5946b));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", "2");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString("UTF-8");
                            } finally {
                                try {
                                    break;
                                } catch (Throwable th) {
                                }
                            }
                        } finally {
                            try {
                                break;
                            } catch (Throwable th2) {
                            }
                        }
                    } finally {
                    }
                }
                return string;
            default:
                d dVar2 = this.f5951b;
                synchronized (dVar2) {
                    h hVar2 = (h) dVar2.f5952a.get();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    V6.b bVar = (V6.b) dVar2.f5954c.get();
                    V6.c cVar = bVar.f7949b;
                    synchronized (((HashSet) cVar.f7952b)) {
                        setUnmodifiableSet = Collections.unmodifiableSet((HashSet) cVar.f7952b);
                        break;
                    }
                    boolean zIsEmpty = setUnmodifiableSet.isEmpty();
                    String string2 = bVar.f7948a;
                    if (!zIsEmpty) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(string2);
                        sb2.append(' ');
                        synchronized (((HashSet) cVar.f7952b)) {
                            setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) cVar.f7952b);
                            break;
                        }
                        sb2.append(V6.b.a(setUnmodifiableSet2));
                        string2 = sb2.toString();
                    }
                    hVar2.g(jCurrentTimeMillis, string2);
                }
                return null;
        }
    }
}
