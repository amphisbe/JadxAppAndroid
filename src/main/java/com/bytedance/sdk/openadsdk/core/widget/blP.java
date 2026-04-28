package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class blP {
    private ViewGroup CjQ;
    private boolean HFI = false;
    private Context JXf;
    private View ZAy;
    private TextView ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.QgL.ed.ZAy f18606pc;
    private com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed qQ;
    private ed ys;

    public enum ZAy {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    public interface ed {
        boolean cMH();

        void par();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf() {
        if (this.JXf == null) {
            return;
        }
        pc();
    }

    private void pc() {
        View view = this.ZAy;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private void ed() {
        this.qQ = null;
    }

    public void ZAy(Context context, ViewGroup viewGroup) {
        if (context == null || viewGroup == null) {
            return;
        }
        this.CjQ = viewGroup;
        this.JXf = com.bytedance.sdk.openadsdk.core.uLe.ZAy().getApplicationContext();
    }

    private void ZAy(Context context, View view, boolean z3) {
        ViewGroup.LayoutParams layoutParamsZAy;
        if (context == null || view == null || this.ZAy != null || (layoutParamsZAy = ZAy(this.CjQ)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.bzE.GEA gea = new com.bytedance.sdk.openadsdk.bzE.GEA(context);
        this.ZAy = gea;
        gea.setLayoutParams(layoutParamsZAy);
        this.CjQ.addView(this.ZAy);
        this.ed = (TextView) this.ZAy.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.ae);
        View viewFindViewById = this.ZAy.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.GZ);
        if (z3) {
            viewFindViewById.setClickable(true);
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.blP.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    blP.this.JXf();
                    if (blP.this.f18606pc != null) {
                        blP.this.f18606pc.ZAy(ZAy.START_VIDEO, (String) null);
                    }
                }
            });
        } else {
            viewFindViewById.setOnClickListener(null);
            viewFindViewById.setClickable(false);
        }
    }

    private ViewGroup.LayoutParams ZAy(ViewGroup viewGroup) {
        if (viewGroup instanceof RelativeLayout) {
            return new RelativeLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof LinearLayout) {
            return new LinearLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        return null;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.QgL.ed.ZAy zAy, ed edVar) {
        this.ys = edVar;
        this.f18606pc = zAy;
    }

    public boolean ZAy(int i7, com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVar, boolean z3) {
        Context context = this.JXf;
        if (context == null || edVar == null) {
            return true;
        }
        ZAy(context, this.CjQ, z3);
        this.qQ = edVar;
        if (i7 == 1 || i7 == 2) {
            return ZAy(i7);
        }
        return true;
    }

    private boolean ZAy(int i7) {
        ed edVar;
        if (ZAy() || this.HFI) {
            return true;
        }
        if (this.f18606pc != null && (edVar = this.ys) != null) {
            if (edVar.cMH()) {
                this.f18606pc.ys(null, null);
            }
            this.f18606pc.ZAy(ZAy.PAUSE_VIDEO, (String) null);
        }
        ZAy(this.qQ, true);
        return false;
    }

    public void ZAy(boolean z3) {
        if (z3) {
            ed();
        }
        pc();
    }

    public boolean ZAy() {
        View view = this.ZAy;
        return view != null && view.getVisibility() == 0;
    }

    private void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVar, boolean z3) {
        View view;
        String str;
        View view2;
        if (edVar == null || (view = this.ZAy) == null || this.JXf == null || view.getVisibility() == 0) {
            return;
        }
        ed edVar2 = this.ys;
        if (edVar2 != null) {
            edVar2.par();
        }
        double dCeil = Math.ceil((edVar.ys() * 1.0d) / 1048576.0d);
        if (z3) {
            str = String.format(hjQ.ZAy(this.JXf, "tt_video_without_wifi_tips"), Float.valueOf(Double.valueOf(dCeil).floatValue()));
        } else {
            str = hjQ.ZAy(this.JXf, "tt_video_without_wifi_tips") + hjQ.ZAy(this.JXf, "tt_video_bytesize");
        }
        DZJ.ZAy(this.ZAy, 0);
        DZJ.ZAy(this.ed, str);
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: ");
        if (!DZJ.pc(this.ZAy) || (view2 = this.ZAy) == null) {
            return;
        }
        view2.bringToFront();
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: bringToFront");
    }
}
