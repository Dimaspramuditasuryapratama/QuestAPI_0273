package com.example.pertemuan12.uicontroller.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pertemuan12.modeldata.DataSiswa
import com.example.pertemuan12.repositori.RepositoryDataSiswa
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class DetailUIState {
    data class Success(val siswa: DataSiswa) : DetailUIState()
    object Error : DetailUIState()
    object Loading : DetailUIState()
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    private val _statusUIDetail: MutableStateFlow<DetailUIState> = MutableStateFlow(DetailUIState.Loading)
    val statusUIDetail: StateFlow<DetailUIState> = _statusUIDetail.asStateFlow()

    private val siswaId: Int = checkNotNull(savedStateHandle["id"])

    init {
        getSiswaById()
    }

    fun getSiswaById() {
        viewModelScope.launch {
            _statusUIDetail.value = DetailUIState.Loading
            try {
                val siswa = repositoryDataSiswa.getSatuSiswa(siswaId)
                _statusUIDetail.value = DetailUIState.Success(siswa)
            } catch (e: Exception) {
                _statusUIDetail.value = DetailUIState.Error
            }
        }
    }

    fun hapusSiswa() {
        viewModelScope.launch {
            try {
                repositoryDataSiswa.hapusSatuSiswa(siswaId)
            } catch (e: Exception) {
                // Handle error silently
            }
        }
    }
}