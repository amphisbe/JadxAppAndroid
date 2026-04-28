package com.example.shortsky.common.language;

import J9.j;
import K9.F;
import T3.l;
import U3.f;
import U3.g;
import U3.h;
import ba.z;
import com.applovin.impl.N;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR/\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/example/shortsky/common/language/LanUtil;", "", "<init>", "()V", "", "time", "", "", "map", "LJ9/A;", "handleData", "(JLjava/util/Map;)V", "LAN_TIME", "J", "Lcom/example/shortsky/common/language/b;", "<set-?>", "lan$delegate", "LT3/l;", "getLan", "()Lcom/example/shortsky/common/language/b;", "setLan", "(Lcom/example/shortsky/common/language/b;)V", "lan", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLanUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanUtil.kt\ncom/example/shortsky/common/language/LanUtil\n+ 2 MmkvKtx.kt\ncom/example/shortsky/common/ktx/MmkvKtxKt\n*L\n1#1,97:1\n91#2,8:98\n*S KotlinDebug\n*F\n+ 1 LanUtil.kt\ncom/example/shortsky/common/language/LanUtil\n*L\n25#1:98,8\n*E\n"})
public final class LanUtil {
    static final /* synthetic */ z[] $$delegatedProperties = {N.c(LanUtil.class, "lan", "getLan()Lcom/example/shortsky/common/language/LanModel;", 0)};
    public static final LanUtil INSTANCE;
    private static final long LAN_TIME = 1735179453;

    /* JADX INFO: renamed from: lan$delegate, reason: from kotlin metadata */
    private static final l lan;

    static {
        LanUtil lanUtil = new LanUtil();
        INSTANCE = lanUtil;
        lan = new l(c.f19209a, d.f19210a);
        if (lanUtil.getLan() == null) {
            LinkedHashMap linkedHashMapD = F.D(new j("en_us", U3.a.f7763a), new j("ja_jp", U3.c.f7765a), new j("ko_kr", U3.d.f7766a), new j("th_th", f.f7768a), new j("vi_vn", g.f7769a), new j("id_id", U3.b.f7764a), new j("pt_br", U3.e.f7767a));
            if (Intrinsics.areEqual("com.example.dramasdk", com.example.shortsky.b.a().getPackageName())) {
                linkedHashMapD.put("zh_cn", h.f7770a);
            }
            lanUtil.setLan(new b(LAN_TIME, linkedHashMapD));
        }
    }

    private LanUtil() {
    }

    public final b getLan() {
        return (b) lan.a(this, $$delegatedProperties[0]);
    }

    public final void handleData(long time, Map<String, ? extends Map<String, String>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (map.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Map<String, String>> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        setLan(new b(time, linkedHashMap));
    }

    public final void setLan(b bVar) {
        lan.b(this, $$delegatedProperties[0], bVar);
    }
}
