package com.bytedance.bdtracker;

import com.bytedance.bdtracker.p;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.vodsetting.Module;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u001aB\u0007¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/bytedance/applog/alink/model/ApiResponse;", "Lcom/bytedance/applog/alink/model/BaseData;", "T", "", "<init>", "()V", "", Module.ResponseKey.Code, "I", "getCode", "()I", "setCode", "(I)V", "data", "Lcom/bytedance/applog/alink/model/BaseData;", "getData", "()Lcom/bytedance/applog/alink/model/BaseData;", "setData", "(Lcom/bytedance/applog/alink/model/BaseData;)V", "", PglCryptUtils.KEY_MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "Companion", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
public final class m<T extends p> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f17752c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f17753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f17754b;

    public final T a() {
        return this.f17754b;
    }

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final <T extends p> m<T> a(Throwable throwable) {
            String strN;
            Intrinsics.checkParameterIsNotNull(throwable, "throwable");
            m<T> mVar = new m<>();
            if (throwable instanceof f3) {
                strN = "DDL request timeout";
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(throwable);
                sb2.append(" message:");
                strN = Z1.a.n(sb2, throwable);
            }
            mVar.f17753a = strN;
            return mVar;
        }

        public final <T extends p> m<T> a(String str, Class<T> clazz) {
            Intrinsics.checkParameterIsNotNull(clazz, "clazz");
            JSONObject jSONObject = new JSONObject(str);
            m<T> mVar = new m<>();
            jSONObject.optInt(Module.ResponseKey.Code);
            mVar.f17753a = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
            mVar.f17754b = (T) p.f17863a.a(jSONObject.optJSONObject("data"), clazz);
            return mVar;
        }
    }
}
