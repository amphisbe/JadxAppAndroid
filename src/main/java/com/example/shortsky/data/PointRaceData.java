package com.example.shortsky.data;

import K9.w;
import Z1.a;
import android.os.Parcel;
import android.os.Parcelable;
import b7.InterfaceC0981b;
import com.bytedance.vodsetting.Module;
import com.example.shortsky.model.PointInfoItemModel;
import com.example.shortsky.model.PointRaceRankModel;
import com.example.shortsky.model.PointRaceTaskModel;
import com.example.shortsky.model.PointRuleInfoModel;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.VideoEventOneOutSync;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0006RSTUVWB\u008f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\nHÆ\u0003J\t\u0010E\u001a\u00020\fHÆ\u0003J\t\u0010F\u001a\u00020\u000eHÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\t\u0010H\u001a\u00020\u0013HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\u0091\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0003HÆ\u0001J\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010O\u001a\u00020\u0003HÖ\u0001J\t\u0010P\u001a\u00020QHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010\u0014\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0019\"\u0004\b;\u0010\u001bR\u001e\u0010\u0015\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010\u001b¨\u0006X"}, d2 = {"Lcom/example/shortsky/data/PointRaceData;", "", "retain", "", "score", Module.ResponseKey.Code, "type", "endTime", "resetTime", PointRaceTaskModel.TYPE_TASK, "Lcom/example/shortsky/data/PointRaceData$Task;", "rule", "Lcom/example/shortsky/data/PointRaceData$Rule;", "nextSuperRace", "Lcom/example/shortsky/data/PointRaceData$NextSuperRace;", "topList", "", "Lcom/example/shortsky/data/PointRaceData$Top;", "record", "Lcom/example/shortsky/data/PointRaceData$RecordInfo;", "showAdPopup", "scoreRaceCoin", "<init>", "(IIIIIILcom/example/shortsky/data/PointRaceData$Task;Lcom/example/shortsky/data/PointRaceData$Rule;Lcom/example/shortsky/data/PointRaceData$NextSuperRace;Ljava/util/List;Lcom/example/shortsky/data/PointRaceData$RecordInfo;II)V", "getRetain", "()I", "setRetain", "(I)V", "getScore", "setScore", "getCode", "setCode", "getType", "setType", "getEndTime", "setEndTime", "getResetTime", "setResetTime", "getTask", "()Lcom/example/shortsky/data/PointRaceData$Task;", "setTask", "(Lcom/example/shortsky/data/PointRaceData$Task;)V", "getRule", "()Lcom/example/shortsky/data/PointRaceData$Rule;", "setRule", "(Lcom/example/shortsky/data/PointRaceData$Rule;)V", "getNextSuperRace", "()Lcom/example/shortsky/data/PointRaceData$NextSuperRace;", "setNextSuperRace", "(Lcom/example/shortsky/data/PointRaceData$NextSuperRace;)V", "getTopList", "()Ljava/util/List;", "setTopList", "(Ljava/util/List;)V", "getRecord", "()Lcom/example/shortsky/data/PointRaceData$RecordInfo;", "setRecord", "(Lcom/example/shortsky/data/PointRaceData$RecordInfo;)V", "getShowAdPopup", "setShowAdPopup", "getScoreRaceCoin", "setScoreRaceCoin", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "toString", "", "Task", "Top", "RecordInfo", "Record", "Rule", "NextSuperRace", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PointRaceData {

    @InterfaceC0981b(Module.ResponseKey.Code)
    private int code;

    @InterfaceC0981b("endTime")
    private int endTime;

    @InterfaceC0981b("nextSuperRace")
    private NextSuperRace nextSuperRace;

    @InterfaceC0981b("record")
    private RecordInfo record;

    @InterfaceC0981b("resetTime")
    private int resetTime;

    @InterfaceC0981b("retain")
    private int retain;

    @InterfaceC0981b("rule")
    private Rule rule;

    @InterfaceC0981b("score")
    private int score;

    @InterfaceC0981b("scoreRaceCoin")
    private int scoreRaceCoin;

    @InterfaceC0981b("showAdPopup")
    private int showAdPopup;

    @InterfaceC0981b(PointRaceTaskModel.TYPE_TASK)
    private Task task;

    @InterfaceC0981b("topList")
    private List<Top> topList;

    @InterfaceC0981b("type")
    private int type;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/example/shortsky/data/PointRaceData$NextSuperRace;", "", "rate", "", "duration", "", "<init>", "(IJ)V", "getRate", "()I", "setRate", "(I)V", "getDuration", "()J", "setDuration", "(J)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NextSuperRace {

        @InterfaceC0981b("duration")
        private long duration;

        @InterfaceC0981b("rate")
        private int rate;

        public NextSuperRace() {
            this(0, 0L, 3, null);
        }

        public static /* synthetic */ NextSuperRace copy$default(NextSuperRace nextSuperRace, int i7, long j, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                i7 = nextSuperRace.rate;
            }
            if ((i9 & 2) != 0) {
                j = nextSuperRace.duration;
            }
            return nextSuperRace.copy(i7, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getRate() {
            return this.rate;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        public final NextSuperRace copy(int rate, long duration) {
            return new NextSuperRace(rate, duration);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NextSuperRace)) {
                return false;
            }
            NextSuperRace nextSuperRace = (NextSuperRace) other;
            return this.rate == nextSuperRace.rate && this.duration == nextSuperRace.duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        public final int getRate() {
            return this.rate;
        }

        public int hashCode() {
            return Long.hashCode(this.duration) + (Integer.hashCode(this.rate) * 31);
        }

        public final void setDuration(long j) {
            this.duration = j;
        }

        public final void setRate(int i7) {
            this.rate = i7;
        }

        public String toString() {
            return "NextSuperRace(rate=" + this.rate + ", duration=" + this.duration + ")";
        }

        public NextSuperRace(int i7, long j) {
            this.rate = i7;
            this.duration = j;
        }

        public /* synthetic */ NextSuperRace(int i7, long j, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this((i9 & 1) != 0 ? 0 : i7, (i9 & 2) != 0 ? 0L : j);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0012J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010$R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010!\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010$R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010$¨\u0006)"}, d2 = {"Lcom/example/shortsky/data/PointRaceData$Record;", "Landroid/os/Parcelable;", "", "top", "coin", Module.ResponseKey.Code, "<init>", "(III)V", "Lcom/example/shortsky/model/PointInfoItemModel;", "toPointInfoItemModel", "()Lcom/example/shortsky/model/PointInfoItemModel;", "Landroid/os/Parcel;", "dest", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "component3", "copy", "(III)Lcom/example/shortsky/data/PointRaceData$Record;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getTop", "setTop", "(I)V", "getCoin", "setCoin", "getCode", "setCode", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Record implements Parcelable {
        public static final Parcelable.Creator<Record> CREATOR = new Creator();

        @InterfaceC0981b(Module.ResponseKey.Code)
        private int code;

        @InterfaceC0981b("coin")
        private int coin;

        @InterfaceC0981b("top")
        private int top;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Record> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Record createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Record(parcel.readInt(), parcel.readInt(), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Record[] newArray(int i7) {
                return new Record[i7];
            }
        }

        public Record() {
            this(0, 0, 0, 7, null);
        }

        public static /* synthetic */ Record copy$default(Record record, int i7, int i9, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i7 = record.top;
            }
            if ((i11 & 2) != 0) {
                i9 = record.coin;
            }
            if ((i11 & 4) != 0) {
                i10 = record.code;
            }
            return record.copy(i7, i9, i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCoin() {
            return this.coin;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        public final Record copy(int top, int coin, int code) {
            return new Record(top, coin, code);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Record)) {
                return false;
            }
            Record record = (Record) other;
            return this.top == record.top && this.coin == record.coin && this.code == record.code;
        }

        public final int getCode() {
            return this.code;
        }

        public final int getCoin() {
            return this.coin;
        }

        public final int getTop() {
            return this.top;
        }

        public int hashCode() {
            return Integer.hashCode(this.code) + e.a(this.coin, Integer.hashCode(this.top) * 31, 31);
        }

        public final void setCode(int i7) {
            this.code = i7;
        }

        public final void setCoin(int i7) {
            this.coin = i7;
        }

        public final void setTop(int i7) {
            this.top = i7;
        }

        public final PointInfoItemModel toPointInfoItemModel() {
            return new PointInfoItemModel(String.valueOf(this.top), String.valueOf(this.code), String.valueOf(this.coin));
        }

        public String toString() {
            int i7 = this.top;
            int i9 = this.coin;
            return AbstractC3879d.p(AbstractC3879d.s("Record(top=", i7, ", coin=", i9, ", code="), this.code, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.top);
            dest.writeInt(this.coin);
            dest.writeInt(this.code);
        }

        public Record(int i7, int i9, int i10) {
            this.top = i7;
            this.coin = i9;
            this.code = i10;
        }

        public /* synthetic */ Record(int i7, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i7, (i11 & 2) != 0 ? 0 : i9, (i11 & 4) != 0 ? 0 : i10);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J*\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0011J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\"R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/example/shortsky/data/PointRaceData$RecordInfo;", "Landroid/os/Parcelable;", "", "Lcom/example/shortsky/data/PointRaceData$Record;", "list", "", "totalCoin", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "LJ9/A;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Ljava/lang/String;)Lcom/example/shortsky/data/PointRaceData$RecordInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getList", "setList", "(Ljava/util/List;)V", "Ljava/lang/String;", "getTotalCoin", "setTotalCoin", "(Ljava/lang/String;)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class RecordInfo implements Parcelable {
        public static final Parcelable.Creator<RecordInfo> CREATOR = new Creator();

        @InterfaceC0981b("list")
        private List<Record> list;

        @InterfaceC0981b("totalCoin")
        private String totalCoin;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<RecordInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RecordInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i7 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i7);
                for (int i9 = 0; i9 != i7; i9++) {
                    arrayList.add(Record.CREATOR.createFromParcel(parcel));
                }
                return new RecordInfo(arrayList, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RecordInfo[] newArray(int i7) {
                return new RecordInfo[i7];
            }
        }

        public RecordInfo() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RecordInfo copy$default(RecordInfo recordInfo, List list, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                list = recordInfo.list;
            }
            if ((i7 & 2) != 0) {
                str = recordInfo.totalCoin;
            }
            return recordInfo.copy(list, str);
        }

        public final List<Record> component1() {
            return this.list;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTotalCoin() {
            return this.totalCoin;
        }

        public final RecordInfo copy(List<Record> list, String totalCoin) {
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(totalCoin, "totalCoin");
            return new RecordInfo(list, totalCoin);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecordInfo)) {
                return false;
            }
            RecordInfo recordInfo = (RecordInfo) other;
            return Intrinsics.areEqual(this.list, recordInfo.list) && Intrinsics.areEqual(this.totalCoin, recordInfo.totalCoin);
        }

        public final List<Record> getList() {
            return this.list;
        }

        public final String getTotalCoin() {
            return this.totalCoin;
        }

        public int hashCode() {
            return this.totalCoin.hashCode() + (this.list.hashCode() * 31);
        }

        public final void setList(List<Record> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.list = list;
        }

        public final void setTotalCoin(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.totalCoin = str;
        }

        public String toString() {
            return "RecordInfo(list=" + this.list + ", totalCoin=" + this.totalCoin + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            List<Record> list = this.list;
            dest.writeInt(list.size());
            Iterator<Record> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            dest.writeString(this.totalCoin);
        }

        public RecordInfo(List<Record> list, String totalCoin) {
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(totalCoin, "totalCoin");
            this.list = list;
            this.totalCoin = totalCoin;
        }

        public /* synthetic */ RecordInfo(List list, String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? w.f4882a : list, (i7 & 2) != 0 ? "" : str);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/example/shortsky/data/PointRaceData$Rule;", "", "topNum", "", "superNum", "coinRate", "scoreRate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTopNum", "()Ljava/lang/String;", "setTopNum", "(Ljava/lang/String;)V", "getSuperNum", "setSuperNum", "getCoinRate", "setCoinRate", "getScoreRate", "setScoreRate", "toPointRuleInfoModel", "Lcom/example/shortsky/model/PointRuleInfoModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Rule {

        @InterfaceC0981b("coinRate")
        private String coinRate;

        @InterfaceC0981b("scoreRate")
        private String scoreRate;

        @InterfaceC0981b("superNum")
        private String superNum;

        @InterfaceC0981b("topNum")
        private String topNum;

        public Rule() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ Rule copy$default(Rule rule, String str, String str2, String str3, String str4, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = rule.topNum;
            }
            if ((i7 & 2) != 0) {
                str2 = rule.superNum;
            }
            if ((i7 & 4) != 0) {
                str3 = rule.coinRate;
            }
            if ((i7 & 8) != 0) {
                str4 = rule.scoreRate;
            }
            return rule.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTopNum() {
            return this.topNum;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSuperNum() {
            return this.superNum;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCoinRate() {
            return this.coinRate;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getScoreRate() {
            return this.scoreRate;
        }

        public final Rule copy(String topNum, String superNum, String coinRate, String scoreRate) {
            Intrinsics.checkNotNullParameter(topNum, "topNum");
            Intrinsics.checkNotNullParameter(superNum, "superNum");
            Intrinsics.checkNotNullParameter(coinRate, "coinRate");
            Intrinsics.checkNotNullParameter(scoreRate, "scoreRate");
            return new Rule(topNum, superNum, coinRate, scoreRate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rule)) {
                return false;
            }
            Rule rule = (Rule) other;
            return Intrinsics.areEqual(this.topNum, rule.topNum) && Intrinsics.areEqual(this.superNum, rule.superNum) && Intrinsics.areEqual(this.coinRate, rule.coinRate) && Intrinsics.areEqual(this.scoreRate, rule.scoreRate);
        }

        public final String getCoinRate() {
            return this.coinRate;
        }

        public final String getScoreRate() {
            return this.scoreRate;
        }

        public final String getSuperNum() {
            return this.superNum;
        }

        public final String getTopNum() {
            return this.topNum;
        }

        public int hashCode() {
            return this.scoreRate.hashCode() + AbstractC3879d.f(AbstractC3879d.f(this.topNum.hashCode() * 31, 31, this.superNum), 31, this.coinRate);
        }

        public final void setCoinRate(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.coinRate = str;
        }

        public final void setScoreRate(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.scoreRate = str;
        }

        public final void setSuperNum(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.superNum = str;
        }

        public final void setTopNum(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.topNum = str;
        }

        public final PointRuleInfoModel toPointRuleInfoModel() {
            return new PointRuleInfoModel(this.topNum, this.superNum, this.coinRate, this.scoreRate);
        }

        public String toString() {
            String str = this.topNum;
            String str2 = this.superNum;
            return e.j(a.q("Rule(topNum=", str, ", superNum=", str2, ", coinRate="), this.coinRate, ", scoreRate=", this.scoreRate, ")");
        }

        public Rule(String topNum, String superNum, String coinRate, String scoreRate) {
            Intrinsics.checkNotNullParameter(topNum, "topNum");
            Intrinsics.checkNotNullParameter(superNum, "superNum");
            Intrinsics.checkNotNullParameter(coinRate, "coinRate");
            Intrinsics.checkNotNullParameter(scoreRate, "scoreRate");
            this.topNum = topNum;
            this.superNum = superNum;
            this.coinRate = coinRate;
            this.scoreRate = scoreRate;
        }

        public /* synthetic */ Rule(String str, String str2, String str3, String str4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? "" : str3, (i7 & 8) != 0 ? "" : str4);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/example/shortsky/data/PointRaceData$Task;", "", PointRaceTaskModel.TYPE_TASK, "Lcom/example/shortsky/data/PointRaceData$Task$Task;", "invite", "<init>", "(Lcom/example/shortsky/data/PointRaceData$Task$Task;Lcom/example/shortsky/data/PointRaceData$Task$Task;)V", "getTask", "()Lcom/example/shortsky/data/PointRaceData$Task$Task;", "setTask", "(Lcom/example/shortsky/data/PointRaceData$Task$Task;)V", "getInvite", "setInvite", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Task", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Task {

        @InterfaceC0981b("invite")
        private C0168Task invite;

        @InterfaceC0981b(PointRaceTaskModel.TYPE_TASK)
        private C0168Task task;

        /* JADX INFO: renamed from: com.example.shortsky.data.PointRaceData$Task$Task, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lcom/example/shortsky/data/PointRaceData$Task$Task;", "", VideoEventOneOutSync.END_TYPE_FINISH, "", "need", "score", "state", "<init>", "(IIII)V", "getFinish", "()I", "setFinish", "(I)V", "getNeed", "setNeed", "getScore", "setScore", "getState", "setState", "doTaskModel", "Lcom/example/shortsky/model/PointRaceTaskModel;", "inviteModel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class C0168Task {

            @InterfaceC0981b(VideoEventOneOutSync.END_TYPE_FINISH)
            private int finish;

            @InterfaceC0981b("need")
            private int need;

            @InterfaceC0981b("score")
            private int score;

            @InterfaceC0981b("state")
            private int state;

            public C0168Task() {
                this(0, 0, 0, 0, 15, null);
            }

            public static /* synthetic */ C0168Task copy$default(C0168Task c0168Task, int i7, int i9, int i10, int i11, int i12, Object obj) {
                if ((i12 & 1) != 0) {
                    i7 = c0168Task.finish;
                }
                if ((i12 & 2) != 0) {
                    i9 = c0168Task.need;
                }
                if ((i12 & 4) != 0) {
                    i10 = c0168Task.score;
                }
                if ((i12 & 8) != 0) {
                    i11 = c0168Task.state;
                }
                return c0168Task.copy(i7, i9, i10, i11);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getFinish() {
                return this.finish;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getNeed() {
                return this.need;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final int getScore() {
                return this.score;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getState() {
                return this.state;
            }

            public final C0168Task copy(int finish, int need, int score, int state) {
                return new C0168Task(finish, need, score, state);
            }

            public final PointRaceTaskModel doTaskModel() {
                return PointRaceTaskModel.INSTANCE.doTaskModel(String.valueOf(this.need), String.valueOf(this.score), this.finish, this.need, this.state);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof C0168Task)) {
                    return false;
                }
                C0168Task c0168Task = (C0168Task) other;
                return this.finish == c0168Task.finish && this.need == c0168Task.need && this.score == c0168Task.score && this.state == c0168Task.state;
            }

            public final int getFinish() {
                return this.finish;
            }

            public final int getNeed() {
                return this.need;
            }

            public final int getScore() {
                return this.score;
            }

            public final int getState() {
                return this.state;
            }

            public int hashCode() {
                return Integer.hashCode(this.state) + e.a(this.score, e.a(this.need, Integer.hashCode(this.finish) * 31, 31), 31);
            }

            public final PointRaceTaskModel inviteModel() {
                return PointRaceTaskModel.INSTANCE.inviteModel(String.valueOf(this.score), this.finish, this.need, this.state);
            }

            public final void setFinish(int i7) {
                this.finish = i7;
            }

            public final void setNeed(int i7) {
                this.need = i7;
            }

            public final void setScore(int i7) {
                this.score = i7;
            }

            public final void setState(int i7) {
                this.state = i7;
            }

            public String toString() {
                int i7 = this.finish;
                int i9 = this.need;
                int i10 = this.score;
                int i11 = this.state;
                StringBuilder sbS = AbstractC3879d.s("Task(finish=", i7, ", need=", i9, ", score=");
                sbS.append(i10);
                sbS.append(", state=");
                sbS.append(i11);
                sbS.append(")");
                return sbS.toString();
            }

            public C0168Task(int i7, int i9, int i10, int i11) {
                this.finish = i7;
                this.need = i9;
                this.score = i10;
                this.state = i11;
            }

            public /* synthetic */ C0168Task(int i7, int i9, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
                this((i12 & 1) != 0 ? 0 : i7, (i12 & 2) != 0 ? 0 : i9, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
            }
        }

        public Task() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Task copy$default(Task task, C0168Task c0168Task, C0168Task c0168Task2, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                c0168Task = task.task;
            }
            if ((i7 & 2) != 0) {
                c0168Task2 = task.invite;
            }
            return task.copy(c0168Task, c0168Task2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final C0168Task getTask() {
            return this.task;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final C0168Task getInvite() {
            return this.invite;
        }

        public final Task copy(C0168Task task, C0168Task invite) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(invite, "invite");
            return new Task(task, invite);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Task)) {
                return false;
            }
            Task task = (Task) other;
            return Intrinsics.areEqual(this.task, task.task) && Intrinsics.areEqual(this.invite, task.invite);
        }

        public final C0168Task getInvite() {
            return this.invite;
        }

        public final C0168Task getTask() {
            return this.task;
        }

        public int hashCode() {
            return this.invite.hashCode() + (this.task.hashCode() * 31);
        }

        public final void setInvite(C0168Task c0168Task) {
            Intrinsics.checkNotNullParameter(c0168Task, "<set-?>");
            this.invite = c0168Task;
        }

        public final void setTask(C0168Task c0168Task) {
            Intrinsics.checkNotNullParameter(c0168Task, "<set-?>");
            this.task = c0168Task;
        }

        public String toString() {
            return "Task(task=" + this.task + ", invite=" + this.invite + ")";
        }

        public Task(C0168Task task, C0168Task invite) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(invite, "invite");
            this.task = task;
            this.invite = invite;
        }

        public /* synthetic */ Task(C0168Task c0168Task, C0168Task c0168Task2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i7 & 1) != 0) {
                c0168Task = new C0168Task(0, 0, 0, 0, 15, null);
            }
            if ((i7 & 2) != 0) {
                c0168Task2 = new C0168Task(0, 0, 0, 0, 15, null);
            }
            this(c0168Task, c0168Task2);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003JE\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006*"}, d2 = {"Lcom/example/shortsky/data/PointRaceData$Top;", "", "userId", "", "totalScore", "avatar", "", "nickname", "top", "coin", "<init>", "(IILjava/lang/String;Ljava/lang/String;II)V", "getUserId", "()I", "setUserId", "(I)V", "getTotalScore", "setTotalScore", "getAvatar", "()Ljava/lang/String;", "setAvatar", "(Ljava/lang/String;)V", "getNickname", "setNickname", "getTop", "setTop", "getCoin", "setCoin", "toPointRaceRankModel", "Lcom/example/shortsky/model/PointRaceRankModel;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Top {

        @InterfaceC0981b("avatar")
        private String avatar;

        @InterfaceC0981b("coin")
        private int coin;

        @InterfaceC0981b("nickname")
        private String nickname;

        @InterfaceC0981b("top")
        private int top;

        @InterfaceC0981b("totalScore")
        private int totalScore;

        @InterfaceC0981b(TTVideoEngineInterface.PLAY_API_KEY_USERID)
        private int userId;

        public Top() {
            this(0, 0, null, null, 0, 0, 63, null);
        }

        public static /* synthetic */ Top copy$default(Top top, int i7, int i9, String str, String str2, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i7 = top.userId;
            }
            if ((i12 & 2) != 0) {
                i9 = top.totalScore;
            }
            int i13 = i9;
            if ((i12 & 4) != 0) {
                str = top.avatar;
            }
            String str3 = str;
            if ((i12 & 8) != 0) {
                str2 = top.nickname;
            }
            String str4 = str2;
            if ((i12 & 16) != 0) {
                i10 = top.top;
            }
            int i14 = i10;
            if ((i12 & 32) != 0) {
                i11 = top.coin;
            }
            return top.copy(i7, i13, str3, str4, i14, i11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getUserId() {
            return this.userId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTotalScore() {
            return this.totalScore;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAvatar() {
            return this.avatar;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getNickname() {
            return this.nickname;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getCoin() {
            return this.coin;
        }

        public final Top copy(int userId, int totalScore, String avatar, String nickname, int top, int coin) {
            Intrinsics.checkNotNullParameter(avatar, "avatar");
            Intrinsics.checkNotNullParameter(nickname, "nickname");
            return new Top(userId, totalScore, avatar, nickname, top, coin);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Top)) {
                return false;
            }
            Top top = (Top) other;
            return this.userId == top.userId && this.totalScore == top.totalScore && Intrinsics.areEqual(this.avatar, top.avatar) && Intrinsics.areEqual(this.nickname, top.nickname) && this.top == top.top && this.coin == top.coin;
        }

        public final String getAvatar() {
            return this.avatar;
        }

        public final int getCoin() {
            return this.coin;
        }

        public final String getNickname() {
            return this.nickname;
        }

        public final int getTop() {
            return this.top;
        }

        public final int getTotalScore() {
            return this.totalScore;
        }

        public final int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            return Integer.hashCode(this.coin) + e.a(this.top, AbstractC3879d.f(AbstractC3879d.f(e.a(this.totalScore, Integer.hashCode(this.userId) * 31, 31), 31, this.avatar), 31, this.nickname), 31);
        }

        public final void setAvatar(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.avatar = str;
        }

        public final void setCoin(int i7) {
            this.coin = i7;
        }

        public final void setNickname(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.nickname = str;
        }

        public final void setTop(int i7) {
            this.top = i7;
        }

        public final void setTotalScore(int i7) {
            this.totalScore = i7;
        }

        public final void setUserId(int i7) {
            this.userId = i7;
        }

        public final PointRaceRankModel toPointRaceRankModel() {
            return new PointRaceRankModel(this.top, this.avatar, this.nickname, String.valueOf(this.totalScore), String.valueOf(this.coin));
        }

        public String toString() {
            int i7 = this.userId;
            int i9 = this.totalScore;
            String str = this.avatar;
            String str2 = this.nickname;
            int i10 = this.top;
            int i11 = this.coin;
            StringBuilder sbS = AbstractC3879d.s("Top(userId=", i7, ", totalScore=", i9, ", avatar=");
            AbstractC3879d.w(sbS, str, ", nickname=", str2, ", top=");
            sbS.append(i10);
            sbS.append(", coin=");
            sbS.append(i11);
            sbS.append(")");
            return sbS.toString();
        }

        public Top(int i7, int i9, String avatar, String nickname, int i10, int i11) {
            Intrinsics.checkNotNullParameter(avatar, "avatar");
            Intrinsics.checkNotNullParameter(nickname, "nickname");
            this.userId = i7;
            this.totalScore = i9;
            this.avatar = avatar;
            this.nickname = nickname;
            this.top = i10;
            this.coin = i11;
        }

        public /* synthetic */ Top(int i7, int i9, String str, String str2, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 0 : i7, (i12 & 2) != 0 ? 0 : i9, (i12 & 4) != 0 ? "" : str, (i12 & 8) != 0 ? "" : str2, (i12 & 16) != 0 ? 0 : i10, (i12 & 32) != 0 ? 0 : i11);
        }
    }

    public PointRaceData() {
        this(0, 0, 0, 0, 0, 0, null, null, null, null, null, 0, 0, 8191, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRetain() {
        return this.retain;
    }

    public final List<Top> component10() {
        return this.topList;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final RecordInfo getRecord() {
        return this.record;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getShowAdPopup() {
        return this.showAdPopup;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getScoreRaceCoin() {
        return this.scoreRaceCoin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getScore() {
        return this.score;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getResetTime() {
        return this.resetTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Task getTask() {
        return this.task;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Rule getRule() {
        return this.rule;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final NextSuperRace getNextSuperRace() {
        return this.nextSuperRace;
    }

    public final PointRaceData copy(int retain, int score, int code, int type, int endTime, int resetTime, Task task, Rule rule, NextSuperRace nextSuperRace, List<Top> topList, RecordInfo record, int showAdPopup, int scoreRaceCoin) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(nextSuperRace, "nextSuperRace");
        Intrinsics.checkNotNullParameter(topList, "topList");
        Intrinsics.checkNotNullParameter(record, "record");
        return new PointRaceData(retain, score, code, type, endTime, resetTime, task, rule, nextSuperRace, topList, record, showAdPopup, scoreRaceCoin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointRaceData)) {
            return false;
        }
        PointRaceData pointRaceData = (PointRaceData) other;
        return this.retain == pointRaceData.retain && this.score == pointRaceData.score && this.code == pointRaceData.code && this.type == pointRaceData.type && this.endTime == pointRaceData.endTime && this.resetTime == pointRaceData.resetTime && Intrinsics.areEqual(this.task, pointRaceData.task) && Intrinsics.areEqual(this.rule, pointRaceData.rule) && Intrinsics.areEqual(this.nextSuperRace, pointRaceData.nextSuperRace) && Intrinsics.areEqual(this.topList, pointRaceData.topList) && Intrinsics.areEqual(this.record, pointRaceData.record) && this.showAdPopup == pointRaceData.showAdPopup && this.scoreRaceCoin == pointRaceData.scoreRaceCoin;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final NextSuperRace getNextSuperRace() {
        return this.nextSuperRace;
    }

    public final RecordInfo getRecord() {
        return this.record;
    }

    public final int getResetTime() {
        return this.resetTime;
    }

    public final int getRetain() {
        return this.retain;
    }

    public final Rule getRule() {
        return this.rule;
    }

    public final int getScore() {
        return this.score;
    }

    public final int getScoreRaceCoin() {
        return this.scoreRaceCoin;
    }

    public final int getShowAdPopup() {
        return this.showAdPopup;
    }

    public final Task getTask() {
        return this.task;
    }

    public final List<Top> getTopList() {
        return this.topList;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.scoreRaceCoin) + e.a(this.showAdPopup, (this.record.hashCode() + AbstractC4549a.d(this.topList, (this.nextSuperRace.hashCode() + ((this.rule.hashCode() + ((this.task.hashCode() + e.a(this.resetTime, e.a(this.endTime, e.a(this.type, e.a(this.code, e.a(this.score, Integer.hashCode(this.retain) * 31, 31), 31), 31), 31), 31)) * 31)) * 31)) * 31, 31)) * 31, 31);
    }

    public final void setCode(int i7) {
        this.code = i7;
    }

    public final void setEndTime(int i7) {
        this.endTime = i7;
    }

    public final void setNextSuperRace(NextSuperRace nextSuperRace) {
        Intrinsics.checkNotNullParameter(nextSuperRace, "<set-?>");
        this.nextSuperRace = nextSuperRace;
    }

    public final void setRecord(RecordInfo recordInfo) {
        Intrinsics.checkNotNullParameter(recordInfo, "<set-?>");
        this.record = recordInfo;
    }

    public final void setResetTime(int i7) {
        this.resetTime = i7;
    }

    public final void setRetain(int i7) {
        this.retain = i7;
    }

    public final void setRule(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "<set-?>");
        this.rule = rule;
    }

    public final void setScore(int i7) {
        this.score = i7;
    }

    public final void setScoreRaceCoin(int i7) {
        this.scoreRaceCoin = i7;
    }

    public final void setShowAdPopup(int i7) {
        this.showAdPopup = i7;
    }

    public final void setTask(Task task) {
        Intrinsics.checkNotNullParameter(task, "<set-?>");
        this.task = task;
    }

    public final void setTopList(List<Top> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.topList = list;
    }

    public final void setType(int i7) {
        this.type = i7;
    }

    public String toString() {
        int i7 = this.retain;
        int i9 = this.score;
        int i10 = this.code;
        int i11 = this.type;
        int i12 = this.endTime;
        int i13 = this.resetTime;
        Task task = this.task;
        Rule rule = this.rule;
        NextSuperRace nextSuperRace = this.nextSuperRace;
        List<Top> list = this.topList;
        RecordInfo recordInfo = this.record;
        int i14 = this.showAdPopup;
        int i15 = this.scoreRaceCoin;
        StringBuilder sbS = AbstractC3879d.s("PointRaceData(retain=", i7, ", score=", i9, ", code=");
        e.v(sbS, i10, ", type=", i11, ", endTime=");
        e.v(sbS, i12, ", resetTime=", i13, ", task=");
        sbS.append(task);
        sbS.append(", rule=");
        sbS.append(rule);
        sbS.append(", nextSuperRace=");
        sbS.append(nextSuperRace);
        sbS.append(", topList=");
        sbS.append(list);
        sbS.append(", record=");
        sbS.append(recordInfo);
        sbS.append(", showAdPopup=");
        sbS.append(i14);
        sbS.append(", scoreRaceCoin=");
        return AbstractC3879d.p(sbS, i15, ")");
    }

    public PointRaceData(int i7, int i9, int i10, int i11, int i12, int i13, Task task, Rule rule, NextSuperRace nextSuperRace, List<Top> topList, RecordInfo record, int i14, int i15) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(nextSuperRace, "nextSuperRace");
        Intrinsics.checkNotNullParameter(topList, "topList");
        Intrinsics.checkNotNullParameter(record, "record");
        this.retain = i7;
        this.score = i9;
        this.code = i10;
        this.type = i11;
        this.endTime = i12;
        this.resetTime = i13;
        this.task = task;
        this.rule = rule;
        this.nextSuperRace = nextSuperRace;
        this.topList = topList;
        this.record = record;
        this.showAdPopup = i14;
        this.scoreRaceCoin = i15;
    }

    public /* synthetic */ PointRaceData(int i7, int i9, int i10, int i11, int i12, int i13, Task task, Rule rule, NextSuperRace nextSuperRace, List list, RecordInfo recordInfo, int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        Task task2;
        RecordInfo recordInfo2;
        int i17 = (i16 & 1) != 0 ? 0 : i7;
        int i18 = (i16 & 2) != 0 ? 0 : i9;
        int i19 = (i16 & 4) != 0 ? 0 : i10;
        int i20 = (i16 & 8) != 0 ? 0 : i11;
        int i21 = (i16 & 16) != 0 ? 0 : i12;
        int i22 = (i16 & 32) != 0 ? 0 : i13;
        int i23 = 3;
        Task.C0168Task c0168Task = null;
        byte b8 = 0;
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        byte b13 = 0;
        if ((i16 & 64) != 0) {
            task2 = new Task(c0168Task, b13 == true ? 1 : 0, i23, b12 == true ? 1 : 0);
        } else {
            task2 = task;
        }
        Rule rule2 = (i16 & 128) != 0 ? new Rule(null, null, null, null, 15, null) : rule;
        NextSuperRace nextSuperRace2 = (i16 & 256) != 0 ? new NextSuperRace(0, 0L, 3, null) : nextSuperRace;
        List list2 = (i16 & 512) != 0 ? w.f4882a : list;
        if ((i16 & 1024) != 0) {
            recordInfo2 = new RecordInfo(b11 == true ? 1 : 0, b10 == true ? 1 : 0, i23, b8 == true ? 1 : 0);
        } else {
            recordInfo2 = recordInfo;
        }
        this(i17, i18, i19, i20, i21, i22, task2, rule2, nextSuperRace2, list2, recordInfo2, (i16 & 2048) != 0 ? 0 : i14, (i16 & 4096) == 0 ? i15 : 0);
    }
}
