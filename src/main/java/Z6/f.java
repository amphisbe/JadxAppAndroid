package Z6;

import J9.A;
import W9.p;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import ob.InterfaceC4131A;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.facebook.applinks.a f8879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f8881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f8882e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(com.facebook.applinks.a aVar, Map map, c cVar, d dVar, N9.d dVar2) {
        super(2, dVar2);
        this.f8879b = aVar;
        this.f8880c = map;
        this.f8881d = cVar;
        this.f8882e = dVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Map] */
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new f(this.f8879b, this.f8880c, this.f8881d, this.f8882e, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, java.lang.String] */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f8878a;
        d dVar = this.f8882e;
        A a3 = A.f4453a;
        try {
            if (i7 == 0) {
                I4.d.u(obj);
                URLConnection uRLConnectionOpenConnection = com.facebook.applinks.a.y(this.f8879b).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setRequestProperty("Accept", "application/json");
                for (Map.Entry entry : this.f8880c.entrySet()) {
                    httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder sb2 = new StringBuilder();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    while (true) {
                        ?? line = bufferedReader.readLine();
                        objectRef.element = line;
                        if (line == 0) {
                            break;
                        }
                        sb2.append((String) line);
                    }
                    bufferedReader.close();
                    inputStream.close();
                    JSONObject jSONObject = new JSONObject(sb2.toString());
                    c cVar = this.f8881d;
                    this.f8878a = 1;
                    if (cVar.invoke(jSONObject, this) == aVar) {
                        return aVar;
                    }
                } else {
                    this.f8878a = 2;
                    dVar.invoke("Bad response code: " + responseCode, this);
                    if (a3 == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i7 != 1 && i7 != 2 && i7 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
            }
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = e2.toString();
            }
            this.f8878a = 3;
            dVar.invoke(message, this);
            if (a3 == aVar) {
                return aVar;
            }
        }
        return a3;
    }
}
