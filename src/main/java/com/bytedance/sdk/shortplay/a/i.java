package com.bytedance.sdk.shortplay.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.shortplay.api.EpisodeData;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ShortPlay f18878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public EpisodeData f18879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public com.bytedance.sdk.shortplay.a.c.a f18880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f18885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f18886i;

    public i(@NonNull ShortPlay shortPlay, EpisodeData episodeData) {
        this.f18878a = shortPlay;
        this.f18879b = episodeData;
        if (episodeData.playInfoListData != null) {
            try {
                this.f18880c = s.a(episodeData.vid, new JSONArray(episodeData.playInfoListData));
            } catch (Exception unused) {
            }
        }
    }

    public final boolean a() {
        com.bytedance.sdk.shortplay.a.c.a aVar = this.f18880c;
        if (aVar != null && aVar.f18775a != null && !TextUtils.isEmpty(this.f18879b.vid)) {
            long j = this.f18879b.expireTime;
            if (j <= 0 || j > System.currentTimeMillis()) {
                return true;
            }
        }
        return false;
    }
}
