package com.soler.rdo.application.dtos.relatorios;

import java.util.List;

public sealed interface DadosRelatorio permits CriaRelatorioDto, AtualizaRelatorioDto {
    String diaSemana();
    String jornadaInicioExpediente();
    String jornadaFimExpediente();
    String jornadaInicioIntervalo();
    String jornadaFimIntervalo();
    String jornadaHorasTrabalhadas();
    String climaManhaCondicao();
    Double climaManhaTemperatura();
    String climaManhaPrecipitacao();
    String climaTardeCondicao();
    Double climaTardeTemperatura();
    String climaTardePrecipitacao();
    String climaNoiteCondicao();
    Double climaNoiteTemperatura();
    String climaNoitePrecipitacao();
    String indicePluviometrico();
    String opcaoMaoDeObra();
    List<ItemMaoDeObraDto> maoDeObra();
    List<ItemEquipamentoDto> equipamentos();
    List<ItemAtividadeDto> atividades();
    List<ItemOcorrenciaDto> ocorrencias();
    List<RegistroMaterialDto> materiaisRecebidos();
    List<RegistroMaterialDto> materiaisUtilizados();
    List<ItemComentarioDto> comentarios();
}
