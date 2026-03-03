package org.delcom.pam_p4_ifs23027.network.zaman_purba.service

import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.BuahPurba
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.Dinosaurus
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.TumbuhanPurba
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import okhttp3.MultipartBody
import okhttp3.RequestBody

data class ResponseMessage<T>(
    val status: String,
    val message: String,
    val data: T?
)

interface ZamanPurbaApiService {
    
    // Dinosaurus Endpoints
    @GET("dinosaurus")
    suspend fun getAllDinosaurus(): ResponseMessage<List<Dinosaurus>>
    
    @GET("dinosaurus/{id}")
    suspend fun getDinosaurusById(@Path("id") id: String): ResponseMessage<Dinosaurus>
    
    @POST("dinosaurus")
    suspend fun createDinosaurus(@Body dinosaurus: Dinosaurus): ResponseMessage<Dinosaurus>
    
    @PUT("dinosaurus/{id}")
    suspend fun updateDinosaurus(@Path("id") id: String, @Body dinosaurus: Dinosaurus): ResponseMessage<Dinosaurus>
    
    @DELETE("dinosaurus/{id}")
    suspend fun deleteDinosaurus(@Path("id") id: String): ResponseMessage<String>
    
    
    // Tumbuhan Purba Endpoints
    @GET("tumbuhan-purba")
    suspend fun getTumbuhanPurba(): ResponseMessage<List<TumbuhanPurba>>
    
    @GET("tumbuhan-purba/{id}")
    suspend fun getTumbuhanPurbaById(@Path("id") id: String): ResponseMessage<TumbuhanPurba>
    
    @POST("tumbuhan-purba")
    suspend fun createTumbuhanPurba(@Body tumbuhan: TumbuhanPurba): ResponseMessage<TumbuhanPurba>
    
    @PUT("tumbuhan-purba/{id}")
    suspend fun updateTumbuhanPurba(@Path("id") id: String, @Body tumbuhan: TumbuhanPurba): ResponseMessage<TumbuhanPurba>
    
    @DELETE("tumbuhan-purba/{id}")
    suspend fun deleteTumbuhanPurba(@Path("id") id: String): ResponseMessage<String>
    
    
    // Buah Purba Endpoints
    @GET("buah-purba")
    suspend fun getBuahPurba(): ResponseMessage<List<BuahPurba>>
    
    @GET("buah-purba/{id}")
    suspend fun getBuahPurbaById(@Path("id") id: String): ResponseMessage<BuahPurba>
    
    @POST("buah-purba")
    suspend fun createBuahPurba(@Body buah: BuahPurba): ResponseMessage<BuahPurba>
    
    @PUT("buah-purba/{id}")
    suspend fun updateBuahPurba(@Path("id") id: String, @Body buah: BuahPurba): ResponseMessage<BuahPurba>
    
    @DELETE("buah-purba/{id}")
    suspend fun deleteBuahPurba(@Path("id") id: String): ResponseMessage<String>
    
    
    // Multipart Upload Endpoints
    @Multipart
    @POST("dinosaurus")
    suspend fun uploadDinosaurus(
        @Part("nama") nama: RequestBody,
        @Part("namaLatin") namaLatin: RequestBody,
        @Part("era") era: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("tentang") tentang: RequestBody,
        @Part("ciriCiri") ciriCiri: RequestBody,
        @Part gambar: MultipartBody.Part
    ): ResponseMessage<Dinosaurus>
    
    @Multipart
    @POST("tumbuhan-purba")
    suspend fun uploadTumbuhanPurba(
        @Part("nama") nama: RequestBody,
        @Part("namaLatin") namaLatin: RequestBody,
        @Part("era") era: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("tentang") tentang: RequestBody,
        @Part("ciriCiri") ciriCiri: RequestBody,
        @Part gambar: MultipartBody.Part
    ): ResponseMessage<TumbuhanPurba>
    
    @Multipart
    @POST("buah-purba")
    suspend fun uploadBuahPurba(
        @Part("nama") nama: RequestBody,
        @Part("namaLatin") namaLatin: RequestBody,
        @Part("era") era: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("tentang") tentang: RequestBody,
        @Part("ciriCiri") ciriCiri: RequestBody,
        @Part gambar: MultipartBody.Part
    ): ResponseMessage<BuahPurba>
    
    
    // Multipart Update Endpoints (PUT with form data)
    @Multipart
    @PUT("dinosaurus/{id}")
    suspend fun updateDinosaurusMultipart(
        @Path("id") id: String,
        @Part("nama") nama: RequestBody,
        @Part("namaLatin") namaLatin: RequestBody,
        @Part("era") era: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("tentang") tentang: RequestBody,
        @Part("ciriCiri") ciriCiri: RequestBody,
        @Part gambar: MultipartBody.Part?
    ): ResponseMessage<Dinosaurus>
    
    @Multipart
    @PUT("tumbuhan-purba/{id}")
    suspend fun updateTumbuhanPurbaMultipart(
        @Path("id") id: String,
        @Part("nama") nama: RequestBody,
        @Part("namaLatin") namaLatin: RequestBody,
        @Part("era") era: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("tentang") tentang: RequestBody,
        @Part("ciriCiri") ciriCiri: RequestBody,
        @Part gambar: MultipartBody.Part?
    ): ResponseMessage<TumbuhanPurba>
    
    @Multipart
    @PUT("buah-purba/{id}")
    suspend fun updateBuahPurbaMultipart(
        @Path("id") id: String,
        @Part("nama") nama: RequestBody,
        @Part("namaLatin") namaLatin: RequestBody,
        @Part("era") era: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("tentang") tentang: RequestBody,
        @Part("ciriCiri") ciriCiri: RequestBody,
        @Part gambar: MultipartBody.Part?
    ): ResponseMessage<BuahPurba>
}
