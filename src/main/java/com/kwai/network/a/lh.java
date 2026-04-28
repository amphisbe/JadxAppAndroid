package com.kwai.network.a;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/kwai/network/library/neo/ref/ConstantRef;", "Lcom/kwai/network/library/neo/ref/Ref;", "", "name", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/kwai/network/library/neo/Context;", "ctx", CampaignEx.JSON_KEY_DESC, "eval", "(Lcom/kwai/network/library/neo/Context;Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/lang/Object;", "Companion", "neoDsl_release"}, k = 1, mv = {1, 4, 1})
public final class lh extends nh {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, lh> f22641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oh f22642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final lh f22643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final lh f22644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final lh f22645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final lh f22646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f22647i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f22648b;

    public static final class a implements oh {
        @Override // com.kwai.network.a.oh
        public int a() {
            return 5;
        }

        @Override // com.kwai.network.a.oh
        public nh a(String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            return lh.f22641c.get(str);
        }
    }

    public static final class b {
        public final void a(lh c5) {
            Intrinsics.checkNotNullParameter(c5, "c");
            lh.f22641c.put(c5.f22854a, c5);
        }
    }

    static {
        b bVar = new b();
        f22647i = bVar;
        f22641c = new HashMap<>();
        f22642d = new a();
        lh lhVar = new lh("null", null);
        f22643e = lhVar;
        lh lhVar2 = new lh("nil", null);
        f22644f = lhVar2;
        lh lhVar3 = new lh("true", Boolean.TRUE);
        f22645g = lhVar3;
        lh lhVar4 = new lh("false", Boolean.FALSE);
        f22646h = lhVar4;
        bVar.a(lhVar);
        bVar.a(lhVar2);
        bVar.a(lhVar3);
        bVar.a(lhVar4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh(String name, Object obj) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.f22648b = obj;
    }

    @Override // com.kwai.network.a.nh, com.kwai.network.a.fh
    public Object a(eh ehVar, Object obj) {
        return this.f22648b;
    }
}
