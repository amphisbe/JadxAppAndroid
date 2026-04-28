package com.kwai.network.a;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0012B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/kwai/network/library/neo/ref/ItRef;", "Lcom/kwai/network/library/neo/ref/Ref;", "", "name", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kwai/network/library/neo/Context;", "ctx", "", CampaignEx.JSON_KEY_DESC, "eval", "(Lcom/kwai/network/library/neo/Context;Ljava/lang/Object;)Ljava/lang/Object;", "obj", "LJ9/A;", "setValue", "(Lcom/kwai/network/library/neo/Context;Ljava/lang/Object;)V", "Ljava/lang/String;", "Companion", "neoDsl_release"}, k = 1, mv = {1, 4, 1})
public final class mh extends nh {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22734b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f22733d = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final oh f22732c = new a();

    public static final class a implements oh {
        @Override // com.kwai.network.a.oh
        public int a() {
            return 6;
        }

        @Override // com.kwai.network.a.oh
        public nh a(String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            if (mb.u.g0(str, "$", false)) {
                if (str.length() == 1) {
                    return new mh(str, null);
                }
                if (mb.u.g0(str, "$.", false)) {
                    String strSubstring = str.substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    return new mh(str, strSubstring);
                }
            }
            return null;
        }
    }

    public static final class b {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh(String name, String str) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.f22734b = str;
    }

    @Override // com.kwai.network.a.nh, com.kwai.network.a.fh
    public Object a(eh ehVar, Object obj) {
        return qh.f23112a.a(ehVar != null ? ehVar.f22022a : null, this.f22734b);
    }

    @Override // com.kwai.network.a.nh
    public void b(eh ehVar, Object obj) {
        Object obj2;
        if (ehVar == null || (obj2 = ehVar.f22022a) == null) {
            return;
        }
        String str = this.f22734b;
        if (obj2 instanceof ph) {
            ph phVar = (ph) obj2;
            if (phVar.a()) {
                phVar.a(str, obj);
                return;
            }
        }
        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj2, "can't set path for "));
    }
}
