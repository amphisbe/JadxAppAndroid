package com.mbridge.msdk.nativex.view.mbfullview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes3.dex */
public class BaseView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected RelativeLayout f26890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected RelativeLayout f26891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected RelativeLayout f26892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ImageView f26893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected TextView f26894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ProgressBar f26895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected FrameLayout f26896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected LinearLayout f26897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected RelativeLayout f26898i;
    public a style;

    public enum a {
        FULL_TOP_VIEW,
        FULL_MIDDLE_VIEW
    }

    public BaseView(Context context) {
        super(context);
        View viewInflate = LayoutInflater.from(getContext()).inflate(h0.a(getContext(), "mbridge_nativex_fullbasescreen", TtmlNode.TAG_LAYOUT), this);
        this.f26898i = (RelativeLayout) viewInflate;
        if (viewInflate != null) {
            this.f26890a = (RelativeLayout) viewInflate.findViewById(h0.a(getContext(), "mbridge_full_rl_playcontainer", "id"));
            this.f26891b = (RelativeLayout) viewInflate.findViewById(h0.a(getContext(), "mbridge_full_player_parent", "id"));
            this.f26892c = (RelativeLayout) viewInflate.findViewById(h0.a(getContext(), "mbridge_full_rl_close", "id"));
            this.f26893d = (ImageView) viewInflate.findViewById(h0.a(getContext(), "mbridge_full_iv_close", "id"));
            this.f26894e = (TextView) viewInflate.findViewById(h0.a(getContext(), "mbridge_full_tv_install", "id"));
            this.f26895f = (ProgressBar) viewInflate.findViewById(h0.a(getContext(), "mbridge_full_pb_loading", "id"));
            this.f26896g = (FrameLayout) viewInflate.findViewById(h0.a(getContext(), "mbridge_full_animation_content", "id"));
            this.f26897h = (LinearLayout) viewInflate.findViewById(h0.a(getContext(), "mbridge_full_animation_player", "id"));
            viewInflate.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
    }

    public RelativeLayout getMBridgeFullClose() {
        return this.f26892c;
    }

    public ImageView getMBridgeFullIvClose() {
        return this.f26893d;
    }

    public ProgressBar getMBridgeFullPb() {
        return this.f26895f;
    }

    public RelativeLayout getMBridgeFullPlayContainer() {
        return this.f26890a;
    }

    public RelativeLayout getMBridgeFullPlayerParent() {
        return this.f26891b;
    }

    public TextView getMBridgeFullTvInstall() {
        return this.f26894e;
    }

    public a getStytle() {
        return this.style;
    }

    public FrameLayout getmAnimationContent() {
        return this.f26896g;
    }

    public LinearLayout getmAnimationPlayer() {
        return this.f26897h;
    }

    public void setStytle(a aVar) {
        this.style = aVar;
    }
}
