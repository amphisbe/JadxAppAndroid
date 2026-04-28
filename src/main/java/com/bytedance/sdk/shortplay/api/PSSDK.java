package com.bytedance.sdk.shortplay.api;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.shortplay.a.f;
import com.bytedance.sdk.shortplay.a.l;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.kwai.network.sdk.event.AllianceConstants;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.Resolution;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PSSDK {
    public static final int PLAYBACK_STATE_PAUSE = 2;
    public static final int PLAYBACK_STATE_PLAY = 1;

    public interface ActionResultListener {
        void onFail(ErrorInfo errorInfo);

        void onSuccess();
    }

    public interface AdCustomProvider {
        List<Integer> getDetailDrawAdPositions();

        DrawAdProvider getDrawAdProvider();
    }

    public interface CategoryListResultListener extends f.b<ShortPlay.ShortPlayCategory> {
        @Override // com.bytedance.sdk.shortplay.a.f.b
        void onFail(ErrorInfo errorInfo);

        @Override // com.bytedance.sdk.shortplay.a.f.b
        void onSuccess(FeedListLoadResult<ShortPlay.ShortPlayCategory> feedListLoadResult);
    }

    public static class Config {
        public final String appId;
        public final boolean autoInitVideoPlayer;
        public final boolean debug;
        public final String licenseAssertPath;
        public final String securityKey;
        public final String userId;
        public final String vodAppId;

        public static class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f19047a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f19048b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f19049c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private String f19050d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private String f19051e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private String f19052f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private boolean f19053g = true;

            public Builder appId(String str) {
                this.f19047a = str;
                return this;
            }

            public Builder autoInitVideoPlayer(boolean z3) {
                this.f19053g = z3;
                return this;
            }

            public Config build() {
                return new Config(this, (byte) 0);
            }

            public Builder debug(boolean z3) {
                this.f19049c = z3;
                return this;
            }

            public Builder licenseAssertPath(String str) {
                this.f19048b = str;
                return this;
            }

            public Builder securityKey(String str) {
                this.f19051e = str;
                return this;
            }

            public Builder userId(String str) {
                this.f19050d = str;
                return this;
            }

            public Builder vodAppId(String str) {
                this.f19052f = str;
                return this;
            }
        }

        private Config(Builder builder) {
            this.appId = builder.f19047a;
            this.licenseAssertPath = builder.f19048b;
            this.debug = builder.f19049c;
            this.userId = builder.f19050d;
            this.securityKey = builder.f19051e;
            this.vodAppId = builder.f19052f;
            this.autoInitVideoPlayer = builder.f19053g;
        }

        public /* synthetic */ Config(Builder builder, byte b8) {
            this(builder);
        }
    }

    public enum ControlStatus {
        Normal,
        Selected
    }

    public enum ControlViewType {
        Like(1),
        Collect(2),
        Share(3),
        Loading(4),
        ERROR_PAGE(5),
        CUSTOM(99);

        public final int type;

        ControlViewType(int i7) {
            this.type = i7;
        }
    }

    public static class DetailPageConfig {
        public static final int TEXT_POS_BOTTOM_DESC = 3;
        public static final int TEXT_POS_BOTTOM_TITLE = 2;
        public static final int TEXT_POS_TOP_TITLE = 1;
        public final AdCustomProvider adCustomProvider;
        public final boolean autoPlayNextEnable;
        public final ShortPlayDetailPageCloseListener closeListener;
        public final Drawable defaultCoverImage;
        public boolean displayBottomView;
        public int displayMode;
        public final boolean displayProgressBar;
        public final boolean hideLeftTopCloseAndTitle;
        public final long idleTimeMs;
        public final boolean playSingleItem;
        public int startPlayAtTimeSeconds;
        public int startPlayIndex;
        public final SparseIntArray textColors;
        public final SparseIntArray textSizes;
        public final SparseArray<Typeface> textTypeFaces;
        public final SparseBooleanArray textVisibility;
        public final IClickInterceptor videoClickInterceptor;
        public final int videoProgressBarMarginToBottom;

        public static class Builder {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private IClickInterceptor f19060e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private long f19061f;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f19063h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private ShortPlayDetailPageCloseListener f19064i;
            private boolean j;
            private boolean k;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private AdCustomProvider f19066m;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f19069p;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private Drawable f19071r;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final SparseIntArray f19056a = new SparseIntArray();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final SparseIntArray f19057b = new SparseIntArray();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final SparseArray<Typeface> f19058c = new SparseArray<>();

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final SparseBooleanArray f19059d = new SparseBooleanArray();

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f19062g = 1;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f19065l = 0;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private boolean f19067n = true;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private int f19068o = 0;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private boolean f19070q = true;

            public Builder adCustomProvider(AdCustomProvider adCustomProvider) {
                this.f19066m = adCustomProvider;
                return this;
            }

            public DetailPageConfig build() {
                return new DetailPageConfig(this);
            }

            public Builder displayBottomExtraView(boolean z3) {
                this.f19067n = z3;
                return this;
            }

            public Builder displayProgressBar(boolean z3) {
                this.f19070q = z3;
                return this;
            }

            public Builder displayTextColor(int i7, int i9) {
                this.f19057b.put(i7, i9);
                return this;
            }

            public Builder displayTextFont(int i7, Typeface typeface) {
                this.f19058c.put(i7, typeface);
                return this;
            }

            public Builder displayTextSize(int i7, int i9) {
                this.f19056a.put(i7, i9);
                return this;
            }

            public Builder displayTextVisibility(int i7, boolean z3) {
                this.f19059d.put(i7, z3);
                return this;
            }

            public Builder enableAutoPlayNext(boolean z3) {
                this.j = z3;
                return this;
            }

            public Builder enableImmersiveMode(long j) {
                this.f19061f = j;
                return this;
            }

            public Builder hideLeftTopCloseAndTitle(boolean z3, ShortPlayDetailPageCloseListener shortPlayDetailPageCloseListener) {
                this.f19063h = z3;
                this.f19064i = shortPlayDetailPageCloseListener;
                return this;
            }

            public Builder playSingleItem(boolean z3) {
                this.k = z3;
                return this;
            }

            public Builder progressBarMarginToBottom(int i7) {
                if (i7 < 0) {
                    i7 = 0;
                }
                this.f19065l = i7;
                return this;
            }

            public Builder setDefaultCoverImage(Drawable drawable) {
                this.f19071r = drawable;
                return this;
            }

            public Builder setVideoClickInterceptor(IClickInterceptor iClickInterceptor) {
                this.f19060e = iClickInterceptor;
                return this;
            }

            public Builder setVideoDisplayMode(int i7) {
                this.f19068o = i7;
                return this;
            }

            public Builder startPlayAtTimeSeconds(int i7) {
                if (i7 >= 0) {
                    this.f19069p = i7;
                }
                return this;
            }

            public Builder startPlayIndex(int i7) {
                if (i7 > 0) {
                    this.f19062g = i7;
                }
                return this;
            }
        }

        public DetailPageConfig(Builder builder) {
            this.idleTimeMs = builder.f19061f;
            this.startPlayIndex = builder.f19062g;
            this.hideLeftTopCloseAndTitle = builder.f19063h;
            this.closeListener = builder.f19064i;
            this.textSizes = builder.f19056a;
            this.textColors = builder.f19057b;
            this.textTypeFaces = builder.f19058c;
            this.autoPlayNextEnable = builder.j;
            this.playSingleItem = builder.k;
            this.textVisibility = builder.f19059d;
            this.videoProgressBarMarginToBottom = builder.f19065l;
            this.adCustomProvider = builder.f19066m;
            this.displayBottomView = builder.f19067n;
            this.displayMode = builder.f19068o;
            this.startPlayAtTimeSeconds = builder.f19069p;
            this.videoClickInterceptor = builder.f19060e;
            this.displayProgressBar = builder.f19070q;
            this.defaultCoverImage = builder.f19071r;
        }
    }

    public interface DrawAdProvider {
        void onDestroy();

        View onObtainAdView(int i7, int i9);

        void onPrepareAd();
    }

    public static class ErrorInfo {
        public static final int ERROR_CODE_CURRENT_COUNTRY_NOT_SUPPORT = 10011;
        public final int code;
        public final String msg;
        public static final ErrorInfo SUCCESS = new ErrorInfo(0, "Success");
        public static final ErrorInfo SDK_NOT_INITIALIZED = new ErrorInfo(-2, "SDK not initialized");
        public static final ErrorInfo SDK_NOT_AVAILABLE_BY_AGE_LOWER_THAN_18 = new ErrorInfo(-3, "Not available for current user");

        public ErrorInfo(int i7, String str) {
            this.code = i7;
            this.msg = str;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("ErrorInfo{code=");
            sb2.append(this.code);
            sb2.append(", msg='");
            return e.i(sb2, this.msg, "'}");
        }
    }

    public static class FeedListLoadResult<T> {
        public final List<T> dataList = new ArrayList();
        public boolean fromCache;
        public boolean hasMore;

        public String toString() {
            return super.toString();
        }
    }

    public interface FeedListResultListener extends f.b<ShortPlay> {
        @Override // com.bytedance.sdk.shortplay.a.f.b
        void onFail(ErrorInfo errorInfo);

        @Override // com.bytedance.sdk.shortplay.a.f.b
        void onSuccess(FeedListLoadResult<ShortPlay> feedListLoadResult);
    }

    public interface IClickInterceptor {
        boolean onInterceptClick();
    }

    public interface IControlLoadingView extends IControlView {
        void startAnimating();

        void stopAnimating();
    }

    public interface IControlStatusView extends IControlView {
        ControlStatus getCurrentStatus(ShortPlay shortPlay, int i7);

        ControlStatus onClicked(ShortPlay shortPlay, int i7, ControlStatus controlStatus);

        void setCurrentStatus(ShortPlay shortPlay, int i7, ControlStatus controlStatus, StatusExtraInfo statusExtraInfo);
    }

    public interface IControlView {
        void bindItemData(ShortPlayFragment shortPlayFragment, ShortPlay shortPlay, int i7);

        ControlViewType getControlViewType();
    }

    public interface PSSDKInitListener {
        void onInitFinished(boolean z3, ErrorInfo errorInfo);
    }

    public static class RevenueInfo {
        public boolean aboutUnlock;
        public AdFormat adFormat;
        public String adnName;
        public String currency;
        public float dollars;
        public final RevenueType revenueType;

        public enum AdFormat {
            BANNER(1),
            INTERSTITIAL_IMAGE(2),
            APP_OPEN(3),
            PRELOAD_APP_OPEN(4),
            NATIVE(5),
            IN_STREAM_VIDEO(6),
            REWARD_VIDEO(7),
            INTERSTITIAL_VIDEO(8),
            DRAW(9),
            MIXED(10),
            REWARD_INTERSTITIAL(11);

            public final int type;

            AdFormat(int i7) {
                this.type = i7;
            }
        }

        public enum CurrencyType {
            USD(AllianceConstants.Currency.USD),
            VND("VND"),
            CNY("CNY"),
            THP("THP"),
            RM("RM"),
            IDR("IDR"),
            SGD("SGD");


            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f19074a;

            CurrencyType(String str) {
                this.f19074a = str;
            }

            public final String getName() {
                return this.f19074a;
            }
        }

        public enum RevenueType {
            IAP(1),
            IAA(2);

            public final int type;

            RevenueType(int i7) {
                this.type = i7;
            }
        }

        public RevenueInfo(RevenueType revenueType, CurrencyType currencyType) {
            this.revenueType = revenueType;
            if (currencyType != null) {
                this.currency = currencyType.getName();
            }
        }

        public RevenueInfo aboutUnlock(boolean z3) {
            this.aboutUnlock = z3;
            return this;
        }

        public RevenueInfo adFormat(AdFormat adFormat) {
            this.adFormat = adFormat;
            return this;
        }

        public RevenueInfo adnName(String str) {
            this.adnName = str;
            return this;
        }

        public RevenueInfo revenue(float f5) {
            this.dollars = f5;
            return this;
        }
    }

    public enum ServiceAvailableResult {
        SUPPORT,
        NOT_SUPPORT,
        NETWORK_ERROR
    }

    public interface ServiceCheckResultListener {
        void onCheckResult(ServiceAvailableResult serviceAvailableResult);
    }

    public interface ShortPlayBlockResultListener {
        void onShortPlayUnlocked();
    }

    public interface ShortPlayDetailPageCloseListener {
        boolean onCloseClicked();
    }

    public interface ShortPlayDetailPageListener {

        public enum ItemType {
            VIDEO,
            AD
        }

        boolean isNeedBlock(ShortPlay shortPlay, int i7);

        void onEnterImmersiveMode();

        void onExitImmersiveMode();

        void onItemSelected(int i7, ItemType itemType, int i9);

        List<View> onObtainPlayerControlViews();

        boolean onPlayFailed(ErrorInfo errorInfo);

        void onProgressChange(ShortPlay shortPlay, int i7, int i9, int i10);

        void onShortPlayPlayed(ShortPlay shortPlay, int i7);

        void onVideoInfoFetched(ShortPlay shortPlay, int i7, VideoPlayInfo videoPlayInfo);

        void onVideoPlayCompleted(ShortPlay shortPlay, int i7);

        void onVideoPlayStateChanged(ShortPlay shortPlay, int i7, int i9);

        void showAdIfNeed(ShortPlay shortPlay, int i7, ShortPlayBlockResultListener shortPlayBlockResultListener);
    }

    public static class StatusExtraInfo {
        public int totalCollectCount;
        public int totalLikeCount;

        public StatusExtraInfo(ShortPlay shortPlay, EpisodeData episodeData) {
            this.totalLikeCount = episodeData.totalLikeCount;
            if (shortPlay != null) {
                this.totalCollectCount = shortPlay.totalCollectCount;
            }
        }
    }

    public static class VideoPlayInfo {
        public final Resolution currentResolution;
        public final Resolution[] supportResolutions;

        public VideoPlayInfo(Resolution[] resolutionArr, Resolution resolution) {
            Arrays.sort(resolutionArr, new Comparator<Resolution>() { // from class: com.bytedance.sdk.shortplay.api.PSSDK.VideoPlayInfo.1
                @Override // java.util.Comparator
                public int compare(Resolution resolution2, Resolution resolution3) {
                    return resolution2.getIndex() - resolution3.getIndex();
                }
            });
            this.supportResolutions = resolutionArr;
            this.currentResolution = resolution;
        }
    }

    public static void checkPlayStatus(ServiceCheckResultListener serviceCheckResultListener) {
        com.bytedance.sdk.shortplay.a.e.a("checkPlayStatus: ", serviceCheckResultListener);
        l.a(serviceCheckResultListener);
    }

    public static void clearLocalCache() {
        com.bytedance.sdk.shortplay.a.e.a("clearLocalCache");
        l.e();
    }

    @Nullable
    public static ShortPlayFragment createDetailFragment(@NonNull ShortPlay shortPlay, @Nullable DetailPageConfig detailPageConfig, @Nullable ShortPlayDetailPageListener shortPlayDetailPageListener) {
        return l.a(shortPlay, detailPageConfig, shortPlayDetailPageListener);
    }

    @Nullable
    public static List<String> getContentLanguages() {
        return l.c();
    }

    public static String getVersion() {
        return "1.6.0.0";
    }

    public static boolean hasInitialized() {
        return l.d() == 2;
    }

    public static void init(Context context, Config config, PSSDKInitListener pSSDKInitListener) {
        l.a(context, config, pSSDKInitListener);
    }

    public static void reportRevenueInfo(RevenueInfo revenueInfo) {
        com.bytedance.sdk.shortplay.a.e.a("reportRevenueInfo: ", revenueInfo);
        l.a(revenueInfo);
    }

    public static void requestCategoryList(String str, CategoryListResultListener categoryListResultListener) {
        com.bytedance.sdk.shortplay.a.e.a("getCategoryList", str, categoryListResultListener);
        l.a(str, categoryListResultListener);
    }

    public static void requestDramaByTag(long j, int i7, int i9, FeedListResultListener feedListResultListener) {
        com.bytedance.sdk.shortplay.a.e.a("requestDramaByTag", Long.valueOf(j), Integer.valueOf(i7), Integer.valueOf(i9), feedListResultListener);
        l.a(j, i7, i9, feedListResultListener);
    }

    public static void requestFeedList(int i7, int i9, FeedListResultListener feedListResultListener) {
        com.bytedance.sdk.shortplay.a.e.a("requestFeedList", Integer.valueOf(i7), Integer.valueOf(i9), feedListResultListener);
        l.a(i7, i9, feedListResultListener);
    }

    public static void requestFeedListByCategoryIds(List<Long> list, List<Long> list2, int i7, int i9, FeedListResultListener feedListResultListener) {
        com.bytedance.sdk.shortplay.a.e.a("requestFeedListByCategoryIds", list, list2, Integer.valueOf(i7), Integer.valueOf(i9), feedListResultListener);
        l.a(list, list2, i7, i9, feedListResultListener);
    }

    public static void requestNewDrama(int i7, int i9, FeedListResultListener feedListResultListener) {
        com.bytedance.sdk.shortplay.a.e.a("requestNewDrama", Integer.valueOf(i7), Integer.valueOf(i9), feedListResultListener);
        l.c(i7, i9, feedListResultListener);
    }

    public static void requestPopularDrama(int i7, int i9, FeedListResultListener feedListResultListener) {
        com.bytedance.sdk.shortplay.a.e.a("requestPopularDrama", Integer.valueOf(i7), Integer.valueOf(i9), feedListResultListener);
        l.b(i7, i9, feedListResultListener);
    }

    public static void searchDrama(String str, boolean z3, int i7, int i9, FeedListResultListener feedListResultListener) {
        com.bytedance.sdk.shortplay.a.e.a("searchDrama", str, Boolean.valueOf(z3), Integer.valueOf(i7), Integer.valueOf(i9), feedListResultListener);
        l.a(str, z3, i7, i9, feedListResultListener);
    }

    @Deprecated
    public static void setContentLanguage(String str) {
        com.bytedance.sdk.shortplay.a.e.a("set content language to ", str);
        l.a(str);
    }

    public static void setContentLanguages(List<String> list) {
        com.bytedance.sdk.shortplay.a.e.a("set content languages to ", list);
        l.a(list);
    }

    public static void setEligibleAudience(boolean z3) {
        com.bytedance.sdk.shortplay.a.e.a("set eligibleAudience to ", Boolean.valueOf(z3));
        l.a(z3);
    }
}
