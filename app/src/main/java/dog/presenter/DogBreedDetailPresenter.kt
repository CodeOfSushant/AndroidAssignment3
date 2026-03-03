package dog.presenter

import dog.model.DogModel

class DogBreedDetailPresenter(private val view: DogBreedDetailsContract.View) : DogBreedDetailsContract.Presenter {

    override fun loadDogDetails(dog: DogModel) {
        view.showDogDetails(dog)
    }
}
