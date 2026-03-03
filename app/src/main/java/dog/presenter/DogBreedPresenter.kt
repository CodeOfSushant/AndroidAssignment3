package dog.presenter

import dog.model.DogRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

class DogBreedPresenter @Inject constructor(
                        private val repository: DogRepository
) : DogBreedContract.Presenter {

    private val presenterScope = CoroutineScope(Dispatchers.Main + Job())
    private var view: DogBreedContract.View? = null


    fun attachView(view: DogBreedContract.View) {
        this.view = view
    }
    override fun fetchDogs() {
        view?.showLoading()

        presenterScope.launch {
            try {
                val dogs = withContext(Dispatchers.IO) {
                    repository.getDogs()
                }
                view?.hideLoading()
                view?.showDogs(dogs)
                }catch (e: Exception) {
                    view?.hideLoading()
                    view?.showError(e.message ?: "Unknown error")
                }
                }
            }


    override fun onDestroy() {
        view = null
        presenterScope.cancel()
    }
}
