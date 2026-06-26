package com.soler.rdo.application.dtos.relatorios;

import java.time.LocalDate;
import java.util.List;

public record AtualizaRelatorioDto(
        Long id,
        LocalDate data,
        LocalDate dataFim,
        String status,
        String modeloRelatorio,
        Long obraId,
        String diaSemana,
        String jornadaInicioExpediente,
        String jornadaFimExpediente,
        String jornadaInicioIntervalo,
        String jornadaFimIntervalo,
        String jornadaHorasTrabalhadas,
        String climaManhaCondicao,
        Double climaManhaTemperatura,
        String climaManhaPrecipitacao,
        String climaTardeCondicao,
        Double climaTardeTemperatura,
        String climaTardePrecipitacao,
        String climaNoiteCondicao,
        Double climaNoiteTemperatura,
        String climaNoitePrecipitacao,
        String indicePluviometrico,
        String opcaoMaoDeObra,
        List<ItemMaoDeObraDto> maoDeObra,
        List<ItemEquipamentoDto> equipamentos,
        List<ItemAtividadeDto> atividades,
        List<ItemOcorrenciaDto> ocorrencias,
        List<RegistroMaterialDto> materiaisRecebidos,
        List<RegistroMaterialDto> materiaisUtilizados,
        List<ItemComentarioDto> comentarios
) implements DadosRelatorio {
}
