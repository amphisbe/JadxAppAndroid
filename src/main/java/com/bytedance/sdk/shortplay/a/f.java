package com.bytedance.sdk.shortplay.a;

import Pb.InterfaceC0602j;
import Pb.InterfaceC0603k;
import Pb.P;
import Pb.V;
import Pb.X;
import Pb.b0;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.shortplay.a.k;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.api.EpisodeData;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<EpisodeData> f18808a = new Comparator<EpisodeData>() { // from class: com.bytedance.sdk.shortplay.a.f.1
        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(EpisodeData episodeData, EpisodeData episodeData2) {
            return episodeData.index - episodeData2.index;
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Comparator<i> f18809b = new Comparator<i>() { // from class: com.bytedance.sdk.shortplay.a.f.6
        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(i iVar, i iVar2) {
            return iVar.f18879b.index - iVar2.f18879b.index;
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$10, reason: invalid class name */
    public static class AnonymousClass10 extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f18810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f18811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f18812c;

        /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$10$1, reason: invalid class name */
        public class AnonymousClass1 implements PSSDK.ActionResultListener {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onFail(PSSDK.ErrorInfo errorInfo) {
                e.a("req fail ".concat(String.valueOf(errorInfo)));
                AnonymousClass10.this.f18812c.onFail(errorInfo);
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onSuccess() {
                JSONObject jSONObjectA = f.a();
                try {
                    jSONObjectA.put("display_languages", f.a(l.f18907a));
                    jSONObjectA.put("page", AnonymousClass10.this.f18810a);
                    jSONObjectA.put("page_size", AnonymousClass10.this.f18811b);
                } catch (JSONException unused) {
                }
                k.a().a("/ps/shortplay/new_list", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.10.1.1
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public final void a(IOException iOException) {
                        e.a("new_list req fail", iOException);
                        AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference incomplete: some casts might be missing */
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public boolean a(X x3, JSONObject jSONObject) {
                        try {
                            int i7 = jSONObject.getInt(Module.ResponseKey.Code);
                            String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                            e.a("new_list.reqId = ", jSONObject.optString("req_id"));
                            if (i7 != 0) {
                                AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(i7, string));
                                d.a(x3, i7, string);
                                return false;
                            }
                            PSSDK.FeedListLoadResult feedListLoadResult = new PSSDK.FeedListLoadResult();
                            feedListLoadResult.hasMore = jSONObject.getBoolean("has_more");
                            String strOptString = jSONObject.optString("country");
                            jSONObject.optLong("play_url_expire_time");
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                            if (jSONArrayOptJSONArray != null) {
                                for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                                    ShortPlay shortPlayCreateFromJSON = ShortPlay.createFromJSON(strOptString, jSONArrayOptJSONArray.getJSONObject(i9));
                                    Collections.sort(shortPlayCreateFromJSON.episodes, f.f18808a);
                                    feedListLoadResult.dataList.add((T) shortPlayCreateFromJSON);
                                }
                            }
                            AnonymousClass10.this.f18812c.onSuccess(feedListLoadResult);
                            return true;
                        } catch (Exception e2) {
                            e.a("parse response exception", e2);
                            AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, e2.getMessage()));
                            return false;
                        }
                    }
                }, k.d.LIST);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(String str, int i7, int i9, b bVar) {
            super(str);
            this.f18810a = i7;
            this.f18811b = i9;
            this.f18812c = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new AnonymousClass1());
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$11, reason: invalid class name */
    public static class AnonymousClass11 extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f18815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f18816b;

        /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$11$1, reason: invalid class name */
        public class AnonymousClass1 implements PSSDK.ActionResultListener {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onFail(PSSDK.ErrorInfo errorInfo) {
                e.a("req fail ".concat(String.valueOf(errorInfo)));
                AnonymousClass11.this.f18816b.a();
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onSuccess() {
                JSONObject jSONObjectA = f.a();
                try {
                    jSONObjectA.put("vids", f.b(AnonymousClass11.this.f18815a));
                } catch (JSONException unused) {
                }
                k.a().a("/ps/shortplay/behavior", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.11.1.1
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public final void a(IOException iOException) {
                        e.a("behavior req fail", iOException);
                        AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public boolean a(X x3, JSONObject jSONObject) {
                        HashMap map = new HashMap();
                        try {
                            int i7 = jSONObject.getInt(Module.ResponseKey.Code);
                            String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                            e.a("behavior.reqId = ", jSONObject.optString("req_id"));
                            if (i7 != 0) {
                                AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(i7, string));
                                d.a(x3, i7, string);
                                return false;
                            }
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                            if (jSONArrayOptJSONArray != null) {
                                for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i9);
                                    JSONArray jSONArray = jSONObject2.getJSONArray("episodes");
                                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("total_collect_info");
                                    int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt(MetricsSQLiteCacheKt.METRICS_COUNT) : 0;
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("user_collect_info");
                                    boolean z3 = jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.optInt(MetricsSQLiteCacheKt.METRICS_COUNT) == 1;
                                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                                        JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                                        a aVar = new a(jSONObject3.getString("vid"), jSONObject3.getString("episode_id"), iOptInt, z3);
                                        map.put(aVar.f18862b + aVar.f18861a, aVar);
                                        JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("total_like_info");
                                        if (jSONObjectOptJSONObject3 != null) {
                                            aVar.f18863c = jSONObjectOptJSONObject3.optInt(MetricsSQLiteCacheKt.METRICS_COUNT);
                                        }
                                        JSONObject jSONObjectOptJSONObject4 = jSONObject3.optJSONObject("user_like_info");
                                        if (jSONObjectOptJSONObject4 != null) {
                                            aVar.f18865e = jSONObjectOptJSONObject4.optInt(MetricsSQLiteCacheKt.METRICS_COUNT) == 1;
                                        }
                                    }
                                }
                            }
                            AnonymousClass11.this.f18816b.a(map);
                            return true;
                        } catch (Exception e2) {
                            e.a("parse response exception", e2);
                            AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, e2.getMessage()));
                            return false;
                        }
                    }
                }, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(String str, List list, c cVar) {
            super(str);
            this.f18815a = list;
            this.f18816b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new AnonymousClass1());
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$12, reason: invalid class name */
    public static class AnonymousClass12 extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ShortPlay f18819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f18820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f18821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b f18822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f18823e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(String str, ShortPlay shortPlay, int i7, int i9, b bVar, boolean z3) {
            super(str);
            this.f18819a = shortPlay;
            this.f18820b = i7;
            this.f18821c = i9;
            this.f18822d = bVar;
            this.f18823e = z3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.f.12.1
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    AnonymousClass12.this.f18822d.onFail(errorInfo);
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onSuccess() {
                    JSONObject jSONObjectA = f.a();
                    try {
                        jSONObjectA.put("shortplay_id", AnonymousClass12.this.f18819a.id);
                        jSONObjectA.put(TextureRenderKeys.KEY_IS_INDEX, AnonymousClass12.this.f18820b);
                        jSONObjectA.put(MetricsSQLiteCacheKt.METRICS_COUNT, AnonymousClass12.this.f18821c);
                        jSONObjectA.put("display_languages", f.a(AnonymousClass12.this.f18819a.language));
                    } catch (JSONException unused) {
                    }
                    k.a().a("/ps/shortplay/detail", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.12.1.1
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public final void a(IOException iOException) {
                            AnonymousClass12.this.f18822d.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX WARN: Type inference incomplete: some casts might be missing */
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public boolean a(X x3, JSONObject jSONObject) {
                            int iOptInt;
                            int iOptInt2;
                            PSSDK.FeedListLoadResult feedListLoadResult = new PSSDK.FeedListLoadResult();
                            feedListLoadResult.fromCache = "1".equals(x3.e("X-From-Cache"));
                            try {
                                int i7 = jSONObject.getInt(Module.ResponseKey.Code);
                                String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                                e.a("detail.reqId = ", jSONObject.optString("req_id"));
                                if (i7 != 0) {
                                    AnonymousClass12.this.f18822d.onFail(new PSSDK.ErrorInfo(i7, string));
                                    d.a(x3, i7, string);
                                    return false;
                                }
                                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                                String strOptString = jSONObject2.optString("country");
                                AnonymousClass12.this.f18819a.totalCollectCount = 0;
                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("total_collect_info");
                                if (jSONObjectOptJSONObject != null && (iOptInt2 = jSONObjectOptJSONObject.optInt(MetricsSQLiteCacheKt.METRICS_COUNT, -1)) >= 0) {
                                    AnonymousClass12.this.f18819a.totalCollectCount = iOptInt2;
                                }
                                AnonymousClass12.this.f18819a.isCollected = false;
                                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("user_collect_info");
                                if (jSONObjectOptJSONObject2 != null && (iOptInt = jSONObjectOptJSONObject2.optInt(MetricsSQLiteCacheKt.METRICS_COUNT, -1)) >= 0) {
                                    AnonymousClass12.this.f18819a.isCollected = iOptInt == 1;
                                }
                                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("episodes");
                                if (jSONArrayOptJSONArray != null) {
                                    for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                                        feedListLoadResult.dataList.add((T) new i(AnonymousClass12.this.f18819a, new EpisodeData(jSONArrayOptJSONArray.getJSONObject(i9), strOptString)));
                                    }
                                }
                                Collections.sort(feedListLoadResult.dataList, f.f18809b);
                                AnonymousClass12.this.f18822d.onSuccess(feedListLoadResult);
                                return true;
                            } catch (Exception e2) {
                                e.a("parse response exception", e2);
                                AnonymousClass12.this.f18822d.onFail(new PSSDK.ErrorInfo(-1, e2.getMessage()));
                                return false;
                            }
                        }
                    }, AnonymousClass12.this.f18823e ? k.d.DETAIL : null);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$13, reason: invalid class name */
    public static class AnonymousClass13 extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ShortPlay f18826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f18827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PSSDK.ActionResultListener f18828c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(String str, ShortPlay shortPlay, boolean z3, PSSDK.ActionResultListener actionResultListener) {
            super(str);
            this.f18826a = shortPlay;
            this.f18827b = z3;
            this.f18828c = actionResultListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.f.13.1
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    PSSDK.ActionResultListener actionResultListener = AnonymousClass13.this.f18828c;
                    if (actionResultListener != null) {
                        actionResultListener.onFail(errorInfo);
                    }
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onSuccess() {
                    JSONObject jSONObjectA = f.a();
                    try {
                        jSONObjectA.put("shortplay_id", AnonymousClass13.this.f18826a.id);
                        jSONObjectA.put("operate", AnonymousClass13.this.f18827b ? 1 : 2);
                    } catch (JSONException unused) {
                    }
                    k.a().a("/ps/shortplay/collect", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.13.1.1
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public final void a(IOException iOException) {
                            PSSDK.ActionResultListener actionResultListener = AnonymousClass13.this.f18828c;
                            if (actionResultListener != null) {
                                actionResultListener.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public boolean a(X x3, JSONObject jSONObject) {
                            try {
                                int iOptInt = jSONObject.optInt(Module.ResponseKey.Code);
                                String strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
                                e.a("collect.logId=", jSONObject.optString("req_id"));
                                if (iOptInt == 0) {
                                    PSSDK.ActionResultListener actionResultListener = AnonymousClass13.this.f18828c;
                                    if (actionResultListener == null) {
                                        return true;
                                    }
                                    actionResultListener.onSuccess();
                                    return true;
                                }
                                d.a(x3, iOptInt, strOptString);
                                PSSDK.ActionResultListener actionResultListener2 = AnonymousClass13.this.f18828c;
                                if (actionResultListener2 == null) {
                                    return true;
                                }
                                actionResultListener2.onFail(new PSSDK.ErrorInfo(iOptInt, strOptString));
                                return true;
                            } catch (Exception e2) {
                                e.a("parse response exception", e2);
                                return false;
                            }
                        }
                    }, null);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$2, reason: invalid class name */
    public static class AnonymousClass2 extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f18831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f18832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PSSDK.ActionResultListener f18833c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, i iVar, boolean z3, PSSDK.ActionResultListener actionResultListener) {
            super(str);
            this.f18831a = iVar;
            this.f18832b = z3;
            this.f18833c = actionResultListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.f.2.1
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    PSSDK.ActionResultListener actionResultListener = AnonymousClass2.this.f18833c;
                    if (actionResultListener != null) {
                        actionResultListener.onFail(errorInfo);
                    }
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onSuccess() {
                    JSONObject jSONObjectA = f.a();
                    try {
                        jSONObjectA.put("shortplay_id", AnonymousClass2.this.f18831a.f18878a.id);
                        jSONObjectA.put("episode_id", AnonymousClass2.this.f18831a.f18879b.id);
                        jSONObjectA.put("operate", AnonymousClass2.this.f18832b ? 1 : 2);
                    } catch (JSONException unused) {
                    }
                    k.a().a("/ps/shortplay/like", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.2.1.1
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public final void a(IOException iOException) {
                            PSSDK.ActionResultListener actionResultListener = AnonymousClass2.this.f18833c;
                            if (actionResultListener != null) {
                                actionResultListener.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public boolean a(X x3, JSONObject jSONObject) {
                            try {
                                int iOptInt = jSONObject.optInt(Module.ResponseKey.Code);
                                String strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
                                e.a("like.logId=", jSONObject.optString("req_id"));
                                if (iOptInt == 0) {
                                    PSSDK.ActionResultListener actionResultListener = AnonymousClass2.this.f18833c;
                                    if (actionResultListener == null) {
                                        return true;
                                    }
                                    actionResultListener.onSuccess();
                                    return true;
                                }
                                d.a(x3, iOptInt, strOptString);
                                PSSDK.ActionResultListener actionResultListener2 = AnonymousClass2.this.f18833c;
                                if (actionResultListener2 == null) {
                                    return true;
                                }
                                actionResultListener2.onFail(new PSSDK.ErrorInfo(iOptInt, strOptString));
                                return true;
                            } catch (Exception e2) {
                                e.a("parse response exception", e2);
                                return false;
                            }
                        }
                    }, null);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$3, reason: invalid class name */
    public static class AnonymousClass3 extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f18836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PSSDK.ActionResultListener f18837b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, i iVar, PSSDK.ActionResultListener actionResultListener) {
            super(str);
            this.f18836a = iVar;
            this.f18837b = actionResultListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.f.3.1
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    anonymousClass3.f18836a.f18881d = false;
                    PSSDK.ActionResultListener actionResultListener = anonymousClass3.f18837b;
                    if (actionResultListener != null) {
                        actionResultListener.onFail(errorInfo);
                    }
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onSuccess() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("vid", AnonymousClass3.this.f18836a.f18879b.vid);
                    } catch (JSONException unused) {
                    }
                    k.a().a("/ps/play_auth_token/get", jSONObject, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.3.1.1
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public final void a(IOException iOException) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            anonymousClass3.f18836a.f18881d = false;
                            PSSDK.ActionResultListener actionResultListener = anonymousClass3.f18837b;
                            if (actionResultListener != null) {
                                actionResultListener.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
                        /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public boolean a(Pb.X r9, org.json.JSONObject r10) {
                            /*
                                r8 = this;
                                java.lang.String r0 = "refresh fail"
                                r1 = -1
                                r2 = 1
                                r3 = 0
                                java.lang.String r4 = "code"
                                int r4 = r10.optInt(r4)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                java.lang.String r5 = "message"
                                java.lang.String r5 = r10.optString(r5)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                java.lang.String r6 = "req_id"
                                java.lang.String r6 = r10.optString(r6)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                java.lang.String r7 = "get.logId="
                                java.lang.Object[] r6 = new java.lang.Object[]{r7, r6}     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.a.e.a(r6)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                if (r4 == 0) goto L2a
                                com.bytedance.sdk.shortplay.a.d.a(r9, r4, r5)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                goto L4c
                            L26:
                                r9 = move-exception
                                goto L8a
                            L28:
                                r9 = move-exception
                                goto L6e
                            L2a:
                                java.lang.String r9 = "play_info_list"
                                org.json.JSONArray r9 = r10.optJSONArray(r9)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                if (r9 == 0) goto L4c
                                com.bytedance.sdk.shortplay.a.f$3$1 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.AnonymousClass1.this     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.a.f$3 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.this     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.a.i r10 = r10.f18836a     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.api.EpisodeData r10 = r10.f18879b     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                java.lang.String r10 = r10.vid     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.a.c.a r9 = com.bytedance.sdk.shortplay.a.s.a(r10, r9)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                if (r9 == 0) goto L4c
                                com.bytedance.sdk.shortplay.a.f$3$1 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.AnonymousClass1.this     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.a.f$3 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.this     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                com.bytedance.sdk.shortplay.a.i r10 = r10.f18836a     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                r10.f18880c = r9     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                                r9 = r2
                                goto L4d
                            L4c:
                                r9 = r3
                            L4d:
                                com.bytedance.sdk.shortplay.a.f$3$1 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.AnonymousClass1.this
                                com.bytedance.sdk.shortplay.a.f$3 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.this
                                com.bytedance.sdk.shortplay.a.i r4 = r10.f18836a
                                r4.f18882e = r2
                                r4.f18881d = r3
                                if (r9 == 0) goto L61
                                com.bytedance.sdk.shortplay.api.PSSDK$ActionResultListener r9 = r10.f18837b
                                if (r9 == 0) goto L6d
                                r9.onSuccess()
                                goto L6d
                            L61:
                                com.bytedance.sdk.shortplay.api.PSSDK$ActionResultListener r9 = r10.f18837b
                                if (r9 == 0) goto L6d
                                com.bytedance.sdk.shortplay.api.PSSDK$ErrorInfo r10 = new com.bytedance.sdk.shortplay.api.PSSDK$ErrorInfo
                                r10.<init>(r1, r0)
                                r9.onFail(r10)
                            L6d:
                                return r2
                            L6e:
                                java.lang.String r10 = "parse response exception"
                                com.bytedance.sdk.shortplay.a.e.a(r10, r9)     // Catch: java.lang.Throwable -> L26
                                com.bytedance.sdk.shortplay.a.f$3$1 r9 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.AnonymousClass1.this
                                com.bytedance.sdk.shortplay.a.f$3 r9 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.this
                                com.bytedance.sdk.shortplay.a.i r10 = r9.f18836a
                                r10.f18882e = r2
                                r10.f18881d = r3
                                com.bytedance.sdk.shortplay.api.PSSDK$ActionResultListener r9 = r9.f18837b
                                if (r9 == 0) goto L89
                                com.bytedance.sdk.shortplay.api.PSSDK$ErrorInfo r10 = new com.bytedance.sdk.shortplay.api.PSSDK$ErrorInfo
                                r10.<init>(r1, r0)
                                r9.onFail(r10)
                            L89:
                                return r3
                            L8a:
                                com.bytedance.sdk.shortplay.a.f$3$1 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.AnonymousClass1.this
                                com.bytedance.sdk.shortplay.a.f$3 r10 = com.bytedance.sdk.shortplay.a.f.AnonymousClass3.this
                                com.bytedance.sdk.shortplay.a.i r4 = r10.f18836a
                                r4.f18882e = r2
                                r4.f18881d = r3
                                com.bytedance.sdk.shortplay.api.PSSDK$ActionResultListener r10 = r10.f18837b
                                if (r10 == 0) goto La0
                                com.bytedance.sdk.shortplay.api.PSSDK$ErrorInfo r2 = new com.bytedance.sdk.shortplay.api.PSSDK$ErrorInfo
                                r2.<init>(r1, r0)
                                r10.onFail(r2)
                            La0:
                                throw r9
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.shortplay.a.f.AnonymousClass3.AnonymousClass1.C01631.a(Pb.X, org.json.JSONObject):boolean");
                        }
                    }, null);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$5, reason: invalid class name */
    public static class AnonymousClass5 extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f18840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PSSDK.CategoryListResultListener f18841b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(String str, String str2, PSSDK.CategoryListResultListener categoryListResultListener) {
            super(str);
            this.f18840a = str2;
            this.f18841b = categoryListResultListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.f.5.1
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    AnonymousClass5.this.f18841b.onFail(errorInfo);
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onSuccess() {
                    JSONObject jSONObjectA = f.a();
                    try {
                        jSONObjectA.put("lang", TextUtils.isEmpty(AnonymousClass5.this.f18840a) ? g.b() : AnonymousClass5.this.f18840a);
                    } catch (JSONException unused) {
                    }
                    k.a().a("/ps/shortplay/category", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.5.1.1
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public final void a(IOException iOException) {
                            AnonymousClass5.this.f18841b.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        @Override // com.bytedance.sdk.shortplay.a.k.b
                        public boolean a(X x3, JSONObject jSONObject) {
                            PSSDK.FeedListLoadResult<ShortPlay.ShortPlayCategory> feedListLoadResult = new PSSDK.FeedListLoadResult<>();
                            feedListLoadResult.fromCache = "1".equals(x3.e("X-From-Cache"));
                            try {
                                int i7 = jSONObject.getInt(Module.ResponseKey.Code);
                                String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                                e.a("category.reqId = ", jSONObject.optString("req_id"));
                                if (i7 != 0) {
                                    AnonymousClass5.this.f18841b.onFail(new PSSDK.ErrorInfo(i7, string));
                                    d.a(x3, i7, string);
                                    return false;
                                }
                                JSONArray jSONArray = jSONObject.getJSONArray("category_list");
                                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                                    feedListLoadResult.dataList.add(new ShortPlay.ShortPlayCategory(jSONArray.getJSONObject(i9)));
                                }
                                AnonymousClass5.this.f18841b.onSuccess(feedListLoadResult);
                                return true;
                            } catch (Exception e2) {
                                e.a("parse response exception", e2);
                                AnonymousClass5.this.f18841b.onFail(new PSSDK.ErrorInfo(-1, e2.getMessage()));
                                return false;
                            }
                        }
                    }, k.d.CATEGORY);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$8, reason: invalid class name */
    public static class AnonymousClass8 extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f18845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f18846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f18847c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f18848d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f18849e;

        /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$8$1, reason: invalid class name */
        public class AnonymousClass1 implements PSSDK.ActionResultListener {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onFail(PSSDK.ErrorInfo errorInfo) {
                e.a("req fail ".concat(String.valueOf(errorInfo)));
                AnonymousClass8.this.f18849e.onFail(errorInfo);
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onSuccess() {
                JSONObject jSONObjectA = f.a();
                try {
                    jSONObjectA.put("query", AnonymousClass8.this.f18845a);
                    jSONObjectA.put("is_fuzzy", AnonymousClass8.this.f18846b ? 1 : 2);
                    jSONObjectA.put("display_languages", f.a(l.f18907a));
                    jSONObjectA.put("page", AnonymousClass8.this.f18847c);
                    jSONObjectA.put("page_size", AnonymousClass8.this.f18848d);
                } catch (JSONException unused) {
                }
                k.a().a("/ps/shortplay/search", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.8.1.1
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public final void a(IOException iOException) {
                        e.a("search req fail", iOException);
                        AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference incomplete: some casts might be missing */
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public boolean a(X x3, JSONObject jSONObject) {
                        try {
                            int i7 = jSONObject.getInt(Module.ResponseKey.Code);
                            String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                            e.a("search.reqId = ", jSONObject.optString("req_id"));
                            if (i7 != 0) {
                                AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(i7, string));
                                d.a(x3, i7, string);
                                return false;
                            }
                            PSSDK.FeedListLoadResult feedListLoadResult = new PSSDK.FeedListLoadResult();
                            feedListLoadResult.hasMore = jSONObject.getBoolean("has_more");
                            String strOptString = jSONObject.optString("country");
                            jSONObject.optLong("play_url_expire_time");
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                            if (jSONArrayOptJSONArray != null) {
                                for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                                    ShortPlay shortPlayCreateFromJSON = ShortPlay.createFromJSON(strOptString, jSONArrayOptJSONArray.getJSONObject(i9));
                                    Collections.sort(shortPlayCreateFromJSON.episodes, f.f18808a);
                                    feedListLoadResult.dataList.add((T) shortPlayCreateFromJSON);
                                }
                            }
                            AnonymousClass8.this.f18849e.onSuccess(feedListLoadResult);
                            return true;
                        } catch (Exception e2) {
                            e.a("parse response exception", e2);
                            AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, e2.getMessage()));
                            return false;
                        }
                    }
                }, k.d.SEARCH);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(String str, String str2, boolean z3, int i7, int i9, b bVar) {
            super(str);
            this.f18845a = str2;
            this.f18846b = z3;
            this.f18847c = i7;
            this.f18848d = i9;
            this.f18849e = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new AnonymousClass1());
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$9, reason: invalid class name */
    public static class AnonymousClass9 extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f18852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f18853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f18854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f18855d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f18856e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List f18857f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ b f18858g;

        /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.f$9$1, reason: invalid class name */
        public class AnonymousClass1 implements PSSDK.ActionResultListener {
            public AnonymousClass1() {
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onFail(PSSDK.ErrorInfo errorInfo) {
                e.a("req fail ".concat(String.valueOf(errorInfo)));
                AnonymousClass9.this.f18858g.onFail(errorInfo);
            }

            @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
            public final void onSuccess() {
                JSONObject jSONObjectA = f.a();
                try {
                    jSONObjectA.put("category_ids", f.b(AnonymousClass9.this.f18852a));
                    jSONObjectA.put("shortplay_ids", f.b(AnonymousClass9.this.f18853b));
                    jSONObjectA.put("display_languages", f.a(l.f18907a));
                    jSONObjectA.put("page", AnonymousClass9.this.f18854c);
                    jSONObjectA.put("page_size", AnonymousClass9.this.f18855d);
                    jSONObjectA.put("sort_type", AnonymousClass9.this.f18856e);
                    jSONObjectA.put("tag_list", f.b(AnonymousClass9.this.f18857f));
                    jSONObjectA.put("session_id", d.f18778b);
                } catch (JSONException unused) {
                }
                k.a().a("/ps/shortplay/list", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.f.9.1.1
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public final void a(IOException iOException) {
                        e.a("list req fail", iOException);
                        AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference incomplete: some casts might be missing */
                    @Override // com.bytedance.sdk.shortplay.a.k.b
                    public boolean a(X x3, JSONObject jSONObject) {
                        try {
                            int i7 = jSONObject.getInt(Module.ResponseKey.Code);
                            String string = jSONObject.getString(PglCryptUtils.KEY_MESSAGE);
                            e.a("list.reqId = ", jSONObject.optString("req_id"));
                            if (i7 != 0) {
                                AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(i7, string));
                                d.a(x3, i7, string);
                                return false;
                            }
                            PSSDK.FeedListLoadResult feedListLoadResult = new PSSDK.FeedListLoadResult();
                            feedListLoadResult.hasMore = jSONObject.getBoolean("has_more");
                            String strOptString = jSONObject.optString("country");
                            jSONObject.optLong("play_url_expire_time");
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                            if (jSONArrayOptJSONArray != null) {
                                for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                                    ShortPlay shortPlayCreateFromJSON = ShortPlay.createFromJSON(strOptString, jSONArrayOptJSONArray.getJSONObject(i9));
                                    Collections.sort(shortPlayCreateFromJSON.episodes, f.f18808a);
                                    feedListLoadResult.dataList.add((T) shortPlayCreateFromJSON);
                                }
                            }
                            AnonymousClass9.this.f18858g.onSuccess(feedListLoadResult);
                            return true;
                        } catch (Exception e2) {
                            e.a("parse response exception", e2);
                            AnonymousClass1.this.onFail(new PSSDK.ErrorInfo(-1, e2.getMessage()));
                            return false;
                        }
                    }
                }, k.d.LIST);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(String str, List list, List list2, int i7, int i9, int i10, List list3, b bVar) {
            super(str);
            this.f18852a = list;
            this.f18853b = list2;
            this.f18854c = i7;
            this.f18855d = i9;
            this.f18856e = i10;
            this.f18857f = list3;
            this.f18858g = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.a(new AnonymousClass1());
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f18861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f18862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f18863c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f18864d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f18865e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f18866f;

        public a(String str, String str2, int i7, boolean z3) {
            this.f18862b = str;
            this.f18861a = str2;
            this.f18864d = i7;
            this.f18866f = z3;
        }
    }

    public interface b<T> {
        void onFail(PSSDK.ErrorInfo errorInfo);

        void onSuccess(PSSDK.FeedListLoadResult<T> feedListLoadResult);
    }

    public interface c<T> {
        void a();

        void a(T t10);
    }

    public static /* synthetic */ JSONArray a(String str) {
        JSONArray jSONArray = new JSONArray();
        if (!TextUtils.isEmpty(str)) {
            jSONArray.put(str);
        }
        if (jSONArray.length() == 0) {
            jSONArray.put(g.b());
        }
        return jSONArray;
    }

    public static /* synthetic */ JSONArray a(List list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
        }
        if (jSONArray.length() == 0) {
            jSONArray.put(g.b());
        }
        return jSONArray;
    }

    public static /* synthetic */ JSONArray b(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    public static JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, l.a().getPackageName());
            jSONObject.put("apk_sign", g.e());
            jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_USERID, g.k());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static void a(int i7, int i9, b<ShortPlay> bVar) {
        if (i7 <= 0) {
            if (bVar != null) {
                bVar.onFail(new PSSDK.ErrorInfo(-1, "index should be great than 0"));
            }
        } else if (i9 <= 0) {
            if (bVar != null) {
                bVar.onFail(new PSSDK.ErrorInfo(-1, "count should be great than 0"));
            }
        } else if (bVar == null) {
            e.a("request feed list cancelled by listener is null");
        } else {
            n.a(new AnonymousClass10("req_feed_list", i7, i9, bVar));
        }
    }

    public static void a(i iVar, PSSDK.ActionResultListener actionResultListener) {
        n.a(new AnonymousClass3("ref_pla_tok", iVar, actionResultListener));
    }

    public static void a(i iVar, boolean z3, PSSDK.ActionResultListener actionResultListener) {
        n.a(new AnonymousClass2("reportLike", iVar, z3, actionResultListener));
    }

    public static /* synthetic */ void a(final PSSDK.ActionResultListener actionResultListener) {
        if (l.d() == 0) {
            actionResultListener.onFail(PSSDK.ErrorInfo.SDK_NOT_INITIALIZED);
        } else {
            l.a(new PSSDK.PSSDKInitListener() { // from class: com.bytedance.sdk.shortplay.a.f.7
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.PSSDKInitListener
                public final void onInitFinished(boolean z3, PSSDK.ErrorInfo errorInfo) {
                    if (!z3) {
                        PSSDK.ActionResultListener actionResultListener2 = actionResultListener;
                        if (actionResultListener2 != null) {
                            actionResultListener2.onFail(errorInfo);
                            return;
                        }
                        return;
                    }
                    if (l.f18908b) {
                        o.a(actionResultListener);
                        return;
                    }
                    PSSDK.ActionResultListener actionResultListener3 = actionResultListener;
                    if (actionResultListener3 != null) {
                        actionResultListener3.onFail(PSSDK.ErrorInfo.SDK_NOT_AVAILABLE_BY_AGE_LOWER_THAN_18);
                    }
                }
            });
        }
    }

    public static void a(ShortPlay shortPlay, int i7, int i9, b<i> bVar, boolean z3) {
        n.a(new AnonymousClass12("req_epi_list", shortPlay, i7, i9, bVar, z3));
    }

    public static void a(ShortPlay shortPlay, boolean z3, PSSDK.ActionResultListener actionResultListener) {
        n.a(new AnonymousClass13("reportCollect", shortPlay, z3, actionResultListener));
    }

    public static void a(String str, PSSDK.CategoryListResultListener categoryListResultListener) {
        n.a(new AnonymousClass5("req_cate_list", str, categoryListResultListener));
    }

    public static void a(String str, boolean z3, int i7, int i9, b<ShortPlay> bVar) {
        if (bVar == null) {
            e.a("search cancelled by listener is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            bVar.onFail(new PSSDK.ErrorInfo(-1, "keyword is invalid"));
            return;
        }
        if (i7 <= 0) {
            bVar.onFail(new PSSDK.ErrorInfo(-1, "pageIndex should be great than 0"));
        } else if (i9 <= 0) {
            bVar.onFail(new PSSDK.ErrorInfo(-1, "pageSize should be great than 0"));
        } else {
            n.a(new AnonymousClass8(AppLovinEventTypes.USER_EXECUTED_SEARCH, str, z3, i7, i9, bVar));
        }
    }

    public static void a(List<String> list, c<HashMap<String, a>> cVar) {
        if (!TextUtils.isEmpty(g.k())) {
            n.a(new AnonymousClass11("req_behavior", list, cVar));
        } else {
            new PSSDK.ErrorInfo(-1, "user id is empty");
            cVar.a();
        }
    }

    public static void a(List<Long> list, List<Long> list2, List<Long> list3, int i7, int i9, int i10, b<ShortPlay> bVar) {
        if (i7 <= 0) {
            if (bVar != null) {
                bVar.onFail(new PSSDK.ErrorInfo(-1, "index should be great than 0"));
            }
        } else if (i9 <= 0) {
            if (bVar != null) {
                bVar.onFail(new PSSDK.ErrorInfo(-1, "count should be great than 0"));
            }
        } else if (bVar == null) {
            e.a("request feed list cancelled by listener is null");
        } else {
            n.a(new AnonymousClass9("req_feed_list", list, list2, i7, i9, i10, list3, bVar));
        }
    }

    public static void a(JSONObject jSONObject, String str) {
        final k kVarA = k.a();
        String string = jSONObject.toString();
        final k.c cVar = new k.c() { // from class: com.bytedance.sdk.shortplay.a.f.4
            @Override // com.bytedance.sdk.shortplay.a.k.b
            public final void a(IOException iOException) {
            }

            @Override // com.bytedance.sdk.shortplay.a.k.b
            public final /* bridge */ /* synthetic */ boolean a(X x3, String str2) {
                return false;
            }
        };
        P p7 = new P();
        p7.j(str);
        p7.g(V.create(string, k.f18887a));
        kVarA.f18889b.b(p7.b()).c(new InterfaceC0603k() { // from class: com.bytedance.sdk.shortplay.a.k.3
            @Override // Pb.InterfaceC0603k
            public final void onFailure(@NonNull InterfaceC0602j interfaceC0602j, @NonNull IOException iOException) {
                cVar.a(iOException);
            }

            @Override // Pb.InterfaceC0603k
            public final void onResponse(@NonNull InterfaceC0602j interfaceC0602j, @NonNull X x3) throws IOException {
                c cVar2 = cVar;
                if (cVar2 != null) {
                    int i7 = x3.f6531d;
                    if (i7 != 200) {
                        cVar2.a(new IOException("response code is ".concat(String.valueOf(i7))));
                        return;
                    }
                    b0 b0Var = x3.f6534g;
                    if (b0Var == null) {
                        cVar2.a(new IOException("response body is null"));
                    } else {
                        cVar.a(x3, b0Var.string());
                    }
                }
            }
        });
    }
}
