package dog.model

import retrofit2.http.GET

interface DogApi {

    @GET("DevTides/DogsApi/master/dogs.json")
    suspend fun getDogs(): List<DogModel>
}
