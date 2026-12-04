package com.example.pertemuan12.uicontroller.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pertemuan12.R
import com.example.pertemuan12.uicontroller.route.DestinasiEdit
import com.example.pertemuan12.uicontroller.viewmodel.EditViewModel
import com.example.pertemuan12.uicontroller.viewmodel.PenyediaViewModel
import com.example.pertemuan12.uicontroller.viewmodel.UIStateSiswa // Import ini
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEdit(
    navigateBack: () -> Unit,
    onNavigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = stringResource(DestinasiEdit.titleRes),
                canNavigateBack = true,
                navigateUp = onNavigateUp
            )
        },
        modifier = modifier
    ) { innerPadding ->
        val coroutineScope = rememberCoroutineScope()

        // Ambil state dari EditViewModel
        val uiStateEdit = viewModel.uiStateEdit.collectAsState().value

        // Trik: Ubah UIStateEdit menjadi UIStateSiswa agar bisa dipakai di EntrySiswaBody
        val uiStateSiswa = UIStateSiswa(
            detailSiswa = uiStateEdit.detailSiswa,
            isEntryValid = uiStateEdit.isEntryValid
        )

        // Panggil Body dari HalamanEntry
        EntrySiswaBody(
            uiStateSiswa = uiStateSiswa,
            onSiswaValueChange = viewModel::updateUiState,
            onSaveClick = {
                coroutineScope.launch {
                    viewModel.editSatuSiswa()
                    navigateBack()
                }
            },
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        )
    }
}