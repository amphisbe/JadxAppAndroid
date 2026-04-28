package com.example.shortsky.data;

import Z1.a;
import b7.InterfaceC0981b;
import com.example.shortsky.model.PlayingAdModel;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/example/shortsky/data/AdDisplayConfigData;", "", "appStart", "Lcom/example/shortsky/data/AdDisplayConfigData$AppStart;", "play", "Lcom/example/shortsky/data/AdDisplayConfigData$Play;", "<init>", "(Lcom/example/shortsky/data/AdDisplayConfigData$AppStart;Lcom/example/shortsky/data/AdDisplayConfigData$Play;)V", "getAppStart", "()Lcom/example/shortsky/data/AdDisplayConfigData$AppStart;", "setAppStart", "(Lcom/example/shortsky/data/AdDisplayConfigData$AppStart;)V", "getPlay", "()Lcom/example/shortsky/data/AdDisplayConfigData$Play;", "setPlay", "(Lcom/example/shortsky/data/AdDisplayConfigData$Play;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AppStart", "Play", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AdDisplayConfigData {

    @InterfaceC0981b("app_start")
    private AppStart appStart;

    @InterfaceC0981b("play")
    private Play play;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/example/shortsky/data/AdDisplayConfigData$AppStart;", "", "showKpAd", "", "showKpAdHot", "hotInterval", "", "<init>", "(ZZI)V", "getShowKpAd", "()Z", "setShowKpAd", "(Z)V", "getShowKpAdHot", "setShowKpAdHot", "getHotInterval", "()I", "setHotInterval", "(I)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class AppStart {

        @InterfaceC0981b("hot_interval")
        private int hotInterval;

        @InterfaceC0981b("show_kp_ad")
        private boolean showKpAd;

        @InterfaceC0981b("show_kp_ad_hot")
        private boolean showKpAdHot;

        public AppStart() {
            this(false, false, 0, 7, null);
        }

        public static /* synthetic */ AppStart copy$default(AppStart appStart, boolean z3, boolean z7, int i7, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                z3 = appStart.showKpAd;
            }
            if ((i9 & 2) != 0) {
                z7 = appStart.showKpAdHot;
            }
            if ((i9 & 4) != 0) {
                i7 = appStart.hotInterval;
            }
            return appStart.copy(z3, z7, i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShowKpAd() {
            return this.showKpAd;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShowKpAdHot() {
            return this.showKpAdHot;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getHotInterval() {
            return this.hotInterval;
        }

        public final AppStart copy(boolean showKpAd, boolean showKpAdHot, int hotInterval) {
            return new AppStart(showKpAd, showKpAdHot, hotInterval);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppStart)) {
                return false;
            }
            AppStart appStart = (AppStart) other;
            return this.showKpAd == appStart.showKpAd && this.showKpAdHot == appStart.showKpAdHot && this.hotInterval == appStart.hotInterval;
        }

        public final int getHotInterval() {
            return this.hotInterval;
        }

        public final boolean getShowKpAd() {
            return this.showKpAd;
        }

        public final boolean getShowKpAdHot() {
            return this.showKpAdHot;
        }

        public int hashCode() {
            return Integer.hashCode(this.hotInterval) + e.b(Boolean.hashCode(this.showKpAd) * 31, 31, this.showKpAdHot);
        }

        public final void setHotInterval(int i7) {
            this.hotInterval = i7;
        }

        public final void setShowKpAd(boolean z3) {
            this.showKpAd = z3;
        }

        public final void setShowKpAdHot(boolean z3) {
            this.showKpAdHot = z3;
        }

        public String toString() {
            boolean z3 = this.showKpAd;
            boolean z7 = this.showKpAdHot;
            int i7 = this.hotInterval;
            StringBuilder sb2 = new StringBuilder("AppStart(showKpAd=");
            sb2.append(z3);
            sb2.append(", showKpAdHot=");
            sb2.append(z7);
            sb2.append(", hotInterval=");
            return AbstractC3879d.p(sb2, i7, ")");
        }

        public AppStart(boolean z3, boolean z7, int i7) {
            this.showKpAd = z3;
            this.showKpAdHot = z7;
            this.hotInterval = i7;
        }

        public /* synthetic */ AppStart(boolean z3, boolean z7, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? false : z3, (i9 & 2) != 0 ? false : z7, (i9 & 4) != 0 ? 0 : i7);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u001f\u001a\u00020 J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003JE\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001e\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001a¨\u0006-"}, d2 = {"Lcom/example/shortsky/data/AdDisplayConfigData$Play;", "", "gobackShowAd", "", "prevEpisode", "", "afterEpisode", "durationSecond", "", "effectivePlayTimes", "episodeShowAdTimeInterval", "<init>", "(ZIIJJJ)V", "getGobackShowAd", "()Z", "setGobackShowAd", "(Z)V", "getPrevEpisode", "()I", "setPrevEpisode", "(I)V", "getAfterEpisode", "setAfterEpisode", "getDurationSecond", "()J", "setDurationSecond", "(J)V", "getEffectivePlayTimes", "setEffectivePlayTimes", "getEpisodeShowAdTimeInterval", "setEpisodeShowAdTimeInterval", "toPlayingAdModel", "Lcom/example/shortsky/model/PlayingAdModel;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Play {

        @InterfaceC0981b("after_episode")
        private int afterEpisode;

        @InterfaceC0981b("duration_second")
        private long durationSecond;

        @InterfaceC0981b("effective_play_times")
        private long effectivePlayTimes;

        @InterfaceC0981b("episode_show_ad_time_interval")
        private long episodeShowAdTimeInterval;

        @InterfaceC0981b("goback_show_ad")
        private boolean gobackShowAd;

        @InterfaceC0981b("prev_episode")
        private int prevEpisode;

        public Play() {
            this(false, 0, 0, 0L, 0L, 0L, 63, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getGobackShowAd() {
            return this.gobackShowAd;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPrevEpisode() {
            return this.prevEpisode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getAfterEpisode() {
            return this.afterEpisode;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getDurationSecond() {
            return this.durationSecond;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getEffectivePlayTimes() {
            return this.effectivePlayTimes;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getEpisodeShowAdTimeInterval() {
            return this.episodeShowAdTimeInterval;
        }

        public final Play copy(boolean gobackShowAd, int prevEpisode, int afterEpisode, long durationSecond, long effectivePlayTimes, long episodeShowAdTimeInterval) {
            return new Play(gobackShowAd, prevEpisode, afterEpisode, durationSecond, effectivePlayTimes, episodeShowAdTimeInterval);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Play)) {
                return false;
            }
            Play play = (Play) other;
            return this.gobackShowAd == play.gobackShowAd && this.prevEpisode == play.prevEpisode && this.afterEpisode == play.afterEpisode && this.durationSecond == play.durationSecond && this.effectivePlayTimes == play.effectivePlayTimes && this.episodeShowAdTimeInterval == play.episodeShowAdTimeInterval;
        }

        public final int getAfterEpisode() {
            return this.afterEpisode;
        }

        public final long getDurationSecond() {
            return this.durationSecond;
        }

        public final long getEffectivePlayTimes() {
            return this.effectivePlayTimes;
        }

        public final long getEpisodeShowAdTimeInterval() {
            return this.episodeShowAdTimeInterval;
        }

        public final boolean getGobackShowAd() {
            return this.gobackShowAd;
        }

        public final int getPrevEpisode() {
            return this.prevEpisode;
        }

        public int hashCode() {
            return Long.hashCode(this.episodeShowAdTimeInterval) + AbstractC4549a.c(this.effectivePlayTimes, AbstractC4549a.c(this.durationSecond, e.a(this.afterEpisode, e.a(this.prevEpisode, Boolean.hashCode(this.gobackShowAd) * 31, 31), 31), 31), 31);
        }

        public final void setAfterEpisode(int i7) {
            this.afterEpisode = i7;
        }

        public final void setDurationSecond(long j) {
            this.durationSecond = j;
        }

        public final void setEffectivePlayTimes(long j) {
            this.effectivePlayTimes = j;
        }

        public final void setEpisodeShowAdTimeInterval(long j) {
            this.episodeShowAdTimeInterval = j;
        }

        public final void setGobackShowAd(boolean z3) {
            this.gobackShowAd = z3;
        }

        public final void setPrevEpisode(int i7) {
            this.prevEpisode = i7;
        }

        public final PlayingAdModel toPlayingAdModel() {
            return new PlayingAdModel(PlayingAdModel.Type.NUM, 0, this.afterEpisode, 0, this.prevEpisode, this.gobackShowAd, this.durationSecond, this.effectivePlayTimes, this.episodeShowAdTimeInterval);
        }

        public String toString() {
            boolean z3 = this.gobackShowAd;
            int i7 = this.prevEpisode;
            int i9 = this.afterEpisode;
            long j = this.durationSecond;
            long j9 = this.effectivePlayTimes;
            long j10 = this.episodeShowAdTimeInterval;
            StringBuilder sb2 = new StringBuilder("Play(gobackShowAd=");
            sb2.append(z3);
            sb2.append(", prevEpisode=");
            sb2.append(i7);
            sb2.append(", afterEpisode=");
            sb2.append(i9);
            sb2.append(", durationSecond=");
            sb2.append(j);
            AbstractC4549a.p(sb2, ", effectivePlayTimes=", j9, ", episodeShowAdTimeInterval=");
            return a.g(j10, ")", sb2);
        }

        public Play(boolean z3, int i7, int i9, long j, long j9, long j10) {
            this.gobackShowAd = z3;
            this.prevEpisode = i7;
            this.afterEpisode = i9;
            this.durationSecond = j;
            this.effectivePlayTimes = j9;
            this.episodeShowAdTimeInterval = j10;
        }

        public /* synthetic */ Play(boolean z3, int i7, int i9, long j, long j9, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z3, (i10 & 2) != 0 ? 0 : i7, (i10 & 4) == 0 ? i9 : 0, (i10 & 8) != 0 ? 0L : j, (i10 & 16) != 0 ? 0L : j9, (i10 & 32) == 0 ? j10 : 0L);
        }
    }

    public AdDisplayConfigData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ AdDisplayConfigData copy$default(AdDisplayConfigData adDisplayConfigData, AppStart appStart, Play play, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            appStart = adDisplayConfigData.appStart;
        }
        if ((i7 & 2) != 0) {
            play = adDisplayConfigData.play;
        }
        return adDisplayConfigData.copy(appStart, play);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AppStart getAppStart() {
        return this.appStart;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Play getPlay() {
        return this.play;
    }

    public final AdDisplayConfigData copy(AppStart appStart, Play play) {
        Intrinsics.checkNotNullParameter(appStart, "appStart");
        Intrinsics.checkNotNullParameter(play, "play");
        return new AdDisplayConfigData(appStart, play);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdDisplayConfigData)) {
            return false;
        }
        AdDisplayConfigData adDisplayConfigData = (AdDisplayConfigData) other;
        return Intrinsics.areEqual(this.appStart, adDisplayConfigData.appStart) && Intrinsics.areEqual(this.play, adDisplayConfigData.play);
    }

    public final AppStart getAppStart() {
        return this.appStart;
    }

    public final Play getPlay() {
        return this.play;
    }

    public int hashCode() {
        return this.play.hashCode() + (this.appStart.hashCode() * 31);
    }

    public final void setAppStart(AppStart appStart) {
        Intrinsics.checkNotNullParameter(appStart, "<set-?>");
        this.appStart = appStart;
    }

    public final void setPlay(Play play) {
        Intrinsics.checkNotNullParameter(play, "<set-?>");
        this.play = play;
    }

    public String toString() {
        return "AdDisplayConfigData(appStart=" + this.appStart + ", play=" + this.play + ")";
    }

    public AdDisplayConfigData(AppStart appStart, Play play) {
        Intrinsics.checkNotNullParameter(appStart, "appStart");
        Intrinsics.checkNotNullParameter(play, "play");
        this.appStart = appStart;
        this.play = play;
    }

    public /* synthetic */ AdDisplayConfigData(AppStart appStart, Play play, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        AppStart appStart2;
        Play play2;
        if ((i7 & 1) != 0) {
            appStart2 = new AppStart(false, false, 0, 7, null);
        } else {
            appStart2 = appStart;
        }
        if ((i7 & 2) != 0) {
            play2 = new Play(false, 0, 0, 0L, 0L, 0L, 63, null);
        } else {
            play2 = play;
        }
        this(appStart2, play2);
    }
}
