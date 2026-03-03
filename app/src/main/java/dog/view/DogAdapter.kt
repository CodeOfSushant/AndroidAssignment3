package dog.view

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import dog.R
import dog.model.DogModel

class DogAdapter(
    private val dogs: List<DogModel>,
    private val clickListener: (DogModel) -> Unit
) : RecyclerView.Adapter<DogAdapter.DogViewHolder>() {

    inner class DogViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvDogName)
        val group: TextView = view.findViewById(R.id.tvBreedGroup)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DogViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dog, parent, false)
        return DogViewHolder(view)
    }

    override fun onBindViewHolder(holder: DogViewHolder, position: Int) {
        val dog = dogs[position]
        holder.name.text = dog.name
        holder.group.text = dog.breedGroup ?: "Unknown"
        holder.itemView.setOnClickListener { clickListener(dog) }
    }

    override fun getItemCount() = dogs.size
}
