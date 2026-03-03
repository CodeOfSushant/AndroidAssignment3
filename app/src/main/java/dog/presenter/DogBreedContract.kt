package dog.presenter

import dog.model.DogModel

interface DogBreedContract {

    interface View {
        fun showDogs(dogs: List<DogModel>)
        fun showError(message: String)
        fun showLoading()
        fun hideLoading()
    }

    interface Presenter {
        fun fetchDogs()
        fun onDestroy()
    }
}
