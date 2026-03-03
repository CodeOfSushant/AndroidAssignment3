package dog.view

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import dagger.hilt.android.AndroidEntryPoint
import dog.R
import dog.model.DogModel
import dog.presenter.DogBreedContract
import dog.presenter.DogBreedPresenter
import javax.inject.Inject

@AndroidEntryPoint
class DogBreedActivity : AppCompatActivity(), DogBreedContract.View{
    @Inject
    lateinit var presenter: DogBreedPresenter
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dog_breed)

        recyclerView = findViewById(R.id.recyclerView)
        progressBar = findViewById(R.id.progressBar)

        recyclerView.layoutManager = LinearLayoutManager(this)
        presenter.attachView(this)

        presenter.fetchDogs()
    }

    override fun showDogs(dogs: List<DogModel>) {
        recyclerView.adapter = DogAdapter(dogs) { dog ->
            val intent = Intent(this, BreedDetailsActivity::class.java)
            intent.putExtra("dog", dog)
            startActivity(intent)
        }
    }

    override fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun showLoading() {
        progressBar.visibility = View.VISIBLE
    }

    override fun hideLoading() {
        progressBar.visibility = View.GONE
    }

    override fun onDestroy() {
        presenter.onDestroy()
        super.onDestroy()
    }
}
