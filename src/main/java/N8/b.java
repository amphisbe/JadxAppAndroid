package n8;

import com.kwai.network.sdk.event.AllianceConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f35037b;

    public b(String str) {
        HashMap map = new HashMap();
        this.f35037b = map;
        this.f35036a = str;
        map.put(AllianceConstants.Request.BID_FLOOR_PRICE, "0");
        map.put(AllianceConstants.Request.BID_FLOOR_CURRENCY, AllianceConstants.Currency.USD);
        map.put(AllianceConstants.Request.MEDIATION_TYPE, "0");
    }
}
