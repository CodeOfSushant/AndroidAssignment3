package dog.presenter

import dog.model.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DogBreedPresenter(private var view: DogBreedContract.View?) : DogBreedContract.Presenter {

    override fun fetchDogs() {
        view?.showLoading()

        RetrofitClient.apiService.getDogs().enqueue(object : Callback<List<dog.model.DogModel>> {
            override fun onResponse(
                call: Call<List<dog.model.DogModel>>,
                response: Response<List<dog.model.DogModel>>
            ) {
                view?.hideLoading()
                if (response.isSuccessful) {
                    view?.showDogs(response.body() ?: emptyList())
                } else {
                    view?.showError("Failed to load data")
                }
            }

            override fun onFailure(call: Call<List<dog.model.DogModel>>, t: Throwable) {
                view?.hideLoading()
                view?.showError(t.message ?: "Unknown error")
            }
        })
    }

    override fun onDestroy() {
        view = null
    }
}
