package com.kwai.network.a;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.c0;
import com.kwai.network.library.adnet.tool.Tool;
import com.kwai.network.sdk.api.SdkConfig;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet<String> f21716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f21717b;

    static {
        HashSet<String> hashSet = new HashSet<>();
        f21716a = hashSet;
        f21717b = false;
        hashSet.add("500000");
        hashSet.add("899998");
    }

    public static String a(@NonNull c0.c cVar) {
        Uri.Builder builderBuildUpon;
        Mac mac;
        Charset charset;
        Uri.Builder builderBuildUpon2 = Uri.parse(cVar.b()).buildUpon();
        String strA = b6.j.a(a(), cVar.b());
        if (cVar.a() == null || cVar.a().isEmpty() || TextUtils.isEmpty(strA)) {
            builderBuildUpon = null;
        } else {
            Uri uriBuild = builderBuildUpon2.build();
            String string = uriBuild.getScheme() + "://" + strA;
            if (!TextUtils.isEmpty(uriBuild.getPath())) {
                StringBuilder sbB = AbstractC4428f.b(string);
                sbB.append(uriBuild.getPath());
                string = sbB.toString();
            }
            builderBuildUpon = Uri.parse(string).buildUpon();
        }
        if (builderBuildUpon != null) {
            builderBuildUpon2 = builderBuildUpon;
        }
        i6 i6Var = i6.f22339a;
        String strC = cVar.c();
        String strA2 = "";
        if (strC == null) {
            strC = "";
        }
        String inputContent = Tool.inputContent(strC);
        String str = C3139f.f22037b.token;
        if (str == null) {
            str = "";
        }
        Intrinsics.checkNotNullExpressionValue(str, "ServiceProvider.getSDKConfig().token ?: \"\"");
        try {
            String strAlgorithm = Tool.algorithm();
            mac = Mac.getInstance(strAlgorithm);
            charset = AbstractC3930a.f34522a;
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            mac.init(new SecretKeySpec(bytes, strAlgorithm));
            Intrinsics.checkNotNullExpressionValue(inputContent, "inputContent");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (inputContent == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes2 = inputContent.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "(this as java.lang.String).getBytes(charset)");
        byte[] bytes3 = mac.doFinal(bytes2);
        Intrinsics.checkNotNullExpressionValue(bytes3, "bytes");
        strA2 = i6Var.a(bytes3);
        u5 u5Var = (u5) cVar;
        u5Var.f23366b.put("sign", strA2);
        Map<String, String> map = u5Var.f23366b;
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builderBuildUpon2.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        return builderBuildUpon2.toString();
    }

    public static void b(@Nullable c0.c cVar) {
        String str;
        if (cVar != null) {
            b6 b6Var = b6.j;
            if (!b6Var.f() || !b6Var.a() || TextUtils.isEmpty(cVar.b()) || cVar.a() == null || cVar.a().size() <= 0) {
                return;
            }
            String hostType = a();
            Intrinsics.checkNotNullParameter(hostType, "hostType");
            gc.a("NetIdcManager", "tryReset2MainHostByChangeModel hostType = " + hostType);
            d6 d6Var = b6Var.d().get(hostType);
            AtomicBoolean atomicBoolean = b6Var.e().get(hostType);
            if (b6Var.c().isEmpty() || d6Var == null || atomicBoolean == null) {
                str = "手动恢复域名，失败，条件校验不合法";
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - d6Var.f21921b;
                if (jElapsedRealtime < 60000 || !atomicBoolean.compareAndSet(false, true)) {
                    str = "interval = " + jElapsedRealtime + " 时间间隔不合法，或者锁持有了，暂时不能尝试回滚域名";
                } else {
                    if (!d6Var.f21920a) {
                        try {
                            try {
                                d6Var.f21920a = true;
                                if (b6Var.b(hostType)) {
                                    b6Var.d().remove(hostType);
                                    gc.a("NetIdcManager", "切换主域名成功了，移除信息记录");
                                } else {
                                    Map<String, d6> mapD = b6Var.d();
                                    d6 d6Var2 = new d6(SystemClock.elapsedRealtime());
                                    d6Var2.f21920a = false;
                                    mapD.put(hostType, d6Var2);
                                    gc.a("NetIdcManager", "切换主域名失败了，更新信息记录");
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            atomicBoolean.set(false);
                            d6Var.f21920a = false;
                            return;
                        } catch (Throwable th) {
                            atomicBoolean.set(false);
                            d6Var.f21920a = false;
                            throw th;
                        }
                    }
                    str = "已经有域名回滚在操作了，不能继续操作这个信息记录了";
                }
            }
            gc.a("NetIdcManager", str);
        }
    }

    public static void c(@Nullable c0.c cVar) {
        ArrayList arrayList;
        String str;
        if (cVar != null) {
            b6 b6Var = b6.j;
            if (!b6Var.f() || !b6Var.a() || TextUtils.isEmpty(cVar.b()) || cVar.a() == null || cVar.a().size() <= 0) {
                return;
            }
            String strA = b6Var.a(a(), cVar.b());
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            String hostType = a();
            Intrinsics.checkNotNullParameter(hostType, "hostType");
            if (strA == null || strA.length() == 0) {
                return;
            }
            gc.d("NetIdcManager", "trySwitchHost hostType = " + hostType + " original = " + strA);
            String str2 = b6Var.b().get(hostType);
            List<String> list = b6Var.c().get(hostType);
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!TextUtils.equals((String) obj, strA)) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList == null || arrayList.isEmpty() || strA.length() <= 0 || str2 == null || str2.length() == 0 || !TextUtils.equals(strA, str2) || !b6Var.e().containsKey(hostType)) {
                str = "存在条件不合法，不能尝试切换域名";
            } else {
                AtomicBoolean atomicBoolean = b6Var.e().get(hostType);
                if (atomicBoolean == null) {
                    return;
                }
                try {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        try {
                            b6Var.b(hostType, (String) arrayList.get(((Y9.e) b6.f21785g.getValue()).c(arrayList.size())));
                            if (b6Var.d().containsKey(hostType) || !Intrinsics.areEqual(hostType, "api")) {
                                gc.a("NetIdcManager", "直接切换，不用备份域名回滚");
                            } else {
                                gc.a("NetIdcManager", "存一份数据，方便后面域名回退");
                                Map<String, d6> mapD = b6Var.d();
                                d6 d6Var = new d6(SystemClock.elapsedRealtime());
                                d6Var.f21920a = false;
                                mapD.put(hostType, d6Var);
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        atomicBoolean.set(false);
                        return;
                    }
                    str = "锁持有了，不能立马修改域名";
                } catch (Throwable th) {
                    atomicBoolean.set(false);
                    throw th;
                }
            }
            gc.a("NetIdcManager", str);
        }
    }

    public static String a() {
        if (f21717b) {
            return "white";
        }
        SdkConfig sdkConfig = C3139f.f22037b;
        if (sdkConfig == null || TextUtils.isEmpty(sdkConfig.appId) || !f21716a.contains(sdkConfig.appId)) {
            return "api";
        }
        f21717b = true;
        return "white";
    }

    @NonNull
    public static String a(c0.c cVar, @NonNull String str) {
        g6 g6VarA;
        if (!TextUtils.isEmpty(str) && cVar != null) {
            u5 u5Var = (u5) cVar;
            if (u5Var.f23365a != null) {
                if (cVar.d() && j6.f22417b.e() && (g6VarA = j6.f22418c.a(u5Var.f23365a.get("SigCrypto-Version"))) != null) {
                    String strB = g6VarA.b(str);
                    if (!TextUtils.isEmpty(strB)) {
                        gc.d("RequestServiceHelper", "KSTE Decrypt success:" + cVar.b() + ":" + strB);
                        return strB;
                    }
                }
                gc.d("RequestServiceHelper", "KSTE not Decrypt:" + cVar.b() + ":" + str);
            }
        }
        return str;
    }

    public static String a(String str, c0.c cVar) {
        String str2;
        if (cVar.d()) {
            g6 g6Var = j6.f22417b;
            if (g6Var.e()) {
                gc.a("RequestServiceHelper", "KSTE tryEncryptRequest");
                if (g6Var.e()) {
                    gc.d("KSTESignDecryptRequestTool", "getCurrentTool newSecurityRequest");
                } else {
                    gc.d("KSTESignDecryptRequestTool", "getCurrentTool defaultSecurityRequest");
                    g6Var = j6.f22416a;
                }
                byte[] bArrC = g6Var.c(cVar.c());
                if (bArrC == null || bArrC.length <= 0) {
                    str2 = "KSTE tryEncryptRequest doEncrypt error";
                } else {
                    String strA = g6Var.a(str);
                    if (!TextUtils.isEmpty(strA)) {
                        u5 u5Var = (u5) cVar;
                        u5Var.f23370f = bArrC;
                        u5Var.f23365a.put("SigCrypto-Version", g6Var.b());
                        return strA;
                    }
                    str2 = "KSTE tryEncryptRequest getEncryptUrl error";
                }
                gc.c("RequestServiceHelper", str2);
            }
        }
        return str;
    }
}
