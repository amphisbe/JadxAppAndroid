package com.mbridge.msdk.videocommon.download;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicBoolean f30399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f30400b;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final j f30401a = new j();
    }

    public static j a() {
        return b.f30401a;
    }

    public boolean b(int i7) {
        if (MBridgeConstans.DEBUG) {
            p0.c("RewardVideoRefactorManager", "isRewardVideoRefactor adType: " + i7 + ", key: REWARD_VIDEO_REFACTOR_FOR_LOAD");
        }
        if (i7 != 94 && i7 != 287) {
            return false;
        }
        AtomicBoolean atomicBoolean = this.f30399a;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        try {
            this.f30399a = new AtomicBoolean(r0.a().a("r_v_r_f_l", false));
        } catch (Exception e2) {
            this.f30399a = new AtomicBoolean(false);
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardVideoRefactorManager", "isRewardVideoRefactor error: " + e2.getMessage());
            }
        }
        return this.f30399a.get();
    }

    private j() {
    }

    public boolean a(int i7) {
        if (MBridgeConstans.DEBUG) {
            p0.c("RewardVideoRefactorManager", "isRewardVideoRefactor adType: " + i7 + ", key: REWARD_VIDEO_REFACTOR_FOR_CAMPAIGN_REQUEST");
        }
        if (i7 != 94 && i7 != 287) {
            return false;
        }
        AtomicBoolean atomicBoolean = this.f30400b;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        try {
            this.f30400b = new AtomicBoolean(r0.a().a("r_v_r_f_c_r", false));
        } catch (Exception e2) {
            this.f30400b = new AtomicBoolean(false);
            if (MBridgeConstans.DEBUG) {
                p0.b("RewardVideoRefactorManager", "isRewardVideoRefactor error: " + e2.getMessage());
            }
        }
        return this.f30400b.get();
    }
}
