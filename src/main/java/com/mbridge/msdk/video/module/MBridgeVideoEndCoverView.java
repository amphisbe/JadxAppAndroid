package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.impl.N;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.video.module.listener.impl.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeVideoEndCoverView extends MBridgeBaseView {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f29760m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f29761n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f29762o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f29763p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f29764q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f29765r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f29766s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.mbridge.msdk.video.signal.factory.b f29767t;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeVideoEndCoverView.this.notifyListener.a(104, "");
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeVideoEndCoverView.this.g();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeVideoEndCoverView.this.g();
        }
    }

    public MBridgeVideoEndCoverView(Context context) {
        super(context);
        this.f29760m = "MBridgeVideoEndCoverView";
    }

    private boolean a(View view) {
        if (view == null) {
            return true;
        }
        try {
            this.f29762o = (ImageView) view.findViewById(findID("mbridge_vec_iv_icon"));
            this.f29763p = (ImageView) view.findViewById(findID("mbridge_vec_iv_close"));
            this.f29764q = (TextView) view.findViewById(findID("mbridge_vec_tv_title"));
            this.f29765r = (TextView) view.findViewById(findID("mbridge_vec_tv_desc"));
            this.f29766s = (TextView) view.findViewById(findID("mbridge_vec_btn"));
            return true;
        } catch (Throwable th) {
            p0.b("MBridgeVideoEndCoverView", th.getMessage());
            return false;
        }
    }

    private void e() {
        ImageView imageView;
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx != null) {
            if (!TextUtils.isEmpty(campaignEx.getIconUrl()) && (imageView = this.f29762o) != null) {
                a1.a(imageView, this.f29586b.getLocalRequestId(), this.f29586b.getLocalAllowTrackClick());
                com.mbridge.msdk.foundation.same.image.b.a(this.f29585a.getApplicationContext()).a(this.f29586b.getIconUrl(), new j(this.f29762o, N.a(8.0f)));
            }
            TextView textView = this.f29764q;
            if (textView != null) {
                textView.setText(this.f29586b.getAppName());
            }
            TextView textView2 = this.f29766s;
            if (textView2 != null) {
                a1.a(textView2, this.f29586b.getLocalRequestId(), this.f29586b.getLocalAllowTrackClick());
                this.f29766s.setText(this.f29586b.getAdCall());
            }
            TextView textView3 = this.f29765r;
            if (textView3 != null) {
                textView3.setText(this.f29586b.getAppDesc());
            }
        }
    }

    private void f() {
        View view = this.f29761n;
        if (view == null) {
            init(this.f29585a);
            preLoadData(this.f29767t);
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) this.f29761n.getParent()).removeView(this.f29761n);
        }
        addView(this.f29761n);
        a(this.f29761n);
        d();
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void d() {
        super.d();
        this.f29763p.setOnClickListener(new a());
        this.f29762o.setOnClickListener(new b());
        this.f29766s.setOnClickListener(new c());
    }

    public void g() {
        JSONException e2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONException e10;
        try {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject2 = new JSONObject();
            } catch (JSONException e11) {
                jSONObject2 = jSONObject3;
                e10 = e11;
            }
            try {
                jSONObject2.put(com.mbridge.msdk.foundation.same.a.f25482h, u0.b(com.mbridge.msdk.foundation.controller.c.m().d(), this.f29590f));
                jSONObject2.put(com.mbridge.msdk.foundation.same.a.f25483i, u0.b(com.mbridge.msdk.foundation.controller.c.m().d(), this.f29591g));
                jSONObject2.put(com.mbridge.msdk.foundation.same.a.f25485m, 0);
                try {
                    this.f29588d = getContext().getResources().getConfiguration().orientation;
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                jSONObject2.put(com.mbridge.msdk.foundation.same.a.k, this.f29588d);
                jSONObject2.put(com.mbridge.msdk.foundation.same.a.f25484l, u0.d(getContext()));
            } catch (JSONException e13) {
                e10 = e13;
                p0.b("MBridgeVideoEndCoverView", e10.getMessage());
            }
            jSONObject = new JSONObject();
        } catch (JSONException e14) {
            e2 = e14;
            jSONObject = null;
        }
        try {
            jSONObject.put(com.mbridge.msdk.foundation.same.a.j, jSONObject2);
        } catch (JSONException e15) {
            e2 = e15;
            e2.printStackTrace();
        }
        this.notifyListener.a(105, jSONObject);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        int iFindLayout = findLayout("mbridge_reward_videoend_cover");
        if (h0.a(iFindLayout)) {
            View viewInflate = this.f29587c.inflate(iFindLayout, (ViewGroup) null);
            this.f29761n = viewInflate;
            if (viewInflate != null) {
                this.f29589e = a(viewInflate);
                addView(this.f29761n, -1, -1);
                d();
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f29590f = motionEvent.getRawX();
        this.f29591g = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        this.f29588d = configuration.orientation;
        removeView(this.f29761n);
        f();
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.f29767t = bVar;
        try {
            if (this.f29586b == null || !this.f29589e) {
                return;
            }
            e();
        } catch (Throwable th) {
            p0.a("MBridgeVideoEndCoverView", th.getMessage());
        }
    }

    public MBridgeVideoEndCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29760m = "MBridgeVideoEndCoverView";
    }
}
