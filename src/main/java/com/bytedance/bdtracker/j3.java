package com.bytedance.bdtracker;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.bdtracker.l0;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j3 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f17663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f17664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, b> f17665c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<String> f17666d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17667e = "";

    public class a implements EventBus.DataFetcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Set f17668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f17669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f17670c;

        public a(j3 j3Var, Set set, String str, boolean z3) {
            this.f17668a = set;
            this.f17669b = str;
            this.f17670c = z3;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            try {
                Iterator it = this.f17668a.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject.put("$$APP_ID", this.f17669b);
                jSONObject.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray);
                jSONObject.put("$$UPLOAD_STATUS", this.f17670c ? "success" : "failed");
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f17671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f17672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public JSONObject f17673c;

        public b(long j, String str, JSONObject jSONObject) {
            this.f17671a = j;
            this.f17672b = str;
            this.f17673c = jSONObject;
        }

        public String toString() {
            StringBuilder sbA = com.bytedance.bdtracker.a.a("ProfileDataWrapper{timeStamp=");
            sbA.append(this.f17671a);
            sbA.append(", apiName='");
            sbA.append(this.f17672b);
            sbA.append('\'');
            sbA.append(", jsonObject=");
            sbA.append(this.f17673c);
            sbA.append('}');
            return sbA.toString();
        }
    }

    public j3(e0 e0Var) {
        this.f17663a = e0Var;
        StringBuilder sbA = com.bytedance.bdtracker.a.a("bd_tracker_profile:");
        sbA.append(e0Var.f17524d.f17470m);
        HandlerThread handlerThread = new HandlerThread(sbA.toString());
        handlerThread.start();
        this.f17664b = new Handler(handlerThread.getLooper(), this);
    }

    public void a(JSONObject jSONObject) {
        a(105, new b(System.currentTimeMillis(), KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPEND, jSONObject));
    }

    public void b(JSONObject jSONObject) {
        a(103, new b(System.currentTimeMillis(), "increment", jSONObject));
    }

    public void c(JSONObject jSONObject) {
        a(100, new b(System.currentTimeMillis(), "set", jSONObject));
    }

    public void d(JSONObject jSONObject) {
        a(102, new b(System.currentTimeMillis(), "set_once", jSONObject));
    }

    public void e(JSONObject jSONObject) {
        a(104, new b(System.currentTimeMillis(), "unset", jSONObject));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 100:
                b bVar = (b) message.obj;
                this.f17663a.f17524d.f17455D.debug(9, "Handle set:{}", bVar);
                String str = this.f17667e;
                boolean zEquals = str != null ? str.equals(this.f17663a.f17524d.getSsid()) : false;
                this.f17667e = this.f17663a.f17524d.getSsid();
                Iterator<String> itKeys = bVar.f17673c.keys();
                boolean z3 = true;
                boolean z7 = false;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!this.f17665c.containsKey(next) || this.f17665c.get(next) == null) {
                        z7 = true;
                    } else {
                        b bVar2 = this.f17665c.get(next);
                        if (bVar2 != null) {
                            if (System.currentTimeMillis() - bVar2.f17671a >= 60000) {
                                z7 = true;
                            }
                            try {
                                if (!l0.b.a(bVar.f17673c, bVar2.f17673c, (String) null)) {
                                }
                            } catch (Throwable th) {
                                this.f17663a.f17524d.f17455D.error(9, "JSON handle failed", th, new Object[0]);
                            }
                        }
                        this.f17665c.put(next, bVar);
                    }
                    z3 = false;
                    this.f17665c.put(next, bVar);
                }
                if (!zEquals || z7 || !z3) {
                    this.f17663a.f17524d.f17455D.debug(9, "invoke profile set.", new Object[0]);
                    a(bVar);
                }
                return true;
            case 101:
            default:
                return true;
            case 102:
                b bVar3 = (b) message.obj;
                this.f17663a.f17524d.f17455D.debug(9, "Handle setOnce:{}", bVar3);
                String str2 = this.f17667e;
                boolean zEquals2 = str2 != null ? str2.equals(this.f17663a.f17524d.getSsid()) : false;
                this.f17667e = this.f17663a.f17524d.getSsid();
                Iterator<String> itKeys2 = bVar3.f17673c.keys();
                boolean z10 = true;
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (!this.f17666d.contains(next2)) {
                        z10 = false;
                    }
                    this.f17666d.add(next2);
                }
                if (!zEquals2 || !z10) {
                    this.f17663a.f17524d.f17455D.debug(9, "invoke profile set once.", new Object[0]);
                    a(bVar3);
                }
                return true;
            case 103:
                b bVar4 = (b) message.obj;
                this.f17663a.f17524d.f17455D.debug(9, "Handle increment:{}", bVar4);
                a(bVar4);
                return true;
            case 104:
                b bVar5 = (b) message.obj;
                this.f17663a.f17524d.f17455D.debug(9, "Handle unset:{}", bVar5);
                a(bVar5);
                return true;
            case 105:
                b bVar6 = (b) message.obj;
                this.f17663a.f17524d.f17455D.debug(9, "Handle append:{}", bVar6);
                a(bVar6);
                return true;
            case 106:
                e0 e0Var = this.f17663a;
                if (e0Var != null) {
                    e0Var.f17524d.f17455D.debug(9, "Handle flush with dr state:{}", Integer.valueOf(e0Var.f17529i.h()));
                    if (this.f17663a.f17529i.h() != 0) {
                        Map<String, List<e4>> mapA = this.f17663a.c().a(this.f17663a.f17524d.f17470m);
                        if (!mapA.isEmpty()) {
                            HashSet hashSet = new HashSet();
                            for (Map.Entry<String, List<e4>> entry : mapA.entrySet()) {
                                String key = entry.getKey();
                                JSONArray jSONArray = new JSONArray();
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    l0.b.a(jSONObject, this.f17663a.f17524d.getHeader());
                                    boolean zC = l0.b.c(key);
                                    Object obj = key;
                                    if (zC) {
                                        obj = JSONObject.NULL;
                                    }
                                    jSONObject.put("user_unique_id", obj);
                                    jSONObject.remove("ssid");
                                    JSONObject jSONObject2 = new JSONObject();
                                    for (e4 e4Var : entry.getValue()) {
                                        jSONArray.put(e4Var.h());
                                        if (l0.b.d(e4Var.f17970i) && !jSONObject.has("ssid")) {
                                            jSONObject.put("ssid", e4Var.f17970i);
                                        }
                                        hashSet.add(e4Var.f17975p);
                                    }
                                    if (this.f17663a.a(jSONObject)) {
                                        jSONObject2.put("event_v3", jSONArray);
                                        jSONObject2.put("magic_tag", "ss_app_log");
                                        jSONObject2.put("header", jSONObject);
                                        jSONObject2.put("time_sync", o3.f17846d);
                                        jSONObject2.put("local_time", System.currentTimeMillis() / 1000);
                                        this.f17663a.c().a(entry.getValue());
                                        String[] strArr = {this.f17663a.e().getProfileUri()};
                                        e0 e0Var2 = this.f17663a;
                                        if (e0Var2.f17524d.k.a(strArr, jSONObject2, e0Var2.f17525e) != 200) {
                                            this.f17663a.c().c(entry.getValue());
                                            a((Set<String>) hashSet, false);
                                        } else {
                                            a((Set<String>) hashSet, true);
                                        }
                                    } else {
                                        this.f17663a.f17524d.f17455D.warn(9, "Register to get ssid by temp header failed.", new Object[0]);
                                    }
                                } catch (Throwable th2) {
                                    this.f17663a.f17524d.f17455D.error(9, "Flush failed", th2, new Object[0]);
                                    a((Set<String>) hashSet, false);
                                }
                            }
                        }
                    }
                }
                return true;
        }
    }

    public final void a(b bVar) {
        if (this.f17663a == null) {
            return;
        }
        StringBuilder sbA = com.bytedance.bdtracker.a.a("__profile_");
        sbA.append(bVar.f17672b);
        e4 e4Var = new e4(sbA.toString(), bVar.f17673c.toString());
        ArrayList arrayList = new ArrayList();
        e0 e0Var = this.f17663a;
        e0Var.f17532n.a(e0Var.f17524d, e4Var);
        this.f17663a.b(e4Var);
        arrayList.add(e4Var);
        this.f17663a.c().f18088c.b(arrayList);
        this.f17664b.sendMessageDelayed(this.f17664b.obtainMessage(106), 500L);
    }

    public final void a(int i7, b bVar) {
        if (this.f17663a.f17524d.f17481x) {
            return;
        }
        Handler handler = this.f17664b;
        handler.sendMessage(handler.obtainMessage(i7, bVar));
    }

    public final void a(Set<String> set, boolean z3) {
        if (set == null || set.isEmpty()) {
            return;
        }
        LogUtils.sendJsonFetcher("event_upload_eid", new a(this, set, this.f17663a.f17524d.f17470m, z3));
    }
}
