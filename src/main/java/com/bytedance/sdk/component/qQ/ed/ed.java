package com.bytedance.sdk.component.qQ.ed;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.ed.ZAy.GEA;
import com.bytedance.sdk.component.ed.ZAy.HFI;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.ZAy;
import com.bytedance.sdk.component.ed.ZAy.bzE;
import com.bytedance.sdk.component.ed.ZAy.par;
import com.bytedance.sdk.component.ed.ZAy.qQ;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ed extends JXf {
    public static final com.bytedance.sdk.component.ed.ZAy.ZAy ZAy = new ZAy.C0085ZAy().ZAy().ed();
    public static final com.bytedance.sdk.component.ed.ZAy.ZAy ed = new ZAy.C0085ZAy().ed();
    private Map<String, String> QgL;
    private com.bytedance.sdk.component.ed.ZAy.ZAy cMH;
    private boolean par;

    public ed(par parVar) {
        super(parVar);
        this.cMH = ZAy;
        this.par = false;
        this.QgL = new HashMap();
    }

    public void ZAy(boolean z3) {
        this.par = z3;
    }

    public void ZAy(final com.bytedance.sdk.component.qQ.ZAy.ZAy zAy) {
        try {
            QgL.ZAy zAy2 = new QgL.ZAy();
            if (this.par) {
                zAy2.ed(this.CjQ);
            } else {
                qQ.ZAy zAy3 = new qQ.ZAy();
                Uri uri = Uri.parse(this.CjQ);
                zAy3.ZAy(uri.getScheme());
                zAy3.ed(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    zAy3.JXf(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.QgL.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.QgL.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        zAy3.ZAy(strEncode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                zAy2.ZAy(zAy3.ed());
            }
            ZAy(zAy2);
            zAy2.ZAy(this.cMH);
            zAy2.ZAy((Object) JXf());
            if (!TextUtils.isEmpty(this.ys)) {
                zAy2.ZAy(this.ys);
            }
            int i7 = this.HFI;
            if (i7 > 0) {
                zAy2.ZAy(i7);
            }
            this.JXf.ZAy(zAy2.ZAy().ed()).ZAy(new com.bytedance.sdk.component.ed.ZAy.JXf() { // from class: com.bytedance.sdk.component.qQ.ed.ed.1
                @Override // com.bytedance.sdk.component.ed.ZAy.JXf
                public void ZAy(com.bytedance.sdk.component.ed.ZAy.ed edVar, IOException iOException) {
                    com.bytedance.sdk.component.qQ.ZAy.ZAy zAy4 = zAy;
                    if (zAy4 != null) {
                        zAy4.ZAy(ed.this, iOException);
                    }
                }

                @Override // com.bytedance.sdk.component.ed.ZAy.JXf
                public void ZAy(com.bytedance.sdk.component.ed.ZAy.ed edVar, bzE bze) throws IOException {
                    String strEd;
                    if (zAy != null) {
                        HashMap map = new HashMap();
                        if (bze != null) {
                            HFI hfiQQ = bze.qQ();
                            if (hfiQQ != null) {
                                for (int i9 = 0; i9 < hfiQQ.ZAy(); i9++) {
                                    map.put(hfiQQ.ZAy(i9), hfiQQ.ed(i9));
                                }
                            }
                            GEA geaHFI = bze.HFI();
                            if (geaHFI == null) {
                                strEd = "";
                            } else {
                                strEd = geaHFI.ed();
                            }
                            zAy.ZAy(ed.this, new com.bytedance.sdk.component.qQ.ed(bze.pc(), bze.JXf(), bze.ys(), map, strEd, bze.ed(), bze.ZAy()));
                        }
                    }
                }
            });
        } catch (Throwable th) {
            if (zAy != null) {
                zAy.ZAy(this, new IOException(th.getMessage()));
            }
        }
    }

    public com.bytedance.sdk.component.qQ.ed ZAy() {
        try {
            QgL.ZAy zAy = new QgL.ZAy();
            if (this.par) {
                zAy.ed(this.CjQ);
            } else {
                qQ.ZAy zAy2 = new qQ.ZAy();
                Uri uri = Uri.parse(this.CjQ);
                zAy2.ZAy(uri.getScheme());
                zAy2.ed(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    zAy2.JXf(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.QgL.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.QgL.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        zAy2.ZAy(strEncode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                zAy.ZAy(zAy2.ed());
            }
            ZAy(zAy);
            zAy.ZAy(this.cMH);
            zAy.ZAy((Object) JXf());
            bzE bzeEd = this.JXf.ZAy(zAy.ZAy().ed()).ed();
            if (bzeEd == null) {
                return null;
            }
            HashMap map = new HashMap();
            HFI hfiQQ = bzeEd.qQ();
            if (hfiQQ != null) {
                for (int i7 = 0; i7 < hfiQQ.ZAy(); i7++) {
                    map.put(hfiQQ.ZAy(i7), hfiQQ.ed(i7));
                }
            }
            GEA geaHFI = bzeEd.HFI();
            return new com.bytedance.sdk.component.qQ.ed(bzeEd.pc(), bzeEd.JXf(), bzeEd.ys(), map, geaHFI != null ? geaHFI.ed() : "", bzeEd.ed(), bzeEd.ZAy());
        } catch (Throwable unused) {
            return null;
        }
    }
}
