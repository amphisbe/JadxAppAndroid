package com.kwai.network.library.crash.report;

import androidx.annotation.Keep;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.u7;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.net.DNSParser;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ReportEvent implements u7, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f24094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f24095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f24096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CommonPackage f24097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public StatPackage f24098e;

    public static class AppPackage implements u7, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f24100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f24101c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f24102d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f24103e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f24104f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f24105g;

        @Keep
        public AppPackage() {
        }

        @Override // com.kwai.network.a.u7
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.u7
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, "platform", this.f24099a);
            C3139f.a(jSONObject, MediaFormat.KEY_LANGUAGE, this.f24100b);
            C3139f.a(jSONObject, "channel", this.f24101c);
            C3139f.a(jSONObject, "versionName", this.f24102d);
            C3139f.a(jSONObject, "versionCode", this.f24103e);
            C3139f.a(jSONObject, HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.f24104f);
            C3139f.a(jSONObject, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PRODUCTNAME, this.f24105g);
            return jSONObject;
        }
    }

    public static class CommonPackage implements u7, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public IdentityPackage f24106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public AppPackage f24107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public DevicePackage f24108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public NetworkPackage f24109d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public LocationPackage f24110e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ArrayList f24111f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f24112g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f24113h;

        @Keep
        public CommonPackage() {
        }

        @Override // com.kwai.network.a.u7
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.u7
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, "identityPackage", (u7) this.f24106a);
            C3139f.a(jSONObject, "appPackage", (u7) this.f24107b);
            C3139f.a(jSONObject, "devicePackage", (u7) this.f24108c);
            C3139f.a(jSONObject, "networkPackage", (u7) this.f24109d);
            C3139f.a(jSONObject, "locationPackage", (u7) this.f24110e);
            C3139f.a(jSONObject, "experiment", (List<?>) this.f24111f);
            C3139f.a(jSONObject, "sdkVersion", this.f24112g);
            C3139f.a(jSONObject, "serviceName", this.f24113h);
            return jSONObject;
        }
    }

    public static class CustomStatEvent implements u7, Serializable {
        @Keep
        public CustomStatEvent() {
        }

        @Override // com.kwai.network.a.u7
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.u7
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, "key", (String) null);
            C3139f.a(jSONObject, AppMeasurementSdk.ConditionalUserProperty.VALUE, (String) null);
            return jSONObject;
        }
    }

    public static class DevicePackage implements u7, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f24114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f24115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f24116c;

        @Keep
        public DevicePackage() {
        }

        @Override // com.kwai.network.a.u7
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.u7
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_OSAPIVERSION, this.f24114a);
            C3139f.a(jSONObject, "model", this.f24115b);
            C3139f.a(jSONObject, "ua", this.f24116c);
            return jSONObject;
        }
    }

    public static class ExceptionEvent implements u7, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f24118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public UrlPackage f24119c;

        @Keep
        public ExceptionEvent() {
        }

        @Override // com.kwai.network.a.u7
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.u7
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, "type", this.f24117a);
            C3139f.a(jSONObject, PglCryptUtils.KEY_MESSAGE, this.f24118b);
            C3139f.a(jSONObject, "urlPackage", (u7) this.f24119c);
            C3139f.a(jSONObject, "flag", (String) null);
            return jSONObject;
        }
    }

    public static class Experiment implements u7, Serializable {
        @Keep
        public Experiment() {
        }

        @Override // com.kwai.network.a.u7
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.u7
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, "name", (String) null);
            C3139f.a(jSONObject, AppMeasurementSdk.ConditionalUserProperty.VALUE, (String) null);
            return jSONObject;
        }
    }

    public static class IdentityPackage implements u7, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f24120a;

        @Keep
        public IdentityPackage() {
        }

        @Override // com.kwai.network.a.u7
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.u7
        public final JSONObject toJson() {
            String str;
            JSONObject jSONObject = new JSONObject();
            try {
                str = new String(C3139f.d(new String(C3139f.d("WW1GelpUWTA="))));
            } catch (Exception unused) {
                str = "";
            }
            C3139f.a(jSONObject, str, this.f24120a);
            C3139f.a(jSONObject, "userId", 0L);
            C3139f.a(jSONObject, "iuId", (String) null);
            C3139f.a(jSONObject, "globalId", (String) null);
            C3139f.a(jSONObject, "unionId", (String) null);
            C3139f.a(jSONObject, "randomDeviceId", (String) null);
            C3139f.a(jSONObject, "deviceIdTag", (String) null);
            return jSONObject;
        }
    }

    public static class LaunchEvent implements u7, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f24121a;

        @Keep
        public LaunchEvent() {
        }

        @Override // com.kwai.network.a.u7
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.u7
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, "source", 0);
            C3139f.a(jSONObject, "cold", this.f24121a);
            C3139f.a(jSONObject, "timeCost", 0L);
            C3139f.a(jSONObject, "mode", 0);
            return jSONObject;
        }
    }

    public static class LocationPackage implements u7, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f24122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f24123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f24124c;

        @Keep
        public LocationPackage() {
        }

        @Override // com.kwai.network.a.u7
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.u7
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, "country", this.f24122a);
            C3139f.a(jSONObject, "province", (String) null);
            C3139f.a(jSONObject, "city", (String) null);
            C3139f.a(jSONObject, "county", (String) null);
            C3139f.a(jSONObject, "street", (String) null);
            C3139f.a(jSONObject, "latitude", this.f24123b);
            C3139f.a(jSONObject, "longitude", this.f24124c);
            return jSONObject;
        }
    }

    public static class NetworkPackage implements u7, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f24126b;

        @Keep
        public NetworkPackage() {
        }

        @Override // com.kwai.network.a.u7
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.u7
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, "type", this.f24125a);
            C3139f.a(jSONObject, "isp", (String) null);
            C3139f.a(jSONObject, DNSParser.DNS_RESULT_IP, this.f24126b);
            return jSONObject;
        }
    }

    public static class StatPackage implements u7, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LaunchEvent f24127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ExceptionEvent f24128b;

        @Keep
        public StatPackage() {
        }

        @Override // com.kwai.network.a.u7
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.u7
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            LaunchEvent launchEvent = this.f24127a;
            if (launchEvent != null) {
                C3139f.a(jSONObject, "launchEvent", (u7) launchEvent);
            }
            C3139f.a(jSONObject, "exceptionEvent", (u7) this.f24128b);
            C3139f.a(jSONObject, "customStatEvent", (u7) null);
            return jSONObject;
        }
    }

    public static class UrlPackage implements u7, Serializable {
        @Keep
        public UrlPackage() {
        }

        @Override // com.kwai.network.a.u7
        public final void parseJson(JSONObject jSONObject) {
        }

        @Override // com.kwai.network.a.u7
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, "page", (String) null);
            C3139f.a(jSONObject, MetricsSQLiteCacheKt.METRICS_PARAMS, (String) null);
            C3139f.a(jSONObject, "identity", (String) null);
            C3139f.a(jSONObject, "pageType", 0);
            return jSONObject;
        }
    }

    @Keep
    public ReportEvent() {
    }

    @Override // com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C3139f.a(jSONObject, "clientTimestamp", this.f24094a);
        C3139f.a(jSONObject, "clientIncrementId", this.f24095b);
        C3139f.a(jSONObject, JsonStorageKeyNames.SESSION_ID_KEY, this.f24096c);
        C3139f.a(jSONObject, "statPackage", (u7) this.f24098e);
        C3139f.a(jSONObject, "commonPackage", (u7) this.f24097d);
        return jSONObject;
    }
}
