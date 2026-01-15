package dog.model

import retrofit2.Call
import retrofit2.http.GET

interface DogApi {

    @GET("DevTides/DogsApi/master/dogs.json")
    fun getDogs(): Call<List<DogModel>>
}
