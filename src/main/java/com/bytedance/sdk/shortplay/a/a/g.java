package com.bytedance.sdk.shortplay.a.a;

import K2.C0516g;
import K2.u;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.j;
import com.bumptech.glide.k;
import com.bytedance.sdk.shortplay.a.d;
import com.bytedance.sdk.shortplay.a.f;
import com.bytedance.sdk.shortplay.a.i;
import com.bytedance.sdk.shortplay.a.l;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.a.p;
import com.bytedance.sdk.shortplay.a.r;
import com.bytedance.sdk.shortplay.api.EpisodeData;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.bytedance.sdk.shortplay.api.view.PSErrorView;
import com.bytedance.sdk.shortplay.api.view.PSPlayLoadingView;
import com.bytedance.sdk.shortplay.api.view.PSSeekBar;
import com.bytedance.sdk.shortplay.api.view.PSVideoProgressBar;
import com.formal.shortsky.R;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends e implements TextureView.SurfaceTextureListener, r.a, PSSDK.ShortPlayBlockResultListener, PSErrorView.RetryClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f18712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f18713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f18714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PSVideoProgressBar f18715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PSErrorView f18716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ImageView f18717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f f18718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final PSSDK.DetailPageConfig f18719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final h f18720i;
    private final ImageView j;
    private final PSPlayLoadingView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final FrameLayout f18721l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f18722m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18723n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i f18724o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PSSDK.IControlLoadingView f18725p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f18726q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f18727r;

    /* JADX INFO: renamed from: com.bytedance.sdk.shortplay.a.a.g$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18734a;

        static {
            int[] iArr = new int[PSSDK.ControlViewType.values().length];
            f18734a = iArr;
            try {
                iArr[PSSDK.ControlViewType.Like.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18734a[PSSDK.ControlViewType.Collect.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final PSSDK.IControlStatusView f18735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        i f18736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f18737c;

        public a(g gVar, PSSDK.IControlStatusView iControlStatusView) {
            this.f18737c = gVar;
            this.f18735a = iControlStatusView;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PSSDK.IControlStatusView iControlStatusView = this.f18735a;
            i iVar = this.f18736b;
            PSSDK.ControlStatus currentStatus = iControlStatusView.getCurrentStatus(iVar.f18878a, iVar.f18879b.index);
            PSSDK.IControlStatusView iControlStatusView2 = this.f18735a;
            i iVar2 = this.f18736b;
            PSSDK.ControlStatus controlStatusOnClicked = iControlStatusView2.onClicked(iVar2.f18878a, iVar2.f18879b.index, currentStatus);
            if (controlStatusOnClicked == null || controlStatusOnClicked == currentStatus) {
                return;
            }
            int i7 = AnonymousClass4.f18734a[this.f18735a.getControlViewType().ordinal()];
            if (i7 == 1) {
                i iVar3 = this.f18736b;
                PSSDK.ControlStatus controlStatus = PSSDK.ControlStatus.Selected;
                com.bytedance.sdk.shortplay.a.f.a(iVar3, controlStatusOnClicked == controlStatus, (PSSDK.ActionResultListener) null);
                EpisodeData episodeData = this.f18736b.f18879b;
                if (controlStatusOnClicked == controlStatus) {
                    episodeData.isLiked = true;
                    episodeData.totalLikeCount++;
                } else {
                    episodeData.isLiked = false;
                    int i9 = episodeData.totalLikeCount - 1;
                    episodeData.totalLikeCount = i9;
                    if (i9 < 0) {
                        episodeData.totalLikeCount = 0;
                    }
                }
            } else if (i7 == 2) {
                ShortPlay shortPlay = this.f18736b.f18878a;
                PSSDK.ControlStatus controlStatus2 = PSSDK.ControlStatus.Selected;
                com.bytedance.sdk.shortplay.a.f.a(shortPlay, controlStatusOnClicked == controlStatus2, (PSSDK.ActionResultListener) null);
                ShortPlay shortPlay2 = this.f18736b.f18878a;
                if (controlStatusOnClicked == controlStatus2) {
                    shortPlay2.isCollected = true;
                    shortPlay2.totalCollectCount++;
                } else {
                    shortPlay2.isCollected = false;
                    int i10 = shortPlay2.totalCollectCount - 1;
                    shortPlay2.totalCollectCount = i10;
                    if (i10 < 0) {
                        shortPlay2.totalCollectCount = 0;
                    }
                }
                this.f18737c.f18718g.notifyItemChanged(this.f18737c.getAdapterPosition() - 1);
                this.f18737c.f18718g.notifyItemChanged(this.f18737c.getAdapterPosition() + 1);
            }
            PSSDK.IControlStatusView iControlStatusView3 = this.f18735a;
            i iVar4 = this.f18736b;
            ShortPlay shortPlay3 = iVar4.f18878a;
            EpisodeData episodeData2 = iVar4.f18879b;
            iControlStatusView3.setCurrentStatus(shortPlay3, episodeData2.index, controlStatusOnClicked, new PSSDK.StatusExtraInfo(shortPlay3, episodeData2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NonNull View view, f fVar, final PSSDK.DetailPageConfig detailPageConfig, final h hVar) {
        ViewGroup viewGroup;
        super(view);
        this.f18718g = fVar;
        this.f18719h = detailPageConfig;
        this.f18720i = hVar;
        Context context = view.getContext();
        TextureView textureView = (TextureView) view.findViewById(R.id.pssdk_video_texture_view);
        textureView.setSurfaceTextureListener(this);
        this.f18712a = (TextView) view.findViewById(R.id.pssdk_shortplay_title);
        this.f18713b = (TextView) view.findViewById(R.id.pssdk_shortplay_desc);
        r rVar = new r(context, textureView, detailPageConfig, hVar);
        this.f18714c = rVar;
        rVar.f18990c = this;
        PSVideoProgressBar pSVideoProgressBar = (PSVideoProgressBar) view.findViewById(R.id.pssdk_video_progress_bar);
        this.f18715d = pSVideoProgressBar;
        boolean z3 = detailPageConfig.displayProgressBar;
        this.f18722m = z3;
        if (z3) {
            pSVideoProgressBar.setSeekBarChangeListener(new PSSeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.shortplay.a.a.g.1
                @Override // com.bytedance.sdk.shortplay.api.view.PSSeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(int i7, boolean z7) {
                }

                @Override // com.bytedance.sdk.shortplay.api.view.PSSeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(PSSeekBar pSSeekBar) {
                }

                @Override // com.bytedance.sdk.shortplay.api.view.PSSeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(PSSeekBar pSSeekBar) {
                    g.this.f18714c.a(pSSeekBar.getProgress());
                }
            });
        }
        ((FrameLayout.LayoutParams) pSVideoProgressBar.getLayoutParams()).bottomMargin = p.a(l.a(), detailPageConfig.videoProgressBarMarginToBottom);
        PSErrorView pSErrorView = (PSErrorView) view.findViewById(R.id.pssdk_error_view);
        this.f18716e = pSErrorView;
        pSErrorView.setRetryClickListener(this);
        this.f18717f = (ImageView) view.findViewById(R.id.pssdk_video_cover_item);
        this.j = (ImageView) view.findViewById(R.id.pssdk_item_video_play);
        this.k = (PSPlayLoadingView) view.findViewById(R.id.pssdk_load_view);
        this.f18721l = (FrameLayout) view.findViewById(R.id.fl_custom_view);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.shortplay.a.a.g.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PSSDK.IClickInterceptor iClickInterceptor = detailPageConfig.videoClickInterceptor;
                if (iClickInterceptor != null && iClickInterceptor.onInterceptClick()) {
                    com.bytedance.sdk.shortplay.a.e.a("video click event is intercepted");
                    return;
                }
                if (!g.this.f18714c.f18991d) {
                    g.this.f18723n = false;
                    g.this.a();
                    hVar.c();
                } else if (g.this.f18714c.b()) {
                    g.this.f18723n = true;
                    g.this.f18714c.a();
                } else {
                    g.this.f18723n = false;
                    g.this.f18714c.a(false);
                }
            }
        });
        List<View> listOnObtainPlayerControlViews = hVar.onObtainPlayerControlViews();
        if (listOnObtainPlayerControlViews == null || listOnObtainPlayerControlViews.isEmpty()) {
            return;
        }
        for (View view2 : listOnObtainPlayerControlViews) {
            if (view2 != 0 && view2.getParent() == null) {
                if (view2 instanceof PSSDK.IControlStatusView) {
                    this.f18721l.addView(view2);
                    a aVar = new a(this, (PSSDK.IControlStatusView) view2);
                    view2.setOnClickListener(aVar);
                    view2.setTag(this.f18721l.getId(), aVar);
                } else if (view2 instanceof PSSDK.IControlLoadingView) {
                    if (this.f18725p == null) {
                        ((FrameLayout) view).addView(view2);
                        this.f18725p = (PSSDK.IControlLoadingView) view2;
                    }
                } else if (view2 instanceof PSSDK.IControlView) {
                    if (((PSSDK.IControlView) view2).getControlViewType() == PSSDK.ControlViewType.ERROR_PAGE) {
                        this.f18726q = view2;
                        viewGroup = (FrameLayout) view;
                    } else {
                        viewGroup = this.f18721l;
                    }
                    viewGroup.addView(view2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void m() {
        if (this.f18721l != null) {
            for (int i7 = 0; i7 < this.f18721l.getChildCount(); i7++) {
                View childAt = this.f18721l.getChildAt(i7);
                if (childAt instanceof PSSDK.IControlView) {
                    ShortPlayFragment shortPlayFragmentF = this.f18720i.f();
                    i iVar = this.f18724o;
                    ((PSSDK.IControlView) childAt).bindItemData(shortPlayFragmentF, iVar.f18878a, iVar.f18879b.index);
                }
                if (childAt instanceof PSSDK.IControlStatusView) {
                    Object tag = childAt.getTag(this.f18721l.getId());
                    if (tag instanceof a) {
                        a aVar = (a) tag;
                        i iVar2 = this.f18724o;
                        aVar.f18736b = iVar2;
                        PSSDK.ControlViewType controlViewType = aVar.f18735a.getControlViewType();
                        PSSDK.StatusExtraInfo statusExtraInfo = new PSSDK.StatusExtraInfo(iVar2.f18878a, iVar2.f18879b);
                        int i9 = AnonymousClass4.f18734a[controlViewType.ordinal()];
                        if (i9 == 1) {
                            PSSDK.IControlStatusView iControlStatusView = aVar.f18735a;
                            ShortPlay shortPlay = iVar2.f18878a;
                            EpisodeData episodeData = iVar2.f18879b;
                            iControlStatusView.setCurrentStatus(shortPlay, episodeData.index, episodeData.isLiked ? PSSDK.ControlStatus.Selected : PSSDK.ControlStatus.Normal, statusExtraInfo);
                        } else if (i9 == 2) {
                            PSSDK.IControlStatusView iControlStatusView2 = aVar.f18735a;
                            ShortPlay shortPlay2 = iVar2.f18878a;
                            iControlStatusView2.setCurrentStatus(shortPlay2, iVar2.f18879b.index, shortPlay2.isCollected ? PSSDK.ControlStatus.Selected : PSSDK.ControlStatus.Normal, statusExtraInfo);
                        }
                    }
                }
            }
        }
    }

    private void n() {
        View view = this.f18726q;
        if (view != null) {
            view.setVisibility(8);
        } else {
            this.f18716e.setVisibility(8);
        }
    }

    private void o() {
        Object obj = this.f18725p;
        if (obj == null) {
            this.k.setVisibility(0);
            return;
        }
        if (obj instanceof View) {
            ((View) obj).setVisibility(0);
        }
        this.f18725p.startAnimating();
    }

    private void p() {
        PSSDK.IControlLoadingView iControlLoadingView = this.f18725p;
        if (iControlLoadingView == null) {
            this.k.setVisibility(8);
            return;
        }
        iControlLoadingView.stopAnimating();
        Object obj = this.f18725p;
        if (obj instanceof View) {
            ((View) obj).setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void a_() {
        i iVar;
        this.f18717f.setVisibility(8);
        p();
        h hVar = this.f18720i;
        if (hVar == null || (iVar = this.f18724o) == null) {
            return;
        }
        hVar.onShortPlayPlayed(iVar.f18878a, iVar.f18879b.index);
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void b_() {
        o();
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void d() {
        i iVar;
        h hVar = this.f18720i;
        if (hVar != null && (iVar = this.f18724o) != null) {
            hVar.onVideoPlayCompleted(iVar.f18878a, iVar.f18879b.index);
        }
        if (g()) {
            long jF = this.f18714c.f();
            h hVar2 = this.f18720i;
            com.bytedance.sdk.shortplay.a.d.a(2, jF, hVar2 != null ? hVar2.d() : "", this.f18724o);
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void e() {
        o();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void f() {
        if (this.f18714c.c()) {
            return;
        }
        this.f18714c.a();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final boolean g() {
        r rVar = this.f18714c;
        return rVar != null && rVar.d();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final i h() {
        return this.f18724o;
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void i() {
        if (this.f18724o != null) {
            com.bytedance.sdk.shortplay.a.e.a("stop:  pos=", Integer.valueOf(getAdapterPosition()), ", index = ", Integer.valueOf(this.f18724o.f18879b.index));
        } else {
            com.bytedance.sdk.shortplay.a.e.a("stop:  pos=", Integer.valueOf(getAdapterPosition()), ", episode is null");
        }
        if (g()) {
            long jF = this.f18714c.f();
            h hVar = this.f18720i;
            com.bytedance.sdk.shortplay.a.d.a(3, jF, hVar != null ? hVar.d() : "", this.f18724o);
        }
        this.f18714c.e();
        this.f18717f.setVisibility(0);
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void j() {
        this.f18723n = false;
        a();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void k() {
        if (this.f18714c.c()) {
            return;
        }
        this.f18723n = true;
        this.f18714c.a();
    }

    public final void l() {
        View view = this.f18726q;
        if (view == null) {
            view = this.f18716e;
        }
        view.setVisibility(0);
        p();
    }

    @Override // com.bytedance.sdk.shortplay.api.view.PSErrorView.RetryClickListener
    public final void onClickRetry() {
        n();
        o();
        if (!this.f18724o.a()) {
            this.f18720i.a(this.f18724o);
        } else {
            this.f18714c.a(this.f18724o);
            this.f18714c.a(false);
        }
    }

    @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayBlockResultListener
    public final void onShortPlayUnlocked() {
        this.f18714c.a(false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i7, int i9) {
        r rVar = this.f18714c;
        Surface surface = new Surface(surfaceTexture);
        rVar.f18992e = surface;
        TTVideoEngine tTVideoEngine = rVar.f18988a;
        if (tTVideoEngine != null) {
            tTVideoEngine.setSurface(surface);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
        i();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i7, int i9) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a() {
        boolean zE = this.f18720i.e();
        com.bytedance.sdk.shortplay.a.e.a("onVHShow: pos=", Integer.valueOf(getAdapterPosition()), ", pageVisible=", Boolean.valueOf(zE));
        if (!this.f18723n && this.f18724o != null && !this.f18714c.b() && zE) {
            if (!this.f18724o.a()) {
                this.f18720i.a(this.f18724o);
                o();
                n();
                return;
            }
            h hVar = this.f18720i;
            i iVar = this.f18724o;
            boolean zIsNeedBlock = hVar.isNeedBlock(iVar.f18878a, iVar.f18879b.index);
            com.bytedance.sdk.shortplay.a.e.a("onVHShow:  pos=", Integer.valueOf(getAdapterPosition()), ",  index=", Integer.valueOf(this.f18724o.f18879b.index), ", needBlock=", Boolean.valueOf(zIsNeedBlock));
            if (zIsNeedBlock) {
                this.f18724o.f18885h = SystemClock.elapsedRealtime();
                this.f18720i.a(this.f18724o, this);
            } else {
                n();
                o();
                this.f18714c.a(false);
            }
        }
        b(this.f18718g.f18710f);
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void b() {
        if (this.f18724o != null) {
            com.bytedance.sdk.shortplay.a.e.a("destroy:  pos=", Integer.valueOf(getAdapterPosition()), ", index = ", Integer.valueOf(this.f18724o.f18879b.index));
        } else {
            com.bytedance.sdk.shortplay.a.e.a("destroy:  pos=", Integer.valueOf(getAdapterPosition()), ", episode is null");
        }
        i();
        this.f18724o = null;
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void c() {
        p();
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a(float f5) {
        r rVar = this.f18714c;
        if (rVar == null || rVar.f18988a == null) {
            return;
        }
        PlaybackParams playbackParams = new PlaybackParams();
        playbackParams.setSpeed(f5);
        rVar.f18988a.setPlaybackParams(playbackParams);
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void b(int i7) {
        if (this.f18724o == null) {
            com.bytedance.sdk.shortplay.a.e.a("onPlayerStateChanged: position = ", Integer.valueOf(getAdapterPosition()), ", state = ", Integer.valueOf(i7), ", episode is null");
            return;
        }
        com.bytedance.sdk.shortplay.a.e.a("onPlayerStateChanged: position = ", Integer.valueOf(getAdapterPosition()), ", index = ", Integer.valueOf(this.f18724o.f18879b.index), ", state = ", Integer.valueOf(i7));
        if (i7 == 1) {
            this.f18723n = false;
            this.j.setVisibility(8);
            this.f18717f.setVisibility(8);
            p();
            if (this.f18722m) {
                this.f18715d.showDragState(false);
            }
            h hVar = this.f18720i;
            if (hVar != null) {
                i iVar = this.f18724o;
                hVar.onVideoPlayStateChanged(iVar.f18878a, iVar.f18879b.index, 1);
                return;
            }
            return;
        }
        if (i7 != 2) {
            this.f18723n = false;
            return;
        }
        this.j.setVisibility(0);
        if (this.f18722m) {
            this.f18715d.showDragState(true);
        }
        h hVar2 = this.f18720i;
        if (hVar2 != null) {
            i iVar2 = this.f18724o;
            hVar2.onVideoPlayStateChanged(iVar2.f18878a, iVar2.f18879b.index, 2);
        }
        if (this.f18714c.d()) {
            long jF = this.f18714c.f();
            h hVar3 = this.f18720i;
            com.bytedance.sdk.shortplay.a.d.a(1, jF, hVar3 != null ? hVar3.d() : "", this.f18724o);
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void c(int i7) {
        super.c(i7);
        r rVar = this.f18714c;
        if (rVar != null) {
            rVar.a(i7);
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void a(final int i7) {
        if (this.f18722m) {
            if (n.a()) {
                this.f18715d.setProgressSeconds(i7);
            } else {
                n.b(new n.a("setProgress") { // from class: com.bytedance.sdk.shortplay.a.a.g.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.this.f18715d.setProgressSeconds(i7);
                    }
                });
            }
        }
    }

    public final void b(boolean z3) {
        int i7 = z3 ? 0 : 8;
        this.f18712a.setVisibility(i7);
        this.f18713b.setVisibility(i7);
        if (!this.f18719h.textVisibility.get(2, true)) {
            this.f18712a.setVisibility(8);
        }
        if (!this.f18719h.textVisibility.get(3, true)) {
            this.f18713b.setVisibility(8);
        }
        this.f18721l.setVisibility(i7);
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void a(long j) {
        int i7 = (int) (j / 1000);
        this.f18727r = i7;
        if (this.f18722m) {
            this.f18715d.setMaxSeconds(i7);
        }
        p();
        h hVar = this.f18720i;
        if (hVar != null) {
            this.f18714c.b(hVar.g());
        }
    }

    private void a(TextView textView, int i7) {
        int i9 = this.f18719h.textColors.get(i7, 0);
        if (i9 != 0) {
            textView.setTextColor(i9);
        }
        int i10 = this.f18719h.textSizes.get(i7, 0);
        if (i10 != 0) {
            textView.setTextSize(i10);
        }
        Typeface typeface = this.f18719h.textTypeFaces.get(i7, null);
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void a(PSSDK.VideoPlayInfo videoPlayInfo) {
        i iVar;
        h hVar = this.f18720i;
        if (hVar == null || (iVar = this.f18724o) == null) {
            return;
        }
        hVar.onVideoInfoFetched(iVar.f18878a, iVar.f18879b.index, videoPlayInfo);
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a(final Resolution resolution) {
        TTVideoEngine tTVideoEngine;
        final r rVar = this.f18714c;
        if (resolution == null || (tTVideoEngine = rVar.f18988a) == null) {
            return;
        }
        final Resolution currentResolution = tTVideoEngine.getCurrentResolution();
        if (currentResolution == null || resolution != currentResolution) {
            rVar.f18988a.configResolution(resolution);
            if (rVar.f18990c != null && rVar.f18993f != null) {
                rVar.a(resolution);
            }
            com.bytedance.sdk.shortplay.a.d.a("change_resolution", rVar.f18989b, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.r.6
                @Override // com.bytedance.sdk.shortplay.a.d.a
                public final JSONObject a() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        Resolution resolution2 = currentResolution;
                        jSONObject.put("current_resolution", resolution2 != null ? resolution2.toString(VideoRef.TYPE_VIDEO) : "");
                        jSONObject.put("target_resolution", resolution.toString(VideoRef.TYPE_VIDEO));
                    } catch (JSONException unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.r.a
    public final void a(Error error) {
        com.bytedance.sdk.shortplay.a.e.a(error);
        l();
        h hVar = this.f18720i;
        if (hVar != null) {
            hVar.onPlayFailed(new PSSDK.ErrorInfo(error.code, error.description));
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a(boolean z3) {
        super.a(z3);
        r rVar = this.f18714c;
        if (rVar != null) {
            rVar.b(z3);
        }
    }

    @Override // com.bytedance.sdk.shortplay.a.a.e
    public final void a(c cVar, Object obj) {
        Context context;
        int i7;
        T2.a aVarG;
        U2.c aVar;
        if (cVar instanceof d) {
            if (obj != null) {
                if (obj instanceof f.a) {
                    m();
                    return;
                }
                return;
            }
            i iVar = ((d) cVar).f18704a;
            this.f18724o = iVar;
            this.f18723n = false;
            this.f18712a.setText(iVar.f18878a.title);
            TextView textView = this.f18713b;
            Context context2 = textView.getContext();
            if (this.f18724o.f18878a.progressState == 1) {
                context = this.f18713b.getContext();
                i7 = R.string.psssdk_process_state_end;
            } else {
                context = this.f18713b.getContext();
                i7 = R.string.psssdk_process_state_not_end;
            }
            textView.setText(context2.getString(R.string.psssdk_detail_desc, context.getString(i7), Integer.valueOf(this.f18724o.f18878a.total)));
            a(this.f18712a, 2);
            a(this.f18713b, 3);
            this.f18715d.showDragState(false);
            this.f18717f.setVisibility(0);
            if (this.f18717f.getDrawable() == null) {
                if (!TextUtils.isEmpty(this.f18724o.f18878a.coverImage)) {
                    Context context3 = this.f18712a.getContext();
                    X2.g.c(context3, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
                    k kVarB = com.bumptech.glide.b.b(context3).f16568f.b(context3);
                    String str = this.f18724o.f18878a.coverImage;
                    kVarB.getClass();
                    j jVar = (j) ((j) new j(kVarB.f16602a, kVarB, Drawable.class, kVarB.f16603b).w(str).e(this.f18719h.defaultCoverImage)).i(this.f18719h.defaultCoverImage);
                    ImageView imageView = this.f18717f;
                    jVar.getClass();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        X2.g.b(imageView);
                        if (!T2.a.f(jVar.f7438a, 2048) && imageView.getScaleType() != null) {
                            switch (com.bumptech.glide.i.f16588a[imageView.getScaleType().ordinal()]) {
                                case 1:
                                    aVarG = jVar.clone().g(K2.n.f4647d, new C0516g());
                                    break;
                                case 2:
                                    aVarG = jVar.clone().g(K2.n.f4646c, new K2.h());
                                    aVarG.f7451p = true;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    aVarG = jVar.clone().g(K2.n.f4645b, new u());
                                    aVarG.f7451p = true;
                                    break;
                                case 6:
                                    aVarG = jVar.clone().g(K2.n.f4646c, new K2.h());
                                    aVarG.f7451p = true;
                                    break;
                                default:
                                    aVarG = jVar;
                                    break;
                            }
                        } else {
                            aVarG = jVar;
                        }
                        jVar.f16596u.f16576c.getClass();
                        Class cls = jVar.f16595t;
                        if (Bitmap.class.equals(cls)) {
                            aVar = new U2.a(imageView, 0);
                        } else if (Drawable.class.isAssignableFrom(cls)) {
                            aVar = new U2.a(imageView, 1);
                        } else {
                            throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
                        }
                        jVar.v(aVar, aVarG);
                    } else {
                        throw new IllegalArgumentException("You must call this method on the main thread");
                    }
                } else {
                    Drawable drawable = this.f18719h.defaultCoverImage;
                    if (drawable != null) {
                        this.f18717f.setImageDrawable(drawable);
                    }
                }
            }
            b(this.f18718g.f18710f);
            this.f18714c.a(this.f18724o);
            if (this.f18721l.getChildCount() > 0) {
                m();
            }
            n();
            this.f18714c.e();
            o();
        }
    }
}
