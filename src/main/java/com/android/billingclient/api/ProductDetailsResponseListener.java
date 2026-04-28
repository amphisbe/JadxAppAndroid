package com.android.billingclient.api;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface ProductDetailsResponseListener {
    void onProductDetailsResponse(BillingResult billingResult, List<ProductDetails> list);
}
