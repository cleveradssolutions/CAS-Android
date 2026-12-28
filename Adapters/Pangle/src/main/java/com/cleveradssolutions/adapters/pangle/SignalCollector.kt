package com.cleveradssolutions.adapters.pangle

import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest
import com.bytedance.sdk.openadsdk.api.init.PAGBidCallback
import com.bytedance.sdk.openadsdk.api.init.PAGBidError
import com.bytedance.sdk.openadsdk.api.init.PAGSdk
import com.cleveradssolutions.mediation.core.MediationAdSignalRequest
import com.cleveradssolutions.mediation.debug
import com.cleveradssolutions.sdk.base.CASHandler

internal class SignalCollector(val request: MediationAdSignalRequest) : PAGBidCallback, Runnable {
    private var attempt = 0

    fun collect() {
        // The user data needs to be set for it to be included in the signals.
        request.applyPAGConfig()
        run()
    }

    override fun run() {
        val paRequest = PAGBiddingRequest()
        paRequest.slotId = request.unitId
        paRequest.adxId = request.getStrParameter(KEY_PAG_ADX)
        if (paRequest.adxId.isNullOrEmpty()) {
            request.debug("AdxId not set for collect signals")
        }

        if (request.format.isAdView) {
            paRequest.bannerSize = request.forBannerAd().getPAGSize()
        }
        PAGSdk.getBiddingToken(request.context, paRequest, this)
    }

    override fun onBiddingTokenCollected(data: String) {
        request.onSuccess(data)
    }

    override fun onBiddingTokenFailed(error: PAGBidError) {
        val maxRetries = 4
        if (attempt < maxRetries && isPangleFirstSessionError(error.code)) {
            attempt++
            val retryDelayMs = 1500
            CASHandler.post(retryDelayMs, this)
            return
        }
        request.onFailure(toCASError(error.code, error.message))
    }
}
