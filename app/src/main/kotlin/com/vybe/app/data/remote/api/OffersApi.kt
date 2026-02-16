package com.vybe.app.data.remote.api

import com.vybe.app.data.remote.dto.ApiResponse
import com.vybe.app.data.remote.dto.MakeOfferRequest
import com.vybe.app.data.remote.dto.OfferDto
import com.vybe.app.data.remote.dto.RespondToOfferRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface OffersApi {

    @GET("offers/received")
    suspend fun getReceivedOffers(): ApiResponse<List<OfferDto>>

    @GET("offers/sent")
    suspend fun getSentOffers(): ApiResponse<List<OfferDto>>

    @GET("listings/{listingId}/offers")
    suspend fun getOffersByListing(@Path("listingId") listingId: String): ApiResponse<List<OfferDto>>

    @POST("offers")
    suspend fun makeOffer(@Body request: MakeOfferRequest): ApiResponse<OfferDto>

    @PUT("offers/{id}/respond")
    suspend fun respondToOffer(
        @Path("id") id: String,
        @Body request: RespondToOfferRequest,
    ): ApiResponse<OfferDto>

    @DELETE("offers/{id}")
    suspend fun withdrawOffer(@Path("id") id: String): ApiResponse<Unit>
}
