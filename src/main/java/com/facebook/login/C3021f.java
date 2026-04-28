package com.facebook.login;

import com.bytedance.vodsetting.Module;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.login.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3021f implements com.facebook.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f19831b;

    public /* synthetic */ C3021f(k kVar, int i7) {
        this.f19830a = i7;
        this.f19831b = kVar;
    }

    @Override // com.facebook.z
    public final void a(com.facebook.F response) {
        switch (this.f19830a) {
            case 0:
                k this$0 = this.f19831b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(response, "response");
                if (!this$0.f19850I.get()) {
                    com.facebook.t tVar = response.f19417c;
                    if (tVar != null) {
                        int i7 = tVar.f19944c;
                        if (i7 == 1349174 || i7 == 1349172) {
                            this$0.p();
                        } else if (i7 == 1349152) {
                            i iVar = this$0.f19853L;
                            if (iVar != null) {
                                T4.b bVar = T4.b.f7579a;
                                T4.b.a(iVar.f19841b);
                            }
                            r rVar = this$0.f19856O;
                            if (rVar == null) {
                                this$0.l();
                            } else {
                                this$0.r(rVar);
                            }
                        } else if (i7 != 1349173) {
                            com.facebook.p pVar = tVar.f19950i;
                            if (pVar == null) {
                                pVar = new com.facebook.p();
                            }
                            this$0.m(pVar);
                        } else {
                            this$0.l();
                        }
                    } else {
                        try {
                            JSONObject jSONObject = response.f19416b;
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            String string = jSONObject.getString("access_token");
                            Intrinsics.checkNotNullExpressionValue(string, "resultObject.getString(\"access_token\")");
                            this$0.n(string, jSONObject.getLong("expires_in"), Long.valueOf(jSONObject.optLong("data_access_expiration_time")));
                        } catch (JSONException e2) {
                            this$0.m(new com.facebook.p(e2));
                            return;
                        }
                    }
                    break;
                }
                break;
            default:
                k this$02 = this.f19831b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(response, "response");
                if (!this$02.f19854M) {
                    com.facebook.t tVar2 = response.f19417c;
                    if (tVar2 != null) {
                        com.facebook.p pVar2 = tVar2.f19950i;
                        if (pVar2 == null) {
                            pVar2 = new com.facebook.p();
                        }
                        this$02.m(pVar2);
                    } else {
                        JSONObject jSONObject2 = response.f19416b;
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        i iVar2 = new i();
                        try {
                            String string2 = jSONObject2.getString("user_code");
                            iVar2.f19841b = string2;
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String str = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{string2}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
                            iVar2.f19840a = str;
                            iVar2.f19842c = jSONObject2.getString(Module.ResponseKey.Code);
                            iVar2.f19843d = jSONObject2.getLong("interval");
                            this$02.q(iVar2);
                        } catch (JSONException e10) {
                            this$02.m(new com.facebook.p(e10));
                        }
                    }
                    break;
                }
                break;
        }
    }
}
