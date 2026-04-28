package f4;

import E4.C0405c;
import E4.b0;
import android.animation.ValueAnimator;
import com.example.shortsky.Config;
import com.example.shortsky.model.VideoRewardConfig;
import com.example.shortsky.model.VideoRewardModel;
import com.example.shortsky.model.VideoRewardRecordModel;
import com.hjq.toast.Toaster;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f31841a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f31842b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f31843c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static VideoRewardConfig f31844d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static VideoRewardConfig.RewardConfig f31845e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f31846f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static float f31847g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f31848h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f31849i = false;
    public static boolean j = false;
    public static x0 k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f31850l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final J9.n f31851m = C8.a.l(new C0405c(28));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ValueAnimator f31852n;

    static {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1000);
        valueAnimatorOfInt.setDuration(f31846f * 1000);
        valueAnimatorOfInt.setRepeatMode(1);
        valueAnimatorOfInt.setRepeatCount(-1);
        valueAnimatorOfInt.addUpdateListener(new C3445K());
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        valueAnimatorOfInt.addListener(new C3448N());
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "apply(...)");
        f31852n = valueAnimatorOfInt;
        AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new C3446L(2, null), 3);
    }

    public static final void a() {
        Object next;
        Collection<Long> collectionValues = Config.INSTANCE.getVideoRewardRecordData().getMap().values();
        Intrinsics.checkNotNullParameter(collectionValues, "<this>");
        Iterator<T> it = collectionValues.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += ((Number) it.next()).longValue();
        }
        long j9 = jLongValue / ((long) 1000);
        VideoRewardConfig videoRewardConfig = f31844d;
        Intrinsics.checkNotNull(videoRewardConfig);
        List<VideoRewardConfig.RewardConfig> configList = videoRewardConfig.getConfigList();
        Iterator<T> it2 = configList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            } else {
                next = it2.next();
                if (((VideoRewardConfig.RewardConfig) next).getTime() >= j9) {
                    break;
                }
            }
        }
        VideoRewardConfig.RewardConfig rewardConfig = (VideoRewardConfig.RewardConfig) next;
        if (rewardConfig == null) {
            rewardConfig = (VideoRewardConfig.RewardConfig) K9.t.L0(configList);
        }
        VideoRewardConfig.RewardConfig rewardConfig2 = f31845e;
        if (rewardConfig2 == null || rewardConfig.getTime() != rewardConfig2.getTime()) {
            f31845e = rewardConfig;
            f31846f = rewardConfig.getLapTime();
            f31852n.setDuration(r1 * 1000);
            f31847g = rewardConfig.getCoinsMilliseconds();
        }
    }

    public static void b() {
        AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new C3449O(2, null), 3);
    }

    public static boolean c(boolean z3) {
        long j9 = f31841a;
        int i7 = f31842b;
        int i9 = f31843c;
        Config config = Config.INSTANCE;
        VideoRewardRecordModel videoRewardRecordData = config.getVideoRewardRecordData();
        boolean zIsRewardClaimed = videoRewardRecordData.isRewardClaimed(j9, i7, ((long) i9) * ((long) 1000));
        config.setVideoRewardRecordData(videoRewardRecordData);
        if (zIsRewardClaimed) {
            g();
            if (!f31849i && z3 && !j) {
                Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("darams_reward_tips"));
                f31849i = true;
            }
        }
        return zIsRewardClaimed;
    }

    public static void d(boolean z3) {
        if (f31850l) {
            b0 b0Var = b0.f2232a;
            if (b0.k()) {
                return;
            }
            Config config = Config.INSTANCE;
            VideoRewardRecordModel videoRewardRecordData = config.getVideoRewardRecordData();
            boolean zCheckTime = videoRewardRecordData.checkTime();
            config.setVideoRewardRecordData(videoRewardRecordData);
            if ((zCheckTime || f31844d == null || z3) && k == null) {
                x0 x0VarW = AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new P(2, null), 3);
                k = x0VarW;
                x0VarW.k(new W3.a(24));
            }
        }
    }

    public static VideoRewardModel e() {
        return (VideoRewardModel) f31851m.getValue();
    }

    public static int f() {
        Config config = Config.INSTANCE;
        VideoRewardRecordModel videoRewardRecordData = config.getVideoRewardRecordData();
        config.setVideoRewardRecordData(videoRewardRecordData);
        return (int) videoRewardRecordData.getTotalReward();
    }

    public static void g() {
        AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new Q(2, null), 3);
    }

    public static void h(long j9, int i7, int i9) {
        f31841a = j9;
        f31842b = i7;
        f31843c = i9 - 5;
        d(false);
        if (f31844d != null) {
            float coins = e().getCoins();
            Intrinsics.checkNotNull(f31844d);
            if (coins >= r1.getCoinsMax() || c(true) || f31848h) {
                return;
            }
            ValueAnimator valueAnimator = f31852n;
            if (valueAnimator.isPaused()) {
                valueAnimator.resume();
            } else {
                valueAnimator.start();
            }
            f31848h = true;
        }
    }
}
