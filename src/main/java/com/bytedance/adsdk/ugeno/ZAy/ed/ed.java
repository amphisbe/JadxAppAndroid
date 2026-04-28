package com.bytedance.adsdk.ugeno.ZAy.ed;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.ZAy.ys;
import com.bytedance.adsdk.ugeno.qQ.CjQ;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class ed extends ZAy {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.ZAy.ed.ed$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[ys.values().length];
            ZAy = iArr;
            try {
                iArr[ys.TRANSLATE_X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[ys.TRANSLATE_Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ZAy[ys.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ZAy[ys.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ZAy[ys.ROTATE_X.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ZAy[ys.ROTATE_Y.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ZAy[ys.ROTATE_Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ZAy[ys.ALPHA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ZAy[ys.BORDER_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public ed(Context context, com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, TreeMap<Float, String> treeMap) {
        super(context, jXf, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ed.ZAy
    public TypeEvaluator HFI() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ed.ZAy
    public void ZAy(float f5, String str) {
        this.ys.add(Keyframe.ofFloat(f5, (this.ed.startsWith(ys.TRANSLATE.ZAy()) || this.f17219pc == ys.BORDER_RADIUS) ? CjQ.ZAy(this.ZAy, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str, 0.0f)) : com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str, 0.0f)));
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ed.ZAy
    public void ed() {
        float fGEA;
        switch (AnonymousClass1.ZAy[this.f17219pc.ordinal()]) {
            case 1:
                fGEA = this.qQ.GEA();
                break;
            case 2:
                fGEA = this.qQ.NJ();
                break;
            case 3:
                fGEA = this.qQ.uLe();
                break;
            case 4:
                fGEA = this.qQ.YF();
                break;
            case 5:
                fGEA = this.qQ.blP();
                if (this.qQ.par() != null) {
                    this.qQ.par().setCameraDistance(10000.0f);
                }
                break;
            case 6:
                fGEA = this.qQ.VN();
                if (this.qQ.par() != null) {
                    this.qQ.par().setCameraDistance(10000.0f);
                }
                break;
            case 7:
                fGEA = this.qQ.nZD();
                break;
            case 8:
                fGEA = this.qQ.lw();
                break;
            case 9:
                fGEA = this.qQ.hjQ();
                break;
            default:
                fGEA = 0.0f;
                break;
        }
        this.ys.add(Keyframe.ofFloat(0.0f, fGEA));
    }
}
