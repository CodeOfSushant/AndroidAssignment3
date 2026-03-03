package dog.presenter

import dog.model.DogModel

interface DogBreedDetailsContract {

    interface View {
        fun showDogDetails(dog: DogModel)
    }

    interface Presenter {
        fun loadDogDetails(dog: DogModel)
    }
}
