package com.kwai.network.sdk.event;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class AllianceConstants {

    @Keep
    public static class Currency {
        public static final String USD = "USD";
    }

    @Keep
    public static class Report {
        public static final String PARAM_KEY_ACTION_TYPE = "ACTION_TYPE";
        public static final String PARAM_KEY_AUCTION_LOSS = "AUCTION_LOSS";
        public static final String PARAM_KEY_AUCTION_MIN_TO_WIN = "AUCTION_MIN_TO_WIN";
        public static final String PARAM_KEY_AUCTION_PRICE = "AUCTION_PRICE";
        public static final String PARAM_KEY_PLAY_TIME = "PLAY_TIME";
    }

    @Keep
    public static class Request {
        public static final String BID_FLOOR_CURRENCY = "bidfloorcur";
        public static final String BID_FLOOR_PRICE = "bidfloor";
        public static final String MEDIATION_EXT_INFO = "knMediationExtInfo";
        public static final String MEDIATION_TYPE = "knMediationType";
    }
}
