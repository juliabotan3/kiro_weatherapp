package com.example.previsaotempo.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import com.example.previsaotempo.dominio.ErroPrevisao
import com.example.previsaotempo.dominio.HoraPrevisao
import com.example.previsaotempo.dominio.Lugar
import com.example.previsaotempo.dominio.Previsao
import java.time.LocalDate

@Composable
fun PrevisaoScreen(
    estado: EstadoPrevisao,
    busca: EstadoBusca,
    onTentarNovamente: () -> Unit,
    onAlterarTexto: (String) -> Unit,
    onPesquisar: () -> Unit,
    onEscolherLugar: (Lugar) -> Unit,
    onUsarLocalizacaoAtual: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        CampoBusca(
            texto = busca.texto,
            onAlterarTexto = onAlterarTexto,
            onPesquisar = onPesquisar,
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = onUsarLocalizacaoAtual) { Text("Usar localização atual") }
        }
        busca.mensagem?.let { Text(text = it, style = MaterialTheme.typography.bodyMedium) }
        if (busca.buscando) {
            Text(text = "Buscando cidades...", style = MaterialTheme.typography.bodyMedium)
        }

        Box(modifier = Modifier.weight(1f)) {
            if (busca.resultados.isNotEmpty()) {
                ListaCidades(busca.resultados, onEscolherLugar)
            } else {
                when (estado) {
                    EstadoPrevisao.Carregando -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    is EstadoPrevisao.Erro -> MensagemComAcao(
                        texto = textoErro(estado.erro),
                        onTentarNovamente = onTentarNovamente,
                    )
                    EstadoPrevisao.SemLocalizacao -> MensagemComAcao(
                        texto = "Não foi possível obter sua localização. Verifique se o GPS ou a rede estão ligados, ou busque uma cidade acima.",
                        onTentarNovamente = onTentarNovamente,
                    )
                    is EstadoPrevisao.Pronto -> ConteudoPrevisao(estado.previsao, estado.mostrarHoras)
                }
            }
        }
    }
}

@Composable
private fun CampoBusca(texto: String, onAlterarTexto: (String) -> Unit, onPesquisar: () -> Unit) {
    OutlinedTextField(
        value = texto,
        onValueChange = onAlterarTexto,
        label = { Text("Buscar cidade") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onPesquisar() }),
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun ListaCidades(lugares: List<Lugar>, onEscolherLugar: (Lugar) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        itemsIndexed(lugares) { indice, lugar ->
            if (indice > 0) HorizontalDivider()
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onEscolherLugar(lugar) }
                    .padding(vertical = 12.dp),
            ) {
                Text(text = lugar.nome, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                if (lugar.detalhe.isNotBlank()) {
                    Text(text = lugar.detalhe, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

private fun textoErro(erro: ErroPrevisao): String = when (erro) {
    ErroPrevisao.SEM_CONEXAO_SEM_CACHE ->
        "Sem conexão e nenhuma previsão salva. Tente novamente quando estiver online."
    ErroPrevisao.TEMPO_ESGOTADO ->
        "A consulta demorou mais de 3 segundos. Tente novamente."
    ErroPrevisao.CONSULTA_FALHOU ->
        "Não foi possível obter a previsão agora. Tente novamente."
}

@Composable
private fun MensagemComAcao(texto: String, onTentarNovamente: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = texto, textAlign = TextAlign.Center, style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onTentarNovamente) { Text("Tentar novamente") }
    }
}

@Composable
private fun ConteudoPrevisao(previsao: Previsao, mostrarHoras: Boolean) {
    val hoje = LocalDate.now()
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = previsao.lugar.nome, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "Atualizado em ${formatarAtualizadoEm(previsao.atualizadaEm)}",
                    style = MaterialTheme.typography.labelSmall,
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "${formatarGraus(previsao.atual.temperatura)}  ${previsao.atual.condicao}",
                style = MaterialTheme.typography.headlineMedium,
            )
            Text(
                text = "Chuva: ${previsao.atual.chanceChuva}% · ${previsao.atual.chuvaMm} mm",
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        if (mostrarHoras && previsao.horas.isNotEmpty()) {
            item { Text("Hoje", style = MaterialTheme.typography.titleSmall) }
            items(previsao.horas) { hora -> LinhaHora(hora) }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }

        item { Text("Próximos dias", style = MaterialTheme.typography.titleSmall) }
        itemsIndexed(previsao.dias) { indice, dia ->
            if (indice > 0) HorizontalDivider()
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(text = formatarDia(dia.data, hoje), modifier = Modifier.width(96.dp))
                Text(text = dia.condicao, modifier = Modifier.weight(1f))
                Text(
                    text = "${formatarGraus(dia.minima)} / ${formatarGraus(dia.maxima)}",
                    fontWeight = FontWeight.Medium,
                )
            }
        }
    }
}

@Composable
private fun LinhaHora(hora: HoraPrevisao) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(text = "%02d:00".format(hora.hora.hour), modifier = Modifier.width(64.dp))
        Text(text = hora.condicao, modifier = Modifier.weight(1f))
        Text(text = "${formatarGraus(hora.temperatura)}  ·  ${hora.chanceChuva}%")
    }
}
