package com.bytedance.sdk.openadsdk.YF;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.ed.ZAy.CjQ;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy.cMH;
import com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy.ys;
import com.bytedance.sdk.component.ed.ZAy.bzE;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.qQ.ZAy;
import com.bytedance.sdk.component.ys.NJ;
import com.bytedance.sdk.component.ys.par;
import com.bytedance.sdk.openadsdk.YF.ZAy.JXf;
import com.bytedance.sdk.openadsdk.core.model.YF;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.ycf;
import com.bytedance.sdk.openadsdk.multipro.pc.pc;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.pgl.ssdk.ces.out.PglSSConfig;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static volatile ed ZAy;
    private JXf JXf;
    private final com.bytedance.sdk.component.qQ.ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Map<String, JSONObject> f18341pc = new HashMap();

    public class ZAy implements CjQ {
        public ZAy() {
        }

        @Override // com.bytedance.sdk.component.ed.ZAy.CjQ
        public bzE ZAy(CjQ.ZAy zAy) throws IOException {
            JSONObject jSONObjectZAy;
            QgL qgLZAy = zAy.ZAy();
            if (qgLZAy.ed() != null && !qgLZAy.ed().pc().isEmpty()) {
                List<String> listPc = qgLZAy.ed().pc();
                StringBuilder sb2 = new StringBuilder();
                for (String str : listPc) {
                    sb2.append("/");
                    sb2.append(str);
                }
                String string = sb2.toString();
                if (!TextUtils.isEmpty(string) && string.equals("/monitor/collect/c/session")) {
                    return zAy.ZAy(qgLZAy);
                }
            }
            QgL.ZAy zAyJEb = qgLZAy.JEb();
            String strEd = pc.ed("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
            if (!TextUtils.isEmpty(strEd) && (jSONObjectZAy = ed.this.ZAy(strEd)) != null) {
                zAyJEb.ed("transfer-param", jSONObjectZAy.optString(PglCryptUtils.KEY_MESSAGE));
                if (jSONObjectZAy.optInt("cypher") == 4) {
                    zAyJEb.ed("cypher", "4");
                } else {
                    zAyJEb.ed("cypher", "3");
                }
            }
            try {
                zAyJEb.ed("x-pangle-target-idc", TH.JA().NfI());
            } catch (Throwable unused) {
            }
            return zAy.ZAy(zAyJEb.ed());
        }
    }

    private ed(Context context) {
        int iZAy = ZAy();
        ZAy.C0088ZAy c0088ZAy = new ZAy.C0088ZAy();
        long j = iZAy;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.bytedance.sdk.component.qQ.ZAy ZAy2 = c0088ZAy.ZAy(j, timeUnit).ed(j, timeUnit).JXf(j, timeUnit).ZAy(new ZAy()).ZAy(true).ZAy();
        this.ed = ZAy2;
        com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy.ZAy.ZAy(new cMH() { // from class: com.bytedance.sdk.openadsdk.YF.ed.1
            @Override // com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy.cMH
            public ExecutorService ZAy() {
                if (TH.JA().bhT()) {
                    return Dvk.par();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy.cMH
            public boolean ed() {
                return TH.JA().bhT();
            }
        });
        com.bytedance.sdk.component.qQ.ZAy.ZAy(new ys() { // from class: com.bytedance.sdk.openadsdk.YF.ed.2
            @Override // com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy.ys
            public boolean ZAy() {
                return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("net_http_protocol", 0) == 1;
            }
        });
        com.bytedance.sdk.component.ed.ZAy.pc pcVarZAy = ZAy2.HFI().ZAy();
        if (pcVarZAy != null) {
            pcVarZAy.ZAy(32);
        }
    }

    public static ed ed() {
        if (ZAy == null) {
            synchronized (ed.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ed(uLe.ZAy());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    private void ys() {
        if (this.JXf == null) {
            this.JXf = new JXf();
        }
    }

    public com.bytedance.sdk.component.qQ.ZAy JXf() {
        return this.ed;
    }

    public JXf pc() {
        ys();
        return this.JXf;
    }

    public int ZAy() {
        try {
            return com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("net_time_out", 10000);
        } catch (Throwable unused) {
            return 10000;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject ZAy(String str) {
        JSONObject jSONObject = this.f18341pc.get(str);
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ipv6", str);
        } catch (JSONException unused) {
        }
        JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject2, new ycf(PangleEncryptConstant.CryptDataScene.UNKNOWN));
        this.f18341pc.put(str, jSONObjectEncryptType4);
        return jSONObjectEncryptType4;
    }

    public void ZAy(String str, int i7, int i9, ImageView imageView, hjQ hjq) {
        com.bytedance.sdk.openadsdk.JEb.pc.ZAy(str).ZAy(i7).ed(i9).ys(DZJ.ys(uLe.ZAy())).pc(DZJ.JXf(uLe.ZAy())).JXf(1).ZAy(com.bytedance.sdk.openadsdk.JEb.JXf.ZAy(hjq, str, imageView));
    }

    public void ZAy(int i7, final ImageView imageView, final hjQ hjq) {
        if (hjq == null || !TextUtils.isEmpty(hjq.NJ())) {
            com.bytedance.sdk.openadsdk.JEb.pc.ZAy(hjq.NJ()).ZAy(i7).ed(i7).ys(DZJ.ys(uLe.ZAy())).pc(DZJ.JXf(uLe.ZAy())).JXf(1).ZAy(com.bytedance.sdk.openadsdk.JEb.JXf.ZAy(hjq, hjq.NJ(), imageView));
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.YF.ed.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (imageView.getDrawable() != null) {
                            Intent intent = new Intent();
                            String strULe = hjq.uLe();
                            intent.setAction("android.intent.action.VIEW");
                            intent.setData(Uri.parse(strULe));
                            try {
                                com.bytedance.sdk.component.utils.ed.ZAy(uLe.ZAy(), intent, null);
                            } catch (Exception unused) {
                            }
                        }
                    }
                });
            }
        }
    }

    public void ZAy(YF yf, ImageView imageView, hjQ hjq) {
        if (yf == null || TextUtils.isEmpty(yf.ZAy()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.JEb.pc.ZAy(yf).JXf(1).ZAy(com.bytedance.sdk.openadsdk.JEb.JXf.ZAy(hjq, yf.ZAy(), imageView));
    }

    public void ZAy(YF yf, ImageView imageView, hjQ hjq, NJ nj) {
        if (yf == null || TextUtils.isEmpty(yf.ZAy()) || imageView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.JEb.pc.ZAy(yf).JXf(1).ZAy(com.bytedance.sdk.openadsdk.JEb.JXf.ZAy(hjq, yf.ZAy(), imageView, nj));
    }

    public void ZAy(String str, View view) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        com.bytedance.sdk.openadsdk.JEb.pc.ZAy(str).JXf(2).ZAy(new com.bytedance.sdk.component.ys.CjQ() { // from class: com.bytedance.sdk.openadsdk.YF.ed.5
            @Override // com.bytedance.sdk.component.ys.CjQ
            public Bitmap ZAy(Bitmap bitmap) {
                View view2 = (View) weakReference.get();
                if (view2 == null) {
                    return null;
                }
                return com.bytedance.sdk.component.adexpress.pc.ZAy.ZAy(view2.getContext(), bitmap, 10);
            }
        }).ZAy(new NJ() { // from class: com.bytedance.sdk.openadsdk.YF.ed.4
            @Override // com.bytedance.sdk.component.ys.NJ
            public void ZAy(int i7, String str2, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.ys.NJ
            public void ZAy(par parVar) {
                final View view2;
                if (parVar == null) {
                    return;
                }
                final Object objEd = parVar.ed();
                if (!(objEd instanceof Bitmap) || (view2 = (View) weakReference.get()) == null) {
                    return;
                }
                if (!Dvk.HFI()) {
                    view2.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.YF.ed.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            View view3 = view2;
                            if (view3 instanceof ImageView) {
                                ((ImageView) view3).setImageDrawable(new BitmapDrawable(view2.getResources(), (Bitmap) objEd));
                            } else {
                                view3.setBackground(new BitmapDrawable(view2.getResources(), (Bitmap) objEd));
                            }
                        }
                    });
                } else if (view2 instanceof ImageView) {
                    ((ImageView) view2).setImageDrawable(new BitmapDrawable(view2.getResources(), (Bitmap) objEd));
                } else {
                    view2.setBackground(new BitmapDrawable(view2.getResources(), (Bitmap) objEd));
                }
            }
        });
    }
}
