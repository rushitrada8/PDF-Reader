package mrkinfotech.collage.pdfreader

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.activity.result.contract.ActivityResultContracts
import mrkinfotech.collage.pdfreader.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.floatingActionButton.setOnClickListener {
            laouncher.launch("application/pdf")
        }
    }
    private val laouncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let{
            binding.viewer.fromUri(it)
                .enableSwipe(true)
                .swipeHorizontal(false)
                .load()
        }
    }

}