package com.mbridge.msdk.mbbid.common.middle;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbbid.out.BidListennning;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.ss.texturerender.TextureRenderKeys;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26362c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BidListennning f26364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BidResponsedEx f26365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f26366g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f26368i;
    private long j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f26369l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f26367h = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f26363d = com.mbridge.msdk.foundation.controller.c.m().d();

    public b(String str, String str2, String str3) {
        this.f26360a = str;
        this.f26361b = str2;
        this.f26362c = str3;
    }

    public void b(boolean z3) {
        this.k = z3;
    }

    public void b(int i7) {
        this.f26369l = i7;
    }

    public class a extends com.mbridge.msdk.mbbid.common.middle.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f26370b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3) {
            super(str, str2);
            this.f26370b = str3;
        }

        @Override // com.mbridge.msdk.mbbid.common.net.c
        public void a(BidResponsedEx bidResponsedEx) {
            b.this.f26367h = false;
            b.this.f26365f = bidResponsedEx;
            com.mbridge.msdk.mbbid.common.report.a.a(b.this.f26363d, b.this.f26361b, bidResponsedEx.getBidId(), this.f26370b, bidResponsedEx.getBidToken());
            b.this.a(bidResponsedEx);
        }

        @Override // com.mbridge.msdk.mbbid.common.net.c
        public void a(int i7, String str) {
            b.this.f26367h = false;
            com.mbridge.msdk.mbbid.common.report.a.a(b.this.f26363d, b.this.f26361b, str, this.f26370b);
            b.this.a(str);
        }
    }

    public void b(long j) {
        this.j = j;
    }

    public void a(int i7) {
        this.f26366g = i7;
    }

    public void a(long j) {
        this.f26368i = j;
    }

    public void a(boolean z3) {
        try {
            if (!this.f26367h) {
                this.f26367h = true;
                if (this.f26363d == null) {
                    a("context is null");
                }
                com.mbridge.msdk.mbbid.common.net.a aVar = new com.mbridge.msdk.mbbid.common.net.a(this.f26363d);
                e eVar = new e();
                String strB = com.mbridge.msdk.foundation.controller.c.m().b();
                eVar.a(MBridgeConstans.APP_ID, strB);
                eVar.a("sign", SameMD5.getMD5(strB + com.mbridge.msdk.foundation.controller.c.m().c()));
                eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, this.f26361b);
                if (TextUtils.isEmpty(this.f26360a)) {
                    this.f26360a = "";
                }
                eVar.a(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER, this.f26360a);
                if (com.mbridge.msdk.util.b.a()) {
                    eVar.a("install_ids", c.a());
                }
                eVar.a("bid_floor", this.f26362c);
                eVar.a(e.f25664h, u0.a(this.f26363d, this.f26361b));
                eVar.a(e.f25663g, com.mbridge.msdk.foundation.same.buffer.b.a(this.f26361b, ""));
                String str = "1";
                eVar.a("req_type", this.k ? "1" : "2");
                eVar.a(AdUnitActivity.EXTRA_ORIENTATION, l0.F(this.f26363d) + "");
                int i7 = this.f26366g;
                if (i7 == 296) {
                    if (this.f26368i > 0 && this.j > 0) {
                        eVar.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, this.j + TextureRenderKeys.KEY_IS_X + this.f26368i);
                        try {
                            Method method = BannerUtils.class.getMethod("getCloseIds", String.class);
                            if (method.invoke(null, this.f26361b) instanceof String) {
                                eVar.a("close_id", method.invoke(null, this.f26361b).toString());
                            }
                        } catch (Exception unused) {
                            a("banner module is miss");
                            return;
                        }
                    } else {
                        a("bid required param is missing or error");
                        return;
                    }
                } else if (i7 == 297) {
                    if (this.f26368i > 0 && this.j > 0) {
                        eVar.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, this.j + TextureRenderKeys.KEY_IS_X + this.f26368i);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this.f26369l);
                        sb2.append("");
                        eVar.a(AdUnitActivity.EXTRA_ORIENTATION, sb2.toString());
                    } else {
                        a("ad display area is too small");
                        return;
                    }
                } else if (i7 != 298) {
                    if (!z3) {
                        str = "0";
                    }
                    eVar.a("rw_plus", str);
                } else if (this.f26368i > 0 && this.j > 0) {
                    eVar.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, this.j + TextureRenderKeys.KEY_IS_X + this.f26368i);
                } else {
                    a("bid required param is missing or error");
                    return;
                }
                String md5 = SameMD5.getMD5(u0.d());
                eVar.a(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
                a aVar2 = new a(this.f26360a, this.f26361b, md5);
                aVar2.setUnitId(this.f26361b);
                aVar2.setPlacementId(this.f26360a);
                aVar.get(1, d.h().a(false, ""), eVar, aVar2, "bid_request", 30000L);
                return;
            }
            a("current unit is biding");
        } catch (Throwable th) {
            a(th.getMessage());
        }
    }

    public void a(BidListennning bidListennning) {
        this.f26364e = bidListennning;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        BidListennning bidListennning = this.f26364e;
        if (bidListennning != null) {
            bidListennning.onFailed(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BidResponsed bidResponsed) {
        BidListennning bidListennning = this.f26364e;
        if (bidListennning != null) {
            bidListennning.onSuccessed(bidResponsed);
        }
    }
}
