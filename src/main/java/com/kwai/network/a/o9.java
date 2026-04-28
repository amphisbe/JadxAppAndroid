package com.kwai.network.a;

import android.util.Log;
import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LJ9/A;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 1})
public final class o9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p9 f22906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f22907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CheckPointRuleMap f22908c;

    public static final /* synthetic */ class a extends FunctionReferenceImpl implements W9.q {
        public a(p9 p9Var) {
            super(3, p9Var, p9.class, "onErrorDetected", "onErrorDetected(Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", 0);
        }

        @Override // W9.q
        public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
            String p12 = (String) obj;
            JSONObject p32 = (JSONObject) obj3;
            Intrinsics.checkNotNullParameter(p12, "p1");
            Intrinsics.checkNotNullParameter(p32, "p3");
            p9.a((p9) this.receiver, p12, (JSONObject) obj2, p32);
            return J9.A.f4453a;
        }
    }

    public o9(p9 p9Var, HashMap map, CheckPointRuleMap checkPointRuleMap) {
        this.f22906a = p9Var;
        this.f22907b = map;
        this.f22908c = checkPointRuleMap;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Object objE;
        try {
            gc.a("AdDataMonitor", "result:" + q9.a(new q9(new a(this.f22906a), this.f22907b), this.f22906a.f22983b, this.f22908c, null, 4));
            objE = J9.A.f4453a;
        } catch (Throwable th) {
            objE = I4.d.e(th);
        }
        Throwable thA = J9.l.a(objE);
        if (thA != null) {
            p9 p9Var = this.f22906a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", String.valueOf(thA));
            jSONObject.put("stack_trace", Log.getStackTraceString(thA));
            p9.a(p9Var, "catch_exception", null, jSONObject);
        }
    }
}
