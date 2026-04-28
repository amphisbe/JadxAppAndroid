package n6;

import com.google.android.gms.measurement.internal.zzjj;
import com.mbridge.msdk.MBridgeConstans;
import h6.AbstractC3622t;
import h6.H;
import h6.I;
import h6.M;
import h6.W;
import h6.l0;

/* JADX INFO: renamed from: n6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4033a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final W f35007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0 f35008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l0 f35009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0 f35010d;

    static {
        int i7 = W.f32686c;
        Object[] objArr = new Object[15];
        objArr[0] = "_in";
        objArr[1] = "_xa";
        objArr[2] = "_xu";
        objArr[3] = "_aq";
        objArr[4] = "_aa";
        objArr[5] = "_ai";
        System.arraycopy(new String[]{"_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"}, 0, objArr, 6, 9);
        f35007a = W.m(15, objArr);
        I i9 = M.f32673b;
        Object[] objArr2 = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        AbstractC3622t.b(7, objArr2);
        f35008b = M.l(7, objArr2);
        Object[] objArr3 = {"auto", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "am"};
        AbstractC3622t.b(3, objArr3);
        f35009c = M.l(3, objArr3);
        Object[] objArr4 = {"_r", "_dbg"};
        AbstractC3622t.b(2, objArr4);
        f35010d = M.l(2, objArr4);
        H h9 = new H();
        h9.b(zzjj.zza);
        h9.b(zzjj.zzb);
        h9.f();
        Object[] objArr5 = {"^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$"};
        AbstractC3622t.b(2, objArr5);
        M.l(2, objArr5);
    }
}
