package com.example.pertemuan12.uicontroller.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pertemuan12.modeldata.DataSiswa
import com.example.pertemuan12.repositori.RepositoryDataSiswa
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Pastikan nama class UIState sama dengan yang ada di EntryViewModel
data class UIStateEdit(
    val detailSiswa: DetailSiswa = DetailSiswa(),
    val isEntryValid: Boolean = true // Set true agar tombol submit langsung aktif
)

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    private val siswaId: Int = checkNotNull(savedStateHandle["id"])

    private val _uiStateEdit = MutableStateFlow(UIStateEdit())
    val uiStateEdit: StateFlow<UIStateEdit> = _uiStateEdit.asStateFlow()

    init {
        getSiswaById()
    }

    private fun getSiswaById() {
        viewModelScope.launch {
            try {
                val siswa = repositoryDataSiswa.getSatuSiswa(siswaId)
                _uiStateEdit.update {
                    it.copy(
                        detailSiswa = DetailSiswa(
                            nama = siswa.nama,
                            alamat = siswa.alamat,
                            telpon = siswa.telpon
                        ),
                        isEntryValid = true // Biarkan true setelah data didapat
                    )
                }
            } catch (e: Exception) {
                // Jika gagal ambil data, biarkan saja atau print error
                println("Error getSiswaById: ${e.message}")
            }
        }
    }

    // Fungsi ini dipanggil setiap kali user mengetik di form Edit
    fun updateUiState(detailSiswa: DetailSiswa) {
        _uiStateEdit.update {
            it.copy(
                detailSiswa = detailSiswa,
                // Validasi sederhana: pastikan tidak kosong
                isEntryValid = detailSiswa.nama.isNotBlank() &&
                        detailSiswa.alamat.isNotBlank() &&
                        detailSiswa.telpon.isNotBlank()
            )
        }
    }

    fun editSatuSiswa() {
        viewModelScope.launch {
            try {
                val currentState = _uiStateEdit.value
                val dataSiswa = DataSiswa(
                    id = siswaId,
                    nama = currentState.detailSiswa.nama,
                    alamat = currentState.detailSiswa.alamat,
                    telpon = currentState.detailSiswa.telpon
                )
                repositoryDataSiswa.editSatuSiswa(siswaId, dataSiswa)
            } catch (e: Exception) {
                println("Error editSatuSiswa: ${e.message}")
            }
        }
    }
}