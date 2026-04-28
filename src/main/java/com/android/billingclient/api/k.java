package com.android.billingclient.api;

import com.android.billingclient.api.BillingResult;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final BillingResult f12769A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final BillingResult f12770B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final BillingResult f12771C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final BillingResult f12772D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final BillingResult f12773E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final BillingResult f12774F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final BillingResult f12775G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BillingResult f12776a = AbstractC3879d.i(3, "Google Play In-app Billing API version is less than 3");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BillingResult f12777b = AbstractC3879d.i(3, "Google Play In-app Billing API version is less than 9");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BillingResult f12778c = AbstractC3879d.i(3, "Billing service unavailable on device.");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BillingResult f12779d = AbstractC3879d.i(2, "Billing service unavailable on device.");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BillingResult f12780e = AbstractC3879d.i(5, "Client is already in the process of connecting to billing service.");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BillingResult f12781f = AbstractC3879d.i(5, "The list of SKUs can't be empty.");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BillingResult f12782g = AbstractC3879d.i(5, "SKU type can't be empty.");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BillingResult f12783h = AbstractC3879d.i(5, "Product type can't be empty.");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BillingResult f12784i = AbstractC3879d.i(-2, "Client does not support extra params.");
    public static final BillingResult j = AbstractC3879d.i(5, "Invalid purchase token.");
    public static final BillingResult k = AbstractC3879d.i(6, "An internal error occurred.");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final BillingResult f12785l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final BillingResult f12786m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final BillingResult f12787n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final BillingResult f12788o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final BillingResult f12789p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final BillingResult f12790q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final BillingResult f12791r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final BillingResult f12792s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final BillingResult f12793t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final BillingResult f12794u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final BillingResult f12795v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final BillingResult f12796w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final BillingResult f12797x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final BillingResult f12798y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final BillingResult f12799z;

    static {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(5);
        builderNewBuilder.setDebugMessage("SKU can't be null.");
        builderNewBuilder.build();
        BillingResult.Builder builderNewBuilder2 = BillingResult.newBuilder();
        builderNewBuilder2.setResponseCode(0);
        f12785l = builderNewBuilder2.build();
        f12786m = AbstractC3879d.i(-1, "Service connection is disconnected.");
        f12787n = AbstractC3879d.i(2, "Timeout communicating with service.");
        f12788o = AbstractC3879d.i(-2, "Client does not support subscriptions.");
        f12789p = AbstractC3879d.i(-2, "Client does not support subscriptions update.");
        f12790q = AbstractC3879d.i(-2, "Client does not support get purchase history.");
        f12791r = AbstractC3879d.i(-2, "Client does not support price change confirmation.");
        f12792s = AbstractC3879d.i(-2, "Play Store version installed does not support cross selling products.");
        f12793t = AbstractC3879d.i(-2, "Client does not support multi-item purchases.");
        f12794u = AbstractC3879d.i(-2, "Client does not support offer_id_token.");
        f12795v = AbstractC3879d.i(-2, "Client does not support ProductDetails.");
        f12796w = AbstractC3879d.i(-2, "Client does not support in-app messages.");
        BillingResult.Builder builderNewBuilder3 = BillingResult.newBuilder();
        builderNewBuilder3.setResponseCode(-2);
        builderNewBuilder3.setDebugMessage("Client does not support user choice billing.");
        builderNewBuilder3.build();
        BillingResult.Builder builderNewBuilder4 = BillingResult.newBuilder();
        builderNewBuilder4.setResponseCode(-2);
        builderNewBuilder4.setDebugMessage("Play Store version installed does not support external offer.");
        f12797x = builderNewBuilder4.build();
        f12798y = AbstractC3879d.i(-2, "Play Store version installed does not support multi-item purchases with season pass in one cart.");
        f12799z = AbstractC3879d.i(5, "Unknown feature");
        f12769A = AbstractC3879d.i(-2, "Play Store version installed does not support get billing config.");
        f12770B = AbstractC3879d.i(-2, "Query product details with serialized docid is not supported.");
        f12771C = AbstractC3879d.i(4, "Item is unavailable for purchase.");
        f12772D = AbstractC3879d.i(-2, "Query product details with developer specified account is not supported.");
        f12773E = AbstractC3879d.i(-2, "Play Store version installed does not support alternative billing only.");
        f12774F = AbstractC3879d.i(5, "To use this API you must specify a PurchasesUpdateListener when initializing a BillingClient.");
        f12775G = AbstractC3879d.i(6, "An error occurred while retrieving billing override.");
    }

    public static BillingResult a(int i7, String str) {
        return AbstractC3879d.i(i7, str);
    }
}
