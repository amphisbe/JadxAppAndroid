package com.bytedance.sdk.component.ZAy;

import android.net.Uri;
import com.bytedance.sdk.component.ZAy.lw;
import com.bytedance.sdk.component.ZAy.nZD;
import com.bytedance.sdk.component.ZAy.par;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class VN {
    private final lw JXf = uLe.ZAy;
    private final Set<String> ZAy;
    private final Set<String> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final nZD f18152pc;
    private par.ZAy ys;

    public VN(nZD nzd, Set<String> set, Set<String> set2) {
        this.f18152pc = nzd;
        if (set == null || set.isEmpty()) {
            this.ZAy = new LinkedHashSet();
        } else {
            this.ZAy = new LinkedHashSet(set);
        }
        if (set2 == null || set2.isEmpty()) {
            this.ed = new LinkedHashSet();
        } else {
            this.ed = new LinkedHashSet(set2);
        }
    }

    public final synchronized hjQ ZAy(boolean z3, String str, ed edVar) throws nZD.ZAy {
        par.ZAy zAy;
        try {
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            if (host == null) {
                return null;
            }
            hjQ hjq = this.ed.contains(edVar.ZAy()) ? hjQ.PUBLIC : null;
            for (String str2 : this.ZAy) {
                if (uri.getHost().equals(str2) || host.endsWith(".".concat(String.valueOf(str2)))) {
                    hjq = hjQ.PRIVATE;
                    break;
                }
            }
            if (hjq == null && (zAy = this.ys) != null && zAy.ZAy(str)) {
                if (this.ys.ZAy(str, edVar.ZAy())) {
                    return null;
                }
                hjq = hjQ.PRIVATE;
            }
            hjQ hjqZAy = z3 ? ZAy(str, edVar) : ed(str, edVar);
            return hjqZAy != null ? hjqZAy : hjq;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized hjQ ed(String str, ed edVar) {
        return ZAy(str, edVar, false);
    }

    public void ed(lw.ZAy zAy) {
        if (this.JXf != null) {
            throw null;
        }
    }

    public final synchronized hjQ ZAy(String str, ed edVar) throws nZD.ZAy {
        return ZAy(str, edVar, true);
    }

    public void ZAy(par.ZAy zAy) {
        this.ys = zAy;
    }

    public void ZAy(lw.ZAy zAy) {
        if (this.JXf != null) {
            throw null;
        }
    }

    private hjQ ZAy(String str, ed edVar, boolean z3) {
        if (!z3 || this.f18152pc == null) {
            return null;
        }
        throw null;
    }
}
