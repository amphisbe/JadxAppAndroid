package com.bytedance.sdk.shortplay.a;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.N;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.sdk.shortplay.a.d;
import com.bytedance.sdk.shortplay.a.f;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.api.EpisodeData;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.formal.shortsky.R;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import m.AbstractC3879d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends ShortPlayFragment implements Handler.Callback, com.bytedance.sdk.shortplay.a.a.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Resolution f18916a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference<m> f18917d;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f18918A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f18920C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f18921D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f18922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    com.bytedance.sdk.shortplay.a.a.f f18923c;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ShortPlay f18929l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private PSSDK.DetailPageConfig f18930m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private PSSDK.ShortPlayDetailPageListener f18931n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f18932o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f18933p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f18934q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ViewPager2 f18935r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f18936s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f18937t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f18939v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f18940w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private PSSDK.DrawAdProvider f18941x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private FrameLayout f18942y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f18943z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f18924e = new Handler(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<Integer> f18925f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashSet<Integer> f18926g = new HashSet<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<Integer> f18927h = new HashSet<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HashMap<Integer, com.bytedance.sdk.shortplay.a.a.b> f18928i = new HashMap<>();
    private final Set<Integer> j = Collections.synchronizedSet(new HashSet());
    private final ConcurrentHashMap<Integer, Long> k = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f18938u = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private float f18919B = 1.0f;

    public static final class a implements f.b<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<Integer> f18974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final WeakReference<m> f18975d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f18976e = SystemClock.elapsedRealtime();

        public a(int i7, int i9, Set<Integer> set, m mVar) {
            this.f18972a = i7;
            this.f18973b = i9;
            this.f18974c = set;
            this.f18975d = new WeakReference<>(mVar);
        }

        @Override // com.bytedance.sdk.shortplay.a.f.b
        public final void onFail(PSSDK.ErrorInfo errorInfo) {
            for (int i7 = this.f18972a; i7 < this.f18972a + this.f18973b; i7++) {
                this.f18974c.remove(Integer.valueOf(i7));
            }
            m mVar = this.f18975d.get();
            if (mVar == null) {
                return;
            }
            m.a(mVar, errorInfo, this.f18972a, this.f18973b);
        }

        @Override // com.bytedance.sdk.shortplay.a.f.b
        public final void onSuccess(PSSDK.FeedListLoadResult<i> feedListLoadResult) {
            m mVar = this.f18975d.get();
            if (mVar == null) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            for (i iVar : feedListLoadResult.dataList) {
                iVar.f18883f = this.f18976e;
                iVar.f18884g = jElapsedRealtime;
            }
            m.a(mVar, feedListLoadResult);
        }
    }

    public m() {
        PSSDK.Config configB = l.b();
        if (configB != null && configB.debug) {
            e.a("fragment <init>, ", this, ", vod_did=", TTVideoEngine.getDeviceID());
        }
        this.f18922b = UUID.randomUUID().toString();
    }

    private void h() {
        if (this.f18933p || !this.f18934q || this.f18923c == null) {
            return;
        }
        this.f18933p = true;
        this.f18936s.setVisibility(8);
        this.f18937t.setVisibility(8);
        this.f18923c.a(false);
        onEnterImmersiveMode();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final int b(i iVar) {
        PSSDK.DetailPageConfig detailPageConfig;
        if (this.f18918A || iVar == null || (detailPageConfig = this.f18930m) == null || iVar.f18879b.index != this.f18921D) {
            return 0;
        }
        return detailPageConfig.startPlayAtTimeSeconds;
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final long c(i iVar) {
        Long l9;
        if (iVar == null || (l9 = this.k.get(Integer.valueOf(iVar.f18879b.index))) == null) {
            return 0L;
        }
        return l9.longValue();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final ShortPlayFragment f() {
        return this;
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final boolean g() {
        return this.f18920C;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(@NonNull Message message) {
        if (message.what != 1) {
            return false;
        }
        h();
        return false;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final boolean isNeedBlock(ShortPlay shortPlay, int i7) {
        if (this.f18931n == null || this.f18925f.contains(Integer.valueOf(i7))) {
            return false;
        }
        boolean zIsNeedBlock = this.f18931n.isNeedBlock(shortPlay, i7);
        if (!zIsNeedBlock) {
            this.f18925f.add(Integer.valueOf(i7));
        }
        return zIsNeedBlock;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        e.a("fragment <onAttach>, ", this);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        e.a("fragment <onCreateView>, ", this);
        View viewInflate = layoutInflater.inflate(R.layout.pssdk_detail_fragment, viewGroup, false);
        if (this.f18930m == null) {
            return viewInflate;
        }
        this.f18935r = (ViewPager2) viewInflate.findViewById(R.id.pssdk_vp2);
        com.bytedance.sdk.shortplay.a.a.f fVar = new com.bytedance.sdk.shortplay.a.a.f(this.f18929l, this.f18930m, this);
        this.f18923c = fVar;
        this.f18935r.setAdapter(fVar);
        this.f18935r.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.bytedance.sdk.shortplay.a.m.1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f18945b = -1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f18946c = 0;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i7) {
                int currentItem;
                int i9;
                super.onPageScrollStateChanged(i7);
                this.f18946c = i7;
                if (i7 != 0 || (i9 = this.f18945b) == (currentItem = m.this.f18935r.getCurrentItem())) {
                    return;
                }
                m.a(m.this, currentItem, i9);
                this.f18945b = currentItem;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i7) {
                int i9;
                super.onPageSelected(i7);
                if (this.f18946c == 0 && (i9 = this.f18945b) != i7) {
                    m.a(m.this, i7, i9);
                    this.f18945b = i7;
                }
            }
        });
        this.f18937t = (TextView) viewInflate.findViewById(R.id.pssdk_detail_page_title);
        this.f18936s = viewInflate.findViewById(R.id.pssdk_detail_close);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.pssdk_detail_bottom_container);
        this.f18942y = frameLayout;
        PSSDK.DetailPageConfig detailPageConfig = this.f18930m;
        if (detailPageConfig != null) {
            frameLayout.setVisibility(detailPageConfig.displayBottomView ? 0 : 8);
            PSSDK.DetailPageConfig detailPageConfig2 = this.f18930m;
            if (detailPageConfig2.hideLeftTopCloseAndTitle || !detailPageConfig2.textVisibility.get(1, true)) {
                this.f18936s.setVisibility(8);
                this.f18937t.setVisibility(8);
            } else {
                int i7 = this.f18930m.textSizes.get(1, -1);
                if (i7 > 0) {
                    this.f18937t.setTextSize(i7);
                }
                int i9 = this.f18930m.textColors.get(1, 0);
                if (i9 != 0) {
                    this.f18937t.setTextColor(i9);
                }
                Typeface typeface = this.f18930m.textTypeFaces.get(1, null);
                if (typeface != null) {
                    this.f18937t.setTypeface(typeface);
                }
                this.f18936s.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.shortplay.a.m.5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        N activity;
                        if ((m.this.f18930m == null || m.this.f18930m.closeListener == null || !m.this.f18930m.closeListener.onCloseClicked()) && (activity = m.this.getActivity()) != null) {
                            activity.finish();
                        }
                    }
                });
            }
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        e.a("fragment <onDestroy>, ", this);
        if (this.f18929l == null) {
            return;
        }
        com.bytedance.sdk.shortplay.a.a.f fVar = this.f18923c;
        if (fVar != null) {
            Iterator<com.bytedance.sdk.shortplay.a.a.e> it = fVar.f18706b.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            fVar.f18706b.clear();
            fVar.f18708d = null;
            fVar.f18709e = -1;
        }
        WeakReference<m> weakReference = f18917d;
        if (weakReference != null && this == weakReference.get()) {
            f18917d = null;
        }
        this.f18928i.values();
        this.f18926g.clear();
        PSSDK.DrawAdProvider drawAdProvider = this.f18941x;
        if (drawAdProvider != null) {
            drawAdProvider.onDestroy();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onEnterImmersiveMode() {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f18931n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onEnterImmersiveMode();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onExitImmersiveMode() {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f18931n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onExitImmersiveMode();
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onItemSelected(int i7, PSSDK.ShortPlayDetailPageListener.ItemType itemType, int i9) {
        e.a("onItemSelected", Integer.valueOf(i7), itemType);
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f18931n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onItemSelected(i7, itemType, i9);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final List<View> onObtainPlayerControlViews() {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f18931n;
        if (shortPlayDetailPageListener == null) {
            return null;
        }
        final List<View> listOnObtainPlayerControlViews = shortPlayDetailPageListener.onObtainPlayerControlViews();
        if (listOnObtainPlayerControlViews != null && !listOnObtainPlayerControlViews.isEmpty() && !this.f18943z) {
            this.f18943z = true;
            d.a("controlview_add", (i) null, this.f18929l, new d.a() { // from class: com.bytedance.sdk.shortplay.a.m.11
                @Override // com.bytedance.sdk.shortplay.a.d.a
                public final JSONObject a() {
                    PSSDK.ControlViewType controlViewType;
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        HashSet<Integer> hashSet = new HashSet();
                        for (KeyEvent.Callback callback : listOnObtainPlayerControlViews) {
                            if ((callback instanceof PSSDK.IControlView) && (controlViewType = ((PSSDK.IControlView) callback).getControlViewType()) != null) {
                                hashSet.add(Integer.valueOf(controlViewType.type));
                            }
                        }
                        for (Integer num : hashSet) {
                            if (sb2.length() > 0) {
                                sb2.append(',');
                            }
                            sb2.append(num);
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("list", sb2.toString());
                        return jSONObject;
                    } catch (JSONException unused) {
                        return null;
                    }
                }
            });
        }
        return listOnObtainPlayerControlViews;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        com.bytedance.sdk.shortplay.a.a.e eVar;
        super.onPause();
        e.a("fragment <onPause>", this);
        this.f18934q = false;
        if (this.f18929l == null || this.f18923c == null) {
            return;
        }
        this.f18924e.removeMessages(1);
        com.bytedance.sdk.shortplay.a.a.f fVar = this.f18923c;
        if (fVar == null || (eVar = fVar.f18708d) == null) {
            return;
        }
        eVar.f();
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final boolean onPlayFailed(PSSDK.ErrorInfo errorInfo) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f18931n;
        if (shortPlayDetailPageListener != null) {
            return shortPlayDetailPageListener.onPlayFailed(errorInfo);
        }
        return false;
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onProgressChange(ShortPlay shortPlay, int i7, int i9, int i10) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f18931n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onProgressChange(shortPlay, i7, i9, i10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        e.a("fragment <onResume>, ", this);
        this.f18934q = true;
        if (this.f18929l == null || this.f18923c == null) {
            return;
        }
        if (!this.f18932o) {
            this.f18932o = true;
            this.f18935r.setCurrentItem(this.f18930m.startPlayIndex - 1, false);
        }
        i iVarA = this.f18923c.a();
        if (iVarA != null) {
            this.k.put(Integer.valueOf(iVarA.f18879b.index), Long.valueOf(SystemClock.elapsedRealtime()));
        }
        com.bytedance.sdk.shortplay.a.a.e eVar = this.f18923c.f18708d;
        if (eVar != null) {
            eVar.a();
        }
        f18917d = new WeakReference<>(this);
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onShortPlayPlayed(ShortPlay shortPlay, int i7) {
        com.bytedance.sdk.shortplay.a.a.f fVar;
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f18931n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onShortPlayPlayed(shortPlay, i7);
        }
        float f5 = this.f18919B;
        if (f5 == 1.0f || (fVar = this.f18923c) == null) {
            return;
        }
        fVar.a(f5);
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onVideoInfoFetched(ShortPlay shortPlay, int i7, PSSDK.VideoPlayInfo videoPlayInfo) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f18931n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onVideoInfoFetched(shortPlay, i7, videoPlayInfo);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onVideoPlayCompleted(ShortPlay shortPlay, int i7) {
        PSSDK.DetailPageConfig detailPageConfig;
        int currentItem;
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f18931n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onVideoPlayCompleted(shortPlay, i7);
        }
        if (b() || (detailPageConfig = this.f18930m) == null || !detailPageConfig.autoPlayNextEnable || detailPageConfig.playSingleItem || this.f18923c == null || (currentItem = this.f18935r.getCurrentItem()) >= this.f18923c.getItemCount() - 1) {
            return;
        }
        a(currentItem + 1, true);
        a(false);
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void onVideoPlayStateChanged(ShortPlay shortPlay, int i7, int i9) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f18931n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.onVideoPlayStateChanged(shortPlay, i7, i9);
        }
        if (b()) {
            return;
        }
        if (i9 != 1) {
            this.f18924e.removeMessages(1);
            a(false);
            return;
        }
        if (!this.f18933p && this.f18930m.idleTimeMs > 0 && !this.f18939v && !this.f18940w) {
            this.f18924e.removeMessages(1);
            this.f18924e.sendEmptyMessageDelayed(1, this.f18930m.idleTimeMs);
        }
        if (this.f18930m == null || this.f18918A || this.f18921D != i7) {
            return;
        }
        this.f18918A = true;
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void pausePlay() {
        com.bytedance.sdk.shortplay.a.a.e eVar;
        e.a("fragment.pausePlay, ", this);
        if (this.f18929l == null || this.f18923c == null || b() || (eVar = this.f18923c.f18708d) == null) {
            return;
        }
        eVar.k();
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void preLoadVideo(final PSSDK.ActionResultListener actionResultListener) {
        ShortPlay shortPlay = this.f18929l;
        if (shortPlay == null || this.f18930m == null) {
            return;
        }
        e.a("preLoadVideo: ", shortPlay, this);
        if (this.f18929l.episodes != null) {
            for (int i7 = 0; i7 < this.f18929l.episodes.size(); i7++) {
                EpisodeData episodeData = this.f18929l.episodes.get(i7);
                if (episodeData.index == this.f18930m.startPlayIndex) {
                    e.a("preLoadVideo: direct preload " + episodeData.index, this.f18929l, this);
                    q.a(new i(this.f18929l, episodeData), actionResultListener);
                    return;
                }
            }
        }
        e.a("preLoadVideo: request data for " + this.f18930m.startPlayIndex, this.f18929l, this);
        f.a(this.f18929l, this.f18930m.startPlayIndex, 1, new f.b<i>() { // from class: com.bytedance.sdk.shortplay.a.m.10
            @Override // com.bytedance.sdk.shortplay.a.f.b
            public final void onFail(PSSDK.ErrorInfo errorInfo) {
                PSSDK.ActionResultListener actionResultListener2 = actionResultListener;
                if (actionResultListener2 != null) {
                    actionResultListener2.onFail(errorInfo);
                }
            }

            @Override // com.bytedance.sdk.shortplay.a.f.b
            public final void onSuccess(PSSDK.FeedListLoadResult<i> feedListLoadResult) {
                List<i> list = feedListLoadResult.dataList;
                if (!list.isEmpty()) {
                    q.a(list.get(0), actionResultListener);
                    return;
                }
                PSSDK.ActionResultListener actionResultListener2 = actionResultListener;
                if (actionResultListener2 != null) {
                    actionResultListener2.onFail(new PSSDK.ErrorInfo(-1, "data is empty"));
                }
            }
        }, true);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void requestStartImmersiveMode() {
        e.a("fragment.requestStartImmersiveMode, ", this);
        if (b()) {
            return;
        }
        this.f18940w = true;
        h();
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void requestStopImmersiveMode() {
        e.a("fragment.requestStopImmersiveMode, ", this);
        if (b()) {
            return;
        }
        this.f18940w = true;
        a(true);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setBottomExtraViewContent(View view, ShortPlayFragment.BottomViewType bottomViewType) {
        e.a("fragment.setBottomExtraViewContent, ", view, bottomViewType, this);
        PSSDK.DetailPageConfig detailPageConfig = this.f18930m;
        if (detailPageConfig == null || !detailPageConfig.displayBottomView || this.f18942y == null || bottomViewType == null) {
            return;
        }
        if (view == null || view.getParent() != this.f18942y) {
            if (this.f18942y.getChildCount() > 0) {
                this.f18942y.removeAllViews();
            }
            if (view == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
                layoutParams2.gravity = 17;
                view.setLayoutParams(layoutParams2);
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            this.f18942y.addView(view);
            if (bottomViewType == ShortPlayFragment.BottomViewType.AD) {
                com.bytedance.sdk.shortplay.a.a.f fVar = this.f18923c;
                i iVarA = fVar != null ? fVar.a() : null;
                final int i7 = iVarA != null ? iVarA.f18879b.index : 0;
                d.a("banner_ad_show", iVarA, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.m.9
                    @Override // com.bytedance.sdk.shortplay.a.d.a
                    public final JSONObject a() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put(TextureRenderKeys.KEY_IS_INDEX, i7);
                        } catch (JSONException unused) {
                        }
                        return jSONObject;
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setCurrentPlayTimeSeconds(int i7) {
        com.bytedance.sdk.shortplay.a.a.f fVar;
        com.bytedance.sdk.shortplay.a.a.e eVar;
        e.a("fragment.setCurrentPlayTimeSeconds, ", Integer.valueOf(i7), this);
        if (b() || i7 < 0 || (fVar = this.f18923c) == null || (eVar = fVar.f18708d) == null) {
            return;
        }
        eVar.c(i7);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setMuted(boolean z3) {
        com.bytedance.sdk.shortplay.a.a.e eVar;
        e.a("setMuted is ", Boolean.valueOf(z3), ", ", this);
        if (b()) {
            return;
        }
        this.f18920C = z3;
        com.bytedance.sdk.shortplay.a.a.f fVar = this.f18923c;
        if (fVar == null || (eVar = fVar.f18708d) == null) {
            return;
        }
        eVar.a(z3);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setResolution(final Resolution resolution) {
        e.a("setResolution: ", resolution, ", ", this);
        if (this.f18929l == null || this.f18923c == null || b() || resolution == null) {
            return;
        }
        n.a(new n.a("setResolution") { // from class: com.bytedance.sdk.shortplay.a.m.8
            @Override // java.lang.Runnable
            public final void run() {
                m.f18916a = resolution;
                com.bytedance.sdk.shortplay.a.a.f fVar = m.this.f18923c;
                Resolution resolution2 = resolution;
                com.bytedance.sdk.shortplay.a.a.e eVar = fVar.f18708d;
                if (eVar != null) {
                    eVar.a(resolution2);
                }
            }
        }, true);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void setVideoSpeed(float f5) {
        e.a("setVideoSpeed: ", Float.valueOf(f5), this);
        if (!b() && f5 >= 0.0f) {
            this.f18919B = f5;
            com.bytedance.sdk.shortplay.a.a.f fVar = this.f18923c;
            if (fVar != null) {
                fVar.a(f5);
            }
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
    public final void showAdIfNeed(ShortPlay shortPlay, int i7, PSSDK.ShortPlayBlockResultListener shortPlayBlockResultListener) {
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void startPlay() {
        com.bytedance.sdk.shortplay.a.a.e eVar;
        e.a("fragment.startPlay, ", this);
        if (this.f18929l == null || this.f18923c == null || b() || (eVar = this.f18923c.f18708d) == null) {
            return;
        }
        eVar.j();
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void startPlayIndex(int i7) {
        e.a("startPlayIndex: ", Integer.valueOf(i7), this);
        if (b()) {
            return;
        }
        a(i7, 0);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void startPlayIndexAndTimeSeconds(int i7, int i9) {
        e.a("startPlayIndexAndTime: ", Integer.valueOf(i7), Integer.valueOf(i9), this);
        if (b()) {
            return;
        }
        a(i7, i9);
    }

    @Override // com.bytedance.sdk.shortplay.api.ShortPlayFragment
    public final void stopPlay() {
        com.bytedance.sdk.shortplay.a.a.e eVar;
        e.a("fragment.stopPlay, ", this);
        if (this.f18929l == null || this.f18923c == null || b() || (eVar = this.f18923c.f18708d) == null) {
            return;
        }
        eVar.i();
    }

    public static m a() {
        WeakReference<m> weakReference = f18917d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final String d() {
        return this.f18922b;
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final boolean e() {
        return this.f18934q;
    }

    private void a(int i7, int i9) {
        com.bytedance.sdk.shortplay.a.a.f fVar;
        ShortPlay shortPlay = this.f18929l;
        if (shortPlay == null || (fVar = this.f18923c) == null || this.f18930m == null) {
            return;
        }
        if (i7 <= 0 || i7 > shortPlay.total) {
            e.a("startPlayIndex: invalid index ", Integer.valueOf(i7), ",", this);
            return;
        }
        if (i9 < 0) {
            i9 = 0;
        }
        i iVarA = fVar.a();
        if (iVarA != null && iVarA.f18879b.index == i7) {
            setCurrentPlayTimeSeconds(i9);
            return;
        }
        PSSDK.DetailPageConfig detailPageConfig = this.f18930m;
        if (detailPageConfig.playSingleItem) {
            this.f18921D = i7;
            detailPageConfig.startPlayAtTimeSeconds = i9;
            this.f18918A = false;
            this.f18923c.a(this.f18929l);
            this.f18923c.notifyItemChanged(0);
            return;
        }
        int iA = this.f18923c.a(i7);
        if (iA < 0) {
            e.a("requestStartPlayIndex: invalid position, ", Integer.valueOf(i7), ",", this);
            return;
        }
        this.f18921D = i7;
        this.f18930m.startPlayAtTimeSeconds = i9;
        this.f18918A = false;
        a(iA, false);
        a(false);
    }

    public final boolean b() {
        N activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            return false;
        }
        e.a("activity is not safe, ".concat(String.valueOf(this)));
        return true;
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final void c() {
        a(false);
    }

    private void a(int i7, boolean z3) {
        this.f18938u = i7;
        this.f18935r.setCurrentItem(i7, z3);
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final void a(i iVar) {
        int i7;
        int i9;
        int i10;
        if (this.j.contains(Integer.valueOf(iVar.f18879b.index))) {
            return;
        }
        int i11 = iVar.f18879b.index;
        if (!this.f18930m.playSingleItem) {
            int i12 = 5;
            int iA = com.bytedance.sdk.shortplay.a.d.a.a("detail_req_page_size_expand_radius", 5);
            if (iA >= 0 && iA <= 10) {
                i12 = iA;
            }
            boolean z3 = true;
            i7 = 1;
            boolean z7 = true;
            for (int i13 = 1; i13 <= i12; i13++) {
                if (!z3 || i11 - 1 <= 0 || this.j.contains(Integer.valueOf(i10))) {
                    z3 = false;
                } else {
                    i11--;
                    i7++;
                }
                if (!z7 || (i9 = i11 + i7) > this.f18929l.total || this.j.contains(Integer.valueOf(i9))) {
                    z7 = false;
                } else {
                    i7++;
                }
                if (!z7 && !z3) {
                    break;
                }
            }
        } else {
            i7 = 1;
        }
        for (int i14 = i11; i14 < i11 + i7; i14++) {
            this.j.add(Integer.valueOf(i14));
        }
        f.a(this.f18929l, i11, i7, (f.b<i>) new a(i11, i7, this.j, this), true);
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final void a(final i iVar, final PSSDK.ShortPlayBlockResultListener shortPlayBlockResultListener) {
        PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener = this.f18931n;
        if (shortPlayDetailPageListener != null) {
            shortPlayDetailPageListener.showAdIfNeed(this.f18929l, iVar.f18879b.index, new PSSDK.ShortPlayBlockResultListener() { // from class: com.bytedance.sdk.shortplay.a.m.12
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayBlockResultListener
                public final void onShortPlayUnlocked() {
                    e.a("onShortPlayUnlocked: ", AbstractC3879d.p(new StringBuilder(), iVar.f18879b.index, ", "), this);
                    m.this.f18925f.add(Integer.valueOf(iVar.f18879b.index));
                    iVar.f18886i = SystemClock.elapsedRealtime();
                    if (m.this.f18934q) {
                        shortPlayBlockResultListener.onShortPlayUnlocked();
                    }
                }
            });
        }
    }

    public static /* synthetic */ void a(m mVar, final int i7, int i9) {
        View viewOnObtainAdView;
        com.bytedance.sdk.shortplay.a.a.e next;
        if (mVar.f18923c == null || mVar.b()) {
            return;
        }
        i iVarA = mVar.f18923c.a();
        int i10 = -1;
        if (i9 >= 0 && iVarA != null && mVar.f18938u == -1) {
            if (i7 > i9) {
                d.a(2, mVar.f18922b, iVarA);
            } else if (i7 < i9) {
                d.a(1, mVar.f18922b, iVarA);
            }
        }
        mVar.f18938u = -1;
        com.bytedance.sdk.shortplay.a.a.f fVar = mVar.f18923c;
        final i iVar = null;
        if (fVar.f18709e != i7) {
            fVar.f18709e = i7;
            Iterator<com.bytedance.sdk.shortplay.a.a.e> it = fVar.f18706b.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.getAdapterPosition() == i7) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            com.bytedance.sdk.shortplay.a.a.e eVar = fVar.f18708d;
            if (eVar != null && eVar != next) {
                eVar.i();
            }
            if (next != null && next != fVar.f18708d) {
                next.a();
            }
            fVar.f18708d = next;
        }
        com.bytedance.sdk.shortplay.a.a.f fVar2 = mVar.f18923c;
        if (i7 >= 0 && i7 < fVar2.f18705a.size()) {
            com.bytedance.sdk.shortplay.a.a.c cVar = fVar2.f18705a.get(i7);
            if (cVar instanceof com.bytedance.sdk.shortplay.a.a.d) {
                iVar = ((com.bytedance.sdk.shortplay.a.a.d) cVar).f18704a;
            }
        }
        if (iVar != null) {
            mVar.k.put(Integer.valueOf(iVar.f18879b.index), Long.valueOf(SystemClock.elapsedRealtime()));
            if (i7 == 0 && mVar.f18937t.isInLayout()) {
                mVar.f18937t.post(new Runnable() { // from class: com.bytedance.sdk.shortplay.a.m.6
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (m.this.b()) {
                            return;
                        }
                        m.this.f18937t.setText(m.this.getString(R.string.psssdk_detail_title, Integer.valueOf(iVar.f18879b.index)));
                    }
                });
            } else {
                mVar.f18937t.setText(mVar.getString(R.string.psssdk_detail_title, Integer.valueOf(iVar.f18879b.index)));
            }
            if (mVar.f18941x != null && !mVar.f18926g.isEmpty()) {
                boolean z3 = false;
                boolean z7 = i7 - i9 >= 0;
                int i11 = iVar.f18879b.index;
                int i12 = 5;
                while (true) {
                    if (i12 <= 0) {
                        break;
                    }
                    if (mVar.f18926g.contains(Integer.valueOf(i11)) && !mVar.f18927h.contains(Integer.valueOf(i11))) {
                        mVar.f18941x.onPrepareAd();
                        mVar.f18927h.add(Integer.valueOf(i11));
                        break;
                    } else {
                        i11 += z7 ? 1 : -1;
                        i12--;
                    }
                }
                for (int i13 = iVar.f18879b.index - 1; i13 <= iVar.f18879b.index + 1 && i13 <= mVar.f18929l.total; i13++) {
                    int iA = mVar.f18923c.a(i13) + 1;
                    if (iA >= 0 && mVar.f18926g.contains(Integer.valueOf(i13)) && iA >= 0 && (viewOnObtainAdView = mVar.f18941x.onObtainAdView(iA, i13)) != null) {
                        mVar.f18926g.remove(Integer.valueOf(i13));
                        com.bytedance.sdk.shortplay.a.a.b bVar = mVar.f18928i.get(Integer.valueOf(i13));
                        if (bVar == null) {
                            bVar = new com.bytedance.sdk.shortplay.a.a.b(mVar.f18929l, i13, viewOnObtainAdView);
                            mVar.f18928i.put(Integer.valueOf(i13), bVar);
                        }
                        com.bytedance.sdk.shortplay.a.a.f fVar3 = mVar.f18923c;
                        fVar3.f18705a.add(iA, bVar);
                        fVar3.notifyItemInserted(iA);
                        if (iA == i7) {
                            z3 = true;
                        }
                    }
                }
                if (z3) {
                    mVar.f18935r.post(new Runnable() { // from class: com.bytedance.sdk.shortplay.a.m.7
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (m.this.b()) {
                                return;
                            }
                            m.this.f18935r.setCurrentItem(i7 + 1, false);
                        }
                    });
                }
            }
        } else {
            mVar.f18937t.setText("");
        }
        int itemViewType = mVar.f18923c.getItemViewType(i7);
        PSSDK.ShortPlayDetailPageListener.ItemType itemType = itemViewType == 1 ? PSSDK.ShortPlayDetailPageListener.ItemType.VIDEO : PSSDK.ShortPlayDetailPageListener.ItemType.AD;
        if (itemViewType == 1 && iVar != null) {
            i10 = iVar.f18879b.index;
        }
        mVar.onItemSelected(i7, itemType, i10);
    }

    public static /* synthetic */ void a(m mVar, final PSSDK.ErrorInfo errorInfo, final int i7, final int i9) {
        n.b(new n.a("onFail") { // from class: com.bytedance.sdk.shortplay.a.m.4
            @Override // java.lang.Runnable
            public final void run() {
                int i10;
                int i11;
                if (m.this.b()) {
                    return;
                }
                i iVarA = m.this.f18923c.a();
                if (iVarA != null && (i10 = iVarA.f18879b.index) >= (i11 = i7) && i10 < i11 + i9) {
                    com.bytedance.sdk.shortplay.a.a.e eVar = m.this.f18923c.f18708d;
                    if (eVar instanceof com.bytedance.sdk.shortplay.a.a.g) {
                        ((com.bytedance.sdk.shortplay.a.a.g) eVar).l();
                    }
                }
                boolean zOnPlayFailed = m.this.onPlayFailed(errorInfo);
                e.a("cancelToast is ", Boolean.valueOf(zOnPlayFailed), ", ", this);
                if (zOnPlayFailed) {
                    return;
                }
                PSSDK.ErrorInfo errorInfo2 = errorInfo;
                if (errorInfo2.code == 10011 && !TextUtils.isEmpty(errorInfo2.msg)) {
                    Toast.makeText(m.this.getContext(), errorInfo.msg, 0).show();
                    return;
                }
                Toast.makeText(m.this.getContext(), m.this.getString(R.string.pssdk_load_fail) + " " + errorInfo.code, 0).show();
            }
        });
    }

    public static /* synthetic */ void a(m mVar, final PSSDK.FeedListLoadResult feedListLoadResult) {
        n.b(new n.a("appendData") { // from class: com.bytedance.sdk.shortplay.a.m.2
            @Override // java.lang.Runnable
            public final void run() {
                if (m.this.b() || feedListLoadResult.dataList.isEmpty()) {
                    return;
                }
                com.bytedance.sdk.shortplay.a.a.f fVar = m.this.f18923c;
                List<T> list = feedListLoadResult.dataList;
                if (list != 0 && !list.isEmpty()) {
                    Iterator it = list.iterator();
                    int i7 = 0;
                    int i9 = -1;
                    int i10 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i7 = i9;
                            break;
                        }
                        i iVar = (i) it.next();
                        int i11 = iVar.f18879b.index;
                        PSSDK.DetailPageConfig detailPageConfig = fVar.f18707c;
                        if (detailPageConfig.playSingleItem) {
                            if (i11 == detailPageConfig.startPlayIndex && !fVar.f18705a.isEmpty()) {
                                com.bytedance.sdk.shortplay.a.a.c cVar = fVar.f18705a.get(0);
                                if (cVar instanceof com.bytedance.sdk.shortplay.a.a.d) {
                                    com.bytedance.sdk.shortplay.a.a.d dVar = (com.bytedance.sdk.shortplay.a.a.d) cVar;
                                    if (dVar.f18704a.f18879b.index == i11) {
                                        dVar.f18704a = iVar;
                                        i10 = 0;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (i11 > 0 && i11 <= fVar.f18705a.size()) {
                            int i12 = i11 - 1;
                            while (true) {
                                if (i12 < fVar.f18705a.size()) {
                                    com.bytedance.sdk.shortplay.a.a.c cVar2 = fVar.f18705a.get(i12);
                                    if (cVar2 instanceof com.bytedance.sdk.shortplay.a.a.d) {
                                        com.bytedance.sdk.shortplay.a.a.d dVar2 = (com.bytedance.sdk.shortplay.a.a.d) cVar2;
                                        if (dVar2.f18704a.f18879b.index == i11) {
                                            dVar2.f18704a = iVar;
                                            if (i9 == -1) {
                                                i9 = i12;
                                            }
                                            i10 = i12;
                                        }
                                    }
                                    i12++;
                                }
                            }
                        }
                    }
                    if (i7 >= 0 && i10 >= i7) {
                        fVar.notifyItemRangeChanged(i7, (i10 - i7) + 1);
                    }
                }
                List<com.bytedance.sdk.shortplay.a.a.c> list2 = m.this.f18923c.f18705a;
                ArrayList arrayList = new ArrayList();
                for (com.bytedance.sdk.shortplay.a.a.c cVar3 : list2) {
                    if (cVar3 instanceof com.bytedance.sdk.shortplay.a.a.d) {
                        arrayList.add(((com.bytedance.sdk.shortplay.a.a.d) cVar3).f18704a);
                    }
                }
                q.a(arrayList);
            }
        });
        if (feedListLoadResult.fromCache) {
            ArrayList arrayList = new ArrayList();
            Iterator it = feedListLoadResult.dataList.iterator();
            while (it.hasNext()) {
                arrayList.add(((i) it.next()).f18879b.vid);
            }
            f.a(arrayList, new f.c<HashMap<String, f.a>>() { // from class: com.bytedance.sdk.shortplay.a.m.3
                @Override // com.bytedance.sdk.shortplay.a.f.c
                public final void a() {
                    m.this.b();
                }

                @Override // com.bytedance.sdk.shortplay.a.f.c
                public final /* synthetic */ void a(HashMap<String, f.a> map) {
                    final HashMap<String, f.a> map2 = map;
                    if (m.this.b()) {
                        return;
                    }
                    n.b(new n.a("update-behavior-data") { // from class: com.bytedance.sdk.shortplay.a.m.3.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            i iVar;
                            if (m.this.b() || m.this.f18923c == null) {
                                return;
                            }
                            com.bytedance.sdk.shortplay.a.a.f fVar = m.this.f18923c;
                            HashMap map3 = map2;
                            for (int i7 = 0; i7 < fVar.f18705a.size(); i7++) {
                                com.bytedance.sdk.shortplay.a.a.c cVar = fVar.f18705a.get(i7);
                                if ((cVar instanceof com.bytedance.sdk.shortplay.a.a.d) && (iVar = ((com.bytedance.sdk.shortplay.a.a.d) cVar).f18704a) != null) {
                                    f.a aVar = (f.a) map3.get(iVar.f18879b.vid + iVar.f18879b.id);
                                    if (aVar != null) {
                                        EpisodeData episodeData = iVar.f18879b;
                                        episodeData.totalLikeCount = aVar.f18863c;
                                        episodeData.isLiked = aVar.f18865e;
                                        ShortPlay shortPlay = iVar.f18878a;
                                        shortPlay.totalCollectCount = aVar.f18864d;
                                        shortPlay.isCollected = aVar.f18866f;
                                        fVar.notifyItemChanged(i7, aVar);
                                    }
                                }
                            }
                        }
                    });
                }
            });
        }
    }

    public final void a(@NonNull ShortPlay shortPlay, PSSDK.DetailPageConfig detailPageConfig, PSSDK.ShortPlayDetailPageListener shortPlayDetailPageListener) {
        this.f18929l = shortPlay;
        if (shortPlay.episodes == null) {
            shortPlay.episodes = new ArrayList<>();
        }
        if (detailPageConfig == null) {
            detailPageConfig = new PSSDK.DetailPageConfig.Builder().build();
        }
        int i7 = detailPageConfig.startPlayIndex;
        if (i7 <= 0 || i7 > shortPlay.total) {
            detailPageConfig.startPlayIndex = 1;
        }
        this.f18921D = detailPageConfig.startPlayIndex;
        if (shortPlayDetailPageListener == null) {
            shortPlayDetailPageListener = new com.bytedance.sdk.shortplay.a();
        }
        this.f18930m = detailPageConfig;
        this.f18931n = shortPlayDetailPageListener;
        if (detailPageConfig.displayBottomView && com.bytedance.sdk.shortplay.a.d.a.a("bottom_ad_control", -1) == 0) {
            detailPageConfig.displayBottomView = false;
        }
        this.f18939v = (detailPageConfig.textVisibility.get(1, true) || detailPageConfig.textVisibility.get(2, true) || detailPageConfig.textVisibility.get(3, true)) ? false : true;
        e.a("setData: shortplay id is,", Long.valueOf(shortPlay.id), ", playSingleItem is ", Boolean.valueOf(detailPageConfig.playSingleItem), ", ", this);
        PSSDK.AdCustomProvider adCustomProvider = detailPageConfig.adCustomProvider;
        if (adCustomProvider != null) {
            List<Integer> detailDrawAdPositions = adCustomProvider.getDetailDrawAdPositions();
            if (detailDrawAdPositions != null && !detailDrawAdPositions.isEmpty()) {
                Iterator<Integer> it = detailDrawAdPositions.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        it.remove();
                    }
                }
                if (!detailDrawAdPositions.isEmpty()) {
                    Collections.sort(detailDrawAdPositions);
                    Integer num = null;
                    for (Integer num2 : detailDrawAdPositions) {
                        if (num2.intValue() > 0 && num2.intValue() < shortPlay.total && (num == null || !num.equals(num2))) {
                            this.f18926g.add(num2);
                            num = num2;
                        }
                    }
                }
            }
            this.f18941x = detailPageConfig.adCustomProvider.getDrawAdProvider();
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.a.h
    public final void a(JSONObject jSONObject) {
        PSSDK.DetailPageConfig detailPageConfig = this.f18930m;
        if (detailPageConfig == null) {
            return;
        }
        try {
            jSONObject.put("play_single_item", detailPageConfig.playSingleItem);
            jSONObject.put("start_play_index", this.f18930m.startPlayIndex);
        } catch (Exception unused) {
        }
    }

    private void a(boolean z3) {
        PSSDK.DetailPageConfig detailPageConfig;
        if (!this.f18933p || this.f18939v || this.f18923c == null || (detailPageConfig = this.f18930m) == null) {
            return;
        }
        if (!this.f18940w || z3) {
            this.f18933p = false;
            if (!detailPageConfig.hideLeftTopCloseAndTitle && detailPageConfig.textVisibility.get(1, true)) {
                this.f18936s.setVisibility(0);
                this.f18937t.setVisibility(0);
            }
            this.f18923c.a(true);
            this.f18924e.removeMessages(1);
            onExitImmersiveMode();
        }
    }
}
