package com.bytedance.adsdk.ed.JXf.JXf;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.adsdk.ed.VN;
import com.bytedance.adsdk.ed.cMH;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends pc {
    private LinearLayout CjQ;
    private final LinearLayout.LayoutParams JEb;
    private String QgL;
    private final List<String> cMH;
    private final List<TextView> par;

    public JXf(com.bytedance.adsdk.ed.JEb jEb, ys ysVar, Context context) {
        List<cMH.ZAy> listJXf;
        super(jEb, ysVar);
        this.JEb = new LinearLayout.LayoutParams(-2, -2);
        this.cMH = new ArrayList();
        this.par = new ArrayList();
        com.bytedance.adsdk.ed.cMH cmh = ((pc) this).qQ;
        if (cmh == null || (listJXf = cmh.JXf()) == null || listJXf.size() <= 0) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.CjQ = linearLayout;
        int i7 = 0;
        linearLayout.setOrientation(0);
        ed(listJXf.get(0).qQ);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(80);
        this.CjQ.addView(linearLayout2);
        List<String> listQgL = QgL();
        while (i7 < listJXf.size()) {
            cMH.ZAy zAy = listJXf.get(i7);
            TextView textView = new TextView(context);
            ZAy(textView, zAy, (listQgL == null || i7 >= listQgL.size()) ? "" : listQgL.get(i7));
            int i9 = zAy.HFI;
            if (i9 != 0) {
                this.JEb.bottomMargin = (int) (com.bytedance.adsdk.ed.HFI.HFI.ZAy() * i9);
                linearLayout2.addView(textView, this.JEb);
            } else {
                linearLayout2.addView(textView);
            }
            i7++;
        }
        float fZAy = com.bytedance.adsdk.ed.HFI.HFI.ZAy();
        ZAy(this.CjQ, (int) (((pc) this).qQ.ZAy() * fZAy), (int) (((pc) this).qQ.ed() * fZAy));
    }

    private void JXf(float f5) {
        List<cMH.ZAy> listJXf;
        com.bytedance.adsdk.ed.cMH cmh = ((pc) this).qQ;
        if (cmh == null || (listJXf = cmh.JXf()) == null || listJXf.size() <= 0) {
            return;
        }
        this.CjQ.setOrientation(0);
        this.CjQ.setGravity(17);
        if (this.CjQ.getChildCount() <= 0) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.CjQ.getChildAt(0);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        this.CjQ.removeAllViews();
        if (linearLayout.getChildCount() != listJXf.size()) {
            return;
        }
        List<String> listQgL = QgL();
        this.par.clear();
        int i7 = 0;
        while (i7 < listJXf.size()) {
            cMH.ZAy zAy = listJXf.get(i7);
            TextView textView = (TextView) linearLayout.getChildAt(i7);
            this.par.add(textView);
            ZAy(textView, zAy, (listQgL == null || i7 >= listQgL.size()) ? "" : listQgL.get(i7));
            i7++;
        }
        linearLayout.removeAllViews();
        for (int i9 = 0; i9 < listJXf.size(); i9++) {
            cMH.ZAy zAy2 = listJXf.get(i9);
            TextView textView2 = this.par.get(i9);
            textView2.setAlpha(f5);
            linearLayout.setAlpha(f5);
            int i10 = zAy2.HFI;
            if (i10 != 0) {
                this.JEb.bottomMargin = (int) (com.bytedance.adsdk.ed.HFI.HFI.ZAy() * i10);
                linearLayout.addView(textView2, this.JEb);
            } else {
                linearLayout.addView(textView2);
            }
        }
        this.CjQ.setAlpha(f5);
        this.CjQ.addView(linearLayout);
        float fZAy = com.bytedance.adsdk.ed.HFI.HFI.ZAy();
        ZAy(this.CjQ, (int) (((pc) this).qQ.ZAy() * fZAy), (int) (((pc) this).qQ.ed() * fZAy));
    }

    private List<String> QgL() {
        com.bytedance.adsdk.ed.JEb jEb;
        VN vnYcf;
        List<cMH.ZAy> listJXf;
        if (((pc) this).qQ == null || (jEb = this.ed) == null || (vnYcf = jEb.ycf()) == null) {
            return null;
        }
        String strPc = ((pc) this).qQ.pc();
        if ((!TextUtils.isEmpty(strPc) || !TextUtils.isEmpty(this.QgL)) && (listJXf = ((pc) this).qQ.JXf()) != null) {
            String strZAy = this.QgL;
            if (TextUtils.isEmpty(strZAy)) {
                strZAy = vnYcf.ZAy(strPc);
            }
            if (!TextUtils.isEmpty(strZAy)) {
                int length = strZAy.length();
                this.cMH.clear();
                for (int i7 = 0; i7 < listJXf.size(); i7++) {
                    cMH.ZAy zAy = listJXf.get(i7);
                    int iMax = zAy.ZAy;
                    int iMax2 = zAy.ed;
                    if (iMax < 0) {
                        iMax = Math.max(iMax + length, 0);
                    }
                    if (iMax2 < 0) {
                        iMax2 = Math.max(iMax2 + length, 0);
                    }
                    if (iMax + iMax2 > length) {
                        this.cMH.add("");
                    } else {
                        if (listJXf.size() == 1 && iMax == 0 && iMax2 == 0) {
                            iMax2 = length;
                        }
                        this.cMH.add(strZAy.substring(iMax, iMax2 + iMax));
                    }
                }
                return this.cMH;
            }
        }
        return null;
    }

    private void ZAy(TextView textView, cMH.ZAy zAy, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setText("");
        } else {
            textView.setText(str);
        }
        if (!TextUtils.isEmpty(zAy.JXf)) {
            textView.setTextColor(Color.parseColor(zAy.JXf));
        }
        if (!TextUtils.isEmpty(zAy.f17189pc)) {
            textView.setBackgroundColor(Color.parseColor(zAy.f17189pc));
        }
        textView.setGravity(17);
        textView.setTextSize(zAy.ys);
    }

    private void ed(String str) {
        if (TextUtils.isEmpty(str)) {
            this.CjQ.setGravity(17);
            return;
        }
        str.getClass();
        if (str.equals(TtmlNode.LEFT)) {
            this.CjQ.setGravity(3);
        } else if (str.equals(TtmlNode.RIGHT)) {
            this.CjQ.setGravity(5);
        } else {
            this.CjQ.setGravity(17);
        }
    }

    @Override // com.bytedance.adsdk.ed.JXf.JXf.pc, com.bytedance.adsdk.ed.JXf.JXf.ZAy
    public void ed(Canvas canvas, Matrix matrix, int i7) {
        if (this.CjQ != null) {
            canvas.save();
            canvas.concat(matrix);
            ZAy(i7);
            JXf(HFI());
            this.CjQ.draw(canvas);
            canvas.restore();
            return;
        }
        super.ed(canvas, matrix, i7);
    }

    private static void ZAy(View view, int i7, int i9) {
        view.layout(0, 0, i7, i9);
        view.measure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void ZAy(String str) {
        this.QgL = str;
    }
}
