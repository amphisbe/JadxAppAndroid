package com.example.shortsky.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.n;
import com.mbridge.msdk.video.bt.component.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;
import y2.g;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\u0001CBa\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0012J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ\u0010\u0010\"\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b'\u0010%Jj\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b-\u0010\u001bJ\u001a\u00100\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b6\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b7\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u00104\u001a\u0004\b8\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010#R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010;\u001a\u0004\b<\u0010%\"\u0004\b=\u0010>R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010;\u001a\u0004\b?\u0010%\"\u0004\b@\u0010>R\"\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010;\u001a\u0004\bA\u0010%\"\u0004\bB\u0010>¨\u0006D"}, d2 = {"Lcom/example/shortsky/model/PlayingAdModel;", "Landroid/os/Parcelable;", "Lcom/example/shortsky/model/PlayingAdModel$Type;", "type", "", "todayAdNum", "num", "time", "freeEpisodes", "", "backShowAd", "", "durationSecond", "effectivePlayTimes", "episodeShowAdTimeInterval", "<init>", "(Lcom/example/shortsky/model/PlayingAdModel$Type;IIIIZJJJ)V", "showBackCp", "(J)Z", "showEpisodeCp", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/example/shortsky/model/PlayingAdModel$Type;", "component2", "component3", "component4", "component5", "component6", "()Z", "component7", "()J", "component8", "component9", "copy", "(Lcom/example/shortsky/model/PlayingAdModel$Type;IIIIZJJJ)Lcom/example/shortsky/model/PlayingAdModel;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/example/shortsky/model/PlayingAdModel$Type;", "getType", "I", "getTodayAdNum", "getNum", "getTime", "getFreeEpisodes", "Z", "getBackShowAd", "J", "getDurationSecond", "setDurationSecond", "(J)V", "getEffectivePlayTimes", "setEffectivePlayTimes", "getEpisodeShowAdTimeInterval", "setEpisodeShowAdTimeInterval", "Type", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PlayingAdModel implements Parcelable {
    public static final Parcelable.Creator<PlayingAdModel> CREATOR = new Creator();
    private final boolean backShowAd;
    private long durationSecond;
    private long effectivePlayTimes;
    private long episodeShowAdTimeInterval;
    private final int freeEpisodes;
    private final int num;
    private final int time;
    private final int todayAdNum;
    private final Type type;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PlayingAdModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlayingAdModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PlayingAdModel(Type.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readLong(), parcel.readLong(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlayingAdModel[] newArray(int i7) {
            return new PlayingAdModel[i7];
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/model/PlayingAdModel$Type;", "", "<init>", "(Ljava/lang/String;I)V", "NUM", "TIME", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Type {
        private static final /* synthetic */ Q9.a $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type NUM = new Type("NUM", 0);
        public static final Type TIME = new Type("TIME", 1);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{NUM, TIME};
        }

        static {
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = n.m(typeArr$values);
        }

        private Type(String str, int i7) {
        }

        public static Q9.a getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public PlayingAdModel() {
        this(null, 0, 0, 0, 0, false, 0L, 0L, 0L, 511, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTodayAdNum() {
        return this.todayAdNum;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNum() {
        return this.num;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFreeEpisodes() {
        return this.freeEpisodes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getBackShowAd() {
        return this.backShowAd;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getDurationSecond() {
        return this.durationSecond;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getEffectivePlayTimes() {
        return this.effectivePlayTimes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getEpisodeShowAdTimeInterval() {
        return this.episodeShowAdTimeInterval;
    }

    public final PlayingAdModel copy(Type type, int todayAdNum, int num, int time, int freeEpisodes, boolean backShowAd, long durationSecond, long effectivePlayTimes, long episodeShowAdTimeInterval) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new PlayingAdModel(type, todayAdNum, num, time, freeEpisodes, backShowAd, durationSecond, effectivePlayTimes, episodeShowAdTimeInterval);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayingAdModel)) {
            return false;
        }
        PlayingAdModel playingAdModel = (PlayingAdModel) other;
        return this.type == playingAdModel.type && this.todayAdNum == playingAdModel.todayAdNum && this.num == playingAdModel.num && this.time == playingAdModel.time && this.freeEpisodes == playingAdModel.freeEpisodes && this.backShowAd == playingAdModel.backShowAd && this.durationSecond == playingAdModel.durationSecond && this.effectivePlayTimes == playingAdModel.effectivePlayTimes && this.episodeShowAdTimeInterval == playingAdModel.episodeShowAdTimeInterval;
    }

    public final boolean getBackShowAd() {
        return this.backShowAd;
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

    public final int getFreeEpisodes() {
        return this.freeEpisodes;
    }

    public final int getNum() {
        return this.num;
    }

    public final int getTime() {
        return this.time;
    }

    public final int getTodayAdNum() {
        return this.todayAdNum;
    }

    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        return Long.hashCode(this.episodeShowAdTimeInterval) + AbstractC4549a.c(this.effectivePlayTimes, AbstractC4549a.c(this.durationSecond, e.b(e.a(this.freeEpisodes, e.a(this.time, e.a(this.num, e.a(this.todayAdNum, this.type.hashCode() * 31, 31), 31), 31), 31), 31, this.backShowAd), 31), 31);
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

    public final boolean showBackCp(long time) {
        return this.backShowAd && time > this.durationSecond;
    }

    public final boolean showEpisodeCp(long time) {
        long j = this.episodeShowAdTimeInterval;
        StringBuilder sbR = AbstractC3879d.r(time, "showEpisodeCp: ", " -- ");
        sbR.append(j);
        g.a(sbR.toString());
        return time > this.episodeShowAdTimeInterval;
    }

    public String toString() {
        Type type = this.type;
        int i7 = this.todayAdNum;
        int i9 = this.num;
        int i10 = this.time;
        int i11 = this.freeEpisodes;
        boolean z3 = this.backShowAd;
        long j = this.durationSecond;
        long j9 = this.effectivePlayTimes;
        long j10 = this.episodeShowAdTimeInterval;
        StringBuilder sb2 = new StringBuilder("PlayingAdModel(type=");
        sb2.append(type);
        sb2.append(", todayAdNum=");
        sb2.append(i7);
        sb2.append(", num=");
        e.v(sb2, i9, ", time=", i10, ", freeEpisodes=");
        sb2.append(i11);
        sb2.append(", backShowAd=");
        sb2.append(z3);
        sb2.append(", durationSecond=");
        sb2.append(j);
        AbstractC4549a.p(sb2, ", effectivePlayTimes=", j9, ", episodeShowAdTimeInterval=");
        return Z1.a.g(j10, ")", sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        dest.writeInt(this.todayAdNum);
        dest.writeInt(this.num);
        dest.writeInt(this.time);
        dest.writeInt(this.freeEpisodes);
        dest.writeInt(this.backShowAd ? 1 : 0);
        dest.writeLong(this.durationSecond);
        dest.writeLong(this.effectivePlayTimes);
        dest.writeLong(this.episodeShowAdTimeInterval);
    }

    public PlayingAdModel(Type type, int i7, int i9, int i10, int i11, boolean z3, long j, long j9, long j10) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.todayAdNum = i7;
        this.num = i9;
        this.time = i10;
        this.freeEpisodes = i11;
        this.backShowAd = z3;
        this.durationSecond = j;
        this.effectivePlayTimes = j9;
        this.episodeShowAdTimeInterval = j10;
    }

    public /* synthetic */ PlayingAdModel(Type type, int i7, int i9, int i10, int i11, boolean z3, long j, long j9, long j10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? Type.NUM : type, (i12 & 2) != 0 ? 0 : i7, (i12 & 4) != 0 ? 0 : i9, (i12 & 8) != 0 ? 0 : i10, (i12 & 16) != 0 ? 0 : i11, (i12 & 32) == 0 ? z3 : false, (i12 & 64) != 0 ? 0L : j, (i12 & 128) != 0 ? 0L : j9, (i12 & 256) == 0 ? j10 : 0L);
    }
}
