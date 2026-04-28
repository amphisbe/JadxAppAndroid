package com.bytedance.sdk.openadsdk.core.cMH.ed.ZAy;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ed.cMH;
import com.bytedance.adsdk.ed.pc;
import com.bytedance.adsdk.ugeno.ZAy;
import com.bytedance.adsdk.ugeno.ed.JXf;
import com.bytedance.adsdk.ugeno.qQ.CjQ;
import com.bytedance.adsdk.ugeno.ys;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends JXf<ed> {
    protected ImageView.ScaleType DE;
    private boolean Ds;
    private float EQP;
    private boolean Ey;
    private boolean JA;
    protected HashMap<String, Bitmap> JJJ;
    private float Mr;
    protected ImageView.ScaleType NfI;
    protected String ZAy;
    private int Zj;
    private boolean gK;
    private String tnr;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.cMH.ed.ZAy.ZAy$1, reason: invalid class name */
    public class AnonymousClass1 implements pc {
        public AnonymousClass1() {
        }

        @Override // com.bytedance.adsdk.ed.pc
        public Bitmap ZAy(final cMH cmh) {
            final String strZAy;
            if (cmh == null) {
                return null;
            }
            String strCMH = cmh.cMH();
            String strJEb = cmh.JEb();
            if (!TextUtils.isEmpty(strCMH) && TextUtils.isEmpty(strJEb)) {
                strZAy = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(strCMH, ((JXf) ZAy.this).f17235pc);
            } else if (!TextUtils.isEmpty(strJEb) && TextUtils.isEmpty(strCMH)) {
                strZAy = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(strJEb, ((JXf) ZAy.this).f17235pc);
            } else if (TextUtils.isEmpty(strJEb) || TextUtils.isEmpty(strCMH)) {
                strZAy = null;
            } else {
                strZAy = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(strCMH, ((JXf) ZAy.this).f17235pc) + com.bytedance.adsdk.ugeno.JXf.ed.ZAy(strJEb, ((JXf) ZAy.this).f17235pc);
            }
            if (TextUtils.isEmpty(strZAy)) {
                return null;
            }
            Bitmap bitmap = ZAy.this.JJJ.get(strZAy);
            if (bitmap != null) {
                return bitmap;
            }
            ys.ZAy().ed().ZAy(((JXf) ZAy.this).JEb, strZAy, new ZAy.InterfaceC0058ZAy() { // from class: com.bytedance.sdk.openadsdk.core.cMH.ed.ZAy.ZAy.1.1
                @Override // com.bytedance.adsdk.ugeno.ZAy.InterfaceC0058ZAy
                public void ZAy(Bitmap bitmap2) {
                    if (bitmap2 != null) {
                        final Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, cmh.ZAy(), cmh.ed(), false);
                        ZAy.this.JJJ.put(strZAy, bitmapCreateScaledBitmap);
                        CjQ.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.cMH.ed.ZAy.ZAy.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((ed) ((JXf) ZAy.this).ys).ZAy(cmh.CjQ(), bitmapCreateScaledBitmap);
                            }
                        });
                    }
                }
            });
            return ZAy.this.JJJ.get(strZAy);
        }
    }

    public ZAy(Context context) {
        super(context);
        this.tnr = "images";
        this.Ey = true;
        this.Mr = 1.0f;
        this.DE = ImageView.ScaleType.FIT_CENTER;
        this.NfI = ImageView.ScaleType.FIT_XY;
        this.JJJ = new HashMap<>();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private ImageView.ScaleType QgL(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.getClass();
        byte b8 = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(TtmlNode.CENTER)) {
                    b8 = 0;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    b8 = 1;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    b8 = 2;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    b8 = 3;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    b8 = 4;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    b8 = 5;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    b8 = 6;
                }
                break;
        }
        switch (b8) {
            case 0:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_END;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.CENTER_INSIDE;
            case 4:
            default:
                return scaleType;
            case 5:
                return ImageView.ScaleType.FIT_CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
        }
    }

    private ImageView.ScaleType TH(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.getClass();
        switch (str) {
            case "center":
            case "none":
                return ImageView.ScaleType.CENTER;
            case "fit":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            default:
                return scaleType;
        }
    }

    private String par(String str) {
        return (!TextUtils.isEmpty(str) && str.contains("local")) ? str.contains("shake_phone") ? "lottie_json/shake_phone.json" : str.contains("swipe_right") ? "lottie_json/swipe_right.json" : "" : "";
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    /* JADX INFO: renamed from: JXf, reason: merged with bridge method [inline-methods] */
    public ed ZAy() {
        ed edVar = new ed(this.ed);
        edVar.ZAy(this);
        return edVar;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        super.ed();
        ((ed) this.ys).setProgress(this.EQP);
        if (this.Mr <= 0.0f) {
            this.Mr = 1.0f;
        }
        ((ed) this.ys).setSpeed(this.Mr);
        if (this.ZAy.startsWith("local")) {
            ((ed) this.ys).setAnimation(par(this.ZAy));
            ((ed) this.ys).setImageAssetsFolder(this.tnr);
        } else {
            ((ed) this.ys).setAnimationFromUrl(this.ZAy);
        }
        ((ed) this.ys).setImageAssetDelegate(new AnonymousClass1());
        if (gp()) {
            ((ed) this.ys).setScaleType(this.NfI);
        } else {
            ((ed) this.ys).setScaleType(this.DE);
        }
        if (gp()) {
            ((ed) this.ys).setRepeatCount(this.Zj);
        } else {
            ((ed) this.ys).ZAy(this.gK);
        }
        if (!gp()) {
            T t10 = this.ys;
            if (t10 != 0) {
                ((ed) t10).ZAy();
                return;
            }
            return;
        }
        T t11 = this.ys;
        if (t11 == 0 || !this.Ey) {
            return;
        }
        ((ed) t11).ZAy();
    }

    public void pc() {
        T t10 = this.ys;
        if (t10 != 0) {
            ((ed) t10).ZAy();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.ZAy(str, str2);
        str.getClass();
        switch (str) {
            case "scaleMode":
                this.NfI = TH(str2);
                break;
            case "scaleType":
                this.DE = QgL(str2);
                break;
            case "progress":
                this.EQP = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "imagePath":
                this.tnr = str2;
                break;
            case "autoReverse":
                this.JA = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, false);
                break;
            case "src":
                this.ZAy = com.bytedance.sdk.openadsdk.core.cMH.JXf.ZAy(str2);
                break;
            case "loop":
                if (gp()) {
                    this.Zj = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0);
                    break;
                } else {
                    this.gK = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, false);
                    break;
                }
                break;
            case "speed":
                this.Mr = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 1.0f);
                break;
            case "autoPlay":
                this.Ds = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, false);
                break;
            case "autoplay":
                this.Ey = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, true);
                break;
        }
    }

    public void ZAy(AnimatorListenerAdapter animatorListenerAdapter) {
        ((ed) this.ys).ZAy(animatorListenerAdapter);
    }
}
