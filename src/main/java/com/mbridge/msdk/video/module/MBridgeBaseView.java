package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.module.listener.a;
import com.mbridge.msdk.video.module.listener.impl.f;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MBridgeBaseView extends RelativeLayout {
    public static final String TAG = "MBridgeBaseView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f29585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected CampaignEx f29586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected LayoutInflater f29587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f29588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f29589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected float f29590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected float f29591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f29592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f29593i;
    protected boolean j;
    protected int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f29594l;
    public a notifyListener;

    public MBridgeBaseView(Context context) {
        this(context, null);
    }

    public JSONObject a(int i7) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(com.mbridge.msdk.foundation.same.a.f25482h, u0.b(c.m().d(), this.f29590f));
                jSONObject2.put(com.mbridge.msdk.foundation.same.a.f25483i, u0.b(c.m().d(), this.f29591g));
                jSONObject2.put(com.mbridge.msdk.foundation.same.a.f25485m, i7);
                try {
                    this.f29588d = getContext().getResources().getConfiguration().orientation;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                jSONObject2.put(com.mbridge.msdk.foundation.same.a.k, this.f29588d);
                jSONObject2.put(com.mbridge.msdk.foundation.same.a.f25484l, u0.d(getContext()));
                return jSONObject2;
            } catch (JSONException e10) {
                e = e10;
                jSONObject = jSONObject2;
                e.printStackTrace();
                return jSONObject;
            }
        } catch (JSONException e11) {
            e = e11;
        }
    }

    public String c() {
        return a(0).toString();
    }

    public void d() {
    }

    public void defaultShow() {
        p0.a(TAG, "defaultShow");
    }

    public int filterFindViewId(boolean z3, String str) {
        return z3 ? findDyID(str) : findID(str);
    }

    public int findColor(String str) {
        return h0.a(this.f29585a.getApplicationContext(), str, TtmlNode.ATTR_TTS_COLOR);
    }

    public int findDrawable(String str) {
        return h0.a(this.f29585a.getApplicationContext(), str, "drawable");
    }

    public int findDyID(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    public int findID(String str) {
        return h0.a(this.f29585a.getApplicationContext(), str, "id");
    }

    public int findLayout(String str) {
        return h0.a(this.f29585a.getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public CampaignEx getCampaign() {
        return this.f29586b;
    }

    public LinearLayout.LayoutParams getParentLinearLayoutParams() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return (LinearLayout.LayoutParams) layoutParams;
        }
        return null;
    }

    public RelativeLayout.LayoutParams getParentRelativeLayoutParams() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            return (RelativeLayout.LayoutParams) layoutParams;
        }
        return null;
    }

    public abstract void init(Context context);

    public boolean isLandscape() {
        return this.f29585a.getResources().getConfiguration().orientation == 2;
    }

    public boolean isNotNULL(View... viewArr) {
        if (viewArr == null) {
            return false;
        }
        int length = viewArr.length;
        int i7 = 0;
        boolean z3 = false;
        while (i7 < length) {
            if (viewArr[i7] == null) {
                return false;
            }
            i7++;
            z3 = true;
        }
        return z3;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        this.f29588d = configuration.orientation;
        super.onConfigurationChanged(configuration);
        Log.d(TAG, "onConfigurationChanged:" + configuration.orientation);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f29590f = motionEvent.getRawX();
        this.f29591g = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void onSelfConfigurationChanged(Configuration configuration) {
        this.f29588d = configuration.orientation;
        Log.d(TAG, "onSelfConfigurationChanged:" + configuration.orientation);
    }

    public void setCampaign(CampaignEx campaignEx) {
        this.f29586b = campaignEx;
    }

    public void setLayoutCenter(int i7, int i9) {
        RelativeLayout.LayoutParams parentRelativeLayoutParams = getParentRelativeLayoutParams();
        LinearLayout.LayoutParams parentLinearLayoutParams = getParentLinearLayoutParams();
        if (parentRelativeLayoutParams != null) {
            parentRelativeLayoutParams.addRule(13);
            if (i7 != -999) {
                parentRelativeLayoutParams.width = i7;
            }
            if (i9 != -999) {
                parentRelativeLayoutParams.height = i9;
            }
            setLayoutParams(parentRelativeLayoutParams);
            return;
        }
        if (parentLinearLayoutParams != null) {
            parentLinearLayoutParams.gravity = 17;
            if (i7 != -999) {
                parentLinearLayoutParams.width = i7;
            }
            if (i9 != -999) {
                parentLinearLayoutParams.height = i9;
            }
            setLayoutParams(parentLinearLayoutParams);
        }
    }

    public void setLayoutParam(int i7, int i9, int i10, int i11) {
        RelativeLayout.LayoutParams parentRelativeLayoutParams = getParentRelativeLayoutParams();
        LinearLayout.LayoutParams parentLinearLayoutParams = getParentLinearLayoutParams();
        if (parentRelativeLayoutParams != null) {
            parentRelativeLayoutParams.topMargin = i9;
            parentRelativeLayoutParams.leftMargin = i7;
            if (i10 != -999) {
                parentRelativeLayoutParams.width = i10;
            }
            if (i11 != -999) {
                parentRelativeLayoutParams.height = i11;
            }
            setLayoutParams(parentRelativeLayoutParams);
            return;
        }
        if (parentLinearLayoutParams != null) {
            parentLinearLayoutParams.topMargin = i9;
            parentLinearLayoutParams.leftMargin = i7;
            if (i10 != -999) {
                parentLinearLayoutParams.width = i10;
            }
            if (i11 != -999) {
                parentLinearLayoutParams.height = i11;
            }
            setLayoutParams(parentLinearLayoutParams);
        }
    }

    public void setMatchParent() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
    }

    public void setNotifyListener(a aVar) {
        this.notifyListener = aVar;
    }

    public void setWrapContent() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        } else {
            layoutParams.height = -2;
            layoutParams.width = -2;
        }
    }

    public MBridgeBaseView(Context context, AttributeSet attributeSet, boolean z3, int i7, boolean z7, int i9, int i10) {
        super(context, attributeSet);
        this.f29588d = 1;
        this.notifyListener = new f();
        this.f29589e = false;
        this.k = 1;
        this.f29594l = 0;
        this.f29585a = context;
        this.f29587c = LayoutInflater.from(context);
        this.f29592h = z3;
        this.f29593i = i7;
        this.j = z7;
        this.k = i9;
        this.f29594l = i10;
        init(context);
    }

    public MBridgeBaseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29588d = 1;
        this.notifyListener = new f();
        this.f29589e = false;
        this.k = 1;
        this.f29594l = 0;
        this.f29585a = context;
        this.f29587c = LayoutInflater.from(context);
        init(context);
    }
}
