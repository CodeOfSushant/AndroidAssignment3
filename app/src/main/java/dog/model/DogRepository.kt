package dog.model
import javax.inject.Inject


class DogRepository @Inject constructor(
    private val dogApi: DogApi
) {
    suspend fun getDogs(): List<DogModel> = dogApi.getDogs()
}