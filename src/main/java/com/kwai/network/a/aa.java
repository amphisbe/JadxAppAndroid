package com.kwai.network.a;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kwai.network.a.da;
import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u00016Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006\u0012$\b\u0002\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u001f\u0010\u0015J\u0019\u0010 \u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b \u0010\u001cJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010(J!\u0010'\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010*R4\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u0010,\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R0\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010/R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/kwai/network/library/datamonitor/ConditionScript;", "", "mOriginData", "Ljava/util/HashMap;", "", "Lcom/kwai/network/library/datamonitor/bean/CheckPointRuleMap;", "Lkotlin/collections/HashMap;", "mCommonRules", "Lkotlin/Function3;", "Lorg/json/JSONObject;", "LJ9/A;", "mOnErrorDetected", "<init>", "(Ljava/lang/Object;Ljava/util/HashMap;LW9/q;)V", "fieldChain", "ruleName", "", "checkByRule", "(Ljava/lang/Object;Ljava/lang/Object;)I", "", "checkContains", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "script", "Lcom/kwai/network/library/datamonitor/ScriptResult;", "executeScript", "(Ljava/lang/String;)Lcom/kwai/network/library/datamonitor/ScriptResult;", "target", "isNullOrEmpty", "(Ljava/lang/Object;)Z", "timeStart", "timeEnd", "isTimeNotValid", "isUrlNotValid", "log", "(Ljava/lang/String;)V", "key", AppMeasurementSdk.ConditionalUserProperty.VALUE, "record", "(Ljava/lang/String;Ljava/lang/String;)V", "visit", "(Ljava/lang/String;Z)Ljava/lang/Object;", "recordName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "Ljava/util/HashMap;", "mJson", "Lorg/json/JSONObject;", "LW9/q;", "Ljava/lang/Object;", "Lcom/kwai/network/library/neo/TokenFactory;", "mTokenFactory$delegate", "LJ9/g;", "getMTokenFactory", "()Lcom/kwai/network/library/neo/TokenFactory;", "mTokenFactory", "Companion", "dataMonitor_release"}, k = 1, mv = {1, 4, 1})
public final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f21726a = new JSONObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J9.g f21727b = C8.a.l(new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<String, CheckPointRuleMap> f21729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W9.q f21730e;

    public static final class a extends Lambda implements W9.a {
        public a() {
            super(0);
        }

        @Override // W9.a
        public Object invoke() {
            jh jhVar = new jh(jh.f22443d);
            jhVar.a(new r9("log", 1, this));
            jhVar.a(new s9("visit", 1, this));
            jhVar.a(new t9("callOn", 2, this));
            jhVar.a(new u9("isNullOrEmpty", 1, this));
            jhVar.a(new v9("record", 2, this));
            jhVar.a(new w9("checkByRule", 2, this));
            jhVar.a(new x9("isTimeNotValid", 2, this));
            jhVar.a(new y9("contains", 2, this));
            jhVar.a(new z9("isUrlNotValid", 1, this));
            return jhVar;
        }
    }

    public aa(Object obj, HashMap<String, CheckPointRuleMap> map, W9.q qVar) {
        this.f21728c = obj;
        this.f21729d = map;
        this.f21730e = qVar;
    }

    public static /* synthetic */ Object a(aa aaVar, String str, boolean z3, int i7) {
        if ((i7 & 2) != 0) {
            z3 = true;
        }
        return aaVar.a(str, z3);
    }

    public static final /* synthetic */ boolean b(aa aaVar, Object obj, Object obj2) throws JSONException {
        aaVar.getClass();
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        String str3 = str2 != null ? str2 : "";
        Object objA = aaVar.a(str, true);
        if (!(objA instanceof Long)) {
            objA = null;
        }
        Long l9 = (Long) objA;
        if (l9 == null) {
            return true;
        }
        long jLongValue = l9.longValue();
        Object objA2 = aaVar.a(str3, true);
        Long l10 = (Long) (objA2 instanceof Long ? objA2 : null);
        if (l10 == null) {
            return true;
        }
        long jLongValue2 = l10.longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        return jLongValue > jCurrentTimeMillis || jLongValue2 < jCurrentTimeMillis;
    }

    public static final /* synthetic */ boolean a(aa aaVar, Object obj, Object obj2) throws JSONException {
        HashMap<String, CheckPointRuleMap> map;
        CheckPointRuleMap checkPointRuleMap;
        aaVar.getClass();
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str = (String) obj2;
        if (str == null) {
            str = "";
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str2 = (String) obj;
        Object objA = aaVar.a(str2 != null ? str2 : "", true);
        if (!aaVar.a(objA) && (map = aaVar.f21729d) != null && (checkPointRuleMap = map.get(str)) != null) {
            Intrinsics.checkNotNullExpressionValue(checkPointRuleMap, "mCommonRules?.get(rule) ?: return false");
            JSONObject isNotEmpty = q9.a(new q9(null, aaVar.f21729d), objA, checkPointRuleMap, null, 4);
            Intrinsics.checkNotNullParameter(isNotEmpty, "$this$isNotEmpty");
            if (isNotEmpty.length() != 0) {
                u8.a(aaVar.f21726a, isNotEmpty);
                return true;
            }
        }
        return false;
    }

    public final boolean b(Object obj) throws JSONException {
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        Object objA = a(str, true);
        String str2 = (String) (objA instanceof String ? objA : null);
        if (str2 != null) {
            return !(str2.length() != 0 && (u8.b(str2) || u8.c(str2)));
        }
        return true;
    }

    public final da a(String str) {
        this.f21726a.put("script", str);
        if (str != null && str.length() != 0) {
            eh ehVar = new eh();
            ehVar.f22022a = this.f21728c;
            try {
                Object objA = dh.f21957b.a(new kh(str, 0, str.length(), (jh) this.f21727b.getValue()), "eval").a(ehVar, "eval");
                if (!Intrinsics.areEqual(objA, (Object) 1) && !Intrinsics.areEqual(objA, Boolean.TRUE)) {
                    gc.a("ConditionScript", "script:" + str + " misMatch");
                    return new da.b(this.f21726a);
                }
                gc.a("ConditionScript", "script:" + str + " result match");
                return new da.a(this.f21726a);
            } catch (Exception e2) {
                e2.printStackTrace();
                gc.c("ConditionScript", "executeNeoDsl " + e2);
                return new da.a(this.f21726a);
            }
        }
        gc.a("ConditionScript", "not set jsScript so as success");
        return new da.a(this.f21726a);
    }

    public final Object a(String str, boolean z3) throws JSONException {
        gc.a("ConditionScript", str + " find value is start");
        Object obj = this.f21728c;
        Object objB = obj != null ? u8.b(obj, str) : null;
        if (z3) {
            String string = objB != null ? objB.toString() : null;
            JSONObject jSONObject = this.f21726a;
            if (string == null) {
                string = "";
            }
            jSONObject.put(str, string);
        }
        gc.a("ConditionScript", str + " find value is " + objB);
        return objB;
    }

    public final boolean a(Object obj) throws JSONException {
        Object obj2;
        if ((obj instanceof String) && mb.u.F((CharSequence) obj, ".", false)) {
            obj = a((String) obj, true);
        }
        if (obj == null) {
            return true;
        }
        if (!(obj instanceof String)) {
            if (obj instanceof List) {
                return ((List) obj).isEmpty();
            }
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof Set) {
                return ((Set) obj).isEmpty();
            }
            if (!(obj instanceof Long)) {
                obj2 = obj instanceof Integer ? 0 : 0L;
            }
            return Intrinsics.areEqual(obj, obj2);
        }
        if (((CharSequence) obj).length() == 0) {
            return true;
        }
        return false;
    }
}
