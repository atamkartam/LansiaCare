package edu.atamkartam.lansiacare.ui.obat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.timepicker.MaterialTimePicker
import com.google.android.material.timepicker.TimeFormat
import edu.atamkartam.lansiacare.databinding.DialogAddObatBinding
import edu.atamkartam.lansiacare.databinding.FragmentObatReminderBinding
import edu.atamkartam.lansiacare.domain.model.Obat
import edu.atamkartam.lansiacare.util.ObatAlarmScheduler
import java.util.Calendar
import android.os.Build
import android.provider.Settings
import android.content.Intent
import android.app.AlarmManager
import android.content.Context

class ObatReminderFragment : Fragment(), OnObatItemClickListener {

    private var _binding: FragmentObatReminderBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ObatReminderViewModel
    private lateinit var obatAdapter: ObatReminderAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentObatReminderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[ObatReminderViewModel::class.java]

        // Panggil fungsi ini di sini untuk memeriksa dan meminta izin
        checkExactAlarmPermission()

        setupRecyclerView()
        setupListeners()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        obatAdapter = ObatReminderAdapter(this)
        binding.rvObat.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = obatAdapter
        }
    }

    private fun setupListeners() {
        binding.btnAddReminder.setOnClickListener {
            showAddObatDialog()
        }
    }

    private fun observeViewModel() {
        viewModel.obatReminders.observe(viewLifecycleOwner) { obatList ->
            obatAdapter.submitList(obatList)
            obatList.forEach { obat ->
                ObatAlarmScheduler.scheduleAlarm(requireContext(), obat)
            }
        }

        viewModel.addResult.observe(viewLifecycleOwner) { result ->
            result.onSuccess {
                Toast.makeText(requireContext(), "Pengingat berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
            }.onFailure {
                Toast.makeText(requireContext(), "Gagal menambahkan pengingat: ${it.message}", Toast.LENGTH_LONG).show()
            }
        }

        viewModel.editResult.observe(viewLifecycleOwner) { result ->
            result.onSuccess {
                Toast.makeText(requireContext(), "Pengingat berhasil diubah!", Toast.LENGTH_SHORT).show()
            }.onFailure {
                Toast.makeText(requireContext(), "Gagal mengubah pengingat: ${it.message}", Toast.LENGTH_LONG).show()
            }
        }

        viewModel.deleteResult.observe(viewLifecycleOwner) { result ->
            result.onSuccess {
                Toast.makeText(requireContext(), "Pengingat berhasil dihapus!", Toast.LENGTH_SHORT).show()
            }.onFailure {
                Toast.makeText(requireContext(), "Gagal menghapus pengingat: ${it.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun showAddObatDialog() {
        val dialogBinding = DialogAddObatBinding.inflate(layoutInflater)

        dialogBinding.etObatTime.setOnClickListener {
            showTimePicker(dialogBinding.etObatTime)
        }

        AlertDialog.Builder(requireContext())
            .setTitle("Tambah Pengingat Obat")
            .setView(dialogBinding.root)
            .setPositiveButton("Simpan") { dialog, _ ->
                val name = dialogBinding.etObatName.text.toString()
                val dosage = dialogBinding.etObatDosage.text.toString()
                val time = dialogBinding.etObatTime.text.toString()

                if (name.isNotEmpty() && dosage.isNotEmpty() && time.isNotEmpty()) {
                    val newObat = Obat(name = name, dosage = dosage, time = time)
                    viewModel.addReminder(newObat)
                } else {
                    Toast.makeText(requireContext(), "Semua kolom harus diisi", Toast.LENGTH_SHORT).show()
                }
                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.cancel()
            }
            .show()
    }

    private fun showEditObatDialog(obat: Obat) {
        val dialogBinding = DialogAddObatBinding.inflate(layoutInflater)
        dialogBinding.etObatName.setText(obat.name)
        dialogBinding.etObatDosage.setText(obat.dosage)
        dialogBinding.etObatTime.setText(obat.time)

        dialogBinding.etObatTime.setOnClickListener {
            showTimePicker(dialogBinding.etObatTime)
        }

        AlertDialog.Builder(requireContext())
            .setTitle("Edit Pengingat Obat")
            .setView(dialogBinding.root)
            .setPositiveButton("Simpan") { dialog, _ ->
                val name = dialogBinding.etObatName.text.toString()
                val dosage = dialogBinding.etObatDosage.text.toString()
                val time = dialogBinding.etObatTime.text.toString()

                if (name.isNotEmpty() && dosage.isNotEmpty() && time.isNotEmpty()) {
                    val updatedObat = obat.copy(id = obat.id, name = name, dosage = dosage, time = time)
                    viewModel.editReminder(updatedObat)
                } else {
                    Toast.makeText(requireContext(), "Semua kolom harus diisi", Toast.LENGTH_SHORT).show()
                }
                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.cancel()
            }
            .show()
    }

    private fun showTimePicker(timeEditText: com.google.android.material.textfield.TextInputEditText) {
        val currentTime = Calendar.getInstance()
        val currentHour = currentTime.get(Calendar.HOUR_OF_DAY)
        val currentMinute = currentTime.get(Calendar.MINUTE)

        val picker = MaterialTimePicker.Builder()
            .setTimeFormat(TimeFormat.CLOCK_24H)
            .setHour(currentHour)
            .setMinute(currentMinute)
            .setTitleText("Pilih Waktu Minum Obat")
            .build()

        picker.show(parentFragmentManager, "TIME_PICKER_TAG")

        picker.addOnPositiveButtonClickListener {
            val hour = picker.hour
            val minute = picker.minute
            val formattedTime = String.format("%02d:%02d", hour, minute)
            timeEditText.setText(formattedTime)
        }
    }

    override fun onEditClick(obat: Obat) {
        showEditObatDialog(obat)
    }

    override fun onDeleteClick(obatId: String) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus Pengingat")
            .setMessage("Apakah Anda yakin ingin menghapus pengingat ini?")
            .setPositiveButton("Ya") { _, _ ->
                viewModel.deleteReminder(obatId)
            }
            .setNegativeButton("Tidak", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    // Fungsi baru untuk memeriksa dan meminta izin
    private fun checkExactAlarmPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val alarmManager = requireContext().getSystemService(Context.ALARM_SERVICE) as AlarmManager
            if (!alarmManager.canScheduleExactAlarms()) {
                AlertDialog.Builder(requireContext())
                    .setTitle("Izin Diperlukan")
                    .setMessage("Aplikasi ini membutuhkan izin untuk menjadwalkan alarm agar pengingat obat dapat berfungsi dengan tepat.")
                    .setPositiveButton("Buka Pengaturan") { _, _ ->
                        val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM)
                        startActivity(intent)
                    }
                    .setNegativeButton("Batal", null)
                    .show()
            }
        }
    }
}