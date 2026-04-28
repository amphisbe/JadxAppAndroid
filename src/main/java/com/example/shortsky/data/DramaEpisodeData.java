package com.example.shortsky.data;

import Z1.a;
import b7.InterfaceC0981b;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttm.player.MediaFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/example/shortsky/data/DramaEpisodeData;", "", "cover", "", "m3u8s", "Lcom/example/shortsky/data/DramaEpisodeData$M3u8s;", MediaFormat.KEY_SUBTITLE, "<init>", "(Ljava/lang/String;Lcom/example/shortsky/data/DramaEpisodeData$M3u8s;Ljava/lang/String;)V", "getCover", "()Ljava/lang/String;", "setCover", "(Ljava/lang/String;)V", "getM3u8s", "()Lcom/example/shortsky/data/DramaEpisodeData$M3u8s;", "setM3u8s", "(Lcom/example/shortsky/data/DramaEpisodeData$M3u8s;)V", "getSubtitle", "setSubtitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "M3u8s", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DramaEpisodeData {

    @InterfaceC0981b("cover")
    private String cover;

    @InterfaceC0981b("m3u8s")
    private M3u8s m3u8s;

    @InterfaceC0981b(MediaFormat.KEY_SUBTITLE)
    private String subtitle;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/example/shortsky/data/DramaEpisodeData$M3u8s;", "", "x480", "", "x720", "x1080", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getX480", "()Ljava/lang/String;", "setX480", "(Ljava/lang/String;)V", "getX720", "setX720", "getX1080", "setX1080", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class M3u8s {

        @InterfaceC0981b("1080")
        private String x1080;

        @InterfaceC0981b("480")
        private String x480;

        @InterfaceC0981b("720")
        private String x720;

        public M3u8s() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ M3u8s copy$default(M3u8s m3u8s, String str, String str2, String str3, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = m3u8s.x480;
            }
            if ((i7 & 2) != 0) {
                str2 = m3u8s.x720;
            }
            if ((i7 & 4) != 0) {
                str3 = m3u8s.x1080;
            }
            return m3u8s.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getX480() {
            return this.x480;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getX720() {
            return this.x720;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getX1080() {
            return this.x1080;
        }

        public final M3u8s copy(String x480, String x720, String x1080) {
            Intrinsics.checkNotNullParameter(x480, "x480");
            Intrinsics.checkNotNullParameter(x720, "x720");
            Intrinsics.checkNotNullParameter(x1080, "x1080");
            return new M3u8s(x480, x720, x1080);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof M3u8s)) {
                return false;
            }
            M3u8s m3u8s = (M3u8s) other;
            return Intrinsics.areEqual(this.x480, m3u8s.x480) && Intrinsics.areEqual(this.x720, m3u8s.x720) && Intrinsics.areEqual(this.x1080, m3u8s.x1080);
        }

        public final String getX1080() {
            return this.x1080;
        }

        public final String getX480() {
            return this.x480;
        }

        public final String getX720() {
            return this.x720;
        }

        public int hashCode() {
            return this.x1080.hashCode() + AbstractC3879d.f(this.x480.hashCode() * 31, 31, this.x720);
        }

        public final void setX1080(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.x1080 = str;
        }

        public final void setX480(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.x480 = str;
        }

        public final void setX720(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.x720 = str;
        }

        public String toString() {
            String str = this.x480;
            String str2 = this.x720;
            return e.i(a.q("M3u8s(x480=", str, ", x720=", str2, ", x1080="), this.x1080, ")");
        }

        public M3u8s(String x480, String x720, String x1080) {
            Intrinsics.checkNotNullParameter(x480, "x480");
            Intrinsics.checkNotNullParameter(x720, "x720");
            Intrinsics.checkNotNullParameter(x1080, "x1080");
            this.x480 = x480;
            this.x720 = x720;
            this.x1080 = x1080;
        }

        public /* synthetic */ M3u8s(String str, String str2, String str3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? "" : str3);
        }
    }

    public DramaEpisodeData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ DramaEpisodeData copy$default(DramaEpisodeData dramaEpisodeData, String str, M3u8s m3u8s, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = dramaEpisodeData.cover;
        }
        if ((i7 & 2) != 0) {
            m3u8s = dramaEpisodeData.m3u8s;
        }
        if ((i7 & 4) != 0) {
            str2 = dramaEpisodeData.subtitle;
        }
        return dramaEpisodeData.copy(str, m3u8s, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final M3u8s getM3u8s() {
        return this.m3u8s;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final DramaEpisodeData copy(String cover, M3u8s m3u8s, String subtitle) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(m3u8s, "m3u8s");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        return new DramaEpisodeData(cover, m3u8s, subtitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DramaEpisodeData)) {
            return false;
        }
        DramaEpisodeData dramaEpisodeData = (DramaEpisodeData) other;
        return Intrinsics.areEqual(this.cover, dramaEpisodeData.cover) && Intrinsics.areEqual(this.m3u8s, dramaEpisodeData.m3u8s) && Intrinsics.areEqual(this.subtitle, dramaEpisodeData.subtitle);
    }

    public final String getCover() {
        return this.cover;
    }

    public final M3u8s getM3u8s() {
        return this.m3u8s;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public int hashCode() {
        return this.subtitle.hashCode() + ((this.m3u8s.hashCode() + (this.cover.hashCode() * 31)) * 31);
    }

    public final void setCover(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cover = str;
    }

    public final void setM3u8s(M3u8s m3u8s) {
        Intrinsics.checkNotNullParameter(m3u8s, "<set-?>");
        this.m3u8s = m3u8s;
    }

    public final void setSubtitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subtitle = str;
    }

    public String toString() {
        String str = this.cover;
        M3u8s m3u8s = this.m3u8s;
        String str2 = this.subtitle;
        StringBuilder sb2 = new StringBuilder("DramaEpisodeData(cover=");
        sb2.append(str);
        sb2.append(", m3u8s=");
        sb2.append(m3u8s);
        sb2.append(", subtitle=");
        return e.i(sb2, str2, ")");
    }

    public DramaEpisodeData(String cover, M3u8s m3u8s, String subtitle) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(m3u8s, "m3u8s");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.cover = cover;
        this.m3u8s = m3u8s;
        this.subtitle = subtitle;
    }

    public /* synthetic */ DramaEpisodeData(String str, M3u8s m3u8s, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? new M3u8s(null, null, null, 7, null) : m3u8s, (i7 & 4) != 0 ? "" : str2);
    }
}
