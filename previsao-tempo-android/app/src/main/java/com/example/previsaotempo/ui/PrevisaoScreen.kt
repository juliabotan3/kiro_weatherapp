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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.previsaotempo.dominio.DiaPrevisao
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

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            if (busca.resultados.isNotEmpty()) {
                ListaCidades(busca.resultados, onEscolherLugar)
            } else {
                when (estado) {
                    EstadoPrevisao.Carregando -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    is EstadoPrevisao.Erro -> MensagemComAcao(
                        texto = textoErro(estado.erro),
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
        item { CabecalhoLocal(previsao) }
        item { AtualAgora(previsao) }
        item {
            Text(
                text = "Próximos dias",
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
            )
        }
        itemsIndexed(previsao.dias) { indice, dia ->
            HorizontalDivider()
            if (indice == 0 && mostrarHoras) {
                DiaExpansivel(dia = dia, horas = previsao.horas, hoje = hoje)
            } else {
                LinhaDia(dia = dia, hoje = hoje)
            }
        }
    }
}

@Composable
private fun CabecalhoLocal(previsao: Previsao) {
    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Filled.LocationOn,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = previsao.lugar.nome,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
            )
        }
        if (previsao.lugar.detalhe.isNotBlank()) {
            Text(text = previsao.lugar.detalhe, style = MaterialTheme.typography.bodyMedium)
        }
        Text(
            text = "Atualizado em ${formatarAtualizadoEm(previsao.atualizadaEm)}",
            style = MaterialTheme.typography.labelSmall,
        )
    }
}

@Composable
private fun AtualAgora(previsao: Previsao) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = iconeCondicao(previsao.atual.condicao),
            contentDescription = previsao.atual.condicao,
            tint = corCondicao(previsao.atual.condicao),
            modifier = Modifier.size(56.dp),
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = formatarGraus(previsao.atual.temperatura),
                style = MaterialTheme.typography.displaySmall,
                color = corTemperatura(previsao.atual.temperatura),
            )
            Text(
                text = previsao.atual.condicao,
                style = MaterialTheme.typography.bodyLarge,
                fontStyle = FontStyle.Italic,
            )
            Text(
                text = "Chuva: ${previsao.atual.chanceChuva}% · ${previsao.atual.chuvaMm} mm",
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

/** Linha do dia de hoje: toca para expandir as horas. */
@Composable
private fun DiaExpansivel(dia: DiaPrevisao, horas: List<HoraPrevisao>, hoje: LocalDate) {
    var expandido by rememberSaveable { mutableStateOf(false) }
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expandido = !expandido }
                .padding(vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ConteudoLinhaDia(dia = dia, hoje = hoje, modifier = Modifier.weight(1f))
            Icon(
                imageVector = if (expandido) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                contentDescription = if (expandido) "Ocultar horas" else "Mostrar horas",
            )
        }
        if (expandido) {
            horas.forEach { hora ->
                LinhaHora(hora)
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun LinhaDia(dia: DiaPrevisao, hoje: LocalDate) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ConteudoLinhaDia(dia = dia, hoje = hoje, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun ConteudoLinhaDia(dia: DiaPrevisao, hoje: LocalDate, modifier: Modifier = Modifier) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = formatarDia(dia.data, hoje),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.width(104.dp),
        )
        Icon(
            imageVector = iconeCondicao(dia.condicao),
            contentDescription = dia.condicao,
            tint = corCondicao(dia.condicao),
            modifier = Modifier.size(24.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = dia.condicao,
            style = MaterialTheme.typography.bodyMedium,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = formatarGraus(dia.minima),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold,
            color = corTemperatura(dia.minima),
        )
        Text(
            text = " / ",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold,
        )
        Text(
            text = formatarGraus(dia.maxima),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold,
            color = corTemperatura(dia.maxima),
        )
    }
}

@Composable
private fun LinhaHora(hora: HoraPrevisao) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 16.dp, top = 6.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = "%02d:00".format(hora.hora.hour), modifier = Modifier.width(60.dp))
        Icon(
            imageVector = iconeCondicao(hora.condicao),
            contentDescription = hora.condicao,
            tint = corCondicao(hora.condicao),
            modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = hora.condicao,
            style = MaterialTheme.typography.bodyMedium,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = formatarGraus(hora.temperatura),
            color = corTemperatura(hora.temperatura),
            fontWeight = FontWeight.SemiBold,
        )
        Text(text = " · ${hora.chanceChuva}%")
    }
}
