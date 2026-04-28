package com.bytedance.adsdk.ugeno.JEb.ed;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.ed.ZAy;

/* JADX INFO: loaded from: classes.dex */
public class ed extends com.bytedance.adsdk.ugeno.ed.ZAy<com.bytedance.adsdk.ugeno.JEb.ed.ZAy> {
    private com.bytedance.adsdk.ugeno.JEb.ed.ZAy JJJ;

    public static class ZAy extends ZAy.C0061ZAy {
        protected int Vgq;

        public ZAy(com.bytedance.adsdk.ugeno.ed.ZAy zAy) {
            super(zAy);
            this.Vgq = -1;
        }

        private int ed(String str) {
            str.getClass();
            switch (str) {
                case "bottom":
                    return 80;
                case "center":
                    return 17;
                case "center_vertical":
                    return 16;
                case "top":
                    return 48;
                case "left":
                    return 3;
                case "right":
                    return 5;
                case "center_horizontal":
                    return 1;
                default:
                    return -1;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.ed.ZAy.C0061ZAy
        public void ZAy(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.ZAy(context, str, str2);
            if (TextUtils.equals(str, "layoutGravity")) {
                this.Vgq = ZAy(str2);
            }
        }

        @Override // com.bytedance.adsdk.ugeno.ed.ZAy.C0061ZAy
        /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
        public FrameLayout.LayoutParams ZAy() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.ZAy, (int) this.ed);
            layoutParams.leftMargin = (int) this.HFI;
            layoutParams.rightMargin = (int) this.qQ;
            layoutParams.topMargin = (int) this.CjQ;
            layoutParams.bottomMargin = (int) this.JEb;
            layoutParams.gravity = this.Vgq;
            return layoutParams;
        }

        private int ZAy(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\|")) == null || strArrSplit.length <= 0) {
                return -1;
            }
            int iEd = 0;
            for (String str2 : strArrSplit) {
                iEd |= ed(str2);
            }
            return iEd;
        }
    }

    public ed(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    /* JADX INFO: renamed from: JXf, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.ugeno.JEb.ed.ZAy ZAy() {
        com.bytedance.adsdk.ugeno.JEb.ed.ZAy zAy = new com.bytedance.adsdk.ugeno.JEb.ed.ZAy(this.ed);
        this.JJJ = zAy;
        zAy.ZAy(this);
        return this.JJJ;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy
    public ZAy.C0061ZAy cMH() {
        return new ZAy(this);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy, com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        this.JJJ.setEventMap(this.RUe);
        super.ed();
    }
}
