package com.mbridge.msdk.foundation.controller.authoritycontroller;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.e;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.OnCompletionListener;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f25152h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f25153i = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected AuthorityInfoBean f25155b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f25160g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<String> f25154a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25156c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25157d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25158e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25159f = "";

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OnCompletionListener f25162b;

        public a(Context context, OnCompletionListener onCompletionListener) {
            this.f25161a = context;
            this.f25162b = onCompletionListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f25161a);
            this.f25162b.onCompletion();
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.authoritycontroller.b$b, reason: collision with other inner class name */
    public class C0210b implements e.a {
        public C0210b() {
        }

        @Override // com.mbridge.msdk.foundation.controller.e.a
        public void a() {
            b.this.k();
        }
    }

    public b() {
        h();
    }

    public static void b(boolean z3) {
        f25153i = z3;
    }

    public static boolean i() {
        return f25152h;
    }

    public static boolean j() {
        return f25153i;
    }

    /* JADX INFO: Access modifiers changed from: private */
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
    public void k() {
        boolean zC = this.f25160g.c();
        b(this.f25160g.b());
        d(zC ? 1 : 2);
        this.f25155b.authDeviceIdStatus(zC ? 1 : 0);
    }

    public abstract int a(g gVar, String str);

    public int c() {
        return this.f25157d;
    }

    public int d() {
        return this.f25158e;
    }

    public int e() {
        return this.f25156c;
    }

    public String f() {
        return this.f25159f;
    }

    public String g() {
        JSONArray jSONArray = new JSONArray();
        g gVarC = h.b().c();
        for (int i7 = 0; i7 < this.f25154a.size(); i7++) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("keyname", String.valueOf(this.f25154a.get(i7)));
                jSONObject.put("client_status", a(this.f25154a.get(i7)));
                jSONObject.put("server_status", a(gVarC, this.f25154a.get(i7)));
                jSONArray.put(jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    public void h() {
        AuthorityInfoBean authorityInfoBean = new AuthorityInfoBean();
        this.f25155b = authorityInfoBean;
        try {
            authorityInfoBean.authGenDataStatus(1);
            this.f25155b.authDeviceIdStatus(1);
            this.f25155b.authSerialIdStatus(1);
            this.f25155b.authOtherDataStatus(1);
            this.f25154a.add(MBridgeConstans.AUTHORITY_GENERAL_DATA);
            this.f25154a.add(MBridgeConstans.AUTHORITY_DEVICE_ID);
            this.f25154a.add(MBridgeConstans.AUTHORITY_SERIAL_ID);
            this.f25154a.add(MBridgeConstans.AUTHORITY_OTHER);
        } catch (Exception e2) {
            p0.b("SDKAuthorityController", e2.getMessage());
        }
    }

    private void d(int i7) {
        this.f25156c = i7 != 1 ? 2 : 1;
    }

    public boolean b() {
        int i7 = this.f25156c;
        return i7 == 1 || i7 == 3;
    }

    public void c(int i7) {
        this.f25158e = i7;
    }

    public static void a(boolean z3) {
        f25152h = z3;
    }

    public void b(int i7) {
        this.f25157d = i7;
    }

    private void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f25159f = str;
    }

    public AuthorityInfoBean a() {
        AuthorityInfoBean authorityInfoBean = this.f25155b;
        if (authorityInfoBean != null) {
            return authorityInfoBean;
        }
        AuthorityInfoBean authorityInfoBean2 = new AuthorityInfoBean();
        authorityInfoBean2.a(1);
        return authorityInfoBean2;
    }

    public void a(int i7) {
        this.f25156c = i7 != 1 ? 2 : 1;
        if (this.f25155b != null) {
            d(i7);
        }
    }

    public void a(Context context, OnCompletionListener onCompletionListener) {
        if (onCompletionListener != null) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(context, onCompletionListener));
        } else {
            a(context);
        }
    }

    public int a(String str) {
        AuthorityInfoBean authorityInfoBean;
        try {
            if (TextUtils.isEmpty(str) || (authorityInfoBean = this.f25155b) == null) {
                return 0;
            }
            return authorityInfoBean.getStatusByKey(str);
        } catch (Exception e2) {
            p0.b("SDKAuthorityController", e2.getMessage());
            return 0;
        }
    }

    public void a(String str, int i7) {
        if (TextUtils.isEmpty(str) || this.f25155b == null) {
            return;
        }
        str.getClass();
        switch (str) {
            case "authority_serial_id":
                this.f25155b.authSerialIdStatus(i7);
                break;
            case "authority_all_info":
                this.f25155b.a(i7);
                break;
            case "authority_device_id":
                this.f25155b.authDeviceIdStatus(i7);
                break;
            case "authority_general_data":
                this.f25155b.authGenDataStatus(i7);
                break;
            case "authority_other":
                this.f25155b.authOtherDataStatus(i7);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context) {
        try {
            if (this.f25160g == null) {
                e eVar = new e(context);
                this.f25160g = eVar;
                eVar.a(new C0210b());
            }
            k();
        } catch (Throwable th) {
            p0.b("SDKAuthorityController", th.getMessage());
        }
    }
}
