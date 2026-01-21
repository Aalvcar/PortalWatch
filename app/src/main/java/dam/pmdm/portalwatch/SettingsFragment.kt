package dam.pmdm.portalwatch

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import dam.pmdm.portalwatch.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs = requireContext().getSharedPreferences("settings", 0)

        // ======= Tema: cargar preferencia =======
        val isDarkMode = prefs.getBoolean("dark_mode", false)
        binding.switchTheme.isChecked = isDarkMode

        binding.switchTheme.text =
            if (isDarkMode) getString(R.string.switch_dark_mode)
            else getString(R.string.switch_light_mode)

        // ======= Cambiar texto al pulsar el switch =======
        binding.switchTheme.setOnCheckedChangeListener { _, isChecked ->
            binding.switchTheme.text =
                if (isChecked) getString(R.string.switch_dark_mode)
                else getString(R.string.switch_light_mode)
        }

        // ======= Idioma: cargar preferencia =======
        binding.spinnerLanguage.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            resources.getStringArray(R.array.language_options)
        )
        val savedLanguage = prefs.getString("language", "es")
        val languagePosition = when (savedLanguage) {
            "en" -> 1
            "fr" -> 2
            else -> 0
        }
        binding.spinnerLanguage.setSelection(languagePosition)

        // ======= Guardar cambios =======
        binding.btnSave.setOnClickListener {

            // Guardar tema
            val darkMode = binding.switchTheme.isChecked
            prefs.edit().putBoolean("dark_mode", darkMode).apply()

            // Aplicar tema inmediatamente
            AppCompatDelegate.setDefaultNightMode(
                if (darkMode) AppCompatDelegate.MODE_NIGHT_YES
                else AppCompatDelegate.MODE_NIGHT_NO
            )

            // Guardar idioma
            val selectedLanguagePosition = binding.spinnerLanguage.selectedItemPosition
            val languageCode = when (selectedLanguagePosition) {
                1 -> "en"
                2 -> "fr"
                else -> "es"
            }
            prefs.edit().putString("language", languageCode).apply()

            // Aplicar idioma
            LocaleHelper.applyLocale(requireContext())

            Toast.makeText(
                requireContext(),
                getString(R.string.settings_saved),
                Toast.LENGTH_SHORT
            ).show()

            // Recargar actividad para aplicar cambios
            activity?.recreate()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
