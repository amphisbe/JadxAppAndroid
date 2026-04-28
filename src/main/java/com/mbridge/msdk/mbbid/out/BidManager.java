package com.mbridge.msdk.mbbid.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.authoritycontroller.c;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbbid.common.middle.b;
import com.ss.ttm.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class BidManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f26378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BidListennning f26379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26380c;

    public BidManager(String str, String str2) {
        this(str, str2, "0");
    }

    private void a(String str) {
        BidListennning bidListennning = this.f26379b;
        if (bidListennning != null) {
            bidListennning.onFailed(str);
        }
    }

    public static String getBuyerUid(Context context) {
        if (com.mbridge.msdk.util.b.a()) {
            try {
                c.c(true);
            } catch (Throwable th) {
                p0.b("BidManager", th.getMessage());
            }
        }
        return com.mbridge.msdk.mbbid.common.b.a(context, "");
    }

    public void bid() {
        b bVar = this.f26378a;
        if (bVar != null) {
            bVar.a(this.f26380c);
        } else {
            a("you need init the class :BidManager");
        }
    }

    public void setBidListener(BidListennning bidListennning) {
        this.f26379b = bidListennning;
        b bVar = this.f26378a;
        if (bVar != null) {
            bVar.a(bidListennning);
        }
    }

    public void setRewardPlus(boolean z3) {
        this.f26380c = z3;
    }

    public BidManager(String str, String str2, String str3) {
        this.f26380c = false;
        this.f26378a = new b(str, str2, str3);
    }

    public <T extends CommonBidRequestParams> BidManager(T t10) {
        this(t10 == null ? "" : t10.getmPlacementId(), t10 == null ? "" : t10.getmUnitId(), t10 != null ? t10.getmFloorPrice() : "");
        if (t10 instanceof BannerBidRequestParams) {
            BannerBidRequestParams bannerBidRequestParams = (BannerBidRequestParams) t10;
            this.f26378a.a(bannerBidRequestParams.getHeight());
            this.f26378a.b(bannerBidRequestParams.getWidth());
            this.f26378a.a(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL);
            if (t10 instanceof SplashBidRequestParams) {
                SplashBidRequestParams splashBidRequestParams = (SplashBidRequestParams) t10;
                this.f26378a.b(splashBidRequestParams.a());
                this.f26378a.b(splashBidRequestParams.getOrientation());
                this.f26378a.a(MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT);
                return;
            }
            return;
        }
        if (t10 instanceof AdvancedNativeBidRequestParams) {
            AdvancedNativeBidRequestParams advancedNativeBidRequestParams = (AdvancedNativeBidRequestParams) t10;
            this.f26378a.a(advancedNativeBidRequestParams.getHeight());
            this.f26378a.b(advancedNativeBidRequestParams.getWidth());
            this.f26378a.a(MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX);
        }
    }

    public static String getBuyerUid(Context context, String str) {
        if (com.mbridge.msdk.util.b.a()) {
            try {
                c.c(true);
            } catch (Throwable th) {
                p0.b("BidManager", th.getMessage());
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        return com.mbridge.msdk.mbbid.common.b.a(context, str);
    }

    public static String getBuyerUid(Context context, Map<String, String> map) {
        if (com.mbridge.msdk.util.b.a()) {
            try {
                c.c(true);
            } catch (Throwable th) {
                p0.b("BidManager", th.getMessage());
            }
        }
        return com.mbridge.msdk.mbbid.common.b.a(context, map);
    }
}
