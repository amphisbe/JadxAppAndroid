package com.mbridge.msdk.video.bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.N;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.PlayerErrorConstant;
import com.mbridge.msdk.playercommon.PlayerView;
import com.mbridge.msdk.widget.FeedBackButton;
import com.ss.texturerender.TextureRenderKeys;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import v7.AbstractC4530b;
import v7.C4529a;
import v7.i;
import y7.e;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeBTVideoView extends BTBaseView {

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static boolean f29260P = false;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static long f29261Q;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private AbstractC4530b f29262A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private C4529a f29263B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private w7.b f29264C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private d f29265D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f29266E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f29267F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f29268G;
    private int H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f29269I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private String f29270J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f29271K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f29272L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f29273M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private RelativeLayout f29274N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private ProgressBar f29275O;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PlayerView f29276p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SoundImageView f29277q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f29278r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f29279s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private FeedBackButton f29280t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ImageView f29281u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private WebView f29282v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.download.a f29283w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f29284x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f29285y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f29286z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean zIsSilent = MBridgeBTVideoView.this.f29276p.isSilent();
            if (MBridgeBTVideoView.this.f29282v != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Module.ResponseKey.Code, BTBaseView.f29115n);
                    jSONObject.put("id", MBridgeBTVideoView.this.f29120d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("mute", MBridgeBTVideoView.this.f29266E);
                    jSONObject.put("data", jSONObject2);
                    f.a().a(MBridgeBTVideoView.this.f29282v, "onPlayerMuteBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    p0.a("OperateViews", "onPlayerMuteBtnClicked isMute = " + zIsSilent + " mute = " + MBridgeBTVideoView.this.f29266E);
                } catch (Exception e2) {
                    com.mbridge.msdk.video.bt.component.d.c().a(MBridgeBTVideoView.this.f29282v, e2.getMessage());
                }
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MBridgeBTVideoView.this.f29282v != null) {
                BTBaseView.a(MBridgeBTVideoView.this.f29282v, "onPlayerCloseBtnClicked", MBridgeBTVideoView.this.f29120d);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MBridgeBTVideoView.this.f29264C != null) {
                try {
                    MBridgeBTVideoView.this.f29264C.a();
                    p0.a("omsdk", "btv adUserInteraction click");
                } catch (Exception e2) {
                    p0.b("omsdk", e2.getMessage());
                }
            }
            if (MBridgeBTVideoView.this.f29282v != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Module.ResponseKey.Code, BTBaseView.f29115n);
                    jSONObject.put("id", MBridgeBTVideoView.this.f29120d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(TextureRenderKeys.KEY_IS_X, String.valueOf(view.getX()));
                    jSONObject2.put(TextureRenderKeys.KEY_IS_Y, String.valueOf(view.getY()));
                    jSONObject.put("data", jSONObject2);
                    f.a().a(MBridgeBTVideoView.this.f29282v, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception unused) {
                    com.mbridge.msdk.video.bt.component.d.c().a(MBridgeBTVideoView.this.f29282v, "onClicked", MBridgeBTVideoView.this.f29120d);
                }
            }
        }
    }

    public static final class d extends DefaultVideoPlayerStatusListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MBridgeBTVideoView f29290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WebView f29291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private w7.b f29292c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f29293d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f29294e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f29295f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f29296g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f29297h;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f29299l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f29300m;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f29298i = false;
        private boolean j = false;
        private boolean k = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f29301n = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f29302o = false;

        public d(MBridgeBTVideoView mBridgeBTVideoView, WebView webView, w7.b bVar) {
            this.f29290a = mBridgeBTVideoView;
            this.f29291b = webView;
            this.f29292c = bVar;
            if (mBridgeBTVideoView != null) {
                this.f29293d = mBridgeBTVideoView.f29120d;
                this.f29294e = mBridgeBTVideoView.f29119c;
            }
        }

        public void b(int i7, int i9) {
            this.f29299l = i7;
            this.f29300m = i9;
            a();
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onBufferingEnd() {
            try {
                super.onBufferingEnd();
                if (this.f29292c == null || !this.f29302o) {
                    return;
                }
                p0.b("omsdk", "bt onBufferingEnd");
                this.f29302o = false;
                i iVar = this.f29292c.f38561a;
                android.support.v4.media.session.a.c(iVar);
                iVar.f38338e.a("bufferFinish", null);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onBufferingStart(String str) {
            try {
                p0.b("omsdk", "bt onBufferingStart1");
                super.onBufferingStart(str);
                if (this.f29292c != null) {
                    p0.b("omsdk", "bt onBufferingStart");
                    i iVar = this.f29292c.f38561a;
                    android.support.v4.media.session.a.c(iVar);
                    iVar.f38338e.a("bufferStart", null);
                    this.f29302o = true;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onBufferingTimeOut(String str) {
            try {
                if (!str.equals(PlayerErrorConstant.PREPARE_TIMEOUT) && !str.equals(PlayerErrorConstant.PLAYERING_TIMEOUT)) {
                    return;
                }
                if (this.f29291b != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(Module.ResponseKey.Code, BTBaseView.f29115n);
                        jSONObject.put("id", this.f29293d);
                        jSONObject.put("data", new JSONObject());
                        f.a().a(this.f29291b, "onPlayerTimeout", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        com.mbridge.msdk.video.bt.component.d.c().a(this.f29291b, e2.getMessage());
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onPlayCompleted() {
            super.onPlayCompleted();
            MBridgeBTVideoView mBridgeBTVideoView = this.f29290a;
            CampaignEx campaignEx = mBridgeBTVideoView.f29118b;
            if (campaignEx == null) {
                mBridgeBTVideoView.f29278r.setText("0");
            } else if (campaignEx.getVideoCompleteTime() > 0) {
                this.f29290a.f29278r.setText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_complete", "string"));
            } else {
                this.f29290a.f29278r.setText("0");
            }
            this.f29290a.f29276p.setClickable(false);
            WebView webView = this.f29291b;
            if (webView != null) {
                BTBaseView.a(webView, "onPlayerFinish", this.f29293d);
            }
            w7.b bVar = this.f29292c;
            if (bVar != null) {
                i iVar = bVar.f38561a;
                android.support.v4.media.session.a.c(iVar);
                iVar.f38338e.a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, null);
                p0.a("omsdk", "play:  videoEvents.complete()");
            }
            this.f29295f = this.f29296g;
            boolean unused = MBridgeBTVideoView.f29260P = true;
            this.f29290a.stop();
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onPlayError(String str) {
            super.onPlayError(str);
            if (this.f29291b != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Module.ResponseKey.Code, BTBaseView.f29116o);
                    jSONObject.put("id", this.f29293d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error", str);
                    jSONObject2.put("id", this.f29293d);
                    jSONObject.put("data", jSONObject2);
                    f.a().a(this.f29291b, "onPlayerFailed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    com.mbridge.msdk.video.bt.component.d.c().a(this.f29291b, e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onPlayProgress(int i7, int i9) {
            int videoCompleteTime;
            String strI;
            super.onPlayProgress(i7, i9);
            if (MBridgeBTVideoView.f29261Q == 0) {
                long unused = MBridgeBTVideoView.f29261Q = System.currentTimeMillis();
            }
            MBridgeBTVideoView mBridgeBTVideoView = this.f29290a;
            if (mBridgeBTVideoView.f29124h) {
                CampaignEx campaignEx = mBridgeBTVideoView.f29118b;
                if (campaignEx != null) {
                    videoCompleteTime = campaignEx.getVideoCompleteTime();
                    com.mbridge.msdk.foundation.feedback.b.b().b(this.f29290a.f29118b.getCampaignUnitId() + "_1", i7);
                } else {
                    videoCompleteTime = 0;
                }
                if (videoCompleteTime > i9 || videoCompleteTime <= 0) {
                    videoCompleteTime = i9;
                }
                int i10 = videoCompleteTime <= 0 ? i9 - i7 : videoCompleteTime - i7;
                if (i10 <= 0) {
                    strI = videoCompleteTime <= 0 ? "0" : (String) this.f29290a.getContext().getResources().getText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_complete", "string"));
                } else if (videoCompleteTime <= 0) {
                    strI = N.i(i10, "");
                } else {
                    strI = i10 + ((String) this.f29290a.getContext().getResources().getText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left", "string")));
                }
                CampaignEx campaignEx2 = this.f29290a.f29118b;
                if (campaignEx2 != null && campaignEx2.getUseSkipTime() == 1) {
                    int iMin = Math.min(this.f29290a.f29118b.getVst(), i9);
                    if (iMin >= videoCompleteTime || iMin < 0) {
                        int i11 = videoCompleteTime - i7;
                        if (this.f29290a.f29118b.getAdType() == 287) {
                            if (i11 > 0) {
                                strI = i11 + ((String) this.f29290a.getContext().getResources().getText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                            } else if (i11 == 0) {
                                this.f29290a.f29278r.setVisibility(4);
                            }
                        }
                    } else {
                        int i12 = iMin - i7;
                        if (i12 > 0) {
                            strI = i12 + ((String) this.f29290a.getContext().getResources().getText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                        } else if (this.f29290a.f29118b.getAdType() == 287 && i12 == 0) {
                            this.f29290a.f29278r.setVisibility(4);
                        }
                    }
                }
                this.f29290a.f29278r.setText(strI);
            }
            this.f29296g = i9;
            this.f29295f = i7;
            this.f29290a.f29275O.setMax(this.f29296g);
            this.f29290a.f29275O.setProgress(this.f29295f);
            if (this.f29291b != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Module.ResponseKey.Code, BTBaseView.f29115n);
                    jSONObject.put("id", this.f29293d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", this.f29293d);
                    jSONObject2.put(NotificationCompat.CATEGORY_PROGRESS, MBridgeBTVideoView.b(i7, i9));
                    jSONObject2.put("time", String.valueOf(i7));
                    jSONObject2.put("duration", String.valueOf(i9));
                    jSONObject.put("data", jSONObject2);
                    f.a().a(this.f29291b, "onPlayerProgressChanged", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    com.mbridge.msdk.video.bt.component.d.c().a(this.f29291b, e2.getMessage());
                }
            }
            w7.b bVar = this.f29292c;
            if (bVar != null) {
                int i13 = (i7 * 100) / i9;
                int i14 = ((i7 + 1) * 100) / i9;
                i iVar = bVar.f38561a;
                if (i13 <= 25 && 25 < i14 && !this.f29298i) {
                    this.f29298i = true;
                    android.support.v4.media.session.a.c(iVar);
                    iVar.f38338e.a("firstQuartile", null);
                    p0.a("omsdk", "play:  videoEvents.firstQuartile()");
                } else if (i13 <= 50 && 50 < i14 && !this.j) {
                    this.j = true;
                    android.support.v4.media.session.a.c(iVar);
                    iVar.f38338e.a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT, null);
                    p0.a("omsdk", "play:  videoEvents.midpoint()");
                } else if (i13 <= 75 && 75 < i14 && !this.k) {
                    this.k = true;
                    android.support.v4.media.session.a.c(iVar);
                    iVar.f38338e.a("thirdQuartile", null);
                    p0.a("omsdk", "play:  videoEvents.thirdQuartile()");
                }
            }
            a(i7, i9);
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onPlaySetDataSourceError(String str) {
            super.onPlaySetDataSourceError(str);
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onPlayStarted(int i7) {
            super.onPlayStarted(i7);
            if (!this.f29297h) {
                this.f29290a.f29275O.setMax(i7);
                WebView webView = this.f29291b;
                if (webView != null) {
                    BTBaseView.a(webView, "onPlayerPlay", this.f29293d);
                }
                this.f29297h = true;
                if (this.f29292c != null) {
                    try {
                        MBridgeBTVideoView mBridgeBTVideoView = this.f29290a;
                        this.f29292c.d(i7, (mBridgeBTVideoView == null || mBridgeBTVideoView.f29276p == null) ? 0.0f : this.f29290a.f29276p.getVolume());
                        p0.a("omsdk", "play2: videoEvents.start()");
                    } catch (Exception e2) {
                        p0.b("omsdk", e2.getMessage());
                    }
                }
            }
            boolean unused = MBridgeBTVideoView.f29260P = false;
        }

        private void a() {
            int i7;
            MBridgeBTVideoView mBridgeBTVideoView;
            CampaignEx campaignEx;
            String str;
            if (!r0.a().a("h_c_r_w_p_c", false) || (i7 = this.f29299l) == 100 || this.f29300m != 0 || this.f29301n || i7 == 0 || (mBridgeBTVideoView = this.f29290a) == null || (campaignEx = mBridgeBTVideoView.f29118b) == null) {
                return;
            }
            try {
                if (campaignEx.getAdType() == 94 || this.f29290a.f29118b.getAdType() == 287) {
                    str = this.f29290a.f29118b.getRequestId() + this.f29290a.f29118b.getId() + this.f29290a.f29118b.getVideoUrlEncode();
                } else {
                    str = this.f29290a.f29118b.getId() + this.f29290a.f29118b.getVideoUrlEncode() + this.f29290a.f29118b.getBidToken();
                }
                com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.f29294e, str);
                if (aVarA != null) {
                    aVarA.v();
                    this.f29301n = true;
                    if (MBridgeConstans.DEBUG) {
                        p0.b("DefaultVideoPlayerStatusListener", "CDRate is : 0  and start download when player create!");
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("DefaultVideoPlayerStatusListener", e2.getMessage());
                }
            }
        }

        private void a(int i7, int i9) {
            int i10;
            int i11;
            String str;
            try {
                int i12 = this.f29299l;
                if (i12 == 100 || this.f29301n || i12 == 0 || (i10 = this.f29300m) < 0 || i7 < (i11 = (i9 * i10) / 100)) {
                    return;
                }
                if (this.f29290a.f29118b.getAdType() != 94 && this.f29290a.f29118b.getAdType() != 287) {
                    str = this.f29290a.f29118b.getId() + this.f29290a.f29118b.getVideoUrlEncode() + this.f29290a.f29118b.getBidToken();
                } else {
                    str = this.f29290a.f29118b.getRequestId() + this.f29290a.f29118b.getId() + this.f29290a.f29118b.getVideoUrlEncode();
                }
                com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.f29294e, str);
                if (aVarA != null) {
                    aVarA.v();
                    this.f29301n = true;
                    p0.b("DefaultVideoPlayerStatusListener", "CDRate is : " + i11 + " and start download !");
                }
            } catch (Exception e2) {
                p0.b("DefaultVideoPlayerStatusListener", e2.getMessage());
            }
        }
    }

    public MBridgeBTVideoView(Context context) {
        super(context);
        this.f29284x = 0;
        this.f29285y = 0;
        this.f29286z = 0;
        this.f29266E = 2;
        this.f29268G = false;
        this.H = 2;
        this.f29269I = 1;
        this.f29271K = false;
        this.f29272L = false;
        this.f29273M = false;
    }

    private int getBufferTimeout() {
        try {
            com.mbridge.msdk.videocommon.setting.a aVarC = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (aVarC == null) {
                com.mbridge.msdk.videocommon.setting.b.b().a();
            }
            i = aVarC != null ? (int) aVarC.i() : 5;
            p0.c(BTBaseView.TAG, "MBridgeBaseView buffetTimeout:" + i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return i;
    }

    private int getCDRate() {
        return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f29119c, false).g();
    }

    private String getPlayURL() {
        String videoUrlEncode = "";
        try {
            videoUrlEncode = this.f29118b.getVideoUrlEncode();
            com.mbridge.msdk.videocommon.download.a aVar = this.f29283w;
            if (aVar == null) {
                return videoUrlEncode;
            }
            String strK = aVar.k();
            return !z0.a(strK) ? new File(strK).exists() ? strK : videoUrlEncode : videoUrlEncode;
        } catch (Throwable th) {
            p0.b(BTBaseView.TAG, th.getMessage(), th);
            return videoUrlEncode;
        }
    }

    public C4529a getAdEvents() {
        return this.f29263B;
    }

    public AbstractC4530b getAdSession() {
        return this.f29262A;
    }

    public int getMute() {
        return this.f29266E;
    }

    public w7.b getVideoEvents() {
        return this.f29264C;
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    public void init(Context context) {
        int iFindLayout = findLayout("mbridge_reward_videoview_item");
        if (h0.a(iFindLayout)) {
            this.f29122f.inflate(iFindLayout, this);
            boolean zE = e();
            this.f29124h = zE;
            if (!zE) {
                p0.b(BTBaseView.TAG, "MBridgeVideoView init fail");
            }
            b();
        }
        f29260P = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        View rootView;
        e eVar;
        super.onAttachedToWindow();
        if (!this.f29273M) {
            this.H = com.mbridge.msdk.video.bt.component.d.c().g(this.f29119c);
        }
        View view = this.f29279s;
        if (view != null) {
            view.setVisibility(this.f29285y == 0 ? 8 : 0);
        }
        SoundImageView soundImageView = this.f29277q;
        if (soundImageView != null) {
            soundImageView.setVisibility(this.f29286z == 0 ? 8 : 0);
        }
        CampaignEx campaignEx = this.f29118b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.f29119c);
            com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f29119c, "_1"), this.f29118b);
        }
        TextView textView = this.f29278r;
        if (textView != null) {
            textView.setVisibility(this.f29284x == 0 ? 8 : 0);
            if (this.f29278r.getVisibility() == 0 && com.mbridge.msdk.foundation.feedback.b.b().a()) {
                com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f29119c, "_1"), this.f29280t);
            }
        }
        if (this.f29262A == null || (rootView = getRootView()) == null) {
            return;
        }
        i iVar = (i) this.f29262A;
        if (iVar.f38340g) {
            return;
        }
        y7.f fVar = iVar.f38336c;
        fVar.getClass();
        int i7 = y7.f.f39782b;
        ArrayList arrayList = fVar.f39783a;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                eVar = null;
                break;
            } else {
                eVar = (e) it.next();
                if (eVar.f39779a.get() == rootView) {
                    break;
                }
            }
        }
        if (eVar != null) {
            arrayList.remove(eVar);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    public void onDestory() {
        try {
            if (this.f29276p != null) {
                AbstractC4530b abstractC4530b = this.f29262A;
                if (abstractC4530b != null) {
                    abstractC4530b.c();
                }
                this.f29276p.setOnClickListener(null);
                this.f29276p.release();
                this.f29276p = null;
                if (!TextUtils.isEmpty(this.f29270J)) {
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    long jCurrentTimeMillis = f29261Q;
                    if (jCurrentTimeMillis != 0) {
                        jCurrentTimeMillis = System.currentTimeMillis() - f29261Q;
                    }
                    eVar.a("duration", Long.valueOf(jCurrentTimeMillis));
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000146", this.f29118b, eVar);
                }
            }
            SoundImageView soundImageView = this.f29277q;
            if (soundImageView != null) {
                soundImageView.setOnClickListener(null);
            }
            View view = this.f29279s;
            if (view != null) {
                view.setOnClickListener(null);
            }
            if (this.f29282v != null) {
                this.f29282v = null;
            }
            if (this.f29262A != null) {
                this.f29262A = null;
            }
            if (this.f29264C != null) {
                this.f29264C = null;
            }
            setOnClickListener(null);
        } catch (Throwable th) {
            p0.a(BTBaseView.TAG, th.getMessage());
        }
    }

    public void onPause() {
        PlayerView playerView = this.f29276p;
        if (playerView != null) {
            boolean zIsPlayIng = playerView.isPlayIng();
            this.f29272L = zIsPlayIng;
            this.f29276p.setIsBTVideoPlaying(zIsPlayIng);
            w7.b bVar = this.f29264C;
            if (bVar != null) {
                this.f29276p.setVideoEvents(bVar);
            }
            this.f29276p.onPause();
        }
    }

    public void onResume() {
        PlayerView playerView = this.f29276p;
        if (playerView != null) {
            playerView.setDesk(true);
            this.f29276p.setIsCovered(false);
            if (this.f29272L) {
                this.f29276p.start(true);
            }
            this.f29276p.resumeOMSDK();
        }
    }

    public void onStop() {
        PlayerView playerView = this.f29276p;
        if (playerView != null) {
            playerView.setIsCovered(true);
        }
    }

    public void pause() {
        try {
            PlayerView playerView = this.f29276p;
            if (playerView != null) {
                playerView.pause();
                WebView webView = this.f29282v;
                if (webView != null) {
                    BTBaseView.a(webView, "onPlayerPause", this.f29120d);
                }
            }
        } catch (Exception e2) {
            p0.b(BTBaseView.TAG, e2.getMessage(), e2);
        }
    }

    public void play() {
        d dVar;
        try {
            if (this.f29273M) {
                if (this.f29268G) {
                    this.f29276p.playVideo(0);
                    this.f29268G = false;
                } else {
                    this.f29276p.start(false);
                }
                try {
                    w7.b bVar = this.f29264C;
                    if (bVar != null) {
                        bVar.c();
                        p0.a("omsdk", "btv play2:  videoEvents.resume()");
                    }
                } catch (Throwable th) {
                    p0.a(BTBaseView.TAG, th.getMessage());
                }
                WebView webView = this.f29282v;
                if (webView != null) {
                    BTBaseView.a(webView, "onPlayerPlay", this.f29120d);
                    return;
                }
                return;
            }
            String playURL = getPlayURL();
            this.f29270J = playURL;
            this.f29276p.initVFPData(playURL, this.f29118b.getVideoUrlEncode(), this.f29265D);
            if (this.H == 1) {
                playMute();
            } else {
                playUnMute();
            }
            try {
                if (this.f29263B != null) {
                    p0.b("omsdk", "bt impressionOccurred");
                    this.f29263B.b();
                }
            } catch (Throwable th2) {
                p0.a(BTBaseView.TAG, th2.getMessage());
            }
            if (!this.f29276p.playVideo() && (dVar = this.f29265D) != null) {
                dVar.onPlayError("play video failed");
            }
            this.f29273M = true;
            return;
        } catch (Exception e2) {
            p0.b(BTBaseView.TAG, e2.getMessage(), e2);
        }
        p0.b(BTBaseView.TAG, e2.getMessage(), e2);
    }

    public boolean playMute() {
        try {
            PlayerView playerView = this.f29276p;
            if (playerView != null && this.f29282v != null) {
                playerView.closeSound();
                this.f29277q.setSoundStatus(false);
                this.f29266E = 1;
                try {
                    w7.b bVar = this.f29264C;
                    if (bVar != null) {
                        bVar.e(0.0f);
                    }
                } catch (Exception e2) {
                    p0.a("OMSDK", e2.getMessage());
                }
                BTBaseView.a(this.f29282v, "onPlayerMute", this.f29120d);
                return true;
            }
        } catch (Exception e10) {
            p0.b(BTBaseView.TAG, e10.getMessage());
        }
        return false;
    }

    public boolean playUnMute() {
        try {
            PlayerView playerView = this.f29276p;
            if (playerView == null || this.f29282v == null) {
                return false;
            }
            playerView.openSound();
            this.f29277q.setSoundStatus(true);
            this.f29266E = 2;
            try {
                w7.b bVar = this.f29264C;
                if (bVar != null) {
                    bVar.e(1.0f);
                }
            } catch (Exception e2) {
                p0.a("OMSDK", e2.getMessage());
            }
            BTBaseView.a(this.f29282v, "onUnmute", this.f29120d);
            return true;
        } catch (Exception e10) {
            p0.b(BTBaseView.TAG, e10.getMessage());
            return false;
        }
    }

    public void preLoadData() {
        d();
        this.f29267F = getBufferTimeout();
        String playURL = getPlayURL();
        this.f29270J = playURL;
        if (this.f29124h && !TextUtils.isEmpty(playURL) && this.f29118b != null) {
            AbstractC4530b abstractC4530b = this.f29262A;
            if (abstractC4530b != null) {
                abstractC4530b.d(this.f29276p);
                AbstractC4530b abstractC4530b2 = this.f29262A;
                SoundImageView soundImageView = this.f29277q;
                v7.e eVar = v7.e.f38322d;
                abstractC4530b2.a(soundImageView, eVar);
                this.f29262A.a(this.f29278r, eVar);
                this.f29262A.a(this.f29279s, v7.e.f38319a);
            }
            d dVar = new d(this, this.f29282v, this.f29264C);
            this.f29265D = dVar;
            dVar.b(a(this.f29118b), getCDRate());
            this.f29276p.setDesk(false);
            this.f29276p.initBufferIngParam(this.f29267F);
            soundOperate(this.f29266E, -1, null);
        }
        f29260P = false;
    }

    public void resume() {
        try {
            PlayerView playerView = this.f29276p;
            if (playerView != null) {
                if (this.f29268G) {
                    playerView.playVideo(0);
                    this.f29268G = false;
                } else {
                    playerView.onResume();
                }
                try {
                    w7.b bVar = this.f29264C;
                    if (bVar != null) {
                        bVar.c();
                        p0.a("omsdk", "btv play3:  videoEvents.resume()");
                    }
                } catch (Throwable th) {
                    p0.a(BTBaseView.TAG, th.getMessage());
                }
                WebView webView = this.f29282v;
                if (webView != null) {
                    BTBaseView.a(webView, "onPlayerResume", this.f29120d);
                }
            }
        } catch (Exception e2) {
            p0.b(BTBaseView.TAG, e2.getMessage());
        }
    }

    public void setAdEvents(C4529a c4529a) {
        this.f29263B = c4529a;
    }

    public void setAdSession(AbstractC4530b abstractC4530b) {
        this.f29262A = abstractC4530b;
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    public void setCampaign(CampaignEx campaignEx) {
        super.setCampaign(campaignEx);
        if (campaignEx == null || campaignEx.getVideoCompleteTime() <= 0) {
            this.f29278r.setBackgroundResource(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_shape_progress", "drawable"));
            this.f29278r.setWidth(u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 30.0f));
            return;
        }
        this.f29278r.setBackgroundResource(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_time_count_num_bg", "drawable"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, N.a(30.0f));
        int iA = u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 5.0f);
        layoutParams.setMargins(iA, 0, 0, 0);
        this.f29278r.setPadding(iA, 0, iA, 0);
        this.f29278r.setLayoutParams(layoutParams);
    }

    public void setCloseViewVisable(int i7) {
        this.f29279s.setVisibility(i7 == 0 ? 4 : 0);
    }

    public void setCountDownTextViewVisable(int i7) {
        this.f29278r.setVisibility(i7 == 0 ? 4 : 0);
    }

    public void setCreateWebView(WebView webView) {
        this.f29282v = webView;
    }

    public void setNotchPadding(int i7, int i9, int i10, int i11) {
        if (i7 <= 0) {
            i7 = this.f29274N.getPaddingLeft();
        }
        if (i9 <= 0) {
            i9 = this.f29274N.getPaddingRight();
        }
        if (i10 <= 0) {
            i10 = this.f29274N.getPaddingTop();
        }
        if (i11 <= 0) {
            i11 = this.f29274N.getPaddingBottom();
        }
        p0.b(BTBaseView.TAG, "NOTCH BTVideoView ".concat(String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11))));
        this.f29274N.setPadding(i7, i10, i9, i11);
    }

    public void setOrientation(int i7) {
        this.f29269I = i7;
    }

    public void setPlaybackParams(float f5) {
        PlayerView playerView = this.f29276p;
        if (playerView != null) {
            playerView.setPlaybackParams(f5);
        }
    }

    public void setProgressBarState(int i7) {
        ProgressBar progressBar = this.f29275O;
        if (progressBar != null) {
            progressBar.setVisibility(i7 == 0 ? 8 : 0);
            CampaignEx campaignEx = this.f29118b;
            if (campaignEx == null || campaignEx.getProgressBarShow() != 1) {
                return;
            }
            this.f29275O.setVisibility(0);
        }
    }

    public void setShowClose(int i7) {
        this.f29285y = i7;
    }

    public void setShowMute(int i7) {
        this.f29286z = i7;
    }

    public void setShowTime(int i7) {
        this.f29284x = i7;
    }

    public void setSoundImageViewVisble(int i7) {
        this.f29277q.setVisibility(i7 == 0 ? 4 : 0);
    }

    public void setVideoEvents(w7.b bVar) {
        this.f29264C = bVar;
        d dVar = this.f29265D;
        if (dVar != null) {
            dVar.f29292c = bVar;
        }
        PlayerView playerView = this.f29276p;
        if (playerView != null) {
            playerView.setVideoEvents(bVar);
        }
    }

    public void setVolume(float f5, float f10) {
        PlayerView playerView = this.f29276p;
        if (playerView != null) {
            playerView.setVolume(f5, f10);
        }
    }

    public void soundOperate(int i7, int i9, String str) {
        if (this.f29124h) {
            this.f29266E = i7;
            if (i7 == 1) {
                this.f29277q.setSoundStatus(false);
                this.f29276p.closeSound();
            } else if (i7 == 2) {
                this.f29277q.setSoundStatus(true);
                this.f29276p.openSound();
            }
            if (i9 == 1) {
                this.f29277q.setVisibility(8);
            } else if (i9 == 2) {
                this.f29277q.setVisibility(0);
            }
            w7.b bVar = this.f29264C;
            if (bVar != null) {
                try {
                    bVar.e(this.f29276p.getVolume());
                } catch (Exception e2) {
                    p0.b("omsdk", e2.getMessage());
                }
            }
        }
    }

    public void stop() {
        try {
            PlayerView playerView = this.f29276p;
            if (playerView != null) {
                playerView.pause();
                this.f29276p.stop();
                this.f29268G = true;
                WebView webView = this.f29282v;
                if (webView != null) {
                    BTBaseView.a(webView, "onPlayerStop", this.f29120d);
                }
            }
        } catch (Exception e2) {
            p0.b(BTBaseView.TAG, e2.getMessage(), e2);
        }
    }

    private void d() {
        String str;
        if (this.f29118b.getAdType() == 94 || this.f29118b.getAdType() == 287) {
            str = this.f29118b.getRequestId() + this.f29118b.getId() + this.f29118b.getVideoUrlEncode();
        } else {
            str = this.f29118b.getId() + this.f29118b.getVideoUrlEncode() + this.f29118b.getBidToken();
        }
        com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.f29119c, str);
        if (aVarA != null) {
            this.f29283w = aVarA;
        }
    }

    private boolean e() {
        try {
            this.f29276p = (PlayerView) findViewById(findID("mbridge_vfpv"));
            this.f29277q = (SoundImageView) findViewById(findID("mbridge_sound_switch"));
            this.f29278r = (TextView) findViewById(findID("mbridge_tv_count"));
            this.f29279s = findViewById(findID("mbridge_rl_playing_close"));
            this.f29274N = (RelativeLayout) findViewById(findID("mbridge_top_control"));
            this.f29275O = (ProgressBar) findViewById(findID("mbridge_video_progress_bar"));
            this.f29276p.setIsBTVideo(true);
            this.f29280t = (FeedBackButton) findViewById(findID("mbridge_native_endcard_feed_btn"));
            this.f29281u = (ImageView) findViewById(findID("mbridge_iv_link"));
            return isNotNULL(this.f29276p, this.f29277q, this.f29278r, this.f29279s);
        } catch (Throwable th) {
            p0.b(BTBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    public void b() {
        super.b();
        if (this.f29124h) {
            this.f29277q.setOnClickListener(new a());
            this.f29279s.setOnClickListener(new b());
            setOnClickListener(new c());
        }
    }

    private int a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (campaignEx.getReady_rate() != -1) {
                return campaignEx.getReady_rate();
            }
            return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f29119c, false).w();
        }
        return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f29119c, false).w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(int i7, int i9) {
        if (i9 != 0) {
            try {
                return u0.a(Double.valueOf(i7 / i9)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return N.i(i9, "");
    }

    public MBridgeBTVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29284x = 0;
        this.f29285y = 0;
        this.f29286z = 0;
        this.f29266E = 2;
        this.f29268G = false;
        this.H = 2;
        this.f29269I = 1;
        this.f29271K = false;
        this.f29272L = false;
        this.f29273M = false;
    }
}
