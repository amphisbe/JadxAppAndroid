package com.bytedance.applog.alink;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J7\u0010\t\u001a\u00020\b2\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u000e\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H'¢\u0006\u0004\b\t\u0010\nJ7\u0010\u000b\u001a\u00020\b2\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u000e\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H'¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/bytedance/applog/alink/IALinkListener;", "", "", "", "routingInfo", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "LJ9/A;", "onALinkData", "(Ljava/util/Map;Ljava/lang/Exception;)V", "onAttributionData", "onAttributionFailedCallback", "(Ljava/lang/Exception;)V", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
public interface IALinkListener {
    void onALinkData(Map<String, String> routingInfo, Exception exception);

    void onAttributionData(Map<String, String> routingInfo, Exception exception);

    void onAttributionFailedCallback(Exception exception);
}
