package com.example.shortsky.data;

import b7.InterfaceC0981b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/example/shortsky/data/DramaNextData;", "", "id", "", "episode", "", "<init>", "(JI)V", "getId", "()J", "setId", "(J)V", "getEpisode", "()I", "setEpisode", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DramaNextData {

    @InterfaceC0981b("episode")
    private int episode;

    @InterfaceC0981b("id")
    private long id;

    public DramaNextData() {
        this(0L, 0, 3, null);
    }

    public static /* synthetic */ DramaNextData copy$default(DramaNextData dramaNextData, long j, int i7, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            j = dramaNextData.id;
        }
        if ((i9 & 2) != 0) {
            i7 = dramaNextData.episode;
        }
        return dramaNextData.copy(j, i7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEpisode() {
        return this.episode;
    }

    public final DramaNextData copy(long id, int episode) {
        return new DramaNextData(id, episode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DramaNextData)) {
            return false;
        }
        DramaNextData dramaNextData = (DramaNextData) other;
        return this.id == dramaNextData.id && this.episode == dramaNextData.episode;
    }

    public final int getEpisode() {
        return this.episode;
    }

    public final long getId() {
        return this.id;
    }

    public int hashCode() {
        return Integer.hashCode(this.episode) + (Long.hashCode(this.id) * 31);
    }

    public final void setEpisode(int i7) {
        this.episode = i7;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public String toString() {
        return "DramaNextData(id=" + this.id + ", episode=" + this.episode + ")";
    }

    public DramaNextData(long j, int i7) {
        this.id = j;
        this.episode = i7;
    }

    public /* synthetic */ DramaNextData(long j, int i7, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0L : j, (i9 & 2) != 0 ? 0 : i7);
    }
}
