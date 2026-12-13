package com.example.previsaotempo

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.compose.runtime.collectAsState
import com.example.previsaotempo.dados.ArmazenamentoDataStore
import com.example.previsaotempo.dados.ClienteOpenMeteo
import com.example.previsaotempo.dados.GeocodificacaoOpenMeteo
import com.example.previsaotempo.dados.RepositorioPrevisaoPadrao
import com.example.previsaotempo.localizacao.ProvedorLocalizacaoAndroid
import com.example.previsaotempo.ui.PrevisaoScreen
import com.example.previsaotempo.ui.PrevisaoViewModel
import com.example.previsaotempo.ui.TemaPrevisao

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TemaPrevisao {
                Surface { TelaPrevisaoRaiz() }
            }
        }
    }
}

@Composable
private fun TelaPrevisaoRaiz() {
    val contexto = LocalContext.current.applicationContext
    val viewModel: PrevisaoViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T = PrevisaoViewModel(
                repositorio = RepositorioPrevisaoPadrao(
                    remoto = ClienteOpenMeteo(),
                    armazenamento = ArmazenamentoDataStore.criar(contexto),
                ),
                localizacao = ProvedorLocalizacaoAndroid(contexto),
                buscaLugar = GeocodificacaoOpenMeteo(),
            ) as T
        },
    )
    val estado by viewModel.estado.collectAsState()
    val busca by viewModel.busca.collectAsState()

    val pedirPermissao = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { _ ->
        // Permissão negada também segue para carregar: o provedor devolve null e a tela mostra SemLocalizacao.
        viewModel.carregar()
    }

    LaunchedEffect(Unit) {
        pedirPermissao.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
    }

    PrevisaoScreen(
        estado = estado,
        busca = busca,
        onTentarNovamente = viewModel::carregar,
        onAlterarTexto = viewModel::alterarTexto,
        onPesquisar = viewModel::pesquisar,
        onEscolherLugar = viewModel::escolherLugar,
        onUsarLocalizacaoAtual = viewModel::usarLocalizacaoAtual,
    )
}
