package dog.view

import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

import coil.load

import dog.R
import dog.model.DogModel
import dog.presenter.DogBreedDetailsContract
import dog.presenter.DogBreedDetailPresenter

class BreedDetailsActivity : AppCompatActivity(), DogBreedDetailsContract.View {

    private lateinit var presenter: DogBreedDetailPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_breed_details)

        val dog: DogModel? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("dog", DogModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("dog") as? DogModel
        }
        dog?.let {
            presenter = DogBreedDetailPresenter(this)
            presenter.loadDogDetails(dog)

        }
    }

        override fun showDogDetails(dog: DogModel) {
            findViewById<TextView>(R.id.tvName).text = dog.name
            findViewById<TextView>(R.id.tvLifeSpan).text = dog.lifeSpan
            findViewById<TextView>(R.id.tvTemperament).text = dog.temperament ?: "N/A"
            findViewById<TextView>(R.id.tvBredFor).text = dog.bredFor ?: "N/A"
            findViewById<ImageView>(R.id.dogImage).load(dog.imageUrl)
            {
                crossfade(true)
                placeholder(R.drawable.ic_launcher_dog_foreground)
                error(R.drawable.ic_launcher_dog_background)
            }
        }
}
